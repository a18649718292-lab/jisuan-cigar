package com.finogeeks.lib.applet.modules.report.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/PageShowEventPayload;", "Lcom/finogeeks/lib/applet/modules/report/model/EventPayload;", "page_id", "", "path", "(Ljava/lang/String;Ljava/lang/String;)V", "getPage_id", "()Ljava/lang/String;", "getPath", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PageShowEventPayload extends EventPayload {
    private final String page_id;
    private final String path;

    public PageShowEventPayload(String page_id, String path) {
        Intrinsics.checkParameterIsNotNull(page_id, "page_id");
        Intrinsics.checkParameterIsNotNull(path, "path");
        this.page_id = page_id;
        this.path = path;
    }

    public static /* synthetic */ PageShowEventPayload copy$default(PageShowEventPayload pageShowEventPayload, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pageShowEventPayload.page_id;
        }
        if ((i & 2) != 0) {
            str2 = pageShowEventPayload.path;
        }
        return pageShowEventPayload.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPage_id() {
        return this.page_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final PageShowEventPayload copy(String page_id, String path) {
        Intrinsics.checkParameterIsNotNull(page_id, "page_id");
        Intrinsics.checkParameterIsNotNull(path, "path");
        return new PageShowEventPayload(page_id, path);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageShowEventPayload)) {
            return false;
        }
        PageShowEventPayload pageShowEventPayload = (PageShowEventPayload) other;
        return Intrinsics.areEqual(this.page_id, pageShowEventPayload.page_id) && Intrinsics.areEqual(this.path, pageShowEventPayload.path);
    }

    public final String getPage_id() {
        return this.page_id;
    }

    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        String str = this.page_id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.path;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PageShowEventPayload(page_id=" + this.page_id + ", path=" + this.path + ")";
    }
}
