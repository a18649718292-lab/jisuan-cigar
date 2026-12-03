package com.finogeeks.lib.applet.modules.report.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/AppletHideEventPayload;", "Lcom/finogeeks/lib/applet/modules/report/model/EventPayload;", "path", "", "duration", "", "(Ljava/lang/String;J)V", "getDuration", "()J", "getPath", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppletHideEventPayload extends EventPayload {
    private final long duration;
    private final String path;

    public AppletHideEventPayload(String str, long j) {
        this.path = str;
        this.duration = j;
    }

    public static /* synthetic */ AppletHideEventPayload copy$default(AppletHideEventPayload appletHideEventPayload, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appletHideEventPayload.path;
        }
        if ((i & 2) != 0) {
            j = appletHideEventPayload.duration;
        }
        return appletHideEventPayload.copy(str, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    public final AppletHideEventPayload copy(String path, long duration) {
        return new AppletHideEventPayload(path, duration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppletHideEventPayload)) {
            return false;
        }
        AppletHideEventPayload appletHideEventPayload = (AppletHideEventPayload) other;
        return Intrinsics.areEqual(this.path, appletHideEventPayload.path) && this.duration == appletHideEventPayload.duration;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        String str = this.path;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.duration;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "AppletHideEventPayload(path=" + this.path + ", duration=" + this.duration + ")";
    }
}
