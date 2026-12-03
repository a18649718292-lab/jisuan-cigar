package com.finogeeks.lib.applet.modules.report.model;

import com.finogeeks.lib.applet.modules.common.CommonKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrivateReport.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0019\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\fHÆ\u0003JK\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\u0006\u0010\"\u001a\u00020\nJ\t\u0010#\u001a\u00020\nHÖ\u0001R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/ReportConfigCache;", "", "reportable", "", "reportCountThreshold", "", "reportInterval", "reportMsgSizeThreshold", "reportMsgTypes", "", "", "cacheTime", "", "(ZIIILjava/util/List;J)V", "getCacheTime", "()J", "getReportCountThreshold", "()I", "getReportInterval", "getReportMsgSizeThreshold", "getReportMsgTypes", "()Ljava/util/List;", "getReportable", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toJson", "toString", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ReportConfigCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long cacheTime;
    private final int reportCountThreshold;
    private final int reportInterval;
    private final int reportMsgSizeThreshold;
    private final List<String> reportMsgTypes;
    private final boolean reportable;

    /* JADX INFO: compiled from: PrivateReport.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/ReportConfigCache$Companion;", "", "()V", "fromJson", "Lcom/finogeeks/lib/applet/modules/report/model/ReportConfigCache;", "json", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final ReportConfigCache fromJson(String json) {
            Intrinsics.checkParameterIsNotNull(json, "json");
            try {
                return (ReportConfigCache) CommonKt.getGSon().fromJson(json, ReportConfigCache.class);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ReportConfigCache() {
        this(false, 0, 0, 0, null, 0L, 63, null);
    }

    public ReportConfigCache(boolean z, int i, int i2, int i3, List<String> reportMsgTypes, long j) {
        Intrinsics.checkParameterIsNotNull(reportMsgTypes, "reportMsgTypes");
        this.reportable = z;
        this.reportCountThreshold = i;
        this.reportInterval = i2;
        this.reportMsgSizeThreshold = i3;
        this.reportMsgTypes = reportMsgTypes;
        this.cacheTime = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReportConfigCache copy$default(ReportConfigCache reportConfigCache, boolean z, int i, int i2, int i3, List list, long j, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = reportConfigCache.reportable;
        }
        if ((i4 & 2) != 0) {
            i = reportConfigCache.reportCountThreshold;
        }
        int i5 = i;
        if ((i4 & 4) != 0) {
            i2 = reportConfigCache.reportInterval;
        }
        int i6 = i2;
        if ((i4 & 8) != 0) {
            i3 = reportConfigCache.reportMsgSizeThreshold;
        }
        int i7 = i3;
        if ((i4 & 16) != 0) {
            list = reportConfigCache.reportMsgTypes;
        }
        List list2 = list;
        if ((i4 & 32) != 0) {
            j = reportConfigCache.cacheTime;
        }
        return reportConfigCache.copy(z, i5, i6, i7, list2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getReportable() {
        return this.reportable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getReportCountThreshold() {
        return this.reportCountThreshold;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getReportInterval() {
        return this.reportInterval;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getReportMsgSizeThreshold() {
        return this.reportMsgSizeThreshold;
    }

    public final List<String> component5() {
        return this.reportMsgTypes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getCacheTime() {
        return this.cacheTime;
    }

    public final ReportConfigCache copy(boolean reportable, int reportCountThreshold, int reportInterval, int reportMsgSizeThreshold, List<String> reportMsgTypes, long cacheTime) {
        Intrinsics.checkParameterIsNotNull(reportMsgTypes, "reportMsgTypes");
        return new ReportConfigCache(reportable, reportCountThreshold, reportInterval, reportMsgSizeThreshold, reportMsgTypes, cacheTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportConfigCache)) {
            return false;
        }
        ReportConfigCache reportConfigCache = (ReportConfigCache) other;
        return this.reportable == reportConfigCache.reportable && this.reportCountThreshold == reportConfigCache.reportCountThreshold && this.reportInterval == reportConfigCache.reportInterval && this.reportMsgSizeThreshold == reportConfigCache.reportMsgSizeThreshold && Intrinsics.areEqual(this.reportMsgTypes, reportConfigCache.reportMsgTypes) && this.cacheTime == reportConfigCache.cacheTime;
    }

    public final long getCacheTime() {
        return this.cacheTime;
    }

    public final int getReportCountThreshold() {
        return this.reportCountThreshold;
    }

    public final int getReportInterval() {
        return this.reportInterval;
    }

    public final int getReportMsgSizeThreshold() {
        return this.reportMsgSizeThreshold;
    }

    public final List<String> getReportMsgTypes() {
        return this.reportMsgTypes;
    }

    public final boolean getReportable() {
        return this.reportable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    public int hashCode() {
        boolean z = this.reportable;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = ((((((r0 * 31) + this.reportCountThreshold) * 31) + this.reportInterval) * 31) + this.reportMsgSizeThreshold) * 31;
        List<String> list = this.reportMsgTypes;
        int iHashCode = (i + (list != null ? list.hashCode() : 0)) * 31;
        long j = this.cacheTime;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toJson() {
        String json = CommonKt.getGSon().toJson(this);
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(this)");
        return json;
    }

    public String toString() {
        return "ReportConfigCache(reportable=" + this.reportable + ", reportCountThreshold=" + this.reportCountThreshold + ", reportInterval=" + this.reportInterval + ", reportMsgSizeThreshold=" + this.reportMsgSizeThreshold + ", reportMsgTypes=" + this.reportMsgTypes + ", cacheTime=" + this.cacheTime + ")";
    }

    public /* synthetic */ ReportConfigCache(boolean z, int i, int i2, int i3, List list, long j, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? true : z, (i4 & 2) != 0 ? 100 : i, (i4 & 4) != 0 ? 43200000 : i2, (i4 & 8) != 0 ? 10240 : i3, (i4 & 16) != 0 ? CollectionsKt.listOf(EventKt.REPORT_EVENT_TYPE_APPLET_START) : list, (i4 & 32) != 0 ? -1L : j);
    }
}
