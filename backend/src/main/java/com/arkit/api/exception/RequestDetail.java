package com.arkit.api.exception;

public class RequestDetail {
    private String method;
    private String requestUrl;
    private String remoteAddress;
    private String userAgent;

    public RequestDetail(String method, String requestUrl, String remoteAddress, String userAgent) {
        this.method = method;
        this.requestUrl = requestUrl;
        this.remoteAddress = remoteAddress;
        this.userAgent = userAgent;
    }

    @Override
    public String toString() {
        return "RequestDetail {" +
                "method='" + method + '\'' +
                ", requestUrl='" + requestUrl + '\'' +
                ", remoteAddress='" + remoteAddress + '\'' +
                ", userAgent='" + userAgent + '\'' +
                '}';
    }
}
