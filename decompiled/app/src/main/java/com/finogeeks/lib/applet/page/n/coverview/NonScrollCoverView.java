package com.finogeeks.lib.applet.page.n.coverview;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.CoverParams;
import com.finogeeks.lib.applet.p009page.view.webview.h;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.coverview.CoverAdapter;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.k, reason: from Kotlin metadata */
/* JADX INFO: compiled from: NonScrollCoverView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u0001<B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u0019\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u00042\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010$\u001a\u00020\u00038VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\"\u0010\u0014\u001a\u00020\u00138\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0014\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u001fR\"\u0010)\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010*R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R,\u00107\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010\u0011¨\u0006="}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/NonScrollCoverView;", "Lcom/finogeeks/lib/applet/page/components/coverview/CoverAdapter;", "T", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/page/components/coverview/ICover;", "Landroid/content/Context;", f.X, "<init>", "(Landroid/content/Context;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "cover", "", "addChild", "(Lcom/finogeeks/lib/applet/page/components/coverview/ICover;)V", "parent", "Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "coverParams", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "constructor", "(Landroid/widget/FrameLayout;Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;Lcom/finogeeks/lib/applet/page/PageCore;)V", "findScrollParentCover", "(Lcom/finogeeks/lib/applet/page/components/coverview/ICover;)Lcom/finogeeks/lib/applet/page/components/coverview/ICover;", "interceptTouchEvent", "requestPageWebViewInterceptTouchEvent", "(ZLandroid/view/MotionEvent;)V", "update", "(Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;)V", "contentView$delegate", "Lkotlin/Lazy;", "getContentView", "()Landroid/widget/FrameLayout;", "contentView", "Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "getCoverParams", "()Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "setCoverParams", "childTouchDownEvent", "Z", "getChildTouchDownEvent", "()Z", "setChildTouchDownEvent", "(Z)V", "downEvent", "Landroid/view/MotionEvent;", "isTapped", "Lcom/finogeeks/lib/applet/page/PageCore;", "getPageCore", "()Lcom/finogeeks/lib/applet/page/PageCore;", "setPageCore", "(Lcom/finogeeks/lib/applet/page/PageCore;)V", "parentCover", "Lcom/finogeeks/lib/applet/page/components/coverview/ICover;", "getParentCover", "()Lcom/finogeeks/lib/applet/page/components/coverview/ICover;", "setParentCover", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class NonScrollCoverView<T extends CoverAdapter> extends FrameLayout implements ICover<T> {
    static final /* synthetic */ KProperty[] i = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NonScrollCoverView.class), "contentView", "getContentView()Landroid/widget/FrameLayout;"))};
    private final Lazy b;
    public CoverParams c;
    private ICover<? extends CoverAdapter> d;
    private boolean e;
    private PageCore f;
    private boolean g;
    private MotionEvent h;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.k$a */
    /* JADX INFO: compiled from: NonScrollCoverView.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.k$b */
    /* JADX INFO: compiled from: NonScrollCoverView.kt */
    static final class b extends Lambda implements Function0<NonScrollCoverView<T>> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final NonScrollCoverView<T> invoke() {
            return NonScrollCoverView.this;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NonScrollCoverView(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.b = LazyKt.lazy(new b());
    }

    private final ICover<? extends CoverAdapter> b(ICover<? extends CoverAdapter> iCover) {
        ICover<? extends CoverAdapter> parentCover = iCover.getParentCover();
        if (parentCover != null) {
            return parentCover instanceof ScrollCoverView ? parentCover : b(parentCover);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(FrameLayout parent, CoverParams coverParams, PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
        this.f = pageCore;
        if (parent instanceof ICover) {
            setParentCover((ICover) parent);
        }
        getB().a(parent, coverParams);
    }

    public void a(ICover<? extends CoverAdapter> cover) {
        Intrinsics.checkParameterIsNotNull(cover, "cover");
    }

    /* JADX INFO: renamed from: getChildTouchDownEvent, reason: from getter */
    public boolean getE() {
        return this.e;
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    public FrameLayout getContentView() {
        Lazy lazy = this.b;
        KProperty kProperty = i[0];
        return (FrameLayout) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    public CoverParams getCoverParams() {
        CoverParams coverParams = this.c;
        if (coverParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverParams");
        }
        return coverParams;
    }

    /* JADX INFO: renamed from: getPageCore, reason: from getter */
    public final PageCore getF() {
        return this.f;
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    public ICover<? extends CoverAdapter> getParentCover() {
        return this.d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        ICover.a i2;
        ICover.a i3;
        ICover.a i4;
        ICover.a i5;
        if (getI() == null) {
            return super.onTouchEvent(event);
        }
        ICover<? extends CoverAdapter> iCoverB = b(this);
        Integer numValueOf = event != null ? Integer.valueOf(event.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            if (!Intrinsics.areEqual((Object) getCoverParams().getInScrollCoverView(), (Object) true)) {
                ICover.a i6 = getI();
                if (i6 != null) {
                    i6.d(this, event);
                }
            } else if (iCoverB != null) {
                iCoverB.setChildTouchDownEvent(true);
            }
            a(false, null);
            this.g = true;
            this.h = MotionEvent.obtain(event);
        } else {
            if (numValueOf != null && numValueOf.intValue() == 2) {
                if ((!Intrinsics.areEqual((Object) getCoverParams().getInScrollCoverView(), (Object) true)) && (i5 = getI()) != null) {
                    i5.c(this, event);
                }
                if (this.h == null) {
                    this.g = false;
                    a(true, event);
                    return false;
                }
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
                    if (Math.abs(y - motionEvent2.getY()) <= f) {
                        a(false, null);
                        return true;
                    }
                }
                this.g = false;
                a(true, event);
                return false;
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                if ((!Intrinsics.areEqual((Object) getCoverParams().getInScrollCoverView(), (Object) true)) && (i4 = getI()) != null) {
                    i4.b(this, event);
                }
                if (this.g && this.h != null && (i3 = getI()) != null) {
                    MotionEvent motionEvent3 = this.h;
                    if (motionEvent3 == null) {
                        Intrinsics.throwNpe();
                    }
                    i3.f(this, motionEvent3);
                }
                a(false, null);
            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                if ((!Intrinsics.areEqual((Object) getCoverParams().getInScrollCoverView(), (Object) true)) && (i2 = getI()) != null) {
                    i2.a(this, event);
                }
                this.g = false;
            }
        }
        return true;
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    public void setChildTouchDownEvent(boolean z) {
        this.e = z;
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    public void setCoverParams(CoverParams coverParams) {
        Intrinsics.checkParameterIsNotNull(coverParams, "<set-?>");
        this.c = coverParams;
    }

    public final void setPageCore(PageCore pageCore) {
        this.f = pageCore;
    }

    public void setParentCover(ICover<? extends CoverAdapter> iCover) {
        this.d = iCover;
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    public void a(CoverParams coverParams) {
        Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
        getB().b(coverParams);
    }

    private final void a(boolean z, MotionEvent motionEvent) {
        PageCore pageCore;
        h pageWebView;
        if (Intrinsics.areEqual((Object) getCoverParams().getInScrollCoverView(), (Object) true) || (pageCore = this.f) == null || (pageWebView = pageCore.getPageWebView()) == null) {
            return;
        }
        pageWebView.a(z, motionEvent);
    }
}
