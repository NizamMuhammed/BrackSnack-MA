package com.course.bracksnack;

public class Video {
    private String title;
    private String videoUrl;
    private String description;

    public Video(String title, String videoUrl, String description) {
        this.title = title;
        this.videoUrl = videoUrl;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public String getDescription() {
        return description;
    }
}
