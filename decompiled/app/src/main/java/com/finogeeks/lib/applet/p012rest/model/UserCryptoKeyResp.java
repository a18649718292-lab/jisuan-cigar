package com.finogeeks.lib.applet.p012rest.model;

import com.huawei.hms.network.embedded.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserCrypto.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/UserCryptoKeyResp;", "", "encryptKey", "", "iv", "version", "", "expireIn", "", "expireTime", c0.e, "(Ljava/lang/String;Ljava/lang/String;IJJJ)V", "getCreateTime", "()J", "getEncryptKey", "()Ljava/lang/String;", "getExpireIn", "getExpireTime", "getIv", "getVersion", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class UserCryptoKeyResp {
    private final long createTime;
    private final String encryptKey;
    private final long expireIn;
    private final long expireTime;
    private final String iv;
    private final int version;

    public UserCryptoKeyResp(String encryptKey, String iv, int i, long j, long j2, long j3) {
        Intrinsics.checkParameterIsNotNull(encryptKey, "encryptKey");
        Intrinsics.checkParameterIsNotNull(iv, "iv");
        this.encryptKey = encryptKey;
        this.iv = iv;
        this.version = i;
        this.expireIn = j;
        this.expireTime = j2;
        this.createTime = j3;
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
    public final long getExpireIn() {
        return this.expireIn;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getExpireTime() {
        return this.expireTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    public final UserCryptoKeyResp copy(String encryptKey, String iv, int version, long expireIn, long expireTime, long createTime) {
        Intrinsics.checkParameterIsNotNull(encryptKey, "encryptKey");
        Intrinsics.checkParameterIsNotNull(iv, "iv");
        return new UserCryptoKeyResp(encryptKey, iv, version, expireIn, expireTime, createTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserCryptoKeyResp)) {
            return false;
        }
        UserCryptoKeyResp userCryptoKeyResp = (UserCryptoKeyResp) other;
        return Intrinsics.areEqual(this.encryptKey, userCryptoKeyResp.encryptKey) && Intrinsics.areEqual(this.iv, userCryptoKeyResp.iv) && this.version == userCryptoKeyResp.version && this.expireIn == userCryptoKeyResp.expireIn && this.expireTime == userCryptoKeyResp.expireTime && this.createTime == userCryptoKeyResp.createTime;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final String getEncryptKey() {
        return this.encryptKey;
    }

    public final long getExpireIn() {
        return this.expireIn;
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
        long j = this.expireIn;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.expireTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.createTime;
        return i2 + ((int) (j3 ^ (j3 >>> 32)));
    }

    public String toString() {
        return "UserCryptoKeyResp(encryptKey=" + this.encryptKey + ", iv=" + this.iv + ", version=" + this.version + ", expireIn=" + this.expireIn + ", expireTime=" + this.expireTime + ", createTime=" + this.createTime + ")";
    }
}
