package com.finogeeks.lib.applet.p012rest.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserCrypto.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/UserCryptoKey;", "", "encryptKey", "", "iv", "version", "", "expireTime", "", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "getEncryptKey", "()Ljava/lang/String;", "getExpireTime", "()J", "getIv", "getVersion", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class UserCryptoKey {
    private final String encryptKey;
    private final long expireTime;
    private final String iv;
    private final int version;

    public UserCryptoKey(String encryptKey, String iv, int i, long j) {
        Intrinsics.checkParameterIsNotNull(encryptKey, "encryptKey");
        Intrinsics.checkParameterIsNotNull(iv, "iv");
        this.encryptKey = encryptKey;
        this.iv = iv;
        this.version = i;
        this.expireTime = j;
    }

    public static /* synthetic */ UserCryptoKey copy$default(UserCryptoKey userCryptoKey, String str, String str2, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = userCryptoKey.encryptKey;
        }
        if ((i2 & 2) != 0) {
            str2 = userCryptoKey.iv;
        }
        String str3 = str2;
        if ((i2 & 4) != 0) {
            i = userCryptoKey.version;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            j = userCryptoKey.expireTime;
        }
        return userCryptoKey.copy(str, str3, i3, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEncryptKey() {
        return this.encryptKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIv() {
        return this.iv;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getExpireTime() {
        return this.expireTime;
    }

    public final UserCryptoKey copy(String encryptKey, String iv, int version, long expireTime) {
        Intrinsics.checkParameterIsNotNull(encryptKey, "encryptKey");
        Intrinsics.checkParameterIsNotNull(iv, "iv");
        return new UserCryptoKey(encryptKey, iv, version, expireTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserCryptoKey)) {
            return false;
        }
        UserCryptoKey userCryptoKey = (UserCryptoKey) other;
        return Intrinsics.areEqual(this.encryptKey, userCryptoKey.encryptKey) && Intrinsics.areEqual(this.iv, userCryptoKey.iv) && this.version == userCryptoKey.version && this.expireTime == userCryptoKey.expireTime;
    }

    public final String getEncryptKey() {
        return this.encryptKey;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final String getIv() {
        return this.iv;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.encryptKey;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.iv;
        int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.version) * 31;
        long j = this.expireTime;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "UserCryptoKey(encryptKey=" + this.encryptKey + ", iv=" + this.iv + ", version=" + this.version + ", expireTime=" + this.expireTime + ")";
    }
}
