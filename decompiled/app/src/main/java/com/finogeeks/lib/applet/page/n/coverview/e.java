package com.finogeeks.lib.applet.page.n.coverview;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.CoverParams;
import com.finogeeks.lib.applet.page.PageCore;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoverView.kt */
/* JADX INFO: loaded from: classes.dex */
public final class e extends NonScrollCoverView<CoverViewAdapter> {
    private final CoverViewAdapter j;
    private final ICover.a k;

    private e(Context context, ICover.a aVar) {
        super(context);
        this.k = aVar;
        this.j = new CoverViewAdapter(context, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.finogeeks.lib.applet.page.n.coverview.NonScrollCoverView, com.finogeeks.lib.applet.page.n.coverview.ICover
    public void a(ICover<? extends CoverAdapter> cover) {
        Intrinsics.checkParameterIsNotNull(cover, "cover");
        if (cover instanceof View) {
            cover.getCoverParams().setInScrollCoverView(getCoverParams().getInScrollCoverView());
            addView((View) cover, -2, -2);
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    /* JADX INFO: renamed from: getCallback */
    public ICover.a getI() {
        return this.k;
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    /* JADX INFO: renamed from: getCoverAdapter */
    public CoverViewAdapter getB() {
        return this.j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(Context context, FrameLayout parent, CoverParams coverParams, PageCore pageCore, ICover.a aVar) {
        this(context, aVar);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
        a(parent, coverParams, pageCore);
    }
}
