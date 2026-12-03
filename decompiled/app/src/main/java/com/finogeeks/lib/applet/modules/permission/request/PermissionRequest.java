package com.finogeeks.lib.applet.modules.permission.request;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.core.app.ActivityCompat;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.ipc.FinAppProcess;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.modules.permission.PermissionsFragment;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: PermissionRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u00011B%\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0005\"\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0015\u0010\u0018\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0019J\r\u0010\u001a\u001a\u00020\u0014H\u0010¢\u0006\u0002\b\u001bJ\r\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u001cJ\u0006\u0010\u001d\u001a\u00020\u0014J\r\u0010\u001e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u001fJ\r\u0010 \u001a\u00020\u000fH\u0000¢\u0006\u0002\b!J\b\u0010\"\u001a\u00020\u000fH&J\u0016\u0010\u0012\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\r\u0010#\u001a\u00020\u0014H\u0000¢\u0006\u0002\b$J\r\u0010%\u001a\u00020\u0014H\u0000¢\u0006\u0002\b&J/\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020)2\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00052\u0006\u0010*\u001a\u00020+H ¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\u00142\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0005H ¢\u0006\u0004\b/\u00100R!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u00062"}, d2 = {"Lcom/finogeeks/lib/applet/modules/permission/request/PermissionRequest;", "", "scopeDetailDesc", "", "permissions", "", "(Ljava/lang/String;[Ljava/lang/String;)V", "effectivePermissions", "getEffectivePermissions", "()[Ljava/lang/String;", "effectivePermissions$delegate", "Lkotlin/Lazy;", "fragment", "Lcom/finogeeks/lib/applet/modules/permission/PermissionsFragment;", "isUsed", "", "onCreateTask", "Ljava/lang/Runnable;", "onDisallowByApplet", "Lkotlin/Function0;", "", "[Ljava/lang/String;", "getScopeDetailDesc", "()Ljava/lang/String;", "attachTo", "attachTo$finapplet_release", "clear", "clear$finapplet_release", "fragment$finapplet_release", "go", "isAllGranted", "isAllGranted$finapplet_release", "isAllowByApplet", "isAllowByApplet$finapplet_release", "isImplicitRequest", "onFragmentCreated", "onFragmentCreated$finapplet_release", "onFragmentDestroy", "onFragmentDestroy$finapplet_release", "onPermissionResult", "requestCode", "", "grantResults", "", "onPermissionResult$finapplet_release", "(I[Ljava/lang/String;[I)V", "onRequestPermissions", "onRequestPermissions$finapplet_release", "([Ljava/lang/String;)V", "RationaleHandler", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class PermissionRequest {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PermissionRequest.class), "effectivePermissions", "getEffectivePermissions()[Ljava/lang/String;"))};

    /* JADX INFO: renamed from: effectivePermissions$delegate, reason: from kotlin metadata */
    private final Lazy effectivePermissions;
    private PermissionsFragment fragment;
    private boolean isUsed;
    private Runnable onCreateTask;
    private Function0<Unit> onDisallowByApplet;
    private final String[] permissions;
    private final String scopeDetailDesc;

    /* JADX INFO: compiled from: PermissionRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/finogeeks/lib/applet/modules/permission/request/PermissionRequest$RationaleHandler;", "", "cancel", "", "proceed", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface RationaleHandler {
        void cancel();

        void proceed();
    }

    public PermissionRequest(String str, String... permissions) {
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        this.scopeDetailDesc = str;
        this.permissions = permissions;
        this.effectivePermissions = LazyKt.lazy(new Function0<String[]>() { // from class: com.finogeeks.lib.applet.modules.permission.request.PermissionRequest$effectivePermissions$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String[] invoke() {
                return PermissionKt.filterDeprecatedPermissions(this.this$0.permissions);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String[] getEffectivePermissions() {
        Lazy lazy = this.effectivePermissions;
        KProperty kProperty = $$delegatedProperties[0];
        return (String[]) lazy.getValue();
    }

    public final void attachTo$finapplet_release(PermissionsFragment fragment) {
        Intrinsics.checkParameterIsNotNull(fragment, "fragment");
        this.fragment = fragment;
    }

    public void clear$finapplet_release() {
        this.onDisallowByApplet = null;
    }

    public final PermissionsFragment fragment$finapplet_release() {
        PermissionsFragment permissionsFragment = this.fragment;
        if (permissionsFragment == null) {
            Intrinsics.throwNpe();
        }
        return permissionsFragment;
    }

    public final String getScopeDetailDesc() {
        return this.scopeDetailDesc;
    }

    public final void go() {
        if (this.isUsed) {
            throw new IllegalStateException("Do not reuse PermissionRequest instance.");
        }
        if (!Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            throw new IllegalStateException("Should call this on main thread.");
        }
        if (fragment$finapplet_release().getActivity() == null) {
            this.onCreateTask = new Runnable() { // from class: com.finogeeks.lib.applet.modules.permission.request.PermissionRequest.go.1
                @Override // java.lang.Runnable
                public final void run() {
                    PermissionRequest permissionRequest = PermissionRequest.this;
                    permissionRequest.onRequestPermissions$finapplet_release(permissionRequest.getEffectivePermissions());
                }
            };
        } else {
            onRequestPermissions$finapplet_release(getEffectivePermissions());
        }
        this.isUsed = true;
    }

    public final boolean isAllGranted$finapplet_release() {
        if (Build.VERSION.SDK_INT >= 23) {
            for (String str : getEffectivePermissions()) {
                Context context = fragment$finapplet_release().getContext();
                if (context == null) {
                    Intrinsics.throwNpe();
                }
                if (ActivityCompat.checkSelfPermission(context, str) != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean isAllowByApplet$finapplet_release() {
        FinAppProcess.Companion companion = FinAppProcess.INSTANCE;
        PermissionsFragment permissionsFragment = this.fragment;
        if (permissionsFragment == null) {
            Intrinsics.throwNpe();
        }
        Activity activity = permissionsFragment.getActivity();
        if (activity == null) {
            Intrinsics.throwNpe();
        }
        if (!companion.a(activity)) {
            FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
            if (!Intrinsics.areEqual((Object) (finAppConfig != null ? Boolean.valueOf(finAppConfig.isDisableRequestPermissions()) : null), (Object) true)) {
                return true;
            }
            Function0<Unit> function0 = this.onDisallowByApplet;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            if (!FinAppEnv.INSTANCE.getFinAppConfig().isDisableRequestPermissions()) {
                return true;
            }
            Function0<Unit> function1 = this.onDisallowByApplet;
            if (function1 != null) {
                function1.invoke();
            }
        }
        return false;
    }

    public abstract boolean isImplicitRequest();

    public PermissionRequest onDisallowByApplet(Function0<Unit> onDisallowByApplet) {
        Intrinsics.checkParameterIsNotNull(onDisallowByApplet, "onDisallowByApplet");
        this.onDisallowByApplet = onDisallowByApplet;
        return this;
    }

    public final void onFragmentCreated$finapplet_release() {
        Runnable runnable = this.onCreateTask;
        if (runnable != null) {
            runnable.run();
        }
        this.onCreateTask = null;
    }

    public final void onFragmentDestroy$finapplet_release() {
        this.fragment = null;
        clear$finapplet_release();
    }

    public abstract void onPermissionResult$finapplet_release(int requestCode, String[] permissions, int[] grantResults);

    public abstract void onRequestPermissions$finapplet_release(String[] permissions);
}
