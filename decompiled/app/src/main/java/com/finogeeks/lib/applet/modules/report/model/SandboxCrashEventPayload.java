package com.finogeeks.lib.applet.modules.report.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/SandboxCrashEventPayload;", "Lcom/finogeeks/lib/applet/modules/report/model/EventPayload;", "event_desc", "", "(Ljava/lang/String;)V", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class SandboxCrashEventPayload extends EventPayload {
    private final String event_desc;

    public SandboxCrashEventPayload(String event_desc) {
        Intrinsics.checkParameterIsNotNull(event_desc, "event_desc");
        this.event_desc = event_desc;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getEvent_desc() {
        return this.event_desc;
    }

    public static /* synthetic */ SandboxCrashEventPayload copy$default(SandboxCrashEventPayload sandboxCrashEventPayload, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sandboxCrashEventPayload.event_desc;
        }
        return sandboxCrashEventPayload.copy(str);
    }

    public final SandboxCrashEventPayload copy(String event_desc) {
        Intrinsics.checkParameterIsNotNull(event_desc, "event_desc");
        return new SandboxCrashEventPayload(event_desc);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof SandboxCrashEventPayload) && Intrinsics.areEqual(this.event_desc, ((SandboxCrashEventPayload) other).event_desc);
        }
        return true;
    }

    public int hashCode() {
        String str = this.event_desc;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "SandboxCrashEventPayload(event_desc=" + this.event_desc + ")";
    }
}
