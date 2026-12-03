package com.finogeeks.lib.applet.p012rest.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Crt.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/DomainCrtListResp;", "", "domains", "", "Lcom/finogeeks/lib/applet/rest/model/DomainCrtResp;", "(Ljava/util/List;)V", "getDomains", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class DomainCrtListResp {
    private final List<DomainCrtResp> domains;

    public DomainCrtListResp(List<DomainCrtResp> list) {
        this.domains = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DomainCrtListResp copy$default(DomainCrtListResp domainCrtListResp, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = domainCrtListResp.domains;
        }
        return domainCrtListResp.copy(list);
    }

    public final List<DomainCrtResp> component1() {
        return this.domains;
    }

    public final DomainCrtListResp copy(List<DomainCrtResp> domains) {
        return new DomainCrtListResp(domains);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof DomainCrtListResp) && Intrinsics.areEqual(this.domains, ((DomainCrtListResp) other).domains);
        }
        return true;
    }

    public final List<DomainCrtResp> getDomains() {
        return this.domains;
    }

    public int hashCode() {
        List<DomainCrtResp> list = this.domains;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "DomainCrtListResp(domains=" + this.domains + ")";
    }
}
