package com.finogeeks.lib.applet.modules.callback;

import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;

/* JADX INFO: compiled from: FinSimpleCallback.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016J\u0015\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "T", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "()V", "onError", "", "code", "", f.U, "", "onProgress", "status", "info", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "(Ljava/lang/Object;)V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class FinSimpleCallback<T> implements FinCallback<T> {
    @Override // com.finogeeks.lib.applet.interfaces.FinCallback
    public void onError(int code, String error) {
    }

    @Override // com.finogeeks.lib.applet.interfaces.FinCallback
    public void onProgress(int status, String info) {
    }

    @Override // com.finogeeks.lib.applet.interfaces.FinCallback
    public void onSuccess(T result) {
    }
}
