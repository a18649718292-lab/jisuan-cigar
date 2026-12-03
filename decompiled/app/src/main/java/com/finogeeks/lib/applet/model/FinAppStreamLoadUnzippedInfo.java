package com.finogeeks.lib.applet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinAppUnzippedInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/finogeeks/lib/applet/model/FinAppStreamLoadUnzippedInfo;", "", "appId", "", "packName", "appType", "appVersion", "appMd5", "appFtpkgSha256", "isSubpackagesLoad", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getAppFtpkgSha256", "()Ljava/lang/String;", "getAppId", "getAppMd5", "getAppType", "getAppVersion", "()Z", "getPackName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FinAppStreamLoadUnzippedInfo {
    private final String appFtpkgSha256;
    private final String appId;
    private final String appMd5;
    private final String appType;
    private final String appVersion;
    private final boolean isSubpackagesLoad;
    private final String packName;

    public FinAppStreamLoadUnzippedInfo(String appId, String packName, String appType, String appVersion, String appMd5, String appFtpkgSha256, boolean z) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(packName, "packName");
        Intrinsics.checkParameterIsNotNull(appType, "appType");
        Intrinsics.checkParameterIsNotNull(appVersion, "appVersion");
        Intrinsics.checkParameterIsNotNull(appMd5, "appMd5");
        Intrinsics.checkParameterIsNotNull(appFtpkgSha256, "appFtpkgSha256");
        this.appId = appId;
        this.packName = packName;
        this.appType = appType;
        this.appVersion = appVersion;
        this.appMd5 = appMd5;
        this.appFtpkgSha256 = appFtpkgSha256;
        this.isSubpackagesLoad = z;
    }

    public static /* synthetic */ FinAppStreamLoadUnzippedInfo copy$default(FinAppStreamLoadUnzippedInfo finAppStreamLoadUnzippedInfo, String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = finAppStreamLoadUnzippedInfo.appId;
        }
        if ((i & 2) != 0) {
            str2 = finAppStreamLoadUnzippedInfo.packName;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = finAppStreamLoadUnzippedInfo.appType;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = finAppStreamLoadUnzippedInfo.appVersion;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = finAppStreamLoadUnzippedInfo.appMd5;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = finAppStreamLoadUnzippedInfo.appFtpkgSha256;
        }
        String str11 = str6;
        if ((i & 64) != 0) {
            z = finAppStreamLoadUnzippedInfo.isSubpackagesLoad;
        }
        return finAppStreamLoadUnzippedInfo.copy(str, str7, str8, str9, str10, str11, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackName() {
        return this.packName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppType() {
        return this.appType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAppMd5() {
        return this.appMd5;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAppFtpkgSha256() {
        return this.appFtpkgSha256;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsSubpackagesLoad() {
        return this.isSubpackagesLoad;
    }

    public final FinAppStreamLoadUnzippedInfo copy(String appId, String packName, String appType, String appVersion, String appMd5, String appFtpkgSha256, boolean isSubpackagesLoad) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(packName, "packName");
        Intrinsics.checkParameterIsNotNull(appType, "appType");
        Intrinsics.checkParameterIsNotNull(appVersion, "appVersion");
        Intrinsics.checkParameterIsNotNull(appMd5, "appMd5");
        Intrinsics.checkParameterIsNotNull(appFtpkgSha256, "appFtpkgSha256");
        return new FinAppStreamLoadUnzippedInfo(appId, packName, appType, appVersion, appMd5, appFtpkgSha256, isSubpackagesLoad);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinAppStreamLoadUnzippedInfo)) {
            return false;
        }
        FinAppStreamLoadUnzippedInfo finAppStreamLoadUnzippedInfo = (FinAppStreamLoadUnzippedInfo) other;
        return Intrinsics.areEqual(this.appId, finAppStreamLoadUnzippedInfo.appId) && Intrinsics.areEqual(this.packName, finAppStreamLoadUnzippedInfo.packName) && Intrinsics.areEqual(this.appType, finAppStreamLoadUnzippedInfo.appType) && Intrinsics.areEqual(this.appVersion, finAppStreamLoadUnzippedInfo.appVersion) && Intrinsics.areEqual(this.appMd5, finAppStreamLoadUnzippedInfo.appMd5) && Intrinsics.areEqual(this.appFtpkgSha256, finAppStreamLoadUnzippedInfo.appFtpkgSha256) && this.isSubpackagesLoad == finAppStreamLoadUnzippedInfo.isSubpackagesLoad;
    }

    public final String getAppFtpkgSha256() {
        return this.appFtpkgSha256;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppMd5() {
        return this.appMd5;
    }

    public final String getAppType() {
        return this.appType;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getPackName() {
        return this.packName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.packName;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.appType;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.appVersion;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.appMd5;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.appFtpkgSha256;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        boolean z = this.isSubpackagesLoad;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode6 + r1;
    }

    public final boolean isSubpackagesLoad() {
        return this.isSubpackagesLoad;
    }

    public String toString() {
        return "FinAppStreamLoadUnzippedInfo(appId=" + this.appId + ", packName=" + this.packName + ", appType=" + this.appType + ", appVersion=" + this.appVersion + ", appMd5=" + this.appMd5 + ", appFtpkgSha256=" + this.appFtpkgSha256 + ", isSubpackagesLoad=" + this.isSubpackagesLoad + ")";
    }
}
