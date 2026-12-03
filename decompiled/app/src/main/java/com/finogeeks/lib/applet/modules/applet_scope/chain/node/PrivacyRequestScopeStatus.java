package com.finogeeks.lib.applet.modules.applet_scope.chain.node;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScopeFilterChainNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/chain/node/PrivacyRequestScopeStatus;", "", "requestOnceScopeNames", "", "", "alwaysRequestScopeNames", "(Ljava/util/List;Ljava/util/List;)V", "getAlwaysRequestScopeNames", "()Ljava/util/List;", "getRequestOnceScopeNames", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PrivacyRequestScopeStatus {
    private final List<String> alwaysRequestScopeNames;
    private final List<String> requestOnceScopeNames;

    public PrivacyRequestScopeStatus(List<String> requestOnceScopeNames, List<String> alwaysRequestScopeNames) {
        Intrinsics.checkParameterIsNotNull(requestOnceScopeNames, "requestOnceScopeNames");
        Intrinsics.checkParameterIsNotNull(alwaysRequestScopeNames, "alwaysRequestScopeNames");
        this.requestOnceScopeNames = requestOnceScopeNames;
        this.alwaysRequestScopeNames = alwaysRequestScopeNames;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrivacyRequestScopeStatus copy$default(PrivacyRequestScopeStatus privacyRequestScopeStatus, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = privacyRequestScopeStatus.requestOnceScopeNames;
        }
        if ((i & 2) != 0) {
            list2 = privacyRequestScopeStatus.alwaysRequestScopeNames;
        }
        return privacyRequestScopeStatus.copy(list, list2);
    }

    public final List<String> component1() {
        return this.requestOnceScopeNames;
    }

    public final List<String> component2() {
        return this.alwaysRequestScopeNames;
    }

    public final PrivacyRequestScopeStatus copy(List<String> requestOnceScopeNames, List<String> alwaysRequestScopeNames) {
        Intrinsics.checkParameterIsNotNull(requestOnceScopeNames, "requestOnceScopeNames");
        Intrinsics.checkParameterIsNotNull(alwaysRequestScopeNames, "alwaysRequestScopeNames");
        return new PrivacyRequestScopeStatus(requestOnceScopeNames, alwaysRequestScopeNames);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivacyRequestScopeStatus)) {
            return false;
        }
        PrivacyRequestScopeStatus privacyRequestScopeStatus = (PrivacyRequestScopeStatus) other;
        return Intrinsics.areEqual(this.requestOnceScopeNames, privacyRequestScopeStatus.requestOnceScopeNames) && Intrinsics.areEqual(this.alwaysRequestScopeNames, privacyRequestScopeStatus.alwaysRequestScopeNames);
    }

    public final List<String> getAlwaysRequestScopeNames() {
        return this.alwaysRequestScopeNames;
    }

    public final List<String> getRequestOnceScopeNames() {
        return this.requestOnceScopeNames;
    }

    public int hashCode() {
        List<String> list = this.requestOnceScopeNames;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        List<String> list2 = this.alwaysRequestScopeNames;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "PrivacyRequestScopeStatus(requestOnceScopeNames=" + this.requestOnceScopeNames + ", alwaysRequestScopeNames=" + this.alwaysRequestScopeNames + ")";
    }
}
