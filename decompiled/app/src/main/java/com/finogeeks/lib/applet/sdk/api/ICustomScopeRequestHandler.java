package com.finogeeks.lib.applet.sdk.api;

import android.content.Context;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ICustomScopeRequestHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016JC\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\rH\u0016¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/ICustomScopeRequestHandler;", "", "()V", "autoWriteScopeAfterRequest", "", f.X, "Landroid/content/Context;", Performance.EntryName.APP_INFO, "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "scopeInfo", "Lcom/finogeeks/lib/applet/sdk/api/ScopeInfo;", "onScopeRequest", "scopeResult", "Lkotlin/Function1;", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean$Status;", "Lkotlin/ParameterName;", "name", "status", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class ICustomScopeRequestHandler {
    public boolean autoWriteScopeAfterRequest(Context context, FinAppInfo appInfo, ScopeInfo scopeInfo) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appInfo, "appInfo");
        Intrinsics.checkParameterIsNotNull(scopeInfo, "scopeInfo");
        return true;
    }

    public boolean onScopeRequest(Context context, FinAppInfo appInfo, ScopeInfo scopeInfo, Function1<? super AppletScopeBean.Status, Unit> scopeResult) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(appInfo, "appInfo");
        Intrinsics.checkParameterIsNotNull(scopeInfo, "scopeInfo");
        Intrinsics.checkParameterIsNotNull(scopeResult, "scopeResult");
        return false;
    }
}
