package com.finogeeks.lib.applet.modules.p008favorite.resp;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.network.embedded.c0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FavoriteAppletListResp.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u00060\bR\u00020\u00000\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0013\u0010\u0012\u001a\f\u0012\b\u0012\u00060\bR\u00020\u00000\u0007HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\b\u0012\u00060\bR\u00020\u00000\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0006\u001a\f\u0012\b\u0012\u00060\bR\u00020\u00000\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/modules/favorite/resp/FavoriteAppletListResp;", "", "apiServer", "", "total", "", "list", "", "Lcom/finogeeks/lib/applet/modules/favorite/resp/FavoriteAppletListResp$Data;", "(Ljava/lang/String;ILjava/util/List;)V", "getApiServer", "()Ljava/lang/String;", "getList", "()Ljava/util/List;", "getTotal", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Data", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FavoriteAppletListResp {
    private final String apiServer;
    private final List<Data> list;
    private final int total;

    /* JADX INFO: compiled from: FavoriteAppletListResp.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/finogeeks/lib/applet/modules/favorite/resp/FavoriteAppletListResp$Data;", "", "currentUserId", "", "appId", "name", "logo", "create_time", "", "(Lcom/finogeeks/lib/applet/modules/favorite/resp/FavoriteAppletListResp;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getAppId", "()Ljava/lang/String;", "getCreate_time", "()J", "getCurrentUserId", "getLogo", "getName", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public final class Data {
        private final String appId;

        @SerializedName(c0.e)
        private final long create_time;
        private final String currentUserId;
        private final String logo;
        private final String name;
        final /* synthetic */ FavoriteAppletListResp this$0;

        public Data(FavoriteAppletListResp favoriteAppletListResp, String currentUserId, String appId, String name, String logo, long j) {
            Intrinsics.checkParameterIsNotNull(currentUserId, "currentUserId");
            Intrinsics.checkParameterIsNotNull(appId, "appId");
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(logo, "logo");
            this.this$0 = favoriteAppletListResp;
            this.currentUserId = currentUserId;
            this.appId = appId;
            this.name = name;
            this.logo = logo;
            this.create_time = j;
        }

        public final String getAppId() {
            return this.appId;
        }

        public final long getCreate_time() {
            return this.create_time;
        }

        public final String getCurrentUserId() {
            return this.currentUserId;
        }

        public final String getLogo() {
            return this.logo;
        }

        public final String getName() {
            return this.name;
        }
    }

    public FavoriteAppletListResp(String apiServer, int i, List<Data> list) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(list, "list");
        this.apiServer = apiServer;
        this.total = i;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FavoriteAppletListResp copy$default(FavoriteAppletListResp favoriteAppletListResp, String str, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = favoriteAppletListResp.apiServer;
        }
        if ((i2 & 2) != 0) {
            i = favoriteAppletListResp.total;
        }
        if ((i2 & 4) != 0) {
            list = favoriteAppletListResp.list;
        }
        return favoriteAppletListResp.copy(str, i, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApiServer() {
        return this.apiServer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    public final List<Data> component3() {
        return this.list;
    }

    public final FavoriteAppletListResp copy(String apiServer, int total, List<Data> list) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(list, "list");
        return new FavoriteAppletListResp(apiServer, total, list);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FavoriteAppletListResp)) {
            return false;
        }
        FavoriteAppletListResp favoriteAppletListResp = (FavoriteAppletListResp) other;
        return Intrinsics.areEqual(this.apiServer, favoriteAppletListResp.apiServer) && this.total == favoriteAppletListResp.total && Intrinsics.areEqual(this.list, favoriteAppletListResp.list);
    }

    public final String getApiServer() {
        return this.apiServer;
    }

    public final List<Data> getList() {
        return this.list;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        String str = this.apiServer;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.total) * 31;
        List<Data> list = this.list;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "FavoriteAppletListResp(apiServer=" + this.apiServer + ", total=" + this.total + ", list=" + this.list + ")";
    }
}
