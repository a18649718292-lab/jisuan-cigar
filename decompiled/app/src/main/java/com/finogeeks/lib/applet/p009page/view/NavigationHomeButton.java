package com.finogeeks.lib.applet.p009page.view;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.modules.ext.m;
import com.umeng.analytics.pro.f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: NavigationHomeButton.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(J\u000e\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020\u0017R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0012\u0010\u000eR\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006+"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/NavigationHomeButton;", "Landroid/widget/FrameLayout;", f.X, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "btnDarkBackground", "Landroid/graphics/drawable/LayerDrawable;", "getBtnDarkBackground", "()Landroid/graphics/drawable/LayerDrawable;", "btnDarkBackground$delegate", "Lkotlin/Lazy;", "btnLightBackground", "getBtnLightBackground", "btnLightBackground$delegate", "button", "Landroid/widget/ImageButton;", "buttonStyle", "", "navHomeConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$NavHomeConfig;", "getNavHomeConfig", "()Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$NavHomeConfig;", "navHomeConfig$delegate", "onButtonClickListener", "Landroid/view/View$OnClickListener;", "getOnButtonClickListener", "()Landroid/view/View$OnClickListener;", "setOnButtonClickListener", "(Landroid/view/View$OnClickListener;)V", "getAdjustedButtonBgRadius", "", "setButtonContentDescription", "", "contentDescription", "", "setButtonStyle", "type", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class NavigationHomeButton extends FrameLayout {
    static final /* synthetic */ KProperty[] g = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NavigationHomeButton.class), "navHomeConfig", "getNavHomeConfig()Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$NavHomeConfig;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NavigationHomeButton.class), "btnLightBackground", "getBtnLightBackground()Landroid/graphics/drawable/LayerDrawable;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NavigationHomeButton.class), "btnDarkBackground", "getBtnDarkBackground()Landroid/graphics/drawable/LayerDrawable;"))};
    private final Lazy b;
    private ImageButton c;
    private final Lazy d;
    private final Lazy e;
    private View.OnClickListener f;

    /* JADX INFO: compiled from: NavigationHomeButton.kt */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View.OnClickListener f = NavigationHomeButton.this.getF();
            if (f != null) {
                f.onClick(view);
            }
        }
    }

    /* JADX INFO: compiled from: NavigationHomeButton.kt */
    static final class b extends Lambda implements Function0<LayerDrawable> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final LayerDrawable invoke() {
            StateListDrawable stateListDrawable = new StateListDrawable();
            float adjustedButtonBgRadius = NavigationHomeButton.this.getAdjustedButtonBgRadius();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(NavigationHomeButton.this.getNavHomeConfig().bgDarkColor);
            gradientDrawable.setCornerRadius(adjustedButtonBgRadius);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(436207616);
            gradientDrawable2.setCornerRadius(adjustedButtonBgRadius);
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2}));
            stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setShape(0);
            NavigationHomeButton navigationHomeButton = NavigationHomeButton.this;
            gradientDrawable3.setCornerRadius(m.a(navigationHomeButton, navigationHomeButton.getNavHomeConfig().cornerRadius));
            NavigationHomeButton navigationHomeButton2 = NavigationHomeButton.this;
            gradientDrawable3.setStroke(m.a(navigationHomeButton2, navigationHomeButton2.getNavHomeConfig().borderWidth), NavigationHomeButton.this.getNavHomeConfig().borderDarkColor);
            return new LayerDrawable(new Drawable[]{stateListDrawable, gradientDrawable3});
        }
    }

    /* JADX INFO: compiled from: NavigationHomeButton.kt */
    static final class c extends Lambda implements Function0<LayerDrawable> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final LayerDrawable invoke() {
            StateListDrawable stateListDrawable = new StateListDrawable();
            float adjustedButtonBgRadius = NavigationHomeButton.this.getAdjustedButtonBgRadius();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(NavigationHomeButton.this.getNavHomeConfig().bgLightColor);
            gradientDrawable.setCornerRadius(adjustedButtonBgRadius);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(1308622847);
            gradientDrawable2.setCornerRadius(adjustedButtonBgRadius);
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2}));
            stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setShape(0);
            NavigationHomeButton navigationHomeButton = NavigationHomeButton.this;
            gradientDrawable3.setCornerRadius(m.a(navigationHomeButton, navigationHomeButton.getNavHomeConfig().cornerRadius));
            NavigationHomeButton navigationHomeButton2 = NavigationHomeButton.this;
            gradientDrawable3.setStroke(m.a(navigationHomeButton2, navigationHomeButton2.getNavHomeConfig().borderWidth), NavigationHomeButton.this.getNavHomeConfig().borderLightColor);
            return new LayerDrawable(new Drawable[]{stateListDrawable, gradientDrawable3});
        }
    }

    /* JADX INFO: compiled from: NavigationHomeButton.kt */
    static final class d extends Lambda implements Function0<FinAppConfig.UIConfig.NavHomeConfig> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:14:0x0039  */
        @Override // kotlin.jvm.functions.Function0
        public final FinAppConfig.UIConfig.NavHomeConfig invoke() {
            FinAppConfig.UIConfig uiConfig;
            FinAppConfig.UIConfig.NavHomeConfig navHomeConfig;
            FinAppConfig.UIConfig uiConfig2;
            FinAppClient finAppClient = FinAppClient.INSTANCE;
            Context context = NavigationHomeButton.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            if (finAppClient.isFinAppProcess(context)) {
                FinAppConfig finAppConfigOrNull = FinAppEnv.INSTANCE.getFinAppConfigOrNull();
                if (finAppConfigOrNull == null || (uiConfig2 = finAppConfigOrNull.getUiConfig()) == null) {
                    navHomeConfig = null;
                } else {
                    navHomeConfig = uiConfig2.getNavHomeConfig();
                }
            } else {
                FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
                if (finAppConfig == null || (uiConfig = finAppConfig.getUiConfig()) == null) {
                    navHomeConfig = null;
                } else {
                    navHomeConfig = uiConfig.getNavHomeConfig();
                }
            }
            return navHomeConfig != null ? navHomeConfig : new FinAppConfig.UIConfig.NavHomeConfig();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationHomeButton(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.b = LazyKt.lazy(new d());
        this.c = new ImageButton(getContext());
        this.d = LazyKt.lazy(new c());
        this.e = LazyKt.lazy(new b());
        addView(this.c, new FrameLayout.LayoutParams(m.a(this, getNavHomeConfig().width), m.a(this, getNavHomeConfig().height)));
        this.c.setImportantForAccessibility(1);
        setButtonStyle("dark");
        this.c.setOnClickListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getAdjustedButtonBgRadius() {
        return m.a(this, getNavHomeConfig().cornerRadius) + (m.a(this, getNavHomeConfig().borderWidth) / 2.0f);
    }

    private final LayerDrawable getBtnDarkBackground() {
        Lazy lazy = this.e;
        KProperty kProperty = g[2];
        return (LayerDrawable) lazy.getValue();
    }

    private final LayerDrawable getBtnLightBackground() {
        Lazy lazy = this.d;
        KProperty kProperty = g[1];
        return (LayerDrawable) lazy.getValue();
    }

    public final FinAppConfig.UIConfig.NavHomeConfig getNavHomeConfig() {
        Lazy lazy = this.b;
        KProperty kProperty = g[0];
        return (FinAppConfig.UIConfig.NavHomeConfig) lazy.getValue();
    }

    /* JADX INFO: renamed from: getOnButtonClickListener, reason: from getter */
    public final View.OnClickListener getF() {
        return this.f;
    }

    public final void setButtonContentDescription(CharSequence contentDescription) {
        this.c.setContentDescription(contentDescription);
    }

    public final void setButtonStyle(String type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        if (Intrinsics.areEqual("light", type)) {
            this.c.setBackground(getBtnLightBackground());
            this.c.setImageResource(getNavHomeConfig().lightImage);
        } else {
            this.c.setBackground(getBtnDarkBackground());
            this.c.setImageResource(getNavHomeConfig().darkImage);
        }
    }

    public final void setOnButtonClickListener(View.OnClickListener onClickListener) {
        this.f = onClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationHomeButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.b = LazyKt.lazy(new d());
        this.c = new ImageButton(getContext());
        this.d = LazyKt.lazy(new c());
        this.e = LazyKt.lazy(new b());
        addView(this.c, new FrameLayout.LayoutParams(m.a(this, getNavHomeConfig().width), m.a(this, getNavHomeConfig().height)));
        this.c.setImportantForAccessibility(1);
        setButtonStyle("dark");
        this.c.setOnClickListener(new a());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationHomeButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.b = LazyKt.lazy(new d());
        this.c = new ImageButton(getContext());
        this.d = LazyKt.lazy(new c());
        this.e = LazyKt.lazy(new b());
        addView(this.c, new FrameLayout.LayoutParams(m.a(this, getNavHomeConfig().width), m.a(this, getNavHomeConfig().height)));
        this.c.setImportantForAccessibility(1);
        setButtonStyle("dark");
        this.c.setOnClickListener(new a());
    }
}
