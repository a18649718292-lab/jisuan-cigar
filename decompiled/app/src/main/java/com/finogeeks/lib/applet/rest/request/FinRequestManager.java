package com.finogeeks.lib.applet.rest.request;

import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.umeng.analytics.pro.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.k.j.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinRequestManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JW\u0010\u000e\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00100\b2+\b\u0002\u0010\u0015\u001a%\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002H\u00100\b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0016J1\u0010\u001a\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00100\b2\u0006\u0010\u001b\u001a\u0002H\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u001d¢\u0006\u0002\u0010\u001eJ \u0010\u001f\u001a\u00020\u000f2\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0!R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000RK\u0010\u0005\u001a2\u0012\u0004\u0012\u00020\u0004\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00070\u0006j\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007`\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/rest/request/FinRequestManager;", "", "()V", "TAG", "", "finRequestCache", "Ljava/util/HashMap;", "", "Lcom/finogeeks/lib/applet/rest/request/FinRequest;", "Lkotlin/collections/HashMap;", "getFinRequestCache", "()Ljava/util/HashMap;", "finRequestCache$delegate", "Lkotlin/Lazy;", "onRequestWithoutDuplicateFailure", "", "T", "code", "", f.U, "finRequest", com.umeng.ccg.a.z, "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "nextFinRequest", "onRequestWithoutDuplicateSuccess", WiseOpenHianalyticsData.UNION_RESULT, "callbackIntervalDelay", "", "(Lcom/finogeeks/lib/applet/rest/request/FinRequest;Ljava/lang/Object;J)V", "requestWithoutDuplicate", FLogCommonTag.REQUEST, "Lkotlin/Function0;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinRequestManager {
    static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinRequestManager.class), "finRequestCache", "getFinRequestCache()Ljava/util/HashMap;"))};
    public static final FinRequestManager c = new FinRequestManager();
    private static final Lazy b = LazyKt.lazy(a.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.k.j.b$a */
    /* JADX INFO: compiled from: FinRequestManager.kt */
    static final class a extends Lambda implements Function0<HashMap<String, List<com.finogeeks.lib.applet.rest.request.a<?>>>> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, List<com.finogeeks.lib.applet.rest.request.a<?>>> invoke() {
            return new HashMap<>();
        }
    }

    private FinRequestManager() {
    }

    private final HashMap<String, List<com.finogeeks.lib.applet.rest.request.a<?>>> a() {
        Lazy lazy = b;
        KProperty kProperty = a[0];
        return (HashMap) lazy.getValue();
    }

    public final void a(com.finogeeks.lib.applet.rest.request.a<?> finRequest, Function0<Unit> request) {
        boolean zIsEmpty;
        Intrinsics.checkParameterIsNotNull(finRequest, "finRequest");
        Intrinsics.checkParameterIsNotNull(request, "request");
        String strB = finRequest.b();
        synchronized (this) {
            FinRequestManager finRequestManager = c;
            List<com.finogeeks.lib.applet.rest.request.a<?>> arrayList = finRequestManager.a().get(strB);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                finRequestManager.a().put(strB, arrayList);
            }
            zIsEmpty = arrayList.isEmpty();
            arrayList.add(finRequest);
            FLog.d$default("FinRequestManager", "requestWithoutDuplicate key:" + strB + ", isFirstRequest:" + zIsEmpty + ", requests:" + arrayList, null, 4, null);
            Unit unit = Unit.INSTANCE;
        }
        if (zIsEmpty) {
            request.invoke();
        }
    }

    public static /* synthetic */ void a(FinRequestManager finRequestManager, com.finogeeks.lib.applet.rest.request.a aVar, Object obj, long j, int i, Object obj2) {
        if ((i & 4) != 0) {
            j = 0;
        }
        finRequestManager.a(aVar, obj, j);
    }

    public final <T> void a(com.finogeeks.lib.applet.rest.request.a<T> finRequest, T t, long j) {
        List<com.finogeeks.lib.applet.rest.request.a<?>> list;
        Intrinsics.checkParameterIsNotNull(finRequest, "finRequest");
        FLog.d$default("FinRequestManager", "onRequestWithoutDuplicateSuccess finRequest:" + finRequest, null, 4, null);
        String strB = finRequest.b();
        synchronized (this) {
            FinRequestManager finRequestManager = c;
            List<com.finogeeks.lib.applet.rest.request.a<?>> list2 = finRequestManager.a().get(strB);
            if (!TypeIntrinsics.isMutableList(list2)) {
                list2 = null;
            }
            list = list2;
            FLog.d$default("FinRequestManager", "onRequestWithoutDuplicateSuccess finRequests:" + list, null, 4, null);
            if (list != null && !list.isEmpty()) {
                list.remove(finRequest);
            }
            finRequestManager.a().remove(strB);
            FLog.d$default("FinRequestManager", "onRequestWithoutDuplicateSuccess finRequestCache:" + finRequestManager.a(), null, 4, null);
            Unit unit = Unit.INSTANCE;
        }
        FinCallback<T> finCallbackA = finRequest.a();
        if (finCallbackA != null) {
            finCallbackA.onSuccess(t);
        }
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                FinCallback<T> finCallbackA2 = ((com.finogeeks.lib.applet.rest.request.a) it.next()).a();
                if (finCallbackA2 != null) {
                    finCallbackA2.onSuccess(t);
                }
                if (j > 0) {
                    try {
                        Thread.sleep(j);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            list.clear();
        }
    }

    public static /* synthetic */ void a(FinRequestManager finRequestManager, int i, String str, com.finogeeks.lib.applet.rest.request.a aVar, Function1 function1, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            function1 = null;
        }
        finRequestManager.a(i, str, aVar, function1);
    }

    public final <T> void a(int i, String error, com.finogeeks.lib.applet.rest.request.a<T> finRequest, Function1<? super com.finogeeks.lib.applet.rest.request.a<T>, Unit> function1) {
        FinRequestManager finRequestManager;
        com.finogeeks.lib.applet.rest.request.a<?> aVar;
        Intrinsics.checkParameterIsNotNull(error, "error");
        Intrinsics.checkParameterIsNotNull(finRequest, "finRequest");
        FLog.d$default("FinRequestManager", "onRequestWithoutDuplicateFailure finRequest:" + finRequest, null, 4, null);
        String strB = finRequest.b();
        synchronized (this) {
            finRequestManager = c;
            List<com.finogeeks.lib.applet.rest.request.a<?>> list = finRequestManager.a().get(strB);
            FLog.d$default("FinRequestManager", "onRequestWithoutDuplicateFailure finRequests:" + list, null, 4, null);
            if (list != null && !list.isEmpty()) {
                list.remove(finRequest);
            }
            if (list == null || list.isEmpty()) {
                finRequestManager.a().remove(strB);
                aVar = null;
            } else {
                com.finogeeks.lib.applet.rest.request.a<?> aVar2 = list.get(0);
                if (!(aVar2 instanceof com.finogeeks.lib.applet.rest.request.a)) {
                    aVar2 = null;
                }
                aVar = aVar2;
                FLog.d$default("FinRequestManager", "onRequestWithoutDuplicateFailure nextFinRequest:" + aVar, null, 4, null);
                Unit unit = Unit.INSTANCE;
            }
        }
        FinCallback<T> finCallbackA = finRequest.a();
        if (finCallbackA != null) {
            finCallbackA.onError(i, error);
        }
        if (aVar != null) {
            if (function1 == null) {
                finRequestManager.a(i, error, aVar, null);
            } else {
                function1.invoke(aVar);
            }
        }
    }
}
