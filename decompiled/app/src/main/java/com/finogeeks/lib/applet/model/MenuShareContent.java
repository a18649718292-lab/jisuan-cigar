package com.finogeeks.lib.applet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MenuShareContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003JY\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u000f¨\u0006-"}, d2 = {"Lcom/finogeeks/lib/applet/model/MenuShareContent;", "", "apiServer", "", "miniAppId", "miniAppName", "miniAppDesc", "miniAppLogo", "miniAppPath", "miniAppQuery", "miniAppLink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApiServer", "()Ljava/lang/String;", "setApiServer", "(Ljava/lang/String;)V", "getMiniAppDesc", "setMiniAppDesc", "getMiniAppId", "setMiniAppId", "getMiniAppLink", "setMiniAppLink", "getMiniAppLogo", "setMiniAppLogo", "getMiniAppName", "setMiniAppName", "getMiniAppPath", "setMiniAppPath", "getMiniAppQuery", "setMiniAppQuery", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class MenuShareContent {
    private String apiServer;
    private String miniAppDesc;
    private String miniAppId;
    private String miniAppLink;
    private String miniAppLogo;
    private String miniAppName;
    private String miniAppPath;
    private String miniAppQuery;

    public MenuShareContent() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public MenuShareContent(String apiServer, String miniAppId, String miniAppName, String miniAppDesc, String miniAppLogo, String miniAppPath, String miniAppQuery, String miniAppLink) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(miniAppId, "miniAppId");
        Intrinsics.checkParameterIsNotNull(miniAppName, "miniAppName");
        Intrinsics.checkParameterIsNotNull(miniAppDesc, "miniAppDesc");
        Intrinsics.checkParameterIsNotNull(miniAppLogo, "miniAppLogo");
        Intrinsics.checkParameterIsNotNull(miniAppPath, "miniAppPath");
        Intrinsics.checkParameterIsNotNull(miniAppQuery, "miniAppQuery");
        Intrinsics.checkParameterIsNotNull(miniAppLink, "miniAppLink");
        this.apiServer = apiServer;
        this.miniAppId = miniAppId;
        this.miniAppName = miniAppName;
        this.miniAppDesc = miniAppDesc;
        this.miniAppLogo = miniAppLogo;
        this.miniAppPath = miniAppPath;
        this.miniAppQuery = miniAppQuery;
        this.miniAppLink = miniAppLink;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApiServer() {
        return this.apiServer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMiniAppId() {
        return this.miniAppId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMiniAppName() {
        return this.miniAppName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMiniAppDesc() {
        return this.miniAppDesc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMiniAppLogo() {
        return this.miniAppLogo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMiniAppPath() {
        return this.miniAppPath;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMiniAppQuery() {
        return this.miniAppQuery;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMiniAppLink() {
        return this.miniAppLink;
    }

    public final MenuShareContent copy(String apiServer, String miniAppId, String miniAppName, String miniAppDesc, String miniAppLogo, String miniAppPath, String miniAppQuery, String miniAppLink) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(miniAppId, "miniAppId");
        Intrinsics.checkParameterIsNotNull(miniAppName, "miniAppName");
        Intrinsics.checkParameterIsNotNull(miniAppDesc, "miniAppDesc");
        Intrinsics.checkParameterIsNotNull(miniAppLogo, "miniAppLogo");
        Intrinsics.checkParameterIsNotNull(miniAppPath, "miniAppPath");
        Intrinsics.checkParameterIsNotNull(miniAppQuery, "miniAppQuery");
        Intrinsics.checkParameterIsNotNull(miniAppLink, "miniAppLink");
        return new MenuShareContent(apiServer, miniAppId, miniAppName, miniAppDesc, miniAppLogo, miniAppPath, miniAppQuery, miniAppLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuShareContent)) {
            return false;
        }
        MenuShareContent menuShareContent = (MenuShareContent) other;
        return Intrinsics.areEqual(this.apiServer, menuShareContent.apiServer) && Intrinsics.areEqual(this.miniAppId, menuShareContent.miniAppId) && Intrinsics.areEqual(this.miniAppName, menuShareContent.miniAppName) && Intrinsics.areEqual(this.miniAppDesc, menuShareContent.miniAppDesc) && Intrinsics.areEqual(this.miniAppLogo, menuShareContent.miniAppLogo) && Intrinsics.areEqual(this.miniAppPath, menuShareContent.miniAppPath) && Intrinsics.areEqual(this.miniAppQuery, menuShareContent.miniAppQuery) && Intrinsics.areEqual(this.miniAppLink, menuShareContent.miniAppLink);
    }

    public final String getApiServer() {
        return this.apiServer;
    }

    public final String getMiniAppDesc() {
        return this.miniAppDesc;
    }

    public final String getMiniAppId() {
        return this.miniAppId;
    }

    public final String getMiniAppLink() {
        return this.miniAppLink;
    }

    public final String getMiniAppLogo() {
        return this.miniAppLogo;
    }

    public final String getMiniAppName() {
        return this.miniAppName;
    }

    public final String getMiniAppPath() {
        return this.miniAppPath;
    }

    public final String getMiniAppQuery() {
        return this.miniAppQuery;
    }

    public int hashCode() {
        String str = this.apiServer;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.miniAppId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.miniAppName;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.miniAppDesc;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.miniAppLogo;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.miniAppPath;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.miniAppQuery;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.miniAppLink;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final void setApiServer(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.apiServer = str;
    }

    public final void setMiniAppDesc(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.miniAppDesc = str;
    }

    public final void setMiniAppId(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.miniAppId = str;
    }

    public final void setMiniAppLink(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.miniAppLink = str;
    }

    public final void setMiniAppLogo(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.miniAppLogo = str;
    }

    public final void setMiniAppName(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.miniAppName = str;
    }

    public final void setMiniAppPath(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.miniAppPath = str;
    }

    public final void setMiniAppQuery(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.miniAppQuery = str;
    }

    public String toString() {
        return "MenuShareContent(apiServer=" + this.apiServer + ", miniAppId=" + this.miniAppId + ", miniAppName=" + this.miniAppName + ", miniAppDesc=" + this.miniAppDesc + ", miniAppLogo=" + this.miniAppLogo + ", miniAppPath=" + this.miniAppPath + ", miniAppQuery=" + this.miniAppQuery + ", miniAppLink=" + this.miniAppLink + ")";
    }

    public /* synthetic */ MenuShareContent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) == 0 ? str8 : "");
    }
}
