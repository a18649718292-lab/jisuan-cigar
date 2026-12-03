package com.finogeeks.lib.applet.modules.applet_scope;

import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScopeRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR!\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/ScopeRequest;", "", "()V", "alwaysRequest", "", "alwaysRequest$annotations", "getAlwaysRequest", "()Z", "setAlwaysRequest", "(Z)V", "requestScopeList", "Ljava/util/ArrayList;", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "Lkotlin/collections/ArrayList;", "getRequestScopeList", "()Ljava/util/ArrayList;", "addScope", "scopeBean", "scope", "", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ScopeRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ArrayList<String> defaultAlwaysRequestScopeNames = CollectionsKt.arrayListOf(AppletScopeBean.SCOPE_USERINFO, AppletScopeBean.SCOPE_PHONE_NUMBER);
    private boolean alwaysRequest;
    private final ArrayList<AppletScopeBean> requestScopeList = new ArrayList<>();

    /* JADX INFO: compiled from: ScopeRequest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/ScopeRequest$Companion;", "", "()V", "defaultAlwaysRequestScopeNames", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getDefaultAlwaysRequestScopeNames", "()Ljava/util/ArrayList;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final ArrayList<String> getDefaultAlwaysRequestScopeNames() {
            return ScopeRequest.defaultAlwaysRequestScopeNames;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Deprecated(message = "此属性本来用于针对用户信息权限的弹窗规则,现已废弃;统一使用defaultAlwaysRequestScopeNames属性来控制用户信息权限的弹窗规则,。")
    public static /* synthetic */ void alwaysRequest$annotations() {
    }

    public final ScopeRequest addScope(AppletScopeBean scopeBean) {
        Intrinsics.checkParameterIsNotNull(scopeBean, "scopeBean");
        this.requestScopeList.add(scopeBean);
        return this;
    }

    public final boolean getAlwaysRequest() {
        return this.alwaysRequest;
    }

    public final ArrayList<AppletScopeBean> getRequestScopeList() {
        return this.requestScopeList;
    }

    public final void setAlwaysRequest(boolean z) {
        this.alwaysRequest = z;
    }

    public final ScopeRequest addScope(String scope) {
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        AppletScopeBean bean = AppletScopeBean.INSTANCE.getBean(scope);
        if (bean != null) {
            this.requestScopeList.add(bean);
        }
        return this;
    }
}
