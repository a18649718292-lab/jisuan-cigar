package com.finogeeks.lib.applet.modules.p008favorite.resp;

import kotlin.Metadata;

/* JADX INFO: compiled from: AppletFavoriteStateResp.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0006\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/modules/favorite/resp/AppletFavoriteStateResp;", "", "isFavorite", "", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppletFavoriteStateResp {
    private final boolean isFavorite;

    public AppletFavoriteStateResp(boolean z) {
        this.isFavorite = z;
    }

    public static /* synthetic */ AppletFavoriteStateResp copy$default(AppletFavoriteStateResp appletFavoriteStateResp, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = appletFavoriteStateResp.isFavorite;
        }
        return appletFavoriteStateResp.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsFavorite() {
        return this.isFavorite;
    }

    public final AppletFavoriteStateResp copy(boolean isFavorite) {
        return new AppletFavoriteStateResp(isFavorite);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof AppletFavoriteStateResp) && this.isFavorite == ((AppletFavoriteStateResp) other).isFavorite;
        }
        return true;
    }

    public int hashCode() {
        boolean z = this.isFavorite;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public String toString() {
        return "AppletFavoriteStateResp(isFavorite=" + this.isFavorite + ")";
    }
}
