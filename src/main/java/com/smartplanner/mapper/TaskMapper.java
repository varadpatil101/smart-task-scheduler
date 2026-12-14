package com.smartplanner.mapper;
import com.smartplanner.dto.TaskRequest;
import com.smartplanner.entity.Task;
public final class TaskMapper {
  private TaskMapper() { }
  public static Task toEntity(TaskRequest r) { return Task.builder().name(r.getName().trim()).startTime(r.getStartTime()).endTime(r.getEndTime()).deadline(r.getDeadline()).profit(r.getProfit()).duration(r.getDuration() == null ? r.getEndTime()-r.getStartTime() : r.getDuration()).build(); }
  public static void update(Task t, TaskRequest r) { t.setName(r.getName().trim()); t.setStartTime(r.getStartTime()); t.setEndTime(r.getEndTime()); t.setDeadline(r.getDeadline()); t.setProfit(r.getProfit()); t.setDuration(r.getDuration() == null ? r.getEndTime()-r.getStartTime() : r.getDuration()); }
}
