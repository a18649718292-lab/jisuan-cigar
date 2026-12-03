package com.finogeeks.lib.applet.main;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.menu.MenuHandler;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.CapsuleView;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: MeasureManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\"B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010 \u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/finogeeks/lib/applet/main/MeasureManager;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Lorg/json/JSONObject;", "getMenuButtonBoundingClientRect", "()Lorg/json/JSONObject;", "", "getNavigationBarHeight", "()F", "", "getNavigationBarHeightInPixel", "()I", "", "initViews", "()V", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "capsuleView", "Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "getCapsuleView$finapplet_release", "()Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "Landroid/widget/LinearLayout;", "container", "Landroid/widget/LinearLayout;", "getContainer", "()Landroid/widget/LinearLayout;", "Lcom/finogeeks/lib/applet/main/host/Host;", "navbarXMLHeight", "F", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class MeasureManager {
    private final FragmentActivity a;
    private final LinearLayout b;
    private final CapsuleView c;
    private final float d;
    private final Host e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.e$a */
    /* JADX INFO: compiled from: MeasureManager.kt */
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

    public MeasureManager(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.e = host;
        FragmentActivity f0 = host.getL();
        this.a = f0;
        LinearLayout linearLayout = new LinearLayout(f0);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(4);
        this.b = linearLayout;
        this.c = new CapsuleView(f0);
        this.d = m.b(f0, f0.getResources().getDimensionPixelSize(R.dimen.fin_applet_navbar_height));
        f();
    }

    private final void f() {
        FrameLayout frameLayout = new FrameLayout(this.a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.height = m.a(frameLayout, d());
        layoutParams.gravity = GravityCompat.END;
        this.b.addView(frameLayout, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 16;
        frameLayout.addView(this.c, layoutParams2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CapsuleView getC() {
        return this.c;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final LinearLayout getB() {
        return this.b;
    }

    public final JSONObject c() {
        View buttonContainer = this.c.getButtonContainer();
        if (buttonContainer != null) {
            return new MenuHandler(this.e).a(buttonContainer);
        }
        return null;
    }

    public final float d() {
        FinAppConfig.UIConfig uiConfig = this.e.getFinAppConfig().getUiConfig();
        Intrinsics.checkExpressionValueIsNotNull(uiConfig, "host.finAppConfig.uiConfig");
        Float navigationBarHeight = uiConfig.getNavigationBarHeight();
        if (navigationBarHeight == null) {
            navigationBarHeight = Float.valueOf(this.d);
        }
        FLog.d$default("MeasureManager", "getNavigationBarHeight : " + navigationBarHeight, null, 4, null);
        return navigationBarHeight.floatValue();
    }

    public final int e() {
        int iDp2pixels = ContextKt.dp2pixels(this.e.getL(), Float.valueOf(d()));
        FLog.d$default("MeasureManager", "getNavigationBarHeightInPixel : " + iDp2pixels, null, 4, null);
        return iDp2pixels;
    }
}
