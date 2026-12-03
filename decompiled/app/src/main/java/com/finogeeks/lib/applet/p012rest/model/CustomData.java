package com.finogeeks.lib.applet.p012rest.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinStoreApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0003Jk\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R \u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015¨\u0006)"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/CustomData;", "", "detailDescription", "", "sourceFile", "", "Lcom/finogeeks/lib/applet/rest/model/SourceFile;", "versionDescription", "appRuntimeDomain", "Lcom/finogeeks/lib/applet/rest/model/AppRuntimeDomain;", "menuInfo", "Lcom/finogeeks/lib/applet/rest/model/MenuInfo;", "menuInfoV2", "apiInfo", "Lcom/finogeeks/lib/applet/rest/model/Api;", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/finogeeks/lib/applet/rest/model/AppRuntimeDomain;Lcom/finogeeks/lib/applet/rest/model/MenuInfo;Lcom/finogeeks/lib/applet/rest/model/MenuInfo;Ljava/util/List;)V", "getApiInfo", "()Ljava/util/List;", "getAppRuntimeDomain", "()Lcom/finogeeks/lib/applet/rest/model/AppRuntimeDomain;", "getDetailDescription", "()Ljava/lang/String;", "getMenuInfo", "()Lcom/finogeeks/lib/applet/rest/model/MenuInfo;", "getMenuInfoV2", "getSourceFile", "getVersionDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class CustomData {

    @SerializedName("apiInfo")
    private final List<Api> apiInfo;

    @SerializedName("appRuntimeDomain")
    private final AppRuntimeDomain appRuntimeDomain;

    @SerializedName("detailDescription")
    private final String detailDescription;

    @SerializedName("menuInfo")
    private final MenuInfo menuInfo;

    @SerializedName("menuInfoV2")
    private final MenuInfo menuInfoV2;

    @SerializedName("sourceFile")
    private final List<SourceFile> sourceFile;

    @SerializedName("versionDescription")
    private final String versionDescription;

    public CustomData(String str, List<SourceFile> list, String str2, AppRuntimeDomain appRuntimeDomain, MenuInfo menuInfo, MenuInfo menuInfo2, List<Api> list2) {
        this.detailDescription = str;
        this.sourceFile = list;
        this.versionDescription = str2;
        this.appRuntimeDomain = appRuntimeDomain;
        this.menuInfo = menuInfo;
        this.menuInfoV2 = menuInfo2;
        this.apiInfo = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomData copy$default(CustomData customData, String str, List list, String str2, AppRuntimeDomain appRuntimeDomain, MenuInfo menuInfo, MenuInfo menuInfo2, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customData.detailDescription;
        }
        if ((i & 2) != 0) {
            list = customData.sourceFile;
        }
        List list3 = list;
        if ((i & 4) != 0) {
            str2 = customData.versionDescription;
        }
        String str3 = str2;
        if ((i & 8) != 0) {
            appRuntimeDomain = customData.appRuntimeDomain;
        }
        AppRuntimeDomain appRuntimeDomain2 = appRuntimeDomain;
        if ((i & 16) != 0) {
            menuInfo = customData.menuInfo;
        }
        MenuInfo menuInfo3 = menuInfo;
        if ((i & 32) != 0) {
            menuInfo2 = customData.menuInfoV2;
        }
        MenuInfo menuInfo4 = menuInfo2;
        if ((i & 64) != 0) {
            list2 = customData.apiInfo;
        }
        return customData.copy(str, list3, str3, appRuntimeDomain2, menuInfo3, menuInfo4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDetailDescription() {
        return this.detailDescription;
    }

    public final List<SourceFile> component2() {
        return this.sourceFile;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVersionDescription() {
        return this.versionDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AppRuntimeDomain getAppRuntimeDomain() {
        return this.appRuntimeDomain;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MenuInfo getMenuInfo() {
        return this.menuInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MenuInfo getMenuInfoV2() {
        return this.menuInfoV2;
    }

    public final List<Api> component7() {
        return this.apiInfo;
    }

    public final CustomData copy(String detailDescription, List<SourceFile> sourceFile, String versionDescription, AppRuntimeDomain appRuntimeDomain, MenuInfo menuInfo, MenuInfo menuInfoV2, List<Api> apiInfo) {
        return new CustomData(detailDescription, sourceFile, versionDescription, appRuntimeDomain, menuInfo, menuInfoV2, apiInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomData)) {
            return false;
        }
        CustomData customData = (CustomData) other;
        return Intrinsics.areEqual(this.detailDescription, customData.detailDescription) && Intrinsics.areEqual(this.sourceFile, customData.sourceFile) && Intrinsics.areEqual(this.versionDescription, customData.versionDescription) && Intrinsics.areEqual(this.appRuntimeDomain, customData.appRuntimeDomain) && Intrinsics.areEqual(this.menuInfo, customData.menuInfo) && Intrinsics.areEqual(this.menuInfoV2, customData.menuInfoV2) && Intrinsics.areEqual(this.apiInfo, customData.apiInfo);
    }

    public final List<Api> getApiInfo() {
        return this.apiInfo;
    }

    public final AppRuntimeDomain getAppRuntimeDomain() {
        return this.appRuntimeDomain;
    }

    public final String getDetailDescription() {
        return this.detailDescription;
    }

    public final MenuInfo getMenuInfo() {
        return this.menuInfo;
    }

    public final MenuInfo getMenuInfoV2() {
        return this.menuInfoV2;
    }

    public final List<SourceFile> getSourceFile() {
        return this.sourceFile;
    }

    public final String getVersionDescription() {
        return this.versionDescription;
    }

    public int hashCode() {
        String str = this.detailDescription;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<SourceFile> list = this.sourceFile;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.versionDescription;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        AppRuntimeDomain appRuntimeDomain = this.appRuntimeDomain;
        int iHashCode4 = (iHashCode3 + (appRuntimeDomain != null ? appRuntimeDomain.hashCode() : 0)) * 31;
        MenuInfo menuInfo = this.menuInfo;
        int iHashCode5 = (iHashCode4 + (menuInfo != null ? menuInfo.hashCode() : 0)) * 31;
        MenuInfo menuInfo2 = this.menuInfoV2;
        int iHashCode6 = (iHashCode5 + (menuInfo2 != null ? menuInfo2.hashCode() : 0)) * 31;
        List<Api> list2 = this.apiInfo;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "CustomData(detailDescription=" + this.detailDescription + ", sourceFile=" + this.sourceFile + ", versionDescription=" + this.versionDescription + ", appRuntimeDomain=" + this.appRuntimeDomain + ", menuInfo=" + this.menuInfo + ", menuInfoV2=" + this.menuInfoV2 + ", apiInfo=" + this.apiInfo + ")";
    }
}
