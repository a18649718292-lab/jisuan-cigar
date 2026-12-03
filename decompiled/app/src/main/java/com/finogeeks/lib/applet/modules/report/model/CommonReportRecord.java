package com.finogeeks.lib.applet.modules.report.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonReport.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/CommonReportRecord;", "", "app_info", "Lcom/finogeeks/lib/applet/modules/report/model/CommonAppInfo;", "device_info", "Lcom/finogeeks/lib/applet/modules/report/model/DeviceInfo;", "report_time", "", "(Lcom/finogeeks/lib/applet/modules/report/model/CommonAppInfo;Lcom/finogeeks/lib/applet/modules/report/model/DeviceInfo;J)V", "getApp_info", "()Lcom/finogeeks/lib/applet/modules/report/model/CommonAppInfo;", "getDevice_info", "()Lcom/finogeeks/lib/applet/modules/report/model/DeviceInfo;", "getReport_time", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class CommonReportRecord {
    private final CommonAppInfo app_info;
    private final DeviceInfo device_info;
    private final long report_time;

    public CommonReportRecord(CommonAppInfo app_info, DeviceInfo device_info, long j) {
        Intrinsics.checkParameterIsNotNull(app_info, "app_info");
        Intrinsics.checkParameterIsNotNull(device_info, "device_info");
        this.app_info = app_info;
        this.device_info = device_info;
        this.report_time = j;
    }

    public static /* synthetic */ CommonReportRecord copy$default(CommonReportRecord commonReportRecord, CommonAppInfo commonAppInfo, DeviceInfo deviceInfo, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            commonAppInfo = commonReportRecord.app_info;
        }
        if ((i & 2) != 0) {
            deviceInfo = commonReportRecord.device_info;
        }
        if ((i & 4) != 0) {
            j = commonReportRecord.report_time;
        }
        return commonReportRecord.copy(commonAppInfo, deviceInfo, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CommonAppInfo getApp_info() {
        return this.app_info;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeviceInfo getDevice_info() {
        return this.device_info;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getReport_time() {
        return this.report_time;
    }

    public final CommonReportRecord copy(CommonAppInfo app_info, DeviceInfo device_info, long report_time) {
        Intrinsics.checkParameterIsNotNull(app_info, "app_info");
        Intrinsics.checkParameterIsNotNull(device_info, "device_info");
        return new CommonReportRecord(app_info, device_info, report_time);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonReportRecord)) {
            return false;
        }
        CommonReportRecord commonReportRecord = (CommonReportRecord) other;
        return Intrinsics.areEqual(this.app_info, commonReportRecord.app_info) && Intrinsics.areEqual(this.device_info, commonReportRecord.device_info) && this.report_time == commonReportRecord.report_time;
    }

    public final CommonAppInfo getApp_info() {
        return this.app_info;
    }

    public final DeviceInfo getDevice_info() {
        return this.device_info;
    }

    public final long getReport_time() {
        return this.report_time;
    }

    public int hashCode() {
        CommonAppInfo commonAppInfo = this.app_info;
        int iHashCode = (commonAppInfo != null ? commonAppInfo.hashCode() : 0) * 31;
        DeviceInfo deviceInfo = this.device_info;
        int iHashCode2 = (iHashCode + (deviceInfo != null ? deviceInfo.hashCode() : 0)) * 31;
        long j = this.report_time;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "CommonReportRecord(app_info=" + this.app_info + ", device_info=" + this.device_info + ", report_time=" + this.report_time + ")";
    }
}
