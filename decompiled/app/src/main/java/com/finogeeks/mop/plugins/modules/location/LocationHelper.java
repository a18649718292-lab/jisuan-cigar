package com.finogeeks.mop.plugins.modules.location;

import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.sdk.location.CoordType;
import com.finogeeks.lib.applet.sdk.location.LocationCallback;
import com.finogeeks.lib.applet.sdk.location.model.Location;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.mop.plugins.modules.location.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: LocationHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\u0006\u0010\u0011\u001a\u00020\u000fJ\u001e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/finogeeks/mop/plugins/modules/location/LocationHelper;", "", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "locationClients", "", "Lcom/finogeeks/mop/plugins/modules/location/LocationClient;", "getLocationClients", "()Ljava/util/List;", "locationClients$delegate", "Lkotlin/Lazy;", "usingId", "", "cancelUsing", "", "notifyUsingLocation", "onDestroy", "startLocation", "isHighAccuracy", "", "coordType", "Lcom/finogeeks/lib/applet/sdk/location/CoordType;", "callback", "Lcom/finogeeks/lib/applet/sdk/location/LocationCallback;", "plugins_release"}, k = 1, mv = {1, 1, 16})
public final class LocationHelper {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LocationHelper.class), "locationClients", "getLocationClients()Ljava/util/List;"))};
    private final Lazy a;
    private final int b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.mop.plugins.modules.location.a$a */
    /* JADX INFO: compiled from: LocationHelper.kt */
    static final class a extends Lambda implements Function0<List<LocationClient>> {
        public static final a a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<LocationClient> invoke() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.mop.plugins.modules.location.a$b */
    /* JADX INFO: compiled from: LocationHelper.kt */
    public static final class b implements LocationCallback {
        final /* synthetic */ LocationCallback b;
        final /* synthetic */ Ref.ObjectRef c;

        b(LocationCallback locationCallback, Ref.ObjectRef objectRef) {
            this.b = locationCallback;
            this.c = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onFailure(String str) {
            List listC = LocationHelper.this.c();
            LocationClient locationClient = (LocationClient) this.c.element;
            if (listC == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
            }
            TypeIntrinsics.asMutableCollection(listC).remove(locationClient);
            this.b.onFailure(str);
            LocationHelper.this.b();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onLocationResult(Location location) {
            Intrinsics.checkParameterIsNotNull(location, "location");
            List listC = LocationHelper.this.c();
            LocationClient locationClient = (LocationClient) this.c.element;
            if (listC == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
            }
            TypeIntrinsics.asMutableCollection(listC).remove(locationClient);
            this.b.onLocationResult(location);
            LocationHelper.this.b();
        }

        @Override // com.finogeeks.lib.applet.sdk.location.LocationCallback
        public void onStartLocation() {
            this.b.onStartLocation();
            LocationHelper.this.d();
        }
    }

    public LocationHelper(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
        this.a = LazyKt.lazy(a.a);
        this.b = hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<LocationClient> c() {
        Lazy lazy = this.a;
        KProperty kProperty = d[0];
        return (List) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        Host host = this.c;
        if (host instanceof AppHost) {
            ((AppHost) host).notifyUsingLocation(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        Host host = this.c;
        if (host instanceof AppHost) {
            AppHost.cancelUsing$default((AppHost) host, this.b, false, 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [T, com.finogeeks.mop.plugins.modules.location.LocationClient] */
    public final void a(boolean z, CoordType coordType, LocationCallback callback) {
        Intrinsics.checkParameterIsNotNull(coordType, "coordType");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        objectRef.element = new LocationClient(this.c.getL(), true, false, z, coordType, new b(callback, objectRef));
        c().add((LocationClient) objectRef.element);
        ((LocationClient) objectRef.element).startLocation();
    }

    public final void a() {
        Iterator<T> it = c().iterator();
        while (it.hasNext()) {
            ((LocationClient) it.next()).destroy();
        }
        c().clear();
        b();
    }
}
