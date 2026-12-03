package com.finogeeks.lib.applet.sdk.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchApplet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/model/FetchBindAppletResponse;", "", "items", "", "Lcom/finogeeks/lib/applet/sdk/model/FetchBindAppletInfo;", "total", "", "(Ljava/util/List;I)V", "getItems", "()Ljava/util/List;", "getTotal", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FetchBindAppletResponse {
    private final List<FetchBindAppletInfo> items;
    private final int total;

    public FetchBindAppletResponse(List<FetchBindAppletInfo> items, int i) {
        Intrinsics.checkParameterIsNotNull(items, "items");
        this.items = items;
        this.total = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FetchBindAppletResponse copy$default(FetchBindAppletResponse fetchBindAppletResponse, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = fetchBindAppletResponse.items;
        }
        if ((i2 & 2) != 0) {
            i = fetchBindAppletResponse.total;
        }
        return fetchBindAppletResponse.copy(list, i);
    }

    public final List<FetchBindAppletInfo> component1() {
        return this.items;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    public final FetchBindAppletResponse copy(List<FetchBindAppletInfo> items, int total) {
        Intrinsics.checkParameterIsNotNull(items, "items");
        return new FetchBindAppletResponse(items, total);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchBindAppletResponse)) {
            return false;
        }
        FetchBindAppletResponse fetchBindAppletResponse = (FetchBindAppletResponse) other;
        return Intrinsics.areEqual(this.items, fetchBindAppletResponse.items) && this.total == fetchBindAppletResponse.total;
    }

    public final List<FetchBindAppletInfo> getItems() {
        return this.items;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        List<FetchBindAppletInfo> list = this.items;
        return ((list != null ? list.hashCode() : 0) * 31) + this.total;
    }

    public String toString() {
        return "FetchBindAppletResponse(items=" + this.items + ", total=" + this.total + ")";
    }
}
