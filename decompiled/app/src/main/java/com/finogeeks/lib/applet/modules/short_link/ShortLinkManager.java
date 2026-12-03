package com.finogeeks.lib.applet.modules.short_link;

import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.c.e;
import com.finogeeks.lib.applet.f.c.f;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.t;
import com.finogeeks.lib.applet.utils.OkHttpUtil;
import com.finogeeks.lib.applet.utils.f1;
import java.io.IOException;
import java.util.Vector;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: compiled from: ShortLinkManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\\\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00070\r2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00070\rR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/modules/short_link/ShortLinkManager;", "", "()V", "requests", "Ljava/util/Vector;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "requestShortLink", "", "originLink", "", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "onResponse", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "shortLink", "onFailure", NotificationCompat.CATEGORY_MESSAGE, "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ShortLinkManager {
    private static final String API_PATH_REQUEST_SHORT_LINK = "open-api/app/short-chain/generate";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy instance$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.b);
    private final Vector<e> requests;

    /* JADX INFO: compiled from: ShortLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R!\u0010\u0005\u001a\u00020\u00068FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/modules/short_link/ShortLinkManager$Companion;", "", "()V", "API_PATH_REQUEST_SHORT_LINK", "", "instance", "Lcom/finogeeks/lib/applet/modules/short_link/ShortLinkManager;", "instance$annotations", "getInstance", "()Lcom/finogeeks/lib/applet/modules/short_link/ShortLinkManager;", "instance$delegate", "Lkotlin/Lazy;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "instance", "getInstance()Lcom/finogeeks/lib/applet/modules/short_link/ShortLinkManager;"))};

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void instance$annotations() {
        }

        public final ShortLinkManager getInstance() {
            Lazy lazy = ShortLinkManager.instance$delegate;
            Companion companion = ShortLinkManager.INSTANCE;
            KProperty kProperty = $$delegatedProperties[0];
            return (ShortLinkManager) lazy.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ShortLinkManager.kt */
    static final class a extends Lambda implements Function0<ShortLinkManager> {
        public static final a b = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ShortLinkManager invoke() {
            return new ShortLinkManager(null);
        }
    }

    /* JADX INFO: compiled from: ShortLinkManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/modules/short_link/ShortLinkManager$requestShortLink$1", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class b implements f {
        final /* synthetic */ Function1 b;
        final /* synthetic */ FinStoreConfig c;
        final /* synthetic */ Function1 d;

        /* JADX INFO: compiled from: ShortLinkManager.kt */
        static final class a implements Runnable {
            final /* synthetic */ IOException c;

            a(IOException iOException) {
                this.c = iOException;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Function1 function1 = b.this.b;
                String localizedMessage = this.c.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = com.umeng.analytics.pro.f.U;
                }
                function1.invoke(localizedMessage);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.short_link.ShortLinkManager$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ShortLinkManager.kt */
        static final class RunnableC0181b implements Runnable {
            final /* synthetic */ Ref.ObjectRef c;

            RunnableC0181b(Ref.ObjectRef objectRef) {
                this.c = objectRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                if (((String) this.c.element).length() == 0) {
                    b.this.b.invoke(com.umeng.analytics.pro.f.U);
                } else {
                    b.this.d.invoke((String) this.c.element);
                }
            }
        }

        /* JADX INFO: compiled from: ShortLinkManager.kt */
        static final class c implements Runnable {
            final /* synthetic */ Exception c;

            c(Exception exc) {
                this.c = exc;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Function1 function1 = b.this.b;
                String localizedMessage = this.c.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = com.umeng.analytics.pro.f.U;
                }
                function1.invoke(localizedMessage);
            }
        }

        b(Function1 function1, FinStoreConfig finStoreConfig, Function1 function2) {
            this.b = function1;
            this.c = finStoreConfig;
            this.d = function2;
        }

        @Override // com.finogeeks.lib.applet.f.c.f
        public void onFailure(e call, IOException e) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(e, "e");
            f1.a().post(new a(e));
            ShortLinkManager.this.requests.remove(call);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13, types: [T, java.lang.String] */
        @Override // com.finogeeks.lib.applet.f.c.f
        public void onResponse(e call, c0 response) {
            String strR;
            String strOptString;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            try {
                d0 d0VarA = response.a();
                String str = "";
                if (d0VarA == null || (strR = d0VarA.r()) == null) {
                    strR = "";
                }
                JSONObject jSONObjectOptJSONObject = new JSONObject(strR).optJSONObject("data");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                T t = str;
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("sUrl")) != null) {
                    t = str;
                    t = strOptString;
                }
                t = str;
                objectRef.element = t;
                if (((String) objectRef.element).length() > 0) {
                    objectRef.element = this.c.getApiServer() + ((String) objectRef.element);
                }
                f1.a().post(new RunnableC0181b(objectRef));
            } catch (Exception e) {
                e.printStackTrace();
                f1.a().post(new c(e));
            }
        }
    }

    private ShortLinkManager() {
        this.requests = new Vector<>();
    }

    public static final ShortLinkManager getInstance() {
        return INSTANCE.getInstance();
    }

    public final void requestShortLink(String originLink, Host host, Function1<? super String, Unit> onResponse, Function1<? super String, Unit> onFailure) {
        Intrinsics.checkParameterIsNotNull(originLink, "originLink");
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(onResponse, "onResponse");
        Intrinsics.checkParameterIsNotNull(onFailure, "onFailure");
        FinContext finContextV = host.v();
        FinStoreConfig finStoreConfig = finContextV.getFinAppInfo().getFinStoreConfig();
        ShortLinkReq shortLinkReq = new ShortLinkReq(originLink);
        shortLinkReq.generateSign(finStoreConfig.getSdkSecret(), finStoreConfig.getCryptType());
        a0.a aVarB = new a0.a().b(finStoreConfig.getApiServer() + "/api/v1/mop/open-api/app/short-chain/generate");
        Intrinsics.checkExpressionValueIsNotNull(aVarB, "Request.Builder()\n            .url(url)");
        a0 request = t.a(aVarB, finStoreConfig.getSdkKey(), finStoreConfig.getFingerprint(), finStoreConfig.getCryptType()).b(b0.a(v.a("application/json; charset=utf-8"), CommonKt.getGSon().toJson(shortLinkReq))).a();
        OkHttpUtil okHttpUtil = finContextV.getOkHttpUtil();
        Intrinsics.checkExpressionValueIsNotNull(request, "request");
        e eVarA = okHttpUtil.a(request);
        this.requests.add(eVarA);
        eVarA.a(new b(onFailure, finStoreConfig, onResponse));
    }

    public /* synthetic */ ShortLinkManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
