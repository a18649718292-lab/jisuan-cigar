package com.finogeeks.lib.applet.sdk.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinMediaInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/model/FinMediaInfo;", "", "mediaType", "Lcom/finogeeks/lib/applet/sdk/model/FinMediaType;", "mediaUrl", "", "(Lcom/finogeeks/lib/applet/sdk/model/FinMediaType;Ljava/lang/String;)V", "getMediaType", "()Lcom/finogeeks/lib/applet/sdk/model/FinMediaType;", "getMediaUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FinMediaInfo {

    @SerializedName("mediaType")
    private final FinMediaType mediaType;

    @SerializedName("mediaUrl")
    private final String mediaUrl;

    public FinMediaInfo(FinMediaType mediaType, String mediaUrl) {
        Intrinsics.checkParameterIsNotNull(mediaType, "mediaType");
        Intrinsics.checkParameterIsNotNull(mediaUrl, "mediaUrl");
        this.mediaType = mediaType;
        this.mediaUrl = mediaUrl;
    }

    public static /* synthetic */ FinMediaInfo copy$default(FinMediaInfo finMediaInfo, FinMediaType finMediaType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            finMediaType = finMediaInfo.mediaType;
        }
        if ((i & 2) != 0) {
            str = finMediaInfo.mediaUrl;
        }
        return finMediaInfo.copy(finMediaType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FinMediaType getMediaType() {
        return this.mediaType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    public final FinMediaInfo copy(FinMediaType mediaType, String mediaUrl) {
        Intrinsics.checkParameterIsNotNull(mediaType, "mediaType");
        Intrinsics.checkParameterIsNotNull(mediaUrl, "mediaUrl");
        return new FinMediaInfo(mediaType, mediaUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinMediaInfo)) {
            return false;
        }
        FinMediaInfo finMediaInfo = (FinMediaInfo) other;
        return Intrinsics.areEqual(this.mediaType, finMediaInfo.mediaType) && Intrinsics.areEqual(this.mediaUrl, finMediaInfo.mediaUrl);
    }

    public final FinMediaType getMediaType() {
        return this.mediaType;
    }

    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    public int hashCode() {
        FinMediaType finMediaType = this.mediaType;
        int iHashCode = (finMediaType != null ? finMediaType.hashCode() : 0) * 31;
        String str = this.mediaUrl;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "FinMediaInfo(mediaType=" + this.mediaType + ", mediaUrl=" + this.mediaUrl + ")";
    }
}
