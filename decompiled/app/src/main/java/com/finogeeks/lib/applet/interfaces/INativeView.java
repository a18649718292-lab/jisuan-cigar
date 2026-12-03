package com.finogeeks.lib.applet.interfaces;

import android.content.Context;
import android.view.View;
import com.finogeeks.lib.applet.model.InvokeNativeViewTaskParams;
import com.finogeeks.lib.applet.model.ShowNativeViewParams;
import com.umeng.analytics.pro.f;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: INativeView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\u0016\u0017J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J \u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H&J(\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J \u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0003H&¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/interfaces/INativeView;", "", "onCreateView", "Landroid/view/View;", f.X, "Landroid/content/Context;", "params", "Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;", "eventChannel", "Lcom/finogeeks/lib/applet/interfaces/INativeView$EventChannel;", "onDestroyView", "", "nativeViewId", "", "view", "onInvokeNativeViewTask", "invokeNativeViewTaskParams", "Lcom/finogeeks/lib/applet/model/InvokeNativeViewTaskParams;", "nativeView", "callback", "Lcom/finogeeks/lib/applet/interfaces/INativeView$ICallback;", "onUpdateView", "EventChannel", "ICallback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface INativeView {

    /* JADX INFO: compiled from: INativeView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0007H&¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/interfaces/INativeView$EventChannel;", "", "send", "", "eventName", "", "detail", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface EventChannel {
        void send(String eventName, Map<String, ? extends Object> detail);
    }

    /* JADX INFO: compiled from: INativeView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H&J\u001c\u0010\u0007\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H&¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/interfaces/INativeView$ICallback;", "", "onFail", "", "data", "", "", "onSuccess", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface ICallback {
        void onFail(Map<String, ? extends Object> data);

        void onSuccess(Map<String, ? extends Object> data);
    }

    View onCreateView(Context context, ShowNativeViewParams params, EventChannel eventChannel);

    void onDestroyView(Context context, String nativeViewId, View view);

    void onInvokeNativeViewTask(Context context, InvokeNativeViewTaskParams invokeNativeViewTaskParams, View nativeView, ICallback callback);

    void onUpdateView(Context context, ShowNativeViewParams params, View view);
}
