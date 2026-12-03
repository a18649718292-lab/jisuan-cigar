package com.finogeeks.lib.applet.p012rest.model;

import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.rest.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserCrypto.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\u0003HÂ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÂ\u0003J+\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/UserCryptoKeyReq;", "Lcom/finogeeks/lib/applet/rest/model/BaseReq;", "appId", "", "userId", "encryptedUserId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "generateSign", "", "sdkSecret", "encryptionType", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class UserCryptoKeyReq extends BaseReq {
    private final String appId;
    private final String encryptedUserId;
    private final String userId;

    public UserCryptoKeyReq(String appId, String str, String str2) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        this.appId = appId;
        this.userId = str;
        this.encryptedUserId = str2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getEncryptedUserId() {
        return this.encryptedUserId;
    }

    public static /* synthetic */ UserCryptoKeyReq copy$default(UserCryptoKeyReq userCryptoKeyReq, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userCryptoKeyReq.appId;
        }
        if ((i & 2) != 0) {
            str2 = userCryptoKeyReq.userId;
        }
        if ((i & 4) != 0) {
            str3 = userCryptoKeyReq.encryptedUserId;
        }
        return userCryptoKeyReq.copy(str, str2, str3);
    }

    public final UserCryptoKeyReq copy(String appId, String userId, String encryptedUserId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        return new UserCryptoKeyReq(appId, userId, encryptedUserId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserCryptoKeyReq)) {
            return false;
        }
        UserCryptoKeyReq userCryptoKeyReq = (UserCryptoKeyReq) other;
        return Intrinsics.areEqual(this.appId, userCryptoKeyReq.appId) && Intrinsics.areEqual(this.userId, userCryptoKeyReq.userId) && Intrinsics.areEqual(this.encryptedUserId, userCryptoKeyReq.encryptedUserId);
    }

    @Override // com.finogeeks.lib.applet.p012rest.model.BaseReq
    public void generateSign(String sdkSecret, String encryptionType) {
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        if (u.b((CharSequence) this.encryptedUserId)) {
            setSign(f.a(sdkSecret, encryptionType, "appId=" + this.appId, "encryptedUserId=" + this.encryptedUserId, "timestamp=" + getTimestamp(), "uuid=" + getUuid()));
            return;
        }
        setSign(f.a(sdkSecret, encryptionType, "appId=" + this.appId, "timestamp=" + getTimestamp(), "userId=" + this.userId, "uuid=" + getUuid()));
    }

    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.userId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.encryptedUserId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "UserCryptoKeyReq(appId=" + this.appId + ", userId=" + this.userId + ", encryptedUserId=" + this.encryptedUserId + ")";
    }
}
