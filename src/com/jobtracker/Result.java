package com.jobtracker;

public class Result<T> {
    private T data;  // if it is succesfull to be returned data
    private boolean success; // is it successfull?
    private String message; // error message or info


    //Successfull case
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.data = data;
        result.success = true;
        result.message = "Job added successfully";
        return result;
    }

    //Failure case
    public static <T> Result<T> failure(String message) {
        Result<T> result = new Result<>();
        result.data = null;
        result.success = false;
        result.message = message;
        return result;
    }

    public T getData() {
        return data;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}
