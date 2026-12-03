package com.finogeeks.lib.applet.h.video.live;

import android.content.Context;
import android.view.View;
import com.finogeeks.lib.applet.interfaces.ILivePlayer;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.page.PageCore;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivePlayerServiceManager.kt */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final c c = new c();
    private static final Map<String, ILivePlayer> a = new LinkedHashMap();
    private static final Map<String, com.finogeeks.lib.applet.h.video.live.pip.c> b = new LinkedHashMap();

    private c() {
    }

    public final ILivePlayer a(Host host, String livePlayerId) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(livePlayerId, "livePlayerId");
        ILivePlayer iLivePlayerA = a(host);
        if (iLivePlayerA == null) {
            return null;
        }
        a.put(livePlayerId, iLivePlayerA);
        return iLivePlayerA;
    }

    public final com.finogeeks.lib.applet.h.video.live.pip.c b(String livePlayerId) {
        Intrinsics.checkParameterIsNotNull(livePlayerId, "livePlayerId");
        return b.get(livePlayerId);
    }

    public final com.finogeeks.lib.applet.h.video.live.pip.c c(String livePlayerId) {
        Intrinsics.checkParameterIsNotNull(livePlayerId, "livePlayerId");
        return b.remove(livePlayerId);
    }

    public final ILivePlayer a(Host host) {
        ILivePlayer iLivePlayer;
        Intrinsics.checkParameterIsNotNull(host, "host");
        try {
            Map<String, String> mapZ = host.z();
            String str = mapZ != null ? mapZ.get("live-player") : null;
            if (str == null) {
                return null;
            }
            Class<?> cls = Class.forName(str);
            try {
                Object objNewInstance = cls.getConstructor(Host.class).newInstance(host);
                if (objNewInstance == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.interfaces.ILivePlayer");
                }
                iLivePlayer = (ILivePlayer) objNewInstance;
                if (iLivePlayer == null) {
                    Object objNewInstance2 = cls.newInstance();
                    if (objNewInstance2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.interfaces.ILivePlayer");
                    }
                    iLivePlayer = (ILivePlayer) objNewInstance2;
                }
                return iLivePlayer;
            } catch (Exception e) {
                e.printStackTrace();
                iLivePlayer = null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final ILivePlayer a(String livePlayerId) {
        Intrinsics.checkParameterIsNotNull(livePlayerId, "livePlayerId");
        return a.get(livePlayerId);
    }

    public final void a(Context context, String livePlayerId, View livePlayerView) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(livePlayerId, "livePlayerId");
        Intrinsics.checkParameterIsNotNull(livePlayerView, "livePlayerView");
        ILivePlayer iLivePlayerRemove = a.remove(livePlayerId);
        if (iLivePlayerRemove != null) {
            iLivePlayerRemove.onDestroyLivePlayer(context, livePlayerId, livePlayerView);
        }
    }

    public final com.finogeeks.lib.applet.h.video.live.pip.c a(Host host, ILivePlayer iLivePlayer, View view, PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        if (iLivePlayer == null || view == null) {
            return null;
        }
        com.finogeeks.lib.applet.h.video.live.pip.c cVar = new com.finogeeks.lib.applet.h.video.live.pip.c(host, iLivePlayer, view, pageCore);
        b.put(iLivePlayer.getShowNativeViewParams().getNativeViewId(), cVar);
        return cVar;
    }
}
