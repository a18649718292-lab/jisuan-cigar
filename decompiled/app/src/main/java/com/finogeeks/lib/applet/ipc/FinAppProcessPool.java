package com.finogeeks.lib.applet.ipc;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.PreLaunchService;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.utils.p0;
import com.huawei.hms.network.embedded.q2;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppProcessPool.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0010H\u0002J\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0004J\u001a\u0010\"\u001a\u0004\u0018\u00010\u00102\u0006\u0010#\u001a\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\u001aJ\u0010\u0010%\u001a\u0004\u0018\u00010\u00102\u0006\u0010!\u001a\u00020\u0004J\u0010\u0010&\u001a\u0004\u0018\u00010\u00102\u0006\u0010'\u001a\u00020\u0004J\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100)J \u0010*\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010+\u001a\u00020\u001a2\b\u0010,\u001a\u0004\u0018\u00010\u0004J\u0006\u0010-\u001a\u00020\u0017J\u0010\u0010.\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0010H\u0002J\u000e\u0010.\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0004J\u0016\u0010/\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0014J\u0016\u00101\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0014J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\u000e\u00102\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0010J\u000e\u00103\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0010J\u000e\u00104\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u0004J\u000e\u00105\u001a\u00020\u00172\u0006\u00106\u001a\u000207J\u0016\u00108\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0004J\u000e\u0010:\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u0011\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/finogeeks/lib/applet/ipc/FinAppProcessPool;", "", "()V", "APP_HOME", "", "MAIN_HOME", "PROCESS_CREATE_DELAY_TIME", "", "TAG", "currentAppId", "getCurrentAppId$finapplet_release", "()Ljava/lang/String;", "setCurrentAppId$finapplet_release", "(Ljava/lang/String;)V", "finAppProcessMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "mainMiniAppMap", "Ljava/util/LinkedHashMap;", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "Lkotlin/collections/LinkedHashMap;", "addFinAppProcess", "", "finAppProcess", "preLaunchService", "", "finishAndRemoveTask", UMModuleRegister.PROCESS, "getAppTaskByActivityName", "Landroid/app/ActivityManager$AppTask;", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "activityName", "getFinAppProcess", "appId", "checkProcessExisted", "getFinAppProcessByActivityName", "getFinAppProcessByCodeId", "codeId", "getFinAppProcesses", "", "getHomeActivityClassName", "isSingleProcess", "fromAppId", "killAllFinAppProcesses", "killFinAppProcess", "onActivityCreate", q2.b, "onActivityDestroy", "removeFinAppProcess", "removeFinAppProcessCache", "setCurrentAppId", "syncFinAppProcesses", "application", "Landroid/app/Application;", "updateAppId", "newAppId", "updateFinAppProcess", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppProcessPool {
    private static String c;
    public static final FinAppProcessPool d = new FinAppProcessPool();
    private static final ConcurrentHashMap<String, FinAppProcess> a = new ConcurrentHashMap<>();
    private static final LinkedHashMap<String, WeakReference<Activity>> b = new LinkedHashMap<>();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.e$a */
    /* JADX INFO: compiled from: FinAppProcessPool.kt */
    static final class a extends Lambda implements Function1<Map.Entry<String, FinAppProcess>, Boolean> {
        final /* synthetic */ FinAppProcess b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(FinAppProcess finAppProcess) {
            super(1);
            this.b = finAppProcess;
        }

        public final boolean a(Map.Entry<String, FinAppProcess> entry) {
            Intrinsics.checkParameterIsNotNull(entry, "entry");
            return entry.getValue().getB() == this.b.getB();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Map.Entry<String, FinAppProcess> entry) {
            return Boolean.valueOf(a(entry));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.e$b */
    /* JADX INFO: compiled from: FinAppProcessPool.kt */
    static final class b implements Runnable {
        public static final b b = new b();

        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FinAppProcessPool.d.d();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.e$c */
    /* JADX INFO: compiled from: FinAppProcessPool.kt */
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ ArrayList d;
        final /* synthetic */ Ref.ObjectRef e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i, String str, ArrayList arrayList, Ref.ObjectRef objectRef) {
            super(0);
            this.b = i;
            this.c = str;
            this.d = arrayList;
            this.e = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object, java.lang.String] */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i = this.b;
            for (int i2 = 0; i2 < i; i2++) {
                ?? r2 = this.c + i2;
                if (!this.d.contains(r2)) {
                    this.e.element = r2;
                    return;
                }
            }
        }
    }

    private FinAppProcessPool() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        Application application$finapplet_release;
        ArrayList arrayList;
        Class<PreLaunchService.PreLaunchService0> cls;
        Object next;
        String name;
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        if (finAppConfig == null || !finAppConfig.isEnablePreNewProcess() || (application$finapplet_release = FinAppClient.INSTANCE.getApplication$finapplet_release()) == null) {
            return;
        }
        Object systemService = application$finapplet_release.getSystemService(q2.b);
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            arrayList = null;
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo != null) {
                    String processName = runningAppProcessInfo.processName;
                    if (FinAppProcess.INSTANCE.a(processName)) {
                        ConcurrentHashMap<String, FinAppProcess> concurrentHashMap = a;
                        if (!concurrentHashMap.isEmpty()) {
                            Iterator<Map.Entry<String, FinAppProcess>> it = concurrentHashMap.entrySet().iterator();
                            do {
                                if (it.hasNext()) {
                                }
                            } while (it.next().getValue().getB() != runningAppProcessInfo.pid);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            if (arrayList != null) {
                                Intrinsics.checkExpressionValueIsNotNull(processName, "processName");
                                arrayList.add(Character.valueOf(StringsKt.last(processName)));
                            }
                        }
                        FLog.d$default("FinAppProcessPool", "preLaunchService a pre created process already exists", null, 4, null);
                        return;
                    }
                    continue;
                }
            }
        } else {
            arrayList = null;
        }
        Integer numValueOf = arrayList != null ? Integer.valueOf(arrayList.size()) : null;
        if (numValueOf == null || numValueOf.intValue() < 1) {
            cls = PreLaunchService.PreLaunchService0.class;
        } else if (numValueOf.intValue() < finAppConfig.getMaxRunningApplet()) {
            Iterator<T> it2 = PreLaunchService.c.a().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                Class cls2 = (Class) next;
                if (arrayList == null) {
                    Intrinsics.throwNpe();
                }
                name = cls2.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "serviceCls.name");
            } while (!(!arrayList.contains(Character.valueOf(StringsKt.last(name)))));
            cls = (Class) next;
        } else {
            cls = null;
        }
        if (cls == null) {
            return;
        }
        String simpleName = cls.getClass().getSimpleName();
        try {
            application$finapplet_release.startService(new Intent(application$finapplet_release, cls));
            FLog.d$default("FinAppProcessPool", "preLaunchService " + simpleName, null, 4, null);
        } catch (Exception e) {
            FLog.e("FinAppProcessPool", "preLaunchService " + simpleName, e);
        }
    }

    private final void e(FinAppProcess finAppProcess) {
        Activity activity;
        String f = finAppProcess.getF();
        if (finAppProcess.getM()) {
            LinkedHashMap<String, WeakReference<Activity>> linkedHashMap = b;
            WeakReference<Activity> weakReference = linkedHashMap.get(f);
            if (weakReference != null && (activity = weakReference.get()) != null) {
                activity.finish();
            }
            linkedHashMap.remove(f);
        } else {
            d(finAppProcess);
            Process.killProcess(finAppProcess.getB());
        }
        a.remove(f);
    }

    public final void b(String appId, Activity activity) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        LinkedHashMap<String, WeakReference<Activity>> linkedHashMap = b;
        WeakReference<Activity> weakReference = linkedHashMap.get(appId);
        if (Intrinsics.areEqual(activity, weakReference != null ? weakReference.get() : null)) {
            linkedHashMap.remove(appId);
            a.remove(appId);
        }
    }

    public final void c(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        FLog.d$default("FinAppProcessPool", "updateFinAppProcess : " + finAppProcess, null, 4, null);
        a.put(finAppProcess.getF(), finAppProcess);
    }

    public final String a() {
        return c;
    }

    public final void a(FinAppProcess finAppProcess, boolean z) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        FLog.d$default("FinAppProcessPool", "addFinAppProcess : " + finAppProcess, null, 4, null);
        String f = finAppProcess.getF();
        c = f;
        boolean m = finAppProcess.getM();
        if (!m) {
            ConcurrentHashMap<String, FinAppProcess> concurrentHashMap = a;
            Set<Map.Entry<String, FinAppProcess>> setEntrySet = concurrentHashMap.entrySet();
            Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "finAppProcessMap.entries");
            CollectionsKt.removeAll(setEntrySet, new a(finAppProcess));
            FinAppProcess finAppProcess2 = concurrentHashMap.get(f);
            if (finAppProcess2 != null && finAppProcess2.getB() != finAppProcess.getB() && !finAppProcess2.getM()) {
                e(finAppProcess2);
            }
        }
        a.put(f, finAppProcess);
        FinAppAIDLRouter.h.c(finAppProcess);
        if (!z || m) {
            return;
        }
        f1.a().postDelayed(b.b, 3000L);
    }

    /* JADX WARN: Code duplicated, block: B:76:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:? A[LOOP:2: B:24:0x0077->B:86:?, LOOP_END, SYNTHETIC] */
    public final void c() {
        boolean z;
        Application application$finapplet_release = FinAppClient.INSTANCE.getApplication$finapplet_release();
        if (application$finapplet_release != null) {
            Object systemService = application$finapplet_release.getSystemService(q2.b);
            if (systemService != null) {
                ActivityManager activityManager = (ActivityManager) systemService;
                ConcurrentHashMap<String, FinAppProcess> concurrentHashMap = a;
                ArrayList arrayList = new ArrayList(concurrentHashMap.size());
                Iterator<Map.Entry<String, FinAppProcess>> it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getValue());
                }
                List<FinAppProcess> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                try {
                    List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
                    Intrinsics.checkExpressionValueIsNotNull(appTasks, "manager.appTasks");
                    for (ActivityManager.AppTask appTask : CollectionsKt.reversed(appTasks)) {
                        try {
                            if (!mutableList.isEmpty() && (!(mutableList instanceof Collection) || !mutableList.isEmpty())) {
                                ActivityManager.RecentTaskInfo taskInfo = null;
                                for (FinAppProcess finAppProcess : mutableList) {
                                    if (!finAppProcess.getL()) {
                                        if (taskInfo == null) {
                                            Intrinsics.checkExpressionValueIsNotNull(appTask, "appTask");
                                            taskInfo = appTask.getTaskInfo();
                                        }
                                        int c2 = finAppProcess.getC();
                                        if (taskInfo == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        if (c2 == taskInfo.id) {
                                            mutableList.remove(finAppProcess);
                                            z = true;
                                        }
                                        if (z) {
                                            appTask.finishAndRemoveTask();
                                            break;
                                        }
                                    }
                                    z = false;
                                    if (z) {
                                        appTask.finishAndRemoveTask();
                                        break;
                                        break;
                                    }
                                }
                            }
                        } catch (Exception e) {
                            FLog.e("FinAppProcessPool", "killAllFinAppProcesses", e);
                        }
                    }
                } catch (Exception e2) {
                    FLog.e("FinAppProcessPool", "killAllFinAppProcesses", e2);
                }
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
                if (runningAppProcesses != null) {
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                        if (FinAppProcess.INSTANCE.a(runningAppProcessInfo.processName)) {
                            Process.killProcess(runningAppProcessInfo.pid);
                        }
                    }
                }
                a.clear();
                Iterator<Map.Entry<String, WeakReference<Activity>>> it2 = b.entrySet().iterator();
                while (it2.hasNext()) {
                    Activity activity = it2.next().getValue().get();
                    if (activity != null) {
                        activity.finish();
                    }
                }
                b.clear();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
        }
    }

    public final void b(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        a.remove(finAppProcess.getF());
    }

    public final FinAppProcess b(String codeId) {
        Intrinsics.checkParameterIsNotNull(codeId, "codeId");
        StringBuilder sb = new StringBuilder("getFinAppProcessByCodeId codeId :");
        sb.append(codeId);
        sb.append(", ");
        ConcurrentHashMap<String, FinAppProcess> concurrentHashMap = a;
        sb.append(concurrentHashMap);
        FLog.d$default("FinAppProcessPool", sb.toString(), null, 4, null);
        Application application$finapplet_release = FinAppClient.INSTANCE.getApplication$finapplet_release();
        if (application$finapplet_release == null) {
            return null;
        }
        Iterator<Map.Entry<String, FinAppProcess>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            FinAppProcess value = it.next().getValue();
            if (Intrinsics.areEqual(value.getE(), codeId)) {
                if (p0.a(application$finapplet_release, value.getB())) {
                    return value;
                }
                FLog.d$default("FinAppProcessPool", "getFinAppProcessByCodeId :" + value + " is not exist", null, 4, null);
                it.remove();
                return null;
            }
        }
        return null;
    }

    public final List<FinAppProcess> b() {
        ConcurrentHashMap<String, FinAppProcess> concurrentHashMap = a;
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        Iterator<Map.Entry<String, FinAppProcess>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    public final void a(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        FLog.d$default("FinAppProcessPool", "removeFinAppProcess : " + finAppProcess, null, 4, null);
        String f = finAppProcess.getF();
        ConcurrentHashMap<String, FinAppProcess> concurrentHashMap = a;
        FinAppProcess finAppProcess2 = concurrentHashMap.get(f);
        if (finAppProcess2 != null) {
            Intrinsics.checkExpressionValueIsNotNull(finAppProcess2, "finAppProcessMap[appId] ?: return");
            if (finAppProcess2.getB() == finAppProcess.getB() && finAppProcess2.getC() == finAppProcess.getC() && Intrinsics.areEqual(finAppProcess2.getD(), finAppProcess.getD()) && Intrinsics.areEqual(finAppProcess2.getF(), f) && finAppProcess2.getP() == finAppProcess.getP()) {
                concurrentHashMap.remove(f);
            }
        }
    }

    public final void a(String appId, Activity activity) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        b.put(appId, new WeakReference<>(activity));
    }

    public static /* synthetic */ FinAppProcess a(FinAppProcessPool finAppProcessPool, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return finAppProcessPool.a(str, z);
    }

    public final FinAppProcess a(String appId, boolean z) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        StringBuilder sb = new StringBuilder("getFinAppProcess appId :");
        sb.append(appId);
        sb.append(", ");
        ConcurrentHashMap<String, FinAppProcess> concurrentHashMap = a;
        sb.append(concurrentHashMap);
        FLog.d$default("FinAppProcessPool", sb.toString(), null, 4, null);
        FinAppProcess finAppProcess = concurrentHashMap.get(appId);
        if (finAppProcess != null) {
            Intrinsics.checkExpressionValueIsNotNull(finAppProcess, "finAppProcessMap[appId] ?: return null");
            Application application$finapplet_release = FinAppClient.INSTANCE.getApplication$finapplet_release();
            if (application$finapplet_release != null) {
                if (!z || p0.a(application$finapplet_release, finAppProcess.getB())) {
                    return finAppProcess;
                }
                FLog.d$default("FinAppProcessPool", "getFinAppProcess :" + finAppProcess + " is not exist", null, 4, null);
                concurrentHashMap.remove(appId);
            }
        }
        return null;
    }

    public final FinAppProcess a(String activityName) {
        Intrinsics.checkParameterIsNotNull(activityName, "activityName");
        StringBuilder sb = new StringBuilder("getFinAppProcessByActivityName className :");
        sb.append(activityName);
        sb.append(", ");
        ConcurrentHashMap<String, FinAppProcess> concurrentHashMap = a;
        sb.append(concurrentHashMap);
        Object obj = null;
        FLog.d$default("FinAppProcessPool", sb.toString(), null, 4, null);
        Collection<FinAppProcess> collectionValues = concurrentHashMap.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "finAppProcessMap.values");
        for (Object obj2 : collectionValues) {
            if (StringsKt.contains$default((CharSequence) ((FinAppProcess) obj2).getD(), (CharSequence) activityName, false, 2, (Object) null)) {
                obj = obj2;
                break;
            }
        }
        return (FinAppProcess) obj;
    }

    public final ActivityManager.AppTask a(Context context, String activityName) {
        FinAppProcess value;
        Object next;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(activityName, "activityName");
        StringBuilder sb = new StringBuilder("getAppTaskByActivityName activityName :");
        sb.append(activityName);
        sb.append(", ");
        ConcurrentHashMap<String, FinAppProcess> concurrentHashMap = a;
        sb.append(concurrentHashMap);
        FLog.d$default("FinAppProcessPool", sb.toString(), null, 4, null);
        Iterator<Map.Entry<String, FinAppProcess>> it = concurrentHashMap.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                value = null;
                break;
            }
            value = it.next().getValue();
        } while (!StringsKt.contains$default((CharSequence) value.getD(), (CharSequence) activityName, false, 2, (Object) null));
        if (value == null) {
            return null;
        }
        try {
            Object systemService = context.getSystemService(q2.b);
            if (systemService != null) {
                List<ActivityManager.AppTask> appTasks = ((ActivityManager) systemService).getAppTasks();
                Intrinsics.checkExpressionValueIsNotNull(appTasks, "manager.appTasks");
                Iterator<T> it2 = appTasks.iterator();
                while (it2.hasNext()) {
                    next = it2.next();
                    ActivityManager.AppTask appTask = (ActivityManager.AppTask) next;
                    Intrinsics.checkExpressionValueIsNotNull(appTask, "appTask");
                    if (appTask.getTaskInfo().id == value.getC()) {
                        return (ActivityManager.AppTask) next;
                    }
                }
                next = null;
                return (ActivityManager.AppTask) next;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v4, types: [T, java.lang.String] */
    public final String a(Context context, boolean z, String str) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        StringBuilder sb = new StringBuilder();
        sb.append(FinAppHomeActivity.class.getName());
        sb.append(Typography.dollar);
        sb.append(z ? "MainHome" : "AppHome");
        String string = sb.toString();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = string + '0';
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        if (finAppConfig != null) {
            int maxRunningApplet = finAppConfig.getMaxRunningApplet();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (str != null && !StringsKt.isBlank(str)) {
                arrayList3.add(str);
            }
            Object systemService = context.getSystemService(q2.b);
            if (systemService != null) {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
                Iterator<Map.Entry<String, FinAppProcess>> it = a.entrySet().iterator();
                while (it.hasNext()) {
                    FinAppProcess value = it.next().getValue();
                    Object obj = null;
                    if (runningAppProcesses != null) {
                        for (Object obj2 : runningAppProcesses) {
                            if (((ActivityManager.RunningAppProcessInfo) obj2).pid == value.getB()) {
                                obj = obj2;
                                break;
                            }
                        }
                        obj = (ActivityManager.RunningAppProcessInfo) obj;
                    }
                    if (obj == null) {
                        it.remove();
                    } else {
                        arrayList.add(value);
                        arrayList2.add(value.getD());
                        String n = value.getN();
                        if (n != null && !StringsKt.isBlank(n)) {
                            arrayList3.add(n);
                        }
                    }
                }
                c cVar = new c(maxRunningApplet, string, arrayList2, objectRef);
                if (arrayList.size() < maxRunningApplet) {
                    cVar.invoke2();
                } else {
                    int i = maxRunningApplet - 1;
                    boolean z2 = false;
                    int i2 = 0;
                    for (Object obj3 : CollectionsKt.sortedWith(arrayList, new FinAppProcess.b(arrayList3))) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        FinAppProcess finAppProcess = (FinAppProcess) obj3;
                        if (i2 >= i) {
                            if (finAppProcess.getM() != z) {
                                FinAppAIDLRouter.h.a(context, finAppProcess);
                                arrayList2.remove(finAppProcess.getD());
                            } else if (z2) {
                                FinAppAIDLRouter.h.a(context, finAppProcess);
                                arrayList2.remove(finAppProcess.getD());
                            } else {
                                objectRef.element = finAppProcess.getD();
                                z2 = true;
                            }
                        }
                        i2 = i3;
                    }
                    if (!z2) {
                        cVar.invoke2();
                    }
                }
                return (String) objectRef.element;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
        }
        return (String) objectRef.element;
    }

    public final void c(String appId) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        FinAppProcess finAppProcessA = a(this, appId, false, 2, null);
        if (finAppProcessA != null) {
            e(finAppProcessA);
        }
    }

    public final void a(Application application) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        Object systemService = application.getSystemService(q2.b);
        if (systemService != null) {
            try {
                List<ActivityManager.AppTask> appTasks = ((ActivityManager) systemService).getAppTasks();
                Intrinsics.checkExpressionValueIsNotNull(appTasks, "manager.appTasks");
                ArrayList arrayList = new ArrayList();
                for (Object obj : appTasks) {
                    ActivityManager.AppTask appTask = (ActivityManager.AppTask) obj;
                    try {
                        Intrinsics.checkExpressionValueIsNotNull(appTask, "appTask");
                        if (appTask.getTaskInfo().id == -1) {
                            arrayList.add(obj);
                        }
                    } catch (Exception e) {
                        FLog.e("FinAppProcessPool", "syncFinAppProcesses", e);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((ActivityManager.AppTask) it.next()).finishAndRemoveTask();
                }
                return;
            } catch (Exception e2) {
                FLog.e("FinAppProcessPool", "syncFinAppProcesses", e2);
                return;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
    }

    public final void a(String appId, String newAppId) {
        ConcurrentHashMap<String, FinAppProcess> concurrentHashMap;
        FinAppProcess finAppProcess;
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(newAppId, "newAppId");
        if (StringsKt.isBlank(appId) || StringsKt.isBlank(newAppId) || Intrinsics.areEqual(newAppId, appId) || (finAppProcess = (concurrentHashMap = a).get(appId)) == null) {
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(finAppProcess, "finAppProcessMap[appId] ?: return");
        concurrentHashMap.put(newAppId, new FinAppProcess(finAppProcess.getB(), finAppProcess.getC(), finAppProcess.getD(), finAppProcess.getE(), newAppId, finAppProcess.getG(), finAppProcess.getH(), finAppProcess.getI(), finAppProcess.getJ(), finAppProcess.getK(), finAppProcess.getL(), finAppProcess.getM(), finAppProcess.getN(), finAppProcess.getO(), finAppProcess.getP()));
        concurrentHashMap.remove(appId);
    }

    public final void d(String currentAppId) {
        Intrinsics.checkParameterIsNotNull(currentAppId, "currentAppId");
        c = currentAppId;
        FLog.d$default("FinAppProcessPool", "setCurrentAppId : " + currentAppId, null, 4, null);
    }

    private final void d(FinAppProcess finAppProcess) {
        Object next;
        Activity activity;
        if (finAppProcess.getL()) {
            if (finAppProcess.getM()) {
                LinkedHashMap<String, WeakReference<Activity>> linkedHashMap = b;
                WeakReference<Activity> weakReference = linkedHashMap.get(finAppProcess.getF());
                if (weakReference != null && (activity = weakReference.get()) != null) {
                    activity.finish();
                }
                linkedHashMap.remove(finAppProcess.getF());
                return;
            }
            return;
        }
        Application application$finapplet_release = FinAppClient.INSTANCE.getApplication$finapplet_release();
        if (application$finapplet_release != null) {
            Object systemService = application$finapplet_release.getSystemService(q2.b);
            if (systemService != null) {
                try {
                    List<ActivityManager.AppTask> appTasks = ((ActivityManager) systemService).getAppTasks();
                    Intrinsics.checkExpressionValueIsNotNull(appTasks, "manager.appTasks");
                    Iterator<T> it = appTasks.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        ActivityManager.AppTask appTask = (ActivityManager.AppTask) next;
                        try {
                            int c2 = finAppProcess.getC();
                            Intrinsics.checkExpressionValueIsNotNull(appTask, "appTask");
                            if (c2 == appTask.getTaskInfo().id) {
                                break;
                            }
                        } catch (Exception e) {
                            FLog.e$default("FinAppProcessPool", "finishAndRemoveTask " + finAppProcess.getF() + ", " + e.getLocalizedMessage(), null, 4, null);
                        }
                    }
                    ActivityManager.AppTask appTask2 = (ActivityManager.AppTask) next;
                    if (appTask2 != null) {
                        appTask2.finishAndRemoveTask();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    FLog.e$default("FinAppProcessPool", "finishAndRemoveTask " + finAppProcess.getF() + ", " + e2.getLocalizedMessage(), null, 4, null);
                    return;
                }
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
        }
    }
}
