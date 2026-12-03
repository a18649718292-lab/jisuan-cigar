package com.finogeeks.lib.applet.lifecycle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LifecycleExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0003*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LIFECYCLE_FRAGMENT_TAG", "", "lifecycleRegistry", "Lcom/finogeeks/lib/applet/lifecycle/LifecycleRegistry;", "Landroidx/fragment/app/FragmentActivity;", "getLifecycleRegistry", "(Landroidx/fragment/app/FragmentActivity;)Lcom/finogeeks/lib/applet/lifecycle/LifecycleRegistry;", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class LifecycleExtKt {
    private static final String LIFECYCLE_FRAGMENT_TAG = "fin.lifecycle_fragment_tag";

    public static final LifecycleRegistry getLifecycleRegistry(FragmentActivity lifecycleRegistry) {
        Intrinsics.checkParameterIsNotNull(lifecycleRegistry, "$this$lifecycleRegistry");
        FragmentManager supportFragmentManager = lifecycleRegistry.getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(LIFECYCLE_FRAGMENT_TAG);
        if (!(fragmentFindFragmentByTag instanceof LifecycleFragment)) {
            fragmentFindFragmentByTag = null;
        }
        LifecycleFragment lifecycleFragment = (LifecycleFragment) fragmentFindFragmentByTag;
        if (lifecycleFragment == null) {
            lifecycleFragment = new LifecycleFragment();
            supportFragmentManager.beginTransaction().add(lifecycleFragment, LIFECYCLE_FRAGMENT_TAG).commitNowAllowingStateLoss();
        }
        return lifecycleFragment.getLifecycleRegistry();
    }
}
