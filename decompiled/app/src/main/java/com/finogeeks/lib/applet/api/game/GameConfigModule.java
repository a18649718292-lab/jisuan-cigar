package com.finogeeks.lib.applet.api.game;

import android.content.Context;
import android.content.res.Configuration;
import android.view.Display;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import androidx.constraintlayout.motion.widget.Key;
import com.finogeeks.lib.applet.adaptive.ActivityHooker;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.interfaces.inner.f;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.GameManager;
import com.huawei.hms.network.embedded.q2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.game.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: GameConfigModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0002\u000e\u0013\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001fH\u0016J\b\u0010!\u001a\u00020\u001fH\u0016J\b\u0010\"\u001a\u00020\u001fH\u0016J\u0010\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0014\u0010\u0015R'\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u001b\u0010\u001c¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/api/game/GameConfigModule;", "Lcom/finogeeks/lib/applet/api/game/GameInnerApi;", q2.b, "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "(Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;)V", "currentRotation", "", "hooker", "Lcom/finogeeks/lib/applet/adaptive/ActivityHooker;", "getHooker", "()Lcom/finogeeks/lib/applet/adaptive/ActivityHooker;", "hooker$delegate", "Lkotlin/Lazy;", "hookerCallback", "com/finogeeks/lib/applet/api/game/GameConfigModule$hookerCallback$2$1", "getHookerCallback", "()Lcom/finogeeks/lib/applet/api/game/GameConfigModule$hookerCallback$2$1;", "hookerCallback$delegate", "orientationEventListener", "com/finogeeks/lib/applet/api/game/GameConfigModule$orientationEventListener$2$1", "getOrientationEventListener", "()Lcom/finogeeks/lib/applet/api/game/GameConfigModule$orientationEventListener$2$1;", "orientationEventListener$delegate", "supportedActions", "", "", "Lcom/finogeeks/lib/applet/interfaces/inner/IAction;", "getSupportedActions", "()Ljava/util/Map;", "supportedActions$delegate", "onCreate", "", "onDestroy", "onPause", "onResume", "onRotationChanged", Key.ROTATION, "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class GameConfigModule extends GameInnerApi {
    static final /* synthetic */ KProperty[] i = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(GameConfigModule.class), "hooker", "getHooker()Lcom/finogeeks/lib/applet/adaptive/ActivityHooker;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(GameConfigModule.class), "hookerCallback", "getHookerCallback()Lcom/finogeeks/lib/applet/api/game/GameConfigModule$hookerCallback$2$1;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(GameConfigModule.class), "orientationEventListener", "getOrientationEventListener()Lcom/finogeeks/lib/applet/api/game/GameConfigModule$orientationEventListener$2$1;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(GameConfigModule.class), "supportedActions", "getSupportedActions()Ljava/util/Map;"))};
    private int d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.game.a$a */
    /* JADX INFO: compiled from: GameConfigModule.kt */
    static final class a extends Lambda implements Function0<ActivityHooker> {
        final /* synthetic */ FinAppHomeActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(FinAppHomeActivity finAppHomeActivity) {
            super(0);
            this.b = finAppHomeActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ActivityHooker invoke() {
            return ActivityHooker.d.a(this.b);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.game.a$b */
    /* JADX INFO: compiled from: GameConfigModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/api/game/GameConfigModule$hookerCallback$2$1", "invoke", "()Lcom/finogeeks/lib/applet/api/game/GameConfigModule$hookerCallback$2$1;"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function0<a> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.game.a$b$a */
        /* JADX INFO: compiled from: GameConfigModule.kt */
        public static final class a implements ActivityHooker.a {
            private int a;

            a() {
                this.a = GameConfigModule.this.getA().getResources().getConfiguration().orientation;
            }

            @Override // com.finogeeks.lib.applet.adaptive.ActivityHooker.a
            public void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkParameterIsNotNull(newConfig, "newConfig");
                if (newConfig.orientation != this.a) {
                    WindowManager windowManager = GameConfigModule.this.getA().getWindowManager();
                    Intrinsics.checkExpressionValueIsNotNull(windowManager, "context.windowManager");
                    Display defaultDisplay = windowManager.getDefaultDisplay();
                    Intrinsics.checkExpressionValueIsNotNull(defaultDisplay, "context.windowManager.defaultDisplay");
                    int rotation = defaultDisplay.getRotation();
                    if (rotation != GameConfigModule.this.d) {
                        GameConfigModule.this.a(rotation);
                        GameConfigModule.this.d = rotation;
                    }
                    this.a = newConfig.orientation;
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.game.a$c */
    /* JADX INFO: compiled from: GameConfigModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/api/game/GameConfigModule$orientationEventListener$2$1", "invoke", "()Lcom/finogeeks/lib/applet/api/game/GameConfigModule$orientationEventListener$2$1;"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function0<a> {
        final /* synthetic */ FinAppHomeActivity c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.game.a$c$a */
        /* JADX INFO: compiled from: GameConfigModule.kt */
        public static final class a extends OrientationEventListener {
            a(Context context) {
                super(context);
            }

            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i) {
                if (i == -1) {
                    return;
                }
                WindowManager windowManager = GameConfigModule.this.getA().getWindowManager();
                Intrinsics.checkExpressionValueIsNotNull(windowManager, "context.windowManager");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Intrinsics.checkExpressionValueIsNotNull(defaultDisplay, "context.windowManager.defaultDisplay");
                int rotation = defaultDisplay.getRotation();
                if (rotation != GameConfigModule.this.d) {
                    GameConfigModule.this.a(rotation);
                    GameConfigModule.this.d = rotation;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(FinAppHomeActivity finAppHomeActivity) {
            super(0);
            this.c = finAppHomeActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.game.a$d */
    /* JADX INFO: compiled from: GameConfigModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0003\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "com/finogeeks/lib/applet/api/game/GameConfigModule$supportedActions$2$1", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class d extends Lambda implements Function0<Map<String, ? extends a>> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.game.a$d$a */
        /* JADX INFO: compiled from: GameConfigModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/finogeeks/lib/applet/api/game/GameConfigModule$supportedActions$2$1", "Lcom/finogeeks/lib/applet/interfaces/inner/JSONObjectAction;", "onInvokeAsync", "", "event", "", "data", "Lorg/json/JSONObject;", "callback", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a extends f {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.game.a$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: GameConfigModule.kt */
            static final class C0020a extends Lambda implements Function1<Boolean, Unit> {
                final /* synthetic */ ICallback b;
                final /* synthetic */ String c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0020a(ICallback iCallback, String str) {
                    super(1);
                    this.b = iCallback;
                    this.c = str;
                }

                public final void a(boolean z) {
                    this.b.onSuccess(CallbackHandlerKt.apiOk(this.c));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    a(bool.booleanValue());
                    return Unit.INSTANCE;
                }
            }

            a() {
            }

            @Override // com.finogeeks.lib.applet.interfaces.inner.a
            public void a(String event, JSONObject data, ICallback callback) {
                Intrinsics.checkParameterIsNotNull(event, "event");
                Intrinsics.checkParameterIsNotNull(data, "data");
                Intrinsics.checkParameterIsNotNull(callback, "callback");
                try {
                    GameManager gameManagerC = GameConfigModule.this.c();
                    String strOptString = data.optString("value");
                    Intrinsics.checkExpressionValueIsNotNull(strOptString, "data.optString(\"value\")");
                    gameManagerC.b(strOptString, new C0020a(callback, event));
                } catch (Throwable th) {
                    th.printStackTrace();
                    callback.onFail(CallbackHandlerKt.apiFail(event, th));
                }
            }
        }

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<String, ? extends a> invoke() {
            return MapsKt.mapOf(TuplesKt.to("setDeviceOrientation", new a()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameConfigModule(FinAppHomeActivity activity) {
        super(activity);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        WindowManager windowManager = getA().getWindowManager();
        Intrinsics.checkExpressionValueIsNotNull(windowManager, "context.windowManager");
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Intrinsics.checkExpressionValueIsNotNull(defaultDisplay, "context.windowManager.defaultDisplay");
        this.d = defaultDisplay.getRotation();
        this.e = LazyKt.lazy(new a(activity));
        this.f = LazyKt.lazy(new b());
        this.g = LazyKt.lazy(new c(activity));
        this.h = LazyKt.lazy(new d());
    }

    private final ActivityHooker e() {
        Lazy lazy = this.e;
        KProperty kProperty = i[0];
        return (ActivityHooker) lazy.getValue();
    }

    private final b.a f() {
        Lazy lazy = this.f;
        KProperty kProperty = i[1];
        return (b.a) lazy.getValue();
    }

    private final c.a g() {
        Lazy lazy = this.g;
        KProperty kProperty = i[2];
        return (c.a) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.interfaces.inner.IApiInner
    public Map<String, com.finogeeks.lib.applet.interfaces.inner.d> a() {
        Lazy lazy = this.h;
        KProperty kProperty = i[3];
        return (Map) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.api.game.GameInnerApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onCreate() {
        super.onCreate();
        if (d()) {
            e().a(f());
        }
    }

    @Override // com.finogeeks.lib.applet.api.game.GameInnerApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        super.onDestroy();
        if (d()) {
            e().b(f());
        }
    }

    @Override // com.finogeeks.lib.applet.api.game.GameInnerApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onPause() {
        super.onPause();
        if (d()) {
            g().disable();
        }
    }

    @Override // com.finogeeks.lib.applet.api.game.GameInnerApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onResume() {
        super.onResume();
        if (d()) {
            g().enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        String str;
        if (i2 == 0) {
            str = AppConfig.PAGE_ORIENTATION_PORTRAIT;
        } else if (i2 == 1) {
            str = AppConfig.PAGE_ORIENTATION_LANDSCAPE;
        } else if (i2 != 3) {
            return;
        } else {
            str = "landscapeReverse";
        }
        GameManager gameManagerC = c();
        String string = new JSONObject().put("value", str).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().put(\"value\", orientation).toString()");
        gameManagerC.a("onDeviceOrientationChange", string);
    }
}
