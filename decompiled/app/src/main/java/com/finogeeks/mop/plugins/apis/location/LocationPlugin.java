package com.finogeeks.mop.plugins.apis.location;

import android.content.Context;
import androidx.core.location.LocationCompat;
import com.finogeeks.lib.applet.api.AppletApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.sdk.location.CoordType;
import com.finogeeks.lib.applet.sdk.location.LocationCallback;
import com.finogeeks.lib.applet.sdk.location.model.Location;
import com.finogeeks.mop.plugins.modules.location.LocationHelper;
import com.huawei.hms.network.embedded.g4;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LocationPlugin.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0017¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/finogeeks/mop/plugins/apis/location/LocationPlugin;", "Lcom/finogeeks/lib/applet/api/AppletApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "appId", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onDestroy", "()V", "getLocation", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/mop/plugins/modules/location/LocationHelper;", "locationHelper", "Lcom/finogeeks/mop/plugins/modules/location/LocationHelper;", "Companion", "plugins_release"}, k = 1, mv = {1, 4, 0})
public final class LocationPlugin extends AppletApi {
    private LocationHelper a;
    private final Host b;

    /* JADX INFO: compiled from: LocationPlugin.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: LocationPlugin.kt */
    public static final class b implements LocationCallback {
        final /* synthetic */ ICallback a;
        final /* synthetic */ String b;

        b(ICallback iCallback, String str) {
            this.a = iCallback;
            this.b = str;
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onFailure(String str) {
            FLog.d$default("LocationPlugin", "getLocation failure: " + str, null, 4, null);
            if (str == null || str.length() == 0) {
                this.a.onFail();
            } else {
                this.a.onFail(CallbackHandlerKt.apiFail(this.b, str));
            }
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onLocationResult(Location location) throws JSONException {
            Intrinsics.checkParameterIsNotNull(location, "location");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", location.getCoordType());
            jSONObject.put("latitude", location.getLatitude());
            jSONObject.put("longitude", location.getLongitude());
            jSONObject.put("speed", location.getSpeed());
            jSONObject.put("accuracy", location.getAccuracy());
            jSONObject.put("altitude", location.getAltitude());
            jSONObject.put(LocationCompat.EXTRA_VERTICAL_ACCURACY, location.getVerticalAccuracy());
            jSONObject.put("horizontalAccuracy", location.getAccuracy());
            this.a.onSuccess(jSONObject);
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onStartLocation() {
        }
    }

    /* JADX INFO: compiled from: LocationPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "allow", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeBean b;
        final /* synthetic */ AppletScopeManager c;
        final /* synthetic */ String d;
        final /* synthetic */ JSONObject e;
        final /* synthetic */ ICallback f;

        /* JADX INFO: compiled from: LocationPlugin.kt */
        static final class a extends Lambda implements Function0<Unit> {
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
                c.this.c.authResultCallback(AppletScopeBean.SCOPE_USER_LOCATION, true);
                c cVar = c.this;
                LocationPlugin.this.a(cVar.d, cVar.e, cVar.f);
            }
        }

        /* JADX INFO: compiled from: LocationPlugin.kt */
        static final class b extends Lambda implements Function1<String[], Unit> {
            b() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                FLog.d$default("LocationPlugin", "定位失败，未授予定位权限!", null, 4, null);
                c.this.c.authResultCallback(AppletScopeBean.SCOPE_USER_LOCATION, false);
                c cVar = c.this;
                CallbackHandlerKt.unauthorized(cVar.f, cVar.d, it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.mop.plugins.apis.location.LocationPlugin$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LocationPlugin.kt */
        static final class C0225c extends Lambda implements Function0<Unit> {
            C0225c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FLog.d$default("LocationPlugin", "定位失败，SDK设置了禁止主动发起运行时权限申请!", null, 4, null);
                c.this.c.authResultCallback(AppletScopeBean.SCOPE_USER_LOCATION, false);
                c cVar = c.this;
                CallbackHandlerKt.disableAuthorized(cVar.f, cVar.d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(AppletScopeBean appletScopeBean, AppletScopeManager appletScopeManager, String str, JSONObject jSONObject, ICallback iCallback) {
            super(1);
            this.b = appletScopeBean;
            this.c = appletScopeManager;
            this.d = str;
            this.e = jSONObject;
            this.f = iCallback;
        }

        public final void a(boolean z) {
            if (z) {
                PermissionKt.askForPermissions(LocationPlugin.this.b.getL(), this.b.getDetailDesc(LocationPlugin.this.b), "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION").onGranted(new a()).onDenied(new b()).onDisallowByApplet((Function0<Unit>) new C0225c()).go();
            } else {
                this.c.authResultCallback(AppletScopeBean.SCOPE_USER_LOCATION, false);
                CallbackHandlerKt.authDeny(this.f, this.d);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationPlugin(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"getLocation"};
    }

    @Override // com.finogeeks.lib.applet.api.AppletApi
    public void invoke(String appId, String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("LocationPlugin", "invoke(event=" + event + ", params=" + param + g4.l, null, 4, null);
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        AppletScopeManager appletScopeManager = new AppletScopeManager(context, appId);
        ScopeRequest scopeRequest = new ScopeRequest();
        AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_USER_LOCATION);
        if (bean == null) {
            Intrinsics.throwNpe();
        }
        scopeRequest.addScope(bean);
        appletScopeManager.requestScope(this.b, scopeRequest, new c(bean, appletScopeManager, event, param, callback));
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        super.onDestroy();
        LocationHelper locationHelper = this.a;
        if (locationHelper != null) {
            locationHelper.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, JSONObject jSONObject, ICallback iCallback) {
        com.finogeeks.mop.plugins.c.a aVar = com.finogeeks.mop.plugins.c.a.a;
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        if (!aVar.a(context)) {
            iCallback.onFail(CallbackHandlerKt.apiFail(str, "ERROR_NETWORK"));
            return;
        }
        String strOptString = jSONObject.optString("type", "wgs84");
        String str2 = Intrinsics.areEqual(strOptString, "gcj02") ^ true ? "wgs84" : strOptString;
        Locale locale = Locale.getDefault();
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
        if (str2 != null) {
            String upperCase = str2.toUpperCase(locale);
            Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            CoordType coordTypeValueOf = CoordType.valueOf(upperCase);
            boolean zOptBoolean = jSONObject.optBoolean("isHighAccuracy");
            if (this.a == null) {
                this.a = new LocationHelper(this.b);
            }
            LocationHelper locationHelper = this.a;
            if (locationHelper == null) {
                Intrinsics.throwNpe();
            }
            locationHelper.a(zOptBoolean, coordTypeValueOf, new b(iCallback, str));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }
}
