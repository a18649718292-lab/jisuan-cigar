package com.finogeeks.lib.applet.p012rest.model;

import com.finogeeks.lib.applet.rest.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Applet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/AppletInfoVersionReq;", "Lcom/finogeeks/lib/applet/rest/model/BaseReq;", "appId", "", "version", "", "userId", "(Ljava/lang/String;ILjava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "getUserId", "getVersion", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "generateSign", "", "sdkSecret", "encryptionType", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppletInfoVersionReq extends BaseReq {
    private final String appId;
    private final String userId;
    private final int version;

    public AppletInfoVersionReq(String appId, int i, String userId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(userId, "userId");
        this.appId = appId;
        this.version = i;
        this.userId = userId;
    }

    public static /* synthetic */ AppletInfoVersionReq copy$default(AppletInfoVersionReq appletInfoVersionReq, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = appletInfoVersionReq.appId;
        }
        if ((i2 & 2) != 0) {
            i = appletInfoVersionReq.version;
        }
        if ((i2 & 4) != 0) {
            str2 = appletInfoVersionReq.userId;
        }
        return appletInfoVersionReq.copy(str, i, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    public final AppletInfoVersionReq copy(String appId, int version, String userId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(userId, "userId");
        return new AppletInfoVersionReq(appId, version, userId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppletInfoVersionReq)) {
            return false;
        }
        AppletInfoVersionReq appletInfoVersionReq = (AppletInfoVersionReq) other;
        return Intrinsics.areEqual(this.appId, appletInfoVersionReq.appId) && this.version == appletInfoVersionReq.version && Intrinsics.areEqual(this.userId, appletInfoVersionReq.userId);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.appId;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.version) * 31;
        String str2 = this.userId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "AppletInfoVersionReq(appId=" + this.appId + ", version=" + this.version + ", userId=" + this.userId + ")";
    }

    @Override // com.finogeeks.lib.applet.p012rest.model.BaseReq
    public void generateSign(String sdkSecret, String encryptionType) {
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        setSign(f.a(sdkSecret, encryptionType, "appId=" + this.appId, "timestamp=" + getTimestamp(), "userId=" + this.userId, "uuid=" + getUuid(), "version=" + this.version));
    }
}
