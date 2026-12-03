package com.finogeeks.lib.applet.main.state.load;

import android.app.Activity;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.report.model.EventKt;
import com.finogeeks.lib.applet.utils.f1;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.g.h, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinGameServiceLoadState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/load/FinGameServiceLoadState;", "Lcom/finogeeks/lib/applet/main/state/load/FinAppletLoadState;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "onCreate", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinGameServiceLoadState extends b {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.g.h$a */
    /* JADX INFO: compiled from: FinGameServiceLoadState.kt */
    static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            GameManager.c cVar = GameManager.r;
            Activity b = FinGameServiceLoadState.this.getB();
            if (b == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.FinAppHomeActivity");
            }
            cVar.a((FinAppHomeActivity) b).f();
            FinGameServiceLoadState.this.j().a(EventKt.APPLET_START_TYPE_COLD, "", null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinGameServiceLoadState(Host host) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
    }

    @Override // com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() {
        super.p();
        f1.a().post(new a());
    }
}
