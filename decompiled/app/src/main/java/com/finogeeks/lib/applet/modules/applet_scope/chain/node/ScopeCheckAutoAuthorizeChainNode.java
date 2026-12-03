package com.finogeeks.lib.applet.modules.applet_scope.chain.node;

import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.applet_scope.chain.IScopeRequestChainCallback;
import com.finogeeks.lib.applet.modules.applet_scope.chain.ScopeRequestChainParam;
import com.finogeeks.lib.applet.modules.applet_scope.chain.ScopeRequestChainResult;
import com.umeng.commonsdk.framework.UMModuleRegister;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScopeCheckAutoAuthorizeChainNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/chain/node/ScopeCheckAutoAuthorizeChainNode;", "Lcom/finogeeks/lib/applet/modules/applet_scope/chain/node/AbsScopeChainNode;", "()V", UMModuleRegister.PROCESS, "", "param", "Lcom/finogeeks/lib/applet/modules/applet_scope/chain/ScopeRequestChainParam;", "shouldAutoAuthorize", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ScopeCheckAutoAuthorizeChainNode extends AbsScopeChainNode {
    private final boolean shouldAutoAuthorize(ScopeRequestChainParam param) {
        AppConfig appConfig;
        Boolean appletAutoAuthorize = param.getFinAppInfo().getAppletAutoAuthorize();
        if (appletAutoAuthorize != null) {
            return appletAutoAuthorize.booleanValue();
        }
        FinAppEnv finAppEnv = FinAppEnv.INSTANCE;
        String appId = param.getFinAppInfo().getAppId();
        Intrinsics.checkExpressionValueIsNotNull(appId, "param.finAppInfo.appId");
        FinContext finContext = finAppEnv.getFinContext(appId);
        Boolean appletAutoAuthorize2 = (finContext == null || (appConfig = finContext.getAppConfig()) == null) ? null : appConfig.getAppletAutoAuthorize();
        return appletAutoAuthorize2 != null ? appletAutoAuthorize2.booleanValue() : param.getFinAppConfig().isAppletAutoAuthorize();
    }

    @Override // com.finogeeks.lib.applet.modules.applet_scope.chain.node.AbsScopeChainNode
    public void process(ScopeRequestChainParam param) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        if (!shouldAutoAuthorize(param)) {
            AbsScopeChainNode nextNode = getNextNode();
            if (nextNode != null) {
                nextNode.process(param);
                return;
            }
            return;
        }
        for (AppletScopeBean scopeBean : param.getScopeRequest().getRequestScopeList()) {
            scopeBean.setStatus(AppletScopeBean.Status.ALLOW);
            AppletScopeManager scopeManager = param.getScopeManager();
            Intrinsics.checkExpressionValueIsNotNull(scopeBean, "scopeBean");
            scopeManager.updateAppletScope(scopeBean);
        }
        ScopeRequestChainResult scopeRequestChainResult = new ScopeRequestChainResult();
        scopeRequestChainResult.setAllow(param.getAllow());
        IScopeRequestChainCallback chainCallback = param.getChainCallback();
        if (chainCallback != null) {
            chainCallback.onRequestDone(scopeRequestChainResult);
        }
    }
}
