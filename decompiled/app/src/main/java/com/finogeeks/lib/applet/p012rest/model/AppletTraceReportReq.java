package com.finogeeks.lib.applet.p012rest.model;

import com.finogeeks.lib.applet.rest.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletTraceReportReq.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JY\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0003H\u0016J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006)"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/AppletTraceReportReq;", "Lcom/finogeeks/lib/applet/rest/model/BaseReq;", "recordId", "", "miniAppId", "deviceId", "sdkVersion", "deviceOs", "screen", "netName", "userId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getDeviceOs", "getMiniAppId", "getNetName", "getRecordId", "getScreen", "getSdkVersion", "getUserId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "generateSign", "", "sdkSecret", "encryptionType", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppletTraceReportReq extends BaseReq {
    private final String deviceId;
    private final String deviceOs;
    private final String miniAppId;
    private final String netName;
    private final String recordId;
    private final String screen;
    private final String sdkVersion;
    private final String userId;

    public AppletTraceReportReq(String recordId, String miniAppId, String deviceId, String sdkVersion, String deviceOs, String screen, String netName, String userId) {
        Intrinsics.checkParameterIsNotNull(recordId, "recordId");
        Intrinsics.checkParameterIsNotNull(miniAppId, "miniAppId");
        Intrinsics.checkParameterIsNotNull(deviceId, "deviceId");
        Intrinsics.checkParameterIsNotNull(sdkVersion, "sdkVersion");
        Intrinsics.checkParameterIsNotNull(deviceOs, "deviceOs");
        Intrinsics.checkParameterIsNotNull(screen, "screen");
        Intrinsics.checkParameterIsNotNull(netName, "netName");
        Intrinsics.checkParameterIsNotNull(userId, "userId");
        this.recordId = recordId;
        this.miniAppId = miniAppId;
        this.deviceId = deviceId;
        this.sdkVersion = sdkVersion;
        this.deviceOs = deviceOs;
        this.screen = screen;
        this.netName = netName;
        this.userId = userId;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRecordId() {
        return this.recordId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMiniAppId() {
        return this.miniAppId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeviceOs() {
        return this.deviceOs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getScreen() {
        return this.screen;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNetName() {
        return this.netName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    public final AppletTraceReportReq copy(String recordId, String miniAppId, String deviceId, String sdkVersion, String deviceOs, String screen, String netName, String userId) {
        Intrinsics.checkParameterIsNotNull(recordId, "recordId");
        Intrinsics.checkParameterIsNotNull(miniAppId, "miniAppId");
        Intrinsics.checkParameterIsNotNull(deviceId, "deviceId");
        Intrinsics.checkParameterIsNotNull(sdkVersion, "sdkVersion");
        Intrinsics.checkParameterIsNotNull(deviceOs, "deviceOs");
        Intrinsics.checkParameterIsNotNull(screen, "screen");
        Intrinsics.checkParameterIsNotNull(netName, "netName");
        Intrinsics.checkParameterIsNotNull(userId, "userId");
        return new AppletTraceReportReq(recordId, miniAppId, deviceId, sdkVersion, deviceOs, screen, netName, userId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppletTraceReportReq)) {
            return false;
        }
        AppletTraceReportReq appletTraceReportReq = (AppletTraceReportReq) other;
        return Intrinsics.areEqual(this.recordId, appletTraceReportReq.recordId) && Intrinsics.areEqual(this.miniAppId, appletTraceReportReq.miniAppId) && Intrinsics.areEqual(this.deviceId, appletTraceReportReq.deviceId) && Intrinsics.areEqual(this.sdkVersion, appletTraceReportReq.sdkVersion) && Intrinsics.areEqual(this.deviceOs, appletTraceReportReq.deviceOs) && Intrinsics.areEqual(this.screen, appletTraceReportReq.screen) && Intrinsics.areEqual(this.netName, appletTraceReportReq.netName) && Intrinsics.areEqual(this.userId, appletTraceReportReq.userId);
    }

    @Override // com.finogeeks.lib.applet.p012rest.model.BaseReq
    public void generateSign(String sdkSecret, String encryptionType) {
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        setTimestamp(System.currentTimeMillis());
        setSign(f.a(sdkSecret, encryptionType, "deviceId=" + this.deviceId, "deviceOs=" + this.deviceOs, "miniAppId=" + this.miniAppId, "netName=" + this.netName, "recordId=" + this.recordId, "screen=" + this.screen, "sdkVersion=" + this.sdkVersion, "timestamp=" + getTimestamp(), "userId=" + this.userId, "uuid=" + getUuid()));
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceOs() {
        return this.deviceOs;
    }

    public final String getMiniAppId() {
        return this.miniAppId;
    }

    public final String getNetName() {
        return this.netName;
    }

    public final String getRecordId() {
        return this.recordId;
    }

    public final String getScreen() {
        return this.screen;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.recordId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.miniAppId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.deviceId;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.sdkVersion;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.deviceOs;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.screen;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.netName;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.userId;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "AppletTraceReportReq(recordId=" + this.recordId + ", miniAppId=" + this.miniAppId + ", deviceId=" + this.deviceId + ", sdkVersion=" + this.sdkVersion + ", deviceOs=" + this.deviceOs + ", screen=" + this.screen + ", netName=" + this.netName + ", userId=" + this.userId + ")";
    }
}
