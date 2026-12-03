package com.finogeeks.lib.applet.p012rest.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameworkInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0001+BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\tHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000e\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000e¨\u0006,"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;", "", "sdkVer", "", "sdkPlat", "version", "downUrl", "downMd5", "sequence", "", "ftpkgUrl", "ftpkgSha256", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getDownMd5", "()Ljava/lang/String;", "getDownUrl", "getFtpkgSha256", "setFtpkgSha256", "(Ljava/lang/String;)V", "getFtpkgUrl", "setFtpkgUrl", "password", "getPassword", "setPassword", "getSdkPlat", "getSdkVer", "getSequence", "()I", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FrameworkInfo {
    public static final String FRAMEWORK_EMPTY_VERSION = "0.0.0";
    private final String downMd5;
    private final String downUrl;
    private String ftpkgSha256;
    private String ftpkgUrl;
    private String password;
    private final String sdkPlat;
    private final String sdkVer;
    private final int sequence;
    private final String version;

    public FrameworkInfo() {
        this(null, null, null, null, null, 0, null, null, 255, null);
    }

    public FrameworkInfo(String sdkVer, String sdkPlat, String version, String downUrl, String downMd5, int i, String str, String str2) {
        Intrinsics.checkParameterIsNotNull(sdkVer, "sdkVer");
        Intrinsics.checkParameterIsNotNull(sdkPlat, "sdkPlat");
        Intrinsics.checkParameterIsNotNull(version, "version");
        Intrinsics.checkParameterIsNotNull(downUrl, "downUrl");
        Intrinsics.checkParameterIsNotNull(downMd5, "downMd5");
        this.sdkVer = sdkVer;
        this.sdkPlat = sdkPlat;
        this.version = version;
        this.downUrl = downUrl;
        this.downMd5 = downMd5;
        this.sequence = i;
        this.ftpkgUrl = str;
        this.ftpkgSha256 = str2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSdkVer() {
        return this.sdkVer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSdkPlat() {
        return this.sdkPlat;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDownUrl() {
        return this.downUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDownMd5() {
        return this.downMd5;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSequence() {
        return this.sequence;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFtpkgUrl() {
        return this.ftpkgUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFtpkgSha256() {
        return this.ftpkgSha256;
    }

    public final FrameworkInfo copy(String sdkVer, String sdkPlat, String version, String downUrl, String downMd5, int sequence, String ftpkgUrl, String ftpkgSha256) {
        Intrinsics.checkParameterIsNotNull(sdkVer, "sdkVer");
        Intrinsics.checkParameterIsNotNull(sdkPlat, "sdkPlat");
        Intrinsics.checkParameterIsNotNull(version, "version");
        Intrinsics.checkParameterIsNotNull(downUrl, "downUrl");
        Intrinsics.checkParameterIsNotNull(downMd5, "downMd5");
        return new FrameworkInfo(sdkVer, sdkPlat, version, downUrl, downMd5, sequence, ftpkgUrl, ftpkgSha256);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrameworkInfo)) {
            return false;
        }
        FrameworkInfo frameworkInfo = (FrameworkInfo) other;
        return Intrinsics.areEqual(this.sdkVer, frameworkInfo.sdkVer) && Intrinsics.areEqual(this.sdkPlat, frameworkInfo.sdkPlat) && Intrinsics.areEqual(this.version, frameworkInfo.version) && Intrinsics.areEqual(this.downUrl, frameworkInfo.downUrl) && Intrinsics.areEqual(this.downMd5, frameworkInfo.downMd5) && this.sequence == frameworkInfo.sequence && Intrinsics.areEqual(this.ftpkgUrl, frameworkInfo.ftpkgUrl) && Intrinsics.areEqual(this.ftpkgSha256, frameworkInfo.ftpkgSha256);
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

    public final String getPassword() {
        return this.password;
    }

    public final String getSdkPlat() {
        return this.sdkPlat;
    }

    public final String getSdkVer() {
        return this.sdkVer;
    }

    public final int getSequence() {
        return this.sequence;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.sdkVer;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.sdkPlat;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.version;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.downUrl;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.downMd5;
        int iHashCode5 = (((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.sequence) * 31;
        String str6 = this.ftpkgUrl;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.ftpkgSha256;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final void setFtpkgSha256(String str) {
        this.ftpkgSha256 = str;
    }

    public final void setFtpkgUrl(String str) {
        this.ftpkgUrl = str;
    }

    public final void setPassword(String str) {
        this.password = str;
    }

    public String toString() {
        return "FrameworkInfo(sdkVer=" + this.sdkVer + ", sdkPlat=" + this.sdkPlat + ", version=" + this.version + ", downUrl=" + this.downUrl + ", downMd5=" + this.downMd5 + ", sequence=" + this.sequence + ", ftpkgUrl=" + this.ftpkgUrl + ", ftpkgSha256=" + this.ftpkgSha256 + ")";
    }

    public /* synthetic */ FrameworkInfo(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? -1 : i, (i2 & 64) != 0 ? "" : str6, (i2 & 128) == 0 ? str7 : "");
    }
}
