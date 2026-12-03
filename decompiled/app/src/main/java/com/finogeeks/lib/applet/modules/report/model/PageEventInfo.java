package com.finogeeks.lib.applet.modules.report.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/PageEventInfo;", "", "pagePath", "", "pageId", "(Ljava/lang/String;Ljava/lang/String;)V", "getPageId", "()Ljava/lang/String;", "getPagePath", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PageEventInfo {
    private final String pageId;
    private final String pagePath;

    public PageEventInfo(String pagePath, String pageId) {
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        Intrinsics.checkParameterIsNotNull(pageId, "pageId");
        this.pagePath = pagePath;
        this.pageId = pageId;
    }

    public static /* synthetic */ PageEventInfo copy$default(PageEventInfo pageEventInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pageEventInfo.pagePath;
        }
        if ((i & 2) != 0) {
            str2 = pageEventInfo.pageId;
        }
        return pageEventInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPagePath() {
        return this.pagePath;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    public final PageEventInfo copy(String pagePath, String pageId) {
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        Intrinsics.checkParameterIsNotNull(pageId, "pageId");
        return new PageEventInfo(pagePath, pageId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageEventInfo)) {
            return false;
        }
        PageEventInfo pageEventInfo = (PageEventInfo) other;
        return Intrinsics.areEqual(this.pagePath, pageEventInfo.pagePath) && Intrinsics.areEqual(this.pageId, pageEventInfo.pageId);
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getPagePath() {
        return this.pagePath;
    }

    public int hashCode() {
        String str = this.pagePath;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.pageId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PageEventInfo(pagePath=" + this.pagePath + ", pageId=" + this.pageId + ")";
    }
}
