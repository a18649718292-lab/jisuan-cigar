package com.finogeeks.lib.applet.h.video.f;

import android.app.Activity;
import android.content.Context;
import android.view.OrientationEventListener;
import com.finogeeks.lib.applet.externallib.easyphotos.cameralibrary.g.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceDirectionListener.kt */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends OrientationEventListener {
    private int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.a = -1;
        a(context);
    }

    private final void a(Context context) {
        if (!(context instanceof Activity)) {
            context = null;
        }
        Activity activity = (Activity) context;
        if (activity != null) {
            this.a = b(e.a(activity));
        }
    }

    private final int b(int i) {
        if ((i < 0 || 45 < i) && i < 315) {
            return (180 <= i && 315 > i) ? 90 : -90;
        }
        return 0;
    }

    public abstract void a(int i);

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        int iB;
        if (i == -1 || this.a == (iB = b(i))) {
            return;
        }
        a(iB);
        this.a = iB;
    }
}
