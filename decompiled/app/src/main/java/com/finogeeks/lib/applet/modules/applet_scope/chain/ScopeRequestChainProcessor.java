package com.finogeeks.lib.applet.modules.applet_scope.chain;

import com.finogeeks.lib.applet.modules.applet_scope.chain.node.AbsScopeChainNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScopeRequestChainProcessor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/chain/ScopeRequestChainProcessor;", "", "()V", "firstNode", "Lcom/finogeeks/lib/applet/modules/applet_scope/chain/node/AbsScopeChainNode;", "addNode", "", "node", "start", "param", "Lcom/finogeeks/lib/applet/modules/applet_scope/chain/ScopeRequestChainParam;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ScopeRequestChainProcessor {
    private AbsScopeChainNode firstNode;

    public final void addNode(AbsScopeChainNode node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        AbsScopeChainNode absScopeChainNode = this.firstNode;
        if (absScopeChainNode == null) {
            this.firstNode = node;
        } else if (absScopeChainNode != null) {
            absScopeChainNode.setNextNode$finapplet_release(node);
        }
    }

    public final void start(ScopeRequestChainParam param) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        AbsScopeChainNode absScopeChainNode = this.firstNode;
        if (absScopeChainNode != null) {
            absScopeChainNode.process(param);
        }
    }
}
