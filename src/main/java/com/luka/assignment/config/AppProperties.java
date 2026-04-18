package com.luka.assignment.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private String title;
    private String uploadDir;
    private boolean allowFileUpload;

    public String getTitle() {
        return title;
    }

    public String getUploadDir() {
        return uploadDir;
    }

    public boolean isAllowFileUpload() {
        return allowFileUpload;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUploadDir(String uploadDir) {
        this.uploadDir = uploadDir;
    }

    public void setAllowFileUpload(boolean allowFileUpload) {
        this.allowFileUpload = allowFileUpload;
    }
}