package com.finogeeks.lib.applet.p012rest.model;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinStoreApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u001b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003Je\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006&"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/SourceFile;", "", "name", "", ImagesContract.URL, "fileMd5", "packages", "", "Lcom/finogeeks/lib/applet/rest/model/Package;", "packageConfig", "Lcom/finogeeks/lib/applet/rest/model/PackageConfig;", "ftpkgUrl", "ftpkgSha256", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/finogeeks/lib/applet/rest/model/PackageConfig;Ljava/lang/String;Ljava/lang/String;)V", "getFileMd5", "()Ljava/lang/String;", "getFtpkgSha256", "getFtpkgUrl", "getName", "getPackageConfig", "()Lcom/finogeeks/lib/applet/rest/model/PackageConfig;", "getPackages", "()Ljava/util/List;", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class SourceFile {

    @SerializedName("fileMd5")
    private final String fileMd5;

    @SerializedName("ftpkgSha256")
    private final String ftpkgSha256;

    @SerializedName("ftpkgUrl")
    private final String ftpkgUrl;

    @SerializedName("name")
    private final String name;

    @SerializedName("packageConfig")
    private final PackageConfig packageConfig;

    @SerializedName("packages")
    private final List<Package> packages;

    @SerializedName(ImagesContract.URL)
    private final String url;

    public SourceFile(String str, String str2, String str3, List<Package> list, PackageConfig packageConfig, String str4, String str5) {
        this.name = str;
        this.url = str2;
        this.fileMd5 = str3;
        this.packages = list;
        this.packageConfig = packageConfig;
        this.ftpkgUrl = str4;
        this.ftpkgSha256 = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SourceFile copy$default(SourceFile sourceFile, String str, String str2, String str3, List list, PackageConfig packageConfig, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sourceFile.name;
        }
        if ((i & 2) != 0) {
            str2 = sourceFile.url;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = sourceFile.fileMd5;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            list = sourceFile.packages;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            packageConfig = sourceFile.packageConfig;
        }
        PackageConfig packageConfig2 = packageConfig;
        if ((i & 32) != 0) {
            str4 = sourceFile.ftpkgUrl;
        }
        String str8 = str4;
        if ((i & 64) != 0) {
            str5 = sourceFile.ftpkgSha256;
        }
        return sourceFile.copy(str, str6, str7, list2, packageConfig2, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFileMd5() {
        return this.fileMd5;
    }

    public final List<Package> component4() {
        return this.packages;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PackageConfig getPackageConfig() {
        return this.packageConfig;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFtpkgUrl() {
        return this.ftpkgUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFtpkgSha256() {
        return this.ftpkgSha256;
    }

    public final SourceFile copy(String name, String url, String fileMd5, List<Package> packages, PackageConfig packageConfig, String ftpkgUrl, String ftpkgSha256) {
        return new SourceFile(name, url, fileMd5, packages, packageConfig, ftpkgUrl, ftpkgSha256);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SourceFile)) {
            return false;
        }
        SourceFile sourceFile = (SourceFile) other;
        return Intrinsics.areEqual(this.name, sourceFile.name) && Intrinsics.areEqual(this.url, sourceFile.url) && Intrinsics.areEqual(this.fileMd5, sourceFile.fileMd5) && Intrinsics.areEqual(this.packages, sourceFile.packages) && Intrinsics.areEqual(this.packageConfig, sourceFile.packageConfig) && Intrinsics.areEqual(this.ftpkgUrl, sourceFile.ftpkgUrl) && Intrinsics.areEqual(this.ftpkgSha256, sourceFile.ftpkgSha256);
    }

    public final String getFileMd5() {
        return this.fileMd5;
    }

    public final String getFtpkgSha256() {
        return this.ftpkgSha256;
    }

    public final String getFtpkgUrl() {
        return this.ftpkgUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final PackageConfig getPackageConfig() {
        return this.packageConfig;
    }

    public final List<Package> getPackages() {
        return this.packages;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.fileMd5;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        List<Package> list = this.packages;
        int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        PackageConfig packageConfig = this.packageConfig;
        int iHashCode5 = (iHashCode4 + (packageConfig != null ? packageConfig.hashCode() : 0)) * 31;
        String str4 = this.ftpkgUrl;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.ftpkgSha256;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "SourceFile(name=" + this.name + ", url=" + this.url + ", fileMd5=" + this.fileMd5 + ", packages=" + this.packages + ", packageConfig=" + this.packageConfig + ", ftpkgUrl=" + this.ftpkgUrl + ", ftpkgSha256=" + this.ftpkgSha256 + ")";
    }
}
