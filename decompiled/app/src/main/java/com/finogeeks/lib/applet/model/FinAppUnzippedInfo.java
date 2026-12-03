package com.finogeeks.lib.applet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinAppUnzippedInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003JG\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/finogeeks/lib/applet/model/FinAppUnzippedInfo;", "", "appId", "", "appType", "appVersion", "appMd5", "appFtpkgSha256", "isSubpackagesLoad", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getAppFtpkgSha256", "()Ljava/lang/String;", "getAppId", "getAppMd5", "getAppType", "getAppVersion", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FinAppUnzippedInfo {
    private final String appFtpkgSha256;
    private final String appId;
    private final String appMd5;
    private final String appType;
    private final String appVersion;
    private final boolean isSubpackagesLoad;

    public FinAppUnzippedInfo(String appId, String appType, String appVersion, String appMd5, String str, boolean z) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(appType, "appType");
        Intrinsics.checkParameterIsNotNull(appVersion, "appVersion");
        Intrinsics.checkParameterIsNotNull(appMd5, "appMd5");
        this.appId = appId;
        this.appType = appType;
        this.appVersion = appVersion;
        this.appMd5 = appMd5;
        this.appFtpkgSha256 = str;
        this.isSubpackagesLoad = z;
    }

    public static /* synthetic */ FinAppUnzippedInfo copy$default(FinAppUnzippedInfo finAppUnzippedInfo, String str, String str2, String str3, String str4, String str5, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = finAppUnzippedInfo.appId;
        }
        if ((i & 2) != 0) {
            str2 = finAppUnzippedInfo.appType;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = finAppUnzippedInfo.appVersion;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = finAppUnzippedInfo.appMd5;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = finAppUnzippedInfo.appFtpkgSha256;
        }
        String str9 = str5;
        if ((i & 32) != 0) {
            z = finAppUnzippedInfo.isSubpackagesLoad;
        }
        return finAppUnzippedInfo.copy(str, str6, str7, str8, str9, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppType() {
        return this.appType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppMd5() {
        return this.appMd5;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAppFtpkgSha256() {
        return this.appFtpkgSha256;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsSubpackagesLoad() {
        return this.isSubpackagesLoad;
    }

    public final FinAppUnzippedInfo copy(String appId, String appType, String appVersion, String appMd5, String appFtpkgSha256, boolean isSubpackagesLoad) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(appType, "appType");
        Intrinsics.checkParameterIsNotNull(appVersion, "appVersion");
        Intrinsics.checkParameterIsNotNull(appMd5, "appMd5");
        return new FinAppUnzippedInfo(appId, appType, appVersion, appMd5, appFtpkgSha256, isSubpackagesLoad);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinAppUnzippedInfo)) {
            return false;
        }
        FinAppUnzippedInfo finAppUnzippedInfo = (FinAppUnzippedInfo) other;
        return Intrinsics.areEqual(this.appId, finAppUnzippedInfo.appId) && Intrinsics.areEqual(this.appType, finAppUnzippedInfo.appType) && Intrinsics.areEqual(this.appVersion, finAppUnzippedInfo.appVersion) && Intrinsics.areEqual(this.appMd5, finAppUnzippedInfo.appMd5) && Intrinsics.areEqual(this.appFtpkgSha256, finAppUnzippedInfo.appFtpkgSha256) && this.isSubpackagesLoad == finAppUnzippedInfo.isSubpackagesLoad;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.appType;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.appVersion;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.appMd5;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.appFtpkgSha256;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        boolean z = this.isSubpackagesLoad;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode5 + r1;
    }

    public final boolean isSubpackagesLoad() {
        return this.isSubpackagesLoad;
    }

    public String toString() {
        return "FinAppUnzippedInfo(appId=" + this.appId + ", appType=" + this.appType + ", appVersion=" + this.appVersion + ", appMd5=" + this.appMd5 + ", appFtpkgSha256=" + this.appFtpkgSha256 + ", isSubpackagesLoad=" + this.isSubpackagesLoad + ")";
    }
}
