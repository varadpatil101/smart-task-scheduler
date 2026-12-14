package com.smartplanner.dto;
import jakarta.validation.constraints.*;
import lombok.*;
@ToString
public class TaskRequest {
  @NotBlank private String name;
  @NotNull private Integer startTime;
  @NotNull private Integer endTime;
  private Integer deadline;
  @NotNull @Min(0) private Integer profit;
  private Integer duration;
  public TaskRequest(){} public TaskRequest(String name,Integer start,Integer end,Integer deadline,Integer profit,Integer duration){this.name=name;this.startTime=start;this.endTime=end;this.deadline=deadline;this.profit=profit;this.duration=duration;}
  public String getName(){return name;} public void setName(String v){name=v;} public Integer getStartTime(){return startTime;} public void setStartTime(Integer v){startTime=v;} public Integer getEndTime(){return endTime;} public void setEndTime(Integer v){endTime=v;} public Integer getDeadline(){return deadline;} public void setDeadline(Integer v){deadline=v;} public Integer getProfit(){return profit;} public void setProfit(Integer v){profit=v;} public Integer getDuration(){return duration;} public void setDuration(Integer v){duration=v;}
}
