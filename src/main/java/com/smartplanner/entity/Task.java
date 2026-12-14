package com.smartplanner.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "tasks")
@ToString
public class Task {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  @Column(nullable = false) private String name;
  @Column(nullable = false) private Integer startTime;
  @Column(nullable = false) private Integer endTime;
  private Integer deadline;
  @Column(nullable = false) private Integer profit;
  private Integer duration;
  public Task() { }
  public Task(Long id,String name,Integer startTime,Integer endTime,Integer deadline,Integer profit,Integer duration){this.id=id;this.name=name;this.startTime=startTime;this.endTime=endTime;this.deadline=deadline;this.profit=profit;this.duration=duration;}
  public Long getId(){return id;} public void setId(Long v){id=v;} public String getName(){return name;} public void setName(String v){name=v;} public Integer getStartTime(){return startTime;} public void setStartTime(Integer v){startTime=v;} public Integer getEndTime(){return endTime;} public void setEndTime(Integer v){endTime=v;} public Integer getDeadline(){return deadline;} public void setDeadline(Integer v){deadline=v;} public Integer getProfit(){return profit;} public void setProfit(Integer v){profit=v;} public Integer getDuration(){return duration;} public void setDuration(Integer v){duration=v;}
  public static Builder builder(){return new Builder();} public static class Builder {private Long id;private String name;private Integer startTime,endTime,deadline,profit,duration; public Builder id(Long v){id=v;return this;} public Builder name(String v){name=v;return this;} public Builder startTime(Integer v){startTime=v;return this;} public Builder endTime(Integer v){endTime=v;return this;} public Builder deadline(Integer v){deadline=v;return this;} public Builder profit(Integer v){profit=v;return this;} public Builder duration(Integer v){duration=v;return this;} public Task build(){return new Task(id,name,startTime,endTime,deadline,profit,duration);}}
}
