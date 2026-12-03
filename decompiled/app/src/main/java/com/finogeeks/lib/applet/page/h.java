package com.finogeeks.lib.applet.page;

import android.animation.LayoutTransition;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageContainer.kt */
/* JADX INFO: loaded from: classes.dex */
public final class h extends FrameLayout {
    /* JADX WARN: Multi-variable type inference failed */
    public h(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    public /* synthetic */ h(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final void setLayoutTransitionCompatibility(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT == 22 && Intrinsics.areEqual(Build.BRAND, "GiONEE") && Intrinsics.areEqual(Build.PRODUCT, "GN9008")) {
            return;
        }
        super.setLayoutTransition(layoutTransition);
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        setLayoutTransitionCompatibility(layoutTransition);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }
}
