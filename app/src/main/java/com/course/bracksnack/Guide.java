package com.course.bracksnack;

public class Guide {
    private String title;
    private String guideUrl;
    private String description;

    public Guide(String title, String guideUrl, String description) {
        this.title = title;
        this.guideUrl = guideUrl;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public String getGuideUrl() {
        return guideUrl;
    }

    public String getDescription() {
        return description;
    }
}
