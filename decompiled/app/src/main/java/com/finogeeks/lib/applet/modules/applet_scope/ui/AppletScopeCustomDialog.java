package com.finogeeks.lib.applet.modules.applet_scope.ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.externallib.makeramen.roundedimageview.RoundedImageView;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.WindowKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoaderKt;
import com.finogeeks.lib.applet.widget.OrientationListenLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppletScopeCustomDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0014J\b\u0010\u0013\u001a\u00020\u000eH\u0014J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/ui/AppletScopeCustomDialog;", "Landroid/app/Dialog;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "customView", "Landroid/view/View;", "(Lcom/finogeeks/lib/applet/main/host/Host;Landroid/view/View;)V", "lifecycleObserver", "com/finogeeks/lib/applet/modules/applet_scope/ui/AppletScopeCustomDialog$lifecycleObserver$2$1", "getLifecycleObserver", "()Lcom/finogeeks/lib/applet/modules/applet_scope/ui/AppletScopeCustomDialog$lifecycleObserver$2$1;", "lifecycleObserver$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onOrientationChanged", "onStart", "onStop", "onWindowFocusChanged", "hasFocus", "", "setAppType", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletScopeCustomDialog extends Dialog {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppletScopeCustomDialog.class), "lifecycleObserver", "getLifecycleObserver()Lcom/finogeeks/lib/applet/modules/applet_scope/ui/AppletScopeCustomDialog$lifecycleObserver$2$1;"))};
    private final View customView;
    private final Host host;

    /* JADX INFO: renamed from: lifecycleObserver$delegate, reason: from kotlin metadata */
    private final Lazy lifecycleObserver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletScopeCustomDialog(Host host, View customView) {
        super(host.getL(), R.style.FinCommonDialogTheme);
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(customView, "customView");
        this.host = host;
        this.customView = customView;
        this.lifecycleObserver = LazyKt.lazy(new Function0<AppletScopeCustomDialog$lifecycleObserver$2.AnonymousClass1>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeCustomDialog$lifecycleObserver$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v0, types: [com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeCustomDialog$lifecycleObserver$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                return new LifecycleObserverAdapter() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeCustomDialog$lifecycleObserver$2.1
                    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
                    public void onDestroy() {
                        AppletScopeCustomDialog$lifecycleObserver$2.this.this$0.dismiss();
                    }
                };
            }
        });
    }

    private final AppletScopeCustomDialog$lifecycleObserver$2.AnonymousClass1 getLifecycleObserver() {
        Lazy lazy = this.lifecycleObserver;
        KProperty kProperty = $$delegatedProperties[0];
        return (AppletScopeCustomDialog$lifecycleObserver$2.AnonymousClass1) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOrientationChanged() {
        Window window = getWindow();
        if (window != null) {
            WindowKt.updateStatusBar$default(window, this.host.getL(), this.host.getFinAppConfig().getUiConfig(), null, -1, false, false, 32, null);
        }
    }

    private final void setAppType() {
        if (Intrinsics.areEqual(this.host.getC().getAppType(), "release")) {
            TextView finTvAppType = (TextView) findViewById(R.id.finTvAppType);
            Intrinsics.checkExpressionValueIsNotNull(finTvAppType, "finTvAppType");
            finTvAppType.setVisibility(8);
            TextView finTvAppType2 = (TextView) findViewById(R.id.finTvAppType);
            Intrinsics.checkExpressionValueIsNotNull(finTvAppType2, "finTvAppType");
            finTvAppType2.setText("");
            return;
        }
        String appTypeText = this.host.getC().getAppTypeText(getContext());
        if (appTypeText == null || StringsKt.isBlank(appTypeText)) {
            TextView finTvAppType3 = (TextView) findViewById(R.id.finTvAppType);
            Intrinsics.checkExpressionValueIsNotNull(finTvAppType3, "finTvAppType");
            finTvAppType3.setVisibility(8);
            TextView finTvAppType4 = (TextView) findViewById(R.id.finTvAppType);
            Intrinsics.checkExpressionValueIsNotNull(finTvAppType4, "finTvAppType");
            finTvAppType4.setText("");
            return;
        }
        TextView finTvAppType5 = (TextView) findViewById(R.id.finTvAppType);
        Intrinsics.checkExpressionValueIsNotNull(finTvAppType5, "finTvAppType");
        finTvAppType5.setVisibility(0);
        TextView finTvAppType6 = (TextView) findViewById(R.id.finTvAppType);
        Intrinsics.checkExpressionValueIsNotNull(finTvAppType6, "finTvAppType");
        finTvAppType6.setText(appTypeText);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.fin_applet_applet_scope_custom_dialog);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        ((OrientationListenLayout) findViewById(R.id.root)).setOnOrientationChangedListener(new OrientationListenLayout.a() { // from class: com.finogeeks.lib.applet.modules.applet_scope.ui.AppletScopeCustomDialog.onCreate.1
            @Override // com.finogeeks.lib.applet.widget.OrientationListenLayout.a
            public void onOrientationChanged(int orientation) {
                AppletScopeCustomDialog.this.onOrientationChanged();
            }
        });
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        RoundedImageView finIvAvatar = (RoundedImageView) findViewById(R.id.finIvAvatar);
        Intrinsics.checkExpressionValueIsNotNull(finIvAvatar, "finIvAvatar");
        ImageLoaderKt.loadImage(context, finIvAvatar, this.host.getC().getAppAvatar());
        String strG = u.g(this.host.getC().getAppTitle());
        if (strG.length() == 0) {
            TextView finTvTitle = (TextView) findViewById(R.id.finTvTitle);
            Intrinsics.checkExpressionValueIsNotNull(finTvTitle, "finTvTitle");
            finTvTitle.setText(u.a("小程序", null, 1, null));
        } else {
            TextView finTvTitle2 = (TextView) findViewById(R.id.finTvTitle);
            Intrinsics.checkExpressionValueIsNotNull(finTvTitle2, "finTvTitle");
            finTvTitle2.setText(strG);
        }
        setAppType();
        this.customView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        ((LinearLayout) findViewById(R.id.llContentRoot)).addView(this.customView);
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        this.host.getLifecycleRegistry().addObserver(getLifecycleObserver());
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
        }
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        this.host.getLifecycleRegistry().removeObserver(getLifecycleObserver());
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        if (hasFocus) {
            onOrientationChanged();
        }
    }
}
