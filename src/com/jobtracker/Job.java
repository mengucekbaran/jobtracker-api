package com.jobtracker;

import java.time.LocalDate;

public class Job {
    public static int  idCounter=1;
        private long id;
        private String company;
        private String position;
        private double salary;
        private JobStatus status;  //  applied/interview/offer/rejected
        private LocalDate appliedDate;
        private String location;     //  Irvine CA , Remote, Hybrid

        public Job(String company, String position, double salary, JobStatus status, LocalDate appliedDate, String location) {
            this.id = idCounter++;
            this.company = company;
            this.position = position;
            this.salary = salary;
            this.status = status;
            this.appliedDate = appliedDate;
            this.location = location;
        }

        public long getId() {
            return id;
        }

        public void setId(long id) {
            this.id = id;
        }

        public String getCompany() {
            return company;
        }

        public void setCompany(String company) {
            this.company = company;
        }

        public String getPosition() {
            return position;
        }

        public void setPosition(String position) {
            this.position = position;
        }

        public double getSalary() {
            return salary;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }

        public JobStatus getStatus() {
            return status;
        }

        public void setStatus(JobStatus status) {
            this.status = status;
        }

        public String getLocation() {
            return location;
        }

        public void setLocation(String location) {
            this.location = location;
        }

        public LocalDate getAppliedDate() {
            return appliedDate;
        }

        public void setAppliedDate(LocalDate appliedDate) {
            this.appliedDate = appliedDate;
        }

        @Override
        public String toString() {
            return String.format("[%d] %s @ %s | %s | %.0f$ | %s",
                    id, position, company, status, salary, appliedDate);
        }
}

