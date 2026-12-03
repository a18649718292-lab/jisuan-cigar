package com.finogeeks.lib.applet.p012rest.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: report.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0013\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tHÆ\u0003JR\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020\nHÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR \u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/ReportConfig;", "", "reportable", "", "reportCountThreshold", "", "reportInterval", "reportMsgSizeThreshold", "reportMsgTypes", "", "", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getReportCountThreshold", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReportInterval", "getReportMsgSizeThreshold", "getReportMsgTypes", "()Ljava/util/List;", "getReportable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcom/finogeeks/lib/applet/rest/model/ReportConfig;", "equals", "other", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ReportConfig {

    @SerializedName("reportCountThreshold")
    private final Integer reportCountThreshold;

    @SerializedName("reportInterval")
    private final Integer reportInterval;

    @SerializedName("reportMsgSizeThreshold")
    private final Integer reportMsgSizeThreshold;

    @SerializedName("reportMsgTypes")
    private final List<String> reportMsgTypes;

    @SerializedName("reportable")
    private final Boolean reportable;

    public ReportConfig() {
        this(null, null, null, null, null, 31, null);
    }

    public ReportConfig(Boolean bool, Integer num, Integer num2, Integer num3, List<String> list) {
        this.reportable = bool;
        this.reportCountThreshold = num;
        this.reportInterval = num2;
        this.reportMsgSizeThreshold = num3;
        this.reportMsgTypes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReportConfig copy$default(ReportConfig reportConfig, Boolean bool, Integer num, Integer num2, Integer num3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = reportConfig.reportable;
        }
        if ((i & 2) != 0) {
            num = reportConfig.reportCountThreshold;
        }
        Integer num4 = num;
        if ((i & 4) != 0) {
            num2 = reportConfig.reportInterval;
        }
        Integer num5 = num2;
        if ((i & 8) != 0) {
            num3 = reportConfig.reportMsgSizeThreshold;
        }
        Integer num6 = num3;
        if ((i & 16) != 0) {
            list = reportConfig.reportMsgTypes;
        }
        return reportConfig.copy(bool, num4, num5, num6, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getReportable() {
        return this.reportable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getReportCountThreshold() {
        return this.reportCountThreshold;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getReportInterval() {
        return this.reportInterval;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getReportMsgSizeThreshold() {
        return this.reportMsgSizeThreshold;
    }

    public final List<String> component5() {
        return this.reportMsgTypes;
    }

    public final ReportConfig copy(Boolean reportable, Integer reportCountThreshold, Integer reportInterval, Integer reportMsgSizeThreshold, List<String> reportMsgTypes) {
        return new ReportConfig(reportable, reportCountThreshold, reportInterval, reportMsgSizeThreshold, reportMsgTypes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportConfig)) {
            return false;
        }
        ReportConfig reportConfig = (ReportConfig) other;
        return Intrinsics.areEqual(this.reportable, reportConfig.reportable) && Intrinsics.areEqual(this.reportCountThreshold, reportConfig.reportCountThreshold) && Intrinsics.areEqual(this.reportInterval, reportConfig.reportInterval) && Intrinsics.areEqual(this.reportMsgSizeThreshold, reportConfig.reportMsgSizeThreshold) && Intrinsics.areEqual(this.reportMsgTypes, reportConfig.reportMsgTypes);
    }

    public final Integer getReportCountThreshold() {
        return this.reportCountThreshold;
    }

    public final Integer getReportInterval() {
        return this.reportInterval;
    }

    public final Integer getReportMsgSizeThreshold() {
        return this.reportMsgSizeThreshold;
    }

    public final List<String> getReportMsgTypes() {
        return this.reportMsgTypes;
    }

    public final Boolean getReportable() {
        return this.reportable;
    }

    public int hashCode() {
        Boolean bool = this.reportable;
        int iHashCode = (bool != null ? bool.hashCode() : 0) * 31;
        Integer num = this.reportCountThreshold;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.reportInterval;
        int iHashCode3 = (iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.reportMsgSizeThreshold;
        int iHashCode4 = (iHashCode3 + (num3 != null ? num3.hashCode() : 0)) * 31;
        List<String> list = this.reportMsgTypes;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ReportConfig(reportable=" + this.reportable + ", reportCountThreshold=" + this.reportCountThreshold + ", reportInterval=" + this.reportInterval + ", reportMsgSizeThreshold=" + this.reportMsgSizeThreshold + ", reportMsgTypes=" + this.reportMsgTypes + ")";
    }

    public /* synthetic */ ReportConfig(Boolean bool, Integer num, Integer num2, Integer num3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : num3, (i & 16) != 0 ? null : list);
    }
}
