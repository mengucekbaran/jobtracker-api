package com.jobtracker;

import java.util.ArrayList;
import java.util.List;

public class JobManager {
    private List<Job> jobs = new ArrayList<>();
    private long idCounter = 1;

    //CREATE
    public Result<Job> addJob(Job job) {
        if (job == null) return Result.failure("Job can not be null");
        if (job.getSalary() <0) return Result.failure("Salary can not be negative");

        //check duplicate - same company and same position
        for (Job j : jobs) {
            if (j.getCompany().equalsIgnoreCase(job.getCompany())&&
            j.getPosition().equalsIgnoreCase(job.getPosition())) {
                return Result.failure("You already applied to "
                +job.getPosition() + " at " + job.getCompany());
            }
        }
        job.setId(idCounter++);
        jobs.add(job);
        return Result.success(job);
    }
    //READ - find one
    public Result<Job> findById(long id) {
        for (Job j : jobs) {
            if (j.getId() == id) {
                return Result.success(j);
            }
        }
        return Result.failure("Job not found");
    }
    //READ find all
    public Result<List<Job>> getAllJobs() {
        if (jobs.isEmpty()) return Result.failure("No Jobs found");
        return Result.success(jobs);
    }
    //UPDATE
//    public Result<Job> updateJob(long id, Job job) {
//        if (this.findById(id).isSuccess()) {
//            this.jobs.set(this.jobs.indexOf(job), job);
//        }
//    }

}
