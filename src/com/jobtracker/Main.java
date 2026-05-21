package com.jobtracker;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
 class Main {
    void main() {
        Job job = new Job(
                "Google",
                "Backend Developer",
                95000,
                JobStatus.APPLIED,
                LocalDate.now(),
                "Remote"
        );
        System.out.println(job);

    }
}



