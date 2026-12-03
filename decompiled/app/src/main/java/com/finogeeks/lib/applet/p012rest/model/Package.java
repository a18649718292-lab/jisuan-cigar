package com.finogeeks.lib.applet.p012rest.model;

import com.google.gson.annotations.SerializedName;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinStoreApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\fHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0082\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0010\"\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0013R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0013R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010R \u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR \u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0013R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0010¨\u00063"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/Package;", "", "fileMd5", "", "fileUrl", "filename", "ftpkgUrl", "ftpkgSha256", "independent", "", "name", f.t, "", "root", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getFileMd5", "()Ljava/lang/String;", "getFileUrl", "setFileUrl", "(Ljava/lang/String;)V", "getFilename", "getFtpkgSha256", "setFtpkgSha256", "getFtpkgUrl", "setFtpkgUrl", "getIndependent", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getName", "getPages", "()Ljava/util/List;", "password", "getPassword", "setPassword", "getRoot", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/finogeeks/lib/applet/rest/model/Package;", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class Package {

    @SerializedName("fileMd5")
    private final String fileMd5;

    @SerializedName("fileUrl")
    private String fileUrl;

    @SerializedName("filename")
    private final String filename;

    @SerializedName("ftpkgSha256")
    private String ftpkgSha256;

    @SerializedName("ftpkgUrl")
    private String ftpkgUrl;

    @SerializedName("independent")
    private final Boolean independent;

    @SerializedName("name")
    private final String name;

    @SerializedName(f.t)
    private final List<String> pages;

    @SerializedName("password")
    private String password;

    @SerializedName("root")
    private final String root;

    public Package(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, List<String> list, String str7) {
        this.fileMd5 = str;
        this.fileUrl = str2;
        this.filename = str3;
        this.ftpkgUrl = str4;
        this.ftpkgSha256 = str5;
        this.independent = bool;
        this.name = str6;
        this.pages = list;
        this.root = str7;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFileMd5() {
        return this.fileMd5;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFileUrl() {
        return this.fileUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFilename() {
        return this.filename;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFtpkgUrl() {
        return this.ftpkgUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFtpkgSha256() {
        return this.ftpkgSha256;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIndependent() {
        return this.independent;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<String> component8() {
        return this.pages;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRoot() {
        return this.root;
    }

    public final Package copy(String fileMd5, String fileUrl, String filename, String ftpkgUrl, String ftpkgSha256, Boolean independent, String name, List<String> pages, String root) {
        return new Package(fileMd5, fileUrl, filename, ftpkgUrl, ftpkgSha256, independent, name, pages, root);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Package)) {
            return false;
        }
        Package r3 = (Package) other;
        return Intrinsics.areEqual(this.fileMd5, r3.fileMd5) && Intrinsics.areEqual(this.fileUrl, r3.fileUrl) && Intrinsics.areEqual(this.filename, r3.filename) && Intrinsics.areEqual(this.ftpkgUrl, r3.ftpkgUrl) && Intrinsics.areEqual(this.ftpkgSha256, r3.ftpkgSha256) && Intrinsics.areEqual(this.independent, r3.independent) && Intrinsics.areEqual(this.name, r3.name) && Intrinsics.areEqual(this.pages, r3.pages) && Intrinsics.areEqual(this.root, r3.root);
    }

    public final String getFileMd5() {
        return this.fileMd5;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final String getFilename() {
        return this.filename;
    }

    public final String getFtpkgSha256() {
        return this.ftpkgSha256;
    }

    public final String getFtpkgUrl() {
        return this.ftpkgUrl;
    }

    public final Boolean getIndependent() {
        return this.independent;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getPages() {
        return this.pages;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getRoot() {
        return this.root;
    }

    public int hashCode() {
        String str = this.fileMd5;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.fileUrl;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.filename;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.ftpkgUrl;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.ftpkgSha256;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Boolean bool = this.independent;
        int iHashCode6 = (iHashCode5 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str6 = this.name;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        List<String> list = this.pages;
        int iHashCode8 = (iHashCode7 + (list != null ? list.hashCode() : 0)) * 31;
        String str7 = this.root;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public final void setFileUrl(String str) {
        this.fileUrl = str;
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
        return "Package(fileMd5=" + this.fileMd5 + ", fileUrl=" + this.fileUrl + ", filename=" + this.filename + ", ftpkgUrl=" + this.ftpkgUrl + ", ftpkgSha256=" + this.ftpkgSha256 + ", independent=" + this.independent + ", name=" + this.name + ", pages=" + this.pages + ", root=" + this.root + ")";
    }
}
