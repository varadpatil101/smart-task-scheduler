package com.smartplanner.service;

import com.smartplanner.dto.*;
import com.smartplanner.entity.Task;
import com.smartplanner.model.BenchmarkPoint;
import com.smartplanner.repository.TaskRepository;
import com.smartplanner.mapper.TaskMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import java.util.stream.*;

@Service
public class SchedulerService {
  private final TaskRepository repository;
  public SchedulerService(TaskRepository repository) { this.repository = repository; }
  private static final Comparator<Task> BY_END = Comparator.comparing(Task::getEndTime).thenComparing(Task::getStartTime).thenComparing(t -> t.getName().toLowerCase()).thenComparing(t -> Optional.ofNullable(t.getId()).orElse(0L));
  private void validate(TaskRequest t) {
    if (t.getEndTime() <= t.getStartTime()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "End time must be greater than start time.");
    if (t.getDeadline() != null && t.getDeadline() < 1) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Deadline must be at least 1.");
  }
  public List<Task> all() { return repository.findAll().stream().sorted(BY_END).toList(); }
  public Task create(TaskRequest r) { validate(r); return repository.save(TaskMapper.toEntity(r)); }
  public Task update(Long id, TaskRequest r) { validate(r); Task t = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found.")); TaskMapper.update(t,r); return repository.save(t); }
  public void delete(Long id) { repository.deleteById(id); }
  public List<Task> replace(List<TaskRequest> requests) { requests.forEach(this::validate); repository.deleteAllInBatch(); return repository.saveAll(requests.stream().map(TaskMapper::toEntity).toList()); }
  public List<Task> preset(String kind) {
    List<TaskRequest> data = switch(kind) {
      // Highest-profit chooses C (50); earliest-finish chooses A+B (10); DP chooses D+E (60).
      case "greedy-fails" -> List.of(req("A",0,1,1,5),req("B",1,10,10,5),req("C",0,10,10,50),req("D",0,5,5,30),req("E",5,10,10,30));
      case "large" -> randomTasks(50, new Random(42));
      default -> List.of(req("Research",0,2,2,25),req("Design",1,4,4,50),req("Client call",3,5,5,30),req("Build",5,8,8,80),req("Review",8,9,9,20));
    };
    return replace(data);
  }
  private TaskRequest req(String n,int s,int e,int d,int p) { return new TaskRequest(n,s,e,d,p,e-s); }
  public ScheduleResult activity(List<Task> tasks) {
    List<Task> ordered = sorted(tasks); List<Task> chosen = new ArrayList<>(); int finish = Integer.MIN_VALUE;
    for (Task t: ordered) if (t.getStartTime() >= finish) { chosen.add(t); finish=t.getEndTime(); }
    return result("Activity selection (earliest finish)", chosen, tasks, "O(n log n)");
  }
  public ScheduleResult weightedDp(List<Task> input) {
    List<Task> jobs=sorted(input); int n=jobs.size(); int[] dp=new int[n+1]; int[] prev=new int[n];
    for(int i=0;i<n;i++) { prev[i]=lastCompatible(jobs,i); dp[i+1]=Math.max(dp[i], jobs.get(i).getProfit()+dp[prev[i]+1]); }
    List<Task> chosen=new ArrayList<>(); for(int i=n;i>0;) { Task t=jobs.get(i-1); if(t.getProfit()+dp[prev[i-1]+1] > dp[i-1]) { chosen.add(t); i=prev[i-1]+1; } else i--; } Collections.reverse(chosen);
    ScheduleResult r=result("Weighted scheduling (dynamic programming)",chosen,input,"O(n log n)"); r.setDpTable(Arrays.stream(dp).boxed().toList()); return r;
  }
  public ScheduleResult weightedGreedy(List<Task> input, boolean byProfit) {
    List<Task> order=new ArrayList<>(input); if(byProfit) order.sort(Comparator.comparing(Task::getProfit).reversed().thenComparing(BY_END)); else order.sort(BY_END);
    List<Task> chosen=new ArrayList<>(); for(Task candidate: order) if(chosen.stream().noneMatch(x -> overlaps(x,candidate))) chosen.add(candidate);
    chosen.sort(BY_END); return result(byProfit ? "Greedy (highest profit first)" : "Greedy (earliest finish)",chosen,input,"O(n²), simple compatibility check");
  }
  public ScheduleResult deadlines(List<Task> input) {
    List<Task> valid=input.stream().filter(t->t.getDeadline()!=null).sorted(Comparator.comparing(Task::getProfit).reversed().thenComparing(t->t.getName().toLowerCase())).toList();
    int max=valid.stream().map(Task::getDeadline).max(Integer::compare).orElse(0); Task[] slots=new Task[max]; List<Task> chosen=new ArrayList<>();
    for(Task t:valid) for(int s=Math.min(t.getDeadline(),max)-1;s>=0;s--) if(slots[s]==null){slots[s]=t;chosen.add(t);break;}
    ScheduleResult r=result("Job sequencing with deadlines",chosen,input,"O(n²) simple slot search"); r.setSlots(Arrays.stream(slots).map(t->t==null?"Free":t.getName()).toList()); return r;
  }
  public CompareResult compare(List<Task> ts) { ScheduleResult hp=weightedGreedy(ts,true), ef=weightedGreedy(ts,false), dp=weightedDp(ts); return CompareResult.builder().highestProfitGreedy(hp).earliestFinishGreedy(ef).dynamicProgramming(dp).greedyFails(hp.getTotalProfit()<dp.getTotalProfit() || ef.getTotalProfit()<dp.getTotalProfit()).explanation("Activity selection has a greedy-choice property: choosing the earliest finishing compatible task leaves the most room for future tasks. With profits, an early choice can block several valuable tasks, so weighted scheduling uses dynamic programming to compare the best prior compatible schedule.").build(); }
  public ScheduleResult bruteForce(List<Task> ts) { if(ts.size()>20) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Brute force is limited to 20 tasks."); List<Task> best=new ArrayList<>(); long bestProfit=-1; int masks=1<<ts.size(); for(int mask=0;mask<masks;mask++){List<Task> cur=new ArrayList<>();long p=0;boolean ok=true;for(int i=0;i<ts.size();i++)if((mask&(1<<i))!=0){Task x=ts.get(i);if(cur.stream().anyMatch(y->overlaps(x,y))){ok=false;break;}cur.add(x);p+=x.getProfit();}if(ok&&(p>bestProfit||(p==bestProfit&&cur.size()>best.size()))){best=cur;bestProfit=p;}}return result("Brute force baseline",best,ts,"O(2ⁿ)"); }
  public List<BenchmarkPoint> benchmark() { List<BenchmarkPoint> points=new ArrayList<>(); for(int size:List.of(10,100,500,1000)){ List<Task> t= randomTasks(size,new Random(size)).stream().map(TaskMapper::toEntity).toList(); long a=timed(()->activity(t)),w=timed(()->weightedDp(t)),d=timed(()->deadlines(t));points.add(new BenchmarkPoint(size,a,w,d));}return points; }
  private long timed(Runnable work){long s=System.nanoTime();work.run();return System.nanoTime()-s;}
  private List<TaskRequest> randomTasks(int n,Random r){List<TaskRequest> x=new ArrayList<>();for(int i=1;i<=n;i++){int s=r.nextInt(Math.max(10,n));int e=s+1+r.nextInt(10);x.add(req("Task "+i,s,e,1+r.nextInt(Math.max(5,n/4)),10+r.nextInt(91)));}return x;}
  private List<Task> sorted(List<Task> t){return t.stream().sorted(BY_END).toList();}
  private int lastCompatible(List<Task> j,int i){int lo=0,hi=i-1,ans=-1;while(lo<=hi){int m=(lo+hi)>>>1;if(j.get(m).getEndTime()<=j.get(i).getStartTime()){ans=m;lo=m+1;}else hi=m-1;}return ans;}
  private boolean overlaps(Task a,Task b){return a.getStartTime()<b.getEndTime()&&b.getStartTime()<a.getEndTime();}
  private ScheduleResult result(String name,List<Task> chosen,List<Task> all,String c){Set<Task> chosenSet=new HashSet<>(chosen);return ScheduleResult.builder().algorithm(name).selectedTasks(chosen).unselectedTasks(all.stream().filter(t->!chosenSet.contains(t)).sorted(BY_END).toList()).totalProfit(chosen.stream().mapToInt(Task::getProfit).sum()).taskCount(chosen.size()).complexity(c).build();}
}
