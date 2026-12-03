package com.finogeeks.lib.applet.i.n;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.widget.e;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PageSwipeBackListener.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements com.finogeeks.lib.applet.i.n.a.c {
    private final WeakReference<com.finogeeks.lib.applet.page.b> b;

    /* JADX INFO: compiled from: PageSwipeBackListener.java */
    class a implements e.f {
        final /* synthetic */ com.finogeeks.lib.applet.page.b a;

        a(com.finogeeks.lib.applet.page.b bVar) {
            this.a = bVar;
        }

        @Override // com.finogeeks.lib.applet.widget.e.f
        public void a(String str, boolean z) {
            this.a.u();
            b.this.a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.n.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PageSwipeBackListener.java */
    class ViewOnClickListenerC0094b implements View.OnClickListener {
        final /* synthetic */ com.finogeeks.lib.applet.page.b b;

        ViewOnClickListenerC0094b(b bVar, com.finogeeks.lib.applet.page.b bVar2) {
            this.b = bVar2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.b.c();
        }
    }

    /* JADX INFO: compiled from: PageSwipeBackListener.java */
    class c implements DialogInterface.OnDismissListener {
        final /* synthetic */ com.finogeeks.lib.applet.page.b b;

        c(b bVar, com.finogeeks.lib.applet.page.b bVar2) {
            this.b = bVar2;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            this.b.t();
        }
    }

    /* JADX INFO: compiled from: PageSwipeBackListener.java */
    class d implements Function1<Boolean, Unit> {
        final /* synthetic */ Host b;

        d(b bVar, Host host) {
            this.b = host;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(Boolean bool) {
            if (bool == null || bool.booleanValue()) {
                return null;
            }
            this.b.b(true);
            return null;
        }
    }

    public b(com.finogeeks.lib.applet.page.b bVar) {
        this.b = new WeakReference<>(bVar);
    }

    @Override // com.finogeeks.lib.applet.i.n.a.c
    public void onContentViewSwipedBack() {
        this.b.get().u();
        a();
    }

    @Override // com.finogeeks.lib.applet.i.n.a.d
    public void onEdgeTouch(int i) {
        com.finogeeks.lib.applet.page.b bVar = this.b.get();
        Activity activity = (Activity) (bVar != null ? bVar.getContext() : null);
        if (activity == null || !bVar.b()) {
            return;
        }
        if (!FinAppEnv.INSTANCE.getFinAppConfig().isFloatMode()) {
            com.finogeeks.lib.applet.modules.ext.a.f(activity);
        }
        com.finogeeks.lib.applet.i.n.c.b(activity);
    }

    @Override // com.finogeeks.lib.applet.i.n.a.d
    public void onScrollOverThreshold() {
    }

    @Override // com.finogeeks.lib.applet.i.n.a.d
    public void onScrollStateChange(int i, float f) {
        com.finogeeks.lib.applet.page.b bVar = this.b.get();
        if (bVar == null) {
            return;
        }
        if (i == 1 && bVar.A()) {
            bVar.setEnableGesture(false);
            bVar.a(new a(bVar), new ViewOnClickListenerC0094b(this, bVar), new c(this, bVar));
        } else if (i == 0) {
            Context context = bVar.getContext();
            if (context instanceof Activity) {
                com.finogeeks.lib.applet.i.n.c.a((Activity) context);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        com.finogeeks.lib.applet.page.b bVar = this.b.get();
        if (bVar == null) {
            return;
        }
        Host host = bVar.J;
        if (PlayerWindowManager.INSTANCE.isInFullscreenMode()) {
            PlayerWindowManager.INSTANCE.stopFullscreenMode(host);
        }
        f b = host.getB();
        if (b == null) {
            return;
        }
        if (b.b(bVar)) {
            host.b(true);
        } else {
            host.a(new d(this, host));
        }
    }
}
