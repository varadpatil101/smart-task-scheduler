package com.smartplanner.dto;
import com.smartplanner.entity.Task;
import lombok.*;
import java.util.*;
@ToString
public class ScheduleResult {
  private String algorithm;
  private int totalProfit;
  private int taskCount;
  private List<Task> selectedTasks = new ArrayList<>();
  private List<Task> unselectedTasks = new ArrayList<>();
  private List<Integer> dpTable = new ArrayList<>();
  private List<String> slots = new ArrayList<>();
  private String complexity;
  public ScheduleResult(){} public String getAlgorithm(){return algorithm;} public void setAlgorithm(String v){algorithm=v;} public int getTotalProfit(){return totalProfit;} public void setTotalProfit(int v){totalProfit=v;} public int getTaskCount(){return taskCount;} public void setTaskCount(int v){taskCount=v;} public List<Task> getSelectedTasks(){return selectedTasks;} public void setSelectedTasks(List<Task> v){selectedTasks=v;} public List<Task> getUnselectedTasks(){return unselectedTasks;} public void setUnselectedTasks(List<Task> v){unselectedTasks=v;} public List<Integer> getDpTable(){return dpTable;} public void setDpTable(List<Integer> v){dpTable=v;} public List<String> getSlots(){return slots;} public void setSlots(List<String> v){slots=v;} public String getComplexity(){return complexity;} public void setComplexity(String v){complexity=v;}
  public static Builder builder(){return new Builder();} public static class Builder {private final ScheduleResult r=new ScheduleResult(); public Builder algorithm(String v){r.algorithm=v;return this;} public Builder totalProfit(int v){r.totalProfit=v;return this;} public Builder taskCount(int v){r.taskCount=v;return this;} public Builder selectedTasks(List<Task> v){r.selectedTasks=v;return this;} public Builder unselectedTasks(List<Task> v){r.unselectedTasks=v;return this;} public Builder dpTable(List<Integer> v){r.dpTable=v;return this;} public Builder slots(List<String> v){r.slots=v;return this;} public Builder complexity(String v){r.complexity=v;return this;} public ScheduleResult build(){return r;}}
}
