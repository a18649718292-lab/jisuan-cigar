package com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppletXComponentHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H&J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\nH\u0016JE\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001e2#\u0010\"\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010 ¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u001a0#H\u0016J\u001e\u0010'\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001eJ \u0010(\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\nH\u0016J\u0015\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u0010H\u0000¢\u0006\u0002\b+R\u001a\u0010\u0003\u001a\u00020\u0004X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@@X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010@@X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006-"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/AppletXComponentHandler;", "", "()V", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "getHost$finapplet_release", "()Lcom/finogeeks/lib/applet/main/host/Host;", "setHost$finapplet_release", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "<set-?>", "Landroid/view/View;", "xComponentView", "getXComponentView", "()Landroid/view/View;", "setXComponentView$finapplet_release", "(Landroid/view/View;)V", "Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/XComponentParams;", "xParams", "getXParams", "()Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/XComponentParams;", "setXParams$finapplet_release", "(Lcom/finogeeks/lib/applet/page/components/embed/xcomponent/XComponentParams;)V", "createXComponent", q2.b, "Landroid/app/Activity;", "destroyXComponent", "", "xComponent", "receiveXComponentEvent", "eventName", "", "data", "Lorg/json/JSONObject;", "id", "callback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "params", "sendEventToXComponent", "updateXComponent", "updateXComponentViewLayout", "newXParams", "updateXComponentViewLayout$finapplet_release", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class AppletXComponentHandler {
    private static final String TAG = "AppletXComponentHandler";
    public Host host;
    public View xComponentView;
    public XComponentParams xParams;

    public abstract View createXComponent(XComponentParams xParams, Activity activity);

    public void destroyXComponent(XComponentParams xParams, Activity activity, View xComponent) {
        Intrinsics.checkParameterIsNotNull(xParams, "xParams");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(xComponent, "xComponent");
        ViewParent parent = xComponent.getParent();
        if (!(parent instanceof ViewGroup)) {
            parent = null;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        if (viewGroup != null) {
            viewGroup.removeView(xComponent);
        }
    }

    public final Host getHost$finapplet_release() {
        Host host = this.host;
        if (host == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
        }
        return host;
    }

    public final View getXComponentView() {
        View view = this.xComponentView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("xComponentView");
        }
        return view;
    }

    public final XComponentParams getXParams() {
        XComponentParams xComponentParams = this.xParams;
        if (xComponentParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("xParams");
        }
        return xComponentParams;
    }

    public void receiveXComponentEvent(String eventName, JSONObject data, String id, Function1<? super JSONObject, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default(TAG, "receiveXComponentEvent: eventName = " + eventName + ", data = " + data + ", id = " + id, null, 4, null);
    }

    public final void sendEventToXComponent(String eventName, JSONObject params, String id) throws JSONException {
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(id, "id");
        FLog.d$default(TAG, "sendEventToXComponent: eventName = " + eventName + ", params = " + params + ", id = " + id, null, 4, null);
        Host host = this.host;
        if (host == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventName", eventName);
        jSONObject.put("params", params);
        jSONObject.put("id", id);
        HostBase.sendToServiceJSBridge$default(host, "onXComponentEvent", jSONObject.toString(), null, null, 12, null);
    }

    public final void setHost$finapplet_release(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "<set-?>");
        this.host = host;
    }

    public final void setXComponentView$finapplet_release(View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.xComponentView = view;
    }

    public final void setXParams$finapplet_release(XComponentParams xComponentParams) {
        Intrinsics.checkParameterIsNotNull(xComponentParams, "<set-?>");
        this.xParams = xComponentParams;
    }

    public void updateXComponent(XComponentParams xParams, Activity activity, View xComponent) {
        Intrinsics.checkParameterIsNotNull(xParams, "xParams");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(xComponent, "xComponent");
        FLog.d$default(TAG, "updateXComponent: xParams = " + xParams, null, 4, null);
    }

    public final void updateXComponentViewLayout$finapplet_release(XComponentParams newXParams) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(newXParams, "newXParams");
        View view = this.xComponentView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("xComponentView");
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        XComponentParams xComponentParams = this.xParams;
        if (xComponentParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("xParams");
        }
        boolean z2 = true;
        if (xComponentParams.getStyle().getWidth() != newXParams.getStyle().getWidth()) {
            View view2 = this.xComponentView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("xComponentView");
            }
            layoutParams.width = m.a(view2, newXParams.getStyle().getWidth());
            z = true;
        } else {
            z = false;
        }
        XComponentParams xComponentParams2 = this.xParams;
        if (xComponentParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("xParams");
        }
        if (xComponentParams2.getStyle().getHeight() != newXParams.getStyle().getHeight()) {
            View view3 = this.xComponentView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("xComponentView");
            }
            layoutParams.height = m.a(view3, newXParams.getStyle().getHeight());
        } else {
            z2 = z;
        }
        if (z2) {
            FLog.d$default(TAG, "updateXComponentViewLayout: newXParams = " + newXParams, null, 4, null);
            View view4 = this.xComponentView;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("xComponentView");
            }
            view4.setLayoutParams(layoutParams);
        }
    }
}
