package com.example.watchparty.model;

public class VideoState {

    private String videoId ;
    private boolean playing  ;
    private double currentTime ;

    public VideoState() {

    }

    public VideoState(String videoId, boolean playing, double currentTime) {
        this.videoId = videoId;
        this.playing = playing;
        this.currentTime = currentTime;
    }

    public String getVideoId() {
        return videoId;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }

    public boolean isPlaying() {
        return playing;
    }

    public void setPlaying(boolean playing) {
        this.playing = playing;
    }

    public double getCurrentTime() {
        return currentTime;
    }

    public void setCurrentTime(double currentTime) {
        this.currentTime = currentTime;
    }

}
