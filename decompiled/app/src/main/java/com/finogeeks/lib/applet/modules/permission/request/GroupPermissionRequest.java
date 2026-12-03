package com.finogeeks.lib.applet.modules.permission.request;

import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GroupPermissionRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0005\"\u00020\u0003¢\u0006\u0002\u0010\u0006J\r\u0010\u0015\u001a\u00020\tH\u0010¢\u0006\u0002\b\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0016\u0010\u0007\u001a\u00020\u00002\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bJ1\u0010\n\u001a\u00020\u00002)\u0010\n\u001a%\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bJ\u0016\u0010\u0019\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0016\u0010\u000f\u001a\u00020\u00002\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bJ/\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001c2\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0010¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\t2\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0005H\u0010¢\u0006\u0004\b\"\u0010#JD\u0010\u0010\u001a\u00020\u00002<\u0010\u0010\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00030\u0012¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\t0\u0011R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R1\u0010\n\u001a%\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000RD\u0010\u0010\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00030\u0012¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\t0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/modules/permission/request/GroupPermissionRequest;", "Lcom/finogeeks/lib/applet/modules/permission/request/PermissionRequest;", "scopeDetailDesc", "", "permissions", "", "(Ljava/lang/String;[Ljava/lang/String;)V", "onComplete", "Lkotlin/Function0;", "", "onDenied", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "deniedPermissions", "onGranted", "onShowRationale", "Lkotlin/Function2;", "", "Lcom/finogeeks/lib/applet/modules/permission/request/PermissionRequest$RationaleHandler;", "handler", "clear", "clear$finapplet_release", "isImplicitRequest", "", "onDisallowByApplet", "onPermissionResult", "requestCode", "", "grantResults", "", "onPermissionResult$finapplet_release", "(I[Ljava/lang/String;[I)V", "onRequestPermissions", "onRequestPermissions$finapplet_release", "([Ljava/lang/String;)V", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class GroupPermissionRequest extends PermissionRequest {
    private static final Function2<List<String>, PermissionRequest.RationaleHandler, Unit> DEFAULT_ON_SHOW_RATIONALE = new Function2<List<? extends String>, PermissionRequest.RationaleHandler, Unit>() { // from class: com.finogeeks.lib.applet.modules.permission.request.GroupPermissionRequest$Companion$DEFAULT_ON_SHOW_RATIONALE$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list, PermissionRequest.RationaleHandler rationaleHandler) {
            invoke2((List<String>) list, rationaleHandler);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> list, PermissionRequest.RationaleHandler handler) {
            Intrinsics.checkParameterIsNotNull(list, "<anonymous parameter 0>");
            Intrinsics.checkParameterIsNotNull(handler, "handler");
            handler.proceed();
        }
    };
    private static final int REQUEST_CODE_FOR_GROUP = 42;
    private static final String TAG = "GroupPermissionRequest";
    private Function0<Unit> onComplete;
    private Function1<? super String[], Unit> onDenied;
    private Function0<Unit> onGranted;
    private Function2<? super List<String>, ? super PermissionRequest.RationaleHandler, Unit> onShowRationale;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPermissionRequest(String str, String... permissions) {
        super(str, (String[]) Arrays.copyOf(permissions, permissions.length));
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        this.onShowRationale = DEFAULT_ON_SHOW_RATIONALE;
    }

    @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest
    public void clear$finapplet_release() {
        super.clear$finapplet_release();
        this.onGranted = null;
        this.onDenied = null;
        this.onShowRationale = DEFAULT_ON_SHOW_RATIONALE;
        this.onComplete = null;
    }

    @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest
    public boolean isImplicitRequest() {
        return this.onGranted == null && this.onDenied == null && this.onComplete == null;
    }

    public final GroupPermissionRequest onComplete(Function0<Unit> onComplete) {
        this.onComplete = onComplete;
        return this;
    }

    public final GroupPermissionRequest onDenied(Function1<? super String[], Unit> onDenied) {
        this.onDenied = onDenied;
        return this;
    }

    @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest
    public /* bridge */ /* synthetic */ PermissionRequest onDisallowByApplet(Function0 function0) {
        return onDisallowByApplet((Function0<Unit>) function0);
    }

    public final GroupPermissionRequest onGranted(Function0<Unit> onGranted) {
        this.onGranted = onGranted;
        return this;
    }

    @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest
    public void onPermissionResult$finapplet_release(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        Intrinsics.checkParameterIsNotNull(grantResults, "grantResults");
        if (!(grantResults.length == 0)) {
            ArrayList arrayList = new ArrayList();
            int length = grantResults.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                if (grantResults[i] != 0) {
                    arrayList.add(permissions[i2]);
                }
                i++;
                i2 = i3;
            }
            if (arrayList.isEmpty()) {
                Function0<Unit> function0 = this.onGranted;
                if (function0 != null) {
                    function0.invoke();
                }
                this.onGranted = null;
            } else {
                Function1<? super String[], Unit> function1 = this.onDenied;
                if (function1 != null) {
                    Object array = arrayList.toArray(new String[0]);
                    if (array == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    function1.invoke(array);
                }
                this.onDenied = null;
            }
        }
        Function0<Unit> function2 = this.onComplete;
        if (function2 != null) {
            function2.invoke();
        }
        this.onComplete = null;
    }

    @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest
    public void onRequestPermissions$finapplet_release(final String[] permissions) {
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        if (permissions.length == 0 || Build.VERSION.SDK_INT < 23) {
            Function0<Unit> function0 = this.onGranted;
            if (function0 != null) {
                function0.invoke();
            }
            this.onGranted = null;
            Function0<Unit> function1 = this.onComplete;
            if (function1 != null) {
                function1.invoke();
            }
            this.onComplete = null;
            clear$finapplet_release();
            return;
        }
        if (isAllGranted$finapplet_release()) {
            Function0<Unit> function2 = this.onGranted;
            if (function2 != null) {
                function2.invoke();
            }
            this.onGranted = null;
            Function0<Unit> function3 = this.onComplete;
            if (function3 != null) {
                function3.invoke();
            }
            this.onComplete = null;
            clear$finapplet_release();
            return;
        }
        if (isAllowByApplet$finapplet_release()) {
            if (!fragment$finapplet_release().isResumed() && isImplicitRequest()) {
                clear$finapplet_release();
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : permissions) {
                if (fragment$finapplet_release().shouldShowRequestPermissionRationale(str)) {
                    arrayList.add(str);
                }
            }
            if (!(!arrayList.isEmpty())) {
                fragment$finapplet_release().requestPermissionsWithTip(permissions, 42);
            } else {
                this.onShowRationale.invoke(arrayList, new PermissionRequest.RationaleHandler() { // from class: com.finogeeks.lib.applet.modules.permission.request.GroupPermissionRequest$onRequestPermissions$1
                    @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest.RationaleHandler
                    public void cancel() {
                        this.this$0.clear$finapplet_release();
                    }

                    @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest.RationaleHandler
                    public void proceed() {
                        this.this$0.fragment$finapplet_release().requestPermissionsWithTip(permissions, 42);
                    }
                });
                this.onShowRationale = DEFAULT_ON_SHOW_RATIONALE;
            }
        }
    }

    public final GroupPermissionRequest onShowRationale(Function2<? super List<String>, ? super PermissionRequest.RationaleHandler, Unit> onShowRationale) {
        Intrinsics.checkParameterIsNotNull(onShowRationale, "onShowRationale");
        this.onShowRationale = onShowRationale;
        return this;
    }

    @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest
    public GroupPermissionRequest onDisallowByApplet(Function0<Unit> onDisallowByApplet) {
        Intrinsics.checkParameterIsNotNull(onDisallowByApplet, "onDisallowByApplet");
        super.onDisallowByApplet(onDisallowByApplet);
        return this;
    }
}
