package com.finogeeks.lib.applet.sdk.component;

import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComponentCallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u001a\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH&¨\u0006\u0011"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/component/ComponentCallback;", "", "onComponentCreated", "", "componentHolder", "Lcom/finogeeks/lib/applet/sdk/component/ComponentHolder;", "onContentLoaded", "onContentSizeChanged", "width", "", "height", "onError", "code", f.U, "", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface ComponentCallback {
    void onComponentCreated(ComponentHolder componentHolder);

    void onContentLoaded();

    void onContentSizeChanged(int width, int height);

    void onError(int code, String error);

    void onSuccess(String result);
}
