package com.finogeeks.lib.applet.modules.permission;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.b;
import com.finogeeks.lib.applet.modules.base.BaseActivity;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.WindowKt;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.widget.OrientationListenLayout;
import com.huawei.hms.network.embedded.q2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: PermissionTipDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\f\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u0011\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0002J\u0016\u0010\u0012\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0002J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\b\u0010\u0018\u001a\u00020\u0014H\u0014J\b\u0010\u0019\u001a\u00020\u0014H\u0014J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/finogeeks/lib/applet/modules/permission/PermissionTipDialog;", "Landroid/app/Dialog;", q2.b, "Landroid/app/Activity;", "scopeDetailDesc", "", "permissions", "", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/List;)V", "hasContentView", "", "lifecycleObserver", "com/finogeeks/lib/applet/modules/permission/PermissionTipDialog$lifecycleObserver$2$1", "getLifecycleObserver", "()Lcom/finogeeks/lib/applet/modules/permission/PermissionTipDialog$lifecycleObserver$2$1;", "lifecycleObserver$delegate", "Lkotlin/Lazy;", "getTipMessage", "getTipTitle", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onOrientationChanged", "onStart", "onStop", "onWindowFocusChanged", "hasFocus", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class PermissionTipDialog extends Dialog {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PermissionTipDialog.class), "lifecycleObserver", "getLifecycleObserver()Lcom/finogeeks/lib/applet/modules/permission/PermissionTipDialog$lifecycleObserver$2$1;"))};
    private final Activity activity;
    private boolean hasContentView;

    /* JADX INFO: renamed from: lifecycleObserver$delegate, reason: from kotlin metadata */
    private final Lazy lifecycleObserver;
    private final List<String> permissions;
    private final String scopeDetailDesc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionTipDialog(Activity activity, String str, List<String> permissions) {
        super(activity, R.style.FinPermissionTipDialogTheme);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        this.activity = activity;
        this.scopeDetailDesc = str;
        this.permissions = permissions;
        this.lifecycleObserver = LazyKt.lazy(new Function0<PermissionTipDialog$lifecycleObserver$2.AnonymousClass1>() { // from class: com.finogeeks.lib.applet.modules.permission.PermissionTipDialog$lifecycleObserver$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v0, types: [com.finogeeks.lib.applet.modules.permission.PermissionTipDialog$lifecycleObserver$2$1] */
            @Override // kotlin.jvm.functions.Function0
            public final AnonymousClass1 invoke() {
                return new LifecycleObserverAdapter() { // from class: com.finogeeks.lib.applet.modules.permission.PermissionTipDialog$lifecycleObserver$2.1
                    @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
                    public void onDestroy() {
                        PermissionTipDialog$lifecycleObserver$2.this.this$0.dismiss();
                    }
                };
            }
        });
    }

    private final PermissionTipDialog$lifecycleObserver$2.AnonymousClass1 getLifecycleObserver() {
        Lazy lazy = this.lifecycleObserver;
        KProperty kProperty = $$delegatedProperties[0];
        return (PermissionTipDialog$lifecycleObserver$2.AnonymousClass1) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTipMessage(List<String> permissions) {
        String string;
        String string2 = this.activity.getString(R.string.fat_permission_tip_message_prefix);
        Intrinsics.checkExpressionValueIsNotNull(string2, "activity.getString(R.str…ssion_tip_message_prefix)");
        if (permissions.contains("android.permission.CAMERA")) {
            string = this.activity.getString(R.string.fat_permission_tip_message_camera);
        } else if (permissions.contains("android.permission.RECORD_AUDIO")) {
            string = this.activity.getString(R.string.fat_permission_tip_message_microphone);
        } else if (permissions.contains("android.permission.ACCESS_FINE_LOCATION") || permissions.contains("android.permission.ACCESS_COARSE_LOCATION")) {
            string = this.activity.getString(R.string.fat_permission_tip_message_location);
        } else if (permissions.contains(PermissionConfig.READ_EXTERNAL_STORAGE)) {
            string = this.activity.getString(R.string.fat_permission_tip_message_read_external_storage);
        } else if (permissions.contains(PermissionConfig.WRITE_EXTERNAL_STORAGE)) {
            string = this.activity.getString(R.string.fat_permission_tip_message_write_external_storage);
        } else if (permissions.contains(PermissionConfig.READ_MEDIA_IMAGES) || permissions.contains(PermissionConfig.READ_MEDIA_VIDEO)) {
            string = this.activity.getString(R.string.fat_permission_tip_message_media);
        } else if (permissions.contains("android.permission.BLUETOOTH_CONNECT") || permissions.contains("android.permission.BLUETOOTH_SCAN") || permissions.contains("android.permission.BLUETOOTH_ADVERTISE")) {
            string = this.activity.getString(R.string.fat_permission_tip_message_bluetooth);
        } else if (permissions.contains("android.permission.READ_CONTACTS")) {
            string = this.activity.getString(R.string.fat_permission_tip_message_contacts);
        } else {
            string = permissions.contains("android.permission.POST_NOTIFICATIONS") ? this.activity.getString(R.string.fat_permission_tip_message_notifications) : "";
        }
        Intrinsics.checkExpressionValueIsNotNull(string, "when {\n            permi…     else -> \"\"\n        }");
        return string2 + string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTipTitle(List<String> permissions) {
        if (permissions.contains("android.permission.CAMERA")) {
            String string = this.activity.getString(R.string.fat_permission_tip_title_camera);
            Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…mission_tip_title_camera)");
            return string;
        }
        if (permissions.contains("android.permission.RECORD_AUDIO")) {
            String string2 = this.activity.getString(R.string.fat_permission_tip_title_microphone);
            Intrinsics.checkExpressionValueIsNotNull(string2, "activity.getString(R.str…ion_tip_title_microphone)");
            return string2;
        }
        if (permissions.contains("android.permission.ACCESS_FINE_LOCATION") || permissions.contains("android.permission.ACCESS_COARSE_LOCATION")) {
            String string3 = this.activity.getString(R.string.fat_permission_tip_title_location);
            Intrinsics.checkExpressionValueIsNotNull(string3, "activity.getString(R.str…ssion_tip_title_location)");
            return string3;
        }
        if (permissions.contains(PermissionConfig.READ_EXTERNAL_STORAGE)) {
            String string4 = this.activity.getString(R.string.fat_permission_tip_title_read_external_storage);
            Intrinsics.checkExpressionValueIsNotNull(string4, "activity.getString(R.str…le_read_external_storage)");
            return string4;
        }
        if (permissions.contains(PermissionConfig.WRITE_EXTERNAL_STORAGE)) {
            String string5 = this.activity.getString(R.string.fat_permission_tip_title_write_external_storage);
            Intrinsics.checkExpressionValueIsNotNull(string5, "activity.getString(R.str…e_write_external_storage)");
            return string5;
        }
        if (permissions.contains(PermissionConfig.READ_MEDIA_IMAGES) || permissions.contains(PermissionConfig.READ_MEDIA_VIDEO)) {
            String string6 = this.activity.getString(R.string.fat_permission_tip_title_media);
            Intrinsics.checkExpressionValueIsNotNull(string6, "activity.getString(R.str…rmission_tip_title_media)");
            return string6;
        }
        if (permissions.contains("android.permission.BLUETOOTH_CONNECT") || permissions.contains("android.permission.BLUETOOTH_SCAN") || permissions.contains("android.permission.BLUETOOTH_ADVERTISE")) {
            String string7 = this.activity.getString(R.string.fat_permission_tip_title_bluetooth);
            Intrinsics.checkExpressionValueIsNotNull(string7, "activity.getString(R.str…sion_tip_title_bluetooth)");
            return string7;
        }
        if (permissions.contains("android.permission.READ_CONTACTS")) {
            String string8 = this.activity.getString(R.string.fat_permission_tip_title_contacts);
            Intrinsics.checkExpressionValueIsNotNull(string8, "activity.getString(R.str…ssion_tip_title_contacts)");
            return string8;
        }
        if (!permissions.contains("android.permission.POST_NOTIFICATIONS")) {
            return "";
        }
        String string9 = this.activity.getString(R.string.fat_permission_tip_title_notifications);
        Intrinsics.checkExpressionValueIsNotNull(string9, "activity.getString(R.str…_tip_title_notifications)");
        return string9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOrientationChanged() {
        Window window = getWindow();
        if (window != null) {
            WindowKt.updateStatusBar$default(window, this.activity, b.b(), null, -16777216, true, false, 32, null);
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        f1.a().postDelayed(new Runnable() { // from class: com.finogeeks.lib.applet.modules.permission.PermissionTipDialog.onCreate.1

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.permission.PermissionTipDialog$onCreate$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: PermissionTipDialog.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"setTitleTvPadding", "", "insetTop", "", "invoke"}, k = 3, mv = {1, 1, 16})
            static final class AnonymousClass3 extends Lambda implements Function1<Integer, Unit> {
                AnonymousClass3() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i) {
                    TextView v = (TextView) PermissionTipDialog.this.findViewById(R.id.titleTv);
                    if (ContextKt.screenOrientation(PermissionTipDialog.this.activity) != 2) {
                        i += m.a((Context) PermissionTipDialog.this.activity, 50);
                    }
                    Intrinsics.checkExpressionValueIsNotNull(v, "v");
                    v.setPadding(v.getPaddingLeft(), i, v.getPaddingRight(), v.getPaddingBottom());
                }
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (PermissionTipDialog.this.isShowing()) {
                    PermissionTipDialog.this.onOrientationChanged();
                    Window window = PermissionTipDialog.this.getWindow();
                    if (window != null) {
                        window.setLayout(-1, -1);
                    }
                    PermissionTipDialog.this.setContentView(R.layout.fin_applet_dialog_permission_tip);
                    PermissionTipDialog.this.hasContentView = true;
                    ((OrientationListenLayout) PermissionTipDialog.this.findViewById(R.id.root)).setOnOrientationChangedListener(new OrientationListenLayout.a() { // from class: com.finogeeks.lib.applet.modules.permission.PermissionTipDialog.onCreate.1.1
                        @Override // com.finogeeks.lib.applet.widget.OrientationListenLayout.a
                        public void onOrientationChanged(int orientation) {
                            PermissionTipDialog.this.onOrientationChanged();
                        }
                    });
                    ((OrientationListenLayout) PermissionTipDialog.this.findViewById(R.id.root)).setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.permission.PermissionTipDialog.onCreate.1.2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            PermissionTipDialog.this.dismiss();
                        }
                    });
                    final AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                    anonymousClass3.invoke(0);
                    ViewCompat.setOnApplyWindowInsetsListener((TextView) PermissionTipDialog.this.findViewById(R.id.titleTv), new OnApplyWindowInsetsListener() { // from class: com.finogeeks.lib.applet.modules.permission.PermissionTipDialog.onCreate.1.4
                        @Override // androidx.core.view.OnApplyWindowInsetsListener
                        public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat insets) {
                            AnonymousClass3 anonymousClass4 = anonymousClass3;
                            Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
                            anonymousClass4.invoke(insets.getSystemWindowInsetTop());
                            return insets;
                        }
                    });
                    TextView titleTv = (TextView) PermissionTipDialog.this.findViewById(R.id.titleTv);
                    Intrinsics.checkExpressionValueIsNotNull(titleTv, "titleTv");
                    PermissionTipDialog permissionTipDialog = PermissionTipDialog.this;
                    titleTv.setText(permissionTipDialog.getTipTitle(permissionTipDialog.permissions));
                    if (u.b((CharSequence) PermissionTipDialog.this.scopeDetailDesc)) {
                        TextView messageTv = (TextView) PermissionTipDialog.this.findViewById(R.id.messageTv);
                        Intrinsics.checkExpressionValueIsNotNull(messageTv, "messageTv");
                        messageTv.setText(PermissionTipDialog.this.scopeDetailDesc);
                    } else {
                        TextView messageTv2 = (TextView) PermissionTipDialog.this.findViewById(R.id.messageTv);
                        Intrinsics.checkExpressionValueIsNotNull(messageTv2, "messageTv");
                        PermissionTipDialog permissionTipDialog2 = PermissionTipDialog.this;
                        messageTv2.setText(permissionTipDialog2.getTipMessage(permissionTipDialog2.permissions));
                    }
                    ((OrientationListenLayout) PermissionTipDialog.this.findViewById(R.id.root)).animate().setInterpolator(new LinearInterpolator()).setDuration(300L).alpha(1.0f).start();
                }
            }
        }, 500L);
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        Activity activity = this.activity;
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).getLifecycleRegistry().addObserver(getLifecycleObserver());
        }
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        Activity activity = this.activity;
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).getLifecycleRegistry().removeObserver(getLifecycleObserver());
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        if (hasFocus && this.hasContentView) {
            onOrientationChanged();
        }
    }
}
