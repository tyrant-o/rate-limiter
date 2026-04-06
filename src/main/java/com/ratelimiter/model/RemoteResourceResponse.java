package com.ratelimiter.model;

public class RemoteResourceResponse {
    private String data;
    private boolean allowed;

    public RemoteResourceResponse(String data, boolean allowed) {
        this.data = data;
        this.allowed = allowed;
    }

    public String getData() {
        return data;
    }

    public boolean isAllowed() {
        return allowed;
    }
}
