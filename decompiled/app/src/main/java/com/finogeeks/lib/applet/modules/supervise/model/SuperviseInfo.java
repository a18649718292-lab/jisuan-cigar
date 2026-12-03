package com.finogeeks.lib.applet.modules.supervise.model;

import com.huawei.hms.mlsdk.common.MLApplicationSetting;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SuperviseInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0002\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¹\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014¨\u00069"}, d2 = {"Lcom/finogeeks/lib/applet/modules/supervise/model/SuperviseInfo;", "", "systemVersion", "", "idfv", "imei", "udid", "registerMobile", "actualMobile", "publicIp", "publicPort", "macAddress", "innerIp", "imsi", "iccid", MLApplicationSetting.BundleKeyConstants.AppInfo.APP_NAME, "appVersion", "bundleId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActualMobile", "()Ljava/lang/String;", "getAppName", "getAppVersion", "getBundleId", "getIccid", "getIdfv", "getImei", "getImsi", "getInnerIp", "getMacAddress", "getPublicIp", "getPublicPort", "getRegisterMobile", "getSystemVersion", "getUdid", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class SuperviseInfo {
    private final String actualMobile;
    private final String appName;
    private final String appVersion;
    private final String bundleId;
    private final String iccid;
    private final String idfv;
    private final String imei;
    private final String imsi;
    private final String innerIp;
    private final String macAddress;
    private final String publicIp;
    private final String publicPort;
    private final String registerMobile;
    private final String systemVersion;
    private final String udid;

    public SuperviseInfo(String systemVersion, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String bundleId) {
        Intrinsics.checkParameterIsNotNull(systemVersion, "systemVersion");
        Intrinsics.checkParameterIsNotNull(bundleId, "bundleId");
        this.systemVersion = systemVersion;
        this.idfv = str;
        this.imei = str2;
        this.udid = str3;
        this.registerMobile = str4;
        this.actualMobile = str5;
        this.publicIp = str6;
        this.publicPort = str7;
        this.macAddress = str8;
        this.innerIp = str9;
        this.imsi = str10;
        this.iccid = str11;
        this.appName = str12;
        this.appVersion = str13;
        this.bundleId = bundleId;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSystemVersion() {
        return this.systemVersion;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getInnerIp() {
        return this.innerIp;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getImsi() {
        return this.imsi;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getIccid() {
        return this.iccid;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getBundleId() {
        return this.bundleId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIdfv() {
        return this.idfv;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImei() {
        return this.imei;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUdid() {
        return this.udid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRegisterMobile() {
        return this.registerMobile;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getActualMobile() {
        return this.actualMobile;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPublicIp() {
        return this.publicIp;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPublicPort() {
        return this.publicPort;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMacAddress() {
        return this.macAddress;
    }

    public final SuperviseInfo copy(String systemVersion, String idfv, String imei, String udid, String registerMobile, String actualMobile, String publicIp, String publicPort, String macAddress, String innerIp, String imsi, String iccid, String appName, String appVersion, String bundleId) {
        Intrinsics.checkParameterIsNotNull(systemVersion, "systemVersion");
        Intrinsics.checkParameterIsNotNull(bundleId, "bundleId");
        return new SuperviseInfo(systemVersion, idfv, imei, udid, registerMobile, actualMobile, publicIp, publicPort, macAddress, innerIp, imsi, iccid, appName, appVersion, bundleId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuperviseInfo)) {
            return false;
        }
        SuperviseInfo superviseInfo = (SuperviseInfo) other;
        return Intrinsics.areEqual(this.systemVersion, superviseInfo.systemVersion) && Intrinsics.areEqual(this.idfv, superviseInfo.idfv) && Intrinsics.areEqual(this.imei, superviseInfo.imei) && Intrinsics.areEqual(this.udid, superviseInfo.udid) && Intrinsics.areEqual(this.registerMobile, superviseInfo.registerMobile) && Intrinsics.areEqual(this.actualMobile, superviseInfo.actualMobile) && Intrinsics.areEqual(this.publicIp, superviseInfo.publicIp) && Intrinsics.areEqual(this.publicPort, superviseInfo.publicPort) && Intrinsics.areEqual(this.macAddress, superviseInfo.macAddress) && Intrinsics.areEqual(this.innerIp, superviseInfo.innerIp) && Intrinsics.areEqual(this.imsi, superviseInfo.imsi) && Intrinsics.areEqual(this.iccid, superviseInfo.iccid) && Intrinsics.areEqual(this.appName, superviseInfo.appName) && Intrinsics.areEqual(this.appVersion, superviseInfo.appVersion) && Intrinsics.areEqual(this.bundleId, superviseInfo.bundleId);
    }

    public final String getActualMobile() {
        return this.actualMobile;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getBundleId() {
        return this.bundleId;
    }

    public final String getIccid() {
        return this.iccid;
    }

    public final String getIdfv() {
        return this.idfv;
    }

    public final String getImei() {
        return this.imei;
    }

    public final String getImsi() {
        return this.imsi;
    }

    public final String getInnerIp() {
        return this.innerIp;
    }

    public final String getMacAddress() {
        return this.macAddress;
    }

    public final String getPublicIp() {
        return this.publicIp;
    }

    public final String getPublicPort() {
        return this.publicPort;
    }

    public final String getRegisterMobile() {
        return this.registerMobile;
    }

    public final String getSystemVersion() {
        return this.systemVersion;
    }

    public final String getUdid() {
        return this.udid;
    }

    public int hashCode() {
        String str = this.systemVersion;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.idfv;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.imei;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.udid;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.registerMobile;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.actualMobile;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.publicIp;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.publicPort;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.macAddress;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.innerIp;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.imsi;
        int iHashCode11 = (iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.iccid;
        int iHashCode12 = (iHashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.appName;
        int iHashCode13 = (iHashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.appVersion;
        int iHashCode14 = (iHashCode13 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.bundleId;
        return iHashCode14 + (str15 != null ? str15.hashCode() : 0);
    }

    public String toString() {
        return "SuperviseInfo(systemVersion=" + this.systemVersion + ", idfv=" + this.idfv + ", imei=" + this.imei + ", udid=" + this.udid + ", registerMobile=" + this.registerMobile + ", actualMobile=" + this.actualMobile + ", publicIp=" + this.publicIp + ", publicPort=" + this.publicPort + ", macAddress=" + this.macAddress + ", innerIp=" + this.innerIp + ", imsi=" + this.imsi + ", iccid=" + this.iccid + ", appName=" + this.appName + ", appVersion=" + this.appVersion + ", bundleId=" + this.bundleId + ")";
    }
}
