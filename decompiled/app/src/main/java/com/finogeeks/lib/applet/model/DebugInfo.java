package com.finogeeks.lib.applet.model;

import com.google.android.gms.common.internal.ImagesContract;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartAppletDecryptInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/model/DebugInfo;", "", "channelId", "", ImagesContract.URL, "", "(Ljava/lang/String;Ljava/util/List;)V", "getChannelId", "()Ljava/lang/String;", "getUrl", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class DebugInfo {
    private final String channelId;
    private final List<String> url;

    public DebugInfo(String str, List<String> list) {
        this.channelId = str;
        this.url = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DebugInfo copy$default(DebugInfo debugInfo, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = debugInfo.channelId;
        }
        if ((i & 2) != 0) {
            list = debugInfo.url;
        }
        return debugInfo.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    public final List<String> component2() {
        return this.url;
    }

    public final DebugInfo copy(String channelId, List<String> url) {
        return new DebugInfo(channelId, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DebugInfo)) {
            return false;
        }
        DebugInfo debugInfo = (DebugInfo) other;
        return Intrinsics.areEqual(this.channelId, debugInfo.channelId) && Intrinsics.areEqual(this.url, debugInfo.url);
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final List<String> getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.channelId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<String> list = this.url;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "DebugInfo(channelId=" + this.channelId + ", url=" + this.url + ")";
    }
}
