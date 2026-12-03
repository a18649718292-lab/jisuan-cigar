package com.finogeeks.lib.applet.main;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.adaptive.ActivityHooker;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.g.v8.V8WebCanvasView;
import com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.game.IGameContainer;
import com.finogeeks.lib.applet.main.game.WebViewContainer;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.model.GameConfig;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.p009page.view.CapsuleView;
import com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu;
import com.finogeeks.lib.applet.sdk.api.CapsuleHandler;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.service.IService;
import com.finogeeks.lib.applet.utils.FinAppHomeActivityScope;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.utils.z0;
import com.huawei.hms.network.embedded.q2;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: GameManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u007fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\u0016\u001a\u00020\f2%\u0010\u0015\u001a!\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\f0\u000fj\u0002`\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b \u0010!J+\u0010%\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00102\u0014\u0010$\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u0019J\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010\u0019J\u001d\u0010-\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\fH\u0002¢\u0006\u0004\b3\u0010\u0019J\u000f\u00104\u001a\u00020\fH\u0002¢\u0006\u0004\b4\u0010\u0019J\u000f\u00105\u001a\u00020\u0010H\u0002¢\u0006\u0004\b5\u00106J-\u00109\u001a\u00020\u00102\u0006\u00108\u001a\u0002072\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f¢\u0006\u0004\b9\u0010:J-\u00109\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\b2\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f¢\u0006\u0004\b9\u0010<J\r\u0010=\u001a\u00020\f¢\u0006\u0004\b=\u0010\u0019J\r\u0010>\u001a\u00020\f¢\u0006\u0004\b>\u0010\u0019J,\u0010A\u001a\u00020\f\"\u0004\b\u0000\u0010?2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0002\b@¢\u0006\u0004\bA\u0010\u0017J\u0015\u0010D\u001a\u00020\b2\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bD\u0010EJ4\u0010F\u001a\u00020\f2%\u0010\u0015\u001a!\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\f0\u000fj\u0002`\u0014¢\u0006\u0004\bF\u0010\u0017J\u001d\u0010H\u001a\u00020\f2\u0006\u0010G\u001a\u00020\b2\u0006\u0010;\u001a\u00020\b¢\u0006\u0004\bH\u0010IJ-\u0010K\u001a\u00020\u00102\u0006\u0010J\u001a\u00020\b2\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f¢\u0006\u0004\bK\u0010<J\r\u0010L\u001a\u00020\f¢\u0006\u0004\bL\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010MR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010NR\u0017\u0010P\u001a\u00020O8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020T8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R0\u0010_\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001f0]j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001f`^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R(\u0010c\u001a\u0004\u0018\u00010a2\b\u0010b\u001a\u0004\u0018\u00010a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR$\u0010h\u001a\u00020g2\u0006\u0010b\u001a\u00020g8\u0006@BX\u0086.¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR0\u0010l\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001b0]j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001b`^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010`R\u0011\u0010m\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\bm\u00106R\u0016\u0010n\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR$\u0010p\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\bp\u0010r\"\u0004\bs\u0010tR\u0018\u0010u\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010x\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR9\u0010{\u001a'\u0012#\u0012!\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\f0\u000fj\u0002`\u00140z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010}\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~¨\u0006\u0080\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/main/GameManager;", "Lcom/finogeeks/lib/applet/service/IService;", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", q2.b, "Lcom/finogeeks/lib/applet/main/host/AppHost;", "appHost", "<init>", "(Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;Lcom/finogeeks/lib/applet/main/host/AppHost;)V", "", "script", "Landroid/webkit/ValueCallback;", "valueCallback", "", "executeJavaScript", "(Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "show", "Lcom/finogeeks/lib/applet/main/OnMoreMenuCallback;", "callback", "addOnMoreMenuCallback", "(Lkotlin/jvm/functions/Function1;)V", "changeMoreMenuVisibility", "()V", "canvasId", "Lcom/finogeeks/lib/applet/game/v8/IV8WebCanvas;", "createV8Canvas", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/game/v8/IV8WebCanvas;", "fontFamilyName", "Landroid/graphics/Typeface;", "findFont", "(Ljava/lang/String;)Landroid/graphics/Typeface;", "full", "Landroid/graphics/Bitmap;", "onGet", "getBitmap", "(ZLkotlin/jvm/functions/Function1;)V", "initCapsuleView", "initGamePlayground", "Lcom/finogeeks/lib/applet/service/AppService;", "gameService", "Lcom/finogeeks/lib/applet/api/ApisManager;", "apisManager", "initGameService", "(Lcom/finogeeks/lib/applet/service/AppService;Lcom/finogeeks/lib/applet/api/ApisManager;)V", "Landroid/widget/FrameLayout;", "globalContainer", "initGameView", "(Landroid/widget/FrameLayout;)V", "initMoreMenu", "initStatusBar", "isStartedUp", "()Z", "Lcom/finogeeks/lib/applet/model/GameConfig;", "config", "onGameConfigUpdate", "(Lcom/finogeeks/lib/applet/model/GameConfig;Lkotlin/jvm/functions/Function1;)Z", "params", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Z", "onGameLoadReady", "onGameServiceReady", "T", "Lkotlin/ExtensionFunctionType;", "playgroundRunAs", "Ljava/io/File;", "fontFile", "registerFont", "(Ljava/io/File;)Ljava/lang/String;", "removeOnMoreMenuCallback", "event", "sendToServiceJSBridge", "(Ljava/lang/String;Ljava/lang/String;)V", "orientation", "setGameOrientation", "startup", "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "Lcom/finogeeks/lib/applet/main/host/AppHost;", "Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "capsuleView", "Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "getCapsuleView", "()Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "Landroid/view/ViewGroup;", "container$delegate", "Lkotlin/Lazy;", "getContainer", "()Landroid/view/ViewGroup;", "container", "", "currentActivityOrientation", "I", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "fontMap", "Ljava/util/HashMap;", "Lcom/finogeeks/lib/applet/game/IWebCanvas;", "<set-?>", "gamePlayground", "Lcom/finogeeks/lib/applet/game/IWebCanvas;", "getGamePlayground", "()Lcom/finogeeks/lib/applet/game/IWebCanvas;", "Lcom/finogeeks/lib/applet/main/game/IGameContainer;", "iGameContainer", "Lcom/finogeeks/lib/applet/main/game/IGameContainer;", "getIGameContainer", "()Lcom/finogeeks/lib/applet/main/game/IGameContainer;", "iV8WebCanvasMap", "isGameServiceReady", "isGameServiceReadyInner", "Z", "isShowForwardMenuByAppletApi", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setShowForwardMenuByAppletApi", "(Ljava/lang/Boolean;)V", "lastGameConfig", "Lcom/finogeeks/lib/applet/model/GameConfig;", "Lcom/finogeeks/lib/applet/page/view/moremenu/AbsMoreMenu;", "moreMenu", "Lcom/finogeeks/lib/applet/page/view/moremenu/AbsMoreMenu;", "Ljava/util/LinkedList;", "moreMenuCallbacks", "Ljava/util/LinkedList;", "overrideOrientation", "Ljava/lang/String;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class GameManager implements IService {
    private final Lazy b;
    private final CapsuleView c;
    private final AbsMoreMenu d;
    private final LinkedList<Function1<Boolean, Unit>> e;
    private boolean f;
    private IGameContainer g;
    private int h;
    private GameConfig i;
    private String j;
    private final HashMap<String, Typeface> k;
    private com.finogeeks.lib.applet.g.b l;
    private Boolean m;
    private final FinAppHomeActivity n;
    private final AppHost o;
    static final /* synthetic */ KProperty[] p = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(GameManager.class), "container", "getContainer()Landroid/view/ViewGroup;"))};
    public static final c r = new c(null);
    private static final FinAppHomeActivityScope<GameManager> q = new FinAppHomeActivityScope<>();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.d$a */
    /* JADX INFO: compiled from: GameManager.kt */
    public static final class a implements ActivityHooker.a {
        a() {
        }

        @Override // com.finogeeks.lib.applet.adaptive.ActivityHooker.a
        public void onConfigurationChanged(Configuration newConfig) {
            Intrinsics.checkParameterIsNotNull(newConfig, "newConfig");
            if (GameManager.this.h != newConfig.orientation) {
                GameManager.this.d.b(newConfig.orientation);
                GameManager.this.h = newConfig.orientation;
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.d$b */
    /* JADX INFO: compiled from: GameManager.kt */
    public static final class b extends LifecycleObserverAdapter {
        b() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onResume() {
            if (GameManager.this.i != null) {
                GameManager gameManager = GameManager.this;
                GameConfig gameConfig = gameManager.i;
                if (gameConfig == null) {
                    Intrinsics.throwNpe();
                }
                GameManager.a(gameManager, gameConfig, (Function1) null, 2, (Object) null);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.d$c */
    /* JADX INFO: compiled from: GameManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/main/GameManager$Companion;", "", "()V", "scope", "Lcom/finogeeks/lib/applet/utils/FinAppHomeActivityScope;", "Lcom/finogeeks/lib/applet/main/GameManager;", "obtain", q2.b, "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "tryObtain", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class c {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.d$c$a */
        /* JADX INFO: compiled from: GameManager.kt */
        static final class a extends Lambda implements Function1<FinAppHomeActivity, GameManager> {
            final /* synthetic */ FinAppHomeActivity b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(FinAppHomeActivity finAppHomeActivity) {
                super(1);
                this.b = finAppHomeActivity;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final GameManager invoke(FinAppHomeActivity it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                FinAppHomeActivity finAppHomeActivity = this.b;
                return new GameManager(finAppHomeActivity, finAppHomeActivity.a(), null);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.d$c$b */
        /* JADX INFO: compiled from: GameManager.kt */
        static final class b extends Lambda implements Function1<FinAppHomeActivity, GameManager> {
            final /* synthetic */ FinAppHomeActivity b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(FinAppHomeActivity finAppHomeActivity) {
                super(1);
                this.b = finAppHomeActivity;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final GameManager invoke(FinAppHomeActivity it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                FinAppHomeActivity finAppHomeActivity = this.b;
                return new GameManager(finAppHomeActivity, finAppHomeActivity.a(), null);
            }
        }

        private c() {
        }

        public final GameManager a(FinAppHomeActivity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            return (GameManager) GameManager.q.a(activity, (Function1) new a(activity));
        }

        public final GameManager b(FinAppHomeActivity activity) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            return (GameManager) GameManager.q.b(activity, (Function1) new b(activity));
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.d$d */
    /* JADX INFO: compiled from: GameManager.kt */
    static final class d extends Lambda implements Function0<ViewGroup> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ViewGroup invoke() {
            return GameManager.this.i().e();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.d$e */
    /* JADX INFO: compiled from: GameManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class e implements Runnable {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.d$e$a */
        /* JADX INFO: compiled from: GameManager.kt */
        static final class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CapsuleHandler capsuleHandler = FinAppProcessClient.INSTANCE.getCapsuleHandler();
                if (capsuleHandler != null) {
                    capsuleHandler.onMoreButtonClick(GameManager.this.n, GameManager.this.o.getAppId(), new CapsuleHandler.MoreButtonClickHandler(GameManager.this.o));
                } else {
                    GameManager.this.a();
                }
            }
        }

        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            GameManager.this.p();
            AppConfig appConfig = GameManager.this.o.getAppConfig();
            GameManager.this.getC().a(Boolean.valueOf(!appConfig.isHideNavigationBarMoreButton()), Boolean.valueOf(!appConfig.isHideNavigationBarCloseButton()));
            GameManager.this.getC().setButtonStyle("light");
            if (!appConfig.isHideNavigationBarMoreButton()) {
                GameManager.this.getC().setOnMoreButtonClickListener(new a());
            }
            GameManager.this.q();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.d$f */
    /* JADX INFO: compiled from: GameManager.kt */
    public static final class f implements AbsMoreMenu.b {
        f() {
        }

        @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu.b
        public String a() {
            return "";
        }

        @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu.b
        public int b() {
            return 0;
        }

        @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu.b
        public String c() {
            return "";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.d$g */
    /* JADX INFO: compiled from: GameManager.kt */
    static final class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (Build.VERSION.SDK_INT >= 28) {
                GameManager.this.n.getWindow().addFlags(1);
            }
            com.finogeeks.lib.applet.modules.ext.a.a(GameManager.this.n, 2);
            com.finogeeks.lib.applet.modules.ext.a.a(GameManager.this.n, 4096);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.d$h */
    /* JADX INFO: compiled from: GameManager.kt */
    static final class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            GameManager.this.o.P();
            GameManager.this.i().g();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.d$i */
    /* JADX INFO: compiled from: GameManager.kt */
    public static final class i implements View.OnLayoutChangeListener {
        final /* synthetic */ z0 b;
        final /* synthetic */ Function1 c;
        final /* synthetic */ boolean d;

        i(z0 z0Var, Function1 function1, boolean z) {
            this.b = z0Var;
            this.c = function1;
            this.d = z;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Configuration configuration = GameManager.this.n.getResources().getConfiguration();
            if (!Intrinsics.areEqual(new z0(configuration.screenWidthDp, configuration.screenHeightDp), this.b)) {
                GameManager.this.i().e().removeOnLayoutChangeListener(this);
                Function1 function1 = this.c;
                if (function1 != null) {
                }
            }
        }
    }

    private GameManager(FinAppHomeActivity finAppHomeActivity, AppHost appHost) {
        this.n = finAppHomeActivity;
        this.o = appHost;
        this.b = LazyKt.lazy(new d());
        View viewFindViewById = finAppHomeActivity.findViewById(R.id.capsuleView);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "activity.findViewById(R.id.capsuleView)");
        this.c = (CapsuleView) viewFindViewById;
        this.d = AbsMoreMenu.w.a(appHost);
        this.e = new LinkedList<>();
        this.h = ContextKt.screenOrientation(finAppHomeActivity);
        this.k = new HashMap<>();
        ActivityHooker.d.a(finAppHomeActivity).a(new a());
        finAppHomeActivity.getLifecycleRegistry().addObserver(new b());
        new HashMap();
    }

    private final void o() {
        f1.a().post(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        this.d.b(this.h);
        c().addView(this.d);
        this.d.setMoreMenuListener(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q() {
        com.finogeeks.lib.applet.modules.ext.a.a((Activity) this.n, (Integer) (-1), (Integer) (-16777216));
    }

    public final ViewGroup c() {
        Lazy lazy = this.b;
        KProperty kProperty = p[0];
        return (ViewGroup) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSExecutor
    public void executeJavaScript(String script, ValueCallback<String> valueCallback) {
        Intrinsics.checkParameterIsNotNull(script, "script");
        IGameContainer iGameContainer = this.g;
        if (iGameContainer != null) {
            if (iGameContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iGameContainer");
            }
            iGameContainer.executeJavaScript(script, valueCallback);
        }
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final com.finogeeks.lib.applet.g.b getL() {
        return this.l;
    }

    public final IGameContainer i() {
        IGameContainer iGameContainer = this.g;
        if (iGameContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iGameContainer");
        }
        return iGameContainer;
    }

    public final void j() {
        FrameLayout frameLayoutQ = this.o.q();
        V8WebCanvasView v8WebCanvasView = com.finogeeks.lib.applet.service.j2v8.c.a(this.n, this.o.v().getPackageManager().getF()) ? new V8WebCanvasView(this.n) : null;
        this.l = v8WebCanvasView;
        if (v8WebCanvasView != null) {
            if (v8WebCanvasView == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.View");
            }
            frameLayoutQ.addView(v8WebCanvasView);
        }
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Boolean getM() {
        return this.m;
    }

    public final void m() {
        f1.a().post(new g());
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender
    public void sendToPageJSBridge(String str, String str2, Integer num, ValueCallback<String> valueCallback) {
        IService.a.a(this, str, str2, num, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender
    public void sendToServiceJSBridge(String str, String str2, Integer num, ValueCallback<String> valueCallback) {
        IService.a.b(this, str, str2, num, valueCallback);
    }

    private final boolean d() {
        IGameContainer iGameContainer = this.g;
        if (iGameContainer != null) {
            if (iGameContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iGameContainer");
            }
            if (iGameContainer.d()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CapsuleView getC() {
        return this.c;
    }

    public final void c(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.e.remove(callback);
    }

    public final synchronized void f() {
        if (d()) {
            return;
        }
        IGameContainer iGameContainer = this.g;
        if (iGameContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iGameContainer");
        }
        iGameContainer.f();
    }

    public final void g() {
        this.f = true;
        this.o.u().h().a(true);
        o();
        f1.a().post(new h());
    }

    public final void a(AppService gameService, com.finogeeks.lib.applet.api.c apisManager) {
        Intrinsics.checkParameterIsNotNull(gameService, "gameService");
        Intrinsics.checkParameterIsNotNull(apisManager, "apisManager");
        if (this.g != null) {
            return;
        }
        this.g = new WebViewContainer(this.n, this.o, apisManager);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    public final boolean b(String orientation, Function1<? super Boolean, Unit> function1) {
        Pair pair;
        boolean z;
        Intrinsics.checkParameterIsNotNull(orientation, "orientation");
        WindowManager windowManager = this.n.getWindowManager();
        Intrinsics.checkExpressionValueIsNotNull(windowManager, "activity.windowManager");
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Intrinsics.checkExpressionValueIsNotNull(defaultDisplay, "activity.windowManager.defaultDisplay");
        int rotation = defaultDisplay.getRotation();
        boolean z2 = rotation == 0 || rotation == 2;
        int iHashCode = orientation.hashCode();
        if (iHashCode != -2022952606) {
            if (iHashCode != 1430647483) {
                if (iHashCode == 1718639649 && orientation.equals("landscapeRight")) {
                    pair = TuplesKt.to(0, Boolean.valueOf(z2));
                } else {
                    if (rotation != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pair = TuplesKt.to(1, Boolean.valueOf(z));
                }
            } else if (orientation.equals(AppConfig.PAGE_ORIENTATION_LANDSCAPE)) {
                pair = TuplesKt.to(11, Boolean.valueOf(z2));
            } else {
                if (rotation != 0) {
                    z = true;
                } else {
                    z = false;
                }
                pair = TuplesKt.to(1, Boolean.valueOf(z));
            }
        } else if (orientation.equals("landscapeLeft")) {
            pair = TuplesKt.to(8, Boolean.valueOf(z2));
        } else {
            if (rotation != 0) {
                z = true;
            } else {
                z = false;
            }
            pair = TuplesKt.to(1, Boolean.valueOf(z));
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        boolean z3 = this.n.getRequestedOrientation() != iIntValue;
        if (z3) {
            this.n.setRequestedOrientation(iIntValue);
        }
        this.j = orientation;
        if (zBooleanValue) {
            Configuration configuration = this.n.getResources().getConfiguration();
            z0 z0Var = new z0(configuration.screenWidthDp, configuration.screenHeightDp);
            IGameContainer iGameContainer = this.g;
            if (iGameContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iGameContainer");
            }
            iGameContainer.e().addOnLayoutChangeListener(new i(z0Var, function1, z3));
        } else if (function1 != null) {
            function1.invoke(false);
        }
        return zBooleanValue;
    }

    public final void a(FrameLayout globalContainer) {
        Intrinsics.checkParameterIsNotNull(globalContainer, "globalContainer");
        IGameContainer iGameContainer = this.g;
        if (iGameContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iGameContainer");
        }
        if (iGameContainer instanceof WebViewContainer) {
            IGameContainer iGameContainer2 = this.g;
            if (iGameContainer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iGameContainer");
            }
            if (iGameContainer2.e().getParent() == null) {
                IGameContainer iGameContainer3 = this.g;
                if (iGameContainer3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iGameContainer");
                }
                globalContainer.addView(iGameContainer3.e(), -1, -1);
            }
        }
    }

    public final void a() {
        this.d.a();
        Iterator<T> it = this.e.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(Boolean.valueOf(this.d.getVisibility() == 0));
        }
    }

    public final <T> void b(Function1<? super T, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        com.finogeeks.lib.applet.g.b bVar = this.l;
        if (bVar == null) {
            return;
        }
        callback.invoke(bVar);
    }

    public /* synthetic */ GameManager(FinAppHomeActivity finAppHomeActivity, AppHost appHost, DefaultConstructorMarker defaultConstructorMarker) {
        this(finAppHomeActivity, appHost);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean a(GameManager gameManager, String str, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = null;
        }
        return gameManager.a(str, (Function1<? super Boolean, Unit>) function1);
    }

    public final boolean a(String params, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        try {
            GameConfig config = (GameConfig) CommonKt.getGSon().fromJson(params, GameConfig.class);
            Intrinsics.checkExpressionValueIsNotNull(config, "config");
            return a(config, function1);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean a(GameManager gameManager, GameConfig gameConfig, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = null;
        }
        return gameManager.a(gameConfig, (Function1<? super Boolean, Unit>) function1);
    }

    public final boolean a(GameConfig config, Function1<? super Boolean, Unit> function1) {
        boolean zB;
        Intrinsics.checkParameterIsNotNull(config, "config");
        String str = this.j;
        if (str == null || str.length() == 0) {
            zB = b(config.getDeviceOrientation(), function1);
        } else {
            String str2 = this.j;
            if (str2 == null) {
                Intrinsics.throwNpe();
            }
            zB = b(str2, function1);
        }
        if (config.getShowStatusBar()) {
            com.finogeeks.lib.applet.modules.ext.a.b(this.n, 4);
        } else {
            com.finogeeks.lib.applet.modules.ext.a.a(this.n, 4);
        }
        this.i = config;
        return zB;
    }

    public final void a(String event, String params) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(params, "params");
        IGameContainer iGameContainer = this.g;
        if (iGameContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iGameContainer");
        }
        IJSBridgeEventSender.a.b(iGameContainer, event, params, null, null, 12, null);
    }

    public final void a(boolean z, Function1<? super Bitmap, Unit> onGet) {
        Intrinsics.checkParameterIsNotNull(onGet, "onGet");
        IGameContainer iGameContainer = this.g;
        if (iGameContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iGameContainer");
        }
        iGameContainer.a(z, onGet);
    }

    public final void a(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (this.e.contains(callback)) {
            return;
        }
        this.e.add(callback);
    }

    public final void a(Boolean bool) {
        this.m = bool;
    }

    public final String a(File fontFile) {
        Intrinsics.checkParameterIsNotNull(fontFile, "fontFile");
        String key = b0.a(fontFile.getAbsolutePath());
        HashMap<String, Typeface> map = this.k;
        Intrinsics.checkExpressionValueIsNotNull(key, "key");
        Typeface typefaceCreateFromFile = Typeface.createFromFile(fontFile);
        Intrinsics.checkExpressionValueIsNotNull(typefaceCreateFromFile, "Typeface.createFromFile(fontFile)");
        map.put(key, typefaceCreateFromFile);
        String string = new JSONObject().put("fontFamilyName", key).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().put(\"fontFamilyName\", key).toString()");
        return string;
    }
}
