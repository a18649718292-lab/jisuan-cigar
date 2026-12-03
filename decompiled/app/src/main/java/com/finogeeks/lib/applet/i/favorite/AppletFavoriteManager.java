package com.finogeeks.lib.applet.i.favorite;

import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.p008favorite.req.AppletFavoriteStateChangeReq;
import com.finogeeks.lib.applet.modules.p008favorite.resp.AppletFavoriteStateChangeResp;
import com.finogeeks.lib.applet.modules.p008favorite.resp.AppletFavoriteStateResp;
import com.finogeeks.lib.applet.modules.p008favorite.resp.FavoriteAppletListResp;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.umeng.analytics.pro.bt;
import java.util.Vector;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AppletFavoriteManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ-\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b\t\u0010\rJ%\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b\u000e\u0010\nJ%\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0014\u0010\u0015J`\u0010!\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162#\u0010\u001e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\b0\u00192\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/finogeeks/lib/applet/modules/favorite/AppletFavoriteManager;", "", "<init>", "()V", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "callback", "", "cancelFavorite", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "", "appId", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "favorite", "userId", "Lcom/finogeeks/lib/applet/modules/favorite/bean/AppletFavoriteBean;", "getCachedFavoriteBean", "(Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/modules/favorite/bean/AppletFavoriteBean;", "", "isFavorite", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean;", "", "pageNo", "pageSize", "Lkotlin/Function1;", "Lcom/finogeeks/lib/applet/modules/favorite/resp/FavoriteAppletListResp;", "Lkotlin/ParameterName;", "name", "resp", "onSuccess", "Lkotlin/Function0;", "onError", "requestFavoriteList", "(Lcom/finogeeks/lib/applet/main/host/Host;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "requestFavoriteState", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Ljava/util/Vector;", "favoriteStateList", "Ljava/util/Vector;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AppletFavoriteManager {
    private final Vector<com.finogeeks.lib.applet.i.favorite.b.a> a;
    public static final b c = new b(null);
    private static final Lazy b = LazyKt.lazy(a.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a$a */
    /* JADX INFO: compiled from: AppletFavoriteManager.kt */
    static final class a extends Lambda implements Function0<AppletFavoriteManager> {
        public static final a b = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletFavoriteManager invoke() {
            return new AppletFavoriteManager(null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a$b */
    /* JADX INFO: compiled from: AppletFavoriteManager.kt */
    public static final class b {
        static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(b.class), "instance", "getInstance()Lcom/finogeeks/lib/applet/modules/favorite/AppletFavoriteManager;"))};

        private b() {
        }

        public final AppletFavoriteManager a() {
            Lazy lazy = AppletFavoriteManager.b;
            b bVar = AppletFavoriteManager.c;
            KProperty kProperty = a[0];
            return (AppletFavoriteManager) lazy.getValue();
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a$c */
    /* JADX INFO: compiled from: RestUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¨\u0006\u000b¸\u0006\u0000"}, d2 = {"com/finogeeks/lib/applet/rest/RestUtilKt$enqueueSimple$1", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/retrofit2/Call;", bt.aG, "", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class c implements com.finogeeks.lib.applet.f.e.d<ApiResponse<AppletFavoriteStateChangeResp>> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ FinCallback d;
        final /* synthetic */ FinStoreConfig e;
        final /* synthetic */ AppletFavoriteStateChangeReq f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;
        final /* synthetic */ FinCallback i;
        final /* synthetic */ Host j;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a$c$a */
        /* JADX INFO: compiled from: RestUtil.kt */
        public static final class a implements com.finogeeks.lib.applet.f.e.d<ApiResponse<AppletFavoriteStateChangeResp>> {
            public a() {
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateChangeResp>> call, Throwable t) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(t, "t");
                FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                c.this.i.onError(-3, t.getLocalizedMessage());
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateChangeResp>> call, l<ApiResponse<AppletFavoriteStateChangeResp>> response) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (response.d()) {
                    if (response.a() == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.modules.favorite.resp.AppletFavoriteStateChangeResp>");
                    }
                    c cVar = c.this;
                    com.finogeeks.lib.applet.i.favorite.b.a aVar = new com.finogeeks.lib.applet.i.favorite.b.a(cVar.g, cVar.h, false);
                    c cVar2 = c.this;
                    com.finogeeks.lib.applet.i.favorite.b.a aVarB = AppletFavoriteManager.this.b(cVar2.g, cVar2.h);
                    if (aVarB != null) {
                        AppletFavoriteManager.this.a.remove(aVarB);
                    }
                    AppletFavoriteManager.this.a.add(aVar);
                    c.this.i.onSuccess(null);
                    return;
                }
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                Throwable th = new Throwable(errorMsg);
                if (apiErrorConvert == null) {
                    c.this.i.onError(-3, th.getLocalizedMessage());
                } else {
                    c cVar3 = c.this;
                    cVar3.i.onError(apiErrorConvert.getErrorLocalCode(cVar3.j.getL()), apiErrorConvert.getErrorMsg(c.this.j.getL()));
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a$c$b */
        /* JADX INFO: compiled from: RestUtil.kt */
        public static final class b implements com.finogeeks.lib.applet.f.e.d<ApiResponse<AppletFavoriteStateChangeResp>> {
            public b() {
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateChangeResp>> call, Throwable t) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(t, "t");
                FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                c.this.i.onError(-3, t.getLocalizedMessage());
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateChangeResp>> call, l<ApiResponse<AppletFavoriteStateChangeResp>> response) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (response.d()) {
                    if (response.a() == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.modules.favorite.resp.AppletFavoriteStateChangeResp>");
                    }
                    c cVar = c.this;
                    com.finogeeks.lib.applet.i.favorite.b.a aVar = new com.finogeeks.lib.applet.i.favorite.b.a(cVar.g, cVar.h, false);
                    c cVar2 = c.this;
                    com.finogeeks.lib.applet.i.favorite.b.a aVarB = AppletFavoriteManager.this.b(cVar2.g, cVar2.h);
                    if (aVarB != null) {
                        AppletFavoriteManager.this.a.remove(aVarB);
                    }
                    AppletFavoriteManager.this.a.add(aVar);
                    c.this.i.onSuccess(null);
                    return;
                }
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                Throwable th = new Throwable(errorMsg);
                if (apiErrorConvert == null) {
                    c.this.i.onError(-3, th.getLocalizedMessage());
                } else {
                    c cVar3 = c.this;
                    cVar3.i.onError(apiErrorConvert.getErrorLocalCode(cVar3.j.getL()), apiErrorConvert.getErrorMsg(c.this.j.getL()));
                }
            }
        }

        public c(String str, String str2, FinCallback finCallback, AppletFavoriteManager appletFavoriteManager, FinStoreConfig finStoreConfig, AppletFavoriteStateChangeReq appletFavoriteStateChangeReq, String str3, String str4, FinCallback finCallback2, Host host) {
            this.b = str;
            this.c = str2;
            this.d = finCallback;
            this.e = finStoreConfig;
            this.f = appletFavoriteStateChangeReq;
            this.g = str3;
            this.h = str4;
            this.i = finCallback2;
            this.j = host;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateChangeResp>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
            String json = CommonKt.getGSon().toJson(this.e);
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
            appletApiA.d(json, this.f).a(new b());
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateChangeResp>> call, l<ApiResponse<AppletFavoriteStateChangeResp>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (response.d()) {
                if (response.a() == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.modules.favorite.resp.AppletFavoriteStateChangeResp>");
                }
                com.finogeeks.lib.applet.i.favorite.b.a aVar = new com.finogeeks.lib.applet.i.favorite.b.a(this.b, this.c, false);
                com.finogeeks.lib.applet.i.favorite.b.a aVarB = AppletFavoriteManager.this.b(this.b, this.c);
                if (aVarB != null) {
                    AppletFavoriteManager.this.a.remove(aVarB);
                }
                AppletFavoriteManager.this.a.add(aVar);
                this.d.onSuccess(null);
                return;
            }
            FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
            ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
            String errorMsg = apiErrorConvert.getErrorMsg();
            if (StringsKt.isBlank(errorMsg)) {
                errorMsg = apiErrorConvert.getBodyError();
            }
            new Throwable(errorMsg);
            AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
            String json = CommonKt.getGSon().toJson(this.e);
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
            appletApiA.d(json, this.f).a(new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a$d */
    /* JADX INFO: compiled from: RestUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¨\u0006\u000b¸\u0006\u0000"}, d2 = {"com/finogeeks/lib/applet/rest/RestUtilKt$enqueueSimple$1", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/retrofit2/Call;", bt.aG, "", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class d implements com.finogeeks.lib.applet.f.e.d<ApiResponse<AppletFavoriteStateChangeResp>> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ FinCallback d;
        final /* synthetic */ FinStoreConfig e;
        final /* synthetic */ AppletFavoriteStateChangeReq f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;
        final /* synthetic */ FinCallback i;
        final /* synthetic */ Host j;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a$d$a */
        /* JADX INFO: compiled from: RestUtil.kt */
        public static final class a implements com.finogeeks.lib.applet.f.e.d<ApiResponse<AppletFavoriteStateChangeResp>> {
            public a() {
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateChangeResp>> call, Throwable t) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(t, "t");
                FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                d.this.i.onError(-3, t.getLocalizedMessage());
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateChangeResp>> call, l<ApiResponse<AppletFavoriteStateChangeResp>> response) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (response.d()) {
                    if (response.a() == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.modules.favorite.resp.AppletFavoriteStateChangeResp>");
                    }
                    d dVar = d.this;
                    com.finogeeks.lib.applet.i.favorite.b.a aVar = new com.finogeeks.lib.applet.i.favorite.b.a(dVar.g, dVar.h, true);
                    d dVar2 = d.this;
                    com.finogeeks.lib.applet.i.favorite.b.a aVarB = AppletFavoriteManager.this.b(dVar2.g, dVar2.h);
                    if (aVarB != null) {
                        AppletFavoriteManager.this.a.remove(aVarB);
                    }
                    AppletFavoriteManager.this.a.add(aVar);
                    d.this.i.onSuccess(null);
                    return;
                }
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                Throwable th = new Throwable(errorMsg);
                if (apiErrorConvert == null) {
                    d.this.i.onError(-3, th.getLocalizedMessage());
                } else {
                    d dVar3 = d.this;
                    dVar3.i.onError(apiErrorConvert.getErrorLocalCode(dVar3.j.getL()), apiErrorConvert.getErrorMsg(d.this.j.getL()));
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a$d$b */
        /* JADX INFO: compiled from: RestUtil.kt */
        public static final class b implements com.finogeeks.lib.applet.f.e.d<ApiResponse<AppletFavoriteStateChangeResp>> {
            public b() {
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateChangeResp>> call, Throwable t) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(t, "t");
                FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                d.this.i.onError(-3, t.getLocalizedMessage());
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateChangeResp>> call, l<ApiResponse<AppletFavoriteStateChangeResp>> response) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (response.d()) {
                    if (response.a() == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.modules.favorite.resp.AppletFavoriteStateChangeResp>");
                    }
                    d dVar = d.this;
                    com.finogeeks.lib.applet.i.favorite.b.a aVar = new com.finogeeks.lib.applet.i.favorite.b.a(dVar.g, dVar.h, true);
                    d dVar2 = d.this;
                    com.finogeeks.lib.applet.i.favorite.b.a aVarB = AppletFavoriteManager.this.b(dVar2.g, dVar2.h);
                    if (aVarB != null) {
                        AppletFavoriteManager.this.a.remove(aVarB);
                    }
                    AppletFavoriteManager.this.a.add(aVar);
                    d.this.i.onSuccess(null);
                    return;
                }
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                Throwable th = new Throwable(errorMsg);
                if (apiErrorConvert == null) {
                    d.this.i.onError(-3, th.getLocalizedMessage());
                } else {
                    d dVar3 = d.this;
                    dVar3.i.onError(apiErrorConvert.getErrorLocalCode(dVar3.j.getL()), apiErrorConvert.getErrorMsg(d.this.j.getL()));
                }
            }
        }

        public d(String str, String str2, FinCallback finCallback, AppletFavoriteManager appletFavoriteManager, FinStoreConfig finStoreConfig, AppletFavoriteStateChangeReq appletFavoriteStateChangeReq, String str3, String str4, FinCallback finCallback2, Host host) {
            this.b = str;
            this.c = str2;
            this.d = finCallback;
            this.e = finStoreConfig;
            this.f = appletFavoriteStateChangeReq;
            this.g = str3;
            this.h = str4;
            this.i = finCallback2;
            this.j = host;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateChangeResp>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
            String json = CommonKt.getGSon().toJson(this.e);
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
            appletApiA.c(json, this.f).a(new b());
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateChangeResp>> call, l<ApiResponse<AppletFavoriteStateChangeResp>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (response.d()) {
                if (response.a() == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.modules.favorite.resp.AppletFavoriteStateChangeResp>");
                }
                com.finogeeks.lib.applet.i.favorite.b.a aVar = new com.finogeeks.lib.applet.i.favorite.b.a(this.b, this.c, true);
                com.finogeeks.lib.applet.i.favorite.b.a aVarB = AppletFavoriteManager.this.b(this.b, this.c);
                if (aVarB != null) {
                    AppletFavoriteManager.this.a.remove(aVarB);
                }
                AppletFavoriteManager.this.a.add(aVar);
                this.d.onSuccess(null);
                return;
            }
            FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
            ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
            String errorMsg = apiErrorConvert.getErrorMsg();
            if (StringsKt.isBlank(errorMsg)) {
                errorMsg = apiErrorConvert.getBodyError();
            }
            new Throwable(errorMsg);
            AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
            String json = CommonKt.getGSon().toJson(this.e);
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
            appletApiA.c(json, this.f).a(new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a$e */
    /* JADX INFO: compiled from: RestUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¨\u0006\u000b¸\u0006\u0000"}, d2 = {"com/finogeeks/lib/applet/rest/RestUtilKt$enqueueSimple$1", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/retrofit2/Call;", bt.aG, "", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class e implements com.finogeeks.lib.applet.f.e.d<ApiResponse<FavoriteAppletListResp>> {
        final /* synthetic */ Function1 a;
        final /* synthetic */ FinStoreConfig b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ Integer e;
        final /* synthetic */ Integer f;
        final /* synthetic */ Function1 g;
        final /* synthetic */ Function0 h;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a$e$a */
        /* JADX INFO: compiled from: RestUtil.kt */
        public static final class a implements com.finogeeks.lib.applet.f.e.d<ApiResponse<FavoriteAppletListResp>> {
            public a() {
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<FavoriteAppletListResp>> call, Throwable t) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(t, "t");
                FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                t.getLocalizedMessage();
                e.this.h.invoke();
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<FavoriteAppletListResp>> call, l<ApiResponse<FavoriteAppletListResp>> response) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (response.d()) {
                    ApiResponse<FavoriteAppletListResp> apiResponseA = response.a();
                    if (apiResponseA == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.modules.favorite.resp.FavoriteAppletListResp>");
                    }
                    e.this.g.invoke(apiResponseA.getData());
                    return;
                }
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                new Throwable(errorMsg).getLocalizedMessage();
                e.this.h.invoke();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a$e$b */
        /* JADX INFO: compiled from: RestUtil.kt */
        public static final class b implements com.finogeeks.lib.applet.f.e.d<ApiResponse<FavoriteAppletListResp>> {
            public b() {
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<FavoriteAppletListResp>> call, Throwable t) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(t, "t");
                FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                t.getLocalizedMessage();
                e.this.h.invoke();
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<FavoriteAppletListResp>> call, l<ApiResponse<FavoriteAppletListResp>> response) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (response.d()) {
                    ApiResponse<FavoriteAppletListResp> apiResponseA = response.a();
                    if (apiResponseA == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.modules.favorite.resp.FavoriteAppletListResp>");
                    }
                    e.this.g.invoke(apiResponseA.getData());
                    return;
                }
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                new Throwable(errorMsg).getLocalizedMessage();
                e.this.h.invoke();
            }
        }

        public e(Function1 function1, FinStoreConfig finStoreConfig, String str, String str2, Integer num, Integer num2, Function1 function2, Function0 function0) {
            this.a = function1;
            this.b = finStoreConfig;
            this.c = str;
            this.d = str2;
            this.e = num;
            this.f = num2;
            this.g = function2;
            this.h = function0;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<FavoriteAppletListResp>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
            String json = CommonKt.getGSon().toJson(this.b);
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
            appletApiA.a(json, this.c, this.d, this.e, this.f).a(new b());
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<FavoriteAppletListResp>> call, l<ApiResponse<FavoriteAppletListResp>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (response.d()) {
                ApiResponse<FavoriteAppletListResp> apiResponseA = response.a();
                if (apiResponseA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.modules.favorite.resp.FavoriteAppletListResp>");
                }
                this.a.invoke(apiResponseA.getData());
                return;
            }
            FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
            ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
            String errorMsg = apiErrorConvert.getErrorMsg();
            if (StringsKt.isBlank(errorMsg)) {
                errorMsg = apiErrorConvert.getBodyError();
            }
            new Throwable(errorMsg);
            AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
            String json = CommonKt.getGSon().toJson(this.b);
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
            appletApiA.a(json, this.c, this.d, this.e, this.f).a(new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a$f */
    /* JADX INFO: compiled from: RestUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¨\u0006\u000b¸\u0006\u0000"}, d2 = {"com/finogeeks/lib/applet/rest/RestUtilKt$enqueueSimple$1", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/retrofit2/Call;", bt.aG, "", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class f implements com.finogeeks.lib.applet.f.e.d<ApiResponse<AppletFavoriteStateResp>> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ FinStoreConfig d;
        final /* synthetic */ String e;
        final /* synthetic */ Ref.ObjectRef f;
        final /* synthetic */ Ref.ObjectRef g;
        final /* synthetic */ String h;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a$f$a */
        /* JADX INFO: compiled from: RestUtil.kt */
        public static final class a implements com.finogeeks.lib.applet.f.e.d<ApiResponse<AppletFavoriteStateResp>> {
            public a() {
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateResp>> call, Throwable t) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(t, "t");
                FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                t.getLocalizedMessage();
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateResp>> call, l<ApiResponse<AppletFavoriteStateResp>> response) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (!response.d()) {
                    FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                    ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                    String errorMsg = apiErrorConvert.getErrorMsg();
                    if (StringsKt.isBlank(errorMsg)) {
                        errorMsg = apiErrorConvert.getBodyError();
                    }
                    new Throwable(errorMsg).getLocalizedMessage();
                    return;
                }
                ApiResponse<AppletFavoriteStateResp> apiResponseA = response.a();
                if (apiResponseA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.modules.favorite.resp.AppletFavoriteStateResp>");
                }
                AppletFavoriteStateResp data = apiResponseA.getData();
                if (data != null) {
                    boolean zIsFavorite = data.isFavorite();
                    f fVar = f.this;
                    com.finogeeks.lib.applet.i.favorite.b.a aVar = new com.finogeeks.lib.applet.i.favorite.b.a(fVar.h, fVar.e, zIsFavorite);
                    f fVar2 = f.this;
                    com.finogeeks.lib.applet.i.favorite.b.a aVarB = AppletFavoriteManager.this.b(fVar2.h, fVar2.e);
                    if (aVarB != null) {
                        AppletFavoriteManager.this.a.remove(aVarB);
                    }
                    AppletFavoriteManager.this.a.add(aVar);
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.d.a$f$b */
        /* JADX INFO: compiled from: RestUtil.kt */
        public static final class b implements com.finogeeks.lib.applet.f.e.d<ApiResponse<AppletFavoriteStateResp>> {
            public b() {
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateResp>> call, Throwable t) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(t, "t");
                FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                t.getLocalizedMessage();
            }

            @Override // com.finogeeks.lib.applet.f.e.d
            public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateResp>> call, l<ApiResponse<AppletFavoriteStateResp>> response) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                if (!response.d()) {
                    FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                    ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                    String errorMsg = apiErrorConvert.getErrorMsg();
                    if (StringsKt.isBlank(errorMsg)) {
                        errorMsg = apiErrorConvert.getBodyError();
                    }
                    new Throwable(errorMsg).getLocalizedMessage();
                    return;
                }
                ApiResponse<AppletFavoriteStateResp> apiResponseA = response.a();
                if (apiResponseA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.modules.favorite.resp.AppletFavoriteStateResp>");
                }
                AppletFavoriteStateResp data = apiResponseA.getData();
                if (data != null) {
                    boolean zIsFavorite = data.isFavorite();
                    f fVar = f.this;
                    com.finogeeks.lib.applet.i.favorite.b.a aVar = new com.finogeeks.lib.applet.i.favorite.b.a(fVar.h, fVar.e, zIsFavorite);
                    f fVar2 = f.this;
                    com.finogeeks.lib.applet.i.favorite.b.a aVarB = AppletFavoriteManager.this.b(fVar2.h, fVar2.e);
                    if (aVarB != null) {
                        AppletFavoriteManager.this.a.remove(aVarB);
                    }
                    AppletFavoriteManager.this.a.add(aVar);
                }
            }
        }

        public f(String str, String str2, AppletFavoriteManager appletFavoriteManager, FinStoreConfig finStoreConfig, String str3, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, String str4) {
            this.b = str;
            this.c = str2;
            this.d = finStoreConfig;
            this.e = str3;
            this.f = objectRef;
            this.g = objectRef2;
            this.h = str4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateResp>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
            String json = CommonKt.getGSon().toJson(this.d);
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
            appletApiA.a(json, this.e, (String) this.f.element, (String) this.g.element).a(new b());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<AppletFavoriteStateResp>> call, l<ApiResponse<AppletFavoriteStateResp>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (response.d()) {
                ApiResponse<AppletFavoriteStateResp> apiResponseA = response.a();
                if (apiResponseA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.modules.favorite.resp.AppletFavoriteStateResp>");
                }
                AppletFavoriteStateResp data = apiResponseA.getData();
                if (data != null) {
                    com.finogeeks.lib.applet.i.favorite.b.a aVar = new com.finogeeks.lib.applet.i.favorite.b.a(this.b, this.c, data.isFavorite());
                    com.finogeeks.lib.applet.i.favorite.b.a aVarB = AppletFavoriteManager.this.b(this.b, this.c);
                    if (aVarB != null) {
                        AppletFavoriteManager.this.a.remove(aVarB);
                    }
                    AppletFavoriteManager.this.a.add(aVar);
                    return;
                }
                return;
            }
            FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
            ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
            String errorMsg = apiErrorConvert.getErrorMsg();
            if (StringsKt.isBlank(errorMsg)) {
                errorMsg = apiErrorConvert.getBodyError();
            }
            new Throwable(errorMsg);
            AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
            String json = CommonKt.getGSon().toJson(this.d);
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
            appletApiA.a(json, this.e, (String) this.f.element, (String) this.g.element).a(new a());
        }
    }

    private AppletFavoriteManager() {
        this.a = new Vector<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.finogeeks.lib.applet.i.favorite.b.a b(String str, String str2) {
        Object obj = null;
        if (str == null || str2 == null) {
            return null;
        }
        for (Object obj2 : this.a) {
            com.finogeeks.lib.applet.i.favorite.b.a aVar = (com.finogeeks.lib.applet.i.favorite.b.a) obj2;
            if (Intrinsics.areEqual(aVar.c(), str) && Intrinsics.areEqual(aVar.a(), str2)) {
                obj = obj2;
                break;
            }
        }
        return (com.finogeeks.lib.applet.i.favorite.b.a) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v2 */
    public final void a(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        FinAppInfo c2 = host.getC();
        FinStoreConfig finStoreConfig = c2.getFinStoreConfig();
        if (finStoreConfig.isOffline() || (!Intrinsics.areEqual(c2.getAppType(), "release"))) {
            return;
        }
        FinAppConfig finAppConfig = host.getFinAppConfig();
        FinAppConfig.UIConfig uiConfig = finAppConfig.getUiConfig();
        Intrinsics.checkExpressionValueIsNotNull(uiConfig, "finAppConfig.uiConfig");
        if (uiConfig.isHideFavoriteMenu() && (true ^ Intrinsics.areEqual((Object) finAppConfig.getFetchFavoriteStatusWhenHideFavoriteMenu(), (Object) true))) {
            return;
        }
        String userId = finAppConfig.getUserId();
        String str = userId != null ? userId : "";
        String appId = host.getAppId();
        if (str.length() == 0 || appId.length() == 0) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = str;
        if (finStoreConfig.getEncryptUserId()) {
            ?? EncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM(str);
            Intrinsics.checkExpressionValueIsNotNull(EncodeContentBySM, "FinClipSDKCoreUtil.getFi…ontentBySM(currentUserId)");
            objectRef.element = EncodeContentBySM;
            objectRef2.element = "";
        }
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json = CommonKt.getGSon().toJson(finStoreConfig);
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
        AppletApi.a.b(appletApiA, json, appId, (String) objectRef2.element, (String) objectRef.element, 0L, null, null, 112, null).a(new f(str, appId, this, finStoreConfig, appId, objectRef2, objectRef, str));
    }

    public /* synthetic */ AppletFavoriteManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final Boolean a(String str, String str2) {
        com.finogeeks.lib.applet.i.favorite.b.a aVarB = b(str, str2);
        if (aVarB != null) {
            return Boolean.valueOf(aVarB.b());
        }
        return null;
    }

    public final void a(Host host, FinCallback<Object> callback) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        a(host.getAppId(), host, callback);
    }

    public final void a(String appId, Host host, FinCallback<Object> callback) {
        String strEncodeContentBySM;
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppInfo c2 = host.getC();
        if (!c2.getFinStoreConfig().isOffline() && !(!Intrinsics.areEqual(c2.getAppType(), "release"))) {
            String userId = host.getFinAppConfig().getUserId();
            String str = "";
            String str2 = userId != null ? userId : "";
            if (str2.length() == 0) {
                callback.onError(-2, "User id must not be empty!");
                return;
            }
            FinStoreConfig finStoreConfig = c2.getFinStoreConfig();
            if (finStoreConfig.getEncryptUserId()) {
                strEncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM(str2);
                Intrinsics.checkExpressionValueIsNotNull(strEncodeContentBySM, "FinClipSDKCoreUtil.getFi…ontentBySM(currentUserId)");
            } else {
                strEncodeContentBySM = "";
                str = str2;
            }
            AppletFavoriteStateChangeReq appletFavoriteStateChangeReq = new AppletFavoriteStateChangeReq(appId, str, strEncodeContentBySM);
            AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
            String json = CommonKt.getGSon().toJson(finStoreConfig);
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
            appletFavoriteStateChangeReq.generateSign(finStoreConfig.getSdkSecret(), finStoreConfig.getCryptType());
            appletApiA.b(json, appletFavoriteStateChangeReq).a(new c(str2, appId, callback, this, finStoreConfig, appletFavoriteStateChangeReq, str2, appId, callback, host));
            return;
        }
        callback.onError(-1, "Applet not release type!");
    }

    public final void a(Host host, Integer num, Integer num2, Function1<? super FavoriteAppletListResp, Unit> onSuccess, Function0<Unit> onError) {
        String str;
        String str2;
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(onSuccess, "onSuccess");
        Intrinsics.checkParameterIsNotNull(onError, "onError");
        String userId = host.getFinAppConfig().getUserId();
        if (userId == null) {
            userId = "";
        }
        if (userId.length() == 0) {
            onError.invoke();
            return;
        }
        FinStoreConfig finStoreConfig = host.getC().getFinStoreConfig();
        if (finStoreConfig.getEncryptUserId()) {
            String strEncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM(userId);
            Intrinsics.checkExpressionValueIsNotNull(strEncodeContentBySM, "FinClipSDKCoreUtil.getFi…ontentBySM(currentUserId)");
            str2 = strEncodeContentBySM;
            str = "";
        } else {
            str = userId;
            str2 = "";
        }
        int iIntValue = num != null ? num.intValue() : 1;
        int iIntValue2 = num2 != null ? num2.intValue() : 10;
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json = CommonKt.getGSon().toJson(finStoreConfig);
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
        AppletApi.a.a(appletApiA, json, str, str2, iIntValue, iIntValue2, 0L, (String) null, (String) null, 224, (Object) null).a(new e(onSuccess, finStoreConfig, str, str2, num, num2, onSuccess, onError));
    }

    public final void b(Host host, FinCallback<Object> callback) {
        String strEncodeContentBySM;
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FinAppInfo c2 = host.getC();
        if (!c2.getFinStoreConfig().isOffline() && !(!Intrinsics.areEqual(c2.getAppType(), "release"))) {
            String userId = host.getFinAppConfig().getUserId();
            String str = "";
            String str2 = userId != null ? userId : "";
            if (str2.length() == 0) {
                callback.onError(-2, "User id must not be empty!");
                return;
            }
            FinStoreConfig finStoreConfig = c2.getFinStoreConfig();
            if (finStoreConfig.getEncryptUserId()) {
                strEncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM(str2);
                Intrinsics.checkExpressionValueIsNotNull(strEncodeContentBySM, "FinClipSDKCoreUtil.getFi…ontentBySM(currentUserId)");
            } else {
                strEncodeContentBySM = "";
                str = str2;
            }
            String appId = host.getAppId();
            AppletFavoriteStateChangeReq appletFavoriteStateChangeReq = new AppletFavoriteStateChangeReq(appId, str, strEncodeContentBySM);
            AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
            String json = CommonKt.getGSon().toJson(finStoreConfig);
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
            appletFavoriteStateChangeReq.generateSign(finStoreConfig.getSdkSecret(), finStoreConfig.getCryptType());
            appletApiA.a(json, appletFavoriteStateChangeReq).a(new d(str2, appId, callback, this, finStoreConfig, appletFavoriteStateChangeReq, str2, appId, callback, host));
            return;
        }
        callback.onError(-1, "Applet not release type!");
    }
}
