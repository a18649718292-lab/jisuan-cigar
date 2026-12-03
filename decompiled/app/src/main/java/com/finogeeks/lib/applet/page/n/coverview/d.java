package com.finogeeks.lib.applet.page.n.coverview;

import android.content.Context;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.CoverParams;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoverScrollViewAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
public final class d extends CoverAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, ICover<d> iCover, FrameLayout coverView) {
        super(context, iCover, coverView);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(iCover, "iCover");
        Intrinsics.checkParameterIsNotNull(coverView, "coverView");
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.CoverAdapter
    public void a(FrameLayout contentView) {
        Intrinsics.checkParameterIsNotNull(contentView, "contentView");
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.CoverAdapter
    public void a(CoverParams coverParams) {
        Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
    }
}
