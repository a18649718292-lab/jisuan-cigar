package com.finogeeks.lib.applet.adaptive;

import android.R;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.content.ContextCompat;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserver;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.base.BaseActivity;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.k;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.Page;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.a.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Adaptive.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\r\u001a\u0004\u0018\u00010\u0012H\u0003J\u0006\u0010\u0017\u001a\u00020\u0016J\b\u0010\u0018\u001a\u00020\nH\u0002J\b\u0010\u0019\u001a\u00020\u0016H\u0017J\b\u0010\u001a\u001a\u00020\u0016H\u0016J\u0010\u0010\u001b\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001a\u0010\u001c\u001a\u00020\u00162\b\u0010\r\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u001eH\u0017J\b\u0010\u001f\u001a\u00020\u0016H\u0016J\b\u0010 \u001a\u00020\u0016H\u0016J\u0018\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000eH\u0016J\b\u0010$\u001a\u00020\u0016H\u0016J\b\u0010%\u001a\u00020\u0016H\u0016J\u0006\u0010\u0013\u001a\u00020\u0016J\u0006\u0010&\u001a\u00020\u0016J\b\u0010'\u001a\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u000e\u0010\f\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/finogeeks/lib/applet/adaptive/Adaptive;", "Lcom/finogeeks/lib/applet/modules/base/BaseActivity$Callback;", "Lcom/finogeeks/lib/applet/lifecycle/LifecycleObserver;", "Lcom/finogeeks/lib/applet/main/host/Host$Callback;", q2.b, "Lcom/finogeeks/lib/applet/modules/base/BaseActivity;", "(Lcom/finogeeks/lib/applet/modules/base/BaseActivity;)V", "adaptiveAspectRatio", "", "isFloatMode", "", "()Z", "maxAspectRatio", "orientation", "", "getOrientation", "()I", "pageOrientation", "", "pauseResize", "resizeable", "applyOrientation", "", "init", "isResizeable", "onCreate", "onDestroy", "onOrientationChanged", "onPageOrientationChange", "appPage", "Lcom/finogeeks/lib/applet/page/AppPage;", "onPause", "onResume", "onScreenSizeChanged", "screenWidthDp", "screenHeightDp", "onStart", "onStop", "resumeResize", "updateHostContainerSize", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class Adaptive implements BaseActivity.a, LifecycleObserver, Host.a {
    private boolean b;
    private final float c;
    private final float d;
    private String e;
    private boolean f;
    private final BaseActivity g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.a.b$a */
    /* JADX INFO: compiled from: Adaptive.kt */
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ ViewGroup c;

        a(ViewGroup viewGroup) {
            this.c = viewGroup;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewGroup content = this.c;
            Intrinsics.checkExpressionValueIsNotNull(content, "content");
            content.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            Adaptive.this.g();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.a.b$b */
    /* JADX INFO: compiled from: Adaptive.kt */
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ ViewGroup c;

        b(ViewGroup viewGroup) {
            this.c = viewGroup;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewGroup content = this.c;
            Intrinsics.checkExpressionValueIsNotNull(content, "content");
            content.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            Adaptive.this.g();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.a.b$c */
    /* JADX INFO: compiled from: Adaptive.kt */
    static final class c extends Lambda implements Function4<Integer, Integer, Integer, Integer, Unit> {
        c() {
            super(4);
        }

        public final void a(int i, int i2, int i3, int i4) {
            if (Adaptive.this.g instanceof FinAppHomeActivity) {
                Host.d dVarP = ((FinAppHomeActivity) Adaptive.this.g).a().p();
                if (dVarP.getPaddingLeft() == i && dVarP.getPaddingRight() == i && dVarP.getPaddingTop() == i2 && dVarP.getPaddingBottom() == i2) {
                    return;
                }
                dVarP.setPadding(i, i2, i3, i4);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) Adaptive.this.g.findViewById(R.id.content);
            if (viewGroup.getPaddingLeft() == i && viewGroup.getPaddingRight() == i && viewGroup.getPaddingTop() == i2 && viewGroup.getPaddingBottom() == i2) {
                return;
            }
            viewGroup.setPadding(i, i2, i3, i4);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
            a(num.intValue(), num2.intValue(), num3.intValue(), num4.intValue());
            return Unit.INSTANCE;
        }
    }

    public Adaptive(BaseActivity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        this.g = activity;
        this.b = f();
        this.c = 1.5f;
        this.d = 1.7777778f;
        this.e = "auto";
    }

    private final int d() {
        return this.g.getOrientation();
    }

    private final boolean e() {
        BaseActivity baseActivity = this.g;
        return (baseActivity instanceof FinAppHomeActivity) && ((FinAppHomeActivity) baseActivity).a().getFinAppConfig().isFloatMode();
    }

    private final boolean f() {
        return ContextKt.isTablet(this.g) && (this.g instanceof FinAppHomeActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:41:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    public final void g() {
        float f;
        float f2;
        c cVar = new c();
        int i = 0;
        if (this.f || !this.b) {
            cVar.a(0, 0, 0, 0);
            return;
        }
        int iB = k.b(this.g);
        int iA = k.a(this.g);
        if (d() == 2) {
            f = iB;
            f2 = iA;
        } else {
            f = iA;
            f2 = iB;
        }
        float f3 = f / f2;
        float f4 = iB;
        float f5 = iA;
        float f6 = this.d;
        float f7 = 2;
        int i2 = (int) ((f4 - (f5 / f6)) / f7);
        int i3 = (int) ((f5 - (f4 / f6)) / f7);
        String str = this.g instanceof FinAppHomeActivity ? this.e : f.k;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 3005871) {
                if (iHashCode == 1430647483 && str.equals(AppConfig.PAGE_ORIENTATION_LANDSCAPE)) {
                    if (d() == 2 && f3 >= this.c) {
                    }
                } else if (d() == 1 || f3 < this.c) {
                    i = i2;
                }
                i3 = 0;
            } else if (str.equals("auto")) {
                if (d() == 2) {
                    if (f3 >= this.c) {
                    }
                } else if (f3 < this.c) {
                    i = i2;
                }
                i3 = 0;
            } else {
                if (d() == 1) {
                    i = i2;
                } else {
                    i = i2;
                }
                i3 = 0;
            }
        } else {
            if (d() == 1) {
                i = i2;
            } else {
                i = i2;
            }
            i3 = 0;
        }
        cVar.a(i, i3, i, i3);
    }

    public final void c() {
        this.f = false;
        g();
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onCreate() {
        if (ContextKt.isCar(this.g)) {
            if (e()) {
                this.g.setRequestedOrientation(13);
                return;
            } else {
                this.g.setRequestedOrientation(2);
                return;
            }
        }
        if (ContextKt.isTelevision(this.g)) {
            if (e()) {
                this.g.setRequestedOrientation(13);
                return;
            } else {
                this.g.setRequestedOrientation(1);
                return;
            }
        }
        if (!e()) {
            this.g.removeCallback(this);
            this.g.addCallback(this);
        }
        if (!(this.g instanceof FinAppHomeActivity)) {
            onOrientationChanged(d());
            return;
        }
        if (!e()) {
            ((FinAppHomeActivity) this.g).a().b(this);
            ((FinAppHomeActivity) this.g).a().a((Host.a) this);
        }
        if (!ContextKt.isTablet(this.g)) {
            if (e()) {
                ((FinAppHomeActivity) this.g).setRequestedOrientation(13);
            }
        } else if (e()) {
            ((FinAppHomeActivity) this.g).setRequestedOrientation(13);
        } else {
            ((FinAppHomeActivity) this.g).a(13);
            ((ViewGroup) this.g.findViewById(R.id.content)).setBackgroundColor(ContextCompat.getColor(this.g, com.finogeeks.lib.applet.R.color.fin_color_adaptive_resizeable_bg_auto));
        }
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onDestroy() {
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity.a
    public void onOrientationChanged(int orientation) {
        ViewGroup content = (ViewGroup) this.g.findViewById(R.id.content);
        Intrinsics.checkExpressionValueIsNotNull(content, "content");
        content.getViewTreeObserver().addOnGlobalLayoutListener(new a(content));
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onPause() {
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onResume() {
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onStart() {
    }

    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserver
    public void onStop() {
    }

    public final void a() {
        this.g.getLifecycleRegistry().addObserver(this);
    }

    public final void b() {
        this.f = true;
        g();
    }

    @Override // com.finogeeks.lib.applet.modules.base.BaseActivity.a
    public void a(int i, int i2) {
        boolean zF = f();
        if (this.b != zF) {
            this.b = zF;
            onCreate();
            BaseActivity baseActivity = this.g;
            if (baseActivity instanceof FinAppHomeActivity) {
                Page pageR = ((FinAppHomeActivity) baseActivity).a().r();
                if (!(pageR instanceof com.finogeeks.lib.applet.page.b)) {
                    pageR = null;
                }
                com.finogeeks.lib.applet.page.b bVar = (com.finogeeks.lib.applet.page.b) pageR;
                if (bVar != null) {
                    a(this.e, bVar);
                }
            }
        }
        ViewGroup content = (ViewGroup) this.g.findViewById(R.id.content);
        Intrinsics.checkExpressionValueIsNotNull(content, "content");
        content.getViewTreeObserver().addOnGlobalLayoutListener(new b(content));
    }

    @Override // com.finogeeks.lib.applet.main.host.Host.a
    public void a(String str, com.finogeeks.lib.applet.page.b appPage) {
        Intrinsics.checkParameterIsNotNull(appPage, "appPage");
        FLog.d$default("onPageOrientationChange", "orientation: " + str + ", isPhone: " + ContextKt.isPhone(this.g) + ", isTablet: " + ContextKt.isTablet(this.g), null, 4, null);
        boolean zIsPhone = ContextKt.isPhone(this.g);
        String str2 = AppConfig.PAGE_ORIENTATION_PORTRAIT;
        if (zIsPhone) {
            if (str != null) {
                str2 = str;
            }
            this.e = str2;
            a(str);
            return;
        }
        if (ContextKt.isTablet(this.g)) {
            if (str != null) {
                str2 = str;
            }
            this.e = str2;
            BaseActivity baseActivity = this.g;
            if (baseActivity instanceof FinAppHomeActivity) {
                FinAppConfig.UIConfig uiConfig = ((FinAppHomeActivity) baseActivity).a().getFinAppConfig().getUiConfig();
                Intrinsics.checkExpressionValueIsNotNull(uiConfig, "activity.appHost.finAppConfig.uiConfig");
                if (uiConfig.isResizableOrientationLocked()) {
                    a(str);
                }
            }
            g();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    private final void a(String str) {
        int i;
        BaseActivity baseActivity = this.g;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 3005871) {
                if (iHashCode == 1430647483 && str.equals(AppConfig.PAGE_ORIENTATION_LANDSCAPE)) {
                    i = 11;
                } else {
                    i = 1;
                }
            } else if (str.equals("auto")) {
                i = 2;
            } else {
                i = 1;
            }
        } else {
            i = 1;
        }
        baseActivity.setRequestedOrientation(i);
    }
}
