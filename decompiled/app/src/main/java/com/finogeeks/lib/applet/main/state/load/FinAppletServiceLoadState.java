package com.finogeeks.lib.applet.main.state.load;

import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.load.IFinAppletLoader;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.d1;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.g.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletServiceLoadState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/load/FinAppletServiceLoadState;", "Lcom/finogeeks/lib/applet/main/state/load/FinAppletLoadState;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "loadService", "()V", "onCreate", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletServiceLoadState extends b {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.g.e$a */
    /* JADX INFO: compiled from: FinAppletServiceLoadState.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletServiceLoadState(Host host) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
    }

    private final void s() {
        if (c().getD()) {
            FLog.d$default("ServiceLoadState", "loadService() isServiceReady", null, 4, null);
            return;
        }
        if (k().getPackageManager().getF()) {
            if (c().getC()) {
                return;
            }
            IFinAppletLoader.a.a(i(), "load_service_start", null, 0L, false, null, 22, null);
            c().c();
            return;
        }
        File file = new File(b().getMiniAppSourcePath(getB()), "service.html");
        if (!file.exists() && com.finogeeks.lib.applet.m.a.a.a(g().getAppId())) {
            d1.c(getE(), "service.html");
        }
        if (file.exists()) {
            IFinAppletLoader.a.a(i(), "load_service_start", null, 0L, false, null, 22, null);
            c().h();
        } else {
            FLog.d$default("ServiceLoadState", "loadService() service.html not found", null, 4, null);
            j().a(new Error(Error.ErrorCodeServiceFileNotFound, "", u.a(getB().getString(R.string.fin_applet_service_file_not_found), null, 1, null)), false);
        }
    }

    @Override // com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() {
        super.p();
        s();
    }
}
