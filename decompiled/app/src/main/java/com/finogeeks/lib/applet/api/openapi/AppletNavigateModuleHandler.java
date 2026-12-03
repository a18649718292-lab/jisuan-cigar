package com.finogeeks.lib.applet.api.openapi;

import android.content.Intent;
import android.os.RemoteException;
import android.text.TextUtils;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.ipc.h;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.f1;
import com.google.android.gms.actions.SearchIntents;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.a2;
import java.util.Arrays;
import java.util.HashMap;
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
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u000eJ/\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"¨\u0006$"}, d2 = {"Lcom/finogeeks/lib/applet/api/openapi/AppletNavigateModuleHandler;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "closeMiniProgram", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lorg/json/JSONObject;", "param", "navigateBackMiniProgram", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "navigateToAppFromAppletManager", "", "qrCode", "navigateToAppletFromQrCode", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "navigateToMiniProgram", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/google/gson/Gson;", "gSon$delegate", "Lkotlin/Lazy;", "getGSon", "()Lcom/google/gson/Gson;", "gSon", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AppletNavigateModuleHandler {
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletNavigateModuleHandler.class), "gSon", "getGSon()Lcom/google/gson/Gson;"))};
    private final Lazy a;
    private final Host b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c$a */
    /* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c$b */
    /* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class b implements Runnable {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c$b$a */
        /* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
        static final class a extends Lambda implements Function1<h, Unit> {
            a() {
                super(1);
            }

            public final void a(h receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                try {
                    receiver.finishRunningApplet(AppletNavigateModuleHandler.this.b.getAppId());
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h hVar) {
                a(hVar);
                return Unit.INSTANCE;
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AppletNavigateModuleHandler.this.b.a("finishRunningApplet", new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c$c */
    /* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
    static final class c extends Lambda implements Function0<Gson> {
        public static final c b = new c();

        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Gson invoke() {
            return new Gson();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c$d */
    /* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
    static final class d extends Lambda implements Function1 {
        final /* synthetic */ Object c;
        final /* synthetic */ String d;
        final /* synthetic */ ICallback e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Object obj, String str, ICallback iCallback) {
            super(1);
            this.c = obj;
            this.d = str;
            this.e = iCallback;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(h receiver) {
            String string;
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                String appId = AppletNavigateModuleHandler.this.b.getAppId();
                Object obj = this.c;
                if (obj == null || (string = obj.toString()) == null) {
                    string = "{}";
                }
                receiver.a(appId, string, this.d);
                AppletNavigateModuleHandler.this.b.getC().setFromAppId(null);
                this.e.onSuccess(null);
                HostBase.a(AppletNavigateModuleHandler.this.b, false, 1, null);
            } catch (RemoteException e) {
                e.printStackTrace();
                CallbackHandlerKt.fail(this.e, "fail to navigate");
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c$e */
    /* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
    static final class e extends Lambda implements Function1 {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ ICallback e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, String str2, ICallback iCallback) {
            super(1);
            this.c = str;
            this.d = str2;
            this.e = iCallback;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                receiver.a(this.c, this.d, AppletNavigateModuleHandler.this.b.getM(), AppletNavigateModuleHandler.this.b.getN(), AppletNavigateModuleHandler.this.b.getC().isForceUpdate());
                this.e.onSuccess(null);
            } catch (RemoteException e) {
                e.printStackTrace();
                CallbackHandlerKt.fail(this.e, "fail to navigate");
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c$f */
    /* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
    static final class f extends Lambda implements Function1 {
        final /* synthetic */ String c;
        final /* synthetic */ ICallback d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, ICallback iCallback) {
            super(1);
            this.c = str;
            this.d = iCallback;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                receiver.a(this.c, AppletNavigateModuleHandler.this.b.getM(), AppletNavigateModuleHandler.this.b.getN());
                ICallback iCallback = this.d;
                if (iCallback != null) {
                    iCallback.onSuccess(null);
                }
            } catch (RemoteException e) {
                e.printStackTrace();
                ICallback iCallback2 = this.d;
                if (iCallback2 != null) {
                    CallbackHandlerKt.fail(iCallback2, "fail to navigate");
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c$g */
    /* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/ipc/IFinAppAidlServer;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class g extends Lambda implements Function1 {
        final /* synthetic */ String c;
        final /* synthetic */ FinAppInfo.StartParams d;
        final /* synthetic */ ICallback e;
        final /* synthetic */ String f;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c$g$a */
        /* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/api/openapi/AppletNavigateModuleHandler$navigateToMiniProgram$1$1", "Lcom/finogeeks/lib/applet/ipc/IApiCallback$Stub;", "onCancel", "", "onFailure", "code", "", "message", "", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a extends com.finogeeks.lib.applet.ipc.f.a {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
            static final class C0046a extends Lambda implements Function0<Unit> {
                final /* synthetic */ String c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0046a(String str) {
                    super(0);
                    this.c = str;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ICallback iCallback = g.this.e;
                    String str = this.c;
                    if (str == null) {
                        str = "";
                    }
                    CallbackHandlerKt.fail(iCallback, str);
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c$g$a$b */
            /* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
            static final class b extends Lambda implements Function0<Unit> {
                final /* synthetic */ String c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(String str) {
                    super(0);
                    this.c = str;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    JSONObject jSONObject;
                    ICallback iCallback = g.this.e;
                    try {
                        String str = this.c;
                        if (str == null) {
                            str = "";
                        }
                        jSONObject = new JSONObject(str);
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    iCallback.onSuccess(jSONObject);
                }
            }

            a() {
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void a(int i, String str) {
                f1.a(new C0046a(str));
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onCancel() {
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onSuccess(String result) {
                f1.a(new b(result));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c$g$b */
        /* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/api/openapi/AppletNavigateModuleHandler$navigateToMiniProgram$1$2", "Lcom/finogeeks/lib/applet/ipc/IApiCallback$Stub;", "onCancel", "", "onFailure", "code", "", "message", "", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class b extends com.finogeeks.lib.applet.ipc.f.a {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c$g$b$a */
            /* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
            static final class a extends Lambda implements Function0<Unit> {
                final /* synthetic */ String c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(String str) {
                    super(0);
                    this.c = str;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ICallback iCallback = g.this.e;
                    String str = this.c;
                    if (str == null) {
                        str = "";
                    }
                    CallbackHandlerKt.fail(iCallback, str);
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.c$g$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppletNavigateModuleHandler.kt */
            static final class C0047b extends Lambda implements Function0<Unit> {
                final /* synthetic */ String c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0047b(String str) {
                    super(0);
                    this.c = str;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    JSONObject jSONObject;
                    ICallback iCallback = g.this.e;
                    try {
                        String str = this.c;
                        if (str == null) {
                            str = "";
                        }
                        jSONObject = new JSONObject(str);
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    iCallback.onSuccess(jSONObject);
                }
            }

            b() {
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void a(int i, String str) {
                f1.a(new a(str));
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onCancel() {
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onSuccess(String result) {
                f1.a(new C0047b(result));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, FinAppInfo.StartParams startParams, ICallback iCallback, String str2) {
            super(1);
            this.c = str;
            this.d = startParams;
            this.e = iCallback;
            this.f = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                FinAppInfo c = AppletNavigateModuleHandler.this.b.getC();
                String apiServer = c.getFinStoreConfig().getApiServer();
                if (TextUtils.isEmpty(apiServer)) {
                    receiver.a(c.getRequestType(), this.c, AppletNavigateModuleHandler.this.a().toJson(this.d), c.getExtraData(), AppletNavigateModuleHandler.this.b.getM(), AppletNavigateModuleHandler.this.b.getN(), c.isForceUpdate(), new a());
                } else {
                    receiver.a(c.getRequestType(), apiServer, this.c, AppletNavigateModuleHandler.this.a().toJson(this.d), this.f, c.getExtraData(), AppletNavigateModuleHandler.this.b.getM(), AppletNavigateModuleHandler.this.b.getN(), c.isForceUpdate(), new b());
                }
                return null;
            } catch (RemoteException e) {
                e.printStackTrace();
                CallbackHandlerKt.fail(this.e, "fail to navigate");
                return null;
            }
        }
    }

    static {
        new a(null);
    }

    public AppletNavigateModuleHandler(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
        this.a = LazyKt.lazy(c.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Gson a() {
        Lazy lazy = this.a;
        KProperty kProperty = c[0];
        return (Gson) lazy.getValue();
    }

    public final void c(JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("invoke event:%s, param:%s", Arrays.copyOf(new Object[]{"navigateToMiniProgram", param}, 2));
        Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
        FLog.d$default("AppletNavigateModuleHandler", str, null, 4, null);
        if (q.a(param)) {
            CallbackHandlerKt.fail(callback, "param is null");
            return;
        }
        String appId = param.optString("appId");
        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
        if (appId.length() == 0) {
            CallbackHandlerKt.fail(callback, "invalid appId");
            return;
        }
        String appId2 = this.b.getAppId();
        if (Intrinsics.areEqual(appId, appId2)) {
            CallbackHandlerKt.fail(callback, "can not navigate to  myself");
            return;
        }
        String pathWithQuery = param.optString("path");
        if (Intrinsics.areEqual(pathWithQuery, "null")) {
            pathWithQuery = "";
        }
        HashMap map = new HashMap();
        Intrinsics.checkExpressionValueIsNotNull(pathWithQuery, "pathWithQuery");
        map.put("path", StringsKt.substringBefore(pathWithQuery, "?", pathWithQuery));
        String strSubstringAfter = StringsKt.substringAfter(pathWithQuery, "?", "");
        if (strSubstringAfter.length() > 0) {
            map.put(SearchIntents.EXTRA_QUERY, strSubstringAfter);
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("appId", new JsonPrimitive(appId2));
        Object objOpt = param.opt("extraData");
        if (objOpt != null) {
            jsonObject.add("extraData", (JsonElement) a().fromJson(objOpt.toString(), JsonElement.class));
        }
        this.b.a("navigateToApp", new g(appId, new FinAppInfo.StartParams((String) map.get("path"), (String) map.get(SearchIntents.EXTRA_QUERY), (String) null, jsonObject), callback, appId2));
    }

    public final void a(JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("invoke event:%s, param:%s", Arrays.copyOf(new Object[]{"navigateBackMiniProgram", param}, 2));
        Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
        FLog.d$default("AppletNavigateModuleHandler", str, null, 4, null);
        String fromAppId = this.b.getC().getFromAppId();
        if (fromAppId != null && !StringsKt.isBlank(fromAppId)) {
            this.b.a("navigateBackApp", new d(param.opt("extraData"), fromAppId, callback));
            return;
        }
        FLog.d$default("AppletNavigateModuleHandler", "navigateBackMiniProgram fromAppId is " + fromAppId, null, 4, null);
        CallbackHandlerKt.fail(callback, "not MiniProgram can navigate back");
    }

    public final void b(JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("invoke event:%s, param:%s", Arrays.copyOf(new Object[]{"navigateToMiniProgram", param}, 2));
        Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
        FLog.d$default("AppletNavigateModuleHandler", str, null, 4, null);
        if (q.a(param)) {
            CallbackHandlerKt.fail(callback, "param is null");
            return;
        }
        String appId = param.optString("appId");
        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
        if (appId.length() == 0) {
            CallbackHandlerKt.fail(callback, "invalid appId");
            return;
        }
        if (Intrinsics.areEqual(appId, this.b.getAppId())) {
            CallbackHandlerKt.fail(callback, "can not navigate to  myself");
            return;
        }
        String strOptString = param.optString("info");
        if (TextUtils.isEmpty(strOptString)) {
            CallbackHandlerKt.fail(callback, "info is null");
        } else {
            this.b.a("navigateToApp", new e(appId, strOptString, callback));
        }
    }

    public final void a(String qrCode, ICallback iCallback) {
        Intrinsics.checkParameterIsNotNull(qrCode, "qrCode");
        FLog.i$default("AppletNavigateModuleHandler", "invoke navigateToAppletFromQrCode, qrCode: " + qrCode, null, 4, null);
        this.b.a("navigateToAppByQrCode", new f(qrCode, iCallback));
    }

    public final void a(ICallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.e$default("AppletNavigateModuleHandler", "invoke mini-close", null, 4, null);
        if (this.b.isComponent()) {
            CallbackHandlerKt.fail(callback, a2.d);
            return;
        }
        HostBase.a(this.b, false, 1, null);
        f1.a().postDelayed(new b(), 500L);
        callback.onSuccess(null);
    }

    public final void a(int i, int i2, Intent intent, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (i2 != -1) {
            CallbackHandlerKt.cancelAsFail(callback);
        }
    }
}
