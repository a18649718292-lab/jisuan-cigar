package com.finogeeks.mop.plugins.modules.location;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.sdk.location.AbstractLocationClient;
import com.finogeeks.lib.applet.sdk.location.CoordType;
import com.finogeeks.lib.applet.sdk.location.Coordinate;
import com.finogeeks.lib.applet.sdk.location.LocationCallback;
import com.finogeeks.mop.plugins.R;
import com.umeng.analytics.pro.f;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: LocationClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001#\u0018\u00002\u00020\u0001:\u0001-B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/finogeeks/mop/plugins/modules/location/LocationClient;", "Lcom/finogeeks/lib/applet/sdk/location/AbstractLocationClient;", "Landroid/content/Context;", f.X, "", "singleUpdate", "allowBackground", "highAccuracy", "Lcom/finogeeks/lib/applet/sdk/location/CoordType;", "coordType", "Lcom/finogeeks/lib/applet/sdk/location/LocationCallback;", "callback", "<init>", "(Landroid/content/Context;ZZZLcom/finogeeks/lib/applet/sdk/location/CoordType;Lcom/finogeeks/lib/applet/sdk/location/LocationCallback;)V", "", "startLocation", "()V", "stopLocation", "Landroid/location/LocationManager;", "locationManager", "callbackLastKnownLocation", "(Landroid/location/LocationManager;)V", "Landroid/location/Location;", "location", "Lcom/finogeeks/lib/applet/sdk/location/model/Location;", "convertLocation", "(Landroid/location/Location;)Lcom/finogeeks/lib/applet/sdk/location/model/Location;", "isLocationEnabled", "(Landroid/location/LocationManager;)Z", "Landroid/content/Context;", "currentBestLocation", "Landroid/location/Location;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "com/finogeeks/mop/plugins/modules/location/LocationClient$locationListener$1", "locationListener", "Lcom/finogeeks/mop/plugins/modules/location/LocationClient$locationListener$1;", "locationManager$delegate", "Lkotlin/Lazy;", "getLocationManager", "()Landroid/location/LocationManager;", "Ljava/lang/Runnable;", "timeoutRunnable", "Ljava/lang/Runnable;", "Companion", "plugins_release"}, k = 1, mv = {1, 4, 0})
public final class LocationClient extends AbstractLocationClient {
    static final /* synthetic */ KProperty[] g = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LocationClient.class), "locationManager", "getLocationManager()Landroid/location/LocationManager;"))};
    private final Lazy a;
    private Location b;
    private final Handler c;
    private final Runnable d;
    private b e;
    private final Context f;

    /* JADX INFO: compiled from: LocationClient.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: LocationClient.kt */
    public static final class b implements LocationListener {
        final /* synthetic */ boolean b;
        final /* synthetic */ LocationCallback c;
        final /* synthetic */ boolean d;

        b(boolean z, LocationCallback locationCallback, boolean z2) {
            this.b = z;
            this.c = locationCallback;
            this.d = z2;
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            String string;
            StringBuilder sb = new StringBuilder("locationResult: provider:");
            sb.append(location != null ? location.getProvider() : null);
            sb.append(", latitude:");
            sb.append(location != null ? Double.valueOf(location.getLatitude()) : null);
            sb.append(", longitude:");
            sb.append(location != null ? Double.valueOf(location.getLongitude()) : null);
            sb.append(", accuracy:");
            sb.append(location != null ? Float.valueOf(location.getAccuracy()) : null);
            sb.append(", altitude:");
            sb.append(location != null ? Double.valueOf(location.getAltitude()) : null);
            sb.append(", speed:");
            sb.append(location != null ? Float.valueOf(location.getSpeed()) : null);
            if (Build.VERSION.SDK_INT >= 26) {
                StringBuilder sb2 = new StringBuilder(", verticalAccuracyMeters:");
                sb2.append(location != null ? Float.valueOf(location.getVerticalAccuracyMeters()) : null);
                string = sb2.toString();
            } else {
                string = "";
            }
            sb.append(string);
            FLog.d$default("LocationClient", sb.toString(), null, 4, null);
            if (location != null) {
                if (com.finogeeks.mop.plugins.modules.location.b.a(location, LocationClient.this.b)) {
                    LocationClient.this.b = location;
                }
                if (Intrinsics.areEqual(location.getProvider(), "gps")) {
                    Location location2 = LocationClient.this.b;
                    if (location2 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (!Intrinsics.areEqual(location2.getProvider(), "gps")) {
                        Location location3 = LocationClient.this.b;
                        if (location3 == null) {
                            Intrinsics.throwNpe();
                        }
                        if (location.hasAltitude()) {
                            location3.setAltitude(location.getAltitude());
                        }
                        if (location.hasSpeed()) {
                            location3.setSpeed(location.getSpeed());
                        }
                        if (Build.VERSION.SDK_INT >= 26 && location.hasVerticalAccuracy()) {
                            location3.setVerticalAccuracyMeters(location.getVerticalAccuracyMeters());
                        }
                    }
                }
                if (!this.b) {
                    LocationCallback locationCallback = this.c;
                    LocationClient locationClient = LocationClient.this;
                    Location location4 = locationClient.b;
                    if (location4 == null) {
                        Intrinsics.throwNpe();
                    }
                    locationCallback.onLocationResult(locationClient.a(location4));
                    return;
                }
                if (this.d) {
                    LocationManager locationManagerA = LocationClient.this.a();
                    if (locationManagerA == null) {
                        Intrinsics.throwNpe();
                    }
                    if (locationManagerA.getAllProviders().contains("gps")) {
                        if (Intrinsics.areEqual(location.getProvider(), "gps") && location.hasAccuracy() && location.getAccuracy() < 30) {
                            FLog.d$default("LocationClient", "onLocationChanged，高精度模式定位，GPS定位成功，终止定位", null, 4, null);
                            LocationClient.this.stopLocation();
                            LocationCallback locationCallback2 = this.c;
                            LocationClient locationClient2 = LocationClient.this;
                            Location location5 = locationClient2.b;
                            if (location5 == null) {
                                Intrinsics.throwNpe();
                            }
                            locationCallback2.onLocationResult(locationClient2.a(location5));
                            return;
                        }
                        return;
                    }
                }
                if (this.d) {
                    FLog.d$default("LocationClient", "onLocationChanged，高精度模式定位，设备不支持GPS定位，网络定位成功，终止定位", null, 4, null);
                } else {
                    FLog.d$default("LocationClient", "onLocationChanged，非高精度模式定位，定位成功，终止定位", null, 4, null);
                }
                LocationClient.this.stopLocation();
                this.c.onLocationResult(LocationClient.this.a(location));
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        @Deprecated(message = "")
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }
    }

    /* JADX INFO: compiled from: LocationClient.kt */
    static final class c extends Lambda implements Function0<LocationManager> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final LocationManager invoke() {
            Object systemService = LocationClient.this.f.getSystemService("location");
            if (!(systemService instanceof LocationManager)) {
                systemService = null;
            }
            return (LocationManager) systemService;
        }
    }

    /* JADX INFO: compiled from: LocationClient.kt */
    static final class d implements Runnable {
        final /* synthetic */ LocationCallback b;

        d(LocationCallback locationCallback) {
            this.b = locationCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LocationClient.this.stopLocation();
            if (LocationClient.this.b == null) {
                FLog.d$default("LocationClient", "定位超时，从LastKnownLocation取结果", null, 4, null);
                LocationClient locationClient = LocationClient.this;
                LocationManager locationManagerA = locationClient.a();
                if (locationManagerA == null) {
                    Intrinsics.throwNpe();
                }
                locationClient.a(locationManagerA);
                return;
            }
            FLog.d$default("LocationClient", "定位超时，取最优结果返回", null, 4, null);
            LocationCallback locationCallback = this.b;
            LocationClient locationClient2 = LocationClient.this;
            Location location = locationClient2.b;
            if (location == null) {
                Intrinsics.throwNpe();
            }
            locationCallback.onLocationResult(locationClient2.a(location));
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationClient(Context context, boolean z, boolean z2, boolean z3, CoordType coordType, LocationCallback callback) {
        super(z, z2, z3, coordType, callback);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.f = context;
        this.a = LazyKt.lazy(new c());
        this.c = new Handler();
        this.d = new d(callback);
        this.e = new b(z, callback, z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocationManager a() {
        Lazy lazy = this.a;
        KProperty kProperty = g[0];
        return (LocationManager) lazy.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    @Override // com.finogeeks.lib.applet.sdk.location.ILocationClient
    public void startLocation() {
        boolean z;
        boolean z2;
        if (a() == null) {
            FLog.e$default("LocationClient", "location service is null!", null, 4, null);
            getCallback().onFailure("location service is null!");
            return;
        }
        this.b = null;
        LocationManager locationManagerA = a();
        if (locationManagerA == null) {
            Intrinsics.throwNpe();
        }
        boolean z3 = true;
        if (locationManagerA.getAllProviders().contains("network")) {
            onStartLocation();
            LocationManager locationManagerA2 = a();
            if (locationManagerA2 == null) {
                Intrinsics.throwNpe();
            }
            locationManagerA2.requestLocationUpdates("network", 1000L, 0.0f, this.e);
            z = true;
            z2 = true;
        } else {
            z = false;
            z2 = false;
        }
        if (getHighAccuracy() || !getSingleUpdate()) {
            LocationManager locationManagerA3 = a();
            if (locationManagerA3 == null) {
                Intrinsics.throwNpe();
            }
            if (locationManagerA3.getAllProviders().contains("gps")) {
                if (!z) {
                    onStartLocation();
                }
                long j = getSingleUpdate() ? 2000L : 1000L;
                LocationManager locationManagerA4 = a();
                if (locationManagerA4 == null) {
                    Intrinsics.throwNpe();
                }
                locationManagerA4.requestLocationUpdates("gps", j, 0.0f, this.e);
            } else {
                z3 = z2;
            }
        } else {
            z3 = z2;
        }
        if (!z3) {
            getCallback().onFailure("all location providers not supported!");
        } else if (getSingleUpdate()) {
            this.c.postDelayed(this.d, AbstractLocationClient.TIMEOUT);
        }
    }

    @Override // com.finogeeks.lib.applet.sdk.location.AbstractLocationClient, com.finogeeks.lib.applet.sdk.location.ILocationClient
    public void stopLocation() {
        super.stopLocation();
        LocationManager locationManagerA = a();
        if (locationManagerA != null) {
            locationManagerA.removeUpdates(this.e);
        }
        this.c.removeCallbacks(this.d);
    }

    private final boolean b(LocationManager locationManager) {
        return locationManager.isProviderEnabled("network") || locationManager.isProviderEnabled("gps");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LocationManager locationManager) {
        Location lastKnownLocation;
        Location lastKnownLocation2;
        try {
            lastKnownLocation = locationManager.getLastKnownLocation("network");
            try {
                FLog.d$default("LocationClient", "callbackLastKnownLocation networkLocation:" + lastKnownLocation, null, 4, null);
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
            lastKnownLocation = null;
        }
        try {
            lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
            try {
                FLog.d$default("LocationClient", "callbackLastKnownLocation gpsLocation:" + lastKnownLocation2, null, 4, null);
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
            }
        } catch (Exception e4) {
            e = e4;
            lastKnownLocation2 = null;
        }
        if (lastKnownLocation == null && lastKnownLocation2 == null) {
            FLog.d$default("LocationClient", "callbackLastKnownLocation failure!", null, 4, null);
            if (!b(locationManager)) {
                String string = this.f.getString(R.string.fin_mop_plugins_open_location_service_tip);
                Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…pen_location_service_tip)");
                FLog.d$default("LocationClient", string, null, 4, null);
                getCallback().onFailure(string);
                return;
            }
            LocationCallback.DefaultImpls.onFailure$default(getCallback(), (String) null, 1, (Object) null);
            return;
        }
        if (lastKnownLocation != null) {
            if (!com.finogeeks.mop.plugins.modules.location.b.a(lastKnownLocation, lastKnownLocation2)) {
                if (lastKnownLocation2 == null) {
                    Intrinsics.throwNpe();
                }
            }
            FLog.d$default("LocationClient", "callbackLastKnownLocation bastLocation:" + lastKnownLocation, null, 4, null);
            getCallback().onLocationResult(a(lastKnownLocation));
        }
        if (lastKnownLocation2 == null) {
            Intrinsics.throwNpe();
        }
        lastKnownLocation = lastKnownLocation2;
        FLog.d$default("LocationClient", "callbackLastKnownLocation bastLocation:" + lastKnownLocation, null, 4, null);
        getCallback().onLocationResult(a(lastKnownLocation));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    public final com.finogeeks.lib.applet.sdk.location.model.Location a(Location location) {
        String lowerCase;
        String strName;
        float accuracy = location.hasAccuracy() ? location.getAccuracy() : 0.0f;
        double verticalAccuracyMeters = 0.0d;
        double altitude = location.hasAltitude() ? location.getAltitude() : 0.0d;
        float speed = location.hasSpeed() ? location.getSpeed() : 0.0f;
        if (Build.VERSION.SDK_INT >= 26 && location.hasVerticalAccuracy()) {
            verticalAccuracyMeters = location.getVerticalAccuracyMeters();
        }
        double d2 = verticalAccuracyMeters;
        Coordinate coordinate = new Coordinate(location.getLatitude(), location.getLongitude());
        CoordType coordType = getCoordType();
        if (coordType != null) {
            coordinate = convertCoordinate(coordinate, CoordType.WGS84, coordType);
        }
        CoordType coordType2 = getCoordType();
        if (coordType2 == null || (strName = coordType2.name()) == null) {
            lowerCase = "wgs84";
        } else {
            Locale locale = Locale.getDefault();
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
            if (strName == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            lowerCase = strName.toLowerCase(locale);
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            if (lowerCase == null) {
                lowerCase = "wgs84";
            }
        }
        double latitude = coordinate.getLatitude();
        double longitude = coordinate.getLongitude();
        double d3 = accuracy;
        return new com.finogeeks.lib.applet.sdk.location.model.Location(lowerCase, latitude, longitude, d3, altitude, speed, d2, d3);
    }
}
