package com.finogeeks.lib.applet.modules.applet_scope.factory;

import android.content.Context;
import android.view.View;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;

/* JADX INFO: compiled from: ScopeDialogCustomHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0014\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007J\u0006\u0010\u0015\u001a\u00020\tJ \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J \u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J \u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\"\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R7\u0010\u0003\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000fX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/factory/ScopeDialogCustomHandler;", "", "()V", "allowInvoker", "Lkotlin/Function1;", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean$Status;", "Lkotlin/ParameterName;", "name", "status", "", "getAllowInvoker$finapplet_release", "()Lkotlin/jvm/functions/Function1;", "setAllowInvoker$finapplet_release", "(Lkotlin/jvm/functions/Function1;)V", "denyInvoker", "Lkotlin/Function0;", "getDenyInvoker$finapplet_release", "()Lkotlin/jvm/functions/Function0;", "setDenyInvoker$finapplet_release", "(Lkotlin/jvm/functions/Function0;)V", "allow", "deny", "isHideButton", "", f.X, "Landroid/content/Context;", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "scope", "Lcom/finogeeks/lib/applet/modules/applet_scope/bean/AppletScopeBean;", "isHideLocationScopeOption", "isHideTitleAndDescription", "onCustomView", "Landroid/view/View;", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class ScopeDialogCustomHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "ScopeDialogCustomHandler";
    public /* synthetic */ Function1<? super AppletScopeBean.Status, Unit> allowInvoker;
    public /* synthetic */ Function0<Unit> denyInvoker;

    /* JADX INFO: compiled from: ScopeDialogCustomHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/factory/ScopeDialogCustomHandler$Companion;", "", "()V", "TAG", "", "getInstance", "Lcom/finogeeks/lib/applet/modules/applet_scope/factory/ScopeDialogCustomHandler;", "className", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final ScopeDialogCustomHandler getInstance(String className) {
            if (className == null) {
                return null;
            }
            try {
                if (className.length() == 0) {
                    return null;
                }
                Object objNewInstance = Class.forName(className).newInstance();
                if (objNewInstance != null) {
                    return (ScopeDialogCustomHandler) objNewInstance;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.modules.applet_scope.factory.ScopeDialogCustomHandler");
            } catch (Exception e) {
                e.printStackTrace();
                FLog.e$default(ScopeDialogCustomHandler.TAG, "class " + className + " error", null, 4, null);
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.applet_scope.factory.ScopeDialogCustomHandler$allow$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScopeDialogCustomHandler.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    final /* synthetic */ class AnonymousClass1 extends MutablePropertyReference0 {
        AnonymousClass1(ScopeDialogCustomHandler scopeDialogCustomHandler) {
            super(scopeDialogCustomHandler);
        }

        @Override // kotlin.reflect.KProperty0
        public Object get() {
            return ((ScopeDialogCustomHandler) this.receiver).getAllowInvoker$finapplet_release();
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public String getName() {
            return "allowInvoker";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(ScopeDialogCustomHandler.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public String getSignature() {
            return "getAllowInvoker$finapplet_release()Lkotlin/jvm/functions/Function1;";
        }

        @Override // kotlin.reflect.KMutableProperty0
        public void set(Object obj) {
            ((ScopeDialogCustomHandler) this.receiver).setAllowInvoker$finapplet_release((Function1) obj);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.applet_scope.factory.ScopeDialogCustomHandler$deny$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScopeDialogCustomHandler.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    final /* synthetic */ class C03001 extends MutablePropertyReference0 {
        C03001(ScopeDialogCustomHandler scopeDialogCustomHandler) {
            super(scopeDialogCustomHandler);
        }

        @Override // kotlin.reflect.KProperty0
        public Object get() {
            return ((ScopeDialogCustomHandler) this.receiver).getDenyInvoker$finapplet_release();
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public String getName() {
            return "denyInvoker";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(ScopeDialogCustomHandler.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public String getSignature() {
            return "getDenyInvoker$finapplet_release()Lkotlin/jvm/functions/Function0;";
        }

        @Override // kotlin.reflect.KMutableProperty0
        public void set(Object obj) {
            ((ScopeDialogCustomHandler) this.receiver).setDenyInvoker$finapplet_release((Function0) obj);
        }
    }

    public static /* synthetic */ void allow$default(ScopeDialogCustomHandler scopeDialogCustomHandler, AppletScopeBean.Status status, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: allow");
        }
        if ((i & 1) != 0) {
            status = null;
        }
        scopeDialogCustomHandler.allow(status);
    }

    @JvmStatic
    public static final ScopeDialogCustomHandler getInstance(String str) {
        return INSTANCE.getInstance(str);
    }

    public final void allow() {
        allow$default(this, null, 1, null);
    }

    public final void allow(AppletScopeBean.Status status) {
        Function1<? super AppletScopeBean.Status, Unit> function1 = this.allowInvoker;
        if (function1 != null) {
            if (function1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("allowInvoker");
            }
            function1.invoke(status);
        }
    }

    public final void deny() {
        Function0<Unit> function0 = this.denyInvoker;
        if (function0 != null) {
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("denyInvoker");
            }
            function0.invoke();
        }
    }

    public final Function1<AppletScopeBean.Status, Unit> getAllowInvoker$finapplet_release() {
        Function1 function1 = this.allowInvoker;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("allowInvoker");
        }
        return function1;
    }

    public final Function0<Unit> getDenyInvoker$finapplet_release() {
        Function0<Unit> function0 = this.denyInvoker;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("denyInvoker");
        }
        return function0;
    }

    public boolean isHideButton(Context context, FinAppInfo finAppInfo, AppletScopeBean scope) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        return false;
    }

    public boolean isHideLocationScopeOption(Context context, FinAppInfo finAppInfo, AppletScopeBean scope) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        return false;
    }

    public boolean isHideTitleAndDescription(Context context, FinAppInfo finAppInfo, AppletScopeBean scope) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        return false;
    }

    public View onCustomView(Context context, FinAppInfo finAppInfo, AppletScopeBean scope) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        return null;
    }

    public final void setAllowInvoker$finapplet_release(Function1<? super AppletScopeBean.Status, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(function1, "<set-?>");
        this.allowInvoker = function1;
    }

    public final void setDenyInvoker$finapplet_release(Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(function0, "<set-?>");
        this.denyInvoker = function0;
    }
}
