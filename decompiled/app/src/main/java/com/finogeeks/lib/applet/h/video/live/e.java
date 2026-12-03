package com.finogeeks.lib.applet.h.video.live;

import android.content.Context;
import android.view.View;
import com.finogeeks.lib.applet.h.video.live.pip.d;
import com.finogeeks.lib.applet.interfaces.ILivePusher;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.page.PageCore;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivePusherServiceManager.kt */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final e c = new e();
    private static final Map<String, ILivePusher> a = new LinkedHashMap();
    private static final Map<String, d> b = new LinkedHashMap();

    private e() {
    }

    public final ILivePusher a(Host host, String livePusherId) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(livePusherId, "livePusherId");
        ILivePusher iLivePusherA = a(host);
        if (iLivePusherA == null) {
            return null;
        }
        a.put(livePusherId, iLivePusherA);
        return iLivePusherA;
    }

    public final d b(String livePusherId) {
        Intrinsics.checkParameterIsNotNull(livePusherId, "livePusherId");
        return b.get(livePusherId);
    }

    public final d c(String livePusherId) {
        Intrinsics.checkParameterIsNotNull(livePusherId, "livePusherId");
        return b.remove(livePusherId);
    }

    public final ILivePusher a(Host host) {
        ILivePusher iLivePusher;
        Intrinsics.checkParameterIsNotNull(host, "host");
        try {
            Map<String, String> mapZ = host.z();
            String str = mapZ != null ? mapZ.get("live-pusher") : null;
            if (str == null) {
                return null;
            }
            Class<?> cls = Class.forName(str);
            try {
                Object objNewInstance = cls.getConstructor(Host.class).newInstance(host);
                if (objNewInstance == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.interfaces.ILivePusher");
                }
                iLivePusher = (ILivePusher) objNewInstance;
                if (iLivePusher == null) {
                    Object objNewInstance2 = cls.newInstance();
                    if (objNewInstance2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.interfaces.ILivePusher");
                    }
                    iLivePusher = (ILivePusher) objNewInstance2;
                }
                return iLivePusher;
            } catch (Exception e) {
                e.printStackTrace();
                iLivePusher = null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final ILivePusher a(String livePusherId) {
        Intrinsics.checkParameterIsNotNull(livePusherId, "livePusherId");
        return a.get(livePusherId);
    }

    public final void a(Context context, String livePusherId, View livePusherView) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(livePusherId, "livePusherId");
        Intrinsics.checkParameterIsNotNull(livePusherView, "livePusherView");
        ILivePusher iLivePusherRemove = a.remove(livePusherId);
        if (iLivePusherRemove != null) {
            iLivePusherRemove.onDestroyLivePusher(context, livePusherId, livePusherView);
        }
    }

    public final d a(Host host, ILivePusher iLivePusher, View view, PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        if (iLivePusher == null || view == null) {
            return null;
        }
        d dVar = new d(host, iLivePusher, view, pageCore);
        b.put(iLivePusher.getShowNativeViewParams().getNativeViewId(), dVar);
        return dVar;
    }
}
