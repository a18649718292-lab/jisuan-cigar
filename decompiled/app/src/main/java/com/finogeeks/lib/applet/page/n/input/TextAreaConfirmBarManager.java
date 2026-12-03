package com.finogeeks.lib.applet.page.n.input;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.h, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TextAreaConfirmBarManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001d\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001e¨\u0006 "}, d2 = {"Lcom/finogeeks/lib/applet/page/components/input/TextAreaConfirmBarManager;", "Lcom/finogeeks/lib/applet/page/components/input/ITextAreaConfirmBarManager;", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "Landroid/widget/FrameLayout;", "textAreaConfirmBarLayout", "<init>", "(Lcom/finogeeks/lib/applet/page/PageCore;Landroid/widget/FrameLayout;)V", "Lcom/finogeeks/lib/applet/page/components/input/TextAreaConfirmBar;", "getConfirmBar", "()Lcom/finogeeks/lib/applet/page/components/input/TextAreaConfirmBar;", "", "getConfirmBarHeight", "()I", "getConfirmBarSetHeight", "", "onKeyboardHide", "()V", "height", "onKeyboardShow", "(I)V", "Landroid/content/Context;", "context$delegate", "Lkotlin/Lazy;", "getContext", "()Landroid/content/Context;", f.X, "textAreaConfirmBar$delegate", "getTextAreaConfirmBar", "textAreaConfirmBar", "Landroid/widget/FrameLayout;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class TextAreaConfirmBarManager implements com.finogeeks.lib.applet.page.n.input.b {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TextAreaConfirmBarManager.class), f.X, "getContext()Landroid/content/Context;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TextAreaConfirmBarManager.class), "textAreaConfirmBar", "getTextAreaConfirmBar()Lcom/finogeeks/lib/applet/page/components/input/TextAreaConfirmBar;"))};
    private final Lazy a;
    private final Lazy b;
    private final FrameLayout c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.h$a */
    /* JADX INFO: compiled from: TextAreaConfirmBarManager.kt */
    public static final class a implements TextAreaConfirmBar.b {
        final /* synthetic */ PageCore a;

        a(PageCore pageCore) {
            this.a = pageCore;
        }

        @Override // com.finogeeks.lib.applet.page.n.input.TextAreaConfirmBar.b
        public void a() {
            this.a.t();
        }

        @Override // com.finogeeks.lib.applet.page.n.input.TextAreaConfirmBar.b
        public int b() {
            Page g0 = this.a.getG0();
            int realTabBarHeight = g0 instanceof com.finogeeks.lib.applet.page.b ? ((com.finogeeks.lib.applet.page.b) g0).getRealTabBarHeight() : 0;
            if (realTabBarHeight <= 0 || g0.x.isTopTabBar()) {
                return 0;
            }
            return realTabBarHeight;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.h$b */
    /* JADX INFO: compiled from: TextAreaConfirmBarManager.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.h$c */
    /* JADX INFO: compiled from: TextAreaConfirmBarManager.kt */
    static final class c extends Lambda implements Function0<Context> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Context invoke() {
            return TextAreaConfirmBarManager.this.c.getContext();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.h$d */
    /* JADX INFO: compiled from: TextAreaConfirmBarManager.kt */
    static final class d extends Lambda implements Function0<TextAreaConfirmBar> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TextAreaConfirmBar invoke() {
            return new TextAreaConfirmBar(TextAreaConfirmBarManager.this.e(), null, 2, null);
        }
    }

    static {
        new b(null);
    }

    public TextAreaConfirmBarManager(PageCore pageCore, FrameLayout textAreaConfirmBarLayout) {
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(textAreaConfirmBarLayout, "textAreaConfirmBarLayout");
        this.c = textAreaConfirmBarLayout;
        this.a = LazyKt.lazy(new c());
        this.b = LazyKt.lazy(new d());
        f().setCallback(new a(pageCore));
        View viewF = f();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        textAreaConfirmBarLayout.addView(viewF, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context e() {
        Lazy lazy = this.a;
        KProperty kProperty = d[0];
        return (Context) lazy.getValue();
    }

    private final TextAreaConfirmBar f() {
        Lazy lazy = this.b;
        KProperty kProperty = d[1];
        return (TextAreaConfirmBar) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.page.n.input.b
    public int c() {
        if (this.c.getVisibility() == 0) {
            return f().getHeight();
        }
        return 0;
    }

    @Override // com.finogeeks.lib.applet.page.n.input.b
    public int d() {
        int iC = c();
        return iC > 0 ? iC : m.a(e(), 49);
    }

    @Override // com.finogeeks.lib.applet.page.n.input.b
    public void a(int i) {
        this.c.setVisibility(0);
        f().b(i);
    }

    @Override // com.finogeeks.lib.applet.page.n.input.b
    public void b() {
        this.c.setVisibility(8);
        f().a();
    }

    @Override // com.finogeeks.lib.applet.page.n.input.b
    public TextAreaConfirmBar a() {
        return f();
    }
}
