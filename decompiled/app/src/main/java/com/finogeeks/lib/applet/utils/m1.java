package com.finogeeks.lib.applet.utils;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\n\u0010\b\u001a\u00020\t*\u00020\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"MAX_HOST_LAYOUT_DEPTH", "", "findScrollViewParent", "Landroid/view/ViewParent;", "view", "Landroid/view/View;", "requestHostLayout", "", "isLTR", "", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class m1 {

    /* JADX INFO: compiled from: ViewUtils.kt */
    static final class a implements Runnable {
        final /* synthetic */ View b;

        a(View view) {
            this.b = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.b.isAttachedToWindow()) {
                View view = this.b;
                for (int i = 0; view != null && i < 40; i++) {
                    if (!view.isInLayout()) {
                        view.requestLayout();
                    }
                    Object parent = view.getParent();
                    if (!(parent instanceof View)) {
                        parent = null;
                    }
                    view = (View) parent;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ViewParent a(View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        ViewParent parent = view.getParent();
        if (parent != 0) {
            return ((parent instanceof ScrollView) || (parent instanceof HorizontalScrollView) || (parent instanceof ViewPager) || (parent instanceof AbsListView) || (parent instanceof RecyclerView) || (parent instanceof NestedScrollView) || !(parent instanceof View)) ? parent : a((View) parent);
        }
        return null;
    }

    public static final boolean b(View isLTR) {
        Intrinsics.checkParameterIsNotNull(isLTR, "$this$isLTR");
        Context context = isLTR.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "this.context");
        Resources resources = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "this.context.resources");
        Configuration configuration = resources.getConfiguration();
        Intrinsics.checkExpressionValueIsNotNull(configuration, "this.context.resources.configuration");
        return configuration.getLayoutDirection() == 0;
    }

    public static final void c(View view) {
        if (view == null || !view.isAttachedToWindow() || view.isInLayout()) {
            return;
        }
        view.post(new a(view));
    }
}
