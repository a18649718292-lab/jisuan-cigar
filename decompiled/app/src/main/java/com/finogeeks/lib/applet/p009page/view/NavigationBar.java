package com.finogeeks.lib.applet.p009page.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.w;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: NavigationBar.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001cB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u000e2\b\b\u0001\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u0013J\u0017\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000e2\b\b\u0001\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b \u0010\u0013J\u0017\u0010!\u001a\u00020\u000e2\b\b\u0001\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b!\u0010\u0013J\u0019\u0010#\u001a\u00020\u000e2\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\u000e2\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b)\u0010$J\u0015\u0010*\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b*\u0010(J\u0017\u0010+\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010\u0010J\r\u0010,\u001a\u00020\u000e¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000eH\u0002¢\u0006\u0004\b.\u0010-J!\u0010/\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00101\u001a\u00020\tH\u0002¢\u0006\u0004\b2\u00103J!\u00108\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u0001042\b\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u000e¢\u0006\u0004\b:\u0010-J\u0017\u0010;\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b;\u0010\u0005J+\u0010=\u001a\u00020\u000e2\b\u0010<\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u00101\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010?\u001a\u00020%¢\u0006\u0004\b@\u0010AJ9\u0010B\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bB\u0010CJ9\u0010D\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bD\u0010CJ\r\u0010E\u001a\u00020\u000e¢\u0006\u0004\bE\u0010-J\u000f\u0010F\u001a\u00020\u000eH\u0002¢\u0006\u0004\bF\u0010-R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\"\u0010I\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010(R$\u0010O\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010U\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010P\u001a\u0004\bV\u0010R\"\u0004\bW\u0010TR\u0016\u0010X\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001b\u0010\\\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010LR\u0014\u0010]\u001a\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010LR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010^R\u0018\u0010_\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010JR\u0016\u0010b\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010J¨\u0006d"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/NavigationBar;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig;", "uiConfig", "", "setTitleTextAppearance", "(Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig;)V", "visibility", "onWindowVisibilityChanged", "(I)V", "", "navigationStyle", "setNavigationStyle", "(Ljava/lang/String;)V", "getNavigationStyle", "()Ljava/lang/String;", TypedValues.Custom.S_COLOR, "setBackgroundColor", "", ProtocolActivity.EXTRA_TITLE, "setTitle", "(Ljava/lang/CharSequence;)V", "setTitleTextColor", "setLeftBtnColor", "resId", "setLeftButtonIcon", "(Ljava/lang/Integer;)V", "", "visible", "setLeftButtonVisible", "(Z)V", "setRightButtonIcon", "setRightButtonVisible", "clearButtonBackgroundIfNeed", "disableDisplayNavigationBack", "()V", "disableHomeButton", "enableDisplayNavigationBack", "(Landroid/content/Context;Ljava/lang/Integer;)V", "frontColor", "enableHomeButton", "(Landroid/content/Context;I)V", "Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "capsuleView", "Landroid/widget/ImageButton;", "navRightBtn", "ensureContentInSafetyArea", "(Lcom/finogeeks/lib/applet/page/view/CapsuleView;Landroid/widget/ImageButton;)V", "hideLoading", "onBackPressed", "waitOnPageShow", "setHomeButtonVisible", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "isCenterTitle", "setTitleWithCustomGravity", "(Ljava/lang/CharSequence;Z)V", "setupLeftButton", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "setupRightButton", "showLoading", "updateCenterTitleLayoutMarginHorizontal", "getUiConfig", "()Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig;", "adaptToCapsule", "Z", "getAdaptToCapsule", "()Z", "setAdaptToCapsule", "Landroid/view/View$OnClickListener;", "onLeftButtonClickListener", "Landroid/view/View$OnClickListener;", "getOnLeftButtonClickListener", "()Landroid/view/View$OnClickListener;", "setOnLeftButtonClickListener", "(Landroid/view/View$OnClickListener;)V", "onRightButtonClickListener", "getOnRightButtonClickListener", "setOnRightButtonClickListener", "capsuleViewWidth", "I", "isCenterTitleStyle$delegate", "Lkotlin/Lazy;", "isCenterTitleStyle", "isDefaultNavigationStyle", "Ljava/lang/String;", "shouldHomeButtonFrontColor", "Ljava/lang/Integer;", "shouldHomeButtonVisible", "shouldHomeButtonWaitPageOnShow", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class NavigationBar extends FrameLayout {
    static final /* synthetic */ KProperty[] l = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NavigationBar.class), "isCenterTitleStyle", "isCenterTitleStyle()Z"))};
    public static final a m = new a(null);
    private boolean b;
    private final Lazy c;
    private String d;
    private int e;
    private View.OnClickListener f;
    private View.OnClickListener g;
    private boolean h;
    private boolean i;
    private Integer j;
    private HashMap k;

    /* JADX INFO: compiled from: NavigationBar.kt */
    public static final class a {
        private a() {
        }

        public final void a(FinAppConfig.UIConfig uIConfig, View view) {
            Float navigationBarHeight = uIConfig != null ? uIConfig.getNavigationBarHeight() : null;
            if (view == null || navigationBarHeight == null || navigationBarHeight.floatValue() < 0) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                FLog.e$default("configNavigationBar", "layoutParams is null", null, 4, null);
                return;
            }
            int i = layoutParams.height;
            int iA = m.a(view, navigationBarHeight.floatValue());
            if (i != iA) {
                FLog.d$default("configNavigationBar", "oldHeight: " + i + ", newHeight: " + iA, null, 4, null);
                layoutParams.height = iA;
                view.setLayoutParams(layoutParams);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: NavigationBar.kt */
    static final class b implements View.OnClickListener {
        final /* synthetic */ Context c;

        b(Context context) {
            this.c = context;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context context = this.c;
            if (context instanceof FinAppHomeActivity) {
                ((FinAppHomeActivity) context).a().W();
            } else {
                NavigationBar.this.a(context);
            }
        }
    }

    /* JADX INFO: compiled from: NavigationBar.kt */
    static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            NavigationBar.this.g();
        }
    }

    /* JADX INFO: compiled from: NavigationBar.kt */
    static final class d implements Runnable {
        final /* synthetic */ View c;
        final /* synthetic */ CapsuleView d;

        d(View view, CapsuleView capsuleView) {
            this.c = view;
            this.d = capsuleView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int width = this.c.getWidth();
            if (Intrinsics.areEqual(this.c, this.d)) {
                NavigationBar.this.e = width;
            }
            if (NavigationBar.this.e()) {
                NavigationBar.this.g();
                LinearLayout centerTitleLayout = (LinearLayout) NavigationBar.this.a(R.id.centerTitleLayout);
                Intrinsics.checkExpressionValueIsNotNull(centerTitleLayout, "centerTitleLayout");
                centerTitleLayout.setVisibility(0);
                return;
            }
            LinearLayout leftTitleLayout = (LinearLayout) NavigationBar.this.a(R.id.leftTitleLayout);
            Intrinsics.checkExpressionValueIsNotNull(leftTitleLayout, "leftTitleLayout");
            ViewGroup.LayoutParams layoutParams = leftTitleLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.getMarginEnd() != width) {
                marginLayoutParams.setMarginEnd(width);
                LinearLayout leftTitleLayout2 = (LinearLayout) NavigationBar.this.a(R.id.leftTitleLayout);
                Intrinsics.checkExpressionValueIsNotNull(leftTitleLayout2, "leftTitleLayout");
                leftTitleLayout2.setLayoutParams(marginLayoutParams);
            }
            LinearLayout leftTitleLayout3 = (LinearLayout) NavigationBar.this.a(R.id.leftTitleLayout);
            Intrinsics.checkExpressionValueIsNotNull(leftTitleLayout3, "leftTitleLayout");
            leftTitleLayout3.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: NavigationBar.kt */
    static final class e extends Lambda implements Function0<Boolean> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            FinAppConfig.UIConfig uiConfig = NavigationBar.this.getUiConfig();
            Integer numValueOf = uiConfig != null ? Integer.valueOf(uiConfig.getNavigationBarTitleTextLayoutGravity()) : null;
            if (numValueOf != null && numValueOf.intValue() == 17) {
                return true;
            }
            return numValueOf != null && numValueOf.intValue() == 1;
        }
    }

    /* JADX INFO: compiled from: NavigationBar.kt */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            View.OnClickListener f = NavigationBar.this.getF();
            if (f != null) {
                f.onClick(it);
                if (f != null) {
                    return;
                }
            }
            NavigationBar navigationBar = NavigationBar.this;
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            navigationBar.a(it.getContext());
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: NavigationBar.kt */
    static final class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            NavigationBar.this.g();
        }
    }

    /* JADX INFO: compiled from: NavigationBar.kt */
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View.OnClickListener g = NavigationBar.this.getG();
            if (g != null) {
                g.onClick(view);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationBar(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.c = LazyKt.lazy(new e());
        this.h = true;
        LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_layout_navigation_bar, this);
        int color = ContextCompat.getColor(getContext(), R.color.fin_color_bar_text_auto);
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        a(this, context2, Integer.valueOf(color), null, false, 12, null);
        Context context3 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context3, "context");
        b(this, context3, Integer.valueOf(color), null, false, 12, null);
        setTitleTextColor(color);
        setLeftBtnColor(color);
        FinAppConfig.UIConfig uiConfig = getUiConfig();
        if (uiConfig != null) {
            a(uiConfig);
            setTitleTextAppearance(uiConfig);
        }
    }

    private final void d() {
        NavigationHomeButton homeBtn = (NavigationHomeButton) a(R.id.homeBtn);
        Intrinsics.checkExpressionValueIsNotNull(homeBtn, "homeBtn");
        homeBtn.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e() {
        Lazy lazy = this.c;
        KProperty kProperty = l[0];
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    private final boolean f() {
        String str = this.d;
        if (str == null) {
            str = "default";
        }
        return Intrinsics.areEqual("default", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        if (f()) {
            ImageButton leftBtn = (ImageButton) a(R.id.leftBtn);
            Intrinsics.checkExpressionValueIsNotNull(leftBtn, "leftBtn");
            int width = leftBtn.getWidth();
            ImageButton rightBtn = (ImageButton) a(R.id.rightBtn);
            Intrinsics.checkExpressionValueIsNotNull(rightBtn, "rightBtn");
            int iCoerceAtLeast = RangesKt.coerceAtLeast(width, rightBtn.getWidth());
            NavigationHomeButton homeBtn = (NavigationHomeButton) a(R.id.homeBtn);
            Intrinsics.checkExpressionValueIsNotNull(homeBtn, "homeBtn");
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(iCoerceAtLeast, homeBtn.getWidth()), this.e);
            LinearLayout centerTitleLayout = (LinearLayout) a(R.id.centerTitleLayout);
            Intrinsics.checkExpressionValueIsNotNull(centerTitleLayout, "centerTitleLayout");
            ViewGroup.LayoutParams layoutParams = centerTitleLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.getMarginEnd() != iCoerceAtLeast2) {
                marginLayoutParams.setMarginEnd(iCoerceAtLeast2);
                marginLayoutParams.setMarginStart(iCoerceAtLeast2);
                LinearLayout centerTitleLayout2 = (LinearLayout) a(R.id.centerTitleLayout);
                Intrinsics.checkExpressionValueIsNotNull(centerTitleLayout2, "centerTitleLayout");
                centerTitleLayout2.setLayoutParams(marginLayoutParams);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinAppConfig.UIConfig getUiConfig() {
        return com.finogeeks.lib.applet.main.b.b();
    }

    private final void setTitleTextAppearance(FinAppConfig.UIConfig uiConfig) {
        int navigationBarTitleTextAppearance = uiConfig.getNavigationBarTitleTextAppearance();
        if (navigationBarTitleTextAppearance > 0) {
            TextViewCompat.setTextAppearance((TextView) a(R.id.leftTitleTv), navigationBarTitleTextAppearance);
            TextViewCompat.setTextAppearance((TextView) a(R.id.centerTitleTv), navigationBarTitleTextAppearance);
        }
    }

    public View a(int i) {
        if (this.k == null) {
            this.k = new HashMap();
        }
        View view = (View) this.k.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.k.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX INFO: renamed from: getAdaptToCapsule, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: getNavigationStyle, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: getOnLeftButtonClickListener, reason: from getter */
    public final View.OnClickListener getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: getOnRightButtonClickListener, reason: from getter */
    public final View.OnClickListener getG() {
        return this.g;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility == 0) {
            m.a(getUiConfig(), (RelativeLayout) a(R.id.finNavigationBarRoot));
        }
    }

    public final void setAdaptToCapsule(boolean z) {
        this.b = z;
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        if (f()) {
            super.setBackgroundColor(color);
        }
    }

    public final void setLeftBtnColor(int color) {
        if (f()) {
            ((ImageButton) a(R.id.leftBtn)).setColorFilter(color);
        }
    }

    public final void setLeftButtonIcon(Integer resId) {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        a(context, null, resId, resId != null);
    }

    public final void setLeftButtonVisible(boolean visible) {
        if (visible) {
            ImageButton leftBtn = (ImageButton) a(R.id.leftBtn);
            Intrinsics.checkExpressionValueIsNotNull(leftBtn, "leftBtn");
            leftBtn.setVisibility(0);
        } else {
            ImageButton leftBtn2 = (ImageButton) a(R.id.leftBtn);
            Intrinsics.checkExpressionValueIsNotNull(leftBtn2, "leftBtn");
            leftBtn2.setVisibility(8);
        }
    }

    public final void setNavigationStyle(String navigationStyle) {
        this.d = navigationStyle;
    }

    public final void setOnLeftButtonClickListener(View.OnClickListener onClickListener) {
        this.f = onClickListener;
    }

    public final void setOnRightButtonClickListener(View.OnClickListener onClickListener) {
        this.g = onClickListener;
    }

    public final void setRightButtonIcon(Integer resId) {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        b(context, null, resId, resId != null);
        a((CapsuleView) null, (ImageButton) a(R.id.rightBtn));
    }

    public final void setRightButtonVisible(boolean visible) {
        if (visible) {
            ImageButton rightBtn = (ImageButton) a(R.id.rightBtn);
            Intrinsics.checkExpressionValueIsNotNull(rightBtn, "rightBtn");
            rightBtn.setVisibility(0);
        } else {
            ImageButton rightBtn2 = (ImageButton) a(R.id.rightBtn);
            Intrinsics.checkExpressionValueIsNotNull(rightBtn2, "rightBtn");
            rightBtn2.setVisibility(8);
        }
    }

    public final void setTitle(CharSequence title) {
        if (f()) {
            if (e()) {
                if (!this.b) {
                    LinearLayout centerTitleLayout = (LinearLayout) a(R.id.centerTitleLayout);
                    Intrinsics.checkExpressionValueIsNotNull(centerTitleLayout, "centerTitleLayout");
                    centerTitleLayout.setVisibility(0);
                }
                TextView centerTitleTv = (TextView) a(R.id.centerTitleTv);
                Intrinsics.checkExpressionValueIsNotNull(centerTitleTv, "centerTitleTv");
                centerTitleTv.setText(title);
                return;
            }
            if (!this.b) {
                LinearLayout leftTitleLayout = (LinearLayout) a(R.id.leftTitleLayout);
                Intrinsics.checkExpressionValueIsNotNull(leftTitleLayout, "leftTitleLayout");
                leftTitleLayout.setVisibility(0);
            }
            TextView leftTitleTv = (TextView) a(R.id.leftTitleTv);
            Intrinsics.checkExpressionValueIsNotNull(leftTitleTv, "leftTitleTv");
            leftTitleTv.setText(title);
        }
    }

    public final void setTitleTextColor(int color) {
        if (f()) {
            if (e()) {
                ((TextView) a(R.id.centerTitleTv)).setTextColor(color);
            } else {
                ((TextView) a(R.id.leftTitleTv)).setTextColor(color);
            }
            ((ImageButton) a(R.id.rightBtn)).setColorFilter(color);
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(color);
            Intrinsics.checkExpressionValueIsNotNull(colorStateListValueOf, "ColorStateList.valueOf(color)");
            if (e()) {
                ProgressBar centerProgressBar = (ProgressBar) a(R.id.centerProgressBar);
                Intrinsics.checkExpressionValueIsNotNull(centerProgressBar, "centerProgressBar");
                centerProgressBar.setIndeterminateTintList(colorStateListValueOf);
            } else {
                ProgressBar leftProgressBar = (ProgressBar) a(R.id.leftProgressBar);
                Intrinsics.checkExpressionValueIsNotNull(leftProgressBar, "leftProgressBar");
                leftProgressBar.setIndeterminateTintList(colorStateListValueOf);
            }
        }
    }

    static /* synthetic */ void b(NavigationBar navigationBar, Context context, Integer num, Integer num2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        navigationBar.b(context, num, num2, z);
    }

    public final void c() {
        if (e()) {
            ProgressBar centerProgressBar = (ProgressBar) a(R.id.centerProgressBar);
            Intrinsics.checkExpressionValueIsNotNull(centerProgressBar, "centerProgressBar");
            centerProgressBar.setVisibility(0);
        } else {
            ProgressBar leftProgressBar = (ProgressBar) a(R.id.leftProgressBar);
            Intrinsics.checkExpressionValueIsNotNull(leftProgressBar, "leftProgressBar");
            leftProgressBar.setVisibility(0);
        }
    }

    private final void b(Context context, Integer num, Integer num2, boolean z) {
        int iIntValue = num2 != null ? num2.intValue() : 0;
        String string = null;
        Drawable drawable = iIntValue != 0 ? ContextCompat.getDrawable(context, iIntValue) : null;
        if (num != null) {
            ((ImageButton) a(R.id.rightBtn)).setColorFilter(num.intValue());
        }
        ((ImageButton) a(R.id.rightBtn)).setImageDrawable(drawable != null ? drawable.mutate() : null);
        ImageButton rightBtn = (ImageButton) a(R.id.rightBtn);
        Intrinsics.checkExpressionValueIsNotNull(rightBtn, "rightBtn");
        if (num2 != null) {
            string = num2.intValue() == R.drawable.fin_applet_nav_close ? context.getString(R.string.fin_applet_close) : context.getString(R.string.fin_applet_add_to_desktop_hint_back);
        }
        rightBtn.setContentDescription(string);
        if (!((ImageButton) a(R.id.rightBtn)).hasOnClickListeners()) {
            ((ImageButton) a(R.id.rightBtn)).setOnClickListener(new h());
        }
        ImageButton rightBtn2 = (ImageButton) a(R.id.rightBtn);
        Intrinsics.checkExpressionValueIsNotNull(rightBtn2, "rightBtn");
        rightBtn2.setVisibility(z ? 0 : 8);
    }

    public final void a(Context context) {
        if (context instanceof Activity) {
            ((Activity) context).onBackPressed();
        } else if (context instanceof ContextWrapper) {
            a(((ContextWrapper) context).getBaseContext());
        }
    }

    public final void a(CharSequence charSequence, boolean z) {
        if (f()) {
            if (z) {
                if (!this.b) {
                    LinearLayout leftTitleLayout = (LinearLayout) a(R.id.leftTitleLayout);
                    Intrinsics.checkExpressionValueIsNotNull(leftTitleLayout, "leftTitleLayout");
                    leftTitleLayout.setVisibility(8);
                    LinearLayout centerTitleLayout = (LinearLayout) a(R.id.centerTitleLayout);
                    Intrinsics.checkExpressionValueIsNotNull(centerTitleLayout, "centerTitleLayout");
                    centerTitleLayout.setVisibility(0);
                }
                TextView centerTitleTv = (TextView) a(R.id.centerTitleTv);
                Intrinsics.checkExpressionValueIsNotNull(centerTitleTv, "centerTitleTv");
                centerTitleTv.setText(charSequence);
                return;
            }
            if (!this.b) {
                LinearLayout centerTitleLayout2 = (LinearLayout) a(R.id.centerTitleLayout);
                Intrinsics.checkExpressionValueIsNotNull(centerTitleLayout2, "centerTitleLayout");
                centerTitleLayout2.setVisibility(8);
                LinearLayout leftTitleLayout2 = (LinearLayout) a(R.id.leftTitleLayout);
                Intrinsics.checkExpressionValueIsNotNull(leftTitleLayout2, "leftTitleLayout");
                leftTitleLayout2.setVisibility(0);
            }
            TextView leftTitleTv = (TextView) a(R.id.leftTitleTv);
            Intrinsics.checkExpressionValueIsNotNull(leftTitleTv, "leftTitleTv");
            leftTitleTv.setText(charSequence);
        }
    }

    private final void a(FinAppConfig.UIConfig uIConfig) {
        if (uIConfig.isClearNavigationBarNavButtonBackground()) {
            ImageButton leftBtn = (ImageButton) a(R.id.leftBtn);
            Intrinsics.checkExpressionValueIsNotNull(leftBtn, "leftBtn");
            leftBtn.setBackground(null);
            ImageButton rightBtn = (ImageButton) a(R.id.rightBtn);
            Intrinsics.checkExpressionValueIsNotNull(rightBtn, "rightBtn");
            rightBtn.setBackground(null);
        }
    }

    static /* synthetic */ void a(NavigationBar navigationBar, Context context, Integer num, Integer num2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            z = true;
        }
        navigationBar.a(context, num, num2, z);
    }

    private final void a(Context context, Integer num, Integer num2, boolean z) {
        Drawable drawable;
        int i;
        if (num2 == null) {
            FinAppConfig.UIConfig uiConfig = getUiConfig();
            num2 = uiConfig != null ? Integer.valueOf(uiConfig.getNavigateBarBackImageRes()) : null;
        }
        int iIntValue = num2 != null ? num2.intValue() : 0;
        if (iIntValue != 0) {
            drawable = ContextCompat.getDrawable(context, iIntValue);
        } else {
            drawable = ContextCompat.getDrawable(context, R.drawable.fin_applet_nav_back);
        }
        if (num != null) {
            ((ImageButton) a(R.id.leftBtn)).setColorFilter(num.intValue());
        }
        ((ImageButton) a(R.id.leftBtn)).setImageDrawable(drawable != null ? drawable.mutate() : null);
        ImageButton leftBtn = (ImageButton) a(R.id.leftBtn);
        Intrinsics.checkExpressionValueIsNotNull(leftBtn, "leftBtn");
        if (iIntValue == R.drawable.fin_applet_nav_close) {
            i = R.string.fin_applet_close;
        } else {
            i = R.string.fin_applet_add_to_desktop_hint_back;
        }
        leftBtn.setContentDescription(context.getString(i));
        if (!((ImageButton) a(R.id.leftBtn)).hasOnClickListeners()) {
            ((ImageButton) a(R.id.leftBtn)).setOnClickListener(new f());
        }
        ImageButton leftBtn2 = (ImageButton) a(R.id.leftBtn);
        Intrinsics.checkExpressionValueIsNotNull(leftBtn2, "leftBtn");
        leftBtn2.setVisibility(z ? 0 : 8);
        if (e()) {
            ((ImageButton) a(R.id.leftBtn)).post(new g());
        }
    }

    public final void b() {
        if (e()) {
            ProgressBar centerProgressBar = (ProgressBar) a(R.id.centerProgressBar);
            Intrinsics.checkExpressionValueIsNotNull(centerProgressBar, "centerProgressBar");
            centerProgressBar.setVisibility(8);
        } else {
            ProgressBar leftProgressBar = (ProgressBar) a(R.id.leftProgressBar);
            Intrinsics.checkExpressionValueIsNotNull(leftProgressBar, "leftProgressBar");
            leftProgressBar.setVisibility(8);
        }
    }

    public final void a(Context context, Integer num) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (f()) {
            a(this, context, num, null, false, 12, null);
        }
    }

    public final void a() {
        FinAppConfig.UIConfig uiConfig = getUiConfig();
        if (uiConfig == null || !uiConfig.isAlwaysShowBackInDefaultNavigationBar()) {
            ImageButton leftBtn = (ImageButton) a(R.id.leftBtn);
            Intrinsics.checkExpressionValueIsNotNull(leftBtn, "leftBtn");
            leftBtn.setVisibility(8);
        }
    }

    public final void a(Boolean bool, Boolean bool2, Integer num) {
        if (bool != null) {
            this.h = bool.booleanValue();
        }
        if (bool2 != null) {
            this.i = bool2.booleanValue();
        }
        if (num != null) {
            this.j = num;
        }
        if (this.h) {
            return;
        }
        Integer num2 = this.j;
        if (this.i && num2 != null) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            a(context, num2.intValue());
            return;
        }
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.c = LazyKt.lazy(new e());
        this.h = true;
        LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_layout_navigation_bar, this);
        int color = ContextCompat.getColor(getContext(), R.color.fin_color_bar_text_auto);
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        a(this, context2, Integer.valueOf(color), null, false, 12, null);
        Context context3 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context3, "context");
        b(this, context3, Integer.valueOf(color), null, false, 12, null);
        setTitleTextColor(color);
        setLeftBtnColor(color);
        FinAppConfig.UIConfig uiConfig = getUiConfig();
        if (uiConfig != null) {
            a(uiConfig);
            setTitleTextAppearance(uiConfig);
        }
    }

    private final void a(Context context, int i) {
        if (f()) {
            FinAppConfig.UIConfig uiConfig = getUiConfig();
            if (uiConfig == null || !uiConfig.isHideBackHome()) {
                if (ColorUtil.isLightColor(i)) {
                    ((NavigationHomeButton) a(R.id.homeBtn)).setButtonStyle("light");
                } else {
                    ((NavigationHomeButton) a(R.id.homeBtn)).setButtonStyle("dark");
                }
                if (((NavigationHomeButton) a(R.id.homeBtn)).getF() == null) {
                    ((NavigationHomeButton) a(R.id.homeBtn)).setOnButtonClickListener(new b(context));
                }
                ((NavigationHomeButton) a(R.id.homeBtn)).setButtonContentDescription(context.getString(R.string.fin_applet_more_menu_back_to_home));
                NavigationHomeButton homeBtn = (NavigationHomeButton) a(R.id.homeBtn);
                Intrinsics.checkExpressionValueIsNotNull(homeBtn, "homeBtn");
                homeBtn.setVisibility(0);
                NavigationHomeButton homeBtn2 = (NavigationHomeButton) a(R.id.homeBtn);
                Intrinsics.checkExpressionValueIsNotNull(homeBtn2, "homeBtn");
                ViewGroup.LayoutParams layoutParams = homeBtn2.getLayoutParams();
                if (layoutParams != null) {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                    ImageButton leftBtn = (ImageButton) a(R.id.leftBtn);
                    Intrinsics.checkExpressionValueIsNotNull(leftBtn, "leftBtn");
                    layoutParams2.setMarginStart(w.b(leftBtn) ? 0 : m.a(this, ((NavigationHomeButton) a(R.id.homeBtn)).getNavHomeConfig().leftMargin));
                    NavigationHomeButton homeBtn3 = (NavigationHomeButton) a(R.id.homeBtn);
                    Intrinsics.checkExpressionValueIsNotNull(homeBtn3, "homeBtn");
                    homeBtn3.setLayoutParams(layoutParams2);
                    if (e()) {
                        ((NavigationHomeButton) a(R.id.homeBtn)).post(new c());
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            }
        }
    }

    public final void a(CapsuleView capsuleView, ImageButton imageButton) {
        View view = imageButton;
        if (capsuleView != null) {
            view = capsuleView;
        }
        if (!f() || view == null) {
            return;
        }
        view.post(new d(view, capsuleView));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.c = LazyKt.lazy(new e());
        this.h = true;
        LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_layout_navigation_bar, this);
        int color = ContextCompat.getColor(getContext(), R.color.fin_color_bar_text_auto);
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        a(this, context2, Integer.valueOf(color), null, false, 12, null);
        Context context3 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context3, "context");
        b(this, context3, Integer.valueOf(color), null, false, 12, null);
        setTitleTextColor(color);
        setLeftBtnColor(color);
        FinAppConfig.UIConfig uiConfig = getUiConfig();
        if (uiConfig != null) {
            a(uiConfig);
            setTitleTextAppearance(uiConfig);
        }
    }
}
