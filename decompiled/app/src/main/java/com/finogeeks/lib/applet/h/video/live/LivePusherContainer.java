package com.finogeeks.lib.applet.h.video.live;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.interfaces.ILivePusher;
import com.finogeeks.lib.applet.interfaces.INativeView;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.model.InvokeNativeViewTaskParams;
import com.finogeeks.lib.applet.model.LivePusherParams;
import com.finogeeks.lib.applet.model.NativeViewEvent;
import com.finogeeks.lib.applet.model.NativeViewStyle;
import com.finogeeks.lib.applet.model.ShowNativeViewParams;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.OnPageDisplayListener;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import com.finogeeks.lib.applet.page.n.embed.EmbeddedManager;
import com.finogeeks.lib.applet.widget.FrameContainer;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: LivePusherContainer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¡\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\b\u0006*\u0001g\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001kB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ:\u0010\u0013\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00070\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014JF\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152-\u0010\u0019\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00070\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010!\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010'\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00152\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b-\u0010.J'\u00104\u001a\u00020\u00072\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u0010*\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0007¢\u0006\u0004\b6\u0010\tJ\r\u00107\u001a\u00020\u0007¢\u0006\u0004\b7\u0010\tJ\u0019\u00109\u001a\u00020\u00072\b\b\u0002\u00108\u001a\u00020\u000eH\u0002¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00152\b\u0010;\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u00020\u00072\b\b\u0002\u00108\u001a\u00020\u000eH\u0002¢\u0006\u0004\b>\u0010:J1\u0010A\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\bA\u0010BJ!\u0010D\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u000b2\b\u0010;\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\bD\u0010EJ)\u0010G\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u000b2\b\u0010;\u001a\u0004\u0018\u00010\u00152\u0006\u0010F\u001a\u00020\u000eH\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\u00072\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ!\u0010M\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00152\b\u0010;\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bM\u0010=J#\u0010N\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\bN\u0010OJ!\u0010P\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00152\b\u0010;\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bP\u0010=J\u0017\u0010Q\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bQ\u0010RJ)\u0010U\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010S\u001a\u00020\u000e2\b\u0010T\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\bU\u0010VR\u0011\u0010Z\u001a\u00020W8F¢\u0006\u0006\u001a\u0004\bX\u0010YR#\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001f0[8\u0006¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u0014\u0010`\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010cR\u0016\u0010d\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR \u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010]R\u0014\u0010h\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010j¨\u0006l"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/live/LivePusherContainer;", "Lcom/finogeeks/lib/applet/widget/FrameContainer;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "onAttachedToWindowByFirstAdd", "()V", "onDetachedFromWindowByDestroy", "Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;", "params", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isSuccessful", "onComplete", "addLivePusher", "(Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;Lkotlin/jvm/functions/Function1;)V", "", "nativeViewId", "", "", "onPusherPermissionComplete", "Lcom/finogeeks/lib/applet/interfaces/ILivePusher$Callback;", "getCallback", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/finogeeks/lib/applet/interfaces/ILivePusher$Callback;", "Lcom/finogeeks/lib/applet/interfaces/ILivePusher;", "livePusher", "Landroid/view/View;", "livePusherView", "initPIP", "(Lcom/finogeeks/lib/applet/interfaces/ILivePusher;Landroid/view/View;)V", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "initWith", "(Lcom/finogeeks/lib/applet/page/PageCore;Lcom/finogeeks/lib/applet/config/AppConfig;)V", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "invokeLivePusherTask", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "isPushed", "(Lcom/finogeeks/lib/applet/interfaces/ILivePusher;)Z", "Lcom/finogeeks/lib/applet/interfaces/ILivePusher$EventHandler;", "eventHandler", "Lcom/finogeeks/lib/applet/model/InvokeNativeViewTaskParams;", "invokeNativeViewTaskParams", "Lcom/finogeeks/lib/applet/interfaces/INativeView$ICallback;", "onInvokeNativeViewTask", "(Lcom/finogeeks/lib/applet/interfaces/ILivePusher$EventHandler;Lcom/finogeeks/lib/applet/model/InvokeNativeViewTaskParams;Lcom/finogeeks/lib/applet/interfaces/INativeView$ICallback;)V", "onPagePause", "onPageResume", "isByNavigate", "pauseStopLivePusher", "(Z)V", "callbackId", "removeLivePusher", "(Ljava/lang/String;Ljava/lang/String;)V", "resumePlayLivePusher", "eventName", "detail", "send", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "lpsParams", "sendOneMorePusherError", "(Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;Ljava/lang/String;)V", "isSuccess", "sendShowLivePusherResult", "(Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;Ljava/lang/String;Z)V", "Lcom/finogeeks/lib/applet/media/video/live/pip/LivePusherContext;", "livePusherContext", "setPictureInPLaunchListener", "(Lcom/finogeeks/lib/applet/media/video/live/pip/LivePusherContext;)V", "showLivePusher", "stopAction", "(Lcom/finogeeks/lib/applet/interfaces/ILivePusher;Lcom/finogeeks/lib/applet/interfaces/ILivePusher$EventHandler;)V", "updateLivePusher", "updateLivePusherLocation", "(Lcom/finogeeks/lib/applet/model/ShowNativeViewParams;)V", "isSameLayer", AppConfig.NAVIGATION_STYLE_HIDE, "updateLivePusherView", "(Landroid/view/View;ZLjava/lang/Boolean;)V", "", "getPageCoreId", "()I", "pageCoreId", "", "livePusherViews", "Ljava/util/Map;", "getLivePusherViews", "()Ljava/util/Map;", "AUTO_PUSH_IF_RESUME", "Ljava/lang/String;", "Lcom/finogeeks/lib/applet/config/AppConfig;", "Lcom/finogeeks/lib/applet/main/host/Host;", "isPageResumed", "Z", "lifecycleMap", "com/finogeeks/lib/applet/media/video/live/LivePusherContainer$lifecycleObserver$1", "lifecycleObserver", "Lcom/finogeeks/lib/applet/media/video/live/LivePusherContainer$lifecycleObserver$1;", "Lcom/finogeeks/lib/applet/page/PageCore;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class LivePusherContainer extends FrameContainer implements ViewAttachLifecycleListener {
    private PageCore b;
    private final Map<String, View> c;
    private boolean d;
    private final Map<String, String> e;
    private final String f;
    private final e g;
    private final Host h;
    private HashMap i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.d$a */
    /* JADX INFO: compiled from: LivePusherContainer.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.d$b */
    /* JADX INFO: compiled from: LivePusherContainer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "", "", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function1<Map<String, ? extends Object>, Unit> {
        final /* synthetic */ Function1 c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.d$b$a */
        /* JADX INFO: compiled from: LivePusherContainer.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.this.c.invoke(true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function1 function1) {
            super(1);
            this.c = function1;
        }

        public final void a(Map<String, ? extends Object> it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            LivePusherContainer.this.postDelayed(new a(), 200L);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Object> map) {
            a(map);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.d$c */
    /* JADX INFO: compiled from: LivePusherContainer.kt */
    public static final class c implements ILivePusher.Callback {
        final /* synthetic */ Function1 b;
        final /* synthetic */ String c;

        c(Function1 function1, String str) {
            this.b = function1;
            this.c = str;
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePusher.Callback
        public void onAudioVolumeNotify(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            LivePusherContainer.this.a("live_pusher_audiovolumenotify", this.c, params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePusher.Callback
        public void onBgmComplete() {
            LivePusherContainer.this.a("live_pusher_bgmcomplete", this.c, MapsKt.emptyMap());
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePusher.Callback
        public void onBgmProgress(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            LivePusherContainer.this.a("live_pusher_bgmprogress", this.c, params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePusher.Callback
        public void onBgmStart() {
            LivePusherContainer.this.a("live_pusher_bgmstart", this.c, MapsKt.emptyMap());
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePusher.Callback
        public void onError(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            LivePusherContainer.this.a("live_pusher_error", this.c, params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePusher.Callback
        public void onNetStatus(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            LivePusherContainer.this.a("live_pusher_netstatus", this.c, params);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ILivePusher.Callback
        public void onStateChange(Map<String, ? extends Object> params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            if (params.containsKey("code") && Intrinsics.areEqual(params.get("code"), (Object) 1001)) {
                PlayerWindowManager.INSTANCE.closeAllPipMode(LivePusherContainer.this.h);
            }
            if (!params.containsKey("onPusherPermissionComplete")) {
                LivePusherContainer.this.a("live_pusher_statechange", this.c, params);
            } else {
                FLog.d$default("LivePusherContainer", "onPusherPermissionComplete", null, 4, null);
                this.b.invoke(params);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.d$d */
    /* JADX INFO: compiled from: LivePusherContainer.kt */
    public static final class d implements INativeView.ICallback {
        final /* synthetic */ ICallback a;

        d(ICallback iCallback) {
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.d$e */
    /* JADX INFO: compiled from: LivePusherContainer.kt */
    public static final class e extends LifecycleObserverAdapter {
        e() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onPause() {
            super.onPause();
            LivePusherContainer.this.a(false);
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onResume() {
            super.onResume();
            if (LivePusherContainer.this.d) {
                LivePusherContainer.this.b(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.d$f */
    /* JADX INFO: compiled from: LivePusherContainer.kt */
    public static final class f implements OnPageDisplayListener {
        final /* synthetic */ com.finogeeks.lib.applet.h.video.live.pip.d b;

        f(com.finogeeks.lib.applet.h.video.live.pip.d dVar) {
            this.b = dVar;
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void a(String closeType) {
            Intrinsics.checkParameterIsNotNull(closeType, "closeType");
            OnPageDisplayListener.a.a(this, closeType);
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void b(String openType) {
            Intrinsics.checkParameterIsNotNull(openType, "openType");
            FLog.d$default("LivePusherContainer-PIP", "onShow : " + openType, null, 4, null);
            if (Intrinsics.areEqual(PlayerWindowManager.INSTANCE.getLivePusherInPipMode(), this.b)) {
                this.b.m();
            }
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void c() {
            OnPageDisplayListener.a.a(this);
            LivePusherParams livePusherParamsD = this.b.d();
            if (Intrinsics.areEqual((Object) (livePusherParamsD != null ? Boolean.valueOf(livePusherParamsD.isPopMode()) : null), (Object) true) && this.b.j()) {
                LivePusherContainer.b(LivePusherContainer.this).getG0().setKeepPage(true);
                com.finogeeks.lib.applet.main.f b = LivePusherContainer.this.h.getB();
                if (b != null) {
                    b.a(LivePusherContainer.b(LivePusherContainer.this).getG0());
                }
                PlayerWindowManager.INSTANCE.setPipMode(PlayerWindowManager.PIP_MODE_MIN);
            }
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void a() {
            OnPageDisplayListener.a.b(this);
            FLog.d$default("LivePusherContainer-PIP", "onPop", null, 4, null);
            LivePusherParams livePusherParamsD = this.b.d();
            if (Intrinsics.areEqual((Object) (livePusherParamsD != null ? Boolean.valueOf(livePusherParamsD.isPopMode()) : null), (Object) true)) {
                this.b.k();
            }
        }

        @Override // com.finogeeks.lib.applet.page.OnPageDisplayListener
        public void b() {
            OnPageDisplayListener.a.c(this);
            FLog.d$default("LivePusherContainer-PIP", "onPush", null, 4, null);
            LivePusherParams livePusherParamsD = this.b.d();
            if (Intrinsics.areEqual((Object) (livePusherParamsD != null ? Boolean.valueOf(livePusherParamsD.isPushMode()) : null), (Object) true)) {
                if (this.b.i()) {
                    PlayerWindowManager.INSTANCE.setPipMode(PlayerWindowManager.PIP_MODE_MIN);
                }
                this.b.k();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.d.g.d$g */
    /* JADX INFO: compiled from: LivePusherContainer.kt */
    static final class g extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ ShowNativeViewParams c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(ShowNativeViewParams showNativeViewParams, String str) {
            super(1);
            this.c = showNativeViewParams;
            this.d = str;
        }

        public final void a(boolean z) {
            FLog.d$default("LivePusherContainer", "onPusherViewComplete  isPusherViewComplete=" + z, null, 4, null);
            LivePusherContainer livePusherContainer = LivePusherContainer.this;
            ShowNativeViewParams lpsParams = this.c;
            Intrinsics.checkExpressionValueIsNotNull(lpsParams, "lpsParams");
            livePusherContainer.a(lpsParams, this.d, z);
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
    public LivePusherContainer(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.h = host;
        this.c = new LinkedHashMap();
        this.e = MapsKt.mapOf(TuplesKt.to("CONTROL_TYPE", "byPageLifecycle"));
        this.f = "autoPushIfResume";
        this.g = new e();
    }

    public static final /* synthetic */ PageCore b(LivePusherContainer livePusherContainer) {
        PageCore pageCore = livePusherContainer.b;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        return pageCore;
    }

    private final void setPictureInPLaunchListener(com.finogeeks.lib.applet.h.video.live.pip.d dVar) {
        PageCore pageCore = this.b;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore.a(new f(dVar));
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

    public final Map<String, View> getLivePusherViews() {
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
            com.finogeeks.lib.applet.h.video.live.e eVar = com.finogeeks.lib.applet.h.video.live.e.c;
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            eVar.a(context, str, view);
            com.finogeeks.lib.applet.h.video.live.e.c.c(str);
        }
        this.c.clear();
        this.h.getLifecycleRegistry().removeObserver(this.g);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    public final void c(String str, String str2) {
        FLog.d$default("LivePusherContainer", "updateLivePusher params=" + str + " callbackId=" + str2, null, 4, null);
        try {
            ShowNativeViewParams lpsParams = (ShowNativeViewParams) CommonKt.getGSon().fromJson(str, ShowNativeViewParams.class);
            View view = this.c.get(lpsParams.getNativeViewId());
            if (view == null) {
                PageCore pageCore = this.b;
                if (pageCore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageCore");
                }
                pageCore.b(str2, CallbackHandlerKt.apiFailString("updateLivePusher"));
                return;
            }
            ILivePusher iLivePusherA = com.finogeeks.lib.applet.h.video.live.e.c.a(lpsParams.getNativeViewId());
            if (iLivePusherA == null) {
                PageCore pageCore2 = this.b;
                if (pageCore2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageCore");
                }
                pageCore2.b(str2, CallbackHandlerKt.apiFailString("updateLivePusher"));
                return;
            }
            LivePusherParams livePusherParams = (LivePusherParams) CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(lpsParams.getParams()), LivePusherParams.class);
            if (livePusherParams != null) {
                Object tag = view.getTag(R.id.fin_live_same_layer);
                Boolean bool = (Boolean) (tag instanceof Boolean ? tag : null);
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                lpsParams.setSameLayer(zBooleanValue);
                a(view, zBooleanValue, livePusherParams.getHide());
            }
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Intrinsics.checkExpressionValueIsNotNull(lpsParams, "lpsParams");
            iLivePusherA.onUpdateLivePusher(context, livePusherParams, lpsParams, view);
            a(lpsParams);
            PageCore pageCore3 = this.b;
            if (pageCore3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore3.b(str2, CallbackHandlerKt.apiOkString("updateLivePusher"));
        } catch (Exception e2) {
            e2.printStackTrace();
            PageCore pageCore4 = this.b;
            if (pageCore4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore4.b(str2, CallbackHandlerKt.apiFailString("updateLivePusher"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        ILivePusher.EventHandler eventHandlerOnCreateEventHandler;
        Iterator<T> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            View view = (View) entry.getValue();
            ILivePusher iLivePusherA = com.finogeeks.lib.applet.h.video.live.e.c.a(str);
            if (iLivePusherA != null) {
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                eventHandlerOnCreateEventHandler = iLivePusherA.onCreateEventHandler(context, str, view);
            } else {
                eventHandlerOnCreateEventHandler = null;
            }
            if (iLivePusherA != null) {
                iLivePusherA.onPageResume(z);
            }
            if (eventHandlerOnCreateEventHandler != null) {
                eventHandlerOnCreateEventHandler.livePusherStartPreview(this.e, new com.finogeeks.lib.applet.h.video.live.a());
            }
            if (iLivePusherA != null && iLivePusherA.getBooleanValue(this.f) && iLivePusherA.getState() == 34 && eventHandlerOnCreateEventHandler != null) {
                eventHandlerOnCreateEventHandler.livePusherStart(this.e, new com.finogeeks.lib.applet.h.video.live.a());
            }
        }
    }

    public final void a(PageCore pageCore, AppConfig appConfig) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
        this.b = pageCore;
        ViewAttachLifecycleListener.a.a(this, pageCore);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        ILivePusher.EventHandler eventHandlerOnCreateEventHandler;
        Iterator<T> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            View view = (View) entry.getValue();
            ILivePusher iLivePusherA = com.finogeeks.lib.applet.h.video.live.e.c.a(str);
            if (iLivePusherA != null) {
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                eventHandlerOnCreateEventHandler = iLivePusherA.onCreateEventHandler(context, str, view);
            } else {
                eventHandlerOnCreateEventHandler = null;
            }
            if (iLivePusherA != null) {
                iLivePusherA.onPagePause(z);
            }
            a(iLivePusherA, eventHandlerOnCreateEventHandler);
        }
    }

    public final void b() {
        this.d = true;
        b(true);
    }

    public final void b(String str, String str2) {
        FLog.d$default("LivePusherContainer", "showLivePusher params=" + str + " callbackId=" + str2, null, 4, null);
        try {
            ShowNativeViewParams lpsParams = (ShowNativeViewParams) CommonKt.getGSon().fromJson(str, ShowNativeViewParams.class);
            if (!this.c.isEmpty()) {
                Intrinsics.checkExpressionValueIsNotNull(lpsParams, "lpsParams");
                a(lpsParams, str2);
                FLog.d$default("LivePusherContainer", "showLivePusher one more apiFailString", null, 4, null);
            } else {
                Intrinsics.checkExpressionValueIsNotNull(lpsParams, "lpsParams");
                a(lpsParams, new g(lpsParams, str2));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            PageCore pageCore = this.b;
            if (pageCore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore.b(str2, CallbackHandlerKt.apiFailString("showLivePusher"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    private final void a(ILivePusher iLivePusher, ILivePusher.EventHandler eventHandler) {
        LivePusherParams livePusherParams;
        if (!a(iLivePusher)) {
            if (Intrinsics.areEqual((Object) ((iLivePusher == null || (livePusherParams = iLivePusher.getLivePusherParams()) == null) ? null : livePusherParams.getAutopush()), (Object) true) && iLivePusher != null && iLivePusher.getState() == 34) {
                if (iLivePusher != null) {
                    iLivePusher.setBooleanValue(this.f, true);
                }
            } else if (iLivePusher != null) {
                iLivePusher.setBooleanValue(this.f, false);
            }
        } else if (iLivePusher != null) {
            iLivePusher.setBooleanValue(this.f, true);
        }
        if (a(iLivePusher)) {
            if (eventHandler != null) {
                eventHandler.livePusherStop(this.e, new com.finogeeks.lib.applet.h.video.live.a());
            }
        } else if (eventHandler != null) {
            eventHandler.livePusherStopPreview(this.e, new com.finogeeks.lib.applet.h.video.live.a());
        }
    }

    public final void a() {
        if (this.d) {
            Iterator<T> it = this.c.entrySet().iterator();
            while (it.hasNext()) {
                com.finogeeks.lib.applet.h.video.live.pip.d dVarB = com.finogeeks.lib.applet.h.video.live.e.c.b((String) ((Map.Entry) it.next()).getKey());
                ILivePusher iLivePusherC = dVarB != null ? dVarB.c() : null;
                if (dVarB != null) {
                    dVarB.a(iLivePusherC != null && iLivePusherC.getState() == 37);
                }
            }
        }
        this.d = false;
        a(true);
    }

    private final boolean a(ILivePusher iLivePusher) {
        return (iLivePusher != null && iLivePusher.getState() == 32) || (iLivePusher != null && iLivePusher.getState() == 37);
    }

    private final void a(ShowNativeViewParams showNativeViewParams, String str) throws JSONException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("errMsg", "can insert only one pusher");
        linkedHashMap.put("errno", 1107001);
        a("live_pusher_error", showNativeViewParams.getNativeViewId(), linkedHashMap);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errMsg", "showLivePusher:fail can insert only one pusher");
        jSONObject.put("errno", 1107001);
        String string = jSONObject.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().apply {\n   …001)\n        }.toString()");
        if (showNativeViewParams.isSameLayer()) {
            PageCore pageCore = this.b;
            if (pageCore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            PageCore.a(pageCore, EmbeddedManager.i.b(showNativeViewParams.getNativeViewId()), string, null, null, 12, null);
            return;
        }
        PageCore pageCore2 = this.b;
        if (pageCore2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore2.b(str, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ShowNativeViewParams showNativeViewParams, String str, boolean z) {
        StringBuilder sb = new StringBuilder("showLivePusher  isSuccess=");
        sb.append(z);
        sb.append(" isSameLayer=");
        sb.append((showNativeViewParams != null ? Boolean.valueOf(showNativeViewParams.isSameLayer()) : null).booleanValue());
        FLog.d$default("LivePusherContainer", sb.toString(), null, 4, null);
        if (showNativeViewParams.isSameLayer()) {
            if (z) {
                PageCore pageCore = this.b;
                if (pageCore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageCore");
                }
                PageCore.a(pageCore, EmbeddedManager.i.b(showNativeViewParams.getNativeViewId()), CallbackHandlerKt.apiOkString("showLivePusher"), null, null, 12, null);
                return;
            }
            PageCore pageCore2 = this.b;
            if (pageCore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            PageCore.a(pageCore2, EmbeddedManager.i.b(showNativeViewParams.getNativeViewId()), CallbackHandlerKt.apiFailString("showLivePusher"), null, null, 12, null);
            return;
        }
        if (z) {
            PageCore pageCore3 = this.b;
            if (pageCore3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore3.b(str, CallbackHandlerKt.apiOkString("showLivePusher"));
            return;
        }
        PageCore pageCore4 = this.b;
        if (pageCore4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore4.b(str, CallbackHandlerKt.apiFailString("showLivePusher"));
    }

    public final void a(String str, String str2) {
        FLog.d$default("LivePusherContainer", "removeLivePusher params=" + str + " callbackId=" + str2, null, 4, null);
        if (str != null) {
            String nativeViewId = new JSONObject(str).optString("nativeViewId");
            View view = this.c.get(nativeViewId);
            if (view == null) {
                PageCore pageCore = this.b;
                if (pageCore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageCore");
                }
                pageCore.b(str2, CallbackHandlerKt.apiFailString("removeLivePusher"));
                return;
            }
            com.finogeeks.lib.applet.h.video.live.e eVar = com.finogeeks.lib.applet.h.video.live.e.c;
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Intrinsics.checkExpressionValueIsNotNull(nativeViewId, "nativeViewId");
            eVar.a(context, nativeViewId, view);
            removeView(findViewWithTag(nativeViewId));
            this.c.remove(nativeViewId);
            PageCore pageCore2 = this.b;
            if (pageCore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageCore");
            }
            pageCore2.b(str2, CallbackHandlerKt.apiOkString("removeLivePusher"));
            return;
        }
        PageCore pageCore3 = this.b;
        if (pageCore3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        pageCore3.b(str2, CallbackHandlerKt.apiFailString("removeLivePusher"));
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
        PageCore.a(pageCore, "custom_event_onLivePusherTask", CommonKt.getGSon().toJson(nativeViewEvent), null, null, 12, null);
    }

    private final ILivePusher.Callback a(String str, Function1<? super Map<String, ? extends Object>, Unit> function1) {
        return new c(function1, str);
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
            function1.invoke(false);
            return;
        }
        LivePusherParams livePusherParams = (LivePusherParams) CommonKt.getGSon().fromJson(CommonKt.getGSon().toJson(showNativeViewParams.getParams()), LivePusherParams.class);
        PlayerWindowManager.INSTANCE.closeLivePusherPipMode(this.h);
        com.finogeeks.lib.applet.h.video.live.e eVar = com.finogeeks.lib.applet.h.video.live.e.c;
        PageCore pageCore = this.b;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        ILivePusher iLivePusherA = eVar.a(pageCore.getE0(), showNativeViewParams.getNativeViewId());
        if (iLivePusherA != null) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Intrinsics.checkExpressionValueIsNotNull(livePusherParams, "livePusherParams");
            View viewOnCreateLivePusher = iLivePusherA.onCreateLivePusher(context, livePusherParams, showNativeViewParams, a(showNativeViewParams.getNativeViewId(), new b(function1)));
            NativeViewStyle style = showNativeViewParams.getStyle();
            Integer numValueOf4 = null;
            FLog.d$default("LivePusherContainer", "addLivePusher style=" + style, null, 4, null);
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
            viewOnCreateLivePusher.setTag(R.id.fin_live_same_layer, Boolean.valueOf(showNativeViewParams.isSameLayer()));
            a(viewOnCreateLivePusher, showNativeViewParams.isSameLayer(), livePusherParams.getHide());
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setTag(showNativeViewParams.getNativeViewId());
            frameLayout.addView(viewOnCreateLivePusher, new FrameLayout.LayoutParams(-1, -1));
            addView(frameLayout, layoutParams);
            this.c.put(showNativeViewParams.getNativeViewId(), viewOnCreateLivePusher);
            a(iLivePusherA, viewOnCreateLivePusher);
            return;
        }
        function1.invoke(false);
    }

    private final void a(View view, boolean z, Boolean bool) {
        FLog.d$default("LivePusherContainer", "updateLivePusherView isSameLayer=" + z + "  hide=" + bool, null, 4, null);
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
        FLog.d$default("LivePusherContainer", "updateLivePusherLocation style=" + style, null, 4, null);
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

    public final void a(String params, ICallback callback) {
        View view;
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("LivePusherContainer", "invokeLivePusherTask " + params, null, 4, null);
        try {
            InvokeNativeViewTaskParams lpsParams = (InvokeNativeViewTaskParams) CommonKt.getGSon().fromJson(params, InvokeNativeViewTaskParams.class);
            ILivePusher iLivePusherA = com.finogeeks.lib.applet.h.video.live.e.c.a(lpsParams.getNativeViewId());
            if (iLivePusherA == null || (view = this.c.get(lpsParams.getNativeViewId())) == null) {
                return;
            }
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            ILivePusher.EventHandler eventHandlerOnCreateEventHandler = iLivePusherA.onCreateEventHandler(context, lpsParams.getNativeViewId(), view);
            Intrinsics.checkExpressionValueIsNotNull(lpsParams, "lpsParams");
            a(eventHandlerOnCreateEventHandler, lpsParams, new d(callback));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void a(ILivePusher.EventHandler eventHandler, InvokeNativeViewTaskParams invokeNativeViewTaskParams, INativeView.ICallback iCallback) {
        String eventName = invokeNativeViewTaskParams.getEventName();
        switch (eventName.hashCode()) {
            case -1558849005:
                if (eventName.equals("livePusherStopPreview")) {
                    eventHandler.livePusherStopPreview(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case -1339848347:
                if (eventName.equals("livePusherPauseBGM")) {
                    eventHandler.livePusherPauseBGM(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case -1233583800:
                if (eventName.equals("livePusherResumeBGM")) {
                    eventHandler.livePusherResumeBGM(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case -1053339469:
                if (eventName.equals("livePusherSetBGMVolume")) {
                    eventHandler.livePusherSetBGMVolume(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case -1017592992:
                if (eventName.equals("livePusherResume")) {
                    eventHandler.livePusherResume(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case -611702347:
                if (eventName.equals("livePusherToggleTorch")) {
                    eventHandler.livePusherToggleTorch(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case -554950926:
                if (eventName.equals("livePusherSetMICVolume")) {
                    eventHandler.livePusherSetMICVolume(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case -167555949:
                if (eventName.equals("livePusherStopBGM")) {
                    eventHandler.livePusherStopBGM(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case 657946723:
                if (eventName.equals("livePusherPause")) {
                    eventHandler.livePusherPause(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case 661264079:
                if (eventName.equals("livePusherStart")) {
                    eventHandler.livePusherStart(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case 914746873:
                if (eventName.equals("livePusherStartPreview")) {
                    eventHandler.livePusherStartPreview(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case 1223205921:
                if (eventName.equals("livePusherPlayBGM")) {
                    eventHandler.livePusherPlayBGM(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case 1545352181:
                if (eventName.equals("livePusherStop")) {
                    eventHandler.livePusherStop(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case 1966329911:
                if (eventName.equals("livePusherSnapshot")) {
                    eventHandler.livePusherSnapshot(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
            case 2134489196:
                if (eventName.equals("livePusherSwitchCamera")) {
                    eventHandler.livePusherSwitchCamera(invokeNativeViewTaskParams.getData(), iCallback);
                }
                break;
        }
    }

    private final void a(ILivePusher iLivePusher, View view) {
        com.finogeeks.lib.applet.h.video.live.e eVar = com.finogeeks.lib.applet.h.video.live.e.c;
        Host host = this.h;
        PageCore pageCore = this.b;
        if (pageCore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCore");
        }
        com.finogeeks.lib.applet.h.video.live.pip.d dVarA = eVar.a(host, iLivePusher, view, pageCore);
        if (dVarA != null) {
            setPictureInPLaunchListener(dVarA);
        }
    }
}
