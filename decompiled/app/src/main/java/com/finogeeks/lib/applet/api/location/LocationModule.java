package com.finogeeks.lib.applet.api.location;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.location.LocationCompat;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.api.AppletApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.sdk.location.CoordType;
import com.finogeeks.lib.applet.sdk.location.LocationCallback;
import com.finogeeks.lib.applet.sdk.location.model.Location;
import com.finogeeks.lib.applet.utils.f1;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.q2;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: LocationModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u007f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n*\u0001?\u0018\u00002\u00020\u0001:\u0001KB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J#\u0010\u0019\u001a\u00020\u00102\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b#\u0010$J=\u0010(\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u001bH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u001bH\u0002¢\u0006\u0004\b-\u0010,J\u0019\u0010.\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R!\u00108\u001a\b\u0012\u0004\u0012\u000205048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001b\u0010H\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u00107\u001a\u0004\bF\u0010GR\u0016\u0010I\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lcom/finogeeks/lib/applet/api/location/LocationModule;", "Lcom/finogeeks/lib/applet/api/AppletApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "appId", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "onCreate", "()V", "onDestroy", "Lkotlin/Function1;", "", "allow", "checkLocationBackgroundCount", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/finogeeks/lib/applet/sdk/location/CoordType;", "getCoordType", "(Lorg/json/JSONObject;)Lcom/finogeeks/lib/applet/sdk/location/CoordType;", "Lcom/finogeeks/lib/applet/sdk/location/model/Location;", "location", "onLocationChange", "(Lcom/finogeeks/lib/applet/sdk/location/model/Location;)V", com.umeng.analytics.pro.f.U, "onLocationChangeError", "(Ljava/lang/String;)V", "locationBackground", "Lkotlin/Function0;", com.umeng.ccg.a.z, "runWithLocationScopeAndPermission", "(Ljava/lang/String;Ljava/lang/String;ZLcom/finogeeks/lib/applet/interfaces/ICallback;Lkotlin/jvm/functions/Function0;)V", "coordType", "startLocationUpdate", "(Lcom/finogeeks/lib/applet/sdk/location/CoordType;)V", "startLocationUpdateBackground", "stopLocationUpdate", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "Lcom/finogeeks/lib/applet/main/host/Host;", "", "", "isLocationBackgroundTimesList$delegate", "Lkotlin/Lazy;", "isLocationBackgroundTimesList", "()Ljava/util/List;", "locationClientFrom", "Ljava/lang/String;", "Lcom/finogeeks/lib/applet/api/location/LocationManager;", "locationManager", "Lcom/finogeeks/lib/applet/api/location/LocationManager;", "com/finogeeks/lib/applet/api/location/LocationModule$receiver$1", "receiver", "Lcom/finogeeks/lib/applet/api/location/LocationModule$receiver$1;", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "scopeManager", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "sender$delegate", "getSender", "()Ljava/lang/String;", "sender", "startLocationBackgroundTimes", "I", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class LocationModule extends AppletApi {
    static final /* synthetic */ KProperty[] j = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LocationModule.class), "isLocationBackgroundTimesList", "isLocationBackgroundTimesList()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LocationModule.class), "sender", "getSender()Ljava/lang/String;"))};
    private final FragmentActivity a;
    private final g b;
    private String c;
    private LocationManager d;
    private AppletScopeManager e;
    private int f;
    private final Lazy g;
    private final Lazy h;
    private final Host i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$a */
    /* JADX INFO: compiled from: LocationModule.kt */
    public static final class a extends LifecycleObserverAdapter {
        a() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onStart() {
            if (LocationModule.this.d != null) {
                LocationModule.d(LocationModule.this).b(LocationModule.this.a);
            }
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onStop() {
            if (LocationModule.this.d != null) {
                LocationModule.d(LocationModule.this).c(LocationModule.this.a);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$b */
    /* JADX INFO: compiled from: LocationModule.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$c */
    /* JADX INFO: compiled from: LocationModule.kt */
    static final class c implements Runnable {
        final /* synthetic */ int c;
        final /* synthetic */ Function1 d;

        c(int i, Function1 function1) {
            this.c = i;
            this.d = function1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean zContains = LocationModule.this.c().contains(Integer.valueOf(this.c));
            LocationModule.this.c().remove(Integer.valueOf(this.c));
            this.d.invoke(Boolean.valueOf(!zContains));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$d */
    /* JADX INFO: compiled from: LocationModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback c;
        final /* synthetic */ JSONObject d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$d$a */
        /* JADX INFO: compiled from: LocationModule.kt */
        public static final class a implements AppletScopeManager.AppletScopeListener {
            a() {
            }

            @Override // com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager.AppletScopeListener
            public void onScopeChanged(AppletScopeBean scopeBean) {
                Intrinsics.checkParameterIsNotNull(scopeBean, "scopeBean");
                if ((!Intrinsics.areEqual(scopeBean.getScope(), AppletScopeBean.SCOPE_USER_LOCATION)) || scopeBean.getStatus() == AppletScopeBean.Status.ALLOW) {
                    return;
                }
                LocationModule.this.a((ICallback) null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ICallback iCallback, JSONObject jSONObject) {
            super(0);
            this.c = iCallback;
            this.d = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
            this.c.onSuccess(null);
            LocationModule locationModule = LocationModule.this;
            locationModule.a(locationModule.a(this.d));
            AppletScopeManager appletScopeManager = LocationModule.this.e;
            if (appletScopeManager != null) {
                appletScopeManager.registerScopeChange(new a());
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$e */
    /* JADX INFO: compiled from: LocationModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback c;
        final /* synthetic */ JSONObject d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$e$a */
        /* JADX INFO: compiled from: LocationModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "allow", "", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LocationModule.kt */
            public static final class C0035a implements AppletScopeManager.AppletScopeListener {
                C0035a() {
                }

                @Override // com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager.AppletScopeListener
                public void onScopeChanged(AppletScopeBean scopeBean) {
                    Intrinsics.checkParameterIsNotNull(scopeBean, "scopeBean");
                    if ((!Intrinsics.areEqual(scopeBean.getScope(), AppletScopeBean.SCOPE_USER_LOCATION_BACKGROUND)) || scopeBean.getStatus() == AppletScopeBean.Status.ALLOW) {
                        return;
                    }
                    LocationModule.this.a((ICallback) null);
                }
            }

            a() {
                super(1);
            }

            public final void a(boolean z) {
                if (!z) {
                    CallbackHandlerKt.fail(e.this.c, "reach max concurrent background count");
                    return;
                }
                e.this.c.onSuccess(null);
                e eVar = e.this;
                LocationModule locationModule = LocationModule.this;
                locationModule.b(locationModule.a(eVar.d));
                AppletScopeManager appletScopeManager = LocationModule.this.e;
                if (appletScopeManager != null) {
                    appletScopeManager.registerScopeChange(new C0035a());
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                a(bool.booleanValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ICallback iCallback, JSONObject jSONObject) {
            super(0);
            this.c = iCallback;
            this.d = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LocationModule.this.a(new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$f */
    /* JADX INFO: compiled from: LocationModule.kt */
    static final class f extends Lambda implements Function0<List<Integer>> {
        public static final f b = new f();

        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<Integer> invoke() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$g */
    /* JADX INFO: compiled from: LocationModule.kt */
    public static final class g extends BroadcastReceiver {
        g() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(intent, "intent");
            String stringExtra = intent.getStringExtra("sender");
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            int iHashCode = action.hashCode();
            if (iHashCode != -1844173548) {
                if (iHashCode == 1751151440 && action.equals("LocationModule.IS_LOCATION_BACKGROUND") && Intrinsics.areEqual(stringExtra, LocationModule.this.b())) {
                    LocationModule.this.c().add(Integer.valueOf(intent.getIntExtra("times", 0)));
                    return;
                }
                return;
            }
            if (action.equals("LocationModule.CHECK_LOCATION_BACKGROUND") && (!Intrinsics.areEqual(stringExtra, LocationModule.this.b())) && LocationModule.d(LocationModule.this).getC()) {
                int intExtra = intent.getIntExtra("times", 0);
                Intent intent2 = new Intent("LocationModule.IS_LOCATION_BACKGROUND");
                intent2.putExtra("sender", stringExtra);
                intent2.putExtra("times", intExtra);
                context.sendBroadcast(intent2, CommonKt.broadcastPermission(LocationModule.this.a));
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$h */
    /* JADX INFO: compiled from: LocationModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "allow", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class h extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeBean c;
        final /* synthetic */ ScopeRequest d;
        final /* synthetic */ Function0 e;
        final /* synthetic */ ICallback f;
        final /* synthetic */ String g;
        final /* synthetic */ boolean h;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$h$a */
        /* JADX INFO: compiled from: LocationModule.kt */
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
                AppletScopeManager appletScopeManager = LocationModule.this.e;
                if (appletScopeManager != null) {
                    appletScopeManager.authResultCallback(((AppletScopeBean) CollectionsKt.first((List) h.this.d.getRequestScopeList())).getScope(), true);
                }
                h.this.e.invoke();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$h$b */
        /* JADX INFO: compiled from: LocationModule.kt */
        static final class b extends Lambda implements Function1<String[], Unit> {
            b() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                FLog.d$default("LocationModule", "定位失败，未授予定位权限!", null, 4, null);
                AppletScopeManager appletScopeManager = LocationModule.this.e;
                if (appletScopeManager != null) {
                    appletScopeManager.authResultCallback(((AppletScopeBean) CollectionsKt.first((List) h.this.d.getRequestScopeList())).getScope(), false);
                }
                h hVar = h.this;
                CallbackHandlerKt.unauthorized(hVar.f, hVar.g, it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$h$c */
        /* JADX INFO: compiled from: LocationModule.kt */
        static final class c extends Lambda implements Function0<Unit> {
            c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FLog.d$default("LocationModule", "定位失败，SDK设置了禁止主动发起运行时权限申请!", null, 4, null);
                AppletScopeManager appletScopeManager = LocationModule.this.e;
                if (appletScopeManager != null) {
                    appletScopeManager.authResultCallback(((AppletScopeBean) CollectionsKt.first((List) h.this.d.getRequestScopeList())).getScope(), false);
                }
                h hVar = h.this;
                CallbackHandlerKt.disableAuthorized(hVar.f, hVar.g);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(AppletScopeBean appletScopeBean, ScopeRequest scopeRequest, Function0 function0, ICallback iCallback, String str, boolean z) {
            super(1);
            this.c = appletScopeBean;
            this.d = scopeRequest;
            this.e = function0;
            this.f = iCallback;
            this.g = str;
            this.h = z;
        }

        public final void a(boolean z) {
            if (z) {
                PermissionKt.askForPermissions(LocationModule.this.a, this.c.getDetailDesc(LocationModule.this.i), "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION").onGranted(new a()).onDenied(new b()).onDisallowByApplet((Function0<Unit>) new c()).go();
                return;
            }
            AppletScopeManager appletScopeManager = LocationModule.this.e;
            if (appletScopeManager != null) {
                appletScopeManager.authResultCallback(((AppletScopeBean) CollectionsKt.first((List) this.d.getRequestScopeList())).getScope(), false);
            }
            ICallback iCallback = this.f;
            StringBuilder sb = new StringBuilder("unauthorized, The user has not granted ");
            sb.append(this.h ? "background " : "");
            sb.append("location permissions");
            CallbackHandlerKt.fail(iCallback, sb.toString());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$i */
    /* JADX INFO: compiled from: LocationModule.kt */
    static final class i extends Lambda implements Function0<String> {
        i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return String.valueOf(LocationModule.this.hashCode());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$j */
    /* JADX INFO: compiled from: LocationModule.kt */
    public static final class j implements LocationCallback {
        j() {
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onFailure(String str) throws JSONException {
            FLog.d$default("LocationModule", "startLocationUpdate failure: " + str, null, 4, null);
            LocationModule.this.a(str);
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onLocationResult(Location location) throws JSONException {
            Intrinsics.checkParameterIsNotNull(location, "location");
            LocationModule.this.a(location);
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onStartLocation() {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.b$k */
    /* JADX INFO: compiled from: LocationModule.kt */
    public static final class k implements LocationCallback {
        k() {
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onFailure(String str) throws JSONException {
            FLog.d$default("LocationModule", "startLocationUpdateBackground failure: " + str, null, 4, null);
            LocationModule.this.a(str);
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onLocationResult(Location location) throws JSONException {
            Intrinsics.checkParameterIsNotNull(location, "location");
            LocationModule.this.a(location);
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onStartLocation() {
        }
    }

    static {
        new b(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.i = host;
        this.a = host.getL();
        this.b = new g();
        this.g = LazyKt.lazy(f.b);
        this.h = LazyKt.lazy(new i());
        host.getLifecycleRegistry().addObserver(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String b() {
        Lazy lazy = this.h;
        KProperty kProperty = j[1];
        return (String) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Integer> c() {
        Lazy lazy = this.g;
        KProperty kProperty = j[0];
        return (List) lazy.getValue();
    }

    public static final /* synthetic */ LocationManager d(LocationModule locationModule) {
        LocationManager locationManager = locationModule.d;
        if (locationManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationManager");
        }
        return locationManager;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        if (com.finogeeks.lib.applet.api.location.c.a(this.a)) {
            this.c = "mapSdk";
        } else if (com.finogeeks.lib.applet.api.location.c.a()) {
            this.c = "extSdk";
        }
        return this.c != null ? new String[]{"startLocationUpdate", "startLocationUpdateBackground", "stopLocationUpdate"} : new String[0];
    }

    @Override // com.finogeeks.lib.applet.api.AppletApi
    public void invoke(String appId, String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("LocationModule", "invoke(event=" + event + ", params=" + param + g4.l, null, 4, null);
        if (this.d == null) {
            this.d = new LocationManager();
        }
        int iHashCode = event.hashCode();
        if (iHashCode == -1274080896) {
            if (event.equals("stopLocationUpdate")) {
                a(callback);
            }
        } else if (iHashCode == -340613664) {
            if (event.equals("startLocationUpdate")) {
                a(event, appId, false, callback, new d(callback, param));
            }
        } else if (iHashCode == 1273954094 && event.equals("startLocationUpdateBackground")) {
            a(event, appId, true, callback, new e(callback, param));
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onCreate() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("LocationModule.CHECK_LOCATION_BACKGROUND");
        intentFilter.addAction("LocationModule.IS_LOCATION_BACKGROUND");
        FragmentActivity fragmentActivity = this.a;
        ContextKt.registerReceiverCompat(fragmentActivity, this.b, intentFilter, CommonKt.broadcastPermission(fragmentActivity), null);
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        this.a.unregisterReceiver(this.b);
        AppletScopeManager appletScopeManager = this.e;
        if (appletScopeManager != null) {
            appletScopeManager.unregisterScopeChange();
        }
        LocationManager locationManager = this.d;
        if (locationManager != null) {
            if (locationManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationManager");
            }
            locationManager.a(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(CoordType coordType) {
        LocationManager locationManager = this.d;
        if (locationManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationManager");
        }
        String str = this.c;
        if (str == null) {
            Intrinsics.throwNpe();
        }
        locationManager.b(str, this.a, coordType, new k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoordType a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("type", "gcj02");
        String str = Intrinsics.areEqual(strOptString, "wgs84") ^ true ? "gcj02" : strOptString;
        Locale locale = Locale.getDefault();
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
        if (str == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String upperCase = str.toUpperCase(locale);
        Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        return CoordType.valueOf(upperCase);
    }

    private final void a(String str, String str2, boolean z, ICallback iCallback, Function0<Unit> function0) {
        AppletScopeBean bean;
        if (this.e == null) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            this.e = new AppletScopeManager(context, this.i.getAppId());
        }
        ScopeRequest scopeRequest = new ScopeRequest();
        if (z) {
            bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_USER_LOCATION_BACKGROUND);
            if (bean == null) {
                Intrinsics.throwNpe();
            }
        } else {
            bean = AppletScopeBean.INSTANCE.getBean(AppletScopeBean.SCOPE_USER_LOCATION);
            if (bean == null) {
                Intrinsics.throwNpe();
            }
        }
        AppletScopeBean appletScopeBean = bean;
        scopeRequest.addScope(appletScopeBean);
        AppletScopeManager appletScopeManager = this.e;
        if (appletScopeManager != null) {
            appletScopeManager.requestScope(this.i, scopeRequest, new h(appletScopeBean, scopeRequest, function0, iCallback, str, z));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Function1<? super Boolean, Unit> function1) {
        int i2 = this.f + 1;
        this.f = i2;
        Intent intent = new Intent("LocationModule.CHECK_LOCATION_BACKGROUND");
        intent.putExtra("sender", b());
        intent.putExtra("times", i2);
        FragmentActivity fragmentActivity = this.a;
        fragmentActivity.sendBroadcast(intent, CommonKt.broadcastPermission(fragmentActivity));
        f1.a().postDelayed(new c(i2, function1), 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CoordType coordType) throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        LocationManager locationManager = this.d;
        if (locationManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationManager");
        }
        String str = this.c;
        if (str == null) {
            Intrinsics.throwNpe();
        }
        locationManager.a(str, this.a, coordType, new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ICallback iCallback) {
        AppletScopeManager appletScopeManager = this.e;
        if (appletScopeManager != null) {
            appletScopeManager.unregisterScopeChange();
        }
        LocationManager locationManager = this.d;
        if (locationManager != null) {
            if (locationManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationManager");
            }
            locationManager.a(this.a, iCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Location location) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", location.getCoordType());
        jSONObject.put("latitude", location.getLatitude());
        jSONObject.put("longitude", location.getLongitude());
        jSONObject.put("speed", location.getSpeed());
        jSONObject.put("accuracy", location.getAccuracy());
        jSONObject.put("altitude", location.getAltitude());
        jSONObject.put(LocationCompat.EXTRA_VERTICAL_ACCURACY, location.getVerticalAccuracy());
        jSONObject.put("horizontalAccuracy", location.getAccuracy());
        HostBase.sendToServiceJSBridge$default(this.i, "onLocationChange", jSONObject.toString(), 0, null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errMsg", str);
        HostBase.sendToServiceJSBridge$default(this.i, "onLocationChangeError", jSONObject.toString(), 0, null, 8, null);
    }
}
