package com.finogeeks.lib.applet.page.n.media;

import android.content.Context;
import android.view.View;
import com.finogeeks.lib.applet.interfaces.ILivePusher;
import com.finogeeks.lib.applet.interfaces.INativeView;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.InvokeNativeViewTaskParams;
import com.finogeeks.lib.applet.model.LivePusherParams;
import com.finogeeks.lib.applet.model.ShowNativeViewParams;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.umeng.analytics.pro.f;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.g.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: LivePusher.kt */
/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "已经被废弃了，使用 live 扩展库")
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R$\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/finogeeks/lib/applet/page/components/media/LivePusher;", "Lcom/finogeeks/lib/applet/interfaces/INativeView;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Landroid/content/Context;", f.X, "Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;", "params", "Lcom/finogeeks/lib/applet/interfaces/INativeView$EventChannel;", "eventChannel", "Landroid/view/View;", "onCreateView", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;Lcom/finogeeks/lib/applet/interfaces/INativeView$EventChannel;)Landroid/view/View;", "view", "", "onUpdateView", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;Landroid/view/View;)V", "", "nativeViewId", "onDestroyView", "(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;)V", "Lcom/finogeeks/lib/applet/model/InvokeNativeViewTaskParams;", "invokeNativeViewTaskParams", "nativeView", "Lcom/finogeeks/lib/applet/interfaces/INativeView$ICallback;", "callback", "onInvokeNativeViewTask", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/model/InvokeNativeViewTaskParams;Landroid/view/View;Lcom/finogeeks/lib/applet/interfaces/INativeView$ICallback;)V", "Lcom/finogeeks/lib/applet/interfaces/ILivePusher$EventHandler;", "eventHandler", "Lcom/finogeeks/lib/applet/interfaces/ILivePusher$EventHandler;", "getEventHandler", "()Lcom/finogeeks/lib/applet/interfaces/ILivePusher$EventHandler;", "setEventHandler", "(Lcom/finogeeks/lib/applet/interfaces/ILivePusher$EventHandler;)V", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/interfaces/ILivePusher;", "livePusher", "Lcom/finogeeks/lib/applet/interfaces/ILivePusher;", "getLivePusher", "()Lcom/finogeeks/lib/applet/interfaces/ILivePusher;", "setLivePusher", "(Lcom/finogeeks/lib/applet/interfaces/ILivePusher;)V", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class LivePusher implements INativeView {
    private ILivePusher a;
    private ILivePusher.EventHandler b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.g.c$a */
    /* JADX INFO: compiled from: LivePusher.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.g.c$b */
    /* JADX INFO: compiled from: LivePusher.kt */
    public static final class b implements ILivePusher.Callback {
        final /* synthetic */ INativeView.EventChannel a;

        b(INativeView.EventChannel eventChannel) {
            this.a = eventChannel;
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePusher.Callback
        public void onAudioVolumeNotify(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            this.a.send("live_pusher_audiovolumenotify", params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePusher.Callback
        public void onBgmComplete() {
            this.a.send("live_pusher_bgmcomplete", MapsKt.emptyMap());
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePusher.Callback
        public void onBgmProgress(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            this.a.send("live_pusher_bgmprogress", params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePusher.Callback
        public void onBgmStart() {
            this.a.send("live_pusher_bgmstart", MapsKt.emptyMap());
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePusher.Callback
        public void onError(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            this.a.send("live_pusher_error", params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePusher.Callback
        public void onNetStatus(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            this.a.send("live_pusher_netstatus", params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePusher.Callback
        public void onStateChange(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            this.a.send("live_pusher_statechange", params);
        }
    }

    static {
        new a(null);
    }

    public LivePusher(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    @Override // com.finogeeks.lib.applet.interfaces.INativeView
    public View onCreateView(Context context, ShowNativeViewParams params, INativeView.EventChannel eventChannel) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        View view;
        ILivePusher iLivePusher;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(eventChannel, "eventChannel");
        Map<String, String> mapZ = this.c.z();
        String str = mapZ != null ? mapZ.get("live-pusher") : null;
        if (str != null) {
            Class<?> cls = Class.forName(str);
            try {
                Object objNewInstance = cls.getConstructor(Host.class).newInstance(this.c);
                if (objNewInstance == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.interfaces.ILivePusher");
                }
                iLivePusher = (ILivePusher) objNewInstance;
                if (iLivePusher == null) {
                    Object objNewInstance2 = cls.newInstance();
                    if (objNewInstance2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.interfaces.ILivePusher");
                    }
                    iLivePusher = (ILivePusher) objNewInstance2;
                }
                this.a = iLivePusher;
            } catch (Exception unused) {
                iLivePusher = null;
            }
        }
        ILivePusher iLivePusher2 = this.a;
        if (iLivePusher2 != null) {
            Object objFromJson = CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(params.getParams()), (Class<Object>) LivePusherParams.class);
            Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gSon.fromJson(gSon.toJso…PusherParams::class.java)");
            view = iLivePusher2.onCreateLivePusher(context, (LivePusherParams) objFromJson, params, new b(eventChannel));
            if (view == null) {
                view = new View(context);
            }
        } else {
            view = new View(context);
        }
        ILivePusher iLivePusher3 = this.a;
        this.b = iLivePusher3 != null ? iLivePusher3.onCreateEventHandler(context, params.getNativeViewId(), view) : null;
        return view;
    }

    @Override // com.finogeeks.lib.applet.interfaces.INativeView
    public void onDestroyView(Context context, String nativeViewId, View view) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(nativeViewId, "nativeViewId");
        Intrinsics.checkParameterIsNotNull(view, "view");
        ILivePusher iLivePusher = this.a;
        if (iLivePusher != null) {
            iLivePusher.onDestroyLivePusher(context, nativeViewId, view);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.finogeeks.lib.applet.interfaces.INativeView
    public void onInvokeNativeViewTask(Context context, InvokeNativeViewTaskParams invokeNativeViewTaskParams, View nativeView, INativeView.ICallback callback) {
        ILivePusher.EventHandler eventHandler;
        ILivePusher.EventHandler eventHandler2;
        ILivePusher.EventHandler eventHandler3;
        ILivePusher.EventHandler eventHandler4;
        ILivePusher.EventHandler eventHandler5;
        ILivePusher.EventHandler eventHandler6;
        ILivePusher.EventHandler eventHandler7;
        ILivePusher.EventHandler eventHandler8;
        ILivePusher.EventHandler eventHandler9;
        ILivePusher.EventHandler eventHandler10;
        ILivePusher.EventHandler eventHandler11;
        ILivePusher.EventHandler eventHandler12;
        ILivePusher.EventHandler eventHandler13;
        ILivePusher.EventHandler eventHandler14;
        ILivePusher.EventHandler eventHandler15;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(invokeNativeViewTaskParams, "invokeNativeViewTaskParams");
        Intrinsics.checkParameterIsNotNull(nativeView, "nativeView");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String eventName = invokeNativeViewTaskParams.getEventName();
        switch (eventName.hashCode()) {
            case -1558849005:
                if (eventName.equals("livePusherStopPreview") && (eventHandler = this.b) != null) {
                    eventHandler.livePusherStopPreview(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case -1339848347:
                if (eventName.equals("livePusherPauseBGM") && (eventHandler2 = this.b) != null) {
                    eventHandler2.livePusherPauseBGM(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case -1233583800:
                if (eventName.equals("livePusherResumeBGM") && (eventHandler3 = this.b) != null) {
                    eventHandler3.livePusherResumeBGM(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case -1053339469:
                if (eventName.equals("livePusherSetBGMVolume") && (eventHandler4 = this.b) != null) {
                    eventHandler4.livePusherSetBGMVolume(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case -1017592992:
                if (eventName.equals("livePusherResume") && (eventHandler5 = this.b) != null) {
                    eventHandler5.livePusherResume(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case -611702347:
                if (eventName.equals("livePusherToggleTorch") && (eventHandler6 = this.b) != null) {
                    eventHandler6.livePusherToggleTorch(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case -554950926:
                if (eventName.equals("livePusherSetMICVolume") && (eventHandler7 = this.b) != null) {
                    eventHandler7.livePusherSetMICVolume(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case -167555949:
                if (eventName.equals("livePusherStopBGM") && (eventHandler8 = this.b) != null) {
                    eventHandler8.livePusherStopBGM(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case 657946723:
                if (eventName.equals("livePusherPause") && (eventHandler9 = this.b) != null) {
                    eventHandler9.livePusherPause(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case 661264079:
                if (eventName.equals("livePusherStart") && (eventHandler10 = this.b) != null) {
                    eventHandler10.livePusherStart(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case 914746873:
                if (eventName.equals("livePusherStartPreview") && (eventHandler11 = this.b) != null) {
                    eventHandler11.livePusherStartPreview(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case 1223205921:
                if (eventName.equals("livePusherPlayBGM") && (eventHandler12 = this.b) != null) {
                    eventHandler12.livePusherPlayBGM(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case 1545352181:
                if (eventName.equals("livePusherStop") && (eventHandler13 = this.b) != null) {
                    eventHandler13.livePusherStop(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case 1966329911:
                if (eventName.equals("livePusherSnapshot") && (eventHandler14 = this.b) != null) {
                    eventHandler14.livePusherSnapshot(invokeNativeViewTaskParams.getData(), callback);
                    break;
                }
                break;
            case 2134489196:
                if (eventName.equals("livePusherSwitchCamera") && (eventHandler15 = this.b) != null) {
                    eventHandler15.livePusherSwitchCamera(invokeNativeViewTaskParams.getData(), callback);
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
        ILivePusher iLivePusher = this.a;
        if (iLivePusher != null) {
            Map<String, Object> params2 = params.getParams();
            iLivePusher.onUpdateLivePusher(context, (params2 == null || params2.isEmpty()) ? null : (LivePusherParams) CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(params.getParams()), LivePusherParams.class), params, view);
        }
    }
}
