package com.finogeeks.lib.applet.page.n.media;

import android.content.Context;
import android.view.View;
import com.finogeeks.lib.applet.interfaces.ICamera;
import com.finogeeks.lib.applet.interfaces.INativeView;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.CameraParams;
import com.finogeeks.lib.applet.model.InvokeNativeViewTaskParams;
import com.finogeeks.lib.applet.model.ShowNativeViewParams;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.umeng.analytics.pro.f;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.g.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Camera.kt */
/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "已经被废弃了， 已经支持camera标签了")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0012H\u0016J(\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020#H\u0016J \u0010$\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0012H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/media/Camera;", "Lcom/finogeeks/lib/applet/interfaces/INativeView;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", UserMessageType.CAMERA, "Lcom/finogeeks/lib/applet/interfaces/ICamera;", "getCamera", "()Lcom/finogeeks/lib/applet/interfaces/ICamera;", "setCamera", "(Lcom/finogeeks/lib/applet/interfaces/ICamera;)V", "eventHandler", "Lcom/finogeeks/lib/applet/interfaces/ICamera$EventHandler;", "getEventHandler", "()Lcom/finogeeks/lib/applet/interfaces/ICamera$EventHandler;", "setEventHandler", "(Lcom/finogeeks/lib/applet/interfaces/ICamera$EventHandler;)V", "onCreateView", "Landroid/view/View;", f.X, "Landroid/content/Context;", "params", "Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;", "eventChannel", "Lcom/finogeeks/lib/applet/interfaces/INativeView$EventChannel;", "onDestroyView", "", "nativeViewId", "", "view", "onInvokeNativeViewTask", "invokeNativeViewTaskParams", "Lcom/finogeeks/lib/applet/model/InvokeNativeViewTaskParams;", "nativeView", "callback", "Lcom/finogeeks/lib/applet/interfaces/INativeView$ICallback;", "onUpdateView", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class Camera implements INativeView {
    private ICamera a;
    private ICamera.EventHandler b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.g.a$a */
    /* JADX INFO: compiled from: Camera.kt */
    public static final class a implements ICamera.Callback {
        final /* synthetic */ INativeView.EventChannel a;

        a(INativeView.EventChannel eventChannel) {
            this.a = eventChannel;
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICamera.Callback
        public void onError() {
            this.a.send("camera_error", MapsKt.emptyMap());
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICamera.Callback
        public void onInitDone(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            this.a.send("camera_initdone", params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICamera.Callback
        public void onScanCode(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            this.a.send("camera_scancode", params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICamera.Callback
        public void onStop() {
            this.a.send("camera_stop", MapsKt.emptyMap());
        }
    }

    public Camera(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
    @Override // com.finogeeks.lib.applet.interfaces.INativeView
    public View onCreateView(Context context, ShowNativeViewParams params, INativeView.EventChannel eventChannel) throws IllegalAccessException, InstantiationException {
        View view;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(eventChannel, "eventChannel");
        Map<String, String> mapZ = this.c.z();
        String str = mapZ != null ? mapZ.get(UserMessageType.CAMERA) : null;
        if (str != null) {
            Object objNewInstance = Class.forName(str).newInstance();
            if (objNewInstance == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.interfaces.ICamera");
            }
            this.a = (ICamera) objNewInstance;
        }
        ICamera iCamera = this.a;
        if (iCamera != null) {
            Object objFromJson = CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(params.getParams()), (Class<Object>) CameraParams.class);
            Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gSon.fromJson(gSon.toJso…CameraParams::class.java)");
            view = iCamera.onCreateCamera(context, (CameraParams) objFromJson, params, new a(eventChannel));
            if (view == null) {
                view = new View(context);
            }
        } else {
            view = new View(context);
        }
        ICamera iCamera2 = this.a;
        this.b = iCamera2 != null ? iCamera2.onCreateEventHandler(context, params.getNativeViewId(), view) : null;
        return view;
    }

    @Override // com.finogeeks.lib.applet.interfaces.INativeView
    public void onDestroyView(Context context, String nativeViewId, View view) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(nativeViewId, "nativeViewId");
        Intrinsics.checkParameterIsNotNull(view, "view");
        ICamera iCamera = this.a;
        if (iCamera != null) {
            iCamera.onDestroyCamera(context, nativeViewId, view);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.finogeeks.lib.applet.interfaces.INativeView
    public void onInvokeNativeViewTask(Context context, InvokeNativeViewTaskParams invokeNativeViewTaskParams, View nativeView, INativeView.ICallback callback) {
        ICamera.EventHandler eventHandler;
        ICamera.EventHandler eventHandler2;
        ICamera.EventHandler eventHandler3;
        ICamera.EventHandler eventHandler4;
        ICamera.EventHandler eventHandler5;
        ICamera.EventHandler eventHandler6;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(invokeNativeViewTaskParams, "invokeNativeViewTaskParams");
        Intrinsics.checkParameterIsNotNull(nativeView, "nativeView");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String eventName = invokeNativeViewTaskParams.getEventName();
        switch (eventName.hashCode()) {
            case -1535555942:
                if (eventName.equals("setCameraZoom") && (eventHandler = this.b) != null) {
                    eventHandler.setCameraZoom(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case -1179205722:
                if (eventName.equals("cameraFrameListenerStart") && (eventHandler2 = this.b) != null) {
                    eventHandler2.cameraFrameListenerStart(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case -476257530:
                if (eventName.equals("takeCameraPhoto") && (eventHandler3 = this.b) != null) {
                    eventHandler3.takeCameraPhoto(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case -163184296:
                if (eventName.equals("startCameraRecord") && (eventHandler4 = this.b) != null) {
                    eventHandler4.startCameraRecord(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case -38038466:
                if (eventName.equals("cameraFrameListenerStop") && (eventHandler5 = this.b) != null) {
                    eventHandler5.cameraFrameListenerStop(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case 604558584:
                if (eventName.equals("stopCameraRecord") && (eventHandler6 = this.b) != null) {
                    eventHandler6.stopCameraRecord(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.INativeView
    public void onUpdateView(Context context, ShowNativeViewParams params, View view) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(view, "view");
        ICamera iCamera = this.a;
        if (iCamera != null) {
            Map<String, Object> params2 = params.getParams();
            iCamera.onUpdateCamera(context, (params2 == null || params2.isEmpty()) ? null : (CameraParams) CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(params.getParams()), CameraParams.class), params, view);
        }
    }
}
