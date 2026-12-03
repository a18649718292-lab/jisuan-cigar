package com.finogeeks.lib.applet.utils;

import com.finogeeks.lib.applet.modules.log.FLog;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.ZipEntry;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UnzipUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u001a\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015\u001a\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000eH\u0002\u001a\\\u0010\u0016\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00012\b\u0010\u001a\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001d2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u001a\u0010\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0007H\u0002\u001a&\u0010$\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00012\b\u0010\u001a\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u001aP\u0010%\u001a\u00020&2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00012\b\u0010\u001a\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001d2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"-\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t\"\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"-\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000f\u0010\t¨\u0006'"}, d2 = {"TAG", "", "ftpkgLock", "", "ftpkgzTaskMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/finogeeks/lib/applet/utils/UnZipFtpkgzTask;", "getFtpkgzTaskMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "ftpkgzTaskMap$delegate", "Lkotlin/Lazy;", "lock", "taskMap", "Lcom/finogeeks/lib/applet/utils/UnZipTask;", "getTaskMap", "taskMap$delegate", "newUnzipFile", "Ljava/io/File;", "targetPath", "zipEntry", "Ljava/util/zip/ZipEntry;", "unzipAsyncWithoutDuplicate", "", "unZipTask", "zipFilePath", "destinationPath", "password", "renameFiles", "", "notOverwriteFiles", "", "unZipCallback", "Lcom/finogeeks/lib/applet/utils/UnZipCallback;", "unzipFtpkgWithoutDuplicate", "task", "unzipFtpkgzAsyncWithoutDuplicate", "unzipSync", "", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class l1 {
    static final /* synthetic */ KProperty[] a = {Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(l1.class, "finapplet_release"), "taskMap", "getTaskMap()Ljava/util/concurrent/ConcurrentHashMap;")), Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(l1.class, "finapplet_release"), "ftpkgzTaskMap", "getFtpkgzTaskMap()Ljava/util/concurrent/ConcurrentHashMap;"))};
    private static final Lazy b = LazyKt.lazy(b.b);
    private static final Lazy c = LazyKt.lazy(a.b);
    private static final Object d = new Object();
    private static final Object e = new Object();

    /* JADX INFO: compiled from: UnzipUtils.kt */
    static final class a extends Lambda implements Function0<ConcurrentHashMap<String, CopyOnWriteArrayList<j1>>> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, CopyOnWriteArrayList<j1>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* JADX INFO: compiled from: UnzipUtils.kt */
    static final class b extends Lambda implements Function0<ConcurrentHashMap<String, CopyOnWriteArrayList<k1>>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, CopyOnWriteArrayList<k1>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* JADX INFO: compiled from: UnzipUtils.kt */
    static final class c extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<Object>, Unit> {
        final /* synthetic */ k1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(k1 k1Var) {
            super(1);
            this.b = k1Var;
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<Object> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            this.b.a(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<Object> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: UnzipUtils.kt */
    static final class d extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<Object>, Unit> {
        final /* synthetic */ j1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(j1 j1Var) {
            super(1);
            this.b = j1Var;
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<Object> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            this.b.a(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<Object> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<j1>> e() {
        Lazy lazy = c;
        KProperty kProperty = a[1];
        return (ConcurrentHashMap) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<k1>> f() {
        Lazy lazy = b;
        KProperty kProperty = a[0];
        return (ConcurrentHashMap) lazy.getValue();
    }

    public static final File a(File targetPath, ZipEntry zipEntry) throws IOException {
        Intrinsics.checkParameterIsNotNull(targetPath, "targetPath");
        Intrinsics.checkParameterIsNotNull(zipEntry, "zipEntry");
        String name = zipEntry.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "zipEntry.name");
        File file = new File(targetPath, name);
        String canonicalPath = file.getCanonicalPath();
        Intrinsics.checkExpressionValueIsNotNull(canonicalPath, "f.canonicalPath");
        if (StringsKt.startsWith$default(canonicalPath, targetPath.getCanonicalPath() + File.separator, false, 2, (Object) null)) {
            return file;
        }
        throw new com.finogeeks.lib.applet.f.f.c.a("Illegal name: " + name);
    }

    public static final boolean a(String str, String str2, String str3, Map<String, String> map, List<String> list) {
        k1 k1Var = new k1(str, str2, str3, map, list, null, 32, null);
        FLog.d$default("UnzipUtils", "unzip, execute task " + k1Var, null, 4, null);
        return k1Var.a(false);
    }

    public static final void a(String str, String str2, String str3, Map<String, String> map, List<String> list, i1 i1Var) {
        a(new k1(str, str2, str3, map, list, i1Var));
    }

    public static final void a(String str, String str2, i1 i1Var) {
        a(new j1(str, str2, i1Var));
    }

    private static final void a(k1 k1Var) {
        boolean z;
        String string = k1Var.toString();
        synchronized (d) {
            CopyOnWriteArrayList<k1> copyOnWriteArrayList = f().get(string);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                f().put(string, copyOnWriteArrayList);
                FLog.d$default("UnzipUtils", "unzip, a new task " + string + ", tasks:" + f().size(), null, 4, null);
            } else {
                FLog.d$default("UnzipUtils", "unzip, a same task " + string + ", tasks:" + f().size(), null, 4, null);
            }
            z = !copyOnWriteArrayList.isEmpty();
            copyOnWriteArrayList.add(k1Var);
        }
        if (z) {
            return;
        }
        com.finogeeks.lib.applet.modules.ext.d.a(new Object(), null, new c(k1Var), 1, null);
    }

    private static final void a(j1 j1Var) {
        boolean z;
        String strA = j1Var.a();
        synchronized (e) {
            CopyOnWriteArrayList<j1> copyOnWriteArrayList = e().get(strA);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                e().put(strA, copyOnWriteArrayList);
                FLog.d$default("UnzipUtils", "unzip ftpkg, a new task " + strA + ", tasks:" + e().size(), null, 4, null);
            } else {
                FLog.d$default("UnzipUtils", "unzip ftpkg, a same task " + strA + ", tasks:" + e().size(), null, 4, null);
            }
            z = !copyOnWriteArrayList.isEmpty();
            copyOnWriteArrayList.add(j1Var);
        }
        if (z) {
            return;
        }
        com.finogeeks.lib.applet.modules.ext.d.a(new Object(), null, new d(j1Var), 1, null);
    }
}
