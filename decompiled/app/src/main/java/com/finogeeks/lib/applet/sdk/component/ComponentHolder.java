package com.finogeeks.lib.applet.sdk.component;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.main.host.ComponentHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComponentHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\fJ\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J \u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/component/ComponentHolder;", "", "view", "Landroid/view/View;", "appRunId", "", "(Landroid/view/View;Ljava/lang/String;)V", "getAppRunId", "()Ljava/lang/String;", "getView", "()Landroid/view/View;", "destroy", "", "findHost", "Lcom/finogeeks/lib/applet/main/host/ComponentHost;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ComponentHolder {
    private final View a;
    private final String b;

    public ComponentHolder(View view, String str) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.a = view;
        this.b = str;
    }

    private final ComponentHost a() {
        Host.d dVar = (Host.d) this.a.findViewById(R.id.hostContainer);
        Host host = dVar != null ? dVar.getHost() : null;
        return (ComponentHost) (host instanceof ComponentHost ? host : null);
    }

    public final void destroy() {
        ComponentHost componentHostA = a();
        if (componentHostA != null) {
            if (a.d(componentHostA.getL())) {
                return;
            }
            componentHostA.R();
            ComponentHost.a(componentHostA, (ViewGroup) null, 1, (Object) null);
        }
        ViewParent parent = this.a.getParent();
        ViewGroup viewGroup = (ViewGroup) (parent instanceof ViewGroup ? parent : null);
        if (viewGroup != null) {
            viewGroup.removeView(this.a);
        }
    }

    /* JADX INFO: renamed from: getAppRunId, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: getView, reason: from getter */
    public final View getA() {
        return this.a;
    }

    public final void onActivityResult(int requestCode, int resultCode, Intent data) {
        ComponentHost componentHostA = a();
        if (componentHostA != null) {
            componentHostA.a(requestCode, resultCode, data);
        }
    }
}
