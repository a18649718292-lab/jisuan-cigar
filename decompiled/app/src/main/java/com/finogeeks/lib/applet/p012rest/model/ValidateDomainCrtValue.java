package com.finogeeks.lib.applet.p012rest.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Crt.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/ValidateDomainCrtValue;", "", "md5", "", "expired", "", "(Ljava/lang/String;Z)V", "getExpired", "()Z", "getMd5", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ValidateDomainCrtValue {
    private final boolean expired;
    private final String md5;

    public ValidateDomainCrtValue(String md5, boolean z) {
        Intrinsics.checkParameterIsNotNull(md5, "md5");
        this.md5 = md5;
        this.expired = z;
    }

    public static /* synthetic */ ValidateDomainCrtValue copy$default(ValidateDomainCrtValue validateDomainCrtValue, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = validateDomainCrtValue.md5;
        }
        if ((i & 2) != 0) {
            z = validateDomainCrtValue.expired;
        }
        return validateDomainCrtValue.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getExpired() {
        return this.expired;
    }

    public final ValidateDomainCrtValue copy(String md5, boolean expired) {
        Intrinsics.checkParameterIsNotNull(md5, "md5");
        return new ValidateDomainCrtValue(md5, expired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidateDomainCrtValue)) {
            return false;
        }
        ValidateDomainCrtValue validateDomainCrtValue = (ValidateDomainCrtValue) other;
        return Intrinsics.areEqual(this.md5, validateDomainCrtValue.md5) && this.expired == validateDomainCrtValue.expired;
    }

    public final boolean getExpired() {
        return this.expired;
    }

    public final String getMd5() {
        return this.md5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        String str = this.md5;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z = this.expired;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public String toString() {
        return "ValidateDomainCrtValue(md5=" + this.md5 + ", expired=" + this.expired + ")";
    }
}
