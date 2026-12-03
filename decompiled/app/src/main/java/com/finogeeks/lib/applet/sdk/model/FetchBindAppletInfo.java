package com.finogeeks.lib.applet.sdk.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SearchApplet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÂ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003JY\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010)\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0007HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R$\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001bR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0011R\u0012\u0010\u0006\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/model/FetchBindAppletInfo;", "", "miniAppId", "", "name", "appClass", "tmpStatus", "", "desc", "detailDesc", "logo", "isForbidden", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "value", "apiServer", "getApiServer", "()Ljava/lang/String;", "setApiServer$finapplet_release", "(Ljava/lang/String;)V", "getAppClass", "getDesc", "getDetailDesc", "displayStatus", "Lcom/finogeeks/lib/applet/sdk/model/AppletStatus;", "getDisplayStatus", "()Lcom/finogeeks/lib/applet/sdk/model/AppletStatus;", "()Z", "getLogo", "setLogo", "getMiniAppId", "getName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FetchBindAppletInfo {
    private String apiServer;
    private final String appClass;
    private final String desc;
    private final String detailDesc;
    private final boolean isForbidden;
    private String logo;
    private final String miniAppId;
    private final String name;

    @SerializedName("displayStatus")
    private int tmpStatus;

    public FetchBindAppletInfo(String miniAppId, String name, String appClass, int i, String desc, String detailDesc, String logo, boolean z) {
        Intrinsics.checkParameterIsNotNull(miniAppId, "miniAppId");
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(appClass, "appClass");
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        Intrinsics.checkParameterIsNotNull(detailDesc, "detailDesc");
        Intrinsics.checkParameterIsNotNull(logo, "logo");
        this.miniAppId = miniAppId;
        this.name = name;
        this.appClass = appClass;
        this.tmpStatus = i;
        this.desc = desc;
        this.detailDesc = detailDesc;
        this.logo = logo;
        this.isForbidden = z;
        this.apiServer = "";
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final int getTmpStatus() {
        return this.tmpStatus;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMiniAppId() {
        return this.miniAppId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppClass() {
        return this.appClass;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDetailDesc() {
        return this.detailDesc;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsForbidden() {
        return this.isForbidden;
    }

    public final FetchBindAppletInfo copy(String miniAppId, String name, String appClass, int tmpStatus, String desc, String detailDesc, String logo, boolean isForbidden) {
        Intrinsics.checkParameterIsNotNull(miniAppId, "miniAppId");
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(appClass, "appClass");
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        Intrinsics.checkParameterIsNotNull(detailDesc, "detailDesc");
        Intrinsics.checkParameterIsNotNull(logo, "logo");
        return new FetchBindAppletInfo(miniAppId, name, appClass, tmpStatus, desc, detailDesc, logo, isForbidden);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchBindAppletInfo)) {
            return false;
        }
        FetchBindAppletInfo fetchBindAppletInfo = (FetchBindAppletInfo) other;
        return Intrinsics.areEqual(this.miniAppId, fetchBindAppletInfo.miniAppId) && Intrinsics.areEqual(this.name, fetchBindAppletInfo.name) && Intrinsics.areEqual(this.appClass, fetchBindAppletInfo.appClass) && this.tmpStatus == fetchBindAppletInfo.tmpStatus && Intrinsics.areEqual(this.desc, fetchBindAppletInfo.desc) && Intrinsics.areEqual(this.detailDesc, fetchBindAppletInfo.detailDesc) && Intrinsics.areEqual(this.logo, fetchBindAppletInfo.logo) && this.isForbidden == fetchBindAppletInfo.isForbidden;
    }

    public final String getApiServer() {
        return this.apiServer;
    }

    public final String getAppClass() {
        return this.appClass;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDetailDesc() {
        return this.detailDesc;
    }

    public final AppletStatus getDisplayStatus() {
        for (AppletStatus appletStatus : AppletStatus.values()) {
            if (appletStatus.ordinal() == this.tmpStatus) {
                return appletStatus;
            }
        }
        return null;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getMiniAppId() {
        return this.miniAppId;
    }

    public final String getName() {
        return this.name;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String str = this.miniAppId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.appClass;
        int iHashCode3 = (((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.tmpStatus) * 31;
        String str4 = this.desc;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.detailDesc;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.logo;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        boolean z = this.isForbidden;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode6 + r1;
    }

    public final boolean isForbidden() {
        return this.isForbidden;
    }

    public final void setApiServer$finapplet_release(String value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        if (StringsKt.endsWith$default(value, "/", false, 2, (Object) null)) {
            value = value.substring(0, value.length() - 1);
            Intrinsics.checkExpressionValueIsNotNull(value, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        this.apiServer = value;
        if (StringsKt.startsWith$default(this.logo, "http", false, 2, (Object) null)) {
            return;
        }
        this.logo = this.apiServer + this.logo;
    }

    public final void setLogo(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.logo = str;
    }

    public String toString() {
        return "FetchBindAppletInfo(miniAppId=" + this.miniAppId + ", name=" + this.name + ", appClass=" + this.appClass + ", tmpStatus=" + this.tmpStatus + ", desc=" + this.desc + ", detailDesc=" + this.detailDesc + ", logo=" + this.logo + ", isForbidden=" + this.isForbidden + ")";
    }
}
