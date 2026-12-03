package com.finogeeks.lib.applet.webview;

import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import kotlin.Metadata;

/* JADX INFO: compiled from: JsResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/finogeeks/lib/applet/webview/JsPromptResult;", "Lcom/finogeeks/lib/applet/webview/JsResult;", "confirm", "", WiseOpenHianalyticsData.UNION_RESULT, "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface JsPromptResult extends JsResult {
    void confirm(String result);
}
