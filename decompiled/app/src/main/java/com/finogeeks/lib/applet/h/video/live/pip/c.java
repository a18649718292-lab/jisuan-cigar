package com.finogeeks.lib.applet.h.video.live.pip;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.h.video.live.a;
import com.finogeeks.lib.applet.interfaces.ILivePlayer;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.model.LivePlayerParams;
import com.finogeeks.lib.applet.model.ShowNativeViewParams;
import com.finogeeks.lib.applet.page.PageCore;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: compiled from: LivePlayerContext.kt */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private boolean a;
    private final Host b;
    private final ILivePlayer c;
    private final View d;
    private final PageCore e;

    public c(Host host, ILivePlayer iLivePlayer, View view, PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
        this.c = iLivePlayer;
        this.d = view;
        this.e = pageCore;
    }

    private final ILivePlayer.EventHandler n() {
        ILivePlayer iLivePlayer;
        if (this.d == null || (iLivePlayer = this.c) == null) {
            return null;
        }
        return this.c.onCreateEventHandler(this.b.getL(), iLivePlayer.getShowNativeViewParams().getNativeViewId(), this.d);
    }

    public final void a(boolean z) {
        this.a = z;
    }

    public final Host b() {
        return this.b;
    }

    public final ILivePlayer c() {
        return this.c;
    }

    public final LivePlayerParams d() {
        ILivePlayer iLivePlayer = this.c;
        if (iLivePlayer != null) {
            return iLivePlayer.getLivePlayerParams();
        }
        return null;
    }

    public final View e() {
        return this.d;
    }

    public final String f() {
        ShowNativeViewParams showNativeViewParams;
        ILivePlayer iLivePlayer = this.c;
        if (iLivePlayer == null || (showNativeViewParams = iLivePlayer.getShowNativeViewParams()) == null) {
            return null;
        }
        return showNativeViewParams.getNativeViewId();
    }

    public final PageCore g() {
        return this.e;
    }

    public final boolean h() {
        return PlayerWindowManager.INSTANCE.isLivePlayerInPipMode(this.b);
    }

    public final boolean i() {
        return this.a;
    }

    public final boolean j() {
        ILivePlayer iLivePlayer = this.c;
        return iLivePlayer != null && iLivePlayer.getState() == 27;
    }

    public final void k() throws JSONException {
        if (this.a) {
            PlayerWindowManager.INSTANCE.startLivePlayerPipMode(this);
            this.a = false;
        }
    }

    public final void l() {
        ILivePlayer.EventHandler eventHandlerN = n();
        if (eventHandlerN != null) {
            eventHandlerN.liveplayerStop(MapsKt.emptyMap(), new a());
        }
    }

    public final void m() throws JSONException {
        PlayerWindowManager.INSTANCE.stopLivePlayerPipMode(this.b);
    }

    public static /* synthetic */ void a(c cVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        cVar.b(z);
    }

    public final void b(boolean z) {
        LivePlayerParams livePlayerParamsD;
        ILivePlayer.EventHandler eventHandlerN = n();
        if (eventHandlerN == null || (livePlayerParamsD = d()) == null) {
            return;
        }
        if (z || !Intrinsics.areEqual((Object) livePlayerParamsD.getAutoplay(), (Object) true)) {
            eventHandlerN.livePlayerPlay(MapsKt.emptyMap(), new a());
        }
    }

    public final void a() {
        ILivePlayer iLivePlayer;
        if (this.d == null || (iLivePlayer = this.c) == null) {
            return;
        }
        FragmentActivity f0 = this.b.getL();
        String strF = f();
        if (strF == null) {
            strF = "";
        }
        iLivePlayer.onDestroyLivePlayer(f0, strF, this.d);
    }
}
