package com.finogeeks.lib.applet.page.n.coverview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.CoverParams;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.l, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ScrollCoverView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u00012B)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fB\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\rJ\u0018\u0010+\u001a\u00020,2\u000e\u0010-\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0\u0002H\u0016J\u0010\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020#H\u0002J\u0012\u00100\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010#H\u0017J\u0010\u00101\u001a\u00020,2\u0006\u0010\b\u001a\u00020\tH\u0016R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0016\u001a\u00020\u00078VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\u00020\tX\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010%\u001a\f\u0012\u0006\b\u0001\u0012\u00020&\u0018\u00010\u0002X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u00063"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/ScrollCoverView;", "Landroid/widget/ScrollView;", "Lcom/finogeeks/lib/applet/page/components/coverview/ICover;", "Lcom/finogeeks/lib/applet/page/components/coverview/CoverScrollViewAdapter;", f.X, "Landroid/content/Context;", "parent", "Landroid/widget/FrameLayout;", "coverParams", "Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "callback", "Lcom/finogeeks/lib/applet/page/components/coverview/ScrollCoverView$Callback;", "(Landroid/content/Context;Landroid/widget/FrameLayout;Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;Lcom/finogeeks/lib/applet/page/components/coverview/ScrollCoverView$Callback;)V", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/page/components/coverview/ScrollCoverView$Callback;)V", "getCallback", "()Lcom/finogeeks/lib/applet/page/components/coverview/ScrollCoverView$Callback;", "childTouchDownEvent", "", "getChildTouchDownEvent", "()Z", "setChildTouchDownEvent", "(Z)V", "contentView", "getContentView", "()Landroid/widget/FrameLayout;", "contentView$delegate", "Lkotlin/Lazy;", "coverAdapter", "getCoverAdapter", "()Lcom/finogeeks/lib/applet/page/components/coverview/CoverScrollViewAdapter;", "getCoverParams", "()Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "setCoverParams", "(Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;)V", "downEvent", "Landroid/view/MotionEvent;", "isTapped", "parentCover", "Lcom/finogeeks/lib/applet/page/components/coverview/CoverAdapter;", "getParentCover", "()Lcom/finogeeks/lib/applet/page/components/coverview/ICover;", "setParentCover", "(Lcom/finogeeks/lib/applet/page/components/coverview/ICover;)V", "addChild", "", "cover", "checkCallTouchStartEvent", "event", "onTouchEvent", "update", "Callback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ScrollCoverView extends ScrollView implements ICover<d> {
    static final /* synthetic */ KProperty[] j = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ScrollCoverView.class), "contentView", "getContentView()Landroid/widget/FrameLayout;"))};
    private final d b;
    private final Lazy c;
    public CoverParams d;
    private ICover<? extends CoverAdapter> e;
    private boolean f;
    private boolean g;
    private MotionEvent h;
    private final a i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.l$a */
    /* JADX INFO: compiled from: ScrollCoverView.kt */
    public interface a extends ICover.a {
        void e(ICover<? extends CoverAdapter> iCover, MotionEvent motionEvent);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.l$b */
    /* JADX INFO: compiled from: ScrollCoverView.kt */
    static final class b extends Lambda implements Function0<FrameLayout> {
        final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context) {
            super(0);
            this.b = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return new FrameLayout(this.b);
        }
    }

    private ScrollCoverView(Context context, a aVar) {
        super(context);
        this.i = aVar;
        this.b = new d(context, this, this);
        this.c = LazyKt.lazy(new b(context));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    public void a(ICover<? extends CoverAdapter> cover) {
        Intrinsics.checkParameterIsNotNull(cover, "cover");
        if (cover instanceof View) {
            cover.getCoverParams().setInScrollCoverView(true);
            getContentView().addView((View) cover, -2, -2);
        }
    }

    /* JADX INFO: renamed from: getChildTouchDownEvent, reason: from getter */
    public boolean getF() {
        return this.f;
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    public FrameLayout getContentView() {
        Lazy lazy = this.c;
        KProperty kProperty = j[0];
        return (FrameLayout) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    public CoverParams getCoverParams() {
        CoverParams coverParams = this.d;
        if (coverParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverParams");
        }
        return coverParams;
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    public ICover<? extends CoverAdapter> getParentCover() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (getI() == null) {
            return super.onTouchEvent(event);
        }
        Integer numValueOf = event != null ? Integer.valueOf(event.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            getI().d(this, event);
            this.g = true;
            this.h = MotionEvent.obtain(event);
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            a(event);
            getI().c(this, event);
            getI().e(this, event);
            if (this.h == null) {
                this.g = false;
            } else {
                float x = event.getX();
                MotionEvent motionEvent = this.h;
                if (motionEvent == null) {
                    Intrinsics.throwNpe();
                }
                float fAbs = Math.abs(x - motionEvent.getX());
                float f = 10;
                if (fAbs <= f) {
                    float y = event.getY();
                    MotionEvent motionEvent2 = this.h;
                    if (motionEvent2 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (Math.abs(y - motionEvent2.getY()) > f) {
                        this.g = false;
                    }
                } else {
                    this.g = false;
                }
            }
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            a(event);
            getI().b(this, event);
            if (this.g && this.h != null) {
                a i = getI();
                MotionEvent motionEvent3 = this.h;
                if (motionEvent3 == null) {
                    Intrinsics.throwNpe();
                }
                i.f(this, motionEvent3);
            }
            this.g = false;
            this.h = null;
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            a(event);
            getI().a(this, event);
            this.g = false;
            this.h = null;
        }
        return super.onTouchEvent(event);
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    public void setChildTouchDownEvent(boolean z) {
        this.f = z;
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    public void setCoverParams(CoverParams coverParams) {
        Intrinsics.checkParameterIsNotNull(coverParams, "<set-?>");
        this.d = coverParams;
    }

    public void setParentCover(ICover<? extends CoverAdapter> iCover) {
        this.e = iCover;
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    /* JADX INFO: renamed from: getCallback, reason: from getter */
    public a getI() {
        return this.i;
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    /* JADX INFO: renamed from: getCoverAdapter, reason: from getter */
    public d getB() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    public void a(CoverParams coverParams) {
        Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
        getB().b(coverParams);
        Float scrollTop = coverParams.getScrollTop();
        if (scrollTop != null) {
            scrollTo(0, m.a(this, scrollTop.floatValue()));
        }
    }

    private final void a(MotionEvent motionEvent) {
        if (this.h == null && getF()) {
            a i = getI();
            if (i != null) {
                i.d(this, motionEvent);
            }
            setChildTouchDownEvent(false);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ScrollCoverView(Context context, FrameLayout parent, CoverParams coverParams, a aVar) {
        this(context, aVar);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
        if (parent instanceof ICover) {
            setParentCover((ICover) parent);
        }
        addView(getContentView(), -1, -1);
        getB().a(parent, coverParams);
    }
}
