package com.smartplanner.dto;
import lombok.*;
@ToString
public class CompareResult {
  private ScheduleResult highestProfitGreedy;
  private ScheduleResult earliestFinishGreedy;
  private ScheduleResult dynamicProgramming;
  private boolean greedyFails;
  private String explanation;
  public CompareResult(){} public ScheduleResult getHighestProfitGreedy(){return highestProfitGreedy;} public void setHighestProfitGreedy(ScheduleResult v){highestProfitGreedy=v;} public ScheduleResult getEarliestFinishGreedy(){return earliestFinishGreedy;} public void setEarliestFinishGreedy(ScheduleResult v){earliestFinishGreedy=v;} public ScheduleResult getDynamicProgramming(){return dynamicProgramming;} public void setDynamicProgramming(ScheduleResult v){dynamicProgramming=v;} public boolean isGreedyFails(){return greedyFails;} public void setGreedyFails(boolean v){greedyFails=v;} public String getExplanation(){return explanation;} public void setExplanation(String v){explanation=v;}
  public static Builder builder(){return new Builder();} public static class Builder {private final CompareResult r=new CompareResult(); public Builder highestProfitGreedy(ScheduleResult v){r.highestProfitGreedy=v;return this;} public Builder earliestFinishGreedy(ScheduleResult v){r.earliestFinishGreedy=v;return this;} public Builder dynamicProgramming(ScheduleResult v){r.dynamicProgramming=v;return this;} public Builder greedyFails(boolean v){r.greedyFails=v;return this;} public Builder explanation(String v){r.explanation=v;return this;} public CompareResult build(){return r;}}
}
