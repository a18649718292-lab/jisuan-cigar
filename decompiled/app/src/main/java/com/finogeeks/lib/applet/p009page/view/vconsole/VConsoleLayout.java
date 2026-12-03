package com.finogeeks.lib.applet.p009page.view.vconsole;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.customview.widget.ViewDragHelper;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.p009page.view.webview.FinWebView;
import com.finogeeks.lib.applet.p009page.view.webview.j;
import com.finogeeks.lib.applet.utils.m1;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.g.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VConsoleLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001:\u0001/B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010 \u001a\u00020\u0018J\b\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0014J\u0010\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020&H\u0016J\u0006\u0010'\u001a\u00020\"J\u0010\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020&H\u0017J\u001e\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020\bJ\b\u0010.\u001a\u00020\bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/vconsole/VConsoleLayout;", "Landroid/widget/FrameLayout;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "btnLayoutChangeListener", "Landroid/view/View$OnLayoutChangeListener;", "btnLayoutListenerRegistered", "", "maxOutRange", "", "pendingBtnInsideLayout", "vConsoleBtn", "Landroid/widget/TextView;", "getVConsoleBtn", "()Landroid/widget/TextView;", "vConsoleBtnLimitBottom", "vConsoleBtnLimitTop", "vConsoleBtnMarginBottom", "getVConsoleBtnMarginBottom$finapplet_release", "()I", "setVConsoleBtnMarginBottom$finapplet_release", "(I)V", "vConsoleWebView", "Lcom/finogeeks/lib/applet/page/view/webview/FinWebView;", "getVConsoleWebView", "()Lcom/finogeeks/lib/applet/page/view/webview/FinWebView;", "setVConsoleWebView", "(Lcom/finogeeks/lib/applet/page/view/webview/FinWebView;)V", "viewDragHelper", "Landroidx/customview/widget/ViewDragHelper;", "kotlin.jvm.PlatformType", "addVConsoleWebView", "clearBtnLayoutListener", "", "onDetachedFromWindow", "onInterceptTouchEvent", "ev", "Landroid/view/MotionEvent;", "onOrientationChanged", "onTouchEvent", "event", "setVConsoleBtnLimitArea", "limitTop", "limitBottom", "ensureBtnInsideLayout", "updateVConsoleBtnInsideLayout", "VConsoleWebView", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class VConsoleLayout extends FrameLayout {
    private final TextView b;
    private FinWebView c;
    private int d;
    private final int e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private final ViewDragHelper j;
    private final View.OnLayoutChangeListener k;
    private final Host l;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.g.a$a */
    /* JADX INFO: compiled from: VConsoleLayout.kt */
    private static final class a extends FinWebView {
        private HashMap b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, FinAppConfig finAppConfig, FinAppInfo finAppInfo) {
            super(context, finAppConfig, false, finAppInfo);
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        }

        @Override // com.finogeeks.lib.applet.p009page.view.webview.FinWebView, com.finogeeks.lib.applet.webview.WebView
        public void _$_clearFindViewByIdCache() {
            HashMap map = this.b;
            if (map != null) {
                map.clear();
            }
        }

        @Override // com.finogeeks.lib.applet.p009page.view.webview.FinWebView, com.finogeeks.lib.applet.webview.WebView
        public View _$_findCachedViewById(int i) {
            if (this.b == null) {
                this.b = new HashMap();
            }
            View view = (View) this.b.get(Integer.valueOf(i));
            if (view != null) {
                return view;
            }
            View viewFindViewById = findViewById(i);
            this.b.put(Integer.valueOf(i), viewFindViewById);
            return viewFindViewById;
        }

        @Override // com.finogeeks.lib.applet.p009page.view.webview.FinWebView
        public String tag() {
            return "VConsoleWebView";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.g.a$b */
    /* JADX INFO: compiled from: VConsoleLayout.kt */
    static final class b implements View.OnLayoutChangeListener {
        b() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            VConsoleLayout.this.d();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.g.a$c */
    /* JADX INFO: compiled from: VConsoleLayout.kt */
    public static final class c extends ViewDragHelper.Callback {
        c() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View child, int i, int i2) {
            Intrinsics.checkParameterIsNotNull(child, "child");
            return RangesKt.coerceAtLeast(-VConsoleLayout.this.e, RangesKt.coerceAtMost(i, (VConsoleLayout.this.getWidth() - child.getWidth()) + VConsoleLayout.this.e));
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View child, int i, int i2) {
            Intrinsics.checkParameterIsNotNull(child, "child");
            return RangesKt.coerceAtLeast((-VConsoleLayout.this.e) + VConsoleLayout.this.f, RangesKt.coerceAtMost(i, (VConsoleLayout.this.getHeight() - child.getHeight()) - RangesKt.coerceAtLeast(VConsoleLayout.this.g - VConsoleLayout.this.e, VConsoleLayout.this.getD())));
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View child) {
            Intrinsics.checkParameterIsNotNull(child, "child");
            return 1;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View child) {
            Intrinsics.checkParameterIsNotNull(child, "child");
            return 1;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View changedView, int i, int i2, int i3, int i4) {
            Intrinsics.checkParameterIsNotNull(changedView, "changedView");
            if (Intrinsics.areEqual(changedView, VConsoleLayout.this.getB())) {
                ViewGroup.LayoutParams layoutParams = VConsoleLayout.this.getB().getLayoutParams();
                if (layoutParams == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.gravity = 80;
                layoutParams2.leftMargin = VConsoleLayout.this.getB().getLeft();
                layoutParams2.bottomMargin = VConsoleLayout.this.getHeight() - VConsoleLayout.this.getB().getBottom();
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View child, int i) {
            Intrinsics.checkParameterIsNotNull(child, "child");
            return Intrinsics.areEqual(child, VConsoleLayout.this.getB());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VConsoleLayout(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.l = host;
        TextView textView = new TextView(getContext());
        textView.setVisibility(4);
        textView.setBackgroundResource(R.drawable.fin_applet_btn_console);
        textView.setGravity(17);
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setText("vConsole");
        this.b = textView;
        this.d = m.a((View) this, 15);
        this.e = m.a((View) this, 10.5f);
        this.j = ViewDragHelper.create(this, new c());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(m.a((View) this, 106), m.a((View) this, 48));
        layoutParams.gravity = 8388693;
        layoutParams.bottomMargin = this.d;
        addView(textView, layoutParams);
        this.k = new b();
    }

    /* JADX INFO: renamed from: getVConsoleBtn, reason: from getter */
    public final TextView getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: getVConsoleBtnMarginBottom$finapplet_release, reason: from getter */
    public final int getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: getVConsoleWebView, reason: from getter */
    public final FinWebView getC() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        ViewParent viewParentA;
        Intrinsics.checkParameterIsNotNull(ev, "ev");
        if (this.l.isComponent() && ev.getAction() == 0 && (viewParentA = m1.a(this)) != null) {
            viewParentA.requestDisallowInterceptTouchEvent(true);
        }
        return this.j.shouldInterceptTouchEvent(ev);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        this.j.processTouchEvent(event);
        return false;
    }

    public final void setVConsoleBtnMarginBottom$finapplet_release(int i) {
        this.d = i;
    }

    public final void setVConsoleWebView(FinWebView finWebView) {
        this.c = finWebView;
    }

    private final void c() {
        if (this.i) {
            this.i = false;
            removeOnLayoutChangeListener(this.k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d() {
        if (!this.h) {
            return true;
        }
        int height = getHeight();
        if (height == 0) {
            return false;
        }
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int height2 = ((height - this.f) - this.b.getHeight()) + this.e;
        if (layoutParams2.bottomMargin > height2) {
            layoutParams2.bottomMargin = RangesKt.coerceAtLeast(height2, this.d);
            this.b.setLayoutParams(layoutParams2);
        }
        int bottom = this.b.getBottom();
        int i = this.g;
        if (bottom > height2 - i) {
            layoutParams2.bottomMargin = RangesKt.coerceAtLeast(i - this.e, this.d);
            this.b.setLayoutParams(layoutParams2);
        }
        FinWebView finWebView = this.c;
        if (finWebView == null || finWebView.getVisibility() != 0) {
            this.b.setVisibility(0);
        }
        this.h = false;
        c();
        return true;
    }

    public final FinWebView a() {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        a aVar = new a(context, this.l.getFinAppConfig(), this.l.getC());
        aVar.setVisibility(8);
        aVar.mo229getWebView().setBackgroundColor(0);
        this.c = aVar;
        aVar.setWebViewClient(new j(this.l, null));
        addView(this.c, 0, new FrameLayout.LayoutParams(-1, -1));
        m1.c(this.c);
        FinWebView finWebView = this.c;
        if (finWebView == null) {
            Intrinsics.throwNpe();
        }
        return finWebView;
    }

    public final void b() {
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = 8388693;
        layoutParams2.bottomMargin = RangesKt.coerceAtLeast(this.g - this.e, this.d);
        this.b.setLayoutParams(layoutParams2);
    }

    public final void a(int i, int i2, boolean z) {
        this.f = i;
        this.g = i2;
        if (z) {
            this.h = true;
            if (d() || this.i) {
                return;
            }
            this.i = true;
            addOnLayoutChangeListener(this.k);
        }
    }
}
