package com.finogeeks.lib.applet.page.n.input;

import android.widget.FrameLayout;
import com.finogeeks.lib.applet.page.PageCore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.m, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TextEditorsLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/input/TextEditorsLayout;", "Landroid/widget/FrameLayout;", "pageCore", "Lcom/finogeeks/lib/applet/page/PageCore;", "(Lcom/finogeeks/lib/applet/page/PageCore;)V", "value", "", "isEmbedded", "()Z", "setEmbedded", "(Z)V", "getPageCore", "()Lcom/finogeeks/lib/applet/page/PageCore;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class TextEditorsLayout extends FrameLayout {
    private final PageCore b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.m$a */
    /* JADX INFO: compiled from: TextEditorsLayout.kt */
    static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextEditorsLayout.this.setAlpha(0.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextEditorsLayout(PageCore pageCore) {
        super(pageCore.getContext());
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        this.b = pageCore;
    }

    /* JADX INFO: renamed from: getPageCore, reason: from getter */
    public final PageCore getB() {
        return this.b;
    }

    public final void setEmbedded(boolean z) {
        if (z) {
            post(new a());
        }
    }
}
