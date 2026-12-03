package com.finogeeks.lib.applet.api.location;

import android.app.Activity;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.sdk.location.CoordType;
import com.finogeeks.lib.applet.sdk.location.FinAppLocationForegroundService;
import com.finogeeks.lib.applet.sdk.location.ILocationClient;
import com.finogeeks.lib.applet.sdk.location.LocationCallback;
import com.finogeeks.lib.applet.sdk.location.model.Location;
import com.huawei.hms.network.embedded.q2;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: LocationManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ&\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J&\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u0019\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u001aR\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/api/location/LocationManager;", "", "()V", "<set-?>", "", "isLocationBackground", "()Z", "locationClient", "Lcom/finogeeks/lib/applet/sdk/location/ILocationClient;", "usingId", "", "onDestroy", "", q2.b, "Landroid/app/Activity;", "onStart", "onStop", "startLocationUpdate", "locationClientFrom", "", "coordType", "Lcom/finogeeks/lib/applet/sdk/location/CoordType;", "callback", "Lcom/finogeeks/lib/applet/sdk/location/LocationCallback;", "startLocationUpdateBackground", "stopLocationUpdate", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class LocationManager {
    private ILocationClient a;
    private final int b = hashCode();
    private boolean c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.a$a */
    /* JADX INFO: compiled from: LocationManager.kt */
    public static final class a implements LocationCallback {
        final /* synthetic */ Activity b;
        final /* synthetic */ LocationCallback c;

        a(Activity activity, LocationCallback locationCallback) {
            this.b = activity;
            this.c = locationCallback;
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onFailure(String str) {
            this.c.onFailure(str);
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onLocationResult(Location location) {
            Intrinsics.checkParameterIsNotNull(location, "location");
            this.c.onLocationResult(location);
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onStartLocation() {
            AppHost appHostA;
            Activity activity = this.b;
            if (!(activity instanceof FinAppHomeActivity)) {
                activity = null;
            }
            FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) activity;
            if (finAppHomeActivity != null && (appHostA = finAppHomeActivity.a()) != null) {
                appHostA.notifyUsingLocation(LocationManager.this.b);
            }
            this.c.onStartLocation();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.p.a$b */
    /* JADX INFO: compiled from: LocationManager.kt */
    public static final class b implements LocationCallback {
        final /* synthetic */ Activity b;
        final /* synthetic */ LocationCallback c;

        b(Activity activity, LocationCallback locationCallback) {
            this.b = activity;
            this.c = locationCallback;
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onFailure(String str) {
            this.c.onFailure(str);
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onLocationResult(Location location) {
            Intrinsics.checkParameterIsNotNull(location, "location");
            this.c.onLocationResult(location);
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onStartLocation() {
            AppHost appHostA;
            Activity activity = this.b;
            if (!(activity instanceof FinAppHomeActivity)) {
                activity = null;
            }
            FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) activity;
            if (finAppHomeActivity != null && (appHostA = finAppHomeActivity.a()) != null) {
                appHostA.notifyUsingLocation(LocationManager.this.b);
            }
            this.c.onStartLocation();
            FinAppLocationForegroundService.b.a(this.b);
        }
    }

    private final void d(Activity activity) {
        AppHost appHostA;
        this.c = false;
        ILocationClient iLocationClient = this.a;
        if (iLocationClient != null) {
            iLocationClient.destroy();
            FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) (!(activity instanceof FinAppHomeActivity) ? null : activity);
            if (finAppHomeActivity != null && (appHostA = finAppHomeActivity.a()) != null) {
                AppHost.cancelUsing$default(appHostA, this.b, false, 2, null);
            }
            if (iLocationClient.getAllowBackground()) {
                FinAppLocationForegroundService.b.b(activity);
            }
        }
        this.a = null;
    }

    public final void b(String locationClientFrom, Activity activity, CoordType coordType, LocationCallback callback) {
        Intrinsics.checkParameterIsNotNull(locationClientFrom, "locationClientFrom");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(coordType, "coordType");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        d(activity);
        this.c = true;
        b bVar = new b(activity, callback);
        ILocationClient iLocationClientB = Intrinsics.areEqual(locationClientFrom, "mapSdk") ? c.b(activity, false, true, true, coordType, bVar) : c.a(activity, false, true, true, coordType, bVar);
        this.a = iLocationClientB;
        iLocationClientB.startLocation();
    }

    public final void c(Activity activity) {
        AppHost appHostA;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        ILocationClient iLocationClient = this.a;
        if (iLocationClient != null) {
            iLocationClient.pause();
            if (!(activity instanceof FinAppHomeActivity)) {
                activity = null;
            }
            FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) activity;
            if (finAppHomeActivity == null || (appHostA = finAppHomeActivity.a()) == null) {
                return;
            }
            AppHost.cancelUsing$default(appHostA, this.b, false, 2, null);
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    public final void a(String locationClientFrom, Activity activity, CoordType coordType, LocationCallback callback) throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        ILocationClient iLocationClientA;
        Intrinsics.checkParameterIsNotNull(locationClientFrom, "locationClientFrom");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(coordType, "coordType");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        d(activity);
        a aVar = new a(activity, callback);
        if (Intrinsics.areEqual(locationClientFrom, "mapSdk")) {
            iLocationClientA = c.b(activity, false, false, true, coordType, aVar);
        } else {
            iLocationClientA = c.a(activity, false, false, true, coordType, aVar);
        }
        this.a = iLocationClientA;
        iLocationClientA.startLocation();
    }

    public final void a(Activity activity, ICallback iCallback) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        if (this.a == null) {
            if (iCallback != null) {
                CallbackHandlerKt.fail(iCallback, "location update not enabled");
            }
        } else {
            d(activity);
            if (iCallback != null) {
                iCallback.onSuccess(null);
            }
        }
    }

    public final void b(Activity activity) {
        AppHost appHostA;
        AppHost appHostA2;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        ILocationClient iLocationClient = this.a;
        if (iLocationClient != null) {
            if (iLocationClient.resume()) {
                FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) (!(activity instanceof FinAppHomeActivity) ? null : activity);
                if (finAppHomeActivity != null && (appHostA2 = finAppHomeActivity.a()) != null) {
                    appHostA2.notifyUsingLocation(this.b);
                }
            }
            if (iLocationClient.getAllowBackground() && iLocationClient.getIsStarted()) {
                FinAppHomeActivity finAppHomeActivity2 = (FinAppHomeActivity) (activity instanceof FinAppHomeActivity ? activity : null);
                if (finAppHomeActivity2 != null && (appHostA = finAppHomeActivity2.a()) != null) {
                    appHostA.notifyUsingLocation(this.b);
                }
                FinAppLocationForegroundService.b.a(activity);
            }
        }
    }

    public final void a(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        d(activity);
    }
}
