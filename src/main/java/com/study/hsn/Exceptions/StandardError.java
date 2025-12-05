package com.study.hsn.Exceptions;


import java.io.Serializable;
import java.time.Instant;


public class StandardError implements Serializable {


    private Instant timestamp;
    private int status;
    private String error;
    private String massage;
    private String path;

    public StandardError(Instant timestamp, int status, String error, String massage, String path) {
        super();
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.massage = massage;
        this.path = path;
    }
}
