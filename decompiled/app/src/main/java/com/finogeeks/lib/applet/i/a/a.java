package com.finogeeks.lib.applet.i.a;

import android.app.Application;
import android.content.Context;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.db.entity.FinAppletExtInfo;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletDebugManager.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private final StoreManager a;
    private final String b;

    public a(Context context, String appId) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        this.b = appId;
        StoreManager.a aVar = StoreManager.n;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
        }
        this.a = StoreManager.a.a(aVar, (Application) applicationContext, false, 2, null);
    }

    private final com.finogeeks.lib.applet.d.filestore.a b() {
        return this.a.a();
    }

    public final void a(boolean z) {
        FinAppletExtInfo finAppletExtInfoE = b().e(this.b);
        if (finAppletExtInfoE == null) {
            b().c(new FinAppletExtInfo(this.b, z));
        } else if (finAppletExtInfoE.getEnableDebug() != z) {
            finAppletExtInfoE.setEnableDebug(z);
            b().c(finAppletExtInfoE);
        }
    }

    public final boolean a() {
        FinAppletExtInfo finAppletExtInfoE = b().e(this.b);
        if (finAppletExtInfoE != null) {
            return finAppletExtInfoE.getEnableDebug();
        }
        return false;
    }
}
