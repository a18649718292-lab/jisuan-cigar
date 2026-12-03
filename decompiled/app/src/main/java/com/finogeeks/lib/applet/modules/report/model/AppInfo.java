package com.finogeeks.lib.applet.modules.report.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrivateReport.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/AppInfo;", "", "app_id", "", "name", "app_version", "sdk_key", "sdk_version", "finger", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApp_id", "()Ljava/lang/String;", "getApp_version", "getFinger", "getName", "getSdk_key", "getSdk_version", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppInfo {
    private final String app_id;
    private final String app_version;
    private final String finger;
    private final String name;
    private final String sdk_key;
    private final String sdk_version;

    public AppInfo(String app_id, String name, String app_version, String sdk_key, String sdk_version, String finger) {
        Intrinsics.checkParameterIsNotNull(app_id, "app_id");
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(app_version, "app_version");
        Intrinsics.checkParameterIsNotNull(sdk_key, "sdk_key");
        Intrinsics.checkParameterIsNotNull(sdk_version, "sdk_version");
        Intrinsics.checkParameterIsNotNull(finger, "finger");
        this.app_id = app_id;
        this.name = name;
        this.app_version = app_version;
        this.sdk_key = sdk_key;
        this.sdk_version = sdk_version;
        this.finger = finger;
    }

    public static /* synthetic */ AppInfo copy$default(AppInfo appInfo, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appInfo.app_id;
        }
        if ((i & 2) != 0) {
            str2 = appInfo.name;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = appInfo.app_version;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = appInfo.sdk_key;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = appInfo.sdk_version;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = appInfo.finger;
        }
        return appInfo.copy(str, str7, str8, str9, str10, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApp_id() {
        return this.app_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getApp_version() {
        return this.app_version;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSdk_key() {
        return this.sdk_key;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSdk_version() {
        return this.sdk_version;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFinger() {
        return this.finger;
    }

    public final AppInfo copy(String app_id, String name, String app_version, String sdk_key, String sdk_version, String finger) {
        Intrinsics.checkParameterIsNotNull(app_id, "app_id");
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(app_version, "app_version");
        Intrinsics.checkParameterIsNotNull(sdk_key, "sdk_key");
        Intrinsics.checkParameterIsNotNull(sdk_version, "sdk_version");
        Intrinsics.checkParameterIsNotNull(finger, "finger");
        return new AppInfo(app_id, name, app_version, sdk_key, sdk_version, finger);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppInfo)) {
            return false;
        }
        AppInfo appInfo = (AppInfo) other;
        return Intrinsics.areEqual(this.app_id, appInfo.app_id) && Intrinsics.areEqual(this.name, appInfo.name) && Intrinsics.areEqual(this.app_version, appInfo.app_version) && Intrinsics.areEqual(this.sdk_key, appInfo.sdk_key) && Intrinsics.areEqual(this.sdk_version, appInfo.sdk_version) && Intrinsics.areEqual(this.finger, appInfo.finger);
    }

    public final String getApp_id() {
        return this.app_id;
    }

    public final String getApp_version() {
        return this.app_version;
    }

    public final String getFinger() {
        return this.finger;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSdk_key() {
        return this.sdk_key;
    }

    public final String getSdk_version() {
        return this.sdk_version;
    }

    public int hashCode() {
        String str = this.app_id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.app_version;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.sdk_key;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.sdk_version;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.finger;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "AppInfo(app_id=" + this.app_id + ", name=" + this.name + ", app_version=" + this.app_version + ", sdk_key=" + this.sdk_key + ", sdk_version=" + this.sdk_version + ", finger=" + this.finger + ")";
    }
}
