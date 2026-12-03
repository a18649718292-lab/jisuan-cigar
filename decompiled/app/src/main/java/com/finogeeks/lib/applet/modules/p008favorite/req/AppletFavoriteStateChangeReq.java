package com.finogeeks.lib.applet.modules.p008favorite.req;

import com.finogeeks.lib.applet.p012rest.model.BaseReq;
import com.finogeeks.lib.applet.rest.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletFavoriteStateChangeReq.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0016J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/modules/favorite/req/AppletFavoriteStateChangeReq;", "Lcom/finogeeks/lib/applet/rest/model/BaseReq;", "appId", "", "currentUserId", "encryptedUserId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "getCurrentUserId", "getEncryptedUserId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "generateSign", "", "sdkSecret", "encryptionType", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppletFavoriteStateChangeReq extends BaseReq {
    private final String appId;
    private final String currentUserId;
    private final String encryptedUserId;

    public AppletFavoriteStateChangeReq(String appId, String currentUserId, String encryptedUserId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(currentUserId, "currentUserId");
        Intrinsics.checkParameterIsNotNull(encryptedUserId, "encryptedUserId");
        this.appId = appId;
        this.currentUserId = currentUserId;
        this.encryptedUserId = encryptedUserId;
    }

    public static /* synthetic */ AppletFavoriteStateChangeReq copy$default(AppletFavoriteStateChangeReq appletFavoriteStateChangeReq, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appletFavoriteStateChangeReq.appId;
        }
        if ((i & 2) != 0) {
            str2 = appletFavoriteStateChangeReq.currentUserId;
        }
        if ((i & 4) != 0) {
            str3 = appletFavoriteStateChangeReq.encryptedUserId;
        }
        return appletFavoriteStateChangeReq.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentUserId() {
        return this.currentUserId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEncryptedUserId() {
        return this.encryptedUserId;
    }

    public final AppletFavoriteStateChangeReq copy(String appId, String currentUserId, String encryptedUserId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(currentUserId, "currentUserId");
        Intrinsics.checkParameterIsNotNull(encryptedUserId, "encryptedUserId");
        return new AppletFavoriteStateChangeReq(appId, currentUserId, encryptedUserId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppletFavoriteStateChangeReq)) {
            return false;
        }
        AppletFavoriteStateChangeReq appletFavoriteStateChangeReq = (AppletFavoriteStateChangeReq) other;
        return Intrinsics.areEqual(this.appId, appletFavoriteStateChangeReq.appId) && Intrinsics.areEqual(this.currentUserId, appletFavoriteStateChangeReq.currentUserId) && Intrinsics.areEqual(this.encryptedUserId, appletFavoriteStateChangeReq.encryptedUserId);
    }

    @Override // com.finogeeks.lib.applet.p012rest.model.BaseReq
    public void generateSign(String sdkSecret, String encryptionType) {
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        setTimestamp(System.currentTimeMillis());
        setSign(f.a(sdkSecret, encryptionType, "appId=" + this.appId, "currentUserId=" + this.currentUserId, "encryptedUserId=" + this.encryptedUserId, "timestamp=" + getTimestamp(), "uuid=" + getUuid()));
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getCurrentUserId() {
        return this.currentUserId;
    }

    public final String getEncryptedUserId() {
        return this.encryptedUserId;
    }

    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.currentUserId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.encryptedUserId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "AppletFavoriteStateChangeReq(appId=" + this.appId + ", currentUserId=" + this.currentUserId + ", encryptedUserId=" + this.encryptedUserId + ")";
    }
}
