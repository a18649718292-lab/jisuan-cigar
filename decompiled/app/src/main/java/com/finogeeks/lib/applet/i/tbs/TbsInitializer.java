package com.finogeeks.lib.applet.i.tbs;

import android.content.Context;
import android.os.Build;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.x;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.TbsLogClient;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TbsInitializer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R#\u0010\u001d\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/finogeeks/lib/applet/modules/tbs/TbsInitializer;", "", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "<init>", "(Landroid/content/Context;)V", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "Lcom/finogeeks/lib/applet/modules/tbs/TbsInitializer$InitCallback;", "initCallback", "", "checkInit", "(Lcom/finogeeks/lib/applet/client/FinAppConfig;Lcom/finogeeks/lib/applet/modules/tbs/TbsInitializer$InitCallback;)V", "initLocalTbsCore", "Ljava/io/File;", "tbsCoreInstallFile", "installLocalTbsCore", "(Ljava/io/File;Lcom/finogeeks/lib/applet/modules/tbs/TbsInitializer$InitCallback;)V", "", "isLocalTbsCore", "pollCheckTbsInstall", "(Lcom/finogeeks/lib/applet/modules/tbs/TbsInitializer$InitCallback;Z)V", "Landroid/content/Context;", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "kotlin.jvm.PlatformType", "okHttpClient$delegate", "Lkotlin/Lazy;", "getOkHttpClient", "()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;", "okHttpClient", "Companion", "InitCallback", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class TbsInitializer {
    private static boolean d;
    private final Lazy a;
    private final Context b;
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TbsInitializer.class), "okHttpClient", "getOkHttpClient()Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient;"))};
    public static final b f = new b(null);
    private static final Lazy e = LazyKt.lazy(a.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$a */
    /* JADX INFO: compiled from: TbsInitializer.kt */
    static final class a extends Lambda implements Function0<CopyOnWriteArrayList<c>> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CopyOnWriteArrayList<c> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$b */
    /* JADX INFO: compiled from: TbsInitializer.kt */
    public static final class b {
        static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(b.class), "callbacks", "getCallbacks()Ljava/util/concurrent/CopyOnWriteArrayList;"))};

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final CopyOnWriteArrayList<c> a() {
            Lazy lazy = TbsInitializer.e;
            b bVar = TbsInitializer.f;
            KProperty kProperty = a[0];
            return (CopyOnWriteArrayList) lazy.getValue();
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$c */
    /* JADX INFO: compiled from: TbsInitializer.kt */
    public interface c {
        void a();

        void a(int i);

        void a(boolean z);

        void b();

        void onViewInitFinished(boolean z);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$d */
    /* JADX INFO: compiled from: TbsInitializer.kt */
    public static final class d implements TbsListener {
        final /* synthetic */ f a;

        d(f fVar) {
            this.a = fVar;
        }

        public void onDownloadFinish(int i) {
            FLog.d$default("Tbs", "Tbs onDownloadFinish : " + i, null, 4, null);
            this.a.a(i == 100);
        }

        public void onDownloadProgress(int i) {
            FLog.d$default("Tbs", "Tbs onDownloadProgress : " + i, null, 4, null);
            this.a.a(i);
        }

        public void onInstallFinish(int i) {
            FLog.d$default("Tbs", "Tbs onInstallFinish : " + i, null, 4, null);
            if (i == 200) {
                this.a.b();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$e */
    /* JADX INFO: compiled from: TbsInitializer.kt */
    public static final class e implements QbSdk.PreInitCallback {
        final /* synthetic */ f b;

        e(f fVar) {
            this.b = fVar;
        }

        public void onCoreInitFinished() {
            FLog.d$default("Tbs", "onCoreInitFinished", null, 4, null);
        }

        public void onViewInitFinished(boolean z) {
            FLog.d$default("Tbs", "onViewInitFinished isX5Core: " + z, null, 4, null);
            if (z) {
                this.b.onViewInitFinished(true);
            } else {
                TbsInitializer.this.a((c) this.b, false);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$g */
    /* JADX INFO: compiled from: TbsInitializer.kt */
    static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ File c;
        final /* synthetic */ File d;
        final /* synthetic */ c e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(File file, File file2, c cVar) {
            super(0);
            this.c = file;
            this.d = file2;
            this.e = cVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FLog.d$default("Tbs", "initLocalTbsCore install", null, 4, null);
            File file = new File(this.c, "tbs_core_install.apk");
            try {
                file.delete();
                FilesKt.copyTo$default(this.d, file, true, 0, 4, null);
                TbsInitializer.this.a(file, this.e);
            } catch (Exception e) {
                e.printStackTrace();
                c cVar = this.e;
                if (cVar != null) {
                    cVar.onViewInitFinished(false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$h */
    /* JADX INFO: compiled from: TbsInitializer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {FLogCommonTag.DOWNLOAD, "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ File c;
        final /* synthetic */ File d;
        final /* synthetic */ File e;
        final /* synthetic */ String f;
        final /* synthetic */ c g;
        final /* synthetic */ g h;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$h$a */
        /* JADX INFO: compiled from: TbsInitializer.kt */
        public static final class a implements com.finogeeks.lib.applet.f.c.f {
            final /* synthetic */ File b;

            a(File file) {
                this.b = file;
            }

            @Override // com.finogeeks.lib.applet.f.c.f
            public void onFailure(com.finogeeks.lib.applet.f.c.e call, IOException e) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(e, "e");
                FLog.e$default("Tbs", "initLocalTbsCore download failed: " + e.getMessage(), null, 4, null);
                this.b.delete();
                c cVar = h.this.g;
                if (cVar != null) {
                    cVar.a(false);
                }
                c cVar2 = h.this.g;
                if (cVar2 != null) {
                    cVar2.onViewInitFinished(false);
                }
            }

            /* JADX WARN: Code duplicated, block: B:41:0x0143 A[Catch: all -> 0x017a, Exception -> 0x017d, TryCatch #5 {Exception -> 0x017d, all -> 0x017a, blocks: (B:23:0x00a8, B:24:0x00b2, B:26:0x00ba, B:28:0x00d1, B:30:0x00eb, B:33:0x00f1, B:35:0x0103, B:36:0x0107, B:39:0x0136, B:42:0x014a, B:41:0x0143), top: B:72:0x00a8 }] */
            @Override // com.finogeeks.lib.applet.f.c.f
            public void onResponse(com.finogeeks.lib.applet.f.c.e call, c0 response) throws Throwable {
                InputStream inputStreamA;
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                int iD = response.d();
                BufferedOutputStream bufferedOutputStream = null;
                FLog.d$default("Tbs", "initLocalTbsCore download code: " + iD, null, 4, null);
                if (iD != 200) {
                    this.b.delete();
                    c cVar = h.this.g;
                    if (cVar != null) {
                        cVar.a(false);
                    }
                    c cVar2 = h.this.g;
                    if (cVar2 != null) {
                        cVar2.onViewInitFinished(false);
                        return;
                    }
                    return;
                }
                try {
                    d0 d0VarA = response.a();
                    if (d0VarA == null) {
                        Intrinsics.throwNpe();
                    }
                    Intrinsics.checkExpressionValueIsNotNull(d0VarA, "response.body()!!");
                    long jD = d0VarA.d();
                    inputStreamA = d0VarA.a();
                    try {
                        try {
                            boolean zExists = this.b.exists();
                            FLog.d$default("Tbs", "initLocalTbsCore download tempFile exists = " + zExists, null, 4, null);
                            if (!zExists) {
                                File parentFile = this.b.getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                }
                                this.b.createNewFile();
                                FLog.d$default("Tbs", "initLocalTbsCore download tempFile exists = " + this.b.exists(), null, 4, null);
                            }
                            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(this.b));
                            try {
                                byte[] bArr = new byte[8192];
                                Ref.IntRef intRef = new Ref.IntRef();
                                int i = -1;
                                int i2 = -1;
                                int i3 = 0;
                                while (true) {
                                    int i4 = inputStreamA.read(bArr);
                                    intRef.element = i4;
                                    if (i4 == i) {
                                        break;
                                    }
                                    bufferedOutputStream2.write(bArr, 0, intRef.element);
                                    i3 += intRef.element;
                                    int i5 = (int) (((i3 * 1.0f) / jD) * 100);
                                    if (i5 != i2) {
                                        FLog.d$default("Tbs", "initLocalTbsCore Tbs onDownloadProgress : " + i5, null, 4, null);
                                        c cVar3 = h.this.g;
                                        if (cVar3 != null) {
                                            cVar3.a(i5);
                                        }
                                        i2 = i5;
                                    }
                                    i = -1;
                                }
                                bufferedOutputStream2.flush();
                                this.b.renameTo(h.this.c);
                                c cVar4 = h.this.g;
                                if (cVar4 != null) {
                                    cVar4.a(true);
                                }
                                String strA = response.a("Etag");
                                FLog.d$default("Tbs", "initLocalTbsCore download eTag: " + strA, null, 4, null);
                                com.finogeeks.lib.applet.i.tbs.b bVar = new com.finogeeks.lib.applet.i.tbs.b(h.this.f, strA);
                                if (h.this.d.exists()) {
                                    File tbsCoreDownloadInfoCacheFile = h.this.d;
                                    Intrinsics.checkExpressionValueIsNotNull(tbsCoreDownloadInfoCacheFile, "tbsCoreDownloadInfoCacheFile");
                                    if (!tbsCoreDownloadInfoCacheFile.isFile()) {
                                        h.this.d.createNewFile();
                                    }
                                } else {
                                    h.this.d.createNewFile();
                                }
                                File tbsCoreDownloadInfoCacheFile2 = h.this.d;
                                Intrinsics.checkExpressionValueIsNotNull(tbsCoreDownloadInfoCacheFile2, "tbsCoreDownloadInfoCacheFile");
                                String json = CommonKt.getGSon().toJson(bVar);
                                Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(cache)");
                                FilesKt.writeText$default(tbsCoreDownloadInfoCacheFile2, json, null, 2, null);
                                FLog.d$default("Tbs", "initLocalTbsCore download success", null, 4, null);
                                h.this.h.invoke2();
                                x.a(inputStreamA, bufferedOutputStream2);
                            } catch (Exception e) {
                                e = e;
                                bufferedOutputStream = bufferedOutputStream2;
                                e.printStackTrace();
                                this.b.delete();
                                h.this.c.delete();
                                h.this.d.delete();
                                c cVar5 = h.this.g;
                                if (cVar5 != null) {
                                    cVar5.a(false);
                                }
                                c cVar6 = h.this.g;
                                if (cVar6 != null) {
                                    cVar6.onViewInitFinished(false);
                                }
                                x.a(inputStreamA, bufferedOutputStream);
                            } catch (Throwable th) {
                                th = th;
                                bufferedOutputStream = bufferedOutputStream2;
                                x.a(inputStreamA, bufferedOutputStream);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    inputStreamA = null;
                } catch (Throwable th3) {
                    th = th3;
                    inputStreamA = null;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(File file, File file2, File file3, String str, c cVar, g gVar) {
            super(0);
            this.c = file;
            this.d = file2;
            this.e = file3;
            this.f = str;
            this.g = cVar;
            this.h = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FLog.d$default("Tbs", "initLocalTbsCore download", null, 4, null);
            this.c.delete();
            this.d.delete();
            File file = new File(this.e, "tbs_core_release.apk.tmp");
            if (!file.exists() || !file.isFile()) {
                try {
                    FLog.d$default("Tbs", "initLocalTbsCore download tempFile isSuccess:" + file.createNewFile() + " exists:" + file.exists(), null, 4, null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            TbsInitializer.this.b().a(new a0.a().b(this.f).a()).a(new a(file));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$i */
    /* JADX INFO: compiled from: TbsInitializer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"checkDownload", "", "cache", "Lcom/finogeeks/lib/applet/modules/tbs/TbsCoreDownloadInfoCache;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class i extends Lambda implements Function1<com.finogeeks.lib.applet.i.tbs.b, Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ g d;
        final /* synthetic */ h e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$i$a */
        /* JADX INFO: compiled from: TbsInitializer.kt */
        public static final class a implements com.finogeeks.lib.applet.f.c.f {
            final /* synthetic */ com.finogeeks.lib.applet.i.tbs.b b;

            a(com.finogeeks.lib.applet.i.tbs.b bVar) {
                this.b = bVar;
            }

            @Override // com.finogeeks.lib.applet.f.c.f
            public void onFailure(com.finogeeks.lib.applet.f.c.e call, IOException e) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(e, "e");
                FLog.e$default("Tbs", "initLocalTbsCore checkDownload failed: " + e.getMessage(), null, 4, null);
                i.this.d.invoke2();
            }

            @Override // com.finogeeks.lib.applet.f.c.f
            public void onResponse(com.finogeeks.lib.applet.f.c.e call, c0 response) {
                Intrinsics.checkParameterIsNotNull(call, "call");
                Intrinsics.checkParameterIsNotNull(response, "response");
                int iD = response.d();
                FLog.d$default("Tbs", "initLocalTbsCore checkDownload code: " + iD, null, 4, null);
                if (iD != 200) {
                    i.this.d.invoke2();
                    return;
                }
                String strA = response.a("Etag");
                FLog.d$default("Tbs", "initLocalTbsCore checkDownload eTag: " + strA, null, 4, null);
                if (Intrinsics.areEqual(strA, this.b.a())) {
                    i.this.d.invoke2();
                } else {
                    i.this.e.invoke2();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, g gVar, h hVar) {
            super(1);
            this.c = str;
            this.d = gVar;
            this.e = hVar;
        }

        public final void a(com.finogeeks.lib.applet.i.tbs.b cache) {
            Intrinsics.checkParameterIsNotNull(cache, "cache");
            FLog.d$default("Tbs", "initLocalTbsCore checkDownload", null, 4, null);
            TbsInitializer.this.b().a(new a0.a().b(this.c).a("HEAD", (b0) null).a()).a(new a(cache));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.i.tbs.b bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$j */
    /* JADX INFO: compiled from: TbsInitializer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/modules/tbs/TbsInitializer;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class j extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<TbsInitializer>, Unit> {
        final /* synthetic */ File c;
        final /* synthetic */ c d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$j$a */
        /* JADX INFO: compiled from: TbsInitializer.kt */
        public static final class a implements QbSdk.PreInitCallback {
            a() {
            }

            public void onCoreInitFinished() {
                FLog.d$default("Tbs", "installLocalTbsCore onCoreInitFinished", null, 4, null);
            }

            public void onViewInitFinished(boolean z) {
                FLog.d$default("Tbs", "installLocalTbsCore onViewInitFinished p0: " + z, null, 4, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(File file, c cVar) {
            super(1);
            this.c = file;
            this.d = cVar;
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<TbsInitializer> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                QbSdk.installLocalTbsCore(TbsInitializer.this.b, 1, this.c.getAbsolutePath());
                QbSdk.initX5Environment(TbsInitializer.this.b, new a());
                TbsInitializer.this.a(this.d, true);
            } catch (Exception e) {
                FLog.d$default("Tbs", "installLocalTbsCore：" + e.getMessage(), null, 4, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<TbsInitializer> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$k */
    /* JADX INFO: compiled from: TbsInitializer.kt */
    static final class k extends Lambda implements Function0<com.finogeeks.lib.applet.f.c.x> {
        public static final k b = new k();

        k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final com.finogeeks.lib.applet.f.c.x invoke() {
            return new com.finogeeks.lib.applet.f.c.x.b().a(100L, TimeUnit.SECONDS).c(100L, TimeUnit.SECONDS).d(100L, TimeUnit.SECONDS).a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$l */
    /* JADX INFO: compiled from: TbsInitializer.kt */
    public static final class l extends TimerTask {
        final /* synthetic */ Ref.IntRef c;
        final /* synthetic */ boolean d;
        final /* synthetic */ c e;
        final /* synthetic */ Timer f;
        final /* synthetic */ int g;

        l(Ref.IntRef intRef, boolean z, c cVar, Timer timer, int i) {
            this.c = intRef;
            this.d = z;
            this.e = cVar;
            this.f = timer;
            this.g = i;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.c.element++;
            int tbsVersion = QbSdk.getTbsVersion(TbsInitializer.this.b);
            FLog.d$default("Tbs", "isLocalTbsCore=" + this.d + "  pollCheckTbsInstall version: " + tbsVersion, null, 4, null);
            if (tbsVersion <= 0) {
                if (this.c.element >= this.g) {
                    c cVar = this.e;
                    if (cVar != null) {
                        cVar.onViewInitFinished(false);
                    }
                    this.f.cancel();
                    return;
                }
                return;
            }
            FLog.d$default("Tbs", "isLocalTbsCore=" + this.d + " pollCheckTbsInstall success", null, 4, null);
            c cVar2 = this.e;
            if (cVar2 != null) {
                cVar2.onViewInitFinished(true);
            }
            this.f.cancel();
        }
    }

    public TbsInitializer(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.b = context;
        this.a = LazyKt.lazy(k.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.finogeeks.lib.applet.f.c.x b() {
        Lazy lazy = this.a;
        KProperty kProperty = c[0];
        return (com.finogeeks.lib.applet.f.c.x) lazy.getValue();
    }

    private final void b(FinAppConfig finAppConfig, c cVar) {
        com.finogeeks.lib.applet.i.tbs.b bVar;
        String strA;
        FLog.d$default("Tbs", "initLocalTbsCore", null, 4, null);
        StringBuilder sb = new StringBuilder();
        sb.append(finAppConfig.getTbsCoreUrl());
        String str = Build.CPU_ABI;
        sb.append((str != null && str.hashCode() == 1431565292 && str.equals("arm64-v8a")) ? "arm64-v8a_release.tbs" : "armeabi_release.tbs");
        String string = sb.toString();
        File fileI = c1.i(this.b);
        File file = new File(fileI, "tbs_core_release.apk");
        File fileH = c1.h(this.b);
        g gVar = new g(fileI, file, cVar);
        h hVar = new h(file, fileH, fileI, string, cVar, gVar);
        i iVar = new i(string, gVar, hVar);
        if (file.exists() && file.length() > 0 && fileH != null && fileH.exists()) {
            String text$default = FilesKt.readText$default(fileH, null, 1, null);
            if (true ^ StringsKt.isBlank(text$default)) {
                try {
                    bVar = (com.finogeeks.lib.applet.i.tbs.b) CommonKt.getGSon().fromJson(text$default, com.finogeeks.lib.applet.i.tbs.b.class);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    bVar = null;
                }
                FLog.d$default("Tbs", "initLocalTbsCore cache: " + bVar, null, 4, null);
                if (bVar != null && Intrinsics.areEqual(bVar.b(), string) && (strA = bVar.a()) != null && !StringsKt.isBlank(strA)) {
                    iVar.a(bVar);
                    return;
                }
            }
        }
        hVar.invoke2();
    }

    public static /* synthetic */ void a(TbsInitializer tbsInitializer, FinAppConfig finAppConfig, c cVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            cVar = null;
        }
        tbsInitializer.a(finAppConfig, cVar);
    }

    public final void a(FinAppConfig finAppConfig, c cVar) {
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        if (finAppConfig.isDisableTbs()) {
            FLog.d$default("Tbs", "Tbs is disabled", null, 4, null);
            if (cVar != null) {
                cVar.a();
                return;
            }
            return;
        }
        b bVar = f;
        synchronized (bVar) {
            if (cVar != null) {
                bVar.a().add(cVar);
            }
            if (d) {
                FLog.d$default("Tbs", "Tbs is initializing", null, 4, null);
                return;
            }
            d = true;
            Unit unit = Unit.INSTANCE;
            f fVar = new f();
            QbSdk.disableSensitiveApi();
            TbsLog.setTbsLogClient(new TbsLogClient(this.b));
            int tbsVersion = QbSdk.getTbsVersion(this.b);
            FLog.d$default("Tbs", "tbsVersion: " + tbsVersion, null, 4, null);
            if (tbsVersion > 0) {
                fVar.onViewInitFinished(true);
                return;
            }
            if (finAppConfig.isUseLocalTbsCore()) {
                b(finAppConfig, fVar);
                return;
            }
            boolean zCanLoadX5 = QbSdk.canLoadX5(this.b);
            FLog.d$default("Tbs", "Tbs canLoadX5: " + zCanLoadX5, null, 4, null);
            if (!zCanLoadX5) {
                QbSdk.reset(this.b);
                FLog.d$default("Tbs", "Tbs reset canLoadX5: " + QbSdk.canLoadX5(this.b), null, 4, null);
            }
            QbSdk.setDownloadWithoutWifi(true);
            QbSdk.setTbsListener(new d(fVar));
            QbSdk.initX5Environment(this.b, new e(fVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(File file, c cVar) {
        FLog.d$default("Tbs", "installLocalTbsCore start", null, 4, null);
        com.finogeeks.lib.applet.modules.ext.d.a(this, null, new j(file, cVar), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(c cVar, boolean z) {
        try {
            Timer timer = new Timer();
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 0;
            timer.schedule(new l(intRef, z, cVar, timer, 60), 0L, 1000L);
        } catch (Exception e2) {
            FLog.d$default("Tbs", "isLocalTbsCore=" + z + " pollCheckTbsInstall：" + e2.getMessage(), null, 4, null);
            if (cVar != null) {
                cVar.onViewInitFinished(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.o.c$f */
    /* JADX INFO: compiled from: TbsInitializer.kt */
    public static final class f implements c {
        f() {
        }

        @Override // com.finogeeks.lib.applet.i.tbs.TbsInitializer.c
        public void a() {
            List list;
            synchronized (TbsInitializer.f) {
                list = CollectionsKt.toList(TbsInitializer.f.a());
                TbsInitializer.f.a().clear();
                TbsInitializer.d = false;
                Unit unit = Unit.INSTANCE;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((c) it.next()).a();
            }
        }

        @Override // com.finogeeks.lib.applet.i.tbs.TbsInitializer.c
        public void b() {
            List list;
            synchronized (TbsInitializer.f) {
                list = CollectionsKt.toList(TbsInitializer.f.a());
                Unit unit = Unit.INSTANCE;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((c) it.next()).b();
            }
        }

        @Override // com.finogeeks.lib.applet.i.tbs.TbsInitializer.c
        public void onViewInitFinished(boolean z) {
            List list;
            synchronized (TbsInitializer.f) {
                list = CollectionsKt.toList(TbsInitializer.f.a());
                TbsInitializer.f.a().clear();
                TbsInitializer.d = false;
                Unit unit = Unit.INSTANCE;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((c) it.next()).onViewInitFinished(z);
            }
        }

        @Override // com.finogeeks.lib.applet.i.tbs.TbsInitializer.c
        public void a(int i) {
            List list;
            synchronized (TbsInitializer.f) {
                list = CollectionsKt.toList(TbsInitializer.f.a());
                Unit unit = Unit.INSTANCE;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((c) it.next()).a(i);
            }
        }

        @Override // com.finogeeks.lib.applet.i.tbs.TbsInitializer.c
        public void a(boolean z) {
            List list;
            synchronized (TbsInitializer.f) {
                list = CollectionsKt.toList(TbsInitializer.f.a());
                Unit unit = Unit.INSTANCE;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((c) it.next()).a(z);
            }
        }
    }
}
