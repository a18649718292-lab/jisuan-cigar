package com.finogeeks.lib.applet.api.openapi;

import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.i.favorite.AppletFavoriteManager;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.p008favorite.resp.FavoriteAppletListResp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FavoriteAppletModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/api/openapi/FavoriteAppletModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "favoriteAppletDelete", "getUserFavoriteAppletList", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FavoriteAppletModule extends BaseApi {
    private final Host a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.e$a */
    /* JADX INFO: compiled from: FavoriteAppletModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.e$b */
    /* JADX INFO: compiled from: FavoriteAppletModule.kt */
    public static final class b extends FinSimpleCallback<Object> {
        final /* synthetic */ ICallback a;
        final /* synthetic */ String b;

        b(ICallback iCallback, String str) {
            this.a = iCallback;
            this.b = str;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            this.a.onFail(CallbackHandlerKt.apiFail(this.b));
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(Object obj) {
            this.a.onSuccess(CallbackHandlerKt.apiOk(this.b));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.e$c */
    /* JADX INFO: compiled from: FavoriteAppletModule.kt */
    static final class c extends Lambda implements Function1<FavoriteAppletListResp, Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ICallback iCallback, String str) {
            super(1);
            this.b = iCallback;
            this.c = str;
        }

        public final void a(FavoriteAppletListResp favoriteAppletListResp) throws JSONException {
            if (favoriteAppletListResp == null) {
                this.b.onFail(CallbackHandlerKt.apiFail(this.c));
                return;
            }
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(this.c);
            jSONObjectApiOk.put("data", new JSONObject(CommonKt.getGSon().toJson(favoriteAppletListResp)));
            this.b.onSuccess(jSONObjectApiOk);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FavoriteAppletListResp favoriteAppletListResp) throws JSONException {
            a(favoriteAppletListResp);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.v.e$d */
    /* JADX INFO: compiled from: FavoriteAppletModule.kt */
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ICallback iCallback, String str) {
            super(0);
            this.b = iCallback;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.b.onFail(CallbackHandlerKt.apiFail(this.c));
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteAppletModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host;
    }

    private final void a(String str, JSONObject jSONObject, ICallback iCallback) {
        String appId = jSONObject.optString("appId");
        AppletFavoriteManager appletFavoriteManagerA = AppletFavoriteManager.c.a();
        Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
        appletFavoriteManagerA.a(appId, this.a, new b(iCallback, str));
    }

    private final void b(String str, JSONObject jSONObject, ICallback iCallback) {
        AppletFavoriteManager.c.a().a(this.a, jSONObject.has("pageNo") ? Integer.valueOf(jSONObject.optInt("pageNo")) : null, jSONObject.has("pageSize") ? Integer.valueOf(jSONObject.optInt("pageSize")) : null, new c(iCallback, str), new d(iCallback, str));
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"favoriteAppletGetList", "favoriteAppletDelete"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        int iHashCode = event.hashCode();
        if (iHashCode == -2144157087) {
            if (event.equals("favoriteAppletDelete")) {
                a(event, param, callback);
            }
        } else if (iHashCode == 624784158 && event.equals("favoriteAppletGetList")) {
            b(event, param, callback);
        }
    }
}
