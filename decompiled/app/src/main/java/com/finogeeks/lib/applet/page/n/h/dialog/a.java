package com.finogeeks.lib.applet.page.n.h.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Window;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.main.b;
import com.finogeeks.lib.applet.modules.ext.WindowKt;
import com.finogeeks.lib.applet.widget.OrientationListenLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BasePickerDialog.kt */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends Dialog implements OrientationListenLayout.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context, R.style.FinCommonDialogTheme);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    private final void c() {
        setContentView(a());
    }

    public abstract int a();

    protected final void a(OrientationListenLayout rootView, CharSequence charSequence) {
        Intrinsics.checkParameterIsNotNull(rootView, "rootView");
        rootView.setWindowAccessibilityAnnouncement(charSequence);
    }

    public abstract void b();

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c();
        b();
    }

    @Override // com.finogeeks.lib.applet.widget.OrientationListenLayout.a
    public void onOrientationChanged(int i) {
        Window window = getWindow();
        if (window != null) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            WindowKt.updateStatusBar$default(window, context, b.b(), null, -1, false, false, 32, null);
        }
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
        }
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Resources resources = context.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            onOrientationChanged(resources.getConfiguration().orientation);
        }
    }
}
