package com.in28minutes.firstjavaproject;

public class Timer {
    private int hours;
    private int minutes;
    private int seconds;

    public Timer() {
        this.hours = 0;
        this.minutes = 0;
        this.seconds = 0;
    }

    public Timer(int hours, int minutes, int seconds) {
        setHours(hours);
        setMinutes(minutes);
        setSeconds(seconds);
    }
    
    
    public void setHours(int hours) {
        if (hours < 0) {
            this.hours = 0;
        } else {
            this.hours = hours;
        }
    }
    public void setMinutes(int minutes) {
        if (minutes < 0) {
            this.minutes = 0;
        } else {
            this.minutes = minutes;
        }
    }

    public void setSeconds(int seconds) {
        if (seconds < 0) {
            this.seconds = 0;
        } else {
            this.seconds = seconds;
        }
    }
    
    public int getHours() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
        
    }

    public int getSeconds () {
    	return seconds;

    }
}

