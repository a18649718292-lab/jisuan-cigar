package com.finogeeks.lib.applet.modules.permission.request;

import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EachPermissionRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\u0018\u0000 *2\u00020\u0001:\u0001*B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0005\"\u00020\u0003¢\u0006\u0002\u0010\u0006J\r\u0010\u001a\u001a\u00020\fH\u0010¢\u0006\u0002\b\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0014\u0010\n\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0014\u0010\r\u001a\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ/\u0010\u000e\u001a\u00020\u00002'\u0010\u000e\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\f0\u000fJ\u0016\u0010\u001e\u001a\u00020\u00012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J)\u0010\u0012\u001a\u00020\u00002!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\f0\u000fJ)\u0010\u0014\u001a\u00020\u00002!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\f0\u000fJ/\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020!2\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00052\u0006\u0010\"\u001a\u00020#H\u0010¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\f2\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0005H\u0010¢\u0006\u0004\b'\u0010(J>\u0010\u0015\u001a\u00020\u000026\u0010\u0015\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\f0\u0016J\b\u0010)\u001a\u00020\u001dH\u0003R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00030\bj\b\u0012\u0004\u0012\u00020\u0003`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R1\u0010\u000e\u001a%\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\f\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R>\u0010\u0015\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\f0\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00030\bj\b\u0012\u0004\u0012\u00020\u0003`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/finogeeks/lib/applet/modules/permission/request/EachPermissionRequest;", "Lcom/finogeeks/lib/applet/modules/permission/request/PermissionRequest;", "scopeDetailDesc", "", "permissions", "", "(Ljava/lang/String;[Ljava/lang/String;)V", "deniedList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "onAllGranted", "Lkotlin/Function0;", "", "onComplete", "onDenied", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onEachDenied", "permission", "onEachGranted", "onShowRationale", "Lkotlin/Function2;", "Lcom/finogeeks/lib/applet/modules/permission/request/PermissionRequest$RationaleHandler;", "handler", "permissionList", "clear", "clear$finapplet_release", "isImplicitRequest", "", "onDisallowByApplet", "onPermissionResult", "requestCode", "", "grantResults", "", "onPermissionResult$finapplet_release", "(I[Ljava/lang/String;[I)V", "onRequestPermissions", "onRequestPermissions$finapplet_release", "([Ljava/lang/String;)V", "requestNext", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class EachPermissionRequest extends PermissionRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Function2<String, PermissionRequest.RationaleHandler, Unit> DEFAULT_ON_SHOW_RATIONALE = new Function2<String, PermissionRequest.RationaleHandler, Unit>() { // from class: com.finogeeks.lib.applet.modules.permission.request.EachPermissionRequest$Companion$DEFAULT_ON_SHOW_RATIONALE$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, PermissionRequest.RationaleHandler rationaleHandler) {
            invoke2(str, rationaleHandler);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String str, PermissionRequest.RationaleHandler handler) {
            Intrinsics.checkParameterIsNotNull(str, "<anonymous parameter 0>");
            Intrinsics.checkParameterIsNotNull(handler, "handler");
            handler.proceed();
        }
    };
    private static final int REQUEST_CODE_FOR_EACH = 42;
    private final ArrayList<String> deniedList;
    private Function0<Unit> onAllGranted;
    private Function0<Unit> onComplete;
    private Function1<? super String[], Unit> onDenied;
    private Function1<? super String, Unit> onEachDenied;
    private Function1<? super String, Unit> onEachGranted;
    private Function2<? super String, ? super PermissionRequest.RationaleHandler, Unit> onShowRationale;
    private final ArrayList<String> permissionList;

    /* JADX INFO: compiled from: EachPermissionRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R&\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/modules/permission/request/EachPermissionRequest$Companion;", "", "()V", "DEFAULT_ON_SHOW_RATIONALE", "Lkotlin/Function2;", "", "Lcom/finogeeks/lib/applet/modules/permission/request/PermissionRequest$RationaleHandler;", "", "getDEFAULT_ON_SHOW_RATIONALE$finapplet_release", "()Lkotlin/jvm/functions/Function2;", "REQUEST_CODE_FOR_EACH", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final Function2<String, PermissionRequest.RationaleHandler, Unit> getDEFAULT_ON_SHOW_RATIONALE$finapplet_release() {
            return EachPermissionRequest.DEFAULT_ON_SHOW_RATIONALE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EachPermissionRequest(String str, String... permissions) {
        super(str, (String[]) Arrays.copyOf(permissions, permissions.length));
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        this.permissionList = new ArrayList<>();
        this.deniedList = new ArrayList<>();
        this.onShowRationale = DEFAULT_ON_SHOW_RATIONALE;
    }

    private final boolean requestNext() {
        if (this.permissionList.isEmpty()) {
            return false;
        }
        String strRemove = this.permissionList.remove(0);
        Intrinsics.checkExpressionValueIsNotNull(strRemove, "permissionList.removeAt(0)");
        final String str = strRemove;
        if (fragment$finapplet_release().shouldShowRequestPermissionRationale(str)) {
            this.onShowRationale.invoke(str, new PermissionRequest.RationaleHandler() { // from class: com.finogeeks.lib.applet.modules.permission.request.EachPermissionRequest.requestNext.1
                @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest.RationaleHandler
                public void cancel() {
                    EachPermissionRequest.this.clear$finapplet_release();
                }

                @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest.RationaleHandler
                public void proceed() {
                    EachPermissionRequest.this.fragment$finapplet_release().requestPermissionsWithTip(new String[]{str}, 42);
                }
            });
            return true;
        }
        fragment$finapplet_release().requestPermissionsWithTip(new String[]{str}, 42);
        return true;
    }

    @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest
    public void clear$finapplet_release() {
        super.clear$finapplet_release();
        this.permissionList.clear();
        this.deniedList.clear();
        this.onShowRationale = DEFAULT_ON_SHOW_RATIONALE;
        this.onAllGranted = null;
        this.onEachGranted = null;
        this.onEachDenied = null;
        this.onDenied = null;
        this.onComplete = null;
    }

    @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest
    public boolean isImplicitRequest() {
        return this.onAllGranted == null && this.onEachGranted == null && this.onEachDenied == null && this.onDenied == null && this.onComplete == null;
    }

    public final EachPermissionRequest onAllGranted(Function0<Unit> onAllGranted) {
        Intrinsics.checkParameterIsNotNull(onAllGranted, "onAllGranted");
        this.onAllGranted = onAllGranted;
        return this;
    }

    public final EachPermissionRequest onComplete(Function0<Unit> onComplete) {
        Intrinsics.checkParameterIsNotNull(onComplete, "onComplete");
        this.onComplete = onComplete;
        return this;
    }

    public final EachPermissionRequest onDenied(Function1<? super String[], Unit> onDenied) {
        Intrinsics.checkParameterIsNotNull(onDenied, "onDenied");
        this.onDenied = onDenied;
        return this;
    }

    @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest
    public PermissionRequest onDisallowByApplet(Function0<Unit> onDisallowByApplet) {
        Intrinsics.checkParameterIsNotNull(onDisallowByApplet, "onDisallowByApplet");
        return super.onDisallowByApplet(onDisallowByApplet);
    }

    public final EachPermissionRequest onEachDenied(Function1<? super String, Unit> onEachDenied) {
        Intrinsics.checkParameterIsNotNull(onEachDenied, "onEachDenied");
        this.onEachDenied = onEachDenied;
        return this;
    }

    public final EachPermissionRequest onEachGranted(Function1<? super String, Unit> onEachGranted) {
        Intrinsics.checkParameterIsNotNull(onEachGranted, "onEachGranted");
        this.onEachGranted = onEachGranted;
        return this;
    }

    @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest
    public void onPermissionResult$finapplet_release(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        Intrinsics.checkParameterIsNotNull(grantResults, "grantResults");
        if (grantResults[0] == 0) {
            Function1<? super String, Unit> function1 = this.onEachGranted;
            if (function1 != null) {
                function1.invoke(permissions[0]);
            }
        } else {
            this.deniedList.add(permissions[0]);
            Function1<? super String, Unit> function2 = this.onEachDenied;
            if (function2 != null) {
                function2.invoke(permissions[0]);
            }
        }
        if (requestNext()) {
            return;
        }
        if (this.deniedList.isEmpty()) {
            Function0<Unit> function0 = this.onAllGranted;
            if (function0 != null) {
                function0.invoke();
            }
            this.onAllGranted = null;
        } else {
            Function1<? super String[], Unit> function3 = this.onDenied;
            if (function3 != null) {
                Object array = this.deniedList.toArray(new String[0]);
                if (array == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                function3.invoke(array);
            }
            this.onDenied = null;
        }
        Function0<Unit> function4 = this.onComplete;
        if (function4 != null) {
            function4.invoke();
        }
        this.onComplete = null;
        clear$finapplet_release();
    }

    @Override // com.finogeeks.lib.applet.modules.permission.request.PermissionRequest
    public void onRequestPermissions$finapplet_release(String[] permissions) {
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        if (permissions.length == 0 || Build.VERSION.SDK_INT < 23) {
            Function0<Unit> function0 = this.onAllGranted;
            if (function0 != null) {
                function0.invoke();
            }
            this.onAllGranted = null;
            Function0<Unit> function1 = this.onComplete;
            if (function1 != null) {
                function1.invoke();
            }
            this.onComplete = null;
            clear$finapplet_release();
            return;
        }
        if (isAllGranted$finapplet_release()) {
            Function0<Unit> function2 = this.onAllGranted;
            if (function2 != null) {
                function2.invoke();
            }
            this.onAllGranted = null;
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
            ArrayList<String> arrayList = this.permissionList;
            arrayList.clear();
            CollectionsKt.addAll(arrayList, permissions);
            requestNext();
        }
    }

    public final EachPermissionRequest onShowRationale(Function2<? super String, ? super PermissionRequest.RationaleHandler, Unit> onShowRationale) {
        Intrinsics.checkParameterIsNotNull(onShowRationale, "onShowRationale");
        this.onShowRationale = onShowRationale;
        return this;
    }
}
