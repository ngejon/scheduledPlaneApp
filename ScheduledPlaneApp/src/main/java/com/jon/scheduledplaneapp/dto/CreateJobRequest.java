package com.jon.scheduledplaneapp.dto;

import com.jon.scheduledplaneapp.dto.RestJobParameters;

import java.util.Map;

public class CreateJobRequest {
    private String jobName;
    private String jobGroup;
    private String jobDescription;
    private String jobType;
    private String jobScheduleType;

    private Map<String, Object> jobData;

    private String startAfterUnitType;
    private String startAfter;

    private String endDate;

    private String interval;
    private String intervalUnitType;
    private String triggerRepeatCount;

    private RestJobParameters restJobParameters;

    public String getJobName() { return jobName; }
    public void setJobName(String jobName) { this.jobName = jobName; }

    public String getJobGroup() { return jobGroup; }
    public void setJobGroup(String jobGroup) { this.jobGroup = jobGroup; }

    public String getJobDescription() { return jobDescription; }
    public void setJobDescription(String jobDescription) { this.jobDescription = jobDescription; }

    public String getJobType() { return jobType; }
    public void setJobType(String jobType) { this.jobType = jobType; }

    public String getJobScheduleType() { return jobScheduleType; }
    public void setJobScheduleType(String jobScheduleType) { this.jobScheduleType = jobScheduleType; }

    public Map<String, Object> getJobData() { return jobData; }
    public void setJobData(Map<String, Object> jobData) { this.jobData = jobData; }

    public String getStartAfterUnitType() { return startAfterUnitType; }
    public void setStartAfterUnitType(String startAfterUnitType) { this.startAfterUnitType = startAfterUnitType; }

    public String getStartAfter() { return startAfter; }
    public void setStartAfter(String startAfter) { this.startAfter = startAfter; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public String getInterval() { return interval; }
    public void setInterval(String interval) { this.interval = interval; }

    public String getIntervalUnitType() { return intervalUnitType; }
    public void setIntervalUnitType(String intervalUnitType) { this.intervalUnitType = intervalUnitType; }

    public String getTriggerRepeatCount() { return triggerRepeatCount; }
    public void setTriggerRepeatCount(String triggerRepeatCount) { this.triggerRepeatCount = triggerRepeatCount; }

    public RestJobParameters getRestJobParameters() { return restJobParameters; }
    public void setRestJobParameters(RestJobParameters restJobParameters) { this.restJobParameters = restJobParameters; }
}