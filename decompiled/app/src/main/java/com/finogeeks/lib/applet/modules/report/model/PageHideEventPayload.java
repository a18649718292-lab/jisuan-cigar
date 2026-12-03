package com.finogeeks.lib.applet.modules.report.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/PageHideEventPayload;", "Lcom/finogeeks/lib/applet/modules/report/model/EventPayload;", "page_id", "", "duration", "", "path", "(Ljava/lang/String;JLjava/lang/String;)V", "getDuration", "()J", "getPage_id", "()Ljava/lang/String;", "getPath", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PageHideEventPayload extends EventPayload {
    private final long duration;
    private final String page_id;
    private final String path;

    public PageHideEventPayload(String page_id, long j, String path) {
        Intrinsics.checkParameterIsNotNull(page_id, "page_id");
        Intrinsics.checkParameterIsNotNull(path, "path");
        this.page_id = page_id;
        this.duration = j;
        this.path = path;
    }

    public static /* synthetic */ PageHideEventPayload copy$default(PageHideEventPayload pageHideEventPayload, String str, long j, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pageHideEventPayload.page_id;
        }
        if ((i & 2) != 0) {
            j = pageHideEventPayload.duration;
        }
        if ((i & 4) != 0) {
            str2 = pageHideEventPayload.path;
        }
        return pageHideEventPayload.copy(str, j, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPage_id() {
        return this.page_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final PageHideEventPayload copy(String page_id, long duration, String path) {
        Intrinsics.checkParameterIsNotNull(page_id, "page_id");
        Intrinsics.checkParameterIsNotNull(path, "path");
        return new PageHideEventPayload(page_id, duration, path);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageHideEventPayload)) {
            return false;
        }
        PageHideEventPayload pageHideEventPayload = (PageHideEventPayload) other;
        return Intrinsics.areEqual(this.page_id, pageHideEventPayload.page_id) && this.duration == pageHideEventPayload.duration && Intrinsics.areEqual(this.path, pageHideEventPayload.path);
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getPage_id() {
        return this.page_id;
    }

    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        String str = this.page_id;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.duration;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.path;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PageHideEventPayload(page_id=" + this.page_id + ", duration=" + this.duration + ", path=" + this.path + ")";
    }
}
