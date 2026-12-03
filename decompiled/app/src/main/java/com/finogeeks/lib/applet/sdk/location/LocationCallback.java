package com.finogeeks.lib.applet.sdk.location;

import com.finogeeks.lib.applet.sdk.location.model.Location;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocationCallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/location/LocationCallback;", "", "onFailure", "", f.U, "", "onLocationResult", "location", "Lcom/finogeeks/lib/applet/sdk/location/model/Location;", "onStartLocation", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface LocationCallback {
    void onFailure(String error);

    void onLocationResult(Location location);

    void onStartLocation();
}
