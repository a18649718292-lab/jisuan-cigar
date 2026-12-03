package com.finogeeks.lib.applet.sdk.p013event.helper;

import android.view.View;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.finogeeks.lib.applet.l.event.FinEventSigner;
import com.finogeeks.lib.applet.main.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.sdk.p013event.handler.ExtFinEventHandler;
import com.finogeeks.lib.applet.sdk.p013event.handler.FinEventHandler;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.event.helper.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: RealFinEventHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J2\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0011J<\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0011J<\u0010\u0019\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0011J\u000e\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0005J>\u0010\u001d\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0015\u001a\u00020\u00112\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 J0\u0010!\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0015\u001a\u00020\u0011J\u000e\u0010$\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0005R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/event/helper/RealFinEventHelper;", "", "()V", "extFinEventHandlers", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/finogeeks/lib/applet/sdk/event/handler/ExtFinEventHandler;", "getExtFinEventHandlers", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "extFinEventHandlers$delegate", "Lkotlin/Lazy;", "checkStackTrace", "", "customInvoke", "", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "event", "", "any", "eventHandler", "Lcom/finogeeks/lib/applet/sdk/event/handler/FinEventHandler;", "sign", "invoke", "params", "callbackId", "publish", "viewIds", "registerExtFinEventHandler", "handler", "sendToPageJSBridge", "", "extra", "Lorg/json/JSONObject;", "sendToServiceJSBridge", "viewId", "", "unregisterExtFinEventHandler", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class RealFinEventHelper {
    static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RealFinEventHelper.class), "extFinEventHandlers", "getExtFinEventHandlers()Ljava/util/concurrent/CopyOnWriteArrayList;"))};
    public static final RealFinEventHelper c = new RealFinEventHelper();
    private static final Lazy b = LazyKt.lazy(a.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.sdk.event.helper.b$a */
    /* JADX INFO: compiled from: RealFinEventHelper.kt */
    static final class a extends Lambda implements Function0<CopyOnWriteArrayList<ExtFinEventHandler>> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CopyOnWriteArrayList<ExtFinEventHandler> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    }

    private RealFinEventHelper() {
    }

    private final boolean a() {
        Thread threadCurrentThread = Thread.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        StackTraceElement[] stack = threadCurrentThread.getStackTrace();
        Intrinsics.checkExpressionValueIsNotNull(stack, "stack");
        for (StackTraceElement it : stack) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            String className = it.getClassName();
            Intrinsics.checkExpressionValueIsNotNull(className, "it.className");
            if (StringsKt.startsWith$default(className, "com.finogeeks.mop.plugins", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final CopyOnWriteArrayList<ExtFinEventHandler> b() {
        Lazy lazy = b;
        KProperty kProperty = a[0];
        return (CopyOnWriteArrayList) lazy.getValue();
    }

    public final /* synthetic */ void b(ExtFinEventHandler handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        if (a()) {
            b().remove(handler);
        }
    }

    public final /* synthetic */ void a(ExtFinEventHandler handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        if (a()) {
            b().add(handler);
        }
    }

    public final /* synthetic */ void a(Host host, String event, String str, String str2, FinEventHandler finEventHandler, String sign) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(sign, "sign");
        if (!Intrinsics.areEqual(sign, FinEventSigner.c.a(event, str, str2))) {
            return;
        }
        for (ExtFinEventHandler extFinEventHandler : b()) {
            if (extFinEventHandler.getHostId() == host.hashCode()) {
                extFinEventHandler.invoke(event, str, str2, finEventHandler);
                return;
            }
        }
    }

    public final /* synthetic */ void a(Host host, String event, Object obj, FinEventHandler finEventHandler, String sign) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(sign, "sign");
        if (!Intrinsics.areEqual(sign, FinEventSigner.c.a(event, obj))) {
            return;
        }
        for (ExtFinEventHandler extFinEventHandler : b()) {
            if (extFinEventHandler.getHostId() == host.hashCode()) {
                extFinEventHandler.customInvoke(event, obj, finEventHandler);
                return;
            }
        }
    }

    public final /* synthetic */ void a(Host host, String event, String str, int i, String sign) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(sign, "sign");
        if (!Intrinsics.areEqual(sign, FinEventSigner.c.a(event, str, i))) {
            return;
        }
        HostBase.sendToServiceJSBridge$default(host, event, str, Integer.valueOf(i), null, 8, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    public final /* synthetic */ void a(Host host, String event, String str, int[] iArr, String sign, JSONObject jSONObject) {
        Fragment fragmentFindFragmentByTag;
        View view;
        ViewParent parent;
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(sign, "sign");
        if (!Intrinsics.areEqual(sign, FinEventSigner.c.a(event, str, iArr))) {
            return;
        }
        String strOptString = jSONObject != null ? jSONObject.optString("mapId") : null;
        if (strOptString != null && strOptString.length() > 0) {
            FragmentManager supportFragmentManager = host.getF0().getSupportFragmentManager();
            if (supportFragmentManager == null || (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(strOptString)) == null || (view = fragmentFindFragmentByTag.getView()) == null) {
                return;
            }
            Intrinsics.checkExpressionValueIsNotNull(view, "host.activity.supportFra…ag(mapId)?.view ?: return");
            ViewParent parent2 = view.getParent();
            do {
                if (parent2 == null) {
                    parent = null;
                } else {
                    parent = parent2.getParent();
                    if (parent != null) {
                        parent2 = parent;
                    } else {
                        parent = null;
                    }
                }
                if (parent == null) {
                    return;
                }
            } while (!(parent2 instanceof PageCore));
            if (parent2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.page.PageCore");
            }
            PageCore.a((PageCore) parent2, event, str, null, null, 12, null);
            return;
        }
        f b2 = host.getB();
        if (b2 != null) {
            b2.a(event, str, iArr);
        }
    }
}
