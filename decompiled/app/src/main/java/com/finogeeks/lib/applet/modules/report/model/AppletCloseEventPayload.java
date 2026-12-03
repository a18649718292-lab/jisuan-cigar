package com.finogeeks.lib.applet.modules.report.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/AppletCloseEventPayload;", "Lcom/finogeeks/lib/applet/modules/report/model/EventPayload;", "close_time", "", "open_time", "path", "", "(JJLjava/lang/String;)V", "getClose_time", "()J", "getOpen_time", "getPath", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppletCloseEventPayload extends EventPayload {
    private final long close_time;
    private final long open_time;
    private final String path;

    public AppletCloseEventPayload(long j, long j2, String str) {
        this.close_time = j;
        this.open_time = j2;
        this.path = str;
    }

    public static /* synthetic */ AppletCloseEventPayload copy$default(AppletCloseEventPayload appletCloseEventPayload, long j, long j2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = appletCloseEventPayload.close_time;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = appletCloseEventPayload.open_time;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            str = appletCloseEventPayload.path;
        }
        return appletCloseEventPayload.copy(j3, j4, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getClose_time() {
        return this.close_time;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getOpen_time() {
        return this.open_time;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final AppletCloseEventPayload copy(long close_time, long open_time, String path) {
        return new AppletCloseEventPayload(close_time, open_time, path);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppletCloseEventPayload)) {
            return false;
        }
        AppletCloseEventPayload appletCloseEventPayload = (AppletCloseEventPayload) other;
        return this.close_time == appletCloseEventPayload.close_time && this.open_time == appletCloseEventPayload.open_time && Intrinsics.areEqual(this.path, appletCloseEventPayload.path);
    }

    public final long getClose_time() {
        return this.close_time;
    }

    public final long getOpen_time() {
        return this.open_time;
    }

    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        long j = this.close_time;
        long j2 = this.open_time;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.path;
        return i + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "AppletCloseEventPayload(close_time=" + this.close_time + ", open_time=" + this.open_time + ", path=" + this.path + ")";
    }
}
