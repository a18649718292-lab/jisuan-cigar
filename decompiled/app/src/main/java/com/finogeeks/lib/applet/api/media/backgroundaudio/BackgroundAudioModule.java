package com.finogeeks.lib.applet.api.media.backgroundaudio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.webkit.URLUtil;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.utils.ActionQueue;
import com.umeng.analytics.AnalyticsConfig;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: BackgroundAudioModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\b\b*\u0002(3\u0018\u00002\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J#\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u0013J\u001f\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ!\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u00020\u000f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\"\u0010\u0019J\u000f\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010\u0013J\u000f\u0010$\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010\u0013R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0016\u00102\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b5\u00106R\u0016\u00108\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00100¨\u0006:"}, d2 = {"Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onCreate", "()V", "onDestroy", "data", "backgroundAudioEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "pause", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "play", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "registerReceiver", "seek", "Landroid/content/Intent;", "intent", "startService", "(Landroid/content/Intent;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "stop", "stopIfNotPause", "unregisterReceiver", "Lcom/finogeeks/lib/applet/utils/ActionQueue;", "actionQueue", "Lcom/finogeeks/lib/applet/utils/ActionQueue;", "com/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioModule$broadcastReceiver$2$1", "broadcastReceiver$delegate", "Lkotlin/Lazy;", "getBroadcastReceiver", "()Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioModule$broadcastReceiver$2$1;", "broadcastReceiver", "", "hasInvokePlay", "Z", "Lcom/finogeeks/lib/applet/main/host/Host;", "isReceiverRegistered", "com/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioModule$lifecycleObserver$2$1", "lifecycleObserver$delegate", "getLifecycleObserver", "()Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioModule$lifecycleObserver$2$1;", "lifecycleObserver", "requestingPermission", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class BackgroundAudioModule extends BaseApi {
    static final /* synthetic */ KProperty[] h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BackgroundAudioModule.class), "broadcastReceiver", "getBroadcastReceiver()Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioModule$broadcastReceiver$2$1;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BackgroundAudioModule.class), "lifecycleObserver", "getLifecycleObserver()Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioModule$lifecycleObserver$2$1;"))};
    private boolean a;
    private boolean b;
    private boolean c;
    private ActionQueue d;
    private final Lazy e;
    private final Lazy f;
    private final Host g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.b$a */
    /* JADX INFO: compiled from: BackgroundAudioModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.b$b */
    /* JADX INFO: compiled from: BackgroundAudioModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioModule$broadcastReceiver$2$1", "invoke", "()Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioModule$broadcastReceiver$2$1;"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function0<a> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.b$b$a */
        /* JADX INFO: compiled from: BackgroundAudioModule.kt */
        public static final class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) throws JSONException {
                String action = intent != null ? intent.getAction() : null;
                if (action == null) {
                    return;
                }
                int iHashCode = action.hashCode();
                if (iHashCode == -1471971472) {
                    if (action.equals("finclip.backgroundaudio.PREVIOUS")) {
                        BackgroundAudioModule.a(BackgroundAudioModule.this, "onPrev", null, 2, null);
                        return;
                    }
                    return;
                }
                if (iHashCode != 218276001) {
                    if (iHashCode == 422935532 && action.equals("finclip.backgroundaudio.NEXT")) {
                        BackgroundAudioModule.a(BackgroundAudioModule.this, "onNext", null, 2, null);
                        return;
                    }
                    return;
                }
                if (action.equals("finclip.backgroundaudio.EVENT")) {
                    String stringExtra = intent.getStringExtra("event");
                    if (stringExtra == null) {
                        Intrinsics.throwNpe();
                    }
                    Intrinsics.checkExpressionValueIsNotNull(stringExtra, "intent.getStringExtra(\"event\")!!");
                    String stringExtra2 = intent.getStringExtra("data");
                    BackgroundAudioModule.this.a(stringExtra, stringExtra2 != null ? new JSONObject(stringExtra2) : null);
                    int iHashCode2 = stringExtra.hashCode();
                    if (iHashCode2 == -1013054029) {
                        if (stringExtra.equals("onPlay")) {
                            BackgroundAudioModule.this.g.v().setRunningBackgroundTasks(true);
                        }
                    } else if (iHashCode2 == -1012956543 && stringExtra.equals("onStop")) {
                        BackgroundAudioModule.this.g.v().setRunningBackgroundTasks(false);
                    }
                }
            }
        }

        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.b$c */
    /* JADX INFO: compiled from: BackgroundAudioModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioModule$lifecycleObserver$2$1", "invoke", "()Lcom/finogeeks/lib/applet/api/media/backgroundaudio/BackgroundAudioModule$lifecycleObserver$2$1;"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function0<a> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.b$c$a */
        /* JADX INFO: compiled from: BackgroundAudioModule.kt */
        public static final class a extends LifecycleObserverAdapter {
            a() {
            }

            @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
            public void onStop() {
                if (BackgroundAudioModule.this.b && !BackgroundAudioModule.this.g.getAppConfig().hasRequiredBackgroundAudio()) {
                    BackgroundAudioModule.this.e();
                }
            }
        }

        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.b$d */
    /* JADX INFO: compiled from: BackgroundAudioModule.kt */
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ int c;
        final /* synthetic */ ICallback d;
        final /* synthetic */ Intent e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i, ICallback iCallback, Intent intent) {
            super(0);
            this.c = i;
            this.d = iCallback;
            this.e = intent;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i = Build.VERSION.SDK_INT;
            if (i < 26) {
                try {
                    BackgroundAudioModule.this.getContext().startService(this.e);
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            }
            if (i < 28) {
                try {
                    BackgroundAudioModule.this.getContext().startForegroundService(this.e);
                    return;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return;
                }
            }
            if (this.c >= 28) {
                Context context = BackgroundAudioModule.this.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                if (!ContextKt.isPermissionDeclared(context, "android.permission.FOREGROUND_SERVICE")) {
                    FLog.e$default("BackgroundAudioModule", "BackgroundAudioManager need uses-permission:android.permission.FOREGROUND_SERVICE", null, 4, null);
                    ICallback iCallback = this.d;
                    if (iCallback != null) {
                        CallbackHandlerKt.fail(iCallback, "BackgroundAudioManager need uses-permission:android.permission.FOREGROUND_SERVICE");
                        return;
                    }
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 34 && this.c >= 34) {
                Context context2 = BackgroundAudioModule.this.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                if (!ContextKt.isPermissionDeclared(context2, "android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK")) {
                    FLog.e$default("BackgroundAudioModule", "BackgroundAudioManager need uses-permission:android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK", null, 4, null);
                    ICallback iCallback2 = this.d;
                    if (iCallback2 != null) {
                        CallbackHandlerKt.fail(iCallback2, "BackgroundAudioManager need uses-permission:android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK");
                        return;
                    }
                    return;
                }
            }
            try {
                BackgroundAudioModule.this.getContext().startForegroundService(this.e);
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.b$e */
    /* JADX INFO: compiled from: BackgroundAudioModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"requestPermissionAfterStartService", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ d c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.b$e$a */
        /* JADX INFO: compiled from: BackgroundAudioModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"onComplete", "", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.b$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BackgroundAudioModule.kt */
            static final class C0033a extends Lambda implements Function1<ActionQueue.a, Unit> {
                public static final C0033a b = new C0033a();

                C0033a() {
                    super(1);
                }

                public final void a(ActionQueue.a it) {
                    Intrinsics.checkParameterIsNotNull(it, "it");
                    it.a().run();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActionQueue.a aVar) {
                    a(aVar);
                    return Unit.INSTANCE;
                }
            }

            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BackgroundAudioModule.this.c = false;
                e.this.c.invoke2();
                ActionQueue actionQueue = BackgroundAudioModule.this.d;
                if (actionQueue != null) {
                    actionQueue.a(C0033a.b);
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.b$e$b */
        /* JADX INFO: compiled from: BackgroundAudioModule.kt */
        static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(a aVar) {
                super(0);
                this.b = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.b.invoke2();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.b$e$c */
        /* JADX INFO: compiled from: BackgroundAudioModule.kt */
        static final class c extends Lambda implements Function1<String[], Unit> {
            final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(a aVar) {
                super(1);
                this.b = aVar;
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                FLog.d$default("BackgroundAudioModule", "user not granted permission POST_NOTIFICATIONS", null, 4, null);
                this.b.invoke2();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.b$e$d */
        /* JADX INFO: compiled from: BackgroundAudioModule.kt */
        static final class d extends Lambda implements Function0<Unit> {
            final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(a aVar) {
                super(0);
                this.b = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FLog.d$default("BackgroundAudioModule", "applet not granted permission POST_NOTIFICATIONS", null, 4, null);
                this.b.invoke2();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(d dVar) {
            super(0);
            this.c = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BackgroundAudioModule.this.c = true;
            a aVar = new a();
            PermissionKt.askForPermissions(BackgroundAudioModule.this.g.getL(), null, "android.permission.POST_NOTIFICATIONS").onGranted(new b(aVar)).onDenied(new c(aVar)).onDisallowByApplet((Function0<Unit>) new d(aVar)).go();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.media.backgroundaudio.b$f */
    /* JADX INFO: compiled from: BackgroundAudioModule.kt */
    static final class f implements Runnable {
        final /* synthetic */ e b;

        f(e eVar) {
            this.b = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.invoke2();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundAudioModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.g = host;
        this.e = LazyKt.lazy(new b());
        this.f = LazyKt.lazy(new c());
    }

    private final b.a b() {
        Lazy lazy = this.e;
        KProperty kProperty = h[0];
        return (b.a) lazy.getValue();
    }

    private final c.a c() {
        Lazy lazy = this.f;
        KProperty kProperty = h[1];
        return (c.a) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        Intent intent = new Intent(getContext(), (Class<?>) BackgroundAudioService.class);
        intent.putExtra("appId", this.g.getAppId());
        intent.putExtra(com.umeng.ccg.a.z, "stopIfNotPause");
        intent.putExtra("isLogEnable", FLog.INSTANCE.isEnableLog());
        a(intent, (ICallback) null);
    }

    private final void f() {
        if (this.a) {
            getContext().unregisterReceiver(b());
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"backgroundAudioManager"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("BackgroundAudioModule", "invoke event:" + event + ", param:" + param, null, 4, null);
        if (Intrinsics.areEqual(event, "backgroundAudioManager")) {
            if (!this.a) {
                this.a = true;
                d();
            }
            String strOptString = param.optString("cname");
            if (strOptString == null) {
                return;
            }
            int iHashCode = strOptString.hashCode();
            if (iHashCode == 3443508) {
                if (strOptString.equals("play")) {
                    this.b = true;
                    a(param, callback);
                    return;
                }
                return;
            }
            if (iHashCode == 3526264) {
                if (strOptString.equals("seek")) {
                    b(param, callback);
                }
            } else if (iHashCode == 3540994) {
                if (strOptString.equals("stop")) {
                    b(callback);
                }
            } else if (iHashCode == 106440182 && strOptString.equals("pause")) {
                a(callback);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onCreate() {
        super.onCreate();
        this.g.getLifecycleRegistry().addObserver(c());
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        f();
        this.g.getLifecycleRegistry().removeObserver(c());
    }

    private final void b(JSONObject jSONObject, ICallback iCallback) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null || q.a(jSONObjectOptJSONObject)) {
            CallbackHandlerKt.fail(iCallback, "data is null!");
            return;
        }
        double dOptDouble = jSONObjectOptJSONObject.optDouble("currentTime", 0.0d);
        Intent intent = new Intent(getContext(), (Class<?>) BackgroundAudioService.class);
        intent.putExtra("appId", this.g.getAppId());
        intent.putExtra(com.umeng.ccg.a.z, "seek");
        intent.putExtra("isLogEnable", FLog.INSTANCE.isEnableLog());
        intent.putExtra("currentTime", dOptDouble);
        a(intent, iCallback);
        iCallback.onSuccess(null);
    }

    private final void d() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("finclip.backgroundaudio.EVENT");
        intentFilter.addAction("finclip.backgroundaudio.PREVIOUS");
        intentFilter.addAction("finclip.backgroundaudio.NEXT");
        intentFilter.addCategory(this.g.getAppId());
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        b.a aVarB = b();
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        ContextKt.registerReceiverCompat(context, aVarB, intentFilter, CommonKt.broadcastPermission(context2), null);
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null && !q.a(jSONObjectOptJSONObject)) {
            String src = jSONObjectOptJSONObject.optString("src");
            Intrinsics.checkExpressionValueIsNotNull(src, "src");
            if (StringsKt.isBlank(src)) {
                CallbackHandlerKt.fail(iCallback, "src is empty!");
                return;
            }
            if (!URLUtil.isNetworkUrl(src)) {
                src = this.g.getAppConfig().getLocalFileAbsolutePath(getContext(), src);
            }
            Intrinsics.checkExpressionValueIsNotNull(src, "src");
            if (StringsKt.isBlank(src)) {
                CallbackHandlerKt.fail(iCallback, "src is invalid!");
                return;
            }
            String title = jSONObjectOptJSONObject.optString(ProtocolActivity.EXTRA_TITLE);
            Intrinsics.checkExpressionValueIsNotNull(title, "title");
            if (StringsKt.isBlank(title)) {
                CallbackHandlerKt.fail(iCallback, "title is empty!");
                return;
            }
            String epname = jSONObjectOptJSONObject.optString("epname");
            String singer = jSONObjectOptJSONObject.optString("singer");
            String coverImgUrl = jSONObjectOptJSONObject.optString("coverImgUrl");
            if (!URLUtil.isNetworkUrl(coverImgUrl)) {
                coverImgUrl = this.g.getAppConfig().getLocalFileAbsolutePath(getContext(), coverImgUrl);
            }
            double dOptDouble = jSONObjectOptJSONObject.optDouble(AnalyticsConfig.RTD_START_TIME, 0.0d);
            double dCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(jSONObjectOptJSONObject.optDouble("playbackRate", 1.0d), 0.5d), 2.0d);
            Intent intent = new Intent(getContext(), (Class<?>) BackgroundAudioService.class);
            intent.putExtra("appId", this.g.getAppId());
            intent.putExtra(com.umeng.ccg.a.z, "play");
            intent.putExtra("isLogEnable", FLog.INSTANCE.isEnableLog());
            intent.putExtra("src", src);
            intent.putExtra(ProtocolActivity.EXTRA_TITLE, title);
            Intrinsics.checkExpressionValueIsNotNull(epname, "epname");
            if (!StringsKt.isBlank(epname)) {
                intent.putExtra("epname", epname);
            }
            Intrinsics.checkExpressionValueIsNotNull(singer, "singer");
            if (!StringsKt.isBlank(singer)) {
                intent.putExtra("singer", singer);
            }
            Intrinsics.checkExpressionValueIsNotNull(coverImgUrl, "coverImgUrl");
            if (!StringsKt.isBlank(coverImgUrl)) {
                intent.putExtra("coverImgUrl", coverImgUrl);
            }
            intent.putExtra(AnalyticsConfig.RTD_START_TIME, dOptDouble);
            intent.putExtra("playbackRate", (float) dCoerceAtMost);
            a(intent, iCallback);
            iCallback.onSuccess(null);
            return;
        }
        CallbackHandlerKt.fail(iCallback, "data is null!");
    }

    private final void b(ICallback iCallback) {
        Intent intent = new Intent(getContext(), (Class<?>) BackgroundAudioService.class);
        intent.putExtra("appId", this.g.getAppId());
        intent.putExtra(com.umeng.ccg.a.z, "stop");
        intent.putExtra("isLogEnable", FLog.INSTANCE.isEnableLog());
        a(intent, iCallback);
        if (iCallback != null) {
            iCallback.onSuccess(null);
        }
    }

    private final void a(ICallback iCallback) {
        Intent intent = new Intent(getContext(), (Class<?>) BackgroundAudioService.class);
        intent.putExtra("appId", this.g.getAppId());
        intent.putExtra(com.umeng.ccg.a.z, "pause");
        intent.putExtra("isLogEnable", FLog.INSTANCE.isEnableLog());
        a(intent, iCallback);
        iCallback.onSuccess(null);
    }

    static /* synthetic */ void a(BackgroundAudioModule backgroundAudioModule, String str, JSONObject jSONObject, int i, Object obj) throws JSONException {
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        backgroundAudioModule.a(str, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("method", str);
        if (jSONObject != null) {
            jSONObject2.put("data", jSONObject);
        }
        HostBase.sendToServiceJSBridge$default(this.g, "backgroundAudioEvent", jSONObject2.toString(), 0, null, 8, null);
    }

    private final void a(Intent intent, ICallback iCallback) {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        int i = context.getApplicationInfo().targetSdkVersion;
        d dVar = new d(i, iCallback, intent);
        if (i >= 33 && Build.VERSION.SDK_INT >= 33) {
            e eVar = new e(dVar);
            if (this.c) {
                if (this.d == null) {
                    this.d = new ActionQueue();
                }
                ActionQueue actionQueue = this.d;
                if (actionQueue == null) {
                    Intrinsics.throwNpe();
                }
                actionQueue.a(new f(eVar));
                return;
            }
            eVar.invoke2();
            return;
        }
        dVar.invoke2();
    }
}
