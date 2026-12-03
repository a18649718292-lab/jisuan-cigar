package com.finogeeks.lib.applet.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.modules.ext.WindowKt;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.widget.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: LoadingDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\r\u001a\u00020\nH\u0002J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00002\b\b\u0001\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/widget/LoadingDialog;", "Landroid/app/Dialog;", f.X, "Landroid/content/Context;", "appConfig", "Lcom/finogeeks/lib/applet/config/AppConfig;", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/config/AppConfig;)V", "text", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onOrientationChanged", "onWindowFocusChanged", "hasFocus", "", "setText", "resId", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class LoadingDialog extends Dialog {
    private String b;
    private final AppConfig c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.widget.d$a */
    /* JADX INFO: compiled from: LoadingDialog.kt */
    public static final class a implements OrientationListenLayout.a {
        a() {
        }

        @Override // com.finogeeks.lib.applet.widget.OrientationListenLayout.a
        public void onOrientationChanged(int i) {
            LoadingDialog.this.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingDialog(Context context, AppConfig appConfig) {
        super(context, R.style.FinAppletTheme_ModalDialog);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.c = appConfig;
        String string = context.getString(R.string.fin_applet_loading);
        Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.string.fin_applet_loading)");
        this.b = string;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        ToastView toastView = new ToastView(getContext(), this.c);
        toastView.showLoading(this.b, false);
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        OrientationListenLayout orientationListenLayout = new OrientationListenLayout(context);
        orientationListenLayout.setOnOrientationChangedListener(new a());
        orientationListenLayout.addView(toastView);
        setContentView(orientationListenLayout);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        if (hasFocus) {
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        Window window = getWindow();
        if (window != null) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            WindowKt.updateStatusBar$default(window, context, com.finogeeks.lib.applet.main.b.b(), null, -1, false, false, 48, null);
        }
    }

    public final LoadingDialog a(int i) {
        String string = getContext().getString(i);
        Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(resId)");
        this.b = string;
        return this;
    }
}
