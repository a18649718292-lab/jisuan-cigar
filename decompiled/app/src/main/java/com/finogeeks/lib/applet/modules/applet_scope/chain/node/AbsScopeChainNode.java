package com.finogeeks.lib.applet.modules.applet_scope.chain.node;

import com.finogeeks.lib.applet.modules.applet_scope.chain.IScopeRequestChainCallback;
import com.finogeeks.lib.applet.modules.applet_scope.chain.ScopeRequestChainParam;
import com.finogeeks.lib.applet.modules.applet_scope.chain.ScopeRequestChainResult;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.umeng.commonsdk.framework.UMModuleRegister;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbsScopeChainNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&R(\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/chain/node/AbsScopeChainNode;", "", "()V", "value", "nextNode", "getNextNode", "()Lcom/finogeeks/lib/applet/modules/applet_scope/chain/node/AbsScopeChainNode;", "setNextNode$finapplet_release", "(Lcom/finogeeks/lib/applet/modules/applet_scope/chain/node/AbsScopeChainNode;)V", "callbackOrNext", "", "param", "Lcom/finogeeks/lib/applet/modules/applet_scope/chain/ScopeRequestChainParam;", WiseOpenHianalyticsData.UNION_RESULT, "Lcom/finogeeks/lib/applet/modules/applet_scope/chain/ScopeRequestChainResult;", UMModuleRegister.PROCESS, "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class AbsScopeChainNode {
    private AbsScopeChainNode nextNode;

    public final void callbackOrNext(ScopeRequestChainParam param, ScopeRequestChainResult result) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(result, "result");
        AbsScopeChainNode absScopeChainNode = this.nextNode;
        if (absScopeChainNode != null) {
            if (absScopeChainNode != null) {
                absScopeChainNode.process(param);
            }
        } else {
            IScopeRequestChainCallback chainCallback = param.getChainCallback();
            if (chainCallback != null) {
                chainCallback.onRequestDone(result);
            }
        }
    }

    public final AbsScopeChainNode getNextNode() {
        return this.nextNode;
    }

    public abstract void process(ScopeRequestChainParam param);

    public final void setNextNode$finapplet_release(AbsScopeChainNode absScopeChainNode) {
        AbsScopeChainNode absScopeChainNode2 = this.nextNode;
        if (absScopeChainNode2 == null) {
            this.nextNode = absScopeChainNode;
        } else if (absScopeChainNode2 != null) {
            absScopeChainNode2.setNextNode$finapplet_release(absScopeChainNode);
        }
    }
}
