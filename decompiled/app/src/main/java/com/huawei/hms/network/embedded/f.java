package com.huawei.hms.network.embedded;

import android.content.Context;
import com.huawei.hms.network.ComposedNetworkKit;
import com.huawei.hms.network.api.advance.AdvanceNetworkKit;
import com.huawei.hms.network.api.advance.BandwidthCallBack;
import com.huawei.hms.network.api.advance.ReportCallBack;
import com.huawei.hms.network.api.advance.WrapperLogger;
import com.huawei.hms.network.netdiag.qoe.QoeMetrics;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class f extends AdvanceNetworkKit {
    public static final String a = "NetworkKitAdvImpl";
    public static final AdvanceNetworkKit b = new f();

    public static AdvanceNetworkKit getInstance() {
        return b;
    }

    public void addQuicHint(boolean z, String... strArr) {
        ComposedNetworkKit.getInstance().addQuicHint(z, strArr);
    }

    public boolean checkConnectivity() {
        return ComposedNetworkKit.getInstance().checkConnectivity();
    }

    public void doAction(String str) {
        ComposedNetworkKit.getInstance().doAction(str);
    }

    public void evictAllConnections() {
        ComposedNetworkKit.getInstance().evictAllConnections();
    }

    public String getNetworkMetrics() {
        return ComposedNetworkKit.getInstance().getNetworkMetrics();
    }

    public String getOption(String str) {
        return ComposedNetworkKit.getInstance().getOption("", str);
    }

    public QoeMetrics getQoeMetrics() {
        return ComposedNetworkKit.getInstance().getQoeMetrics();
    }

    public Map<String, Integer> getSignalMetrics() {
        return ComposedNetworkKit.getInstance().getSignalMetrics();
    }

    public void initConnectionPool(int i, long j, TimeUnit timeUnit) {
        ComposedNetworkKit.getInstance().initConnectionPool(i, j, timeUnit);
    }

    public void initKit(Context context, String str) {
        ComposedNetworkKit.getInstance().initKit(context, str);
    }

    public void registerBandwidthCallback(String str, int i, BandwidthCallBack bandwidthCallBack) {
        if (bandwidthCallBack == null) {
            return;
        }
        ComposedNetworkKit.getInstance().registerBandwidthCallback(str, i, bandwidthCallBack);
    }

    public void reloadQuic() {
        ComposedNetworkKit.getInstance().reloadQuic();
    }

    public void setLogEnableLevel(int i) {
        ComposedNetworkKit.getInstance().setLogEnableLevel(i);
    }

    public void setOptions(String str) {
        ComposedNetworkKit.getInstance().setOptions(str);
    }

    public void setReportCallback(ReportCallBack reportCallBack) {
        if (reportCallBack == null) {
            return;
        }
        ComposedNetworkKit.getInstance().setReportCallback(reportCallBack);
    }

    public void setWrapperLogger(WrapperLogger wrapperLogger, boolean z) {
        ComposedNetworkKit.getInstance().setWrapperLogger(wrapperLogger, z);
    }
}
