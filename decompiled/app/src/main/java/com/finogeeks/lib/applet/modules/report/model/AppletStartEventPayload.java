package com.finogeeks.lib.applet.modules.report.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/AppletStartEventPayload;", "Lcom/finogeeks/lib/applet/modules/report/model/EventPayload;", "event_desc", "", "load_time", "", "open_type", "path", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getEvent_desc", "()Ljava/lang/String;", "getLoad_time", "()J", "getOpen_type", "getPath", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppletStartEventPayload extends EventPayload {
    private final String event_desc;
    private final long load_time;
    private final String open_type;
    private final String path;

    public AppletStartEventPayload(String str, long j, String str2, String str3) {
        this.event_desc = str;
        this.load_time = j;
        this.open_type = str2;
        this.path = str3;
    }

    public static /* synthetic */ AppletStartEventPayload copy$default(AppletStartEventPayload appletStartEventPayload, String str, long j, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appletStartEventPayload.event_desc;
        }
        if ((i & 2) != 0) {
            j = appletStartEventPayload.load_time;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            str2 = appletStartEventPayload.open_type;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            str3 = appletStartEventPayload.path;
        }
        return appletStartEventPayload.copy(str, j2, str4, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEvent_desc() {
        return this.event_desc;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getLoad_time() {
        return this.load_time;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOpen_type() {
        return this.open_type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final AppletStartEventPayload copy(String event_desc, long load_time, String open_type, String path) {
        return new AppletStartEventPayload(event_desc, load_time, open_type, path);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppletStartEventPayload)) {
            return false;
        }
        AppletStartEventPayload appletStartEventPayload = (AppletStartEventPayload) other;
        return Intrinsics.areEqual(this.event_desc, appletStartEventPayload.event_desc) && this.load_time == appletStartEventPayload.load_time && Intrinsics.areEqual(this.open_type, appletStartEventPayload.open_type) && Intrinsics.areEqual(this.path, appletStartEventPayload.path);
    }

    public final String getEvent_desc() {
        return this.event_desc;
    }

    public final long getLoad_time() {
        return this.load_time;
    }

    public final String getOpen_type() {
        return this.open_type;
    }

    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        String str = this.event_desc;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.load_time;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.open_type;
        int iHashCode2 = (i + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.path;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "AppletStartEventPayload(event_desc=" + this.event_desc + ", load_time=" + this.load_time + ", open_type=" + this.open_type + ", path=" + this.path + ")";
    }
}
