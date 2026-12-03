package com.finogeeks.lib.applet.modules.permission;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ActivityCompat;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.b;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.modules.permission.request.PermissionRequest;
import com.huawei.hms.network.embedded.q2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J-\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0015J#\u0010\u0016\u001a\u00020\b2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u00112\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J \u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00122\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u001bH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/modules/permission/PermissionsFragment;", "Landroid/app/Fragment;", "()V", "permissionTipDialog", "Lcom/finogeeks/lib/applet/modules/permission/PermissionTipDialog;", FLogCommonTag.REQUEST, "Lcom/finogeeks/lib/applet/modules/permission/request/PermissionRequest;", "dismissPermissionTipDialog", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "requestPermissionsWithTip", "([Ljava/lang/String;I)V", "setPermissionRequest", "showPermissionTipDialog", "scopeDetailDesc", "", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class PermissionsFragment extends Fragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "PermissionsFragment";
    private HashMap _$_findViewCache;
    private PermissionTipDialog permissionTipDialog;
    private PermissionRequest request;

    /* JADX INFO: compiled from: PermissionsFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/modules/permission/PermissionsFragment$Companion;", "", "()V", "TAG", "", "obtain", "Lcom/finogeeks/lib/applet/modules/permission/PermissionsFragment;", q2.b, "Landroid/app/Activity;", FLogCommonTag.REQUEST, "Lcom/finogeeks/lib/applet/modules/permission/request/PermissionRequest;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final PermissionsFragment obtain(Activity activity, PermissionRequest request) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intrinsics.checkParameterIsNotNull(request, "request");
            FragmentManager fragmentManager = activity.getFragmentManager();
            PermissionsFragment permissionsFragment = (PermissionsFragment) fragmentManager.findFragmentByTag(PermissionsFragment.TAG);
            if (permissionsFragment == null) {
                permissionsFragment = new PermissionsFragment();
                fragmentManager.beginTransaction().add(permissionsFragment, PermissionsFragment.TAG).commitAllowingStateLoss();
            }
            permissionsFragment.setPermissionRequest(request);
            return permissionsFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void dismissPermissionTipDialog() {
        PermissionTipDialog permissionTipDialog = this.permissionTipDialog;
        if (permissionTipDialog != null) {
            permissionTipDialog.dismiss();
        }
        this.permissionTipDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPermissionRequest(PermissionRequest request) {
        request.attachTo$finapplet_release(this);
        this.request = request;
    }

    private final void showPermissionTipDialog(String scopeDetailDesc, List<String> permissions) {
        dismissPermissionTipDialog();
        Activity activity = getActivity();
        if (activity != null) {
            PermissionTipDialog permissionTipDialog = new PermissionTipDialog(activity, scopeDetailDesc, permissions);
            permissionTipDialog.show();
            this.permissionTipDialog = permissionTipDialog;
        }
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View viewFindViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PermissionRequest permissionRequest = this.request;
        if (permissionRequest != null) {
            permissionRequest.onFragmentCreated$finapplet_release();
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PermissionRequest permissionRequest = this.request;
        if (permissionRequest != null) {
            permissionRequest.onFragmentDestroy$finapplet_release();
        }
        this.request = null;
    }

    @Override // android.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // android.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        Intrinsics.checkParameterIsNotNull(grantResults, "grantResults");
        dismissPermissionTipDialog();
        PermissionRequest permissionRequest = this.request;
        if (permissionRequest != null) {
            permissionRequest.onPermissionResult$finapplet_release(requestCode, permissions, grantResults);
        }
    }

    public final void requestPermissionsWithTip(String[] permissions, int requestCode) {
        Intrinsics.checkParameterIsNotNull(permissions, "permissions");
        if (Build.VERSION.SDK_INT >= 23) {
            Activity activity = getActivity();
            if (activity != null) {
                FinAppConfig finAppConfigA = b.a();
                if (Intrinsics.areEqual((Object) (finAppConfigA != null ? Boolean.valueOf(finAppConfigA.isShowPrivacyInfoWhenRequestSystemPermission()) : null), (Object) true)) {
                    ArrayList arrayList = new ArrayList();
                    for (String str : permissions) {
                        if (ActivityCompat.checkSelfPermission(activity, str) != 0) {
                            arrayList.add(str);
                        }
                    }
                    PermissionRequest permissionRequest = this.request;
                    showPermissionTipDialog(permissionRequest != null ? permissionRequest.getScopeDetailDesc() : null, arrayList);
                }
            }
            requestPermissions(permissions, requestCode);
        }
    }
}
