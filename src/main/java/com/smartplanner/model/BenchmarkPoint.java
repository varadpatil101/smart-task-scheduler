package com.smartplanner.model;
import lombok.*;
@ToString
public class BenchmarkPoint { private int size; private long activityNs; private long weightedNs; private long deadlineNs; public BenchmarkPoint(){} public BenchmarkPoint(int s,long a,long w,long d){size=s;activityNs=a;weightedNs=w;deadlineNs=d;} public int getSize(){return size;} public long getActivityNs(){return activityNs;} public long getWeightedNs(){return weightedNs;} public long getDeadlineNs(){return deadlineNs;} }
