package com.finogeeks.lib.applet.modules.applet_scope.chain.node;

import android.app.Application;
import android.content.Context;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.d.filestore.h;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.applet_scope.chain.IScopeRequestChainCallback;
import com.finogeeks.lib.applet.modules.applet_scope.chain.ScopeRequestChainParam;
import com.finogeeks.lib.applet.modules.applet_scope.chain.ScopeRequestChainResult;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.p012rest.model.PrivacySetting;
import com.umeng.analytics.pro.f;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: ScopeAuthStrategyChainNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/chain/node/ScopeAuthStrategyChainNode;", "Lcom/finogeeks/lib/applet/modules/applet_scope/chain/node/AbsScopeChainNode;", "()V", "disAllowAll", "", "param", "Lcom/finogeeks/lib/applet/modules/applet_scope/chain/ScopeRequestChainParam;", UMModuleRegister.PROCESS, "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ScopeAuthStrategyChainNode extends AbsScopeChainNode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "ScopeAuthStrategyChainNode";

    /* JADX INFO: compiled from: ScopeAuthStrategyChainNode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/chain/node/ScopeAuthStrategyChainNode$Companion;", "", "()V", "TAG", "", "getNotForbiddenScope", "Ljava/util/ArrayList;", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "Lkotlin/collections/ArrayList;", f.X, "Landroid/content/Context;", "scopeRequest", "Lcom/finogeeks/lib/applet/modules/applet_scope/ScopeRequest;", "privacySetting", "Lcom/finogeeks/lib/applet/rest/model/PrivacySetting;", "appJson", "isForbiddenStrategy", "", "authDescStrategy", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final ArrayList<AppletScopeBean> getNotForbiddenScope(Context context, ScopeRequest scopeRequest, PrivacySetting privacySetting, String appJson) {
            JSONObject jSONObjectOptJSONObject;
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(scopeRequest, "scopeRequest");
            ArrayList<AppletScopeBean> requestScopeList = scopeRequest.getRequestScopeList();
            JSONObject jSONObjectOptJSONObject2 = appJson != null ? new JSONObject(appJson).optJSONObject("permission") : null;
            if (privacySetting == null && q.b(jSONObjectOptJSONObject2)) {
                Iterator<T> it = requestScopeList.iterator();
                while (it.hasNext()) {
                    ((AppletScopeBean) it.next()).setStatus(AppletScopeBean.Status.DISALLOW);
                }
                return new ArrayList<>();
            }
            for (AppletScopeBean appletScopeBean : requestScopeList) {
                String strScopeToPermissionId = AppletScopeBean.INSTANCE.scopeToPermissionId(appletScopeBean.getScope());
                String strOptString = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(appletScopeBean.getScope())) == null) ? null : jSONObjectOptJSONObject.optString("desc");
                if ((strOptString == null || strOptString.length() == 0) && privacySetting != null) {
                    strOptString = privacySetting.getPrivacyPermissionShowDesc(context, strScopeToPermissionId);
                }
                if (strOptString == null || strOptString.length() == 0) {
                    appletScopeBean.setStatus(AppletScopeBean.Status.DISALLOW);
                }
            }
            ArrayList<AppletScopeBean> arrayList = new ArrayList<>();
            for (Object obj : requestScopeList) {
                if (((AppletScopeBean) obj).getStatus() != AppletScopeBean.Status.DISALLOW) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public final boolean isForbiddenStrategy(int authDescStrategy) {
            return authDescStrategy == 2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void disAllowAll(ScopeRequestChainParam param) {
        ScopeRequestChainResult scopeRequestChainResult = new ScopeRequestChainResult();
        scopeRequestChainResult.setAllow(false);
        IScopeRequestChainCallback chainCallback = param.getChainCallback();
        if (chainCallback != null) {
            chainCallback.onRequestDone(scopeRequestChainResult);
        }
    }

    @Override // com.finogeeks.lib.applet.modules.applet_scope.chain.node.AbsScopeChainNode
    public void process(ScopeRequestChainParam param) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        int authDescStrategy = param.getFinAppConfig().getAuthDescStrategy();
        Companion companion = INSTANCE;
        if (!companion.isForbiddenStrategy(authDescStrategy)) {
            AbsScopeChainNode nextNode = getNextNode();
            if (nextNode != null) {
                nextNode.process(param);
                return;
            }
            return;
        }
        PrivacySetting privacySettingE = null;
        if (!param.getFinAppInfo().isOfflineApplet()) {
            StoreManager.a aVar = StoreManager.n;
            Context applicationContext = param.getActivity().getApplicationContext();
            if (applicationContext == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
            }
            h hVarC = StoreManager.a.a(aVar, (Application) applicationContext, false, 2, null).c();
            String appId = param.getFinAppInfo().getAppId();
            Intrinsics.checkExpressionValueIsNotNull(appId, "param.finAppInfo.appId");
            privacySettingE = hVarC.e(appId);
        }
        if (companion.getNotForbiddenScope(param.getActivity(), param.getScopeRequest(), privacySettingE, param.getFinAppInfo().getAppJson()).isEmpty()) {
            disAllowAll(param);
            return;
        }
        AbsScopeChainNode nextNode2 = getNextNode();
        if (nextNode2 != null) {
            nextNode2.process(param);
        }
    }
}
