package com.finogeeks.lib.applet.db.entity;

/* JADX INFO: loaded from: classes.dex */
public class ReportEvent {
    private String apiUrl;
    private String appletId;
    private Integer appletSequence;
    private String appletVersion;
    private String basicPackVersion;
    private String customData;
    private String eventName;
    private String eventType;
    private int from;
    private String id;
    private Boolean isGray;
    private String organId;
    private String payload;
    private long timestamp;
    private String userId;

    public ReportEvent(String str, String str2, String str3, long j, String str4, String str5, Integer num, Boolean bool, String str6, String str7, String str8, String str9, String str10, int i, String str11) {
        this.id = str;
        this.eventType = str2;
        this.eventName = str3;
        this.timestamp = j;
        this.appletId = str4;
        this.appletVersion = str5;
        this.appletSequence = num;
        this.isGray = bool;
        this.basicPackVersion = str6;
        this.organId = str7;
        this.apiUrl = str8;
        this.payload = str9;
        this.customData = str10;
        this.from = i;
        this.userId = str11;
    }

    public String getApiUrl() {
        return this.apiUrl;
    }

    public String getAppletId() {
        return this.appletId;
    }

    public Integer getAppletSequence() {
        return this.appletSequence;
    }

    public String getAppletVersion() {
        return this.appletVersion;
    }

    public String getBasicPackVersion() {
        return this.basicPackVersion;
    }

    public String getCustomData() {
        return this.customData;
    }

    public String getEventName() {
        return this.eventName;
    }

    public String getEventType() {
        return this.eventType;
    }

    public int getFrom() {
        return this.from;
    }

    public String getId() {
        return this.id;
    }

    public Boolean getIsGray() {
        return this.isGray;
    }

    public String getOrganId() {
        return this.organId;
    }

    public String getPayload() {
        return this.payload;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setApiUrl(String str) {
        this.apiUrl = str;
    }

    public void setAppletId(String str) {
        this.appletId = str;
    }

    public void setAppletSequence(Integer num) {
        this.appletSequence = num;
    }

    public void setAppletVersion(String str) {
        this.appletVersion = str;
    }

    public void setBasicPackVersion(String str) {
        this.basicPackVersion = str;
    }

    public void setCustomData(String str) {
        this.customData = str;
    }

    public void setEventName(String str) {
        this.eventName = str;
    }

    public void setEventType(String str) {
        this.eventType = str;
    }

    public void setFrom(int i) {
        this.from = i;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setIsGray(Boolean bool) {
        this.isGray = bool;
    }

    public void setOrganId(String str) {
        this.organId = str;
    }

    public void setPayload(String str) {
        this.payload = str;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String toString() {
        return "ReportEvent{id='" + this.id + "', eventType='" + this.eventType + "', eventName='" + this.eventName + "', timestamp=" + this.timestamp + ", appletId='" + this.appletId + "', appletVersion='" + this.appletVersion + "', appletSequence=" + this.appletSequence + ", isGray=" + this.isGray + ", basicPackVersion='" + this.basicPackVersion + "', organId='" + this.organId + "', apiUrl='" + this.apiUrl + "', payload='" + this.payload + "', customData='" + this.customData + "', from='" + this.from + "', userId='" + this.userId + "'}";
    }

    public ReportEvent() {
    }
}
