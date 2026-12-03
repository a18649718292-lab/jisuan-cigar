package com.finogeeks.lib.applet.p009page.view.refreshlayout;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.refreshlayout.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: DefaultRefreshHeader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u0002:\u0001/B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b \u0010\u001eJ/\u0010%\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0018H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0015J\u000f\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010\u0010R\u0016\u0010)\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/refreshlayout/DefaultRefreshHeader;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/page/view/refreshlayout/IRefreshHeader;", "Landroid/content/Context;", f.X, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/widget/TextView;", "getTextView", "()Landroid/widget/TextView;", "", "failingRetention", "()J", "Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinChrysanthemumView;", "getChrysanthemumView", "()Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinChrysanthemumView;", "maxOffsetHeight", "()I", "Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinRefreshLayout;", "refreshLayout", "", "isSuccess", "", "onComplete", "(Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinRefreshLayout;Z)V", "onPrepare", "(Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinRefreshLayout;)V", "onRefresh", "onReset", "distance", "", "percent", "refreshing", "onScroll", "(Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinRefreshLayout;IFZ)V", "refreshHeight", "succeedRetention", "attain", "Z", "chrysanthemumView", "Lcom/finogeeks/lib/applet/page/view/refreshlayout/FinChrysanthemumView;", "tvTitle", "Landroid/widget/TextView;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class DefaultRefreshHeader extends FrameLayout implements d {
    private final c b;
    private final TextView c;
    private boolean d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.refreshlayout.a$a */
    /* JADX INFO: compiled from: DefaultRefreshHeader.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultRefreshHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        setBackgroundColor(ContextCompat.getColor(context, R.color.white));
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, -2, -2);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = m.a((View) this, 32);
        layoutParams2.bottomMargin = m.a((View) this, 40);
        frameLayout.addView(relativeLayout, layoutParams2);
        c cVar = new c(context);
        this.b = cVar;
        cVar.setId(com.finogeeks.lib.applet.R.id.refresh_header_chrysanthemum_view);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(m.a((View) this, 20), m.a((View) this, 20));
        layoutParams3.addRule(15);
        relativeLayout.addView(cVar, layoutParams3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(m.b(this, 36));
        textView.setText(com.finogeeks.lib.applet.R.string.fin_applet_pull_down_pulling_tip);
        textView.setTextColor(ContextCompat.getColor(context, com.finogeeks.lib.applet.R.color.color_888888));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15);
        layoutParams4.addRule(17, cVar.getId());
        layoutParams4.leftMargin = m.a((View) this, 7);
        relativeLayout.addView(textView, layoutParams4);
    }

    @Override // com.finogeeks.lib.applet.p009page.view.refreshlayout.d
    public long a() {
        return 0L;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.refreshlayout.d
    public void a(FinRefreshLayout refreshLayout) {
        Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
        FLog.d$default("DefaultHeader", "onRefresh", null, 4, null);
        this.b.a();
        this.c.setText(com.finogeeks.lib.applet.R.string.fin_applet_loading);
    }

    @Override // com.finogeeks.lib.applet.p009page.view.refreshlayout.d
    public long b() {
        return 0L;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.refreshlayout.d
    public void b(FinRefreshLayout refreshLayout) {
        Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
        FLog.d$default("DefaultHeader", "onReset", null, 4, null);
        this.c.setText(com.finogeeks.lib.applet.R.string.fin_applet_pull_down_pulling_tip);
    }

    @Override // com.finogeeks.lib.applet.p009page.view.refreshlayout.d
    public int c() {
        return getHeight();
    }

    @Override // com.finogeeks.lib.applet.p009page.view.refreshlayout.d
    public int d() {
        return getHeight() * 4;
    }

    /* JADX INFO: renamed from: getChrysanthemumView, reason: from getter */
    public final c getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: getTextView, reason: from getter */
    public final TextView getC() {
        return this.c;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.refreshlayout.d
    public void c(FinRefreshLayout refreshLayout) {
        Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
        FLog.d$default("DefaultHeader", "onPrepare", null, 4, null);
        this.c.setText(com.finogeeks.lib.applet.R.string.fin_applet_pull_down_pulling_tip);
    }

    @Override // com.finogeeks.lib.applet.p009page.view.refreshlayout.d
    public void a(FinRefreshLayout refreshLayout, boolean z) {
        Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
        FLog.d$default("DefaultHeader", "onComplete", null, 4, null);
        this.b.b();
    }

    @Override // com.finogeeks.lib.applet.p009page.view.refreshlayout.d
    public void a(FinRefreshLayout refreshLayout, int i, float f, boolean z) {
        Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
        FLog.d$default("DefaultHeader", "onScroll " + i + ' ' + f + ' ' + z + ' ' + this.d, null, 4, null);
        if (z) {
            return;
        }
        float f2 = 1;
        if (f >= f2 && !this.d) {
            this.d = true;
            this.c.setText(com.finogeeks.lib.applet.R.string.fin_applet_pull_down_will_refresh_tip);
        } else {
            if (f >= f2 || !this.d) {
                return;
            }
            this.d = false;
            this.c.setText(com.finogeeks.lib.applet.R.string.fin_applet_pull_down_pulling_tip);
        }
    }

    public /* synthetic */ DefaultRefreshHeader(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
