package com.finogeeks.lib.applet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletDownLoadInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/model/AppletDownLoadInfo;", "", "appId", "", "success", "", "needUpdate", "(Ljava/lang/String;ZZ)V", "getAppId", "()Ljava/lang/String;", "getNeedUpdate", "()Z", "getSuccess", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppletDownLoadInfo {
    private final String appId;
    private final boolean needUpdate;
    private final boolean success;

    public AppletDownLoadInfo(String appId, boolean z, boolean z2) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        this.appId = appId;
        this.success = z;
        this.needUpdate = z2;
    }

    public static /* synthetic */ AppletDownLoadInfo copy$default(AppletDownLoadInfo appletDownLoadInfo, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appletDownLoadInfo.appId;
        }
        if ((i & 2) != 0) {
            z = appletDownLoadInfo.success;
        }
        if ((i & 4) != 0) {
            z2 = appletDownLoadInfo.needUpdate;
        }
        return appletDownLoadInfo.copy(str, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getNeedUpdate() {
        return this.needUpdate;
    }

    public final AppletDownLoadInfo copy(String appId, boolean success, boolean needUpdate) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        return new AppletDownLoadInfo(appId, success, needUpdate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppletDownLoadInfo)) {
            return false;
        }
        AppletDownLoadInfo appletDownLoadInfo = (AppletDownLoadInfo) other;
        return Intrinsics.areEqual(this.appId, appletDownLoadInfo.appId) && this.success == appletDownLoadInfo.success && this.needUpdate == appletDownLoadInfo.needUpdate;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final boolean getNeedUpdate() {
        return this.needUpdate;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z = this.success;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.needUpdate;
        return i + (z2 ? 1 : z2);
    }

    public String toString() {
        return "AppletDownLoadInfo(appId=" + this.appId + ", success=" + this.success + ", needUpdate=" + this.needUpdate + ")";
    }
}
