package com.finogeeks.lib.applet.modules.applet_scope.chain;

import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScopeRequestChainParam.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/chain/ScopeRequestChainParam;", "", q2.b, "Landroidx/fragment/app/FragmentActivity;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "scopeManager", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "scopeRequest", "Lcom/finogeeks/lib/applet/modules/applet_scope/ScopeRequest;", "allow", "", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/client/FinAppInfo;Lcom/finogeeks/lib/applet/client/FinAppConfig;Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;Lcom/finogeeks/lib/applet/modules/applet_scope/ScopeRequest;Z)V", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "getAllow", "()Z", "setAllow", "(Z)V", "chainCallback", "Lcom/finogeeks/lib/applet/modules/applet_scope/chain/IScopeRequestChainCallback;", "getChainCallback", "()Lcom/finogeeks/lib/applet/modules/applet_scope/chain/IScopeRequestChainCallback;", "setChainCallback", "(Lcom/finogeeks/lib/applet/modules/applet_scope/chain/IScopeRequestChainCallback;)V", "getFinAppConfig", "()Lcom/finogeeks/lib/applet/client/FinAppConfig;", "getFinAppInfo", "()Lcom/finogeeks/lib/applet/client/FinAppInfo;", "getScopeManager", "()Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeManager;", "getScopeRequest", "()Lcom/finogeeks/lib/applet/modules/applet_scope/ScopeRequest;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ScopeRequestChainParam {
    private final FragmentActivity activity;
    private boolean allow;
    private IScopeRequestChainCallback chainCallback;
    private final FinAppConfig finAppConfig;
    private final FinAppInfo finAppInfo;
    private final AppletScopeManager scopeManager;
    private final ScopeRequest scopeRequest;

    public ScopeRequestChainParam(FragmentActivity activity, FinAppInfo finAppInfo, FinAppConfig finAppConfig, AppletScopeManager scopeManager, ScopeRequest scopeRequest, boolean z) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(scopeManager, "scopeManager");
        Intrinsics.checkParameterIsNotNull(scopeRequest, "scopeRequest");
        this.activity = activity;
        this.finAppInfo = finAppInfo;
        this.finAppConfig = finAppConfig;
        this.scopeManager = scopeManager;
        this.scopeRequest = scopeRequest;
        this.allow = z;
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final boolean getAllow() {
        return this.allow;
    }

    public final IScopeRequestChainCallback getChainCallback() {
        return this.chainCallback;
    }

    public final FinAppConfig getFinAppConfig() {
        return this.finAppConfig;
    }

    public final FinAppInfo getFinAppInfo() {
        return this.finAppInfo;
    }

    public final AppletScopeManager getScopeManager() {
        return this.scopeManager;
    }

    public final ScopeRequest getScopeRequest() {
        return this.scopeRequest;
    }

    public final void setAllow(boolean z) {
        this.allow = z;
    }

    public final void setChainCallback(IScopeRequestChainCallback iScopeRequestChainCallback) {
        this.chainCallback = iScopeRequestChainCallback;
    }

    public /* synthetic */ ScopeRequestChainParam(FragmentActivity fragmentActivity, FinAppInfo finAppInfo, FinAppConfig finAppConfig, AppletScopeManager appletScopeManager, ScopeRequest scopeRequest, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, finAppInfo, finAppConfig, appletScopeManager, scopeRequest, (i & 32) != 0 ? true : z);
    }
}
