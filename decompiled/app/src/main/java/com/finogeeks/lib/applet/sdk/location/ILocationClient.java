package com.finogeeks.lib.applet.sdk.location;

import kotlin.Metadata;

/* JADX INFO: compiled from: ILocationClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0013H&J\b\u0010\u0018\u001a\u00020\u0013H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0012\u0010\u0010\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/location/ILocationClient;", "", "allowBackground", "", "getAllowBackground", "()Z", "callback", "Lcom/finogeeks/lib/applet/sdk/location/LocationCallback;", "getCallback", "()Lcom/finogeeks/lib/applet/sdk/location/LocationCallback;", "coordType", "Lcom/finogeeks/lib/applet/sdk/location/CoordType;", "getCoordType", "()Lcom/finogeeks/lib/applet/sdk/location/CoordType;", "highAccuracy", "getHighAccuracy", "singleUpdate", "getSingleUpdate", "destroy", "", "isStarted", "pause", "resume", "startLocation", "stopLocation", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface ILocationClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;
    public static final long LOCATION_SINGLE_UPDATE_TIMEOUT = 5000;

    /* JADX INFO: compiled from: ILocationClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/location/ILocationClient$Companion;", "", "()V", "LOCATION_SINGLE_UPDATE_TIMEOUT", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        public static final long LOCATION_SINGLE_UPDATE_TIMEOUT = 5000;
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ILocationClient.kt */
    public static final class a {
        public static void a(ILocationClient iLocationClient) {
            iLocationClient.stopLocation();
        }
    }

    void destroy();

    boolean getAllowBackground();

    LocationCallback getCallback();

    CoordType getCoordType();

    boolean getHighAccuracy();

    boolean getSingleUpdate();

    boolean isStarted();

    boolean pause();

    boolean resume();

    void startLocation();

    void stopLocation();
}
