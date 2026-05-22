package com.jobtracker;

import java.time.LocalDate;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
 class Main {
    void main() {
        JobManager manager = new JobManager();

        Job job1 = new Job(
                "Google",
                "Backend Developer",
                95000,
                JobStatus.APPLIED,
                LocalDate.now(),
                "Remote"
        );
        Result<Job>  result1 = manager.addJob(job1);
        System.out.println(result1.getMessage());
        result1 =manager.addJob(job1);
        System.out.println(result1.getMessage());

        manager.addJob( new Job(
                "Meta",
                "Frontend Developer",
                80000,
                JobStatus.APPLIED,
                LocalDate.now(),
                "Remote"
        ));
        manager.addJob(new Job("Amazon","Devops",110000,JobStatus.APPLIED,LocalDate.now(),"Hybrid"));

        Result<List<Job>> result2 = manager.getAllJobs();

        if (result2.isSuccess()) {
            for (Job job : result2.getData()){
                System.out.println(job);
            }
        }else {
            System.out.println(result2.getMessage());
        }


    }
}



