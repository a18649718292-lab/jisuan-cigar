package com.finogeeks.lib.applet.api.menu;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.main.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.k;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.CapsuleView;
import com.huawei.hms.network.embedded.q2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.s.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: MenuHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R#\u0010\u001d\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/api/menu/MenuHandler;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Landroid/view/View;", "view", "getCapsuleView", "(Landroid/view/View;)Landroid/view/View;", "buttonContainer", "", "screenOrientation", "Lorg/json/JSONObject;", "getLandscapeMenuButtonBoundingClientRect", "(Landroid/view/View;I)Lorg/json/JSONObject;", "getMenuButtonBoundingClientRect", "(Landroid/view/View;)Lorg/json/JSONObject;", "getPortraitMenuButtonBoundingClientRect", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "resources$delegate", "Lkotlin/Lazy;", "getResources", "()Landroid/content/res/Resources;", "resources", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class MenuHandler {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MenuHandler.class), "resources", "getResources()Landroid/content/res/Resources;"))};
    private final FragmentActivity a;
    private final Lazy b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.s.a$a */
    /* JADX INFO: compiled from: MenuHandler.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.s.a$b */
    /* JADX INFO: compiled from: MenuHandler.kt */
    static final class b extends Lambda implements Function0<Resources> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Resources invoke() {
            return MenuHandler.this.a.getResources();
        }
    }

    static {
        new a(null);
    }

    public MenuHandler(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.c = host;
        this.a = host.getL();
        this.b = LazyKt.lazy(new b());
    }

    private final Resources a() {
        Lazy lazy = this.b;
        KProperty kProperty = d[0];
        return (Resources) lazy.getValue();
    }

    private final View b(View view) {
        Object parent = view.getParent();
        if (parent instanceof CapsuleView) {
            return (View) parent;
        }
        if (parent != null) {
            return b((View) parent);
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.View");
    }

    public final JSONObject a(View buttonContainer) {
        Intrinsics.checkParameterIsNotNull(buttonContainer, "buttonContainer");
        int iScreenOrientation = ContextKt.screenOrientation(this.a);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("horizontal", a(buttonContainer, iScreenOrientation));
            jSONObject.put("vertical", b(buttonContainer, iScreenOrientation));
        } catch (Exception e) {
            e.printStackTrace();
        }
        FLog.d$default("MenuHandler", "getMenuButtonBoundingClientRect:" + jSONObject, null, 4, null);
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0086  */
    public final JSONObject b(View buttonContainer, int i) {
        float fA;
        Intrinsics.checkParameterIsNotNull(buttonContainer, "buttonContainer");
        Resources resources = a();
        Intrinsics.checkExpressionValueIsNotNull(resources, "resources");
        float f = resources.getDisplayMetrics().density;
        int width = buttonContainer.getWidth();
        int i2 = (int) (width / f);
        int height = (int) (buttonContainer.getHeight() / f);
        View viewB = b(buttonContainer);
        ViewParent parent = viewB.getParent();
        if (!(parent instanceof ViewGroup)) {
            parent = null;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        int iIntValue = s.a(viewGroup != null ? Integer.valueOf(viewGroup.getLeft()) : null).intValue();
        int top = viewB.getTop();
        JSONObject jSONObject = new JSONObject();
        if (i == 2) {
            fA = (k.a(this.c) - (k.b(this.c) - (iIntValue + width))) - width;
        } else {
            fA = iIntValue;
        }
        int i3 = (int) (fA / f);
        if (ContextKt.isTablet(this.a)) {
            f b2 = this.c.getB();
            if (!Intrinsics.areEqual(b2 != null ? b2.f : null, AppConfig.PAGE_ORIENTATION_LANDSCAPE)) {
                top += ContextKt.getStatusBarHeightInPixel(this.a);
            }
        } else {
            top += ContextKt.getStatusBarHeightInPixel(this.a);
        }
        int i4 = (int) (top / f);
        try {
            jSONObject.put("width", i2).put("height", height).put("left", i3).put("top", i4).put("right", i3 + i2).put("bottom", i4 + height);
            FLog.d$default("MenuHandler", "getMenuButtonBoundingClientRect(portrait):" + jSONObject, null, 4, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public final JSONObject a(View buttonContainer, int i) {
        float fA;
        Intrinsics.checkParameterIsNotNull(buttonContainer, "buttonContainer");
        Resources resources = a();
        Intrinsics.checkExpressionValueIsNotNull(resources, "resources");
        float f = resources.getDisplayMetrics().density;
        int width = buttonContainer.getWidth();
        int i2 = (int) (width / f);
        int height = (int) (buttonContainer.getHeight() / f);
        View viewB = b(buttonContainer);
        ViewParent parent = viewB.getParent();
        if (!(parent instanceof ViewGroup)) {
            parent = null;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        int iIntValue = s.a(viewGroup != null ? Integer.valueOf(viewGroup.getLeft()) : null).intValue();
        int top = viewB.getTop();
        JSONObject jSONObject = new JSONObject();
        if (i == 2) {
            fA = iIntValue;
        } else {
            fA = (k.a(this.c) - (k.b(this.c) - (iIntValue + width))) - width;
        }
        int i3 = (int) (fA / f);
        FinAppConfig.UIConfig uiConfig = this.c.getFinAppConfig().getUiConfig();
        Intrinsics.checkExpressionValueIsNotNull(uiConfig, "host.finAppConfig.uiConfig");
        if (!uiConfig.isHideLandscapeStatusBar()) {
            top += ContextKt.getStatusBarHeightInPixel(this.a);
        }
        int i4 = (int) (top / f);
        try {
            jSONObject.put("width", i2).put("height", height).put("left", i3).put("top", i4).put("right", i3 + i2).put("bottom", i4 + height);
            FLog.d$default("MenuHandler", "getMenuButtonBoundingClientRect(landscape):" + jSONObject, null, 4, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
