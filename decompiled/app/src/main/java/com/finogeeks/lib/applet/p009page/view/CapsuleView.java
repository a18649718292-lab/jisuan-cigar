package com.finogeeks.lib.applet.p009page.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.utils.m1;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: CapsuleView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002¢\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\u0018J\r\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010\u0018J\r\u0010#\u001a\u00020\u0010¢\u0006\u0004\b#\u0010\u0018J\u000f\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0010H\u0002¢\u0006\u0004\b'\u0010\u0018J\u000f\u0010(\u001a\u00020\u0010H\u0002¢\u0006\u0004\b(\u0010\u0018J\u000f\u0010)\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010\u0018J\u000f\u0010*\u001a\u00020\u0010H\u0002¢\u0006\u0004\b*\u0010\u0018J\r\u0010+\u001a\u00020\u001a¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u001a¢\u0006\u0004\b-\u0010,J\u001d\u0010/\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010.\u001a\u00020$¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0010H\u0002¢\u0006\u0004\b1\u0010\u0018J!\u00102\u001a\u00020\u00102\b\u0010-\u001a\u0004\u0018\u00010\u001a2\b\u0010+\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\u00102\u0006\u0010.\u001a\u00020$2\u0006\u00104\u001a\u00020\u001aH\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0010H\u0002¢\u0006\u0004\b7\u0010\u0018R#\u0010>\u001a\n 9*\u0004\u0018\u000108088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R#\u0010A\u001a\n 9*\u0004\u0018\u000108088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010=R#\u0010D\u001a\n 9*\u0004\u0018\u000108088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010;\u001a\u0004\bC\u0010=R#\u0010I\u001a\n 9*\u0004\u0018\u00010E0E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010;\u001a\u0004\bG\u0010HR#\u0010L\u001a\n 9*\u0004\u0018\u000108088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010;\u001a\u0004\bK\u0010=R#\u0010O\u001a\n 9*\u0004\u0018\u00010E0E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010;\u001a\u0004\bN\u0010HR#\u0010R\u001a\n 9*\u0004\u0018\u000108088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010;\u001a\u0004\bQ\u0010=R#\u0010U\u001a\n 9*\u0004\u0018\u00010E0E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010;\u001a\u0004\bT\u0010HR#\u0010X\u001a\n 9*\u0004\u0018\u00010E0E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010;\u001a\u0004\bW\u0010HR7\u0010^\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020$0Yj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020$`Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010;\u001a\u0004\b\\\u0010]R\u001b\u0010c\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010;\u001a\u0004\ba\u0010bR\u001b\u0010f\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010;\u001a\u0004\be\u0010bR\u001b\u0010k\u001a\u00020g8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010;\u001a\u0004\bi\u0010jR\u001b\u0010n\u001a\u00020g8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010;\u001a\u0004\bm\u0010jR\u001b\u0010q\u001a\u00020g8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010;\u001a\u0004\bp\u0010jR\u001b\u0010t\u001a\u00020g8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010;\u001a\u0004\bs\u0010jR\u001b\u0010w\u001a\u00020g8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010;\u001a\u0004\bv\u0010jR\u001b\u0010z\u001a\u00020g8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010;\u001a\u0004\by\u0010jR\u0016\u0010~\u001a\u0004\u0018\u00010{8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}R\u001f\u0010\u0083\u0001\u001a\u00020\u007f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0080\u0001\u0010;\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R \u0010\u0088\u0001\u001a\u00030\u0084\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0085\u0001\u0010;\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001e\u0010\u008b\u0001\u001a\u0002088FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010;\u001a\u0005\b\u008a\u0001\u0010=R,\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R,\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u008e\u0001\u001a\u0006\b\u0094\u0001\u0010\u0090\u0001\"\u0006\b\u0095\u0001\u0010\u0092\u0001R\u0019\u0010\u0096\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0019\u0010\u0098\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001b\u0010\u009a\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0099\u0001R\u0019\u0010\u009d\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001¨\u0006£\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/CapsuleView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getAdjustedButtonBgRadius", "()F", "visibility", "", "onWindowVisibilityChanged", "(I)V", "", "type", "setButtonStyle", "(Ljava/lang/String;)V", "onDetachedFromWindow", "()V", "id", "", "cancelImmediately", "cancelUsing", "(IZ)V", "visible", "changeRedDotVisible", "(Z)V", "checkRestartStatusAnimation", "fadeIn", "fadeOut", "Lcom/finogeeks/lib/applet/page/view/Using;", "getCurrentUsing", "()Lcom/finogeeks/lib/applet/page/view/Using;", "hideUsing", "initAccessibility", "initLayout", "initStatusAnimator", "isCloseButtonVisible", "()Z", "isMoreButtonVisible", "using", "notifyUsing", "(ILcom/finogeeks/lib/applet/page/view/Using;)V", "setButtonsContainerBackground", "setButtonsVisible", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "autoAnimate", "showUsing", "(Lcom/finogeeks/lib/applet/page/view/Using;Z)V", "updateMoreButtonContentDescription", "Landroid/view/View;", "kotlin.jvm.PlatformType", "border$delegate", "Lkotlin/Lazy;", "getBorder", "()Landroid/view/View;", "border", "divider$delegate", "getDivider", "divider", "dividerContainer$delegate", "getDividerContainer", "dividerContainer", "Landroid/widget/ImageView;", "moreIv$delegate", "getMoreIv", "()Landroid/widget/ImageView;", "moreIv", "moreButton$delegate", "getMoreButton", "moreButton", "closeIv$delegate", "getCloseIv", "closeIv", "closeButton$delegate", "getCloseButton", "closeButton", "usingImageView$delegate", "getUsingImageView", "usingImageView", "redDotIv$delegate", "getRedDotIv", "redDotIv", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "uses$delegate", "getUses", "()Ljava/util/LinkedHashMap;", "uses", "Landroid/graphics/drawable/GradientDrawable;", "borderLightBackground$delegate", "getBorderLightBackground", "()Landroid/graphics/drawable/GradientDrawable;", "borderLightBackground", "borderDarkBackground$delegate", "getBorderDarkBackground", "borderDarkBackground", "Landroid/graphics/drawable/StateListDrawable;", "leftBtnLightBackground$delegate", "getLeftBtnLightBackground", "()Landroid/graphics/drawable/StateListDrawable;", "leftBtnLightBackground", "leftBtnDarkBackground$delegate", "getLeftBtnDarkBackground", "leftBtnDarkBackground", "rightBtnLightBackground$delegate", "getRightBtnLightBackground", "rightBtnLightBackground", "rightBtnDarkBackground$delegate", "getRightBtnDarkBackground", "rightBtnDarkBackground", "oneBtnLightBackground$delegate", "getOneBtnLightBackground", "oneBtnLightBackground", "oneBtnDarkBackground$delegate", "getOneBtnDarkBackground", "oneBtnDarkBackground", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig;", "getUiConfig", "()Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig;", "uiConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$CapsuleConfig;", "capsuleConfig$delegate", "getCapsuleConfig", "()Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$CapsuleConfig;", "capsuleConfig", "Ljava/lang/Runnable;", "showLastUsingRunnable$delegate", "getShowLastUsingRunnable", "()Ljava/lang/Runnable;", "showLastUsingRunnable", "buttonContainer$delegate", "getButtonContainer", "buttonContainer", "Landroid/view/View$OnClickListener;", "onMoreButtonClickListener", "Landroid/view/View$OnClickListener;", "getOnMoreButtonClickListener", "()Landroid/view/View$OnClickListener;", "setOnMoreButtonClickListener", "(Landroid/view/View$OnClickListener;)V", "onCloseButtonClickListener", "getOnCloseButtonClickListener", "setOnCloseButtonClickListener", "buttonStyle", "Ljava/lang/String;", "delayHideUsing", "Z", "lastUsingRes", "Ljava/lang/Integer;", "usingAnimationCanRestart", "usingAnimationRepeatTimes", "I", "Landroid/animation/ObjectAnimator;", "usingAnimator", "Landroid/animation/ObjectAnimator;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CapsuleView extends FrameLayout {
    static final /* synthetic */ KProperty[] E = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "buttonContainer", "getButtonContainer()Landroid/view/View;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "border", "getBorder()Landroid/view/View;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "divider", "getDivider()Landroid/view/View;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "dividerContainer", "getDividerContainer()Landroid/view/View;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "moreIv", "getMoreIv()Landroid/widget/ImageView;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "moreButton", "getMoreButton()Landroid/view/View;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "closeIv", "getCloseIv()Landroid/widget/ImageView;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "closeButton", "getCloseButton()Landroid/view/View;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "usingImageView", "getUsingImageView()Landroid/widget/ImageView;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "redDotIv", "getRedDotIv()Landroid/widget/ImageView;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "uses", "getUses()Ljava/util/LinkedHashMap;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "borderLightBackground", "getBorderLightBackground()Landroid/graphics/drawable/GradientDrawable;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "borderDarkBackground", "getBorderDarkBackground()Landroid/graphics/drawable/GradientDrawable;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "leftBtnLightBackground", "getLeftBtnLightBackground()Landroid/graphics/drawable/StateListDrawable;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "leftBtnDarkBackground", "getLeftBtnDarkBackground()Landroid/graphics/drawable/StateListDrawable;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "rightBtnLightBackground", "getRightBtnLightBackground()Landroid/graphics/drawable/StateListDrawable;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "rightBtnDarkBackground", "getRightBtnDarkBackground()Landroid/graphics/drawable/StateListDrawable;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "oneBtnLightBackground", "getOneBtnLightBackground()Landroid/graphics/drawable/StateListDrawable;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "oneBtnDarkBackground", "getOneBtnDarkBackground()Landroid/graphics/drawable/StateListDrawable;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "capsuleConfig", "getCapsuleConfig()Lcom/finogeeks/lib/applet/client/FinAppConfig$UIConfig$CapsuleConfig;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CapsuleView.class), "showLastUsingRunnable", "getShowLastUsingRunnable()Ljava/lang/Runnable;"))};
    private final Lazy A;
    private final Lazy B;
    private final Lazy C;
    private final Lazy D;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final Lazy i;
    private final Lazy j;
    private final Lazy k;
    private String l;
    private View.OnClickListener m;
    private View.OnClickListener n;
    private final Lazy o;
    private Integer p;
    private ObjectAnimator q;
    private int r;
    private boolean s;
    private boolean t;
    private final Lazy u;
    private final Lazy v;
    private final Lazy w;
    private final Lazy x;
    private final Lazy y;
    private final Lazy z;

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View.OnClickListener m = CapsuleView.this.getM();
            if (m != null) {
                m.onClick(view);
            }
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View.OnClickListener n = CapsuleView.this.getN();
            if (n != null) {
                n.onClick(view);
            }
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class d extends Lambda implements Function0<View> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return CapsuleView.this.findViewById(R.id.border);
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class e extends Lambda implements Function0<GradientDrawable> {
        e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final GradientDrawable invoke() {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            CapsuleView capsuleView = CapsuleView.this;
            gradientDrawable.setCornerRadius(com.finogeeks.lib.applet.modules.ext.m.a(capsuleView, capsuleView.getCapsuleConfig().capsuleCornerRadius));
            CapsuleView capsuleView2 = CapsuleView.this;
            gradientDrawable.setStroke(com.finogeeks.lib.applet.modules.ext.m.a(capsuleView2, capsuleView2.getCapsuleConfig().capsuleBorderWidth), CapsuleView.this.getCapsuleConfig().capsuleBorderDarkColor);
            return gradientDrawable;
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class f extends Lambda implements Function0<GradientDrawable> {
        f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final GradientDrawable invoke() {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            CapsuleView capsuleView = CapsuleView.this;
            gradientDrawable.setCornerRadius(com.finogeeks.lib.applet.modules.ext.m.a(capsuleView, capsuleView.getCapsuleConfig().capsuleCornerRadius));
            CapsuleView capsuleView2 = CapsuleView.this;
            gradientDrawable.setStroke(com.finogeeks.lib.applet.modules.ext.m.a(capsuleView2, capsuleView2.getCapsuleConfig().capsuleBorderWidth), CapsuleView.this.getCapsuleConfig().capsuleBorderLightColor);
            return gradientDrawable;
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class g extends Lambda implements Function0<View> {
        g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return CapsuleView.this.findViewById(R.id.rl_button_container);
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class h extends Lambda implements Function0<FinAppConfig.UIConfig.CapsuleConfig> {
        h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinAppConfig.UIConfig.CapsuleConfig invoke() {
            FinAppConfig.UIConfig.CapsuleConfig capsuleConfig;
            FinAppConfig.UIConfig uiConfig = CapsuleView.this.getUiConfig();
            return (uiConfig == null || (capsuleConfig = uiConfig.getCapsuleConfig()) == null) ? new FinAppConfig.UIConfig.CapsuleConfig() : capsuleConfig;
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class i extends Lambda implements Function0<View> {
        i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return CapsuleView.this.findViewById(R.id.fl_close);
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class j extends Lambda implements Function0<ImageView> {
        j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) CapsuleView.this.findViewById(R.id.iv_close);
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class k extends Lambda implements Function0<View> {
        k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return CapsuleView.this.findViewById(R.id.divider);
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class l extends Lambda implements Function0<View> {
        l() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return CapsuleView.this.findViewById(R.id.fl_divider);
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    public static final class m extends AnimatorListenerAdapter {
        m() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            if (CapsuleView.this.s) {
                CapsuleView.this.c();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            CapsuleView.this.r++;
            if (CapsuleView.this.s && CapsuleView.this.r % 2 == 0) {
                CapsuleView.this.c();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkParameterIsNotNull(animation, "animation");
            CapsuleView.this.r = 0;
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class n extends Lambda implements Function0<StateListDrawable> {
        n() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final StateListDrawable invoke() {
            StateListDrawable stateListDrawable = new StateListDrawable();
            float adjustedButtonBgRadius = CapsuleView.this.getAdjustedButtonBgRadius();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(CapsuleView.this.getCapsuleConfig().capsuleBgDarkColor);
            gradientDrawable.setCornerRadii(new float[]{adjustedButtonBgRadius, adjustedButtonBgRadius, 0.0f, 0.0f, 0.0f, 0.0f, adjustedButtonBgRadius, adjustedButtonBgRadius});
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(436207616);
            gradientDrawable2.setCornerRadii(new float[]{adjustedButtonBgRadius, adjustedButtonBgRadius, 0.0f, 0.0f, 0.0f, 0.0f, adjustedButtonBgRadius, adjustedButtonBgRadius});
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2}));
            stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
            return stateListDrawable;
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class o extends Lambda implements Function0<StateListDrawable> {
        o() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final StateListDrawable invoke() {
            StateListDrawable stateListDrawable = new StateListDrawable();
            float adjustedButtonBgRadius = CapsuleView.this.getAdjustedButtonBgRadius();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(CapsuleView.this.getCapsuleConfig().capsuleBgLightColor);
            gradientDrawable.setCornerRadii(new float[]{adjustedButtonBgRadius, adjustedButtonBgRadius, 0.0f, 0.0f, 0.0f, 0.0f, adjustedButtonBgRadius, adjustedButtonBgRadius});
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(1308622847);
            gradientDrawable2.setCornerRadii(new float[]{adjustedButtonBgRadius, adjustedButtonBgRadius, 0.0f, 0.0f, 0.0f, 0.0f, adjustedButtonBgRadius, adjustedButtonBgRadius});
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2}));
            stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
            return stateListDrawable;
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class p extends Lambda implements Function0<View> {
        p() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return CapsuleView.this.findViewById(R.id.rl_more);
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class q extends Lambda implements Function0<ImageView> {
        q() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) CapsuleView.this.findViewById(R.id.iv_more);
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class r extends Lambda implements Function0<StateListDrawable> {
        r() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final StateListDrawable invoke() {
            StateListDrawable stateListDrawable = new StateListDrawable();
            float adjustedButtonBgRadius = CapsuleView.this.getAdjustedButtonBgRadius();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(CapsuleView.this.getCapsuleConfig().capsuleBgDarkColor);
            gradientDrawable.setCornerRadius(adjustedButtonBgRadius);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(436207616);
            gradientDrawable2.setCornerRadius(adjustedButtonBgRadius);
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2}));
            stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
            return stateListDrawable;
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class s extends Lambda implements Function0<StateListDrawable> {
        s() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final StateListDrawable invoke() {
            StateListDrawable stateListDrawable = new StateListDrawable();
            float adjustedButtonBgRadius = CapsuleView.this.getAdjustedButtonBgRadius();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(CapsuleView.this.getCapsuleConfig().capsuleBgLightColor);
            gradientDrawable.setCornerRadius(adjustedButtonBgRadius);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(1308622847);
            gradientDrawable2.setCornerRadius(adjustedButtonBgRadius);
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2}));
            stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
            return stateListDrawable;
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class t extends Lambda implements Function0<ImageView> {
        t() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) CapsuleView.this.findViewById(R.id.iv_red_dot);
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class u extends Lambda implements Function0<StateListDrawable> {
        u() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final StateListDrawable invoke() {
            StateListDrawable stateListDrawable = new StateListDrawable();
            float adjustedButtonBgRadius = CapsuleView.this.getAdjustedButtonBgRadius();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(CapsuleView.this.getCapsuleConfig().capsuleBgDarkColor);
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, adjustedButtonBgRadius, adjustedButtonBgRadius, adjustedButtonBgRadius, adjustedButtonBgRadius, 0.0f, 0.0f});
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(436207616);
            gradientDrawable2.setCornerRadii(new float[]{0.0f, 0.0f, adjustedButtonBgRadius, adjustedButtonBgRadius, adjustedButtonBgRadius, adjustedButtonBgRadius, 0.0f, 0.0f});
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2}));
            stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
            return stateListDrawable;
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class v extends Lambda implements Function0<StateListDrawable> {
        v() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final StateListDrawable invoke() {
            StateListDrawable stateListDrawable = new StateListDrawable();
            float adjustedButtonBgRadius = CapsuleView.this.getAdjustedButtonBgRadius();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(CapsuleView.this.getCapsuleConfig().capsuleBgLightColor);
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, adjustedButtonBgRadius, adjustedButtonBgRadius, adjustedButtonBgRadius, adjustedButtonBgRadius, 0.0f, 0.0f});
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(1308622847);
            gradientDrawable2.setCornerRadii(new float[]{0.0f, 0.0f, adjustedButtonBgRadius, adjustedButtonBgRadius, adjustedButtonBgRadius, adjustedButtonBgRadius, 0.0f, 0.0f});
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2}));
            stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
            return stateListDrawable;
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/Runnable;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class w extends Lambda implements Function0<Runnable> {

        /* JADX INFO: compiled from: CapsuleView.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                CapsuleView capsuleView = CapsuleView.this;
                Collection collectionValues = capsuleView.getUses().values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "uses.values");
                Object objLast = CollectionsKt.last(collectionValues);
                Intrinsics.checkExpressionValueIsNotNull(objLast, "uses.values.last()");
                capsuleView.a((com.finogeeks.lib.applet.p009page.view.f) objLast, false);
            }
        }

        w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Runnable invoke() {
            return new a();
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class x extends Lambda implements Function0<LinkedHashMap<Integer, com.finogeeks.lib.applet.p009page.view.f>> {
        public static final x b = new x();

        x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final LinkedHashMap<Integer, com.finogeeks.lib.applet.p009page.view.f> invoke() {
            return new LinkedHashMap<>();
        }
    }

    /* JADX INFO: compiled from: CapsuleView.kt */
    static final class y extends Lambda implements Function0<ImageView> {
        y() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) CapsuleView.this.findViewById(R.id.iv_using);
        }
    }

    static {
        new c(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleView(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.b = LazyKt.lazy(new g());
        this.c = LazyKt.lazy(new d());
        this.d = LazyKt.lazy(new k());
        this.e = LazyKt.lazy(new l());
        this.f = LazyKt.lazy(new q());
        this.g = LazyKt.lazy(new p());
        this.h = LazyKt.lazy(new j());
        this.i = LazyKt.lazy(new i());
        this.j = LazyKt.lazy(new y());
        this.k = LazyKt.lazy(new t());
        this.l = "dark";
        this.o = LazyKt.lazy(x.b);
        this.u = LazyKt.lazy(new f());
        this.v = LazyKt.lazy(new e());
        this.w = LazyKt.lazy(new o());
        this.x = LazyKt.lazy(new n());
        this.y = LazyKt.lazy(new v());
        this.z = LazyKt.lazy(new u());
        this.A = LazyKt.lazy(new s());
        this.B = LazyKt.lazy(new r());
        this.C = LazyKt.lazy(new h());
        LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_layout_capsule, this);
        e();
        d();
        setButtonStyle("dark");
        getMoreButton().setOnClickListener(new a());
        getCloseButton().setOnClickListener(new b());
        this.D = LazyKt.lazy(new w());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getAdjustedButtonBgRadius() {
        return com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().capsuleCornerRadius) + (com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().capsuleBorderWidth) / 2.0f);
    }

    private final View getBorder() {
        Lazy lazy = this.c;
        KProperty kProperty = E[1];
        return (View) lazy.getValue();
    }

    private final GradientDrawable getBorderDarkBackground() {
        Lazy lazy = this.v;
        KProperty kProperty = E[12];
        return (GradientDrawable) lazy.getValue();
    }

    private final GradientDrawable getBorderLightBackground() {
        Lazy lazy = this.u;
        KProperty kProperty = E[11];
        return (GradientDrawable) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinAppConfig.UIConfig.CapsuleConfig getCapsuleConfig() {
        Lazy lazy = this.C;
        KProperty kProperty = E[19];
        return (FinAppConfig.UIConfig.CapsuleConfig) lazy.getValue();
    }

    private final View getCloseButton() {
        Lazy lazy = this.i;
        KProperty kProperty = E[7];
        return (View) lazy.getValue();
    }

    private final ImageView getCloseIv() {
        Lazy lazy = this.h;
        KProperty kProperty = E[6];
        return (ImageView) lazy.getValue();
    }

    private final View getDivider() {
        Lazy lazy = this.d;
        KProperty kProperty = E[2];
        return (View) lazy.getValue();
    }

    private final View getDividerContainer() {
        Lazy lazy = this.e;
        KProperty kProperty = E[3];
        return (View) lazy.getValue();
    }

    private final StateListDrawable getLeftBtnDarkBackground() {
        Lazy lazy = this.x;
        KProperty kProperty = E[14];
        return (StateListDrawable) lazy.getValue();
    }

    private final StateListDrawable getLeftBtnLightBackground() {
        Lazy lazy = this.w;
        KProperty kProperty = E[13];
        return (StateListDrawable) lazy.getValue();
    }

    private final View getMoreButton() {
        Lazy lazy = this.g;
        KProperty kProperty = E[5];
        return (View) lazy.getValue();
    }

    private final ImageView getMoreIv() {
        Lazy lazy = this.f;
        KProperty kProperty = E[4];
        return (ImageView) lazy.getValue();
    }

    private final StateListDrawable getOneBtnDarkBackground() {
        Lazy lazy = this.B;
        KProperty kProperty = E[18];
        return (StateListDrawable) lazy.getValue();
    }

    private final StateListDrawable getOneBtnLightBackground() {
        Lazy lazy = this.A;
        KProperty kProperty = E[17];
        return (StateListDrawable) lazy.getValue();
    }

    private final ImageView getRedDotIv() {
        Lazy lazy = this.k;
        KProperty kProperty = E[9];
        return (ImageView) lazy.getValue();
    }

    private final StateListDrawable getRightBtnDarkBackground() {
        Lazy lazy = this.z;
        KProperty kProperty = E[16];
        return (StateListDrawable) lazy.getValue();
    }

    private final StateListDrawable getRightBtnLightBackground() {
        Lazy lazy = this.y;
        KProperty kProperty = E[15];
        return (StateListDrawable) lazy.getValue();
    }

    private final Runnable getShowLastUsingRunnable() {
        Lazy lazy = this.D;
        KProperty kProperty = E[20];
        return (Runnable) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinAppConfig.UIConfig getUiConfig() {
        return com.finogeeks.lib.applet.main.b.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinkedHashMap<Integer, com.finogeeks.lib.applet.p009page.view.f> getUses() {
        Lazy lazy = this.o;
        KProperty kProperty = E[10];
        return (LinkedHashMap) lazy.getValue();
    }

    private final ImageView getUsingImageView() {
        Lazy lazy = this.j;
        KProperty kProperty = E[8];
        return (ImageView) lazy.getValue();
    }

    private final void h() {
        int i2;
        com.finogeeks.lib.applet.p009page.view.f currentUsing = getCurrentUsing();
        if (currentUsing == null) {
            i2 = R.string.fin_applet_more;
        } else {
            int i3 = com.finogeeks.lib.applet.p009page.view.a.a[currentUsing.ordinal()];
            if (i3 == 1) {
                i2 = R.string.fin_applet_more_menu_using_location;
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = R.string.fin_applet_more_menu_using_microphone;
            }
        }
        View moreButton = getMoreButton();
        Intrinsics.checkExpressionValueIsNotNull(moreButton, "moreButton");
        moreButton.setContentDescription(getContext().getString(i2));
    }

    public final View getButtonContainer() {
        Lazy lazy = this.b;
        KProperty kProperty = E[0];
        return (View) lazy.getValue();
    }

    public final com.finogeeks.lib.applet.p009page.view.f getCurrentUsing() {
        ImageView usingImageView = getUsingImageView();
        Intrinsics.checkExpressionValueIsNotNull(usingImageView, "usingImageView");
        if (!com.finogeeks.lib.applet.modules.ext.w.b(usingImageView)) {
            return null;
        }
        Integer num = this.p;
        int i2 = R.drawable.fin_applet_capsule_using_location_light;
        if (num == null || num.intValue() != i2) {
            int i3 = R.drawable.fin_applet_capsule_using_location_dark;
            if (num == null || num.intValue() != i3) {
                int i4 = R.drawable.fin_applet_capsule_using_record_light;
                if (num == null || num.intValue() != i4) {
                    int i5 = R.drawable.fin_applet_capsule_using_record_dark;
                    if (num == null || num.intValue() != i5) {
                        return null;
                    }
                }
                return com.finogeeks.lib.applet.p009page.view.f.RECORD;
            }
        }
        return com.finogeeks.lib.applet.p009page.view.f.LOCATION;
    }

    /* JADX INFO: renamed from: getOnCloseButtonClickListener, reason: from getter */
    public final View.OnClickListener getN() {
        return this.n;
    }

    /* JADX INFO: renamed from: getOnMoreButtonClickListener, reason: from getter */
    public final View.OnClickListener getM() {
        return this.m;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.q;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility == 0) {
            NavigationBar.m.a(getUiConfig(), this);
        }
    }

    public final void setButtonStyle(String type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        this.l = type;
        if (Intrinsics.areEqual("light", type)) {
            View border = getBorder();
            Intrinsics.checkExpressionValueIsNotNull(border, "border");
            border.setBackground(getBorderLightBackground());
            getDivider().setBackgroundColor(getCapsuleConfig().capsuleDividerLightColor);
            getDividerContainer().setBackgroundColor(getCapsuleConfig().capsuleBgLightColor);
            getMoreIv().setImageResource(getCapsuleConfig().moreLightImage);
            getRedDotIv().setImageResource(getCapsuleConfig().redDotBtnLightImage);
            getCloseIv().setImageResource(getCapsuleConfig().closeLightImage);
        } else {
            View border2 = getBorder();
            Intrinsics.checkExpressionValueIsNotNull(border2, "border");
            border2.setBackground(getBorderDarkBackground());
            getDivider().setBackgroundColor(getCapsuleConfig().capsuleDividerDarkColor);
            getDividerContainer().setBackgroundColor(getCapsuleConfig().capsuleBgDarkColor);
            getMoreIv().setImageResource(getCapsuleConfig().moreDarkImage);
            getRedDotIv().setImageResource(getCapsuleConfig().redDotBtnDarkImage);
            getCloseIv().setImageResource(getCapsuleConfig().closeDarkImage);
        }
        g();
    }

    public final void setOnCloseButtonClickListener(View.OnClickListener onClickListener) {
        this.n = onClickListener;
    }

    public final void setOnMoreButtonClickListener(View.OnClickListener onClickListener) {
        this.m = onClickListener;
    }

    private final void b() {
        ObjectAnimator objectAnimator;
        if (!this.t || (objectAnimator = this.q) == null) {
            return;
        }
        objectAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        if (this.q == null) {
            return;
        }
        this.s = false;
        this.t = false;
        removeCallbacks(getShowLastUsingRunnable());
        ObjectAnimator objectAnimator = this.q;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.p = null;
        ImageView usingImageView = getUsingImageView();
        Intrinsics.checkExpressionValueIsNotNull(usingImageView, "usingImageView");
        usingImageView.setVisibility(8);
        ImageView moreIv = getMoreIv();
        Intrinsics.checkExpressionValueIsNotNull(moreIv, "moreIv");
        moreIv.setVisibility(0);
        h();
    }

    private final void d() {
        View border = getBorder();
        Intrinsics.checkExpressionValueIsNotNull(border, "border");
        border.setImportantForAccessibility(2);
        View divider = getDivider();
        Intrinsics.checkExpressionValueIsNotNull(divider, "divider");
        divider.setImportantForAccessibility(2);
        View dividerContainer = getDividerContainer();
        Intrinsics.checkExpressionValueIsNotNull(dividerContainer, "dividerContainer");
        dividerContainer.setImportantForAccessibility(2);
        ImageView moreIv = getMoreIv();
        Intrinsics.checkExpressionValueIsNotNull(moreIv, "moreIv");
        moreIv.setImportantForAccessibility(2);
        ImageView closeIv = getCloseIv();
        Intrinsics.checkExpressionValueIsNotNull(closeIv, "closeIv");
        closeIv.setImportantForAccessibility(2);
        ImageView usingImageView = getUsingImageView();
        Intrinsics.checkExpressionValueIsNotNull(usingImageView, "usingImageView");
        usingImageView.setImportantForAccessibility(2);
        ImageView redDotIv = getRedDotIv();
        Intrinsics.checkExpressionValueIsNotNull(redDotIv, "redDotIv");
        redDotIv.setImportantForAccessibility(2);
        View moreButton = getMoreButton();
        Intrinsics.checkExpressionValueIsNotNull(moreButton, "moreButton");
        moreButton.setImportantForAccessibility(1);
        View closeButton = getCloseButton();
        Intrinsics.checkExpressionValueIsNotNull(closeButton, "closeButton");
        closeButton.setImportantForAccessibility(1);
        h();
        View closeButton2 = getCloseButton();
        Intrinsics.checkExpressionValueIsNotNull(closeButton2, "closeButton");
        closeButton2.setContentDescription(getContext().getString(R.string.fin_applet_close));
    }

    private final void e() {
        int iA = com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().capsuleBorderWidth);
        ViewGroup.LayoutParams layoutParams = getButtonContainer().getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().capsuleWidth);
        marginLayoutParams.height = com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().capsuleHeight);
        marginLayoutParams.setMarginEnd(com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().capsuleRightMargin));
        getButtonContainer().setLayoutParams(marginLayoutParams);
        View dividerContainer = getDividerContainer();
        Intrinsics.checkExpressionValueIsNotNull(dividerContainer, "dividerContainer");
        ViewGroup.LayoutParams layoutParams2 = dividerContainer.getLayoutParams();
        if (layoutParams2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.width = iA;
        View dividerContainer2 = getDividerContainer();
        Intrinsics.checkExpressionValueIsNotNull(dividerContainer2, "dividerContainer");
        dividerContainer2.setLayoutParams(marginLayoutParams2);
        ImageView moreIv = getMoreIv();
        Intrinsics.checkExpressionValueIsNotNull(moreIv, "moreIv");
        ViewGroup.LayoutParams layoutParams3 = moreIv.getLayoutParams();
        if (layoutParams3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
        marginLayoutParams3.width = com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().moreBtnWidth);
        marginLayoutParams3.height = com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().moreBtnWidth);
        marginLayoutParams3.setMarginStart(com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().moreBtnLeftMargin) + iA);
        ImageView moreIv2 = getMoreIv();
        Intrinsics.checkExpressionValueIsNotNull(moreIv2, "moreIv");
        moreIv2.setLayoutParams(marginLayoutParams3);
        ImageView redDotIv = getRedDotIv();
        Intrinsics.checkExpressionValueIsNotNull(redDotIv, "redDotIv");
        ViewGroup.LayoutParams layoutParams4 = redDotIv.getLayoutParams();
        if (layoutParams4 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
        marginLayoutParams4.width = com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().redDotBtnWidth);
        marginLayoutParams4.height = com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().redDotBtnHeight);
        marginLayoutParams4.setMarginEnd(com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().redDotBtnRightMargin) + iA);
        marginLayoutParams4.topMargin = com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().redDotBtnTopMargin) + iA;
        ImageView redDotIv2 = getRedDotIv();
        Intrinsics.checkExpressionValueIsNotNull(redDotIv2, "redDotIv");
        redDotIv2.setLayoutParams(marginLayoutParams4);
        ImageView closeIv = getCloseIv();
        Intrinsics.checkExpressionValueIsNotNull(closeIv, "closeIv");
        ViewGroup.LayoutParams layoutParams5 = closeIv.getLayoutParams();
        if (layoutParams5 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams5;
        marginLayoutParams5.width = com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().closeBtnWidth);
        marginLayoutParams5.height = com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().closeBtnWidth);
        if (m1.b(this)) {
            marginLayoutParams5.setMarginStart(com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().closeBtnLeftMargin));
        } else {
            marginLayoutParams5.setMarginEnd(iA + com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().closeBtnLeftMargin));
        }
        ImageView closeIv2 = getCloseIv();
        Intrinsics.checkExpressionValueIsNotNull(closeIv2, "closeIv");
        closeIv2.setLayoutParams(marginLayoutParams5);
    }

    private final void f() {
        if (this.q != null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getUsingImageView(), "alpha", 1.0f, 0.4f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.reverse();
        objectAnimatorOfFloat.addListener(new m());
        this.q = objectAnimatorOfFloat;
    }

    private final void g() {
        if (Intrinsics.areEqual("light", this.l)) {
            View moreButton = getMoreButton();
            Intrinsics.checkExpressionValueIsNotNull(moreButton, "moreButton");
            if (com.finogeeks.lib.applet.modules.ext.w.b(moreButton)) {
                View closeButton = getCloseButton();
                Intrinsics.checkExpressionValueIsNotNull(closeButton, "closeButton");
                if (com.finogeeks.lib.applet.modules.ext.w.b(closeButton)) {
                    View moreButton2 = getMoreButton();
                    Intrinsics.checkExpressionValueIsNotNull(moreButton2, "moreButton");
                    moreButton2.setBackground(m1.b(this) ? getLeftBtnLightBackground() : getRightBtnLightBackground());
                    View closeButton2 = getCloseButton();
                    Intrinsics.checkExpressionValueIsNotNull(closeButton2, "closeButton");
                    closeButton2.setBackground(m1.b(this) ? getRightBtnLightBackground() : getLeftBtnLightBackground());
                    return;
                }
            }
            View moreButton3 = getMoreButton();
            Intrinsics.checkExpressionValueIsNotNull(moreButton3, "moreButton");
            if (com.finogeeks.lib.applet.modules.ext.w.b(moreButton3)) {
                View moreButton4 = getMoreButton();
                Intrinsics.checkExpressionValueIsNotNull(moreButton4, "moreButton");
                moreButton4.setBackground(getOneBtnLightBackground());
                return;
            }
            View closeButton3 = getCloseButton();
            Intrinsics.checkExpressionValueIsNotNull(closeButton3, "closeButton");
            if (com.finogeeks.lib.applet.modules.ext.w.b(closeButton3)) {
                View closeButton4 = getCloseButton();
                Intrinsics.checkExpressionValueIsNotNull(closeButton4, "closeButton");
                closeButton4.setBackground(getOneBtnLightBackground());
                return;
            }
            return;
        }
        View moreButton5 = getMoreButton();
        Intrinsics.checkExpressionValueIsNotNull(moreButton5, "moreButton");
        if (com.finogeeks.lib.applet.modules.ext.w.b(moreButton5)) {
            View closeButton5 = getCloseButton();
            Intrinsics.checkExpressionValueIsNotNull(closeButton5, "closeButton");
            if (com.finogeeks.lib.applet.modules.ext.w.b(closeButton5)) {
                View moreButton6 = getMoreButton();
                Intrinsics.checkExpressionValueIsNotNull(moreButton6, "moreButton");
                moreButton6.setBackground(m1.b(this) ? getLeftBtnDarkBackground() : getRightBtnDarkBackground());
                View closeButton6 = getCloseButton();
                Intrinsics.checkExpressionValueIsNotNull(closeButton6, "closeButton");
                closeButton6.setBackground(m1.b(this) ? getRightBtnDarkBackground() : getLeftBtnDarkBackground());
                return;
            }
        }
        View moreButton7 = getMoreButton();
        Intrinsics.checkExpressionValueIsNotNull(moreButton7, "moreButton");
        if (com.finogeeks.lib.applet.modules.ext.w.b(moreButton7)) {
            View moreButton8 = getMoreButton();
            Intrinsics.checkExpressionValueIsNotNull(moreButton8, "moreButton");
            moreButton8.setBackground(getOneBtnDarkBackground());
            return;
        }
        View closeButton7 = getCloseButton();
        Intrinsics.checkExpressionValueIsNotNull(closeButton7, "closeButton");
        if (com.finogeeks.lib.applet.modules.ext.w.b(closeButton7)) {
            View closeButton8 = getCloseButton();
            Intrinsics.checkExpressionValueIsNotNull(closeButton8, "closeButton");
            closeButton8.setBackground(getOneBtnDarkBackground());
        }
    }

    public final void a(Boolean bool, Boolean bool2) {
        boolean zB;
        boolean zB2;
        if (bool != null) {
            zB = bool.booleanValue();
        } else {
            View moreButton = getMoreButton();
            Intrinsics.checkExpressionValueIsNotNull(moreButton, "moreButton");
            zB = com.finogeeks.lib.applet.modules.ext.w.b(moreButton);
        }
        if (bool2 != null) {
            zB2 = bool2.booleanValue();
        } else {
            View closeButton = getCloseButton();
            Intrinsics.checkExpressionValueIsNotNull(closeButton, "closeButton");
            zB2 = com.finogeeks.lib.applet.modules.ext.w.b(closeButton);
        }
        int iA = 0;
        if (zB && zB2) {
            b();
            getButtonContainer().setVisibility(0);
            View moreButton2 = getMoreButton();
            Intrinsics.checkExpressionValueIsNotNull(moreButton2, "moreButton");
            moreButton2.setVisibility(0);
            View closeButton2 = getCloseButton();
            Intrinsics.checkExpressionValueIsNotNull(closeButton2, "closeButton");
            closeButton2.setVisibility(0);
            View dividerContainer = getDividerContainer();
            Intrinsics.checkExpressionValueIsNotNull(dividerContainer, "dividerContainer");
            dividerContainer.setVisibility(0);
            iA = com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().capsuleWidth);
        } else if (zB) {
            b();
            getButtonContainer().setVisibility(0);
            View moreButton3 = getMoreButton();
            Intrinsics.checkExpressionValueIsNotNull(moreButton3, "moreButton");
            moreButton3.setVisibility(0);
            View closeButton3 = getCloseButton();
            Intrinsics.checkExpressionValueIsNotNull(closeButton3, "closeButton");
            closeButton3.setVisibility(8);
            View dividerContainer2 = getDividerContainer();
            Intrinsics.checkExpressionValueIsNotNull(dividerContainer2, "dividerContainer");
            dividerContainer2.setVisibility(8);
            iA = com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().capsuleWidth / 2);
        } else if (zB2) {
            ObjectAnimator objectAnimator = this.q;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            getButtonContainer().setVisibility(0);
            View moreButton4 = getMoreButton();
            Intrinsics.checkExpressionValueIsNotNull(moreButton4, "moreButton");
            moreButton4.setVisibility(8);
            View closeButton4 = getCloseButton();
            Intrinsics.checkExpressionValueIsNotNull(closeButton4, "closeButton");
            closeButton4.setVisibility(0);
            View dividerContainer3 = getDividerContainer();
            Intrinsics.checkExpressionValueIsNotNull(dividerContainer3, "dividerContainer");
            dividerContainer3.setVisibility(8);
            iA = com.finogeeks.lib.applet.modules.ext.m.a(this, getCapsuleConfig().capsuleWidth / 2);
        } else {
            ObjectAnimator objectAnimator2 = this.q;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            getButtonContainer().setVisibility(8);
            View moreButton5 = getMoreButton();
            Intrinsics.checkExpressionValueIsNotNull(moreButton5, "moreButton");
            moreButton5.setVisibility(8);
            View closeButton5 = getCloseButton();
            Intrinsics.checkExpressionValueIsNotNull(closeButton5, "closeButton");
            closeButton5.setVisibility(8);
        }
        g();
        ViewGroup.LayoutParams layoutParams = getButtonContainer().getLayoutParams();
        if (layoutParams.width != iA) {
            layoutParams.width = iA;
            getButtonContainer().setLayoutParams(layoutParams);
        }
    }

    public final boolean a() {
        View moreButton = getMoreButton();
        Intrinsics.checkExpressionValueIsNotNull(moreButton, "moreButton");
        return com.finogeeks.lib.applet.modules.ext.w.b(moreButton);
    }

    public final void a(boolean z) {
        ImageView redDotIv = getRedDotIv();
        Intrinsics.checkExpressionValueIsNotNull(redDotIv, "redDotIv");
        redDotIv.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.finogeeks.lib.applet.p009page.view.f fVar, boolean z) {
        int i2;
        this.s = false;
        removeCallbacks(getShowLastUsingRunnable());
        ImageView moreIv = getMoreIv();
        Intrinsics.checkExpressionValueIsNotNull(moreIv, "moreIv");
        moreIv.setVisibility(4);
        boolean zAreEqual = Intrinsics.areEqual(this.l, "light");
        if (fVar == com.finogeeks.lib.applet.p009page.view.f.LOCATION) {
            if (zAreEqual) {
                i2 = R.drawable.fin_applet_capsule_using_location_light;
            } else {
                i2 = R.drawable.fin_applet_capsule_using_location_dark;
            }
        } else if (zAreEqual) {
            i2 = R.drawable.fin_applet_capsule_using_record_light;
        } else {
            i2 = R.drawable.fin_applet_capsule_using_record_dark;
        }
        this.p = Integer.valueOf(i2);
        getUsingImageView().setImageResource(i2);
        ImageView usingImageView = getUsingImageView();
        Intrinsics.checkExpressionValueIsNotNull(usingImageView, "usingImageView");
        usingImageView.setVisibility(0);
        h();
        f();
        this.r = 0;
        if (z) {
            ObjectAnimator objectAnimator = this.q;
            if (objectAnimator == null || !objectAnimator.isRunning()) {
                ObjectAnimator objectAnimator2 = this.q;
                if (objectAnimator2 != null) {
                    objectAnimator2.start();
                }
                this.t = true;
            }
        }
    }

    public final void a(int i2, com.finogeeks.lib.applet.p009page.view.f using) {
        Intrinsics.checkParameterIsNotNull(using, "using");
        if (getUses().containsKey(Integer.valueOf(i2))) {
            getUses().remove(Integer.valueOf(i2));
        }
        getUses().put(Integer.valueOf(i2), using);
        a(using, true);
    }

    public final void a(int i2, boolean z) {
        Set<Integer> setKeySet = getUses().keySet();
        Intrinsics.checkExpressionValueIsNotNull(setKeySet, "uses.keys");
        Integer num = (Integer) CollectionsKt.lastOrNull(setKeySet);
        getUses().remove(Integer.valueOf(i2));
        if (getUses().isEmpty()) {
            ObjectAnimator objectAnimator = this.q;
            if (objectAnimator != null && objectAnimator.isRunning() && this.r < 2 && !z) {
                removeCallbacks(getShowLastUsingRunnable());
                this.s = true;
                return;
            } else {
                c();
                return;
            }
        }
        if (num != null && i2 == num.intValue()) {
            if (this.r < 2 && !z) {
                removeCallbacks(getShowLastUsingRunnable());
                postDelayed(getShowLastUsingRunnable(), ((long) (2 - this.r)) * 1000);
                return;
            }
            Collection<com.finogeeks.lib.applet.p009page.view.f> collectionValues = getUses().values();
            Intrinsics.checkExpressionValueIsNotNull(collectionValues, "uses.values");
            Object objLast = CollectionsKt.last(collectionValues);
            Intrinsics.checkExpressionValueIsNotNull(objLast, "uses.values.last()");
            a((com.finogeeks.lib.applet.p009page.view.f) objLast, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.b = LazyKt.lazy(new g());
        this.c = LazyKt.lazy(new d());
        this.d = LazyKt.lazy(new k());
        this.e = LazyKt.lazy(new l());
        this.f = LazyKt.lazy(new q());
        this.g = LazyKt.lazy(new p());
        this.h = LazyKt.lazy(new j());
        this.i = LazyKt.lazy(new i());
        this.j = LazyKt.lazy(new y());
        this.k = LazyKt.lazy(new t());
        this.l = "dark";
        this.o = LazyKt.lazy(x.b);
        this.u = LazyKt.lazy(new f());
        this.v = LazyKt.lazy(new e());
        this.w = LazyKt.lazy(new o());
        this.x = LazyKt.lazy(new n());
        this.y = LazyKt.lazy(new v());
        this.z = LazyKt.lazy(new u());
        this.A = LazyKt.lazy(new s());
        this.B = LazyKt.lazy(new r());
        this.C = LazyKt.lazy(new h());
        LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_layout_capsule, this);
        e();
        d();
        setButtonStyle("dark");
        getMoreButton().setOnClickListener(new a());
        getCloseButton().setOnClickListener(new b());
        this.D = LazyKt.lazy(new w());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.b = LazyKt.lazy(new g());
        this.c = LazyKt.lazy(new d());
        this.d = LazyKt.lazy(new k());
        this.e = LazyKt.lazy(new l());
        this.f = LazyKt.lazy(new q());
        this.g = LazyKt.lazy(new p());
        this.h = LazyKt.lazy(new j());
        this.i = LazyKt.lazy(new i());
        this.j = LazyKt.lazy(new y());
        this.k = LazyKt.lazy(new t());
        this.l = "dark";
        this.o = LazyKt.lazy(x.b);
        this.u = LazyKt.lazy(new f());
        this.v = LazyKt.lazy(new e());
        this.w = LazyKt.lazy(new o());
        this.x = LazyKt.lazy(new n());
        this.y = LazyKt.lazy(new v());
        this.z = LazyKt.lazy(new u());
        this.A = LazyKt.lazy(new s());
        this.B = LazyKt.lazy(new r());
        this.C = LazyKt.lazy(new h());
        LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_layout_capsule, this);
        e();
        d();
        setButtonStyle("dark");
        getMoreButton().setOnClickListener(new a());
        getCloseButton().setOnClickListener(new b());
        this.D = LazyKt.lazy(new w());
    }
}
