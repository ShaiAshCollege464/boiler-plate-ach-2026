package com.college.responses;

public class ServerTimeResponse extends BasicResponse{
    private String time;


    public ServerTimeResponse(String time) {
        this.time = time;
    }

    public ServerTimeResponse(boolean success, Integer errorCode, String time) {
        super(success, errorCode);
        this.time = time;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
