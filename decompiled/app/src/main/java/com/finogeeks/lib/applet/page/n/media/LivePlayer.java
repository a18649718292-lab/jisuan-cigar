package com.finogeeks.lib.applet.page.n.media;

import android.content.Context;
import android.view.View;
import com.finogeeks.lib.applet.interfaces.ILivePlayer;
import com.finogeeks.lib.applet.interfaces.INativeView;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.InvokeNativeViewTaskParams;
import com.finogeeks.lib.applet.model.LivePlayerParams;
import com.finogeeks.lib.applet.model.ShowNativeViewParams;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.umeng.analytics.pro.f;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.g.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: LivePlayer.kt */
/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "已经被废弃了，使用 live 扩展库")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0012H\u0016J(\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020#H\u0016J \u0010$\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0012H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/media/LivePlayer;", "Lcom/finogeeks/lib/applet/interfaces/INativeView;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "eventHandler", "Lcom/finogeeks/lib/applet/interfaces/ILivePlayer$EventHandler;", "getEventHandler", "()Lcom/finogeeks/lib/applet/interfaces/ILivePlayer$EventHandler;", "setEventHandler", "(Lcom/finogeeks/lib/applet/interfaces/ILivePlayer$EventHandler;)V", "livePlayer", "Lcom/finogeeks/lib/applet/interfaces/ILivePlayer;", "getLivePlayer", "()Lcom/finogeeks/lib/applet/interfaces/ILivePlayer;", "setLivePlayer", "(Lcom/finogeeks/lib/applet/interfaces/ILivePlayer;)V", "onCreateView", "Landroid/view/View;", f.X, "Landroid/content/Context;", "params", "Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;", "eventChannel", "Lcom/finogeeks/lib/applet/interfaces/INativeView$EventChannel;", "onDestroyView", "", "nativeViewId", "", "view", "onInvokeNativeViewTask", "invokeNativeViewTaskParams", "Lcom/finogeeks/lib/applet/model/InvokeNativeViewTaskParams;", "nativeView", "callback", "Lcom/finogeeks/lib/applet/interfaces/INativeView$ICallback;", "onUpdateView", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class LivePlayer implements INativeView {
    private ILivePlayer a;
    private ILivePlayer.EventHandler b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.g.b$a */
    /* JADX INFO: compiled from: LivePlayer.kt */
    public static final class a implements ILivePlayer.Callback {
        final /* synthetic */ INativeView.EventChannel a;

        a(INativeView.EventChannel eventChannel) {
            this.a = eventChannel;
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
        public void onAudioVolumeNotify(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            this.a.send("live_player_audiovolumenotify", params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
        public void onEnterPictureInPicture() {
            this.a.send("live_player_enterpictureinpicture", MapsKt.emptyMap());
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
        public void onFullScreenChange(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            this.a.send("live_player_fullscreenchange", params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
        public void onLeavePictureInPicture() {
            this.a.send("live_player_leavepictureinpicture", MapsKt.emptyMap());
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
        public void onNetStatus(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            this.a.send("live_player_netstatus", params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
        public void onObjectFit(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            this.a.send("live_player_objectfit", params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
        public void onStateChange(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            this.a.send("live_player_statechange", params);
        }
    }

    public LivePlayer(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    @Override // com.finogeeks.lib.applet.interfaces.INativeView
    public View onCreateView(Context context, ShowNativeViewParams params, INativeView.EventChannel eventChannel) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        View view;
        ILivePlayer iLivePlayer;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(eventChannel, "eventChannel");
        Map<String, String> mapZ = this.c.z();
        String str = mapZ != null ? mapZ.get("live-player") : null;
        if (str != null) {
            Class<?> cls = Class.forName(str);
            try {
                Object objNewInstance = cls.getConstructor(Host.class).newInstance(this.c);
                if (objNewInstance == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.interfaces.ILivePlayer");
                }
                iLivePlayer = (ILivePlayer) objNewInstance;
                if (iLivePlayer == null) {
                    Object objNewInstance2 = cls.newInstance();
                    if (objNewInstance2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.interfaces.ILivePlayer");
                    }
                    iLivePlayer = (ILivePlayer) objNewInstance2;
                }
                this.a = iLivePlayer;
            } catch (Exception unused) {
                iLivePlayer = null;
            }
        }
        ILivePlayer iLivePlayer2 = this.a;
        if (iLivePlayer2 != null) {
            Object objFromJson = CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(params.getParams()), (Class<Object>) LivePlayerParams.class);
            Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gSon.fromJson(gSon.toJso…PlayerParams::class.java)");
            view = iLivePlayer2.onCreateLivePlayer(context, (LivePlayerParams) objFromJson, params, new a(eventChannel));
            if (view == null) {
                view = new View(context);
            }
        } else {
            view = new View(context);
        }
        ILivePlayer iLivePlayer3 = this.a;
        this.b = iLivePlayer3 != null ? iLivePlayer3.onCreateEventHandler(context, params.getNativeViewId(), view) : null;
        return view;
    }

    @Override // com.finogeeks.lib.applet.interfaces.INativeView
    public void onDestroyView(Context context, String nativeViewId, View view) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(nativeViewId, "nativeViewId");
        Intrinsics.checkParameterIsNotNull(view, "view");
        ILivePlayer iLivePlayer = this.a;
        if (iLivePlayer != null) {
            iLivePlayer.onDestroyLivePlayer(context, nativeViewId, view);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.finogeeks.lib.applet.interfaces.INativeView
    public void onInvokeNativeViewTask(Context context, InvokeNativeViewTaskParams invokeNativeViewTaskParams, View nativeView, INativeView.ICallback callback) {
        ILivePlayer.EventHandler eventHandler;
        ILivePlayer.EventHandler eventHandler2;
        ILivePlayer.EventHandler eventHandler3;
        ILivePlayer.EventHandler eventHandler4;
        ILivePlayer.EventHandler eventHandler5;
        ILivePlayer.EventHandler eventHandler6;
        ILivePlayer.EventHandler eventHandler7;
        ILivePlayer.EventHandler eventHandler8;
        ILivePlayer.EventHandler eventHandler9;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(invokeNativeViewTaskParams, "invokeNativeViewTaskParams");
        Intrinsics.checkParameterIsNotNull(nativeView, "nativeView");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String eventName = invokeNativeViewTaskParams.getEventName();
        switch (eventName.hashCode()) {
            case -1825073018:
                if (eventName.equals("livePlayerExitPictureInPicture") && (eventHandler = this.b) != null) {
                    eventHandler.livePlayerExitPictureInPicture(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case -1503853783:
                if (eventName.equals("liveplayerPause") && (eventHandler2 = this.b) != null) {
                    eventHandler2.liveplayerPause(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case -1492908111:
                if (eventName.equals("liveplayerSnapshot") && (eventHandler3 = this.b) != null) {
                    eventHandler3.liveplayerSnapshot(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case -464045969:
                if (eventName.equals("liveplayerStop") && (eventHandler4 = this.b) != null) {
                    eventHandler4.liveplayerStop(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case 297414630:
                if (eventName.equals("livePlayerExitFullScreen") && (eventHandler5 = this.b) != null) {
                    eventHandler5.livePlayerExitFullScreen(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case 686068058:
                if (eventName.equals("liveplayerResume") && (eventHandler6 = this.b) != null) {
                    eventHandler6.liveplayerResume(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case 1529241254:
                if (eventName.equals("livePlayerMute") && (eventHandler7 = this.b) != null) {
                    eventHandler7.livePlayerMute(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case 1529321409:
                if (eventName.equals("livePlayerPlay") && (eventHandler8 = this.b) != null) {
                    eventHandler8.livePlayerPlay(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case 1980381309:
                if (eventName.equals("liveplayerRequestFullScreen") && (eventHandler9 = this.b) != null) {
                    eventHandler9.liveplayerRequestFullScreen(invokeNativeViewTaskParams.getData(), callback);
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
        ILivePlayer iLivePlayer = this.a;
        if (iLivePlayer != null) {
            Map<String, Object> params2 = params.getParams();
            iLivePlayer.onUpdateLivePlayer(context, (params2 == null || params2.isEmpty()) ? null : (LivePlayerParams) CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(params.getParams()), LivePlayerParams.class), params, view);
        }
    }
}
