package com.finogeeks.mop.bluetooth;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.mop.externallib.altbeacon.beacon.f;
import com.finogeeks.mop.externallib.altbeacon.beacon.g;
import com.finogeeks.mop.externallib.altbeacon.beacon.k;
import com.finogeeks.mop.externallib.altbeacon.beacon.l;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: BeaconService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001#\u0018\u00002\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J'\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0011\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/finogeeks/mop/bluetooth/BeaconService;", "Landroid/app/Service;", "<init>", "()V", "", "onCreate", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "Lorg/json/JSONObject;", "getBeacons", "()Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/mop/externallib/altbeacon/beacon/Region;", AgConnectInfo.AgConnectKey.REGION, "startBeaconDiscovery", "(Lcom/finogeeks/mop/externallib/altbeacon/beacon/Region;)V", "stopBeaconDiscovery", "Lcom/finogeeks/mop/externallib/altbeacon/beacon/BeaconManager;", "beaconManager", "Lcom/finogeeks/mop/externallib/altbeacon/beacon/BeaconManager;", "", "Lcom/finogeeks/mop/externallib/altbeacon/beacon/Beacon;", "beacons", "Ljava/util/List;", "com/finogeeks/mop/bluetooth/BeaconService$consumer$1", "consumer", "Lcom/finogeeks/mop/bluetooth/BeaconService$consumer$1;", "Ljava/util/ArrayDeque;", "Lkotlin/Function0;", "queue", "Ljava/util/ArrayDeque;", "Lcom/finogeeks/mop/externallib/altbeacon/beacon/Region;", "", "serviceConnected", "Z", "Companion", "bluetooth_release"}, k = 1, mv = {1, 4, 0})
public final class BeaconService extends Service {
    private boolean a;
    private f c;
    private List<? extends com.finogeeks.mop.externallib.altbeacon.beacon.c> e;
    private l f;
    private final ArrayDeque<Function0<Unit>> b = new ArrayDeque<>();
    private final b d = new b();

    /* JADX INFO: compiled from: BeaconService.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: BeaconService.kt */
    public static final class b implements com.finogeeks.mop.externallib.altbeacon.beacon.d {
        b() {
        }

        @Override // com.finogeeks.mop.externallib.altbeacon.beacon.d
        public Context a() {
            Context applicationContext = BeaconService.this.getApplicationContext();
            Intrinsics.checkExpressionValueIsNotNull(applicationContext, "this@BeaconService.applicationContext");
            return applicationContext;
        }

        @Override // com.finogeeks.mop.externallib.altbeacon.beacon.d
        public void b() {
            FLog.d$default("BeaconService", "onBeaconServiceConnect", null, 4, null);
            synchronized (BeaconService.this) {
                BeaconService.this.a = true;
                Iterator it = BeaconService.this.b.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                BeaconService.this.b.clear();
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // com.finogeeks.mop.externallib.altbeacon.beacon.d
        public boolean a(Intent p0, ServiceConnection p1, int i) {
            Intrinsics.checkParameterIsNotNull(p0, "p0");
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            FLog.d$default("BeaconService", "bindService", null, 4, null);
            return BeaconService.this.bindService(p0, p1, i);
        }
    }

    /* JADX INFO: compiled from: BeaconService.kt */
    static final class c implements k {
        c() {
        }

        @Override // com.finogeeks.mop.externallib.altbeacon.beacon.k
        public final void a(Collection<com.finogeeks.mop.externallib.altbeacon.beacon.c> beacons, l lVar) {
            FLog.d$default("BeaconService", "RangeNotifier:" + beacons, null, 4, null);
            BeaconService beaconService = BeaconService.this;
            Intrinsics.checkExpressionValueIsNotNull(beacons, "beacons");
            beaconService.e = CollectionsKt.toList(beacons);
            BeaconService.this.sendBroadcast(new Intent("ACTION_BEACON_UPDATE").putParcelableArrayListExtra("beacons", new ArrayList<>(beacons)), CommonKt.broadcastPermission(BeaconService.this));
        }
    }

    /* JADX INFO: compiled from: BeaconService.kt */
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ Intent b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Intent intent) {
            super(0);
            this.b = intent;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws RemoteException {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws RemoteException {
            String action = this.b.getAction();
            if (action == null) {
                return;
            }
            int iHashCode = action.hashCode();
            if (iHashCode == -1233661590) {
                if (action.equals("stopBeaconDiscovery")) {
                    BeaconService.this.a();
                }
            } else if (iHashCode == 1934018826 && action.equals("startBeaconDiscovery")) {
                BeaconService.this.a((l) this.b.getParcelableExtra(AgConnectInfo.AgConnectKey.REGION));
            }
        }
    }

    static {
        new a(null);
    }

    public BeaconService() {
        CollectionsKt.emptyList();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        f fVarA = f.a(getApplicationContext());
        Intrinsics.checkExpressionValueIsNotNull(fVarA, "BeaconManager.getInstanc…ation(applicationContext)");
        this.c = fVarA;
        if (fVarA == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beaconManager");
        }
        fVarA.f().add(new g().a("m:2-3=0215,i:4-19,i:20-21,i:22-23,p:24-24,d:25-25"));
        f fVar = this.c;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beaconManager");
        }
        fVar.a(new c());
        f.c(true);
        f fVar2 = this.c;
        if (fVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beaconManager");
        }
        fVar2.a(this.d);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Intrinsics.checkParameterIsNotNull(intent, "intent");
        FLog.d$default("BeaconService", "onStartCommand", null, 4, null);
        synchronized (this) {
            d dVar = new d(intent);
            if (this.a) {
                dVar.invoke();
            } else {
                Boolean.valueOf(this.b.add(dVar));
            }
        }
        return super.onStartCommand(intent, flags, startId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(l lVar) throws RemoteException {
        if (lVar == null) {
            return;
        }
        this.f = lVar;
        f fVar = this.c;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beaconManager");
        }
        fVar.a(lVar);
        FLog.d$default("BeaconService", "startBeaconDiscovery:" + lVar, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() throws RemoteException {
        if (this.f == null) {
            return;
        }
        f fVar = this.c;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("beaconManager");
        }
        l lVar = this.f;
        if (lVar == null) {
            Intrinsics.throwNpe();
        }
        fVar.b(lVar);
        this.f = null;
        FLog.d$default("BeaconService", "stopBeaconDiscovery", null, 4, null);
    }
}
