package com.finogeeks.lib.applet.p009page.view.refreshlayout;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.bt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: FinRefreshLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0015\n\u0002\b$\b\u0016\u0018\u0000 \u009d\u00012\u00020\u00012\u00020\u0002:\b\u009d\u0001\u009e\u0001\u009f\u0001 \u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010X\u001a\u00020I2\u0006\u0010Y\u001a\u00020\bH\u0002J\u0010\u0010Z\u001a\u00020\b2\u0006\u0010E\u001a\u00020\bH\u0002J\b\u0010[\u001a\u00020\u001fH\u0002J\b\u0010\\\u001a\u00020IH\u0002J\b\u0010]\u001a\u00020IH\u0016J\u0010\u0010^\u001a\u00020\u001f2\u0006\u0010_\u001a\u00020`H\u0016J\b\u0010a\u001a\u00020IH\u0002J\b\u0010b\u001a\u00020cH\u0014J\u0010\u0010d\u001a\u00020c2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010d\u001a\u00020c2\u0006\u0010e\u001a\u00020fH\u0014J\b\u0010g\u001a\u0004\u0018\u00010/J\u0006\u0010h\u001a\u00020\u001fJ\u0010\u0010i\u001a\u00020I2\u0006\u0010E\u001a\u00020\bH\u0002J\b\u0010j\u001a\u00020IH\u0014J\u0010\u0010k\u001a\u00020\u001f2\u0006\u0010_\u001a\u00020`H\u0016J0\u0010l\u001a\u00020I2\u0006\u0010m\u001a\u00020\u001f2\u0006\u0010n\u001a\u00020\b2\u0006\u0010o\u001a\u00020\b2\u0006\u0010p\u001a\u00020\b2\u0006\u0010q\u001a\u00020\bH\u0014J\u0018\u0010r\u001a\u00020I2\u0006\u0010s\u001a\u00020\b2\u0006\u0010t\u001a\u00020\bH\u0014J(\u0010u\u001a\u00020\u001f2\u0006\u0010Y\u001a\u00020%2\u0006\u0010v\u001a\u0002022\u0006\u0010w\u001a\u0002022\u0006\u0010x\u001a\u00020\u001fH\u0016J \u0010y\u001a\u00020\u001f2\u0006\u0010Y\u001a\u00020%2\u0006\u0010v\u001a\u0002022\u0006\u0010w\u001a\u000202H\u0016J(\u0010z\u001a\u00020I2\u0006\u0010Y\u001a\u00020%2\u0006\u0010{\u001a\u00020\b2\u0006\u0010|\u001a\u00020\b2\u0006\u0010x\u001a\u00020}H\u0016J3\u0010~\u001a\u00020I2\u0006\u0010Y\u001a\u00020%2\u0006\u0010\u007f\u001a\u00020\b2\u0007\u0010\u0080\u0001\u001a\u00020\b2\u0007\u0010\u0081\u0001\u001a\u00020\b2\u0007\u0010\u0082\u0001\u001a\u00020\bH\u0016J#\u0010\u0083\u0001\u001a\u00020I2\u0007\u0010\u0084\u0001\u001a\u00020%2\u0006\u0010Y\u001a\u00020%2\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0016J#\u0010\u0086\u0001\u001a\u00020\u001f2\u0007\u0010\u0084\u0001\u001a\u00020%2\u0006\u0010Y\u001a\u00020%2\u0007\u0010\u0087\u0001\u001a\u00020\bH\u0016J\u0012\u0010\u0088\u0001\u001a\u00020I2\u0007\u0010\u0084\u0001\u001a\u00020%H\u0016J\u0014\u0010\u0089\u0001\u001a\u00020\u001f2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010`H\u0017J\u0007\u0010\u008b\u0001\u001a\u00020IJ\u0012\u0010\u008c\u0001\u001a\u00020I2\u0007\u0010\u008d\u0001\u001a\u00020\u001fH\u0016J\u0010\u0010\u008e\u0001\u001a\u00020I2\u0007\u0010\u008f\u0001\u001a\u00020%J\u0010\u0010\u0090\u0001\u001a\u00020I2\u0007\u0010\u0091\u0001\u001a\u00020/J\u0019\u0010\u0090\u0001\u001a\u00020I2\u0007\u0010\u0091\u0001\u001a\u00020/2\u0007\u0010\u0092\u0001\u001a\u00020cJ\"\u0010\u0090\u0001\u001a\u00020I2\u0007\u0010\u0091\u0001\u001a\u00020/2\u0007\u0010\u0093\u0001\u001a\u00020\b2\u0007\u0010\u0094\u0001\u001a\u00020\bJ\u0010\u0010\u0095\u0001\u001a\u00020I2\u0007\u0010\u0096\u0001\u001a\u00020?Jj\u0010\u0097\u0001\u001a\u00020I2a\u0010\u0098\u0001\u001a\\\u0012\u0013\u0012\u00110\b¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(E\u0012\u0013\u0012\u00110\b¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(F\u0012\u0013\u0012\u001102¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110\u001f¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(H\u0012\u0004\u0012\u00020I0BJ\u0010\u0010\u0099\u0001\u001a\u00020I2\u0007\u0010\u009a\u0001\u001a\u00020\u001fJ\u0007\u0010\u009b\u0001\u001a\u00020IJ\u0012\u0010\u009b\u0001\u001a\u00020I2\u0007\u0010\u009c\u0001\u001a\u00020\u001fH\u0002R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010'\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b)\u0010*R\u000e\u0010-\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u00109\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010,\u001a\u0004\b;\u0010<R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000Rj\u0010A\u001a^\u0012\u0013\u0012\u00110\b¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(E\u0012\u0013\u0012\u00110\b¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(F\u0012\u0013\u0012\u001102¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(G\u0012\u0013\u0012\u00110\u001f¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(H\u0012\u0004\u0012\u00020I\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010J\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010,\u001a\u0004\bL\u0010MR\u001a\u0010O\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010!\"\u0004\bQ\u0010#R\u001a\u0010R\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010!\"\u0004\bT\u0010#R\u001a\u0010U\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\f\"\u0004\bW\u0010\u000e¨\u0006¡\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinRefreshLayout;", "Landroid/view/ViewGroup;", "Landroidx/core/view/NestedScrollingParent;", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defaultMaxOffset", "getDefaultMaxOffset", "()I", "setDefaultMaxOffset", "(I)V", "defaultRefreshHeight", "getDefaultRefreshHeight", "setDefaultRefreshHeight", "durationOffset", "", "getDurationOffset", "()J", "setDurationOffset", "(J)V", "flingSlop", "getFlingSlop", "setFlingSlop", "headerOffset", "getHeaderOffset", "setHeaderOffset", "keepHeaderWhenRefresh", "", "getKeepHeaderWhenRefresh", "()Z", "setKeepHeaderWhenRefresh", "(Z)V", "mContentView", "Landroid/view/View;", "mCurrentOffset", "mGesture", "Landroidx/core/view/GestureDetectorCompat;", "getMGesture", "()Landroidx/core/view/GestureDetectorCompat;", "mGesture$delegate", "Lkotlin/Lazy;", "mGestureExecute", "mHeader", "Lcom/finogeeks/lib/applet/page/view/refreshlayout/IRefreshHeader;", "mHeaderView", "mInitialDownY", "", "mIsBeingDragged", "mIsFling", "mIsReset", "mLastFlingY", "mNestedScrollExecute", "mNestedScrollInProgress", "mOffsetAnimator", "Landroid/animation/ValueAnimator;", "getMOffsetAnimator", "()Landroid/animation/ValueAnimator;", "mOffsetAnimator$delegate", "mOnRefreshListener", "Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinRefreshLayout$OnRefreshListener;", "mRefreshing", "mScrollListener", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", TypedValues.CycleType.S_WAVE_OFFSET, "distance", "percent", "refreshing", "", "mScroller", "Landroid/widget/OverScroller;", "getMScroller", "()Landroid/widget/OverScroller;", "mScroller$delegate", "pinContent", "getPinContent", "setPinContent", "refreshEnable", "getRefreshEnable", "setRefreshEnable", "touchSlop", "getTouchSlop", "setTouchSlop", "animTo", "target", "calculateOffset", "canChildScrollUp", "cancelAnimator", "computeScroll", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "finishSpinner", "generateDefaultLayoutParams", "Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinRefreshLayout$LayoutParams;", "generateLayoutParams", bt.av, "Landroid/view/ViewGroup$LayoutParams;", "getHeader", "isRefreshing", "moveView", "onFinishInflate", "onInterceptTouchEvent", "onLayout", "changed", "l", bt.aG, "r", "b", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onNestedFling", "velocityX", "velocityY", "consumed", "onNestedPreFling", "onNestedPreScroll", "dx", "dy", "", "onNestedScroll", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "onNestedScrollAccepted", "child", "axes", "onStartNestedScroll", "nestedScrollAxes", "onStopNestedScroll", "onTouchEvent", "event", "removeHeader", "requestDisallowInterceptTouchEvent", "disallowIntercept", "setContent", "contentView", "setHeader", "headerView", "params", "width", "height", "setOnRefreshListener", "onRefreshListener", "setScrollListener", "scrollListener", "startRefresh", "refreshByApi", "stopRefresh", "isSuccess", "Companion", "LayoutParams", "OnRefreshListener", "RefreshGestureListener", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class FinRefreshLayout extends ViewGroup implements NestedScrollingParent {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinRefreshLayout.class), "mScroller", "getMScroller()Landroid/widget/OverScroller;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinRefreshLayout.class), "mOffsetAnimator", "getMOffsetAnimator()Landroid/animation/ValueAnimator;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinRefreshLayout.class), "mGesture", "getMGesture()Landroidx/core/view/GestureDetectorCompat;"))};
    private static final int MAX_OFFSET = 30;
    private static final String TAG = "RefreshLayout";
    private HashMap _$_findViewCache;
    private int defaultMaxOffset;
    private int defaultRefreshHeight;
    private long durationOffset;
    private int flingSlop;
    private int headerOffset;
    private boolean keepHeaderWhenRefresh;
    private View mContentView;
    private int mCurrentOffset;

    /* JADX INFO: renamed from: mGesture$delegate, reason: from kotlin metadata */
    private final Lazy mGesture;
    private boolean mGestureExecute;
    private com.finogeeks.lib.applet.p009page.view.refreshlayout.d mHeader;
    private View mHeaderView;
    private float mInitialDownY;
    private boolean mIsBeingDragged;
    private boolean mIsFling;
    private boolean mIsReset;
    private int mLastFlingY;
    private boolean mNestedScrollExecute;
    private boolean mNestedScrollInProgress;

    /* JADX INFO: renamed from: mOffsetAnimator$delegate, reason: from kotlin metadata */
    private final Lazy mOffsetAnimator;
    private c mOnRefreshListener;
    private boolean mRefreshing;
    private Function4<? super Integer, ? super Integer, ? super Float, ? super Boolean, Unit> mScrollListener;

    /* JADX INFO: renamed from: mScroller$delegate, reason: from kotlin metadata */
    private final Lazy mScroller;
    private boolean pinContent;
    private boolean refreshEnable;
    private int touchSlop;

    /* JADX INFO: compiled from: FinRefreshLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J(\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinRefreshLayout$RefreshGestureListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "(Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinRefreshLayout;)V", "onFling", "", "e1", "Landroid/view/MotionEvent;", "e2", "velocityX", "", "velocityY", "onScroll", "distanceX", "distanceY", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    private final class RefreshGestureListener extends GestureDetector.SimpleOnGestureListener {
        public RefreshGestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
            Intrinsics.checkParameterIsNotNull(e1, "e1");
            Intrinsics.checkParameterIsNotNull(e2, "e2");
            FinRefreshLayout.this.mGestureExecute = true;
            com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar = FinRefreshLayout.this.mHeader;
            int iC = dVar != null ? dVar.c() : FinRefreshLayout.this.getDefaultRefreshHeight();
            if (velocityY > 0 && (!FinRefreshLayout.this.mRefreshing || !FinRefreshLayout.this.getKeepHeaderWhenRefresh() || FinRefreshLayout.this.mCurrentOffset >= iC)) {
                return super.onFling(e1, e2, velocityX, velocityY);
            }
            if (Math.abs(velocityY) > FinRefreshLayout.this.getFlingSlop()) {
                FinRefreshLayout.this.mIsFling = true;
                FinRefreshLayout.this.getMScroller().fling(0, 0, (int) velocityX, -((int) velocityY), Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                FinRefreshLayout.this.invalidate();
            }
            return super.onFling(e1, e2, velocityX, velocityY);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
            int height;
            Intrinsics.checkParameterIsNotNull(e1, "e1");
            Intrinsics.checkParameterIsNotNull(e2, "e2");
            FinRefreshLayout.this.mGestureExecute = true;
            com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar = FinRefreshLayout.this.mHeader;
            if (dVar != null) {
                height = dVar.d();
            } else {
                height = FinRefreshLayout.this.getDefaultMaxOffset() == -1 ? FinRefreshLayout.this.getHeight() : FinRefreshLayout.this.getDefaultMaxOffset();
            }
            if ((FinRefreshLayout.this.mCurrentOffset == 0 && distanceY > 0) || (FinRefreshLayout.this.mCurrentOffset == height && distanceY < 0)) {
                return super.onScroll(e1, e2, distanceX, distanceY);
            }
            int i = -FinRefreshLayout.this.calculateOffset((int) distanceY);
            if (FinRefreshLayout.this.mCurrentOffset + i > height) {
                i = height - FinRefreshLayout.this.mCurrentOffset;
            } else if (FinRefreshLayout.this.mCurrentOffset + i < 0) {
                i = -FinRefreshLayout.this.mCurrentOffset;
            }
            FinRefreshLayout.this.moveView(i);
            return super.onScroll(e1, e2, distanceX, distanceY);
        }
    }

    /* JADX INFO: compiled from: FinRefreshLayout.kt */
    public static final class b extends ViewGroup.MarginLayoutParams {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context c, AttributeSet attrs) {
            super(c, attrs);
            Intrinsics.checkParameterIsNotNull(c, "c");
            Intrinsics.checkParameterIsNotNull(attrs, "attrs");
        }

        public b(int i, int i2) {
            super(i, i2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewGroup.LayoutParams source) {
            super(source);
            Intrinsics.checkParameterIsNotNull(source, "source");
        }
    }

    /* JADX INFO: compiled from: FinRefreshLayout.kt */
    public interface c {
        void a(boolean z);
    }

    /* JADX INFO: compiled from: FinRefreshLayout.kt */
    static final class d extends Lambda implements Function0<GestureDetectorCompat> {
        final /* synthetic */ Context c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context) {
            super(0);
            this.c = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final GestureDetectorCompat invoke() {
            GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(this.c, new com.finogeeks.lib.applet.p009page.view.refreshlayout.b(FinRefreshLayout.this.new RefreshGestureListener()));
            gestureDetectorCompat.setIsLongpressEnabled(false);
            return gestureDetectorCompat;
        }
    }

    /* JADX INFO: compiled from: FinRefreshLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/animation/ValueAnimator;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function0<ValueAnimator> {

        /* JADX INFO: compiled from: FinRefreshLayout.kt */
        static final class a implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ ValueAnimator a;
            final /* synthetic */ e b;

            a(ValueAnimator valueAnimator, e eVar) {
                this.a = valueAnimator;
                this.b = eVar;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                Object animatedValue = this.a.getAnimatedValue();
                if (animatedValue == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                int iIntValue = ((Integer) animatedValue).intValue();
                FinRefreshLayout finRefreshLayout = FinRefreshLayout.this;
                finRefreshLayout.moveView(iIntValue - finRefreshLayout.mCurrentOffset);
            }
        }

        e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ValueAnimator invoke() {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.addUpdateListener(new a(valueAnimator, this));
            return valueAnimator;
        }
    }

    /* JADX INFO: compiled from: FinRefreshLayout.kt */
    static final class f extends Lambda implements Function0<OverScroller> {
        final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context) {
            super(0);
            this.b = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final OverScroller invoke() {
            return new OverScroller(this.b);
        }
    }

    /* JADX INFO: compiled from: FinRefreshLayout.kt */
    static final class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FinRefreshLayout.this.animTo(0);
        }
    }

    public FinRefreshLayout(Context context) {
        this(context, null, 0, 6, null);
    }

    public FinRefreshLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinRefreshLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.mScroller = LazyKt.lazy(new f(context));
        this.mOffsetAnimator = LazyKt.lazy(new e());
        this.mGesture = LazyKt.lazy(new d(context));
        this.mIsReset = true;
        this.durationOffset = 200L;
        this.keepHeaderWhenRefresh = true;
        this.refreshEnable = true;
        this.flingSlop = 1000;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        Intrinsics.checkExpressionValueIsNotNull(viewConfiguration, "ViewConfiguration.get(context)");
        this.touchSlop = viewConfiguration.getScaledTouchSlop() * 2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FinRefreshLayout);
        Intrinsics.checkExpressionValueIsNotNull(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…yleable.FinRefreshLayout)");
        this.pinContent = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FinRefreshLayout_fin_applet_pin_content, false);
        this.keepHeaderWhenRefresh = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FinRefreshLayout_fin_applet_keep_header, true);
        this.refreshEnable = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FinRefreshLayout_fin_applet_refresh_enable, true);
        this.durationOffset = typedArrayObtainStyledAttributes.getInt(R.styleable.FinRefreshLayout_fin_applet_duration_offset, 200);
        this.defaultRefreshHeight = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.FinRefreshLayout_fin_applet_def_refresh_height, Integer.MAX_VALUE);
        this.defaultMaxOffset = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.FinRefreshLayout_fin_applet_def_max_offset, this.defaultMaxOffset);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animTo(int target) {
        cancelAnimator();
        if (!this.keepHeaderWhenRefresh) {
            target = 0;
        }
        if (this.mCurrentOffset == target) {
            return;
        }
        FLog.d$default(TAG, "animTo " + this.mCurrentOffset + " to " + target, null, 4, null);
        getMOffsetAnimator().setDuration(this.durationOffset);
        getMOffsetAnimator().setIntValues(this.mCurrentOffset, target);
        getMOffsetAnimator().start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int calculateOffset(int offset) {
        int height;
        com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar = this.mHeader;
        if (dVar != null) {
            height = dVar.d();
        } else {
            height = this.defaultMaxOffset;
            if (height == -1) {
                height = getHeight();
            }
        }
        float f2 = offset > 0 ? 0.8f : 1.0f - (this.mCurrentOffset / height);
        return offset > 0 ? RangesKt.coerceAtMost(30, (int) Math.ceil(f2 * offset)) : RangesKt.coerceAtLeast(-30, (int) Math.floor(f2 * offset));
    }

    private final boolean canChildScrollUp() {
        View view = this.mContentView;
        if (view != null) {
            return view.canScrollVertically(-1);
        }
        return false;
    }

    private final void cancelAnimator() {
        if (getMOffsetAnimator().isRunning()) {
            getMOffsetAnimator().cancel();
        }
    }

    private final void finishSpinner() {
        FLog.d$default(TAG, "finishSpinner mCurrentOffset is " + this.mCurrentOffset + " , mRefreshing is " + this.mRefreshing, null, 4, null);
        if (this.mCurrentOffset <= 0) {
            if (this.mRefreshing) {
                stopRefresh();
                return;
            }
            return;
        }
        com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar = this.mHeader;
        int iC = dVar != null ? dVar.c() : this.defaultRefreshHeight;
        if (!this.mRefreshing) {
            int i = this.mCurrentOffset;
            int i2 = (i < iC || !this.mIsReset) ? 0 : iC;
            if (i >= iC && this.mIsReset) {
                this.mRefreshing = true;
                this.mIsReset = false;
                com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar2 = this.mHeader;
                if (dVar2 != null) {
                    dVar2.a(this);
                }
                c cVar = this.mOnRefreshListener;
                if (cVar != null) {
                    cVar.a(false);
                }
            }
            iC = i2;
        } else if (this.mCurrentOffset < iC / 2) {
            iC = 0;
        }
        animTo(iC);
    }

    private final GestureDetectorCompat getMGesture() {
        Lazy lazy = this.mGesture;
        KProperty kProperty = $$delegatedProperties[2];
        return (GestureDetectorCompat) lazy.getValue();
    }

    private final ValueAnimator getMOffsetAnimator() {
        Lazy lazy = this.mOffsetAnimator;
        KProperty kProperty = $$delegatedProperties[1];
        return (ValueAnimator) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OverScroller getMScroller() {
        Lazy lazy = this.mScroller;
        KProperty kProperty = $$delegatedProperties[0];
        return (OverScroller) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void moveView(int offset) {
        View view;
        com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar;
        com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar2 = this.mHeader;
        int iC = dVar2 != null ? dVar2.c() : this.defaultRefreshHeight;
        if (!this.mRefreshing && this.mCurrentOffset == 0 && offset > 0 && (dVar = this.mHeader) != null) {
            dVar.c(this);
        }
        boolean z = this.mCurrentOffset > getHeight() || this.mCurrentOffset == 0;
        this.mCurrentOffset += offset;
        View view2 = this.mHeaderView;
        if (view2 != null) {
            view2.offsetTopAndBottom(offset);
        }
        if (!this.pinContent && (view = this.mContentView) != null) {
            view.offsetTopAndBottom(offset);
        }
        if (z) {
            invalidate();
        }
        com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar3 = this.mHeader;
        if (dVar3 != null) {
            int i = this.mCurrentOffset;
            dVar3.a(this, i, i / iC, this.mRefreshing);
        }
        Function4<? super Integer, ? super Integer, ? super Float, ? super Boolean, Unit> function4 = this.mScrollListener;
        if (function4 != null) {
            function4.invoke(Integer.valueOf(offset), Integer.valueOf(this.mCurrentOffset), Float.valueOf(this.mCurrentOffset / iC), Boolean.valueOf(this.mRefreshing));
        }
        if (this.mRefreshing || offset >= 0 || this.mCurrentOffset != 0) {
            return;
        }
        com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar4 = this.mHeader;
        if (dVar4 != null) {
            dVar4.b(this);
        }
        this.mIsReset = true;
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // android.view.View
    public void computeScroll() {
        int height;
        if (!getMScroller().computeScrollOffset() || !this.mIsFling) {
            if (this.mIsFling) {
                FLog.d$default(TAG, "mScroll fling complete mCurrentOffset is " + this.mCurrentOffset, null, 4, null);
                this.mIsFling = false;
                finishSpinner();
                return;
            }
            return;
        }
        int currY = this.mLastFlingY - getMScroller().getCurrY();
        com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar = this.mHeader;
        int iC = dVar != null ? dVar.c() : this.defaultRefreshHeight;
        com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar2 = this.mHeader;
        if (dVar2 != null) {
            height = dVar2.d();
        } else {
            height = this.defaultMaxOffset;
            if (height == -1) {
                height = getHeight();
            }
        }
        if (currY <= 0) {
            iC = height;
        }
        this.mLastFlingY = getMScroller().getCurrY();
        if (this.mCurrentOffset > 0 || (currY > 0 && !canChildScrollUp())) {
            int i = this.mCurrentOffset;
            int i2 = i + currY;
            if (i2 > iC) {
                currY = iC - i;
            } else if (i2 < 0) {
                currY = -i;
            }
            moveView(currY);
            if (this.mCurrentOffset >= iC) {
                getMScroller().forceFinished(true);
            }
        } else if (currY < 0) {
            View view = this.mContentView;
            if (!(view instanceof RecyclerView)) {
                view = null;
            }
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView != null) {
                recyclerView.fling(0, (int) getMScroller().getCurrVelocity());
            }
            View view2 = this.mContentView;
            if (!(view2 instanceof NestedScrollView)) {
                view2 = null;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view2;
            if (nestedScrollView != null) {
                nestedScrollView.fling((int) getMScroller().getCurrVelocity());
            }
            View view3 = this.mContentView;
            ScrollView scrollView = (ScrollView) (view3 instanceof ScrollView ? view3 : null);
            if (scrollView != null) {
                scrollView.fling((int) getMScroller().getCurrVelocity());
            }
            getMScroller().forceFinished(true);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkParameterIsNotNull(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            cancelAnimator();
            this.mIsFling = false;
            this.mLastFlingY = 0;
        } else if ((action == 1 || action == 3) && !this.mNestedScrollExecute && !this.mGestureExecute) {
            finishSpinner();
        }
        return super.dispatchTouchEvent(ev);
    }

    public final int getDefaultMaxOffset() {
        return this.defaultMaxOffset;
    }

    public final int getDefaultRefreshHeight() {
        return this.defaultRefreshHeight;
    }

    public final long getDurationOffset() {
        return this.durationOffset;
    }

    public final int getFlingSlop() {
        return this.flingSlop;
    }

    /* JADX INFO: renamed from: getHeader, reason: from getter */
    public final com.finogeeks.lib.applet.p009page.view.refreshlayout.d getMHeader() {
        return this.mHeader;
    }

    public final int getHeaderOffset() {
        return this.headerOffset;
    }

    public final boolean getKeepHeaderWhenRefresh() {
        return this.keepHeaderWhenRefresh;
    }

    public final boolean getPinContent() {
        return this.pinContent;
    }

    public final boolean getRefreshEnable() {
        return this.refreshEnable;
    }

    public final int getTouchSlop() {
        return this.touchSlop;
    }

    /* JADX INFO: renamed from: isRefreshing, reason: from getter */
    public final boolean getMRefreshing() {
        return this.mRefreshing;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 2) {
            throw new IllegalStateException("RefreshLayout can only accommodate two elements");
        }
        if (getChildCount() == 1) {
            this.mContentView = getChildAt(0);
        } else if (getChildCount() == 2) {
            this.mContentView = getChildAt(1);
            KeyEvent.Callback childAt = getChildAt(0);
            if (!(childAt instanceof com.finogeeks.lib.applet.p009page.view.refreshlayout.d)) {
                childAt = null;
            }
            com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar = (com.finogeeks.lib.applet.p009page.view.refreshlayout.d) childAt;
            if (dVar == null) {
                return;
            }
            this.mHeader = dVar;
            this.mHeaderView = getChildAt(0);
        }
        View view = this.mHeaderView;
        if (view != null) {
            view.bringToFront();
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkParameterIsNotNull(ev, "ev");
        if (!isEnabled() || !this.refreshEnable || this.mNestedScrollInProgress || canChildScrollUp()) {
            return false;
        }
        if (this.pinContent && this.keepHeaderWhenRefresh) {
            return false;
        }
        int action = ev.getAction();
        if (action == 0) {
            this.mIsBeingDragged = false;
            this.mInitialDownY = ev.getY();
            getMGesture().onTouchEvent(ev);
        } else if (action == 1) {
            this.mIsBeingDragged = false;
        } else if (action != 2) {
            if (action == 3) {
                this.mIsBeingDragged = false;
            }
        } else if (!this.mIsBeingDragged) {
            if (this.mRefreshing) {
                if (Math.abs(ev.getY() - this.mInitialDownY) > 0) {
                    this.mIsBeingDragged = true;
                }
            } else if (ev.getY() - this.mInitialDownY > this.touchSlop) {
                this.mIsBeingDragged = true;
            }
        }
        return this.mIsBeingDragged;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b2) {
        View view = this.mHeaderView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.page.view.refreshlayout.FinRefreshLayout.LayoutParams");
            }
            b bVar = (b) layoutParams;
            int paddingLeft = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            int paddingTop = ((getPaddingTop() + ((ViewGroup.MarginLayoutParams) bVar).topMargin) - view.getMeasuredHeight()) + this.mCurrentOffset + this.headerOffset;
            view.layout(paddingLeft, paddingTop, view.getMeasuredWidth() + paddingLeft, view.getMeasuredHeight() + paddingTop);
        }
        View view2 = this.mContentView;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            if (layoutParams2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.page.view.refreshlayout.FinRefreshLayout.LayoutParams");
            }
            b bVar2 = (b) layoutParams2;
            int paddingLeft2 = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin;
            int paddingTop2 = getPaddingTop() + ((ViewGroup.MarginLayoutParams) bVar2).topMargin + (this.pinContent ? 0 : this.mCurrentOffset);
            view2.layout(paddingLeft2, paddingTop2, view2.getMeasuredWidth() + paddingLeft2, view2.getMeasuredHeight() + paddingTop2);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        IntRange intRangeUntil = RangesKt.until(0, getChildCount());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(getChildAt(((IntIterator) it).nextInt()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            measureChildWithMargins((View) it2.next(), widthMeasureSpec, 0, heightMeasureSpec, 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View target, float velocityX, float velocityY, boolean consumed) {
        Intrinsics.checkParameterIsNotNull(target, "target");
        if (this.mRefreshing && velocityY < (-this.flingSlop) && this.keepHeaderWhenRefresh) {
            this.mIsFling = true;
            getMScroller().fling(0, 0, (int) velocityX, (int) velocityY, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            invalidate();
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View target, float velocityX, float velocityY) {
        Intrinsics.checkParameterIsNotNull(target, "target");
        this.mNestedScrollExecute = true;
        if (this.mCurrentOffset <= 0) {
            return false;
        }
        com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar = this.mHeader;
        int iC = dVar != null ? dVar.c() : this.defaultRefreshHeight;
        if ((velocityY >= 0 || (this.mRefreshing && this.keepHeaderWhenRefresh && this.mCurrentOffset < iC)) && Math.abs(velocityY) > this.flingSlop) {
            this.mIsFling = true;
            getMScroller().fling(0, 0, (int) velocityX, (int) velocityY, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            invalidate();
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View target, int dx, int dy, int[] consumed) {
        Intrinsics.checkParameterIsNotNull(target, "target");
        Intrinsics.checkParameterIsNotNull(consumed, "consumed");
        this.mNestedScrollExecute = true;
        int i = this.mCurrentOffset;
        if (i <= 0 || dy <= 0) {
            return;
        }
        int i2 = dy > i ? i : dy;
        if (dy > i) {
            dy -= i;
        }
        consumed[1] = dy;
        moveView(-i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed) {
        int height;
        int i;
        Intrinsics.checkParameterIsNotNull(target, "target");
        com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar = this.mHeader;
        if (dVar != null) {
            height = dVar.d();
        } else {
            height = this.defaultMaxOffset;
            if (height == -1) {
                height = getHeight();
            }
        }
        if (dyUnconsumed >= 0 || canChildScrollUp() || (i = this.mCurrentOffset) >= height) {
            return;
        }
        if (i - dyUnconsumed > height) {
            dyUnconsumed = i - height;
        }
        moveView(-calculateOffset(dyUnconsumed));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View child, View target, int axes) {
        Intrinsics.checkParameterIsNotNull(child, "child");
        Intrinsics.checkParameterIsNotNull(target, "target");
        this.mNestedScrollExecute = false;
        this.mNestedScrollInProgress = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View child, View target, int nestedScrollAxes) {
        Intrinsics.checkParameterIsNotNull(child, "child");
        Intrinsics.checkParameterIsNotNull(target, "target");
        return isEnabled() && this.refreshEnable && !((this.mRefreshing && this.pinContent && this.keepHeaderWhenRefresh) || (nestedScrollAxes & 2) == 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View child) {
        Intrinsics.checkParameterIsNotNull(child, "child");
        if (!this.mIsFling && this.mNestedScrollExecute) {
            finishSpinner();
        }
        this.mNestedScrollExecute = false;
        this.mNestedScrollInProgress = false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (event == null || !isEnabled() || this.mNestedScrollExecute || canChildScrollUp()) {
            return false;
        }
        getMGesture().onTouchEvent(event);
        if (event.getAction() == 1) {
            if (!this.mIsFling && this.mGestureExecute) {
                finishSpinner();
            }
            this.mGestureExecute = false;
        }
        return true;
    }

    public final void removeHeader() {
        removeView(this.mHeaderView);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean disallowIntercept) {
        View view = this.mContentView;
        if (view != null) {
            if (view == null) {
                Intrinsics.throwNpe();
            }
            if (!ViewCompat.isNestedScrollingEnabled(view)) {
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(disallowIntercept);
    }

    public final void setContent(View contentView) {
        Intrinsics.checkParameterIsNotNull(contentView, "contentView");
        removeView(this.mContentView);
        this.mContentView = contentView;
        addView(contentView, 1, generateDefaultLayoutParams());
        View view = this.mContentView;
        if (view != null) {
            view.bringToFront();
        }
    }

    public final void setDefaultMaxOffset(int i) {
        this.defaultMaxOffset = i;
    }

    public final void setDefaultRefreshHeight(int i) {
        this.defaultRefreshHeight = i;
    }

    public final void setDurationOffset(long j) {
        this.durationOffset = j;
    }

    public final void setFlingSlop(int i) {
        this.flingSlop = i;
    }

    public final void setHeader(com.finogeeks.lib.applet.p009page.view.refreshlayout.d headerView) {
        Intrinsics.checkParameterIsNotNull(headerView, "headerView");
        setHeader(headerView, -1, -2);
    }

    public final void setHeaderOffset(int i) {
        this.headerOffset = i;
    }

    public final void setKeepHeaderWhenRefresh(boolean z) {
        this.keepHeaderWhenRefresh = z;
    }

    public final void setOnRefreshListener(c onRefreshListener) {
        Intrinsics.checkParameterIsNotNull(onRefreshListener, "onRefreshListener");
        this.mOnRefreshListener = onRefreshListener;
    }

    public final void setPinContent(boolean z) {
        this.pinContent = z;
    }

    public final void setRefreshEnable(boolean z) {
        this.refreshEnable = z;
    }

    public final void setScrollListener(Function4<? super Integer, ? super Integer, ? super Float, ? super Boolean, Unit> scrollListener) {
        Intrinsics.checkParameterIsNotNull(scrollListener, "scrollListener");
        this.mScrollListener = scrollListener;
    }

    public final void setTouchSlop(int i) {
        this.touchSlop = i;
    }

    public final void startRefresh(boolean refreshByApi) {
        if (this.mRefreshing || !this.refreshEnable) {
            return;
        }
        this.mRefreshing = true;
        this.mIsReset = false;
        com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar = this.mHeader;
        if (dVar != null) {
            dVar.a(this);
        }
        c cVar = this.mOnRefreshListener;
        if (cVar != null) {
            cVar.a(refreshByApi);
        }
        View view = this.mContentView;
        if (view != null) {
            view.scrollTo(0, 0);
        }
        com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar2 = this.mHeader;
        animTo(dVar2 != null ? dVar2.c() : this.defaultRefreshHeight);
    }

    public final void stopRefresh() {
        stopRefresh(true);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0034  */
    private final void stopRefresh(boolean isSuccess) {
        long jA;
        if (this.mRefreshing) {
            com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar = this.mHeader;
            if (dVar != null) {
                dVar.a(this, isSuccess);
            }
            this.mRefreshing = false;
            if (this.mCurrentOffset == 0) {
                this.mIsReset = true;
                cancelAnimator();
                com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar2 = this.mHeader;
                if (dVar2 != null) {
                    dVar2.b(this);
                    return;
                }
                return;
            }
            if (isSuccess) {
                com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar3 = this.mHeader;
                if (dVar3 != null) {
                    jA = dVar3.b();
                } else {
                    jA = 0;
                }
            } else {
                com.finogeeks.lib.applet.p009page.view.refreshlayout.d dVar4 = this.mHeader;
                if (dVar4 != null) {
                    jA = dVar4.a();
                } else {
                    jA = 0;
                }
            }
            postDelayed(new g(), jA);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public b generateDefaultLayoutParams() {
        return new b(-1, -1);
    }

    public final void setHeader(com.finogeeks.lib.applet.p009page.view.refreshlayout.d headerView, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(headerView, "headerView");
        b bVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        ((ViewGroup.MarginLayoutParams) bVarGenerateDefaultLayoutParams).width = i;
        ((ViewGroup.MarginLayoutParams) bVarGenerateDefaultLayoutParams).height = i2;
        setHeader(headerView, bVarGenerateDefaultLayoutParams);
    }

    @Override // android.view.ViewGroup
    public b generateLayoutParams(AttributeSet attrs) {
        Intrinsics.checkParameterIsNotNull(attrs, "attrs");
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        return new b(context, attrs);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public b generateLayoutParams(ViewGroup.LayoutParams p) {
        Intrinsics.checkParameterIsNotNull(p, "p");
        return new b(p);
    }

    public final void setHeader(com.finogeeks.lib.applet.p009page.view.refreshlayout.d headerView, b params) {
        Intrinsics.checkParameterIsNotNull(headerView, "headerView");
        Intrinsics.checkParameterIsNotNull(params, "params");
        removeHeader();
        this.mHeader = headerView;
        boolean z = headerView instanceof View;
        Object obj = headerView;
        if (!z) {
            obj = null;
        }
        View view = (View) obj;
        this.mHeaderView = view;
        addView(view, 0, params);
        View view2 = this.mHeaderView;
        if (view2 != null) {
            view2.bringToFront();
        }
    }

    public /* synthetic */ FinRefreshLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
