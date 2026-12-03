package com.finogeeks.lib.applet.modules.base;

import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.adaptive.AdaptiveManager;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.lifecycle.Lifecycle;
import com.finogeeks.lib.applet.lifecycle.LifecycleRegistry;
import com.finogeeks.lib.applet.lifecycle.LifecycleRegistryOwner;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.modules.ext.WindowKt;
import com.finogeeks.lib.applet.modules.ext.j;
import com.finogeeks.lib.applet.utils.OrientationUtil;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.WatermarkUtils;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: BaseActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0002;<B\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0006J\u000e\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fJ+\u0010 \u001a\u00020\u001b2!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u001b0\"H\u0002J\b\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020)H\u0014J\u0010\u0010+\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020-H\u0016J\u0012\u0010.\u001a\u00020\u001b2\b\u0010/\u001a\u0004\u0018\u000100H\u0014J\b\u00101\u001a\u00020\u001bH\u0014J\u0018\u00102\u001a\u00020\u001b2\u0006\u00103\u001a\u0002042\u0006\u0010,\u001a\u00020-H\u0016J\b\u00105\u001a\u00020\u001bH\u0014J\b\u00106\u001a\u00020\u001bH\u0014J\b\u00107\u001a\u00020\u001bH\u0014J\b\u00108\u001a\u00020\u001bH\u0014J\u000e\u00109\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0006J\u0012\u0010:\u001a\u00020\u001b2\b\u0010/\u001a\u0004\u0018\u000100H\u0004R!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/finogeeks/lib/applet/modules/base/BaseActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/finogeeks/lib/applet/lifecycle/LifecycleRegistryOwner;", "()V", "callbacks", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/finogeeks/lib/applet/modules/base/BaseActivity$Callback;", "getCallbacks", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "callbacks$delegate", "Lkotlin/Lazy;", "callbacksDelegate", "Lkotlin/Lazy;", "lifecycleRegistry", "Lcom/finogeeks/lib/applet/lifecycle/LifecycleRegistry;", "getLifecycleRegistry", "()Lcom/finogeeks/lib/applet/lifecycle/LifecycleRegistry;", "onBackInvokedCallback", "Landroid/window/OnBackInvokedCallback;", "<set-?>", "", "orientation", "getOrientation", "()I", "screenHeightDp", "screenWidthDp", "addCallback", "", "callback", "configFloatWindow", "root", "Landroid/view/ViewGroup;", "doCallbacks", com.umeng.ccg.a.z, "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "getResources", "Landroid/content/res/Resources;", "initStatusBar", "style", "Lcom/finogeeks/lib/applet/modules/base/BaseActivity$StatusBarStyle;", "initStatusBarStyle", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onMultiWindowModeChanged", "isInMultiWindowMode", "", "onPause", "onResume", "onStart", "onStop", "removeCallback", "super_onCreate", "Callback", "StatusBarStyle", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class BaseActivity extends AppCompatActivity implements LifecycleRegistryOwner {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BaseActivity.class), "callbacks", "getCallbacks()Ljava/util/concurrent/CopyOnWriteArrayList;"))};
    private HashMap _$_findViewCache;

    /* JADX INFO: renamed from: callbacks$delegate, reason: from kotlin metadata */
    private final Lazy callbacks;
    private final Lazy<CopyOnWriteArrayList<a>> callbacksDelegate;
    private final LifecycleRegistry lifecycleRegistry = new LifecycleRegistry();
    private OnBackInvokedCallback onBackInvokedCallback;
    private int orientation;
    private int screenHeightDp;
    private int screenWidthDp;

    /* JADX INFO: compiled from: BaseActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0085\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/modules/base/BaseActivity$StatusBarStyle;", "", "(Ljava/lang/String;I)V", "DEFAULT", "TRANSPARENT_FRONT_LIGHT", "TRANSPARENT_FRONT_DARK", "TRANSPARENT_FRONT_AUTO", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    protected enum StatusBarStyle {
        DEFAULT,
        TRANSPARENT_FRONT_LIGHT,
        TRANSPARENT_FRONT_DARK,
        TRANSPARENT_FRONT_AUTO
    }

    /* JADX INFO: compiled from: BaseActivity.kt */
    public interface a {
        void a(int i, int i2);

        void onOrientationChanged(int i);
    }

    /* JADX INFO: compiled from: BaseActivity.kt */
    static final class b extends Lambda implements Function0<CopyOnWriteArrayList<a>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CopyOnWriteArrayList<a> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    }

    /* JADX INFO: compiled from: BaseActivity.kt */
    static final class c extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ Function1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Function1 function1) {
            super(1);
            this.b = function1;
        }

        public final void a(a it) {
            Function1 function1 = this.b;
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            function1.invoke(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: BaseActivity.kt */
    static final class d extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i) {
            super(1);
            this.b = i;
        }

        public final void a(a it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            it.onOrientationChanged(this.b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: BaseActivity.kt */
    static final class e extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i, int i2) {
            super(1);
            this.b = i;
            this.c = i2;
        }

        public final void a(a it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            it.a(this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: BaseActivity.kt */
    static final class f implements OnBackInvokedCallback {
        f() {
        }

        @Override // android.window.OnBackInvokedCallback
        public final void onBackInvoked() {
            BaseActivity baseActivity = BaseActivity.this;
            if (!(baseActivity instanceof FinAppHomeActivity)) {
                baseActivity.onBackPressed();
            } else {
                if (baseActivity.onKeyDown(4, null)) {
                    return;
                }
                BaseActivity.this.onBackPressed();
            }
        }
    }

    public BaseActivity() {
        Lazy<CopyOnWriteArrayList<a>> lazy = LazyKt.lazy(b.b);
        this.callbacksDelegate = lazy;
        this.callbacks = lazy;
    }

    private final void doCallbacks(Function1<? super a, Unit> action) {
        if (this.callbacksDelegate.isInitialized()) {
            j.a(getCallbacks(), new c(action));
        }
    }

    private final CopyOnWriteArrayList<a> getCallbacks() {
        Lazy lazy = this.callbacks;
        KProperty kProperty = $$delegatedProperties[0];
        return (CopyOnWriteArrayList) lazy.getValue();
    }

    private final void initStatusBar(StatusBarStyle style) {
        int i = com.finogeeks.lib.applet.modules.base.a.a[style.ordinal()];
        if (i == 2) {
            Window window = getWindow();
            Intrinsics.checkExpressionValueIsNotNull(window, "window");
            WindowKt.setStatusBarTransparent$default(window, -1, null, false, 4, null);
        } else if (i == 3) {
            Window window2 = getWindow();
            Intrinsics.checkExpressionValueIsNotNull(window2, "window");
            WindowKt.setStatusBarTransparent$default(window2, -16777216, null, false, 4, null);
        } else {
            if (i != 4) {
                return;
            }
            Window window3 = getWindow();
            Intrinsics.checkExpressionValueIsNotNull(window3, "window");
            WindowKt.setStatusBarTransparent$default(window3, null, Integer.valueOf(ContextCompat.getColor(this, R.color.fin_color_bar_auto)), false, 4, null);
        }
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void addCallback(a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        getCallbacks().add(callback);
    }

    public final void configFloatWindow(ViewGroup root) {
        FinAppConfig.UIConfig uiConfig;
        Intrinsics.checkParameterIsNotNull(root, "root");
        FinAppConfig finAppConfigOrNull = FinAppEnv.INSTANCE.getFinAppConfigOrNull();
        FinAppConfig.UIConfig.FloatWindowConfig floatWindowConfig = (finAppConfigOrNull == null || (uiConfig = finAppConfigOrNull.getUiConfig()) == null) ? null : uiConfig.getFloatWindowConfig();
        if (floatWindowConfig == null || !floatWindowConfig.floatMode) {
            return;
        }
        if (root.getBackground() == null) {
            root.setBackgroundColor(-1);
        }
        Object parent = root.getParent();
        if (parent != null && (parent instanceof View)) {
            ((View) parent).setBackgroundColor(0);
        }
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(floatWindowConfig.x);
        marginLayoutParams.topMargin = floatWindowConfig.y;
        marginLayoutParams.width = floatWindowConfig.width;
        marginLayoutParams.height = floatWindowConfig.height;
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleRegistryOwner
    public LifecycleRegistry getLifecycleRegistry() {
        return this.lifecycleRegistry;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources;
        Resources resources2 = super.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources2, "resources");
        com.finogeeks.lib.applet.modules.common.e.a.a(resources2, false);
        Application application = getApplication();
        if (application != null && (resources = application.getResources()) != null) {
            com.finogeeks.lib.applet.modules.common.e.a.a(resources, true);
        }
        return resources2;
    }

    protected StatusBarStyle initStatusBarStyle() {
        return StatusBarStyle.TRANSPARENT_FRONT_AUTO;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkParameterIsNotNull(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i = newConfig.orientation;
        if (this.orientation != i) {
            this.orientation = i;
            doCallbacks(new d(i));
        }
        int i2 = newConfig.screenWidthDp;
        int i3 = newConfig.screenHeightDp;
        if (i2 == this.screenWidthDp && i3 == this.screenHeightDp) {
            return;
        }
        this.screenWidthDp = i2;
        this.screenHeightDp = i3;
        doCallbacks(new e(i2, i3));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        FinContext finContext;
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 33) {
            f fVar = new f();
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, fVar);
            this.onBackInvokedCallback = fVar;
        }
        FinAppConfig finAppConfigOrNull = FinAppClient.INSTANCE.isFinAppProcess(this) ? FinAppEnv.INSTANCE.getFinAppConfigOrNull() : FinAppClient.INSTANCE.getFinAppConfig();
        if (finAppConfigOrNull == null) {
            finish();
            return;
        }
        ThemeModeUtil.checkConfigActivityDarkMode$finapplet_release$default(ThemeModeUtil.INSTANCE, this, finAppConfigOrNull.getUiConfig(), null, 4, null);
        initStatusBar(initStatusBarStyle());
        Configuration configuration = getResources().getConfiguration();
        this.orientation = configuration.orientation;
        this.screenWidthDp = configuration.screenWidthDp;
        this.screenHeightDp = configuration.screenHeightDp;
        AdaptiveManager.b.b(this);
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        OrientationUtil.a.a(this);
        Intent intent = getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
        String appId = IntentsKt.getAppId(intent);
        if (appId == null || (finContext = FinAppEnv.INSTANCE.getFinContext(appId)) == null) {
            return;
        }
        AppConfig appConfig = finContext.getAppConfig();
        WatermarkUtils.a.a(null, this, finContext.getFinAppInfo(), finContext.getFinAppConfig(), appConfig);
        if (appConfig.getEnableScreenShotIncludeApi()) {
            getWindow().clearFlags(8192);
        } else {
            getWindow().addFlags(8192);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        OnBackInvokedCallback onBackInvokedCallback;
        super.onDestroy();
        if (Build.VERSION.SDK_INT >= 33 && (onBackInvokedCallback = this.onBackInvokedCallback) != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(onBackInvokedCallback);
        }
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        if (this.callbacksDelegate.isInitialized()) {
            getCallbacks().clear();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode, Configuration newConfig) {
        Intrinsics.checkParameterIsNotNull(newConfig, "newConfig");
        super.onMultiWindowModeChanged(isInMultiWindowMode, newConfig);
        if (isInMultiWindowMode) {
            return;
        }
        onConfigurationChanged(newConfig);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    public final void removeCallback(a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        getCallbacks().remove(callback);
    }

    protected final void super_onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
}
