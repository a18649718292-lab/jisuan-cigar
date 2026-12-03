package com.finogeeks.lib.applet.modules.report.model;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/AccessExceptionEventPayload;", "Lcom/finogeeks/lib/applet/modules/report/model/EventPayload;", ImagesContract.URL, "", "event_desc", "(Ljava/lang/String;Ljava/lang/String;)V", "getEvent_desc", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AccessExceptionEventPayload extends EventPayload {
    private final String event_desc;
    private final String url;

    public AccessExceptionEventPayload(String url, String event_desc) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(event_desc, "event_desc");
        this.url = url;
        this.event_desc = event_desc;
    }

    public static /* synthetic */ AccessExceptionEventPayload copy$default(AccessExceptionEventPayload accessExceptionEventPayload, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = accessExceptionEventPayload.url;
        }
        if ((i & 2) != 0) {
            str2 = accessExceptionEventPayload.event_desc;
        }
        return accessExceptionEventPayload.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEvent_desc() {
        return this.event_desc;
    }

    public final AccessExceptionEventPayload copy(String url, String event_desc) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(event_desc, "event_desc");
        return new AccessExceptionEventPayload(url, event_desc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessExceptionEventPayload)) {
            return false;
        }
        AccessExceptionEventPayload accessExceptionEventPayload = (AccessExceptionEventPayload) other;
        return Intrinsics.areEqual(this.url, accessExceptionEventPayload.url) && Intrinsics.areEqual(this.event_desc, accessExceptionEventPayload.event_desc);
    }

    public final String getEvent_desc() {
        return this.event_desc;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.event_desc;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "AccessExceptionEventPayload(url=" + this.url + ", event_desc=" + this.event_desc + ")";
    }
}
