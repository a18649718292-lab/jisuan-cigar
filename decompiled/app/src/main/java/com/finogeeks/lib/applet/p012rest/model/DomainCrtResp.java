package com.finogeeks.lib.applet.p012rest.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Crt.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/DomainCrtResp;", "", "domain", "", "crt", "expired", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getCrt", "()Ljava/lang/String;", "getDomain", "getExpired", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/finogeeks/lib/applet/rest/model/DomainCrtResp;", "equals", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class DomainCrtResp {
    private final String crt;
    private final String domain;
    private final Boolean expired;

    public DomainCrtResp(String str, String str2, Boolean bool) {
        this.domain = str;
        this.crt = str2;
        this.expired = bool;
    }

    public static /* synthetic */ DomainCrtResp copy$default(DomainCrtResp domainCrtResp, String str, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = domainCrtResp.domain;
        }
        if ((i & 2) != 0) {
            str2 = domainCrtResp.crt;
        }
        if ((i & 4) != 0) {
            bool = domainCrtResp.expired;
        }
        return domainCrtResp.copy(str, str2, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCrt() {
        return this.crt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getExpired() {
        return this.expired;
    }

    public final DomainCrtResp copy(String domain, String crt, Boolean expired) {
        return new DomainCrtResp(domain, crt, expired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainCrtResp)) {
            return false;
        }
        DomainCrtResp domainCrtResp = (DomainCrtResp) other;
        return Intrinsics.areEqual(this.domain, domainCrtResp.domain) && Intrinsics.areEqual(this.crt, domainCrtResp.crt) && Intrinsics.areEqual(this.expired, domainCrtResp.expired);
    }

    public final String getCrt() {
        return this.crt;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final Boolean getExpired() {
        return this.expired;
    }

    public int hashCode() {
        String str = this.domain;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.crt;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.expired;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "DomainCrtResp(domain=" + this.domain + ", crt=" + this.crt + ", expired=" + this.expired + ")";
    }
}
