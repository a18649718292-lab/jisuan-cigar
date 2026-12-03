package com.finogeeks.lib.applet.sdk.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchAppletInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/model/FetchFrameworkInfo;", "", "version", "", "downUrl", "downMd5", "ftpkgUrl", "ftpkgSha256", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDownMd5", "()Ljava/lang/String;", "getDownUrl", "getFtpkgSha256", "getFtpkgUrl", "getVersion", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FetchFrameworkInfo {
    private final String downMd5;
    private final String downUrl;
    private final String ftpkgSha256;
    private final String ftpkgUrl;
    private final String version;

    public FetchFrameworkInfo(String version, String downUrl, String downMd5, String ftpkgUrl, String ftpkgSha256) {
        Intrinsics.checkParameterIsNotNull(version, "version");
        Intrinsics.checkParameterIsNotNull(downUrl, "downUrl");
        Intrinsics.checkParameterIsNotNull(downMd5, "downMd5");
        Intrinsics.checkParameterIsNotNull(ftpkgUrl, "ftpkgUrl");
        Intrinsics.checkParameterIsNotNull(ftpkgSha256, "ftpkgSha256");
        this.version = version;
        this.downUrl = downUrl;
        this.downMd5 = downMd5;
        this.ftpkgUrl = ftpkgUrl;
        this.ftpkgSha256 = ftpkgSha256;
    }

    public static /* synthetic */ FetchFrameworkInfo copy$default(FetchFrameworkInfo fetchFrameworkInfo, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fetchFrameworkInfo.version;
        }
        if ((i & 2) != 0) {
            str2 = fetchFrameworkInfo.downUrl;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = fetchFrameworkInfo.downMd5;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = fetchFrameworkInfo.ftpkgUrl;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = fetchFrameworkInfo.ftpkgSha256;
        }
        return fetchFrameworkInfo.copy(str, str6, str7, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDownUrl() {
        return this.downUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDownMd5() {
        return this.downMd5;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFtpkgUrl() {
        return this.ftpkgUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFtpkgSha256() {
        return this.ftpkgSha256;
    }

    public final FetchFrameworkInfo copy(String version, String downUrl, String downMd5, String ftpkgUrl, String ftpkgSha256) {
        Intrinsics.checkParameterIsNotNull(version, "version");
        Intrinsics.checkParameterIsNotNull(downUrl, "downUrl");
        Intrinsics.checkParameterIsNotNull(downMd5, "downMd5");
        Intrinsics.checkParameterIsNotNull(ftpkgUrl, "ftpkgUrl");
        Intrinsics.checkParameterIsNotNull(ftpkgSha256, "ftpkgSha256");
        return new FetchFrameworkInfo(version, downUrl, downMd5, ftpkgUrl, ftpkgSha256);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchFrameworkInfo)) {
            return false;
        }
        FetchFrameworkInfo fetchFrameworkInfo = (FetchFrameworkInfo) other;
        return Intrinsics.areEqual(this.version, fetchFrameworkInfo.version) && Intrinsics.areEqual(this.downUrl, fetchFrameworkInfo.downUrl) && Intrinsics.areEqual(this.downMd5, fetchFrameworkInfo.downMd5) && Intrinsics.areEqual(this.ftpkgUrl, fetchFrameworkInfo.ftpkgUrl) && Intrinsics.areEqual(this.ftpkgSha256, fetchFrameworkInfo.ftpkgSha256);
    }

    public final String getDownMd5() {
        return this.downMd5;
    }

    public final String getDownUrl() {
        return this.downUrl;
    }

    public final String getFtpkgSha256() {
        return this.ftpkgSha256;
    }

    public final String getFtpkgUrl() {
        return this.ftpkgUrl;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.version;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.downUrl;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.downMd5;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.ftpkgUrl;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.ftpkgSha256;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "FetchFrameworkInfo(version=" + this.version + ", downUrl=" + this.downUrl + ", downMd5=" + this.downMd5 + ", ftpkgUrl=" + this.ftpkgUrl + ", ftpkgSha256=" + this.ftpkgSha256 + ")";
    }
}
