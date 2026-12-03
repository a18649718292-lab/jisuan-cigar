package com.finogeeks.lib.applet.d.filestore;

import android.app.Application;
import android.content.Context;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.s;
import com.huawei.hms.network.base.util.HttpUtils;
import com.huawei.hms.network.embedded.g4;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.m, reason: from Kotlin metadata */
/* JADX INFO: compiled from: StoreManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001=B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u001b\u0010/\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001d\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u001d\u001a\u0004\b2\u00103R \u00105\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00150'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010)R \u00106\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00180'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00107R\u001b\u0010<\u001a\u0002088FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u001d\u001a\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "", "Landroid/app/Application;", "application", "", "useCache", "<init>", "(Landroid/app/Application;Z)V", "", "apiUrl", "appId", "userId", "Lcom/finogeeks/lib/applet/db/filestore/BackgroundFetchStore;", "backgroundFetchStore", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/db/filestore/BackgroundFetchStore;", "createDirectoryByAppInfo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "organId", "Lcom/finogeeks/lib/applet/db/filestore/DomainCrtStore;", "domainCrtStore", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/db/filestore/DomainCrtStore;", "Lcom/finogeeks/lib/applet/db/filestore/ReportEventStore;", "reportEventStore", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/db/filestore/ReportEventStore;", "Lcom/finogeeks/lib/applet/db/filestore/RequestCacheManagerStore;", "requestCacheManager", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/db/filestore/RequestCacheManagerStore;", "Lcom/finogeeks/lib/applet/db/filestore/AppletExtInfoStore;", "appletExtInfoStore$delegate", "Lkotlin/Lazy;", "getAppletExtInfoStore", "()Lcom/finogeeks/lib/applet/db/filestore/AppletExtInfoStore;", "appletExtInfoStore", "Lcom/finogeeks/lib/applet/db/filestore/AppletStore;", "appletStore$delegate", "getAppletStore", "()Lcom/finogeeks/lib/applet/db/filestore/AppletStore;", "appletStore", "Landroid/app/Application;", "", "backgroundFetchStores", "Ljava/util/Map;", "domainCrtStores", "Lcom/finogeeks/lib/applet/db/filestore/PrivacySettingStore;", "privacySettingStore$delegate", "getPrivacySettingStore", "()Lcom/finogeeks/lib/applet/db/filestore/PrivacySettingStore;", "privacySettingStore", "Lcom/finogeeks/lib/applet/db/filestore/RenderingCacheStore;", "renderingCacheStore$delegate", "getRenderingCacheStore", "()Lcom/finogeeks/lib/applet/db/filestore/RenderingCacheStore;", "renderingCacheStore", "reportEventStores", "requestCacheStores", "Z", "Lcom/finogeeks/lib/applet/db/filestore/UsedAppletStore;", "usedAppletStore$delegate", "getUsedAppletStore", "()Lcom/finogeeks/lib/applet/db/filestore/UsedAppletStore;", "usedAppletStore", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class StoreManager {
    private static volatile StoreManager m;
    private final Map<String, com.finogeeks.lib.applet.d.filestore.f> a;
    private final Map<String, ReportEventStore> b;
    private final Map<String, RequestCacheManagerStore> c;
    private final Map<String, BackgroundFetchStore> d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final Lazy i;
    private final Application j;
    private final boolean k;
    static final /* synthetic */ KProperty[] l = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(StoreManager.class), "appletStore", "getAppletStore()Lcom/finogeeks/lib/applet/db/filestore/AppletStore;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(StoreManager.class), "usedAppletStore", "getUsedAppletStore()Lcom/finogeeks/lib/applet/db/filestore/UsedAppletStore;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(StoreManager.class), "renderingCacheStore", "getRenderingCacheStore()Lcom/finogeeks/lib/applet/db/filestore/RenderingCacheStore;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(StoreManager.class), "privacySettingStore", "getPrivacySettingStore()Lcom/finogeeks/lib/applet/db/filestore/PrivacySettingStore;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(StoreManager.class), "appletExtInfoStore", "getAppletExtInfoStore()Lcom/finogeeks/lib/applet/db/filestore/AppletExtInfoStore;"))};
    public static final a n = new a(null);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.m$a */
    /* JADX INFO: compiled from: StoreManager.kt */
    public static final class a {
        private a() {
        }

        public static /* synthetic */ StoreManager a(a aVar, Application application, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            return aVar.a(application, z);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StoreManager a(Application application, boolean z) {
            Intrinsics.checkParameterIsNotNull(application, "application");
            StoreManager storeManager = StoreManager.m;
            if (storeManager == null) {
                synchronized (this) {
                    storeManager = StoreManager.m;
                    if (storeManager == null) {
                        storeManager = new StoreManager(application, z, null);
                        StoreManager.m = storeManager;
                    }
                }
            }
            return storeManager;
        }

        public final void a(Context context, String storeName, String apiUrl, String appId) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(storeName, "storeName");
            Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
            Intrinsics.checkParameterIsNotNull(appId, "appId");
            s.b(a(context, storeName) + g4.n + b0.a(apiUrl) + g4.n + appId + g4.n);
        }

        private final String a(Context context, String str) {
            return c1.c(context) + "/store/" + str;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.m$b */
    /* JADX INFO: compiled from: StoreManager.kt */
    static final class b extends Lambda implements Function0<com.finogeeks.lib.applet.d.filestore.a> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final com.finogeeks.lib.applet.d.filestore.a invoke() {
            return new com.finogeeks.lib.applet.d.filestore.a(StoreManager.this.j, StoreManager.this.k);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.m$c */
    /* JADX INFO: compiled from: StoreManager.kt */
    static final class c extends Lambda implements Function0<com.finogeeks.lib.applet.d.filestore.b> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final com.finogeeks.lib.applet.d.filestore.b invoke() {
            return new com.finogeeks.lib.applet.d.filestore.b(StoreManager.this.j, StoreManager.this.k);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.m$d */
    /* JADX INFO: compiled from: StoreManager.kt */
    static final class d extends Lambda implements Function1<String, String> {
        public static final d b = new d();

        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            return "defaultcache";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.m$e */
    /* JADX INFO: compiled from: StoreManager.kt */
    static final class e extends Lambda implements Function0<h> {
        e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final h invoke() {
            return new h(StoreManager.this.j);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.m$f */
    /* JADX INFO: compiled from: StoreManager.kt */
    static final class f extends Lambda implements Function0<i> {
        f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final i invoke() {
            return new i(StoreManager.this.j);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.d.a.m$g */
    /* JADX INFO: compiled from: StoreManager.kt */
    static final class g extends Lambda implements Function0<n> {
        g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final n invoke() {
            return new n(StoreManager.this.j, false);
        }
    }

    private StoreManager(Application application, boolean z) {
        this.j = application;
        this.k = z;
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = LazyKt.lazy(new c());
        this.f = LazyKt.lazy(new g());
        this.g = LazyKt.lazy(new f());
        this.h = LazyKt.lazy(new e());
        this.i = LazyKt.lazy(new b());
    }

    public final com.finogeeks.lib.applet.d.filestore.a a() {
        Lazy lazy = this.i;
        KProperty kProperty = l[4];
        return (com.finogeeks.lib.applet.d.filestore.a) lazy.getValue();
    }

    public final com.finogeeks.lib.applet.d.filestore.b b() {
        Lazy lazy = this.e;
        KProperty kProperty = l[0];
        return (com.finogeeks.lib.applet.d.filestore.b) lazy.getValue();
    }

    public final h c() {
        Lazy lazy = this.h;
        KProperty kProperty = l[3];
        return (h) lazy.getValue();
    }

    public final i d() {
        Lazy lazy = this.g;
        KProperty kProperty = l[2];
        return (i) lazy.getValue();
    }

    public final n e() {
        Lazy lazy = this.f;
        KProperty kProperty = l[1];
        return (n) lazy.getValue();
    }

    private final String c(String str, String str2, String str3) {
        FLog.d$default("StoreManager", "createDirectoryByAppInfo: apiUrl: " + str + " ; appId: " + str2 + " ; userId: " + str3, null, 4, null);
        return b0.a(str) + g4.n + str2 + g4.n + b0.a(u.a(str3, d.b));
    }

    public final com.finogeeks.lib.applet.d.filestore.f a(String organId) {
        Intrinsics.checkParameterIsNotNull(organId, "organId");
        com.finogeeks.lib.applet.d.filestore.f fVar = this.a.get(organId);
        if (fVar != null) {
            return fVar;
        }
        com.finogeeks.lib.applet.d.filestore.f fVar2 = new com.finogeeks.lib.applet.d.filestore.f(this.j, organId);
        this.a.put(organId, fVar2);
        return fVar2;
    }

    public final ReportEventStore b(String apiUrl) {
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        String strRemovePrefix = StringsKt.removePrefix(StringsKt.removePrefix(apiUrl, (CharSequence) "https://"), (CharSequence) HttpUtils.HTTP_PREFIX);
        ReportEventStore reportEventStore = this.b.get(strRemovePrefix);
        if (reportEventStore != null) {
            return reportEventStore;
        }
        ReportEventStore reportEventStore2 = new ReportEventStore(this.j, strRemovePrefix);
        this.b.put(strRemovePrefix, reportEventStore2);
        return reportEventStore2;
    }

    public final synchronized BackgroundFetchStore a(String apiUrl, String appId, String str) {
        BackgroundFetchStore backgroundFetchStore;
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        String strC = c(apiUrl, appId, str);
        backgroundFetchStore = this.d.get(strC);
        if (backgroundFetchStore == null) {
            backgroundFetchStore = new BackgroundFetchStore(strC, this.j, false);
            this.d.put(strC, backgroundFetchStore);
        }
        return backgroundFetchStore;
    }

    public final RequestCacheManagerStore b(String apiUrl, String appId, String str) {
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        String strC = c(apiUrl, appId, str);
        RequestCacheManagerStore requestCacheManagerStore = this.c.get(strC);
        if (requestCacheManagerStore != null) {
            return requestCacheManagerStore;
        }
        RequestCacheManagerStore requestCacheManagerStore2 = new RequestCacheManagerStore(strC, this.j, true);
        this.c.put(strC, requestCacheManagerStore2);
        return requestCacheManagerStore2;
    }

    public /* synthetic */ StoreManager(Application application, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(application, z);
    }
}
