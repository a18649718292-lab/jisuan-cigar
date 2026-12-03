package com.finogeeks.lib.applet.sdk.api;

import com.finogeeks.lib.applet.sdk.model.Performance;
import com.huawei.hms.network.embedded.k;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: IAppletPerformanceManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\nH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IAppletPerformanceManager;", "", "addPerformance", "", "performance", "Lcom/finogeeks/lib/applet/sdk/model/Performance;", "enablePerformanceObserver", k.g, "", "entryTypes", "", "", "getPerformanceList", "setPerformanceBufferSize", "bufferSize", "", "traceEventEnd", "traceEventStart", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IAppletPerformanceManager {
    void addPerformance(Performance performance);

    void enablePerformanceObserver(boolean enable, List<String> entryTypes);

    List<Performance> getPerformanceList();

    void setPerformanceBufferSize(int bufferSize);

    void traceEventEnd(Performance performance);

    void traceEventStart(Performance performance);
}
