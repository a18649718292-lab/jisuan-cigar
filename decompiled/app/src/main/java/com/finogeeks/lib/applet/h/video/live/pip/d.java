package com.finogeeks.lib.applet.h.video.live.pip;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.h.video.live.a;
import com.finogeeks.lib.applet.interfaces.ILivePusher;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.model.LivePusherParams;
import com.finogeeks.lib.applet.model.ShowNativeViewParams;
import com.finogeeks.lib.applet.page.PageCore;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivePusherContext.kt */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private boolean a;
    private final Host b;
    private final ILivePusher c;
    private final View d;
    private final PageCore e;

    public d(Host host, ILivePusher iLivePusher, View view, PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
        this.c = iLivePusher;
        this.d = view;
        this.e = pageCore;
    }

    private final ILivePusher.EventHandler n() {
        ILivePusher iLivePusher;
        if (this.d == null || (iLivePusher = this.c) == null) {
            return null;
        }
        return this.c.onCreateEventHandler(this.b.getL(), iLivePusher.getShowNativeViewParams().getNativeViewId(), this.d);
    }

    public final void a(boolean z) {
        this.a = z;
    }

    public final Host b() {
        return this.b;
    }

    public final ILivePusher c() {
        return this.c;
    }

    public final LivePusherParams d() {
        ILivePusher iLivePusher = this.c;
        if (iLivePusher != null) {
            return iLivePusher.getLivePusherParams();
        }
        return null;
    }

    public final View e() {
        return this.d;
    }

    public final String f() {
        ShowNativeViewParams showNativeViewParams;
        ILivePusher iLivePusher = this.c;
        if (iLivePusher == null || (showNativeViewParams = iLivePusher.getShowNativeViewParams()) == null) {
            return null;
        }
        return showNativeViewParams.getNativeViewId();
    }

    public final PageCore g() {
        return this.e;
    }

    public final boolean h() {
        return PlayerWindowManager.INSTANCE.isLivePusherInPipMode(this.b);
    }

    public final boolean i() {
        return this.a;
    }

    public final boolean j() {
        ILivePusher iLivePusher = this.c;
        return iLivePusher != null && iLivePusher.getState() == 37;
    }

    public final void k() {
        if (this.a) {
            PlayerWindowManager.INSTANCE.startLivePusherPipMode(this);
            this.a = false;
        }
    }

    public final void l() {
        ILivePusher.EventHandler eventHandlerN = n();
        if (eventHandlerN != null) {
            eventHandlerN.livePusherStop(MapsKt.emptyMap(), new a());
        }
    }

    public final void m() {
        PlayerWindowManager.INSTANCE.stopLivePusherPipMode(this.b);
    }

    public static /* synthetic */ void a(d dVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        dVar.b(z);
    }

    public final void b(boolean z) {
        LivePusherParams livePusherParamsD;
        ILivePusher.EventHandler eventHandlerN = n();
        if (eventHandlerN == null || (livePusherParamsD = d()) == null) {
            return;
        }
        if (z || !Intrinsics.areEqual((Object) livePusherParamsD.getAutopush(), (Object) true)) {
            eventHandlerN.livePusherStart(MapsKt.emptyMap(), new a());
        }
    }

    public final void a() {
        ILivePusher iLivePusher;
        if (this.d == null || (iLivePusher = this.c) == null) {
            return;
        }
        FragmentActivity l = this.b.getL();
        String strF = f();
        if (strF == null) {
            strF = "";
        }
        iLivePusher.onDestroyLivePusher(l, strF, this.d);
    }
}
