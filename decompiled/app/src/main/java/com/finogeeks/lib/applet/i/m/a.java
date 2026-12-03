package com.finogeeks.lib.applet.i.m;

import android.content.Context;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.common.DeviceManager;
import com.finogeeks.lib.applet.modules.common.c;
import com.finogeeks.lib.applet.modules.supervise.model.SuperviseInfo;
import com.finogeeks.lib.applet.utils.f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SuperviseManager.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private final Context a;

    public a(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.a = context;
    }

    public final SuperviseInfo a() {
        DeviceManager deviceManager = new DeviceManager(this.a);
        String bundleId = this.a.getPackageName();
        String androidSystemVersion = CommonKt.getAndroidSystemVersion();
        String strA = deviceManager.a();
        String strA2 = c.a();
        String str = strA2 != null ? strA2 : "";
        String strB = f.b(this.a);
        String str2 = strB != null ? strB : "";
        String strC = f.c(this.a);
        String str3 = strC != null ? strC : "";
        Intrinsics.checkExpressionValueIsNotNull(bundleId, "bundleId");
        return new SuperviseInfo(androidSystemVersion, "", "", strA, "", "", "", "", "", str, "", "", str2, str3, bundleId);
    }
}
