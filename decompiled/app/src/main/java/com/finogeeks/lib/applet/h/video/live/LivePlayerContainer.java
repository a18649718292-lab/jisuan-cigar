package com.finogeeks.lib.applet.h.video.live;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.interfaces.ILivePlayer;
import com.finogeeks.lib.applet.interfaces.INativeView;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.model.InvokeNativeViewTaskParams;
import com.finogeeks.lib.applet.model.LivePlayerParams;
import com.finogeeks.lib.applet.model.NativeViewEvent;
import com.finogeeks.lib.applet.model.NativeViewStyle;
import com.finogeeks.lib.applet.model.ShowNativeViewParams;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.h;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.OnPageDisplayListener;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import com.finogeeks.lib.applet.widget.FrameContainer;
import com.sunmi.render.RenderConsts;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: LivePlayerContainer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000«\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\b\u0006*\u0001g\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001kB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ:\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00070\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010!J!\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010*\u001a\u00020\u00072\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u001d\u0010.\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\u000f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b0\u00101J'\u00107\u001a\u00020\u00072\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u0010-\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0007¢\u0006\u0004\b9\u0010\tJ\r\u0010:\u001a\u00020\u0007¢\u0006\u0004\b:\u0010\tJ\u0019\u0010<\u001a\u00020\u00072\b\b\u0002\u0010;\u001a\u00020\u000fH\u0002¢\u0006\u0004\b<\u0010=J!\u0010?\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u001b2\b\u0010>\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\u00072\b\b\u0002\u0010;\u001a\u00020\u000fH\u0002¢\u0006\u0004\bA\u0010=J1\u0010F\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020D0C¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\u00072\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010KJ!\u0010L\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u001b2\b\u0010>\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bL\u0010@J#\u0010M\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bM\u0010NJ!\u0010O\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u001b2\b\u0010>\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bO\u0010@J\u0017\u0010P\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\bP\u0010QJ)\u0010U\u001a\u00020\u00072\u0006\u0010R\u001a\u00020\u00162\u0006\u0010S\u001a\u00020\u000f2\b\u0010T\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\bU\u0010VR#\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00160W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0011\u0010_\u001a\u00020\\8F¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010cR\u0016\u0010d\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR \u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010YR\u0014\u0010h\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010j¨\u0006l"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/live/LivePlayerContainer;", "Lcom/finogeeks/lib/applet/widget/FrameContainer;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "getStatusBeforePause", "()V", "onAttachedToWindowByFirstAdd", "onDetachedFromWindowByDestroy", "Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;", "params", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isSuccessful", "onComplete", "addLivePlayer", "(Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View;", "livePlayerView", "Landroid/widget/FrameLayout;", "createLivePlayerWrapView", "(Landroid/view/View;)Landroid/widget/FrameLayout;", "", "nativeViewId", "Lcom/finogeeks/lib/applet/interfaces/ILivePlayer$Callback;", "getCallback", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/interfaces/ILivePlayer$Callback;", "getLivePlayerWrapView", "(Landroid/view/View;)Landroid/view/View;", "Lcom/finogeeks/lib/applet/interfaces/ILivePlayer;", "livePlayer", "initPIP", "(Lcom/finogeeks/lib/applet/interfaces/ILivePlayer;Landroid/view/View;)V", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "initWith", "(Lcom/finogeeks/lib/applet/page/PageCore;Lcom/finogeeks/lib/applet/config/AppConfig;)V", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "invokeLivePlayerTask", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "isPlayed", "(Lcom/finogeeks/lib/applet/interfaces/ILivePlayer;)Z", "Lcom/finogeeks/lib/applet/interfaces/ILivePlayer$EventHandler;", "eventHandler", "Lcom/finogeeks/lib/applet/model/InvokeNativeViewTaskParams;", "invokeNativeViewTaskParams", "Lcom/finogeeks/lib/applet/interfaces/INativeView$ICallback;", "onInvokeNativeViewTask", "(Lcom/finogeeks/lib/applet/interfaces/ILivePlayer$EventHandler;Lcom/finogeeks/lib/applet/model/InvokeNativeViewTaskParams;Lcom/finogeeks/lib/applet/interfaces/INativeView$ICallback;)V", "onPagePause", "onPageResume", "isByNavigate", "pauseStopLivePlayer", "(Z)V", "callbackId", "removeLivePlayer", "(Ljava/lang/String;Ljava/lang/String;)V", "resumePlayLivePlayer", "eventName", "", "", "detail", "send", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/finogeeks/lib/applet/media/video/live/pip/LivePlayerContext;", "livePlayerContext", "setPictureInPLaunchListener", "(Lcom/finogeeks/lib/applet/media/video/live/pip/LivePlayerContext;)V", "showLivePlayer", "stopAction", "(Lcom/finogeeks/lib/applet/interfaces/ILivePlayer;Lcom/finogeeks/lib/applet/interfaces/ILivePlayer$EventHandler;)V", "updateLivePlayer", "updateLivePlayerLocation", "(Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;)V", "wrapView", "isSameLayer", AppConfig.NAVIGATION_STYLE_HIDE, "updateLivePlayerWrapView", "(Landroid/view/View;ZLjava/lang/Boolean;)V", "", "livePlayerViews", "Ljava/util/Map;", "getLivePlayerViews", "()Ljava/util/Map;", "", "getPageCoreId", "()I", "pageCoreId", "AUTO_PLAY_IF_RESUME", "Ljava/lang/String;", "Lcom/finogeeks/lib/applet/config/AppConfig;", "Lcom/finogeeks/lib/applet/main/host/Host;", "isPageResumed", "Z", "lifecycleMap", "com/finogeeks/lib/applet/media/video/live/LivePlayerContainer$lifecycleObserver$1", "lifecycleObserver", "Lcom/finogeeks/lib/applet/media/video/live/LivePlayerContainer$lifecycleObserver$1;", "Lcom/finogeeks/lib/applet/page/PageCore;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class LivePlayerContainer extends FrameContainer implements ViewAttachLifecycleListener {
    private PageCore b;
    private final Map<String, View> c;
    private boolean d;
    private final Map<String, String> e;
    private final String f;
    private final d g;
    private final Host h;
    private HashMap i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.b$a */
    /* JADX INFO: compiled from: LivePlayerContainer.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.b$b */
    /* JADX INFO: compiled from: LivePlayerContainer.kt */
    public static final class b implements ILivePlayer.Callback {
        final /* synthetic */ String b;

        b(String str) {
            this.b = str;
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
        public void onAudioVolumeNotify(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            LivePlayerContainer.this.a("live_player_audiovolumenotify", this.b, params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
        public void onEnterPictureInPicture() {
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
        public void onFullScreenChange(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            LivePlayerContainer.this.a("live_player_fullscreenchange", this.b, params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
        public void onLeavePictureInPicture() {
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
        public void onNetStatus(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            LivePlayerContainer.this.a("live_player_netstatus", this.b, params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
        public void onObjectFit(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            LivePlayerContainer.this.a("live_player_objectfit", this.b, params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePlayer.Callback
        public void onStateChange(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            if (params.containsKey("code") && Intrinsics.areEqual(params.get("code"), Integer.valueOf(RenderConsts.SET_RELATIVE_POSITION))) {
                PlayerWindowManager.INSTANCE.closeAllPipMode(LivePlayerContainer.this.h);
            }
            LivePlayerContainer.this.a("live_player_statechange", this.b, params);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.b$c */
    /* JADX INFO: compiled from: LivePlayerContainer.kt */
    public static final class c implements INativeView.ICallback {
        final /* synthetic */ ICallback a;

        c(ICallback iCallback) {
            this.a = iCallback;
        }

        @Override // com.finogeeks.lib.applet.interfaces.INativeView.ICallback
        public void onFail(Map<String, ? extends Object> data) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            this.a.onFail(new JSONObject(data));
        }

        @Override // com.finogeeks.lib.applet.interfaces.INativeView.ICallback
        public void onSuccess(Map<String, ? extends Object> data) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            this.a.onSuccess(new JSONObject(data));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.b$d */
    /* JADX INFO: compiled from: LivePlayerContainer.kt */
    public static final class d extends LifecycleObserverAdapter {
        d() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onPause() {
            super.onPause();
            LivePlayerContainer.this.a(false);
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onResume() {
            super.onResume();
            if (LivePlayerContainer.this.d) {
                LivePlayerContainer.this.b(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.b$e */
    /* JADX INFO: compiled from: LivePlayerContainer.kt */
    public static final class e implements OnPageDisplayListener {
        final /* synthetic */ com.finogeeks.lib.applet.h.video.live.pip.c b;

        e(com.finogeeks.lib.applet.h.video.live.pip.c cVar) {
            this.b = cVar;
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void a(String closeType) {
            Intrinsics.checkParameterIsNotNull(closeType, "closeType");
            OnPageDisplayListener.a.a(this, closeType);
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void b(String openType) throws JSONException {
            Intrinsics.checkParameterIsNotNull(openType, "openType");
            FLog.d$default("LivePlayerContainer-PIP", "onShow : " + openType, null, 4, null);
            if (Intrinsics.areEqual(PlayerWindowManager.INSTANCE.getLivePlayerInPipMode(), this.b)) {
                this.b.m();
            }
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void c() {
            OnPageDisplayListener.a.a(this);
            FLog.d$default("LivePlayerContainer-PIP", "beforeNavigateBack", null, 4, null);
            LivePlayerParams livePlayerParamsD = this.b.d();
            if (Intrinsics.areEqual((Object) (livePlayerParamsD != null ? Boolean.valueOf(livePlayerParamsD.isPopMode()) : null), (Object) true) && this.b.j()) {
                LivePlayerContainer.b(LivePlayerContainer.this).getG0().setKeepPage(true);
                com.finogeeks.lib.applet.main.f b = LivePlayerContainer.this.h.getB();
                if (b != null) {
                    b.a(LivePlayerContainer.b(LivePlayerContainer.this).getG0());
                }
                PlayerWindowManager.INSTANCE.setPipMode(PlayerWindowManager.PIP_MODE_MIN);
            }
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void a() throws JSONException {
            OnPageDisplayListener.a.b(this);
            FLog.d$default("LivePlayerContainer-PIP", "onPop", null, 4, null);
            LivePlayerParams livePlayerParamsD = this.b.d();
            if (Intrinsics.areEqual((Object) (livePlayerParamsD != null ? Boolean.valueOf(livePlayerParamsD.isPopMode()) : null), (Object) true)) {
                this.b.k();
            }
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void b() throws JSONException {
            OnPageDisplayListener.a.c(this);
            FLog.d$default("LivePlayerContainer-PIP", "onPush", null, 4, null);
            LivePlayerParams livePlayerParamsD = this.b.d();
            if (Intrinsics.areEqual((Object) (livePlayerParamsD != null ? Boolean.valueOf(livePlayerParamsD.isPushMode()) : null), (Object) true)) {
                if (this.b.i()) {
                    PlayerWindowManager.INSTANCE.setPipMode(PlayerWindowManager.PIP_MODE_MIN);
                }
                this.b.k();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.b$f */
    /* JADX INFO: compiled from: LivePlayerContainer.kt */
    static final class f extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str) {
            super(1);
            this.c = str;
        }

        public final void a(boolean z) {
            if (z) {
                LivePlayerContainer.b(LivePlayerContainer.this).b(this.c, CallbackHandlerKt.apiOkString("showLivePlayer"));
            } else {
                LivePlayerContainer.b(LivePlayerContainer.this).b(this.c, CallbackHandlerKt.apiFailString("showLivePlayer"));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePlayerContainer(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.h = host;
        this.c = new LinkedHashMap();
        this.e = MapsKt.mapOf(TuplesKt.to("CONTROL_TYPE", "byPageLifecycle"));
        this.f = "autoPlayIfResume";
        this.g = new d();
    }

    public static final /* synthetic */ PageCore b(LivePlayerContainer livePlayerContainer) {
        PageCore pageCore = livePlayerContainer.b;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore;
    }

    private final void getStatusBeforePause() {
        Iterator<T> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            com.finogeeks.lib.applet.h.video.live.pip.c cVarB = com.finogeeks.lib.applet.h.video.live.c.c.b((String) ((Map.Entry) it.next()).getKey());
            if (cVarB != null) {
                cVarB.a(cVarB.j());
            }
        }
    }

    private final void setPictureInPLaunchListener(com.finogeeks.lib.applet.h.video.live.pip.c cVar) {
        PageCore pageCore = this.b;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore.a(new e(cVar));
    }

    @Override // com.finogeeks.lib.applet.widget.FrameContainer
    public void _$_clearFindViewByIdCache() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.widget.FrameContainer
    public View _$_findCachedViewById(int i) {
        if (this.i == null) {
            this.i = new HashMap();
        }
        View view = (View) this.i.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.i.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final Map<String, View> getLivePlayerViews() {
        return this.c;
    }

    public final int getPageCoreId() {
        PageCore pageCore = this.b;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore.getPageCoreId();
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
        this.h.getLifecycleRegistry().addObserver(this.g);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        Iterator<T> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            View view = (View) entry.getValue();
            com.finogeeks.lib.applet.h.video.live.c cVar = com.finogeeks.lib.applet.h.video.live.c.c;
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            cVar.a(context, str, view);
            com.finogeeks.lib.applet.h.video.live.c.c.c(str);
        }
        this.c.clear();
        this.h.getLifecycleRegistry().removeObserver(this.g);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    public final void c(String str, String str2) {
        View viewB;
        FLog.d$default("LivePlayerContainer", "updateLivePlayer params=" + str + " callbackId=" + str2, null, 4, null);
        try {
            ShowNativeViewParams lpvParams = (ShowNativeViewParams) CommonKt.getGSon().fromJson(str, ShowNativeViewParams.class);
            View view = this.c.get(lpvParams.getNativeViewId());
            if (view == null) {
                PageCore pageCore = this.b;
                if (pageCore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageCore");
                }
                pageCore.b(str2, CallbackHandlerKt.apiFailString("updateLivePlayer"));
                return;
            }
            ILivePlayer iLivePlayerA = com.finogeeks.lib.applet.h.video.live.c.c.a(lpvParams.getNativeViewId());
            if (iLivePlayerA == null) {
                PageCore pageCore2 = this.b;
                if (pageCore2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageCore");
                }
                pageCore2.b(str2, CallbackHandlerKt.apiFailString("updateLivePlayer"));
                return;
            }
            LivePlayerParams livePlayerParams = (LivePlayerParams) CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(lpvParams.getParams()), LivePlayerParams.class);
            if (livePlayerParams != null && (viewB = b(view)) != null) {
                Object tag = viewB.getTag(R.id.fin_live_same_layer);
                Boolean bool = (Boolean) (tag instanceof Boolean ? tag : null);
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                lpvParams.setSameLayer(zBooleanValue);
                a(viewB, zBooleanValue, livePlayerParams.getHide());
            }
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Intrinsics.checkExpressionValueIsNotNull(lpvParams, "lpvParams");
            iLivePlayerA.onUpdateLivePlayer(context, livePlayerParams, lpvParams, view);
            a(lpvParams);
            PageCore pageCore3 = this.b;
            if (pageCore3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore3.b(str2, CallbackHandlerKt.apiOkString("updateLivePlayer"));
        } catch (Exception e2) {
            e2.printStackTrace();
            PageCore pageCore4 = this.b;
            if (pageCore4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore4.b(str2, CallbackHandlerKt.apiFailString("updateLivePlayer"));
        }
    }

    public final void a(PageCore pageCore, AppConfig appConfig) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        this.b = pageCore;
        ViewAttachLifecycleListener.a.a(this, pageCore);
    }

    public final void b() {
        this.d = true;
        b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        ILivePlayer.EventHandler eventHandlerOnCreateEventHandler;
        Iterator<T> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            View view = (View) entry.getValue();
            ILivePlayer iLivePlayerA = com.finogeeks.lib.applet.h.video.live.c.c.a(str);
            if (iLivePlayerA != null) {
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                eventHandlerOnCreateEventHandler = iLivePlayerA.onCreateEventHandler(context, str, view);
            } else {
                eventHandlerOnCreateEventHandler = null;
            }
            LivePlayerParams livePlayerParams = iLivePlayerA != null ? iLivePlayerA.getLivePlayerParams() : null;
            if (iLivePlayerA != null) {
                iLivePlayerA.onPageResume(z);
            }
            if (z) {
                if (h.b(livePlayerParams != null ? livePlayerParams.getAutoPauseIfNavigate() : null) && iLivePlayerA != null && iLivePlayerA.getBooleanValue(this.f) && eventHandlerOnCreateEventHandler != null) {
                    eventHandlerOnCreateEventHandler.livePlayerPlay(this.e, new com.finogeeks.lib.applet.h.video.live.a());
                }
            } else {
                if (h.b(livePlayerParams != null ? livePlayerParams.getAutoPauseIfOpenNative() : null) && iLivePlayerA != null && iLivePlayerA.getBooleanValue(this.f) && eventHandlerOnCreateEventHandler != null) {
                    eventHandlerOnCreateEventHandler.livePlayerPlay(this.e, new com.finogeeks.lib.applet.h.video.live.a());
                }
            }
        }
    }

    public final void a() {
        if (this.d) {
            getStatusBeforePause();
        }
        this.d = false;
        a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        ILivePlayer.EventHandler eventHandlerOnCreateEventHandler;
        Iterator<T> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            View view = (View) entry.getValue();
            ILivePlayer iLivePlayerA = com.finogeeks.lib.applet.h.video.live.c.c.a(str);
            if (iLivePlayerA != null) {
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                eventHandlerOnCreateEventHandler = iLivePlayerA.onCreateEventHandler(context, str, view);
            } else {
                eventHandlerOnCreateEventHandler = null;
            }
            LivePlayerParams livePlayerParams = iLivePlayerA != null ? iLivePlayerA.getLivePlayerParams() : null;
            if (iLivePlayerA != null) {
                iLivePlayerA.onPagePause(z);
            }
            if (z) {
                if (h.b(livePlayerParams != null ? livePlayerParams.getAutoPauseIfNavigate() : null)) {
                    a(iLivePlayerA, eventHandlerOnCreateEventHandler);
                }
            } else {
                if (h.b(livePlayerParams != null ? livePlayerParams.getAutoPauseIfOpenNative() : null)) {
                    a(iLivePlayerA, eventHandlerOnCreateEventHandler);
                }
            }
        }
    }

    private final View b(View view) {
        Object parent = view.getParent();
        if (!(parent instanceof View)) {
            parent = null;
        }
        return (View) parent;
    }

    public final void b(String str, String str2) {
        FLog.d$default("LivePlayerContainer", "showLivePlayer params=" + str + " callbackId=" + str2, null, 4, null);
        try {
            ShowNativeViewParams lpvParams = (ShowNativeViewParams) CommonKt.getGSon().fromJson(str, ShowNativeViewParams.class);
            Intrinsics.checkExpressionValueIsNotNull(lpvParams, "lpvParams");
            a(lpvParams, new f(str2));
        } catch (Exception e2) {
            e2.printStackTrace();
            PageCore pageCore = this.b;
            if (pageCore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore.b(str2, CallbackHandlerKt.apiFailString("showLivePlayer"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    private final void a(ILivePlayer iLivePlayer, ILivePlayer.EventHandler eventHandler) {
        LivePlayerParams livePlayerParams;
        if (!a(iLivePlayer)) {
            if (Intrinsics.areEqual((Object) ((iLivePlayer == null || (livePlayerParams = iLivePlayer.getLivePlayerParams()) == null) ? null : livePlayerParams.getAutoplay()), (Object) true) && iLivePlayer != null && iLivePlayer.getState() == 24) {
                if (iLivePlayer != null) {
                    iLivePlayer.setBooleanValue(this.f, true);
                }
            } else if (iLivePlayer != null) {
                iLivePlayer.setBooleanValue(this.f, false);
            }
        } else if (iLivePlayer != null) {
            iLivePlayer.setBooleanValue(this.f, true);
        }
        if (!a(iLivePlayer) || eventHandler == null) {
            return;
        }
        eventHandler.liveplayerStop(this.e, new com.finogeeks.lib.applet.h.video.live.a());
    }

    private final boolean a(ILivePlayer iLivePlayer) {
        return (iLivePlayer != null && iLivePlayer.getState() == 22) || (iLivePlayer != null && iLivePlayer.getState() == 27);
    }

    public final void a(String eventName, String nativeViewId, Map<String, ? extends Object> detail) {
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        Intrinsics.checkParameterIsNotNull(nativeViewId, "nativeViewId");
        Intrinsics.checkParameterIsNotNull(detail, "detail");
        NativeViewEvent nativeViewEvent = new NativeViewEvent(eventName, nativeViewId, detail);
        PageCore pageCore = this.b;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        PageCore.a(pageCore, "custom_event_onLivePlayerTask", CommonKt.getGSon().toJson(nativeViewEvent), null, null, 12, null);
    }

    private final ILivePlayer.Callback a(String str) {
        return new b(str);
    }

    private final void a(ShowNativeViewParams showNativeViewParams, Function1<? super Boolean, Unit> function1) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Float top;
        Float left;
        Float height;
        Float width;
        if (this.c.containsKey(showNativeViewParams.getNativeViewId())) {
            function1.invoke(true);
            return;
        }
        if (getContext() == null) {
            return;
        }
        com.finogeeks.lib.applet.h.video.live.c cVar = com.finogeeks.lib.applet.h.video.live.c.c;
        PageCore pageCore = this.b;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        ILivePlayer iLivePlayerA = cVar.a(pageCore.getE0(), showNativeViewParams.getNativeViewId());
        if (iLivePlayerA != null) {
            LivePlayerParams livePlayerParams = (LivePlayerParams) CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(showNativeViewParams.getParams()), LivePlayerParams.class);
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Intrinsics.checkExpressionValueIsNotNull(livePlayerParams, "livePlayerParams");
            View viewOnCreateLivePlayer = iLivePlayerA.onCreateLivePlayer(context, livePlayerParams, showNativeViewParams, a(showNativeViewParams.getNativeViewId()));
            NativeViewStyle style = showNativeViewParams.getStyle();
            Integer numValueOf4 = null;
            FLog.d$default("LivePlayerContainer", "addLivePlayer style=" + style, null, 4, null);
            if (style == null || (width = style.getWidth()) == null) {
                numValueOf = null;
            } else {
                Context context2 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                numValueOf = Integer.valueOf(s.a(width, context2));
            }
            int iIntValue = s.a(numValueOf).intValue();
            if (style == null || (height = style.getHeight()) == null) {
                numValueOf2 = null;
            } else {
                Context context3 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                numValueOf2 = Integer.valueOf(s.a(height, context3));
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iIntValue, s.a(numValueOf2).intValue());
            if (style == null || (left = style.getLeft()) == null) {
                numValueOf3 = null;
            } else {
                Context context4 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context4, "context");
                numValueOf3 = Integer.valueOf(s.a(left, context4));
            }
            layoutParams.leftMargin = s.a(numValueOf3).intValue();
            if (style != null && (top = style.getTop()) != null) {
                Context context5 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context5, "context");
                numValueOf4 = Integer.valueOf(s.a(top, context5));
            }
            layoutParams.topMargin = s.a(numValueOf4).intValue();
            FrameLayout frameLayoutA = a(viewOnCreateLivePlayer);
            frameLayoutA.setTag(R.id.fin_live_same_layer, Boolean.valueOf(showNativeViewParams.isSameLayer()));
            a(frameLayoutA, showNativeViewParams.isSameLayer(), livePlayerParams.getHide());
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setTag(showNativeViewParams.getNativeViewId());
            frameLayout.addView(frameLayoutA, new FrameLayout.LayoutParams(-1, -1));
            addView(frameLayout, layoutParams);
            this.c.put(showNativeViewParams.getNativeViewId(), viewOnCreateLivePlayer);
            function1.invoke(true);
            a(iLivePlayerA, viewOnCreateLivePlayer);
            return;
        }
        function1.invoke(false);
    }

    private final FrameLayout a(View view) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(view, layoutParams);
        return frameLayout;
    }

    private final void a(View view, boolean z, Boolean bool) {
        FLog.d$default("LivePlayerContainer", "updateLivePlayerView isSameLayer=" + z + "  hide=" + bool, null, 4, null);
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            view.setVisibility(4);
        } else if (z) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
    }

    private final void a(ShowNativeViewParams showNativeViewParams) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        NativeViewStyle style = showNativeViewParams.getStyle();
        Integer numValueOf4 = null;
        FLog.d$default("LivePlayerContainer", "updateLivePlayerLocation style=" + style, null, 4, null);
        if (style != null) {
            View viewFindViewWithTag = findViewWithTag(showNativeViewParams.getNativeViewId());
            ViewGroup.LayoutParams layoutParams = viewFindViewWithTag != null ? viewFindViewWithTag.getLayoutParams() : null;
            if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
                layoutParams = null;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                Float width = style.getWidth();
                if (width != null) {
                    Context context = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    numValueOf = Integer.valueOf(s.a(width, context));
                } else {
                    numValueOf = null;
                }
                layoutParams2.width = s.a(numValueOf).intValue();
                Float height = style.getHeight();
                if (height != null) {
                    Context context2 = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                    numValueOf2 = Integer.valueOf(s.a(height, context2));
                } else {
                    numValueOf2 = null;
                }
                layoutParams2.height = s.a(numValueOf2).intValue();
                Float left = style.getLeft();
                if (left != null) {
                    Context context3 = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                    numValueOf3 = Integer.valueOf(s.a(left, context3));
                } else {
                    numValueOf3 = null;
                }
                layoutParams2.leftMargin = s.a(numValueOf3).intValue();
                Float top = style.getTop();
                if (top != null) {
                    Context context4 = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context4, "context");
                    numValueOf4 = Integer.valueOf(s.a(top, context4));
                }
                layoutParams2.topMargin = s.a(numValueOf4).intValue();
            }
            if (viewFindViewWithTag != null) {
                viewFindViewWithTag.requestLayout();
            }
        }
    }

    public final void a(String str, String str2) {
        FLog.d$default("LivePlayerContainer", "removeLivePlayer params=" + str + " callbackId=" + str2, null, 4, null);
        if (str != null) {
            String nativeViewId = new JSONObject(str).optString("nativeViewId");
            View view = this.c.get(nativeViewId);
            if (view == null) {
                PageCore pageCore = this.b;
                if (pageCore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageCore");
                }
                pageCore.b(str2, CallbackHandlerKt.apiFailString("removeLivePlayer"));
                return;
            }
            com.finogeeks.lib.applet.h.video.live.c cVar = com.finogeeks.lib.applet.h.video.live.c.c;
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Intrinsics.checkExpressionValueIsNotNull(nativeViewId, "nativeViewId");
            cVar.a(context, nativeViewId, view);
            removeView(findViewWithTag(nativeViewId));
            this.c.remove(nativeViewId);
            PageCore pageCore2 = this.b;
            if (pageCore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore2.b(str2, CallbackHandlerKt.apiOkString("removeLivePlayer"));
            return;
        }
        PageCore pageCore3 = this.b;
        if (pageCore3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore3.b(str2, CallbackHandlerKt.apiFailString("removeLivePlayer"));
    }

    public final void a(String params, ICallback callback) {
        View view;
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("LivePlayerContainer", "invokeLivePlayerTask " + params, null, 4, null);
        try {
            InvokeNativeViewTaskParams lpvParams = (InvokeNativeViewTaskParams) CommonKt.getGSon().fromJson(params, InvokeNativeViewTaskParams.class);
            ILivePlayer iLivePlayerA = com.finogeeks.lib.applet.h.video.live.c.c.a(lpvParams.getNativeViewId());
            if (iLivePlayerA == null || (view = this.c.get(lpvParams.getNativeViewId())) == null) {
                return;
            }
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            ILivePlayer.EventHandler eventHandlerOnCreateEventHandler = iLivePlayerA.onCreateEventHandler(context, lpvParams.getNativeViewId(), view);
            Intrinsics.checkExpressionValueIsNotNull(lpvParams, "lpvParams");
            a(eventHandlerOnCreateEventHandler, lpvParams, new c(callback));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void a(ILivePlayer.EventHandler eventHandler, InvokeNativeViewTaskParams invokeNativeViewTaskParams, INativeView.ICallback iCallback) {
        String eventName = invokeNativeViewTaskParams.getEventName();
        switch (eventName.hashCode()) {
            case -1825073018:
                if (eventName.equals("livePlayerExitPictureInPicture")) {
                    eventHandler.livePlayerExitPictureInPicture(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case -1503853783:
                if (eventName.equals("liveplayerPause")) {
                    eventHandler.liveplayerPause(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case -1492908111:
                if (eventName.equals("liveplayerSnapshot")) {
                    eventHandler.liveplayerSnapshot(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case -464045969:
                if (eventName.equals("liveplayerStop")) {
                    eventHandler.liveplayerStop(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case 297414630:
                if (eventName.equals("livePlayerExitFullScreen")) {
                    eventHandler.livePlayerExitFullScreen(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case 686068058:
                if (eventName.equals("liveplayerResume")) {
                    eventHandler.liveplayerResume(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case 1529241254:
                if (eventName.equals("livePlayerMute")) {
                    eventHandler.livePlayerMute(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case 1529321409:
                if (eventName.equals("livePlayerPlay")) {
                    eventHandler.livePlayerPlay(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case 1980381309:
                if (eventName.equals("liveplayerRequestFullScreen")) {
                    eventHandler.liveplayerRequestFullScreen(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
        }
    }

    private final void a(ILivePlayer iLivePlayer, View view) {
        com.finogeeks.lib.applet.h.video.live.c cVar = com.finogeeks.lib.applet.h.video.live.c.c;
        Host host = this.h;
        PageCore pageCore = this.b;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        com.finogeeks.lib.applet.h.video.live.pip.c cVarA = cVar.a(host, iLivePlayer, view, pageCore);
        if (cVarA != null) {
            setPictureInPLaunchListener(cVarA);
        }
    }
}
