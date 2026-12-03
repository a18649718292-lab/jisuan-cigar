package com.finogeeks.lib.applet.modules.urlrouter;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.modules.base.BaseActivity;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.f1;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: UrlRouterActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0015¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/finogeeks/lib/applet/modules/urlrouter/UrlRouterActivity;", "Lcom/finogeeks/lib/applet/modules/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/finogeeks/lib/applet/modules/base/BaseActivity$StatusBarStyle;", "initStatusBarStyle", "()Lcom/finogeeks/lib/applet/modules/base/BaseActivity$StatusBarStyle;", "onDestroy", "Landroid/net/Uri;", "uri", "navigate", "(Landroid/net/Uri;)V", "", "initComplete", "Z", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "", "initStatusObserver", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "Lcom/finogeeks/lib/applet/modules/urlrouter/UrlRouter;", "urlRouter$delegate", "Lkotlin/Lazy;", "getUrlRouter", "()Lcom/finogeeks/lib/applet/modules/urlrouter/UrlRouter;", "urlRouter", "Ljava/lang/Runnable;", "waitInitRunnable$delegate", "getWaitInitRunnable", "()Ljava/lang/Runnable;", "waitInitRunnable", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class UrlRouterActivity extends BaseActivity {
    static final /* synthetic */ KProperty[] g = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(UrlRouterActivity.class), "urlRouter", "getUrlRouter()Lcom/finogeeks/lib/applet/modules/urlrouter/UrlRouter;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(UrlRouterActivity.class), "waitInitRunnable", "getWaitInitRunnable()Ljava/lang/Runnable;"))};
    private FinCallback<Object> c;
    private boolean d;
    private HashMap f;
    private final Lazy b = LazyKt.lazy(new c());
    private final Lazy e = LazyKt.lazy(new d());

    /* JADX INFO: compiled from: UrlRouterActivity.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: UrlRouterActivity.kt */
    public static final class b extends FinSimpleCallback<Object> {
        final /* synthetic */ Uri b;

        b(Uri uri) {
            this.b = uri;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            UrlRouterActivity.this.d = true;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(Object obj) {
            UrlRouterActivity.this.d = true;
            FLog.i$default("AppletScheme", "sdk初始化成功，等待结束，开始解析scheme", null, 4, null);
            UrlRouterActivity.this.a(this.b);
        }
    }

    /* JADX INFO: compiled from: UrlRouterActivity.kt */
    static final class c extends Lambda implements Function0<com.finogeeks.lib.applet.modules.urlrouter.a> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final com.finogeeks.lib.applet.modules.urlrouter.a invoke() {
            return new com.finogeeks.lib.applet.modules.urlrouter.a(UrlRouterActivity.this, null, 2, null);
        }
    }

    /* JADX INFO: compiled from: UrlRouterActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/Runnable;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class d extends Lambda implements Function0<Runnable> {

        /* JADX INFO: compiled from: UrlRouterActivity.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (UrlRouterActivity.this.d) {
                    return;
                }
                FinCallback<Object> finCallback = UrlRouterActivity.this.c;
                if (finCallback != null) {
                    FinAppClient.INSTANCE.removeInitStatusObserver$finapplet_release(finCallback);
                }
                UrlRouterActivity urlRouterActivity = UrlRouterActivity.this;
                String string = urlRouterActivity.getString(R.string.fin_applet_not_start_router);
                Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.fin_applet_not_start_router)");
                FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
                ContextKt.toastOnUiThread(urlRouterActivity, u.b(string, finAppConfig != null ? finAppConfig.getAppletText() : null));
            }
        }

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Runnable invoke() {
            return new a();
        }
    }

    static {
        new a(null);
    }

    private final com.finogeeks.lib.applet.modules.urlrouter.a a() {
        Lazy lazy = this.b;
        KProperty kProperty = g[0];
        return (com.finogeeks.lib.applet.modules.urlrouter.a) lazy.getValue();
    }

    private final Runnable b() {
        Lazy lazy = this.e;
        KProperty kProperty = g[1];
        return (Runnable) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap map = this.f;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity
    public View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new HashMap();
        }
        View view = (View) this.f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.f.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity
    protected BaseActivity.StatusBarStyle initStatusBarStyle() {
        return BaseActivity.StatusBarStyle.DEFAULT;
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        finish();
        try {
            Intent intent = getIntent();
            Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
            Uri data = intent.getData();
            if (FinAppClient.INSTANCE.getInitSuccess$finapplet_release()) {
                FLog.i$default("AppletScheme", "sdk初始化成功，开始解析scheme", null, 4, null);
                a(data);
                return;
            }
            FLog.d$default("AppletScheme", "sdk未初始化成功，等待初始化成功回调", null, 4, null);
            this.c = new b(data);
            FinAppClient finAppClient = FinAppClient.INSTANCE;
            FinCallback<Object> finCallback = this.c;
            if (finCallback == null) {
                Intrinsics.throwNpe();
            }
            finAppClient.addInitStatusObserver$finapplet_release(finCallback);
            f1.a().postDelayed(b(), 3000L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        FinCallback<Object> finCallback = this.c;
        if (finCallback != null) {
            FinAppClient.INSTANCE.removeInitStatusObserver$finapplet_release(finCallback);
        }
        f1.a().removeCallbacks(b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Uri uri) {
        com.finogeeks.lib.applet.modules.urlrouter.a aVarA = a();
        String string = uri != null ? uri.toString() : null;
        if (string == null) {
            string = "";
        }
        aVarA.a(string);
    }
}
