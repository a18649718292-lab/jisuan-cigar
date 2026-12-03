package com.finogeeks.lib.applet.modules.report.model;

import com.umeng.analytics.pro.f;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrivateReport.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\u0002\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\u0017\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fHÆ\u0003JU\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/PrivateReportRecord;", "", "app_info", "Lcom/finogeeks/lib/applet/modules/report/model/AppInfo;", "device_info", "Lcom/finogeeks/lib/applet/modules/report/model/DeviceInfo;", f.ax, "", "Lcom/finogeeks/lib/applet/modules/report/model/Event;", "report_time", "", "extend_info", "", "", "(Lcom/finogeeks/lib/applet/modules/report/model/AppInfo;Lcom/finogeeks/lib/applet/modules/report/model/DeviceInfo;Ljava/util/List;JLjava/util/Map;)V", "getApp_info", "()Lcom/finogeeks/lib/applet/modules/report/model/AppInfo;", "getDevice_info", "()Lcom/finogeeks/lib/applet/modules/report/model/DeviceInfo;", "getEvents", "()Ljava/util/List;", "getExtend_info", "()Ljava/util/Map;", "getReport_time", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PrivateReportRecord {
    private final AppInfo app_info;
    private final DeviceInfo device_info;
    private final List<Event<Object>> events;
    private final Map<String, Object> extend_info;
    private final long report_time;

    /* JADX WARN: Multi-variable type inference failed */
    public PrivateReportRecord(AppInfo app_info, DeviceInfo device_info, List<? extends Event<Object>> events, long j, Map<String, ? extends Object> extend_info) {
        Intrinsics.checkParameterIsNotNull(app_info, "app_info");
        Intrinsics.checkParameterIsNotNull(device_info, "device_info");
        Intrinsics.checkParameterIsNotNull(events, "events");
        Intrinsics.checkParameterIsNotNull(extend_info, "extend_info");
        this.app_info = app_info;
        this.device_info = device_info;
        this.events = events;
        this.report_time = j;
        this.extend_info = extend_info;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrivateReportRecord copy$default(PrivateReportRecord privateReportRecord, AppInfo appInfo, DeviceInfo deviceInfo, List list, long j, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            appInfo = privateReportRecord.app_info;
        }
        if ((i & 2) != 0) {
            deviceInfo = privateReportRecord.device_info;
        }
        DeviceInfo deviceInfo2 = deviceInfo;
        if ((i & 4) != 0) {
            list = privateReportRecord.events;
        }
        List list2 = list;
        if ((i & 8) != 0) {
            j = privateReportRecord.report_time;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            map = privateReportRecord.extend_info;
        }
        return privateReportRecord.copy(appInfo, deviceInfo2, list2, j2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AppInfo getApp_info() {
        return this.app_info;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeviceInfo getDevice_info() {
        return this.device_info;
    }

    public final List<Event<Object>> component3() {
        return this.events;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getReport_time() {
        return this.report_time;
    }

    public final Map<String, Object> component5() {
        return this.extend_info;
    }

    public final PrivateReportRecord copy(AppInfo app_info, DeviceInfo device_info, List<? extends Event<Object>> events, long report_time, Map<String, ? extends Object> extend_info) {
        Intrinsics.checkParameterIsNotNull(app_info, "app_info");
        Intrinsics.checkParameterIsNotNull(device_info, "device_info");
        Intrinsics.checkParameterIsNotNull(events, "events");
        Intrinsics.checkParameterIsNotNull(extend_info, "extend_info");
        return new PrivateReportRecord(app_info, device_info, events, report_time, extend_info);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivateReportRecord)) {
            return false;
        }
        PrivateReportRecord privateReportRecord = (PrivateReportRecord) other;
        return Intrinsics.areEqual(this.app_info, privateReportRecord.app_info) && Intrinsics.areEqual(this.device_info, privateReportRecord.device_info) && Intrinsics.areEqual(this.events, privateReportRecord.events) && this.report_time == privateReportRecord.report_time && Intrinsics.areEqual(this.extend_info, privateReportRecord.extend_info);
    }

    public final AppInfo getApp_info() {
        return this.app_info;
    }

    public final DeviceInfo getDevice_info() {
        return this.device_info;
    }

    public final List<Event<Object>> getEvents() {
        return this.events;
    }

    public final Map<String, Object> getExtend_info() {
        return this.extend_info;
    }

    public final long getReport_time() {
        return this.report_time;
    }

    public int hashCode() {
        AppInfo appInfo = this.app_info;
        int iHashCode = (appInfo != null ? appInfo.hashCode() : 0) * 31;
        DeviceInfo deviceInfo = this.device_info;
        int iHashCode2 = (iHashCode + (deviceInfo != null ? deviceInfo.hashCode() : 0)) * 31;
        List<Event<Object>> list = this.events;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        long j = this.report_time;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, Object> map = this.extend_info;
        return i + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "PrivateReportRecord(app_info=" + this.app_info + ", device_info=" + this.device_info + ", events=" + this.events + ", report_time=" + this.report_time + ", extend_info=" + this.extend_info + ")";
    }
}
