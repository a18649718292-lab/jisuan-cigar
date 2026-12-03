package com.finogeeks.mop.plugins.modules.location;

import android.location.Location;
import com.huawei.hms.network.embedded.r3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static final boolean a(Location location, Location location2) {
        Intrinsics.checkParameterIsNotNull(location, "location");
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > ((long) r3.PING_TYPE_LOWER_CONSUMPTION_TIME);
        boolean z2 = time < ((long) (-120000));
        boolean z3 = time > 0;
        if (z) {
            return true;
        }
        if (z2) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = accuracy > 200;
        boolean zA = a(location.getProvider(), location2.getProvider());
        if (z5) {
            return true;
        }
        if (!z3 || z4) {
            return z3 && !z6 && zA;
        }
        return true;
    }

    private static final boolean a(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return Intrinsics.areEqual(str, str2);
    }
}
