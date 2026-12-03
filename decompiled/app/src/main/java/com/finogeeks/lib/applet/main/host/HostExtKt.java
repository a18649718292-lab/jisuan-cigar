package com.finogeeks.lib.applet.main.host;

import android.view.View;
import android.view.ViewParent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HostExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0007¨\u0006\u0003"}, d2 = {"findHostFromParent", "Lcom/finogeeks/lib/applet/main/host/Host;", "Landroid/view/View;", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class HostExtKt {
    public static final Host findHostFromParent(View findHostFromParent) {
        Intrinsics.checkParameterIsNotNull(findHostFromParent, "$this$findHostFromParent");
        if (findHostFromParent instanceof Host.d) {
            return ((Host.d) findHostFromParent).getHost();
        }
        ViewParent parent = findHostFromParent.getParent();
        if (parent == null) {
            return null;
        }
        while (!(parent instanceof Host.d)) {
            parent = parent != null ? parent.getParent() : null;
            if (parent == null) {
                return null;
            }
        }
        return ((Host.d) parent).getHost();
    }
}
