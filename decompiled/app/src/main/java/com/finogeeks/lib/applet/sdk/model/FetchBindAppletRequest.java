package com.finogeeks.lib.applet.sdk.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchApplet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\nHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006'"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/model/FetchBindAppletRequest;", "", "apiServer", "", "appClass", "appStatus", "Lcom/finogeeks/lib/applet/sdk/model/AppletStatus;", "containForbidden", "", "pageNo", "", "pageSize", "(Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/sdk/model/AppletStatus;ZII)V", "getApiServer", "()Ljava/lang/String;", "setApiServer", "(Ljava/lang/String;)V", "getAppClass", "setAppClass", "getAppStatus", "()Lcom/finogeeks/lib/applet/sdk/model/AppletStatus;", "getContainForbidden", "()Z", "setContainForbidden", "(Z)V", "getPageNo", "()I", "getPageSize", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FetchBindAppletRequest {
    private String apiServer;
    private String appClass;
    private final AppletStatus appStatus;
    private boolean containForbidden;
    private final int pageNo;
    private final int pageSize;

    public FetchBindAppletRequest(String apiServer, String appClass, AppletStatus appStatus, boolean z, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(appClass, "appClass");
        Intrinsics.checkParameterIsNotNull(appStatus, "appStatus");
        this.apiServer = apiServer;
        this.appClass = appClass;
        this.appStatus = appStatus;
        this.containForbidden = z;
        this.pageNo = i;
        this.pageSize = i2;
    }

    public static /* synthetic */ FetchBindAppletRequest copy$default(FetchBindAppletRequest fetchBindAppletRequest, String str, String str2, AppletStatus appletStatus, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = fetchBindAppletRequest.apiServer;
        }
        if ((i3 & 2) != 0) {
            str2 = fetchBindAppletRequest.appClass;
        }
        String str3 = str2;
        if ((i3 & 4) != 0) {
            appletStatus = fetchBindAppletRequest.appStatus;
        }
        AppletStatus appletStatus2 = appletStatus;
        if ((i3 & 8) != 0) {
            z = fetchBindAppletRequest.containForbidden;
        }
        boolean z2 = z;
        if ((i3 & 16) != 0) {
            i = fetchBindAppletRequest.pageNo;
        }
        int i4 = i;
        if ((i3 & 32) != 0) {
            i2 = fetchBindAppletRequest.pageSize;
        }
        return fetchBindAppletRequest.copy(str, str3, appletStatus2, z2, i4, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApiServer() {
        return this.apiServer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppClass() {
        return this.appClass;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AppletStatus getAppStatus() {
        return this.appStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getContainForbidden() {
        return this.containForbidden;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPageNo() {
        return this.pageNo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPageSize() {
        return this.pageSize;
    }

    public final FetchBindAppletRequest copy(String apiServer, String appClass, AppletStatus appStatus, boolean containForbidden, int pageNo, int pageSize) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(appClass, "appClass");
        Intrinsics.checkParameterIsNotNull(appStatus, "appStatus");
        return new FetchBindAppletRequest(apiServer, appClass, appStatus, containForbidden, pageNo, pageSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchBindAppletRequest)) {
            return false;
        }
        FetchBindAppletRequest fetchBindAppletRequest = (FetchBindAppletRequest) other;
        return Intrinsics.areEqual(this.apiServer, fetchBindAppletRequest.apiServer) && Intrinsics.areEqual(this.appClass, fetchBindAppletRequest.appClass) && Intrinsics.areEqual(this.appStatus, fetchBindAppletRequest.appStatus) && this.containForbidden == fetchBindAppletRequest.containForbidden && this.pageNo == fetchBindAppletRequest.pageNo && this.pageSize == fetchBindAppletRequest.pageSize;
    }

    public final String getApiServer() {
        return this.apiServer;
    }

    public final String getAppClass() {
        return this.appClass;
    }

    public final AppletStatus getAppStatus() {
        return this.appStatus;
    }

    public final boolean getContainForbidden() {
        return this.containForbidden;
    }

    public final int getPageNo() {
        return this.pageNo;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        String str = this.apiServer;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.appClass;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        AppletStatus appletStatus = this.appStatus;
        int iHashCode3 = (iHashCode2 + (appletStatus != null ? appletStatus.hashCode() : 0)) * 31;
        boolean z = this.containForbidden;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((((iHashCode3 + r1) * 31) + this.pageNo) * 31) + this.pageSize;
    }

    public final void setApiServer(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.apiServer = str;
    }

    public final void setAppClass(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.appClass = str;
    }

    public final void setContainForbidden(boolean z) {
        this.containForbidden = z;
    }

    public String toString() {
        return "FetchBindAppletRequest(apiServer=" + this.apiServer + ", appClass=" + this.appClass + ", appStatus=" + this.appStatus + ", containForbidden=" + this.containForbidden + ", pageNo=" + this.pageNo + ", pageSize=" + this.pageSize + ")";
    }

    public /* synthetic */ FetchBindAppletRequest(String str, String str2, AppletStatus appletStatus, boolean z, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? AppletStatus.LISTED : appletStatus, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? 1 : i, (i3 & 32) != 0 ? 20 : i2);
    }
}
