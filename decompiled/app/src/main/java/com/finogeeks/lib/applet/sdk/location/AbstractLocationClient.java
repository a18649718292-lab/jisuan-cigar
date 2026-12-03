package com.finogeeks.lib.applet.sdk.location;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractLocationClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0004J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0004J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\b\u0010\u001d\u001a\u00020\u0003H\u0016J\b\u0010\u001e\u001a\u00020\u001bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\f¨\u0006 "}, d2 = {"Lcom/finogeeks/lib/applet/sdk/location/AbstractLocationClient;", "Lcom/finogeeks/lib/applet/sdk/location/ILocationClient;", "singleUpdate", "", "allowBackground", "highAccuracy", "coordType", "Lcom/finogeeks/lib/applet/sdk/location/CoordType;", "callback", "Lcom/finogeeks/lib/applet/sdk/location/LocationCallback;", "(ZZZLcom/finogeeks/lib/applet/sdk/location/CoordType;Lcom/finogeeks/lib/applet/sdk/location/LocationCallback;)V", "getAllowBackground", "()Z", "getCallback", "()Lcom/finogeeks/lib/applet/sdk/location/LocationCallback;", "getCoordType", "()Lcom/finogeeks/lib/applet/sdk/location/CoordType;", "getHighAccuracy", "isPaused", "isStarted", "getSingleUpdate", "convertCoordinate", "Lcom/finogeeks/lib/applet/sdk/location/Coordinate;", c0.j, TypedValues.TransitionType.S_FROM, TypedValues.TransitionType.S_TO, "onStartLocation", "", "pause", "resume", "stopLocation", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class AbstractLocationClient implements ILocationClient {
    private static final String TAG = "AbstractLocationClient";
    public static final long TIMEOUT = 25000;
    private final boolean allowBackground;
    private final LocationCallback callback;
    private final CoordType coordType;
    private final boolean highAccuracy;
    private boolean isPaused;
    private boolean isStarted;
    private final boolean singleUpdate;

    public AbstractLocationClient(boolean z, boolean z2, boolean z3, CoordType coordType, LocationCallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.singleUpdate = z;
        this.allowBackground = z2;
        this.highAccuracy = z3;
        this.coordType = coordType;
        this.callback = callback;
    }

    protected final Coordinate convertCoordinate(Coordinate source, CoordType from, CoordType to) {
        Coordinate coordinateB;
        Intrinsics.checkParameterIsNotNull(source, "source");
        Intrinsics.checkParameterIsNotNull(from, "from");
        Intrinsics.checkParameterIsNotNull(to, "to");
        if (from == to) {
            return source;
        }
        if (from == CoordType.GCJ02 && to == CoordType.WGS84) {
            coordinateB = new CoordinateConverter().d(source.getLatitude(), source.getLongitude());
        } else if (from == CoordType.WGS84 && to == CoordType.GCJ02) {
            coordinateB = new CoordinateConverter().h(source.getLatitude(), source.getLongitude());
        } else if (from == CoordType.GCJ02 && to == CoordType.BD09LL) {
            coordinateB = new CoordinateConverter().c(source.getLatitude(), source.getLongitude());
        } else if (from == CoordType.BD09LL && to == CoordType.GCJ02) {
            coordinateB = new CoordinateConverter().a(source.getLatitude(), source.getLongitude());
        } else {
            if (from != CoordType.BD09LL || to != CoordType.WGS84) {
                throw new IllegalArgumentException("can not convert coordinate! from:" + from.name() + " to:" + to.name());
            }
            coordinateB = new CoordinateConverter().b(source.getLatitude(), source.getLongitude());
        }
        FLog.d$default(TAG, "convert coordinate " + from.name() + " to " + to.name() + " source:" + source + " result:" + coordinateB, null, 4, null);
        return coordinateB;
    }

    @Override // com.finogeeks.lib.applet.sdk.location.ILocationClient
    public void destroy() {
        ILocationClient.a.a(this);
    }

    @Override // com.finogeeks.lib.applet.sdk.location.ILocationClient
    public boolean getAllowBackground() {
        return this.allowBackground;
    }

    @Override // com.finogeeks.lib.applet.sdk.location.ILocationClient
    public LocationCallback getCallback() {
        return this.callback;
    }

    @Override // com.finogeeks.lib.applet.sdk.location.ILocationClient
    public CoordType getCoordType() {
        return this.coordType;
    }

    @Override // com.finogeeks.lib.applet.sdk.location.ILocationClient
    public boolean getHighAccuracy() {
        return this.highAccuracy;
    }

    @Override // com.finogeeks.lib.applet.sdk.location.ILocationClient
    public boolean getSingleUpdate() {
        return this.singleUpdate;
    }

    @Override // com.finogeeks.lib.applet.sdk.location.ILocationClient
    /* JADX INFO: renamed from: isStarted, reason: from getter */
    public boolean getIsStarted() {
        return this.isStarted;
    }

    protected final void onStartLocation() {
        if (!this.isPaused) {
            getCallback().onStartLocation();
        }
        this.isStarted = true;
    }

    @Override // com.finogeeks.lib.applet.sdk.location.ILocationClient
    public boolean pause() {
        if (!this.isStarted || getSingleUpdate() || getAllowBackground()) {
            return false;
        }
        stopLocation();
        this.isPaused = true;
        return true;
    }

    @Override // com.finogeeks.lib.applet.sdk.location.ILocationClient
    public boolean resume() {
        if (!this.isPaused || getSingleUpdate() || getAllowBackground()) {
            return false;
        }
        stopLocation();
        startLocation();
        this.isPaused = false;
        return true;
    }

    @Override // com.finogeeks.lib.applet.sdk.location.ILocationClient
    public void stopLocation() {
        this.isStarted = false;
    }
}
