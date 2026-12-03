package com.finogeeks.lib.applet.sdk.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchApplet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/model/FavoriteAppletListRequest;", "", "apiServer", "", "pageNo", "", "pageSize", "(Ljava/lang/String;II)V", "getApiServer", "()Ljava/lang/String;", "setApiServer", "(Ljava/lang/String;)V", "getPageNo", "()I", "getPageSize", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FavoriteAppletListRequest {
    private String apiServer;
    private final int pageNo;
    private final int pageSize;

    public FavoriteAppletListRequest(String apiServer, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        this.apiServer = apiServer;
        this.pageNo = i;
        this.pageSize = i2;
    }

    public static /* synthetic */ FavoriteAppletListRequest copy$default(FavoriteAppletListRequest favoriteAppletListRequest, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = favoriteAppletListRequest.apiServer;
        }
        if ((i3 & 2) != 0) {
            i = favoriteAppletListRequest.pageNo;
        }
        if ((i3 & 4) != 0) {
            i2 = favoriteAppletListRequest.pageSize;
        }
        return favoriteAppletListRequest.copy(str, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApiServer() {
        return this.apiServer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPageNo() {
        return this.pageNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPageSize() {
        return this.pageSize;
    }

    public final FavoriteAppletListRequest copy(String apiServer, int pageNo, int pageSize) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        return new FavoriteAppletListRequest(apiServer, pageNo, pageSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FavoriteAppletListRequest)) {
            return false;
        }
        FavoriteAppletListRequest favoriteAppletListRequest = (FavoriteAppletListRequest) other;
        return Intrinsics.areEqual(this.apiServer, favoriteAppletListRequest.apiServer) && this.pageNo == favoriteAppletListRequest.pageNo && this.pageSize == favoriteAppletListRequest.pageSize;
    }

    public final String getApiServer() {
        return this.apiServer;
    }

    public final int getPageNo() {
        return this.pageNo;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public int hashCode() {
        String str = this.apiServer;
        return ((((str != null ? str.hashCode() : 0) * 31) + this.pageNo) * 31) + this.pageSize;
    }

    public final void setApiServer(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.apiServer = str;
    }

    public String toString() {
        return "FavoriteAppletListRequest(apiServer=" + this.apiServer + ", pageNo=" + this.pageNo + ", pageSize=" + this.pageSize + ")";
    }

    public /* synthetic */ FavoriteAppletListRequest(String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 1 : i, (i3 & 4) != 0 ? 20 : i2);
    }
}
