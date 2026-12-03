package com.finogeeks.lib.applet.modules.common.e;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.a0;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Resources.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\b\u0010\b\u001a\u00020\tH\u0000\u001a\u0014\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"hasLogDiffDensity", "", "hasLogDiffDensityDpi", "hasLogDiffScreenHeightDp", "hasLogDiffScreenWidthDp", "systemResources", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "resetDiffDensityLogStatus", "", "setupConfig", "isApplicationResources", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class a {
    private static final Resources a = Resources.getSystem();
    private static boolean b;
    private static boolean c;
    private static boolean d;
    private static boolean e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.common.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Resources.kt */
    static final class C0158a extends Lambda implements Function0<Unit> {
        final /* synthetic */ DisplayMetrics b;
        final /* synthetic */ float c;
        final /* synthetic */ int d;
        final /* synthetic */ Configuration e;
        final /* synthetic */ int f;
        final /* synthetic */ int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0158a(DisplayMetrics displayMetrics, float f, int i, Configuration configuration, int i2, int i3) {
            super(0);
            this.b = displayMetrics;
            this.c = f;
            this.d = i;
            this.e = configuration;
            this.f = i2;
            this.g = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String str;
            if (a.b || this.b.density == this.c) {
                str = "";
            } else {
                a.b = true;
                str = "\ndensity:" + this.b.density + " system:" + this.c;
            }
            if (!a.c && this.b.densityDpi != this.d) {
                a.c = true;
                str = (str + "\n") + "densityDpi:" + this.b.densityDpi + " system:" + this.d;
            }
            if (!a.d && this.e.screenWidthDp != this.f) {
                a.d = true;
                str = (str + "\n") + "screenWidthDp:" + this.e.screenWidthDp + " system:" + this.f;
            }
            if (!a.e && this.e.screenHeightDp != this.g) {
                a.e = true;
                str = (str + "\n") + "screenHeightDp:" + this.e.screenHeightDp + " system:" + this.g;
            }
            if (str.length() > 0) {
                FLog.d$default("Resources", "diff density " + str, null, 4, null);
            }
        }
    }

    public static final void e() {
        b = false;
        c = false;
        d = false;
        e = false;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a0 A[PHI: r2
  0x00a0: PHI (r2v4 boolean) = (r2v3 boolean), (r2v5 boolean) binds: [B:23:0x0079, B:28:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void a(Resources setupConfig, boolean z) {
        boolean zIsAutoFixDensity;
        Intrinsics.checkParameterIsNotNull(setupConfig, "$this$setupConfig");
        DisplayMetrics displayMetrics = setupConfig.getDisplayMetrics();
        Configuration configuration = setupConfig.getConfiguration();
        Resources systemResources = a;
        Intrinsics.checkExpressionValueIsNotNull(systemResources, "systemResources");
        DisplayMetrics displayMetrics2 = systemResources.getDisplayMetrics();
        Intrinsics.checkExpressionValueIsNotNull(systemResources, "systemResources");
        Configuration configuration2 = systemResources.getConfiguration();
        float f = displayMetrics2.density;
        int i = displayMetrics2.densityDpi;
        int i2 = configuration2.screenWidthDp;
        int i3 = configuration2.screenHeightDp;
        new C0158a(displayMetrics, f, i, configuration, i2, i3).invoke2();
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        boolean z2 = false;
        if (finAppConfig != null) {
            zIsAutoFixDensity = finAppConfig.isAutoFixDensity();
        } else {
            zIsAutoFixDensity = FinAppEnv.INSTANCE.isInit() ? FinAppEnv.INSTANCE.getFinAppConfig().isAutoFixDensity() : false;
        }
        boolean z3 = true;
        if (zIsAutoFixDensity) {
            if (displayMetrics.density != f) {
                displayMetrics.density = f;
                z2 = true;
            }
            if (displayMetrics.densityDpi != i) {
                displayMetrics.densityDpi = i;
                z2 = true;
            }
            if (configuration.screenWidthDp != i2) {
                configuration.screenWidthDp = i2;
                z2 = true;
            }
            if (configuration.screenHeightDp != i3) {
                configuration.screenHeightDp = i3;
                z2 = true;
            }
        }
        if (z) {
            z3 = z2;
        } else {
            if (configuration.fontScale != 1.0f) {
                configuration.fontScale = 1.0f;
                z2 = true;
            }
            Locale localeB = a0.a.b();
            if (!Intrinsics.areEqual(configuration.locale, localeB)) {
                a0 a0Var = a0.a;
                Intrinsics.checkExpressionValueIsNotNull(configuration, "configuration");
                a0Var.a(configuration, localeB);
            } else {
                z3 = z2;
            }
        }
        if (z3) {
            setupConfig.updateConfiguration(configuration, displayMetrics);
        }
    }
}
