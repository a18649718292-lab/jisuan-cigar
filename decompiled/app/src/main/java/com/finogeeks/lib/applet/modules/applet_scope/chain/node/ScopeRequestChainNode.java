package com.finogeeks.lib.applet.modules.applet_scope.chain.node;

import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeDialogHelper;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.applet_scope.callback.AppletScopeRequestCallback;
import com.finogeeks.lib.applet.modules.applet_scope.chain.ScopeRequestChainParam;
import com.finogeeks.lib.applet.modules.applet_scope.chain.ScopeRequestChainResult;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScopeRequestChainNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J&\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/chain/node/ScopeRequestChainNode;", "Lcom/finogeeks/lib/applet/modules/applet_scope/chain/node/AbsScopeChainNode;", "()V", "enablePreRequest", "", "getEnablePreRequest", "()Z", "setEnablePreRequest", "(Z)V", UMModuleRegister.PROCESS, "", "param", "Lcom/finogeeks/lib/applet/modules/applet_scope/chain/ScopeRequestChainParam;", "setScopeDialogCallback", "helper", "Lcom/finogeeks/lib/applet/modules/applet_scope/AppletScopeDialogHelper;", "iterator", "", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ScopeRequestChainNode extends AbsScopeChainNode {
    private static final String TAG = "ScopeRequestChainNode";
    private boolean enablePreRequest = true;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.applet_scope.chain.node.ScopeRequestChainNode$setScopeDialogCallback$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScopeRequestChainNode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"com/finogeeks/lib/applet/modules/applet_scope/chain/node/ScopeRequestChainNode$setScopeDialogCallback$1", "Lcom/finogeeks/lib/applet/modules/applet_scope/callback/AppletScopeRequestCallback;", "allow", "", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class AnonymousClass1 implements AppletScopeRequestCallback {
        final /* synthetic */ Iterator $iterator;
        final /* synthetic */ ScopeRequestChainParam $param;

        AnonymousClass1(ScopeRequestChainParam scopeRequestChainParam, Iterator it) {
            this.$param = scopeRequestChainParam;
            this.$iterator = it;
        }

        @Override // com.finogeeks.lib.applet.modules.applet_scope.callback.AppletScopeRequestCallback
        public void allow(boolean allow) {
            ScopeRequestChainParam scopeRequestChainParam = this.$param;
            scopeRequestChainParam.setAllow(scopeRequestChainParam.getAllow() && allow);
            if (!this.$iterator.hasNext()) {
                ScopeRequestChainResult scopeRequestChainResult = new ScopeRequestChainResult();
                scopeRequestChainResult.setAllow(this.$param.getAllow());
                ScopeRequestChainNode.this.callbackOrNext(this.$param, scopeRequestChainResult);
            } else {
                final AppletScopeDialogHelper appletScopeDialogHelper = (AppletScopeDialogHelper) this.$iterator.next();
                if (ScopeRequestChainNode.this.getEnablePreRequest()) {
                    this.$param.getScopeManager().preRequestAuth(new String[]{appletScopeDialogHelper.getScopeString()}, new Function1<Boolean, Unit>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.chain.node.ScopeRequestChainNode$setScopeDialogCallback$1$allow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            invoke(bool.booleanValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean z) {
                            if (z) {
                                appletScopeDialogHelper.show();
                                return;
                            }
                            ScopeRequestChainResult scopeRequestChainResult2 = new ScopeRequestChainResult();
                            scopeRequestChainResult2.setAllow(false);
                            ScopeRequestChainNode.AnonymousClass1 anonymousClass1 = this.this$0;
                            ScopeRequestChainNode.this.callbackOrNext(anonymousClass1.$param, scopeRequestChainResult2);
                        }
                    });
                } else {
                    appletScopeDialogHelper.show();
                }
            }
        }
    }

    private final void setScopeDialogCallback(ScopeRequestChainParam param, AppletScopeDialogHelper helper, Iterator<AppletScopeDialogHelper> iterator) {
        helper.setRequestCallback(new AnonymousClass1(param, iterator));
    }

    public final boolean getEnablePreRequest() {
        return this.enablePreRequest;
    }

    @Override // com.finogeeks.lib.applet.modules.applet_scope.chain.node.AbsScopeChainNode
    public void process(final ScopeRequestChainParam param) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        ArrayList<AppletScopeDialogHelper> arrayList = new ArrayList();
        ArrayList<AppletScopeBean> requestScopeList = param.getScopeRequest().getRequestScopeList();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(requestScopeList, 10));
        Iterator<T> it = requestScopeList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new AppletScopeDialogHelper(param.getActivity(), param.getFinAppInfo(), param.getFinAppConfig(), param.getScopeManager(), (AppletScopeBean) it.next(), null));
        }
        arrayList.addAll(arrayList2);
        Iterator<AppletScopeDialogHelper> it2 = arrayList.iterator();
        Intrinsics.checkExpressionValueIsNotNull(it2, "dialogHelperList.iterator()");
        for (AppletScopeDialogHelper dialogHelper : arrayList) {
            Intrinsics.checkExpressionValueIsNotNull(dialogHelper, "dialogHelper");
            setScopeDialogCallback(param, dialogHelper, it2);
        }
        AppletScopeDialogHelper next = it2.next();
        Intrinsics.checkExpressionValueIsNotNull(next, "helperIterator.next()");
        final AppletScopeDialogHelper appletScopeDialogHelper = next;
        if (this.enablePreRequest) {
            param.getScopeManager().preRequestAuth(new String[]{appletScopeDialogHelper.getScopeString()}, new Function1<Boolean, Unit>() { // from class: com.finogeeks.lib.applet.modules.applet_scope.chain.node.ScopeRequestChainNode.process.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    if (z) {
                        appletScopeDialogHelper.show();
                        return;
                    }
                    ScopeRequestChainResult scopeRequestChainResult = new ScopeRequestChainResult();
                    scopeRequestChainResult.setAllow(false);
                    ScopeRequestChainNode.this.callbackOrNext(param, scopeRequestChainResult);
                }
            });
        } else {
            appletScopeDialogHelper.show();
        }
    }

    public final void setEnablePreRequest(boolean z) {
        this.enablePreRequest = z;
    }
}
