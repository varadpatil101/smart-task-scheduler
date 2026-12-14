package com.smartplanner.controller;
import com.smartplanner.dto.*;
import com.smartplanner.entity.Task;
import com.smartplanner.model.BenchmarkPoint;
import com.smartplanner.service.SchedulerService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api")
public class TaskController {
 private final SchedulerService service; public TaskController(SchedulerService s){service=s;}
 @GetMapping("/tasks") public List<Task> all(){return service.all();}
 @PostMapping("/tasks") @ResponseStatus(HttpStatus.CREATED) public Task add(@Valid @RequestBody TaskRequest t){return service.create(t);}
 @PutMapping("/tasks/{id}") public Task edit(@PathVariable Long id,@Valid @RequestBody TaskRequest t){return service.update(id,t);}
 @DeleteMapping("/tasks/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
 @PostMapping("/tasks/import") public List<Task> importTasks(@Valid @RequestBody List<TaskRequest> t){return service.replace(t);}
 @PostMapping("/presets/{kind}") public List<Task> preset(@PathVariable String kind){return service.preset(kind);}
 @PostMapping("/solve/activity") public ScheduleResult activity(){return service.activity(service.all());}
 @PostMapping("/solve/weighted") public ScheduleResult weighted(){return service.weightedDp(service.all());}
 @PostMapping("/solve/deadlines") public ScheduleResult deadlines(){return service.deadlines(service.all());}
 @PostMapping("/solve/compare") public CompareResult compare(){return service.compare(service.all());}
 @PostMapping("/solve/bruteforce") public ScheduleResult brute(){return service.bruteForce(service.all());}
 @GetMapping("/benchmark") public List<BenchmarkPoint> benchmark(){return service.benchmark();}
}
