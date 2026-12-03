package com.finogeeks.lib.applet.externallib.subscaleview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.umeng.analytics.pro.f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SubsamplingScaleTapImageView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001d¨\u0006 "}, d2 = {"Lcom/finogeeks/lib/applet/externallib/subscaleview/SubsamplingScaleTapImageView;", "Lcom/finogeeks/lib/applet/externallib/subscaleview/SubsamplingScaleImageView;", "Landroid/content/Context;", f.X, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lcom/finogeeks/lib/applet/externallib/subscaleview/SubsamplingScaleTapImageView$OnTapListener;", "onTapListener", "", "setOnTapListener", "(Lcom/finogeeks/lib/applet/externallib/subscaleview/SubsamplingScaleTapImageView$OnTapListener;)V", "", "scaledTouchSlop$delegate", "Lkotlin/Lazy;", "getScaledTouchSlop", "()F", "scaledTouchSlop", "downEventX", "F", "downEventY", "isTapped", "Z", "Lcom/finogeeks/lib/applet/externallib/subscaleview/SubsamplingScaleTapImageView$OnTapListener;", "Companion", "OnTapListener", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class SubsamplingScaleTapImageView extends com.finogeeks.lib.applet.externallib.subscaleview.c {
    static final /* synthetic */ KProperty[] I0 = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SubsamplingScaleTapImageView.class), "scaledTouchSlop", "getScaledTouchSlop()F"))};
    private b D0;
    private float E0;
    private float F0;
    private final Lazy G0;
    private boolean H0;

    /* JADX INFO: compiled from: SubsamplingScaleTapImageView.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: SubsamplingScaleTapImageView.kt */
    public interface b {
        void onTap();
    }

    /* JADX INFO: compiled from: SubsamplingScaleTapImageView.kt */
    static final class c extends Lambda implements Function0<Float> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            return Float.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final float invoke2() {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(SubsamplingScaleTapImageView.this.getContext());
            Intrinsics.checkExpressionValueIsNotNull(viewConfiguration, "ViewConfiguration.get(getContext())");
            return viewConfiguration.getScaledTouchSlop();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubsamplingScaleTapImageView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    public /* synthetic */ SubsamplingScaleTapImageView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final float getScaledTouchSlop() {
        Lazy lazy = this.G0;
        KProperty kProperty = I0[0];
        return ((Number) lazy.getValue()).floatValue();
    }

    @Override // com.finogeeks.lib.applet.externallib.subscaleview.c, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        b bVar;
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (this.D0 == null) {
            return super.onTouchEvent(event);
        }
        int action = event.getAction();
        if (action == 0) {
            this.H0 = true;
            this.E0 = event.getX();
            this.F0 = event.getY();
        } else if (action != 1) {
            if (action == 2 && (Math.abs(event.getX() - this.E0) > getScaledTouchSlop() || Math.abs(event.getY() - this.F0) > getScaledTouchSlop())) {
                this.H0 = false;
            }
        } else if (event.getEventTime() - event.getDownTime() < 200 && this.H0 && (bVar = this.D0) != null) {
            bVar.onTap();
        }
        return super.onTouchEvent(event);
    }

    public final void setOnTapListener(b onTapListener) {
        Intrinsics.checkParameterIsNotNull(onTapListener, "onTapListener");
        this.D0 = onTapListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubsamplingScaleTapImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.G0 = LazyKt.lazy(new c());
    }
}
