package com.finogeeks.lib.applet.net;

import android.app.Activity;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.e;
import com.finogeeks.lib.applet.f.c.f;
import com.finogeeks.lib.applet.f.c.j0.a;
import com.finogeeks.lib.applet.f.c.x;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.modules.ext.t;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.rest.FinAppletHostnameVerifier;
import java.io.IOException;
import java.util.Vector;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: FinHttpManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J.\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/net/FinHttpManager;", "", "()V", "requests", "Ljava/util/Vector;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "createRequest", "Lcom/finogeeks/lib/applet/net/FinHttpRequest;", "getOkhttpClient", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "removeRequest", "", NotificationCompat.CATEGORY_CALL, FLogCommonTag.REQUEST, "okHttpClient", "okHttpRequest", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Request;", "finHttpFailureCallback", "Lcom/finogeeks/lib/applet/net/FinHttpFailureCallback;", "finHttpResponseCallback", "Lcom/finogeeks/lib/applet/net/FinHttpResponseCallback;", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinHttpManager {
    private static final long TIME_OUT = 100;
    private final Vector<e> requests;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy instance$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<FinHttpManager>() { // from class: com.finogeeks.lib.applet.net.FinHttpManager$Companion$instance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinHttpManager invoke() {
            return new FinHttpManager(null);
        }
    });
    private static final Lazy CLIENT_DEFAULT$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<x>() { // from class: com.finogeeks.lib.applet.net.FinHttpManager$Companion$CLIENT_DEFAULT$2
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public final x invoke() {
            boolean zIsDebugMode;
            FinAppConfig finAppConfig;
            x.b builder = new x.b().a(100L, TimeUnit.SECONDS).c(100L, TimeUnit.SECONDS).d(100L, TimeUnit.SECONDS);
            try {
                FinContext finContext = FinAppEnv.INSTANCE.getFinContext();
                zIsDebugMode = (finContext == null || (finAppConfig = finContext.getFinAppConfig()) == null) ? false : finAppConfig.isDebugMode();
            } catch (Exception unused) {
            }
            if (zIsDebugMode) {
                builder.a(new a().a(a.EnumC0076a.BODY));
            }
            Intrinsics.checkExpressionValueIsNotNull(builder, "builder");
            t.b(builder);
            Activity appletActivity = FinAppEnv.INSTANCE.getAppletActivity();
            FinAppletHostnameVerifier.a aVar = null;
            Object[] objArr = 0;
            if (!(appletActivity instanceof FinAppHomeActivity)) {
                appletActivity = null;
            }
            FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) appletActivity;
            if (finAppHomeActivity != null) {
                builder.a(new FinAppletHostnameVerifier(finAppHomeActivity.a(), aVar, 2, objArr == true ? 1 : 0));
            }
            return builder.a();
        }
    });

    /* JADX INFO: compiled from: FinHttpManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R)\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0083\u0084\u0002¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R!\u0010\r\u001a\u00020\u000e8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\n\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/net/FinHttpManager$Companion;", "", "()V", "CLIENT_DEFAULT", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "kotlin.jvm.PlatformType", "CLIENT_DEFAULT$annotations", "getCLIENT_DEFAULT", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "CLIENT_DEFAULT$delegate", "Lkotlin/Lazy;", "TIME_OUT", "", "instance", "Lcom/finogeeks/lib/applet/net/FinHttpManager;", "instance$annotations", "getInstance", "()Lcom/finogeeks/lib/applet/net/FinHttpManager;", "instance$delegate", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "instance", "getInstance()Lcom/finogeeks/lib/applet/net/FinHttpManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "CLIENT_DEFAULT", "getCLIENT_DEFAULT()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;"))};

        private Companion() {
        }

        @JvmStatic
        private static /* synthetic */ void CLIENT_DEFAULT$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final x getCLIENT_DEFAULT() {
            Lazy lazy = FinHttpManager.CLIENT_DEFAULT$delegate;
            Companion companion = FinHttpManager.INSTANCE;
            KProperty kProperty = $$delegatedProperties[1];
            return (x) lazy.getValue();
        }

        @JvmStatic
        public static /* synthetic */ void instance$annotations() {
        }

        public final FinHttpManager getInstance() {
            Lazy lazy = FinHttpManager.instance$delegate;
            Companion companion = FinHttpManager.INSTANCE;
            KProperty kProperty = $$delegatedProperties[0];
            return (FinHttpManager) lazy.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private FinHttpManager() {
        this.requests = new Vector<>();
    }

    private static final x getCLIENT_DEFAULT() {
        return INSTANCE.getCLIENT_DEFAULT();
    }

    public static final FinHttpManager getInstance() {
        return INSTANCE.getInstance();
    }

    public static /* synthetic */ e request$default(FinHttpManager finHttpManager, x xVar, a0 a0Var, FinHttpFailureCallback finHttpFailureCallback, FinHttpResponseCallback finHttpResponseCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            xVar = null;
        }
        return finHttpManager.request(xVar, a0Var, finHttpFailureCallback, finHttpResponseCallback);
    }

    public final FinHttpRequest createRequest() {
        return new FinHttpRequest(this);
    }

    public final x getOkhttpClient() {
        x CLIENT_DEFAULT = INSTANCE.getCLIENT_DEFAULT();
        Intrinsics.checkExpressionValueIsNotNull(CLIENT_DEFAULT, "CLIENT_DEFAULT");
        return CLIENT_DEFAULT;
    }

    public final void removeRequest(e call) {
        Intrinsics.checkParameterIsNotNull(call, "call");
        call.cancel();
        this.requests.remove(call);
    }

    public final e request(x xVar, a0 okHttpRequest, final FinHttpFailureCallback finHttpFailureCallback, final FinHttpResponseCallback finHttpResponseCallback) {
        Intrinsics.checkParameterIsNotNull(okHttpRequest, "okHttpRequest");
        if (xVar == null) {
            xVar = INSTANCE.getCLIENT_DEFAULT();
        }
        e call = xVar.a(okHttpRequest);
        call.a(new f() { // from class: com.finogeeks.lib.applet.net.FinHttpManager.request.1
            @Override // com.finogeeks.lib.applet.f.c.f
            public void onFailure(e call2, IOException e) {
                Intrinsics.checkParameterIsNotNull(call2, "call");
                Intrinsics.checkParameterIsNotNull(e, "e");
                FinHttpFailureCallback finHttpFailureCallback2 = finHttpFailureCallback;
                if (finHttpFailureCallback2 != null) {
                    finHttpFailureCallback2.onFailure(e);
                }
            }

            @Override // com.finogeeks.lib.applet.f.c.f
            public void onResponse(e call2, c0 response) {
                Intrinsics.checkParameterIsNotNull(call2, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                FinHttpResponseCallback finHttpResponseCallback2 = finHttpResponseCallback;
                if (finHttpResponseCallback2 != null) {
                    finHttpResponseCallback2.onResponse(new FinHttpResponse(response));
                }
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(call, "call");
        return call;
    }

    public /* synthetic */ FinHttpManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
