package com.finogeeks.lib.applet.modules.report.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/AppletStartFailEventPayload;", "Lcom/finogeeks/lib/applet/modules/report/model/EventPayload;", "event_desc", "", "(Ljava/lang/String;)V", "getEvent_desc", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppletStartFailEventPayload extends EventPayload {
    private final String event_desc;

    public AppletStartFailEventPayload(String str) {
        this.event_desc = str;
    }

    public static /* synthetic */ AppletStartFailEventPayload copy$default(AppletStartFailEventPayload appletStartFailEventPayload, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appletStartFailEventPayload.event_desc;
        }
        return appletStartFailEventPayload.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEvent_desc() {
        return this.event_desc;
    }

    public final AppletStartFailEventPayload copy(String event_desc) {
        return new AppletStartFailEventPayload(event_desc);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof AppletStartFailEventPayload) && Intrinsics.areEqual(this.event_desc, ((AppletStartFailEventPayload) other).event_desc);
        }
        return true;
    }

    public final String getEvent_desc() {
        return this.event_desc;
    }

    public int hashCode() {
        String str = this.event_desc;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "AppletStartFailEventPayload(event_desc=" + this.event_desc + ")";
    }
}
