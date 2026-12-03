package com.finogeeks.lib.applet.i.pack;

import android.app.Activity;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.load.IFinAppletLoader;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogUtilsKt;
import com.finogeeks.lib.applet.modules.offline_package.AbsOfflinePackageFactory;
import com.finogeeks.lib.applet.p012rest.model.FrameworkInfo;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.finogeeks.lib.applet.sync.FinAppDownloader;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.i1;
import com.finogeeks.lib.applet.utils.l1;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.q2;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PackageManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0004\u008a\u0001\u008b\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\f2\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00160\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0002¢\u0006\u0004\b \u0010!J?\u0010&\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\"\u0010%\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\f0#¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0002¢\u0006\u0004\b(\u0010!J/\u0010*\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\f0)¢\u0006\u0004\b*\u0010+J%\u0010-\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0000¢\u0006\u0004\b,\u0010!J\u0019\u0010-\u001a\u0004\u0018\u00010\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b-\u0010.J!\u00101\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u00122\n\b\u0002\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J#\u00103\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u00122\n\b\u0002\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b3\u00102J#\u00104\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u00122\n\b\u0002\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b4\u00102J\u0019\u00106\u001a\u0004\u0018\u00010\u00122\b\u00105\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b6\u0010.J?\u00109\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00160\u00152\b\b\u0002\u00107\u001a\u00020$2\b\b\u0002\u00108\u001a\u00020$¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u001b¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u001b¢\u0006\u0004\b=\u0010<J\u0017\u0010?\u001a\u00020\u001b2\b\u0010>\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\fH\u0002¢\u0006\u0004\bA\u0010BJ%\u0010C\u001a\u00020\f2\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0016\u0018\u00010\u0015¢\u0006\u0004\bC\u0010\u0019J\u0015\u0010D\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020$¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bH\u0010EJ\u0017\u0010J\u001a\u00020$2\b\u0010I\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020$2\b\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bL\u0010KJ\u0017\u0010M\u001a\u00020$2\b\u0010I\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bM\u0010KJ\u001d\u0010O\u001a\u00020$2\u000e\u0010N\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\f2\b\u0010I\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bQ\u0010\u0011J\u001d\u0010Q\u001a\u00020\f2\u000e\u0010N\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0016¢\u0006\u0004\bQ\u0010RJ\u001d\u0010S\u001a\u00020\f2\u000e\u0010N\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0016¢\u0006\u0004\bS\u0010RJ-\u0010U\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010T\u001a\u00020\u001b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0002¢\u0006\u0004\bU\u0010VJ-\u0010W\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010T\u001a\u00020\u001b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0002¢\u0006\u0004\bW\u0010VJ]\u0010]\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010X\u001a\u00020\u001b2\u0006\u0010Y\u001a\u00020\u001b2\u0014\u0010[\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010Z2\u000e\u0010\\\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00162\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015H\u0002¢\u0006\u0004\b]\u0010^R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010_R\u0014\u0010c\u001a\u00020`8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u0014\u0010j\u001a\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010kR\"\u0010l\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bl\u0010G\"\u0004\bn\u0010oR\"\u0010p\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010m\u001a\u0004\bp\u0010G\"\u0004\bq\u0010oR+\u0010x\u001a\u0012\u0012\u0004\u0012\u00020\n0rj\b\u0012\u0004\u0012\u00020\n`s8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR+\u0010{\u001a\u0012\u0012\u0004\u0012\u00020\n0rj\b\u0012\u0004\u0012\u00020\n`s8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010u\u001a\u0004\bz\u0010wR+\u0010~\u001a\u0012\u0012\u0004\u0012\u00020\n0rj\b\u0012\u0004\u0012\u00020\n`s8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b|\u0010u\u001a\u0004\b}\u0010wR!\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u007f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0080\u0001\u0010u\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010mRK\u0010\u0087\u0001\u001a6\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0r0\u0085\u0001j\u001f\u0012\u0004\u0012\u00020\n\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n0rj\b\u0012\u0004\u0012\u00020\n`s`\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001f\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00168BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b9\u0010\u0089\u0001¨\u0006\u008c\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/modules/pack/PackageManager;", "", "Landroid/app/Activity;", q2.b, "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Landroid/app/Activity;Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "status", "", "info", "", "checkGetPackagesProgress", "(ILjava/lang/String;)V", "path", "checkPreDownloadSubpackages", "(Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/rest/model/Package;", "getAppPackage", "()Lcom/finogeeks/lib/applet/rest/model/Package;", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "", "callback", "getGameEntryPackage", "(Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "moduleName", "Ljava/io/File;", "Lcom/finogeeks/lib/applet/modules/pack/PackageManager$GameSubpackageTaskInfo;", "getGameSubpackage", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)Lcom/finogeeks/lib/applet/modules/pack/PackageManager$GameSubpackageTaskInfo;", "pack", "getLocalAssetsPackage", "(Lcom/finogeeks/lib/applet/rest/model/Package;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "packages", "Lkotlin/Function3;", "", "onResult", "getLocalAssetsPackages", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "getLocalPackage", "Lkotlin/Function1;", "getLocalPackages", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getPackage$finapplet_release", "getPackage", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/rest/model/Package;", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", Performance.EntryName.APP_INFO, "getPackageArchiveFile", "(Lcom/finogeeks/lib/applet/rest/model/Package;Lcom/finogeeks/lib/applet/client/FinAppInfo;)Ljava/io/File;", "getPackageArchiveFtpkgFile", "getPackageArchiveZipFile", "nameOrRoot", "getPackageByNameOrRoot", "isRootPath", "includeAppPackageIfNeed", "getPackages", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/FinCallback;ZZ)V", "getSourceDir", "()Ljava/io/File;", "getStreamPackageFile", "packName", "getStreamSubpackagesFile", "(Ljava/lang/String;)Ljava/io/File;", "initPackageMap", "()V", "initPackages", "isAppPackage", "(Lcom/finogeeks/lib/applet/rest/model/Package;)Z", "isAppPackageExists", "()Z", "isPackageExists", "packageJS", "isPackageJSLoadCompleted", "(Ljava/lang/String;)Z", "isPackageJSLoadCompletedByPagePath", "isPackageJSLoaded", "packageJSs", "isPackageJSsLoadCompleted", "(Ljava/util/List;)Z", "onPackageJSLoad", "(Ljava/util/List;)V", "onPackageJSLoadCompleted", "file", "unzipFtpkgPackageAsyncWithoutDuplicate", "(Lcom/finogeeks/lib/applet/rest/model/Package;Ljava/io/File;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "unzipPackageAsyncWithoutDuplicate", "archiveFile", "sourceDir", "", "renameFiles", "notOverwriteFiles", "unzipZipPackageAsyncWithoutDuplicate", "(Lcom/finogeeks/lib/applet/rest/model/Package;Ljava/io/File;Ljava/io/File;Ljava/util/Map;Ljava/util/List;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "Landroid/app/Activity;", "Lcom/finogeeks/lib/applet/config/AppConfig;", "getAppConfig", "()Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "Lcom/finogeeks/lib/applet/sync/FinAppDownloader;", "getFinAppDownloader", "()Lcom/finogeeks/lib/applet/sync/FinAppDownloader;", "finAppDownloader", "getFinAppInfo", "()Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "Lcom/finogeeks/lib/applet/main/host/Host;", "isFtpkg", "Z", "setFtpkg", "(Z)V", "isSubpackagesLoad", "setSubpackagesLoad", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "loadCompletedPackageJSs$delegate", "Lkotlin/Lazy;", "getLoadCompletedPackageJSs", "()Ljava/util/HashSet;", "loadCompletedPackageJSs", "loadedPackageJSs$delegate", "getLoadedPackageJSs", "loadedPackageJSs", "loadedPackageNames$delegate", "getLoadedPackageNames", "loadedPackageNames", "Lcom/finogeeks/lib/applet/modules/offline_package/AbsOfflinePackageFactory;", "localPackageFactory$delegate", "getLocalPackageFactory", "()Lcom/finogeeks/lib/applet/modules/offline_package/AbsOfflinePackageFactory;", "localPackageFactory", "packMapInited", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "packageMap", "Ljava/util/HashMap;", "()Ljava/util/List;", "Companion", "GameSubpackageTaskInfo", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class PackageManager {
    static final /* synthetic */ KProperty[] k = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PackageManager.class), "loadedPackageJSs", "getLoadedPackageJSs()Ljava/util/HashSet;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PackageManager.class), "loadCompletedPackageJSs", "getLoadCompletedPackageJSs()Ljava/util/HashSet;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PackageManager.class), "loadedPackageNames", "getLoadedPackageNames()Ljava/util/HashSet;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PackageManager.class), "localPackageFactory", "getLocalPackageFactory()Lcom/finogeeks/lib/applet/modules/offline_package/AbsOfflinePackageFactory;"))};
    public static final a l = new a(null);
    private boolean a;
    private final HashMap<String, HashSet<String>> b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private boolean f;
    private boolean g;
    private final Lazy h;
    private final Activity i;
    private final Host j;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$a */
    /* JADX INFO: compiled from: PackageManager.kt */
    public static final class a {
        private a() {
        }

        public final String a() {
            return "__subPackageConfig.json";
        }

        public final String a(Package getAppServiceAppJSFileName) {
            Intrinsics.checkParameterIsNotNull(getAppServiceAppJSFileName, "$this$getAppServiceAppJSFileName");
            return getAppServiceAppJSFileName.getName() + "_appservice.app.js";
        }

        public final String b(Package getSubPackageConfigJsonFileName) {
            Intrinsics.checkParameterIsNotNull(getSubPackageConfigJsonFileName, "$this$getSubPackageConfigJsonFileName");
            return getSubPackageConfigJsonFileName.getName() + "_subPackageConfig.json";
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(File sourceDir) {
            Intrinsics.checkParameterIsNotNull(sourceDir, "sourceDir");
            String[] list = sourceDir.list();
            if (list == null) {
                return true;
            }
            for (String it : list) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (StringsKt.startsWith$default(it, "finUnZippedPackInfo", false, 2, (Object) null) && (StringsKt.contains$default((CharSequence) it, (CharSequence) "__APP__", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) it, (CharSequence) "independent", false, 2, (Object) null))) {
                    return false;
                }
            }
            return true;
        }

        public final boolean b(File sourceDir) {
            Intrinsics.checkParameterIsNotNull(sourceDir, "sourceDir");
            String[] list = sourceDir.list();
            if (list == null) {
                return true;
            }
            for (String it : list) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (StringsKt.startsWith$default(it, "finUnZippedPackInfo", false, 2, (Object) null)) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$b */
    /* JADX INFO: compiled from: PackageManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000bJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000bJ$\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/modules/pack/PackageManager$GameSubpackageTaskInfo;", "", "", TypedValues.TransitionType.S_FROM, "localZipSize", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "component1", "component2", "copy", "(II)Lcom/finogeeks/lib/applet/modules/pack/PackageManager$GameSubpackageTaskInfo;", "I", "getFrom", "setFrom", "(I)V", "getLocalZipSize", "setLocalZipSize", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
    public static final /* data */ class b {
        private int a;
        private int b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$b$a */
        /* JADX INFO: compiled from: PackageManager.kt */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            new a(null);
        }

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getA() {
            return this.a;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getB() {
            return this.b;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return this.a == bVar.a && this.b == bVar.b;
        }

        public int hashCode() {
            return (this.a * 31) + this.b;
        }

        public String toString() {
            return "GameSubpackageTaskInfo(from=" + this.a + ", localZipSize=" + this.b + ")";
        }

        public final void a(int i) {
            this.a = i;
        }

        public final void b(int i) {
            this.b = i;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$c */
    /* JADX INFO: compiled from: PackageManager.kt */
    static final class c extends Lambda implements Function3<String, String, Long, Unit> {
        c() {
            super(3);
        }

        public static /* synthetic */ void a(c cVar, String str, String str2, Long l, int i, Object obj) {
            if ((i & 4) != 0) {
                l = null;
            }
            cVar.a(str, str2, l);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Long l) {
            a(str, str2, l);
            return Unit.INSTANCE;
        }

        public final void a(String eventName, String packageName, Long l) {
            Intrinsics.checkParameterIsNotNull(eventName, "eventName");
            Intrinsics.checkParameterIsNotNull(packageName, "packageName");
            IFinAppletLoader.a.a(PackageManager.this.j.u(), eventName, packageName, 0L, true, MapsKt.mapOf(TuplesKt.to("packageSize", l)), 4, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$d */
    /* JADX INFO: compiled from: PackageManager.kt */
    static final class d extends Lambda implements Function1<String, Unit> {
        d() {
            super(1);
        }

        public final void a(String msg) {
            Intrinsics.checkParameterIsNotNull(msg, "msg");
            PackageManager.this.j.sendToServiceJSBridge("onPreloadSubpackages", new JSONObject().put(NotificationCompat.CATEGORY_MESSAGE, msg).toString(), 0, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            a(str);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$e */
    /* JADX INFO: compiled from: PackageManager.kt */
    static final class e extends Lambda implements Function2<String, Boolean, Unit> {
        final /* synthetic */ List c;
        final /* synthetic */ List d;
        final /* synthetic */ int e;
        final /* synthetic */ List f;
        final /* synthetic */ d g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(List list, List list2, int i, List list3, d dVar) {
            super(2);
            this.c = list;
            this.d = list2;
            this.e = i;
            this.f = list3;
            this.g = dVar;
        }

        public final void a(String packName, boolean z) {
            Intrinsics.checkParameterIsNotNull(packName, "packName");
            if (z) {
                this.c.add(packName);
            } else {
                this.d.add(packName);
            }
            if (this.c.size() + this.d.size() < this.e) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (String logPackageName : this.f) {
                Package packageC = PackageManager.this.c(logPackageName);
                if (packageC == null) {
                    Intrinsics.checkExpressionValueIsNotNull(logPackageName, "logPackageName");
                    arrayList2.add(logPackageName);
                } else if (CollectionsKt.contains(this.c, packageC.getName())) {
                    Intrinsics.checkExpressionValueIsNotNull(logPackageName, "logPackageName");
                    arrayList.add(logPackageName);
                } else {
                    Intrinsics.checkExpressionValueIsNotNull(logPackageName, "logPackageName");
                    arrayList2.add(logPackageName);
                }
            }
            if (!arrayList.isEmpty()) {
                this.g.a(CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null) + " success");
            }
            if (!arrayList2.isEmpty()) {
                this.g.a(CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null) + " fail");
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool) {
            a(str, bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$f */
    /* JADX INFO: compiled from: PackageManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/modules/pack/PackageManager;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class f extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<PackageManager>, Unit> {
        final /* synthetic */ List c;
        final /* synthetic */ e d;
        final /* synthetic */ List e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$f$a */
        /* JADX INFO: compiled from: PackageManager.kt */
        public static final class a extends FinSimpleCallback<Package> {
            final /* synthetic */ String a;
            final /* synthetic */ f b;

            a(String str, f fVar) {
                this.a = str;
                this.b = fVar;
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Package result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                this.b.d.a(this.a, true);
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                this.b.d.a(this.a, false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(List list, e eVar, List list2) {
            super(1);
            this.c = list;
            this.d = eVar;
            this.e = list2;
        }

        public final void a(com.finogeeks.lib.applet.modules.ext.b<PackageManager> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                this.d.a((String) it.next(), false);
            }
            for (Package r0 : this.e) {
                String name = r0.getName();
                if (name == null) {
                    name = "";
                }
                PackageManager.this.a(r0, new a(name, this));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<PackageManager> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$g */
    /* JADX INFO: compiled from: PackageManager.kt */
    public static final class g implements FinCallback<Object> {
        final /* synthetic */ FinCallback a;
        final /* synthetic */ Ref.ObjectRef b;

        g(FinCallback finCallback, Ref.ObjectRef objectRef) {
            this.a = finCallback;
            this.b = objectRef;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            FLog.d$default("PackageManager", "getGameEntryPackage unzip onError(" + i + ", " + str + g4.l, null, 4, null);
            this.a.onError(i, str);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int i, String str) {
            this.a.onProgress(i, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(Object obj) {
            FLog.d$default("PackageManager", "getGameEntryPackage unzip onSuccess result=" + obj, null, 4, null);
            this.a.onSuccess(CollectionsKt.listOf((Package) this.b.element));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$h */
    /* JADX INFO: compiled from: PackageManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002H\u0016¨\u0006\u000e"}, d2 = {"com/finogeeks/lib/applet/modules/pack/PackageManager$getGameEntryPackage$3", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "Ljava/io/File;", "onError", "", "code", "", com.umeng.analytics.pro.f.U, "", "onProgress", "status", "info", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class h extends FinSimpleCallback<File> {
        final /* synthetic */ Ref.ObjectRef b;
        final /* synthetic */ FinCallback c;
        final /* synthetic */ File d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$h$a */
        /* JADX INFO: compiled from: PackageManager.kt */
        public static final class a implements FinCallback<Package> {
            a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Package r4) {
                FLog.d$default("PackageManager", "getGameEntryPackage download & unzip ftpkg.z onSuccess result=" + r4, null, 4, null);
                h hVar = h.this;
                hVar.c.onSuccess(CollectionsKt.listOf((Package) hVar.b.element));
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                FLog.e$default("PackageManager", "getGameEntryPackage download & unzip ftpkg.z onError(" + i + ", " + str + g4.l, null, 4, null);
                h.this.c.onError(i, str);
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onProgress(int i, String str) {
                h.this.c.onProgress(i, str);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$h$b */
        /* JADX INFO: compiled from: PackageManager.kt */
        public static final class b implements FinCallback<Object> {
            b() {
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                FLog.d$default("PackageManager", "getGameEntryPackage download unzip onError(" + i + ", " + str + g4.l, null, 4, null);
                h.this.c.onError(i, str);
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onProgress(int i, String str) {
                h.this.c.onProgress(i, str);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onSuccess(Object obj) {
                FLog.d$default("PackageManager", "getGameEntryPackage download unzip onSuccess result=" + obj, null, 4, null);
                h hVar = h.this;
                hVar.c.onSuccess(CollectionsKt.listOf((Package) hVar.b.element));
            }
        }

        h(Ref.ObjectRef objectRef, FinCallback finCallback, File file) {
            this.b = objectRef;
            this.c = finCallback;
            this.d = file;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int code, String error) {
            FLog.d$default("PackageManager", "getGameEntryPackage download onError(" + code + ", " + error + g4.l, null, 4, null);
            this.c.onError(code, error);
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int status, String info) {
            this.c.onProgress(status, info);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(File result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            FLog.d$default("PackageManager", "getGameEntryPackage download onSuccess result=" + result, null, 4, null);
            if (com.finogeeks.lib.applet.m.a.a.a(PackageManager.this.h().getAppId())) {
                PackageManager.this.a((Package) this.b.element, result, new a());
            } else {
                PackageManager.this.a((Package) this.b.element, result, this.d, null, null, new b());
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$i */
    /* JADX INFO: compiled from: PackageManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e¸\u0006\u0000"}, d2 = {"com/finogeeks/lib/applet/modules/pack/PackageManager$getGameSubpackage$2$1", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "Ljava/io/File;", "onError", "", "code", "", com.umeng.analytics.pro.f.U, "", "onProgress", "status", "info", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class i implements FinCallback<File> {
        final /* synthetic */ Package a;
        final /* synthetic */ File b;
        final /* synthetic */ PackageManager c;
        final /* synthetic */ FinCallback d;
        final /* synthetic */ j e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$i$a */
        /* JADX INFO: compiled from: PackageManager.kt */
        public static final class a implements FinCallback<Package> {
            a() {
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Package r4) {
                FLog.d$default("PackageManager", "getGameEntryPackage download & unzip ftpkg.z onSuccess result=" + r4, null, 4, null);
                i iVar = i.this;
                i.this.d.onSuccess(iVar.c.d(iVar.a.getName()));
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                FLog.e$default("PackageManager", "getGameEntryPackage download & unzip ftpkg.z onError(" + i + ", " + str + g4.l, null, 4, null);
                i.this.d.onError(i, str);
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onProgress(int i, String str) {
                i.this.d.onProgress(i, str);
            }
        }

        i(Package r1, File file, PackageManager packageManager, String str, FinCallback finCallback, Ref.ObjectRef objectRef, j jVar) {
            this.a = r1;
            this.b = file;
            this.c = packageManager;
            this.d = finCallback;
            this.e = jVar;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(File file) {
            if (com.finogeeks.lib.applet.m.a.a.a(this.c.h().getAppId())) {
                PackageManager packageManager = this.c;
                Package r1 = this.a;
                if (file == null) {
                    Intrinsics.throwNpe();
                }
                packageManager.a(r1, file, new a());
                return;
            }
            j jVar = this.e;
            Package r2 = this.a;
            if (file == null) {
                Intrinsics.throwNpe();
            }
            jVar.a(r2, file, this.b);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int code, String error) {
            this.d.onError(code, error);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int status, String info) {
            this.d.onProgress(status, info);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$j */
    /* JADX INFO: compiled from: PackageManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"doUnzip", "", "pack", "Lcom/finogeeks/lib/applet/rest/model/Package;", "archiveFile", "Ljava/io/File;", "sourceDir", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class j extends Lambda implements Function3<Package, File, File, Unit> {
        final /* synthetic */ FinCallback c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$j$a */
        /* JADX INFO: compiled from: PackageManager.kt */
        public static final class a implements FinCallback<Object> {
            final /* synthetic */ File b;

            a(File file) {
                this.b = file;
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                j.this.c.onError(i, str);
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onProgress(int i, String str) {
                j.this.c.onProgress(i, str);
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onSuccess(Object obj) {
                j.this.c.onSuccess(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(FinCallback finCallback) {
            super(3);
            this.c = finCallback;
        }

        public final void a(Package pack, File archiveFile, File sourceDir) {
            Intrinsics.checkParameterIsNotNull(pack, "pack");
            Intrinsics.checkParameterIsNotNull(archiveFile, "archiveFile");
            Intrinsics.checkParameterIsNotNull(sourceDir, "sourceDir");
            String root = pack.getRoot();
            if (root == null) {
                Intrinsics.throwNpe();
            }
            File file = new File(sourceDir, root);
            FLog.d$default("PackageManager", "getGameSubpackage doUnzip entryFile=" + file.getAbsolutePath(), null, 4, null);
            PackageManager.this.a(pack, archiveFile, sourceDir, null, null, new a(file));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Package r1, File file, File file2) {
            a(r1, file, file2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$k */
    /* JADX INFO: compiled from: PackageManager.kt */
    public static final class k implements FinCallback<Package> {
        final /* synthetic */ l a;

        k(PackageManager packageManager, l lVar) {
            this.a = lVar;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Package r4) {
            FLog.d$default("PackageManager", "getLocalAssetsPackage onSuccess " + r4, null, 4, null);
            this.a.invoke2();
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            FLog.e$default("PackageManager", "getLocalAssetsPackage onError " + i + ", " + str, null, 4, null);
            this.a.invoke2();
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int i, String str) {
            FLog.d$default("PackageManager", "getLocalAssetsPackage onProgress " + i + ", " + str, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$l */
    /* JADX INFO: compiled from: PackageManager.kt */
    static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.IntRef b;
        final /* synthetic */ int c;
        final /* synthetic */ Function3 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(Ref.IntRef intRef, int i, Function3 function3) {
            super(0);
            this.b = intRef;
            this.c = i;
            this.d = function3;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Ref.IntRef intRef = this.b;
            intRef.element++;
            if (intRef.element == this.c) {
                this.d.invoke(true, null, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$m */
    /* JADX INFO: compiled from: PackageManager.kt */
    static final class m extends Lambda implements Function2<Integer, String, Unit> {
        final /* synthetic */ FinCallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(FinCallback finCallback) {
            super(2);
            this.c = finCallback;
        }

        public final void a(int i, String str) {
            if (str == null) {
                str = com.finogeeks.lib.applet.modules.ext.u.a(PackageManager.this.i.getString(R.string.fin_applet_error_code_download_applet_subpackage_failed), null, 1, null);
            }
            this.c.onError(i, str);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            a(num.intValue(), str);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$n */
    /* JADX INFO: compiled from: PackageManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"getLocalPackageFromApp", "", "archiveFile", "Ljava/io/File;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class n extends Lambda implements Function1<File, Unit> {
        final /* synthetic */ Package c;
        final /* synthetic */ m d;
        final /* synthetic */ FinCallback e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$n$a */
        /* JADX INFO: compiled from: PackageManager.kt */
        public static final class a implements FinCallback<File> {
            final /* synthetic */ AbsOfflinePackageFactory a;
            final /* synthetic */ n b;
            final /* synthetic */ File c;

            a(AbsOfflinePackageFactory absOfflinePackageFactory, n nVar, File file) {
                this.a = absOfflinePackageFactory;
                this.b = nVar;
                this.c = file;
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(File file) {
                if (file == null) {
                    FLogUtilsKt.logOfflinePackage("从宿主应用获取的分包文件为null");
                    if (this.a.retryIfError() && this.a.getPackageRetryCount$finapplet_release(this.b.c) < 3) {
                        this.a.recordPackageRetryCount$finapplet_release(this.b.c);
                        this.b.a(this.c);
                        return;
                    } else {
                        n nVar = this.b;
                        nVar.d.a(Error.ErrorCodeSubPackageNull, PackageManager.this.i.getString(R.string.fin_applet_error_code_get_subpackage_from_host_null));
                        this.a.removePackageRetryCount$finapplet_release(this.b.c);
                        return;
                    }
                }
                com.finogeeks.lib.applet.modules.offline_package.a aVarVerifyPackageFile$finapplet_release = this.a.verifyPackageFile$finapplet_release(this.b.c, file);
                if (!com.finogeeks.lib.applet.modules.ext.h.a(Boolean.valueOf(aVarVerifyPackageFile$finapplet_release.c()))) {
                    FLogUtilsKt.logOfflinePackage("从宿主应用获取分包文件成功，开始解压并加载");
                    FilesKt.copyTo$default(file, this.c, true, 0, 4, null);
                    n nVar2 = this.b;
                    PackageManager.this.b(nVar2.c, this.c, nVar2.e);
                    this.a.removePackageRetryCount$finapplet_release(this.b.c);
                    return;
                }
                FLogUtilsKt.logOfflinePackage("从宿主应用获取的分包文件验证失败");
                if (!this.a.retryIfError() || this.a.getPackageRetryCount$finapplet_release(this.b.c) >= 3) {
                    this.b.d.a(aVarVerifyPackageFile$finapplet_release.a(), aVarVerifyPackageFile$finapplet_release.b());
                    this.a.removePackageRetryCount$finapplet_release(this.b.c);
                } else {
                    this.a.recordPackageRetryCount$finapplet_release(this.b.c);
                    this.b.a(this.c);
                }
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                FLogUtilsKt.logOfflinePackage("宿主应用执行error回调：" + str);
                if (!this.a.retryIfError() || this.a.getPackageRetryCount$finapplet_release(this.b.c) >= 3) {
                    this.b.d.a(i, str);
                    this.a.removePackageRetryCount$finapplet_release(this.b.c);
                } else {
                    this.a.recordPackageRetryCount$finapplet_release(this.b.c);
                    this.b.a(this.c);
                }
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onProgress(int i, String str) {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(Package r2, m mVar, FinCallback finCallback) {
            super(1);
            this.c = r2;
            this.d = mVar;
            this.e = finCallback;
        }

        public final void a(File archiveFile) {
            Intrinsics.checkParameterIsNotNull(archiveFile, "archiveFile");
            AbsOfflinePackageFactory absOfflinePackageFactoryK = PackageManager.this.k();
            if (absOfflinePackageFactoryK != null) {
                absOfflinePackageFactoryK.getPackageFile(PackageManager.this.i, PackageManager.this.h(), this.c, new a(absOfflinePackageFactoryK, this, archiveFile));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(File file) {
            a(file);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$o */
    /* JADX INFO: compiled from: PackageManager.kt */
    public static final class o extends FinSimpleCallback<File> {
        final /* synthetic */ FinCallback b;
        final /* synthetic */ String c;
        final /* synthetic */ Package d;

        o(FinCallback finCallback, String str, Package r4) {
            this.b = finCallback;
            this.c = str;
            this.d = r4;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            this.b.onError(i, str);
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(File result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            this.b.onProgress(102, this.c + Typography.amp + result.length());
            if (com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) this.d.getFtpkgUrl())) {
                PackageManager.this.a(this.d, result, (FinCallback<Package>) this.b);
            } else {
                PackageManager.this.b(this.d, result, this.b);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$p */
    /* JADX INFO: compiled from: PackageManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"getPackage", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class p extends Lambda implements Function0<Unit> {
        final /* synthetic */ Package c;
        final /* synthetic */ FinCallback d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$p$a */
        /* JADX INFO: compiled from: PackageManager.kt */
        public static final class a implements FinCallback<Package> {
            a() {
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Package r3) {
                FinCallback finCallback = p.this.d;
                ArrayList arrayList = new ArrayList();
                arrayList.add(p.this.c);
                finCallback.onSuccess(arrayList);
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                p.this.d.onError(i, str);
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onProgress(int i, String str) {
                p.this.d.onProgress(i, str);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(Package r2, FinCallback finCallback) {
            super(0);
            this.c = r2;
            this.d = finCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PackageManager.this.a(this.c, new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$q */
    /* JADX INFO: compiled from: PackageManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"com/finogeeks/lib/applet/modules/pack/PackageManager$getPackages$2", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "Lcom/finogeeks/lib/applet/rest/model/Package;", "onError", "", "code", "", com.umeng.analytics.pro.f.U, "", "onProgress", "status", "info", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class q implements FinCallback<Package> {
        final /* synthetic */ Package b;
        final /* synthetic */ FinCallback c;
        final /* synthetic */ Package d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$q$a */
        /* JADX INFO: compiled from: PackageManager.kt */
        public static final class a implements FinCallback<Package> {
            a() {
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Package r3) {
                FinCallback finCallback = q.this.c;
                ArrayList arrayList = new ArrayList();
                arrayList.add(q.this.d);
                arrayList.add(q.this.b);
                finCallback.onSuccess(arrayList);
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                q.this.c.onError(i, str);
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onProgress(int i, String str) {
                q.this.c.onProgress(i, str);
            }
        }

        q(Package r2, FinCallback finCallback, Package r4) {
            this.b = r2;
            this.c = finCallback;
            this.d = r4;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Package r3) {
            PackageManager.this.a(this.b, new a());
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int code, String error) {
            this.c.onError(code, error);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int status, String info) {
            this.c.onProgress(status, info);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$r */
    /* JADX INFO: compiled from: PackageManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/modules/pack/PackageManager;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class r extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<PackageManager>, Unit> {
        final /* synthetic */ Ref.ObjectRef c;
        final /* synthetic */ FinCallback d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$r$a */
        /* JADX INFO: compiled from: PackageManager.kt */
        public static final class a implements FinCallback<List<? extends Package>> {
            a() {
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(List<Package> result) {
                FinCallback finCallback;
                Intrinsics.checkParameterIsNotNull(result, "result");
                FLog.d$default("PackageManager", "initPackages getPackages onSuccess", null, 4, null);
                if (com.finogeeks.lib.applet.modules.ext.a.d(PackageManager.this.i) || (finCallback = r.this.d) == null) {
                    return;
                }
                finCallback.onSuccess(result);
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                FinCallback finCallback;
                if (com.finogeeks.lib.applet.modules.ext.a.d(PackageManager.this.i) || (finCallback = r.this.d) == null) {
                    return;
                }
                finCallback.onError(i, str);
            }

            @Override // com.finogeeks.lib.applet.interfaces.FinCallback
            public void onProgress(int i, String str) {
                if (com.finogeeks.lib.applet.modules.ext.a.d(PackageManager.this.i)) {
                    return;
                }
                FinCallback finCallback = r.this.d;
                if (finCallback != null) {
                    finCallback.onProgress(i, str);
                }
                PackageManager.this.a(i, str);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(Ref.ObjectRef objectRef, FinCallback finCallback) {
            super(1);
            this.c = objectRef;
            this.d = finCallback;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(com.finogeeks.lib.applet.modules.ext.b<PackageManager> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            PackageManager.a(PackageManager.this, (String) this.c.element, (FinCallback) new a(), false, false, 12, (Object) null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<PackageManager> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$s */
    /* JADX INFO: compiled from: PackageManager.kt */
    static final class s extends Lambda implements Function0<HashSet<String>> {
        public static final s b = new s();

        s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashSet<String> invoke() {
            return new HashSet<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$t */
    /* JADX INFO: compiled from: PackageManager.kt */
    static final class t extends Lambda implements Function0<HashSet<String>> {
        public static final t b = new t();

        t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashSet<String> invoke() {
            return new HashSet<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$u */
    /* JADX INFO: compiled from: PackageManager.kt */
    static final class u extends Lambda implements Function0<HashSet<String>> {
        public static final u b = new u();

        u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashSet<String> invoke() {
            return new HashSet<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$v */
    /* JADX INFO: compiled from: PackageManager.kt */
    static final class v extends Lambda implements Function0<AbsOfflinePackageFactory> {
        v() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AbsOfflinePackageFactory invoke() {
            String offlinePackageFactoryClass = PackageManager.this.j.getFinAppConfig().getOfflinePackageFactoryClass();
            if (offlinePackageFactoryClass != null) {
                return AbsOfflinePackageFactory.INSTANCE.a(offlinePackageFactoryClass);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$w */
    /* JADX INFO: compiled from: PackageManager.kt */
    public static final class w implements i1 {
        final /* synthetic */ String b;
        final /* synthetic */ Package c;
        final /* synthetic */ FinCallback d;
        final /* synthetic */ String e;
        final /* synthetic */ File f;

        w(String str, Package r3, FinCallback finCallback, String str2, File file) {
            this.b = str;
            this.c = r3;
            this.d = finCallback;
            this.e = str2;
            this.f = file;
        }

        @Override // com.finogeeks.lib.applet.utils.i1
        public void onFailure(String str) {
            FLog.d$default("PackageManager", "unzip ftpkg.z onFailure " + this.b + " : " + str, null, 4, null);
            this.d.onError(Error.ErrorCodeSubPackageUnZipFailed, PackageManager.this.i.getString(R.string.fin_applet_error_code_subpackage_unzip_failed));
        }

        @Override // com.finogeeks.lib.applet.utils.i1
        public void onSuccess() {
            FLog.d$default("PackageManager", "unzip ftpkg.z onSuccess " + this.b, null, 4, null);
            c1.a(PackageManager.this.i, PackageManager.this.h(), this.c);
            this.d.onProgress(104, this.e + Typography.amp + this.f.length());
            this.d.onSuccess(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$x */
    /* JADX INFO: compiled from: PackageManager.kt */
    public static final class x implements FinCallback<Object> {
        final /* synthetic */ FinCallback a;
        final /* synthetic */ Package b;
        final /* synthetic */ File c;

        x(FinCallback finCallback, Package r2, File file) {
            this.a = finCallback;
            this.b = r2;
            this.c = file;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            this.c.delete();
            this.a.onError(i, str);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int i, String str) {
            this.a.onProgress(i, str);
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(Object obj) {
            this.a.onSuccess(this.b);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.h.a$y */
    /* JADX INFO: compiled from: PackageManager.kt */
    public static final class y implements i1 {
        final /* synthetic */ String b;
        final /* synthetic */ File c;
        final /* synthetic */ Package d;
        final /* synthetic */ FinCallback e;
        final /* synthetic */ String f;
        final /* synthetic */ File g;

        y(String str, File file, Package r4, FinCallback finCallback, String str2, File file2) {
            this.b = str;
            this.c = file;
            this.d = r4;
            this.e = finCallback;
            this.f = str2;
            this.g = file2;
        }

        @Override // com.finogeeks.lib.applet.utils.i1
        public void onFailure(String str) {
            FLog.d$default("PackageManager", "unzipFile onFailure " + this.b + " : " + str, null, 4, null);
            this.e.onError(Error.ErrorCodeSubPackageUnZipFailed, PackageManager.this.i.getString(R.string.fin_applet_error_code_subpackage_unzip_failed));
        }

        @Override // com.finogeeks.lib.applet.utils.i1
        public void onSuccess() throws IOException {
            FLog.d$default("PackageManager", "unzipFile onSuccess " + this.b, null, 4, null);
            new File(this.c, c1.a(this.d, false)).createNewFile();
            this.e.onProgress(104, this.f + Typography.amp + this.g.length());
            this.e.onSuccess(null);
        }
    }

    public PackageManager(Activity activity, Host host) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.i = activity;
        this.j = host;
        this.b = new HashMap<>();
        this.c = LazyKt.lazy(t.b);
        this.d = LazyKt.lazy(s.b);
        this.e = LazyKt.lazy(u.b);
        this.h = LazyKt.lazy(new v());
    }

    private final AppConfig f() {
        return this.j.getAppConfig();
    }

    private final FinAppDownloader g() {
        return this.j.u().g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinAppInfo h() {
        return this.j.getC();
    }

    private final HashSet<String> i() {
        Lazy lazy = this.d;
        KProperty kProperty = k[1];
        return (HashSet) lazy.getValue();
    }

    private final HashSet<String> j() {
        Lazy lazy = this.c;
        KProperty kProperty = k[0];
        return (HashSet) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbsOfflinePackageFactory k() {
        Lazy lazy = this.h;
        KProperty kProperty = k[3];
        return (AbsOfflinePackageFactory) lazy.getValue();
    }

    private final List<Package> l() {
        return h().getPackages();
    }

    private final void m() {
        if (l() != null) {
            List<Package> listL = l();
            if (listL == null) {
                Intrinsics.throwNpe();
            }
            if (!listL.isEmpty()) {
                List<Package> listL2 = l();
                if (listL2 == null) {
                    Intrinsics.throwNpe();
                }
                Iterator<Package> it = listL2.iterator();
                while (it.hasNext()) {
                    Package next = it.next();
                    if ((next != null ? next.getPages() : null) != null) {
                        HashSet<String> hashSet = new HashSet<>();
                        Iterator<String> it2 = next.getPages().iterator();
                        while (it2.hasNext()) {
                            String pageName = f().replacePluginUrl(it2.next());
                            Intrinsics.checkExpressionValueIsNotNull(pageName, "pageName");
                            if (StringsKt.endsWith$default(pageName, ".html", false, 2, (Object) null)) {
                                hashSet.add(StringsKt.removeSuffix(pageName, (CharSequence) ".html"));
                            } else if (StringsKt.endsWith$default(pageName, ".webview.js", false, 2, (Object) null)) {
                                hashSet.add(StringsKt.removeSuffix(pageName, (CharSequence) ".webview.js"));
                            } else if (StringsKt.endsWith$default(pageName, ".appservice.js", false, 2, (Object) null)) {
                                hashSet.add(StringsKt.removeSuffix(pageName, (CharSequence) ".appservice.js"));
                            } else {
                                hashSet.add(pageName);
                            }
                        }
                        String name = next.getName();
                        if (name != null) {
                            this.b.put(name, hashSet);
                        }
                    }
                }
            }
        }
        this.a = true;
    }

    public final HashSet<String> b() {
        Lazy lazy = this.e;
        KProperty kProperty = k[2];
        return (HashSet) lazy.getValue();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getF() {
        return this.f;
    }

    public final Package c(String str) {
        Object obj = null;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        String str2 = StringsKt.endsWith$default(str, "/", false, 2, (Object) null) ? StringsKt.removeSuffix(str, (CharSequence) "/") + "_" : str;
        FLog.d$default("PackageManager", "checkPreDownloadSubpackages nameOrRoot : " + str + " ; nameOrRootFind : " + str2, null, 4, null);
        List<Package> listL = l();
        if (listL == null) {
            return null;
        }
        for (Object obj2 : listL) {
            Package r4 = (Package) obj2;
            if (!Intrinsics.areEqual(r4 != null ? r4.getName() : null, str)) {
                if (!Intrinsics.areEqual(r4 != null ? r4.getRoot() : null, str)) {
                    if (!Intrinsics.areEqual(r4 != null ? r4.getName() : null, str2)) {
                        if (Intrinsics.areEqual(r4 != null ? r4.getRoot() : null, str2)) {
                        }
                    }
                }
            }
            obj = obj2;
        }
        return (Package) obj;
    }

    public final File d(String str) {
        File fileB = c1.b(this.i, h().getFinStoreConfig().getStoreName(), h().getFrameworkVersion(), h().getAppId(), str);
        Intrinsics.checkExpressionValueIsNotNull(fileB, "StorageUtil.getMiniAppSt…       packName\n        )");
        return fileB;
    }

    public final boolean e(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        return i().contains(str);
    }

    public final void f(String str) {
        if (str == null || StringsKt.isBlank(str) || !j().add(str)) {
            return;
        }
        FLog.d$default("PackageManager", "onPackageJSLoad " + j(), null, 4, null);
    }

    public final void b(boolean z) {
        this.f = z;
    }

    public final boolean b(Package r3) {
        return c1.e(this.i, h(), r3);
    }

    public final void a(boolean z) {
        this.g = z;
    }

    public final Package b(String str) {
        String strI = com.finogeeks.lib.applet.modules.ext.u.i(str);
        if (StringsKt.isBlank(strI)) {
            return null;
        }
        if (!this.a) {
            m();
        }
        for (Map.Entry<String, HashSet<String>> entry : this.b.entrySet()) {
            String key = entry.getKey();
            if (entry.getValue().contains(strI)) {
                List<Package> listL = l();
                if (listL == null) {
                    Intrinsics.throwNpe();
                }
                Iterator<Package> it = listL.iterator();
                while (it.hasNext()) {
                    Package next = it.next();
                    if (Intrinsics.areEqual(next != null ? next.getName() : null, key)) {
                        return next;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v25, types: [T, java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, java.lang.String] */
    public final void a(FinCallback<List<Package>> finCallback) {
        Package packageB;
        Package packageA;
        List<String> pages;
        T t2;
        ?? r1;
        if (h().isLocalApplet()) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? rootPath = f().getRootPath();
        Intrinsics.checkExpressionValueIsNotNull(rootPath, "appConfig.rootPath");
        objectRef.element = rootPath;
        FinAppInfo.StartParams startParams = this.j.v().getStartParams();
        FLog.d$default("PackageManager", "initPackages startParams : " + startParams, null, 4, null);
        if (startParams != null && (r1 = startParams.pageURL) != 0 && !StringsKt.isBlank(r1)) {
            objectRef.element = r1;
        }
        objectRef.element = StringsKt.removePrefix((String) objectRef.element, (CharSequence) "/");
        if (StringsKt.isBlank((String) objectRef.element) && (packageA = a()) != null && (pages = packageA.getPages()) != null && !pages.isEmpty()) {
            String str = pages.get(0);
            if (str == null) {
                t2 = str;
                t2 = "";
            }
            t2 = str;
            objectRef.element = t2;
        }
        FLog.d$default("PackageManager", "initPackages path : " + ((String) objectRef.element), null, 4, null);
        Package packageA2 = a();
        if (!StringsKt.isBlank((String) objectRef.element) && (packageB = b((String) objectRef.element)) != null) {
            packageA2 = packageB;
        }
        FLog.d$default("PackageManager", "initPackages pack : " + packageA2, null, 4, null);
        if (packageA2 != null) {
            com.finogeeks.lib.applet.modules.ext.d.a(this, null, new r(objectRef, finCallback), 1, null);
        } else if (finCallback != null) {
            finCallback.onError(Error.ErrorCodePageNotFound, com.finogeeks.lib.applet.modules.ext.u.a(this.i.getString(R.string.fin_applet_page_not_found_notice), null, 1, null));
        }
    }

    public final File d() {
        String frameworkVersion = h().getFrameworkVersion();
        if (TextUtils.isEmpty(frameworkVersion)) {
            frameworkVersion = FrameworkInfo.FRAMEWORK_EMPTY_VERSION;
        }
        File fileC = c1.c(this.i, h().getFinStoreConfig().getStoreName(), frameworkVersion, h().getAppId());
        Intrinsics.checkExpressionValueIsNotNull(fileC, "StorageUtil.getStreamLoa…inAppInfo.appId\n        )");
        return fileC;
    }

    private final File b(Package r2, FinAppInfo finAppInfo) {
        Activity activity = this.i;
        if (finAppInfo == null) {
            finAppInfo = h();
        }
        File fileB = c1.b(activity, finAppInfo, r2);
        Intrinsics.checkExpressionValueIsNotNull(fileB, "StorageUtil.getPackageAr…?: this.finAppInfo, pack)");
        return fileB;
    }

    static /* synthetic */ File b(PackageManager packageManager, Package r1, FinAppInfo finAppInfo, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            finAppInfo = null;
        }
        return packageManager.c(r1, finAppInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [T, com.finogeeks.lib.applet.rest.model.Package] */
    /* JADX WARN: Type inference failed for: r6v9, types: [T, com.finogeeks.lib.applet.rest.model.Package, java.lang.Object] */
    private final void b(FinCallback<List<Package>> finCallback) {
        Object next;
        Package r7;
        if (h().isGame()) {
            List<Package> listL = l();
            if (listL == null || listL.isEmpty()) {
                finCallback.onError(Error.ErrorCodePageNotFound, com.finogeeks.lib.applet.modules.ext.u.a(this.i.getString(R.string.fin_applet_page_not_found_notice), null, 1, null));
                return;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = null;
            FinAppInfo.StartParams startParams = this.j.v().getStartParams();
            FLog.d$default("PackageManager", "getGameEntryPackage startParams=" + startParams, null, 4, null);
            if (startParams != null) {
                String str = startParams.pageURL;
                StringBuilder sb = new StringBuilder("getGameEntryPackage path=");
                sb.append(str);
                sb.append(" packages.size=");
                List<Package> listL2 = l();
                if (listL2 == null) {
                    Intrinsics.throwNpe();
                }
                sb.append(listL2.size());
                FLog.d$default("PackageManager", sb.toString(), null, 4, null);
                List<Package> listL3 = l();
                if (listL3 == null) {
                    Intrinsics.throwNpe();
                }
                for (Package r6 : listL3) {
                    if (r6 != 0) {
                        FLog.d$default("PackageManager", "getGameEntryPackage pkg=" + r6, null, 4, null);
                        if (Intrinsics.areEqual(r6.getName(), "__APP__")) {
                            objectRef.element = r6;
                            break;
                        }
                    }
                }
            } else {
                List<Package> listL4 = l();
                if (listL4 == null) {
                    Intrinsics.throwNpe();
                }
                Iterator<T> it = listL4.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        r7 = (Package) next;
                    }
                } while (!Intrinsics.areEqual(r7 != null ? r7.getName() : null, "__APP__"));
                objectRef.element = (Package) next;
            }
            FLog.d$default("PackageManager", "getGameEntryPackage mainPkg=" + ((Package) objectRef.element), null, 4, null);
            Package r1 = (Package) objectRef.element;
            if (r1 == null) {
                finCallback.onError(-3, this.i.getString(R.string.fin_game_no_entry_package));
                return;
            }
            boolean zB = com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) r1.getFtpkgUrl());
            if (zB && c1.f(this.i, h(), (Package) objectRef.element)) {
                com.finogeeks.lib.applet.m.a.a.c();
                finCallback.onSuccess(CollectionsKt.listOf((Package) objectRef.element));
                return;
            }
            File fileA = c1.a(this.i, h());
            String filename = ((Package) objectRef.element).getFilename();
            if (filename == null) {
                Intrinsics.throwNpe();
            }
            File file = new File(fileA, filename);
            File file2 = new File(f().getMiniAppSourcePath(this.i));
            FilesKt.deleteRecursively(file2);
            if (!zB && file.exists() && Intrinsics.areEqual(((Package) objectRef.element).getFileMd5(), com.finogeeks.lib.applet.utils.s.c(file))) {
                if (c1.e(this.i, h(), (Package) objectRef.element)) {
                    finCallback.onSuccess(CollectionsKt.listOf((Package) objectRef.element));
                    return;
                } else {
                    a((Package) objectRef.element, file, file2, null, null, new g(finCallback, objectRef));
                    return;
                }
            }
            if (file.exists()) {
                file.delete();
            }
            g().a(h(), (Package) objectRef.element, new h(objectRef, finCallback, file2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, String str) {
        String str2;
        String strSubstringAfter$default;
        String strSubstringAfter$default2;
        c cVar = new c();
        Long lValueOf = null;
        switch (i2) {
            case 101:
                c.a(cVar, "download_sub_package_start", str != null ? str : "", null, 4, null);
                break;
            case 102:
                String strSubstringBefore$default = str != null ? StringsKt.substringBefore$default(str, ContainerUtils.FIELD_DELIMITER, (String) null, 2, (Object) null) : null;
                str2 = strSubstringBefore$default != null ? strSubstringBefore$default : "";
                if (str != null && (strSubstringAfter$default = StringsKt.substringAfter$default(str, ContainerUtils.FIELD_DELIMITER, (String) null, 2, (Object) null)) != null) {
                    lValueOf = Long.valueOf(Long.parseLong(strSubstringAfter$default));
                }
                cVar.a("download_sub_package_done", str2, lValueOf);
                break;
            case 103:
                c.a(cVar, "unzip_sub_package_start", str != null ? str : "", null, 4, null);
                break;
            case 104:
                String strSubstringBefore$default2 = str != null ? StringsKt.substringBefore$default(str, ContainerUtils.FIELD_DELIMITER, (String) null, 2, (Object) null) : null;
                str2 = strSubstringBefore$default2 != null ? strSubstringBefore$default2 : "";
                if (str != null && (strSubstringAfter$default2 = StringsKt.substringAfter$default(str, ContainerUtils.FIELD_DELIMITER, (String) null, 2, (Object) null)) != null) {
                    lValueOf = Long.valueOf(Long.parseLong(strSubstringAfter$default2));
                }
                cVar.a("unzip_sub_package_done", str2, lValueOf);
                break;
        }
    }

    public final boolean a(Package pack) {
        Intrinsics.checkParameterIsNotNull(pack, "pack");
        return Intrinsics.areEqual(pack.getName(), "__APP__");
    }

    public final Package a() {
        List<Package> listL = l();
        Object obj = null;
        if (listL == null) {
            return null;
        }
        for (Object obj2 : listL) {
            Package r3 = (Package) obj2;
            if (r3 != null && a(r3)) {
                obj = obj2;
                break;
            }
        }
        return (Package) obj;
    }

    public final File a(Package pack, FinAppInfo finAppInfo) {
        Intrinsics.checkParameterIsNotNull(pack, "pack");
        Activity activity = this.i;
        if (finAppInfo == null) {
            finAppInfo = h();
        }
        return new File(c1.a(activity, finAppInfo), pack.getName() + '.' + (com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) pack.getFtpkgUrl()) ? "ftpkg.z" : "zip"));
    }

    static /* synthetic */ File a(PackageManager packageManager, Package r1, FinAppInfo finAppInfo, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            finAppInfo = null;
        }
        return packageManager.b(r1, finAppInfo);
    }

    public static /* synthetic */ void a(PackageManager packageManager, String str, FinCallback finCallback, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            z2 = true;
        }
        packageManager.a(str, (FinCallback<List<Package>>) finCallback, z, z2);
    }

    public final synchronized void a(String str, FinCallback<List<Package>> callback, boolean z, boolean z2) {
        Package packageB;
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        boolean zIsGame = h().isGame();
        FLog.d$default("PackageManager", "getPackages path:" + str + " isGame=" + zIsGame, null, 4, null);
        if (zIsGame) {
            b(callback);
            return;
        }
        if (str != null && !StringsKt.isBlank(str)) {
            File fileC = c();
            if (!this.f) {
                if (new File(fileC, str).exists()) {
                    callback.onSuccess(CollectionsKt.emptyList());
                } else {
                    callback.onError(Error.ErrorCodePageNotFound, com.finogeeks.lib.applet.modules.ext.u.a(this.i.getString(R.string.fin_applet_page_not_found_notice), null, 1, null));
                }
                return;
            }
            if (z) {
                packageB = c(str);
            } else {
                packageB = b(str);
            }
            if (packageB == null) {
                callback.onError(Error.ErrorCodePageNotFound, com.finogeeks.lib.applet.modules.ext.u.a(this.i.getString(R.string.fin_applet_page_not_found_notice), null, 1, null));
                return;
            }
            boolean zA = a(packageB);
            Boolean independent = packageB.getIndependent();
            boolean zBooleanValue = independent != null ? independent.booleanValue() : false;
            FLog.d$default("PackageManager", "getPackages isAppPackage=" + zA + " independent=" + zBooleanValue, null, 4, null);
            p pVar = new p(packageB, callback);
            if (!zA && !zBooleanValue) {
                Package packageA = a();
                if (packageA == null) {
                    callback.onError(Error.ErrorCodePageNotFound, com.finogeeks.lib.applet.modules.ext.u.a(this.i.getString(R.string.fin_applet_page_not_found_notice), null, 1, null));
                    return;
                } else {
                    a(packageA, new q(packageB, callback, packageA));
                    return;
                }
            }
            pVar.invoke2();
            return;
        }
        callback.onError(Error.ErrorCodePageNotFound, com.finogeeks.lib.applet.modules.ext.u.a(this.i.getString(R.string.fin_applet_page_not_found_notice), null, 1, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.finogeeks.lib.applet.i.h.a$b] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, com.finogeeks.lib.applet.i.h.a$b] */
    public final b a(String str, FinCallback<File> callback) {
        T bVar;
        String ftpkgUrl;
        PackageManager packageManager = this;
        String moduleName = str;
        Intrinsics.checkParameterIsNotNull(moduleName, "moduleName");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        j jVar = packageManager.new j(callback);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        int i2 = 0;
        objectRef.element = new b(0, 0);
        List<Package> listL = l();
        if (listL != null) {
            for (Package r15 : listL) {
                if (Intrinsics.areEqual(r15 != null ? r15.getRoot() : null, moduleName)) {
                    File fileA = c1.a(packageManager.i, h());
                    String filename = r15.getFilename();
                    if (filename == null) {
                        Intrinsics.throwNpe();
                    }
                    File file = new File(fileA, filename);
                    File file2 = new File(f().getMiniAppSourcePath(packageManager.i));
                    File fileD = packageManager.d(r15.getName());
                    if (com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) r15.getFtpkgUrl()) && fileD.exists()) {
                        callback.onSuccess(fileD);
                        objectRef.element = new b(1, i2);
                    } else {
                        if (file.exists() && ((ftpkgUrl = r15.getFtpkgUrl()) == null || ftpkgUrl.length() == 0)) {
                            jVar.a(r15, file, file2);
                            bVar = new b(1, (int) file.length());
                        } else {
                            g().a(h(), r15, new i(r15, file2, this, str, callback, objectRef, jVar));
                            bVar = new b(2, 0);
                        }
                        objectRef.element = bVar;
                        packageManager = this;
                        moduleName = str;
                        i2 = 0;
                    }
                } else {
                    packageManager = this;
                    moduleName = str;
                }
            }
        }
        return (b) objectRef.element;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    public final synchronized void a(Package pack, FinCallback<Package> callback) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(pack, "pack");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (h().isLocalAssetsApplet()) {
            b(pack, callback);
            return;
        }
        if (h().isLocalApplet()) {
            c(pack, callback);
            return;
        }
        String name = pack.getName();
        if (name != null && name.length() != 0) {
            if (b().contains(pack.getName())) {
                callback.onSuccess(pack);
                return;
            }
            if (!this.g && b(pack)) {
                callback.onSuccess(pack);
                return;
            }
            if (this.g && c1.f(this.i, h(), pack)) {
                callback.onSuccess(pack);
                return;
            }
            File fileA = a(this, pack, null, 2, null);
            File fileB = b(this, pack, null, 2, null);
            if (this.g) {
                boolean zExists = fileA.exists();
                String strD = com.finogeeks.lib.applet.utils.s.d(fileA);
                String ftpkgSha256 = pack.getFtpkgSha256();
                if (zExists && Intrinsics.areEqual(ftpkgSha256, strD)) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                boolean zExists2 = fileB.exists();
                String strC = com.finogeeks.lib.applet.utils.s.c(fileB);
                String fileMd5 = pack.getFileMd5();
                if (zExists2 && Intrinsics.areEqual(fileMd5, strC)) {
                    z = false;
                } else {
                    z = true;
                }
            }
            FLog.d$default("PackageManager", "getPackage name:" + pack.getName() + " needDownload:" + z + " pack:" + pack, null, 4, null);
            if (!z) {
                if (this.g) {
                    a(pack, fileA, callback);
                } else {
                    b(pack, fileB, callback);
                }
                return;
            } else {
                String name2 = pack.getName();
                if (name2 == null) {
                    name2 = "";
                }
                callback.onProgress(101, name2);
                g().a(h(), pack, new o(callback, name2, pack));
                return;
            }
        }
        callback.onError(Error.ErrorCodeUnknown, this.i.getString(R.string.fin_applet_error_code_subpackage_file_not_exist));
    }

    public final void a(List<Package> packages, Function3<? super Boolean, ? super Integer, ? super String, Unit> onResult) {
        Intrinsics.checkParameterIsNotNull(packages, "packages");
        Intrinsics.checkParameterIsNotNull(onResult, "onResult");
        int size = packages.size();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        l lVar = new l(intRef, size, onResult);
        Iterator<T> it = packages.iterator();
        while (it.hasNext()) {
            b((Package) it.next(), new k(this, lVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Package r11, File file, FinCallback<Package> finCallback) {
        finCallback.onProgress(103, "unzipFtpkgPackageAsyncWithoutDuplicate start");
        String name = r11.getName();
        l1.a(file.getAbsolutePath(), d(name).getAbsolutePath(), new w(file.getName(), r11, finCallback, name, file));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Package r15, File file, File file2, Map<String, String> map, List<String> list, FinCallback<Object> finCallback) {
        String name = r15.getName();
        if (name == null) {
            name = "";
        }
        String str = name;
        finCallback.onProgress(103, str);
        String name2 = file.getName();
        String absolutePath = file.getAbsolutePath();
        String absolutePath2 = file2.getAbsolutePath();
        String password = r15.getPassword();
        String strA = b0.a("miniprogram" + h().getAppId());
        Intrinsics.checkExpressionValueIsNotNull(strA, "MD5Utils.getMD5String(\"m…gram${finAppInfo.appId}\")");
        l1.a(absolutePath, absolutePath2, com.finogeeks.lib.applet.modules.ext.u.a(password, strA), map, list, new y(name2, file2, r15, finCallback, str, file));
    }

    public final boolean a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        return i().containsAll(list);
    }

    public final void a(String str) {
        FLog.d$default("PackageManager", "checkPreDownloadSubpackages " + str, null, 4, null);
        if (this.f) {
            AppConfig.PreloadRuleItem preloadRuleItem = f().getPreloadRuleItem(str);
            FLog.d$default("PackageManager", "checkPreDownloadSubpackages preloadRuleItem : " + preloadRuleItem, null, 4, null);
            if (preloadRuleItem == null) {
                return;
            }
            List<String> packages = preloadRuleItem.getPackages();
            FLog.d$default("PackageManager", "checkPreDownloadSubpackages packages : " + packages, null, 4, null);
            if (packages == null || packages.isEmpty()) {
                return;
            }
            d dVar = new d();
            List<String> packages2 = preloadRuleItem.getPackages();
            Intrinsics.checkExpressionValueIsNotNull(packages2, "preloadRuleItem.packages");
            dVar.a(CollectionsKt.joinToString$default(packages2, null, null, null, 0, null, null, 63, null));
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (String packageNameOrRoot : packages) {
                Package packageC = c(packageNameOrRoot);
                if (packageC == null) {
                    Intrinsics.checkExpressionValueIsNotNull(packageNameOrRoot, "packageNameOrRoot");
                    arrayList.add(packageNameOrRoot);
                }
                if (packageC != null) {
                    arrayList2.add(packageC);
                }
            }
            FLog.d$default("PackageManager", "checkPreDownloadSubpackages preDownloadPackages : " + arrayList2, null, 4, null);
            if (Intrinsics.areEqual(preloadRuleItem.getNetwork(), AppConfig.PRELOAD_RULE_NETWORK_WIFI) && !com.finogeeks.lib.applet.modules.common.c.c(this.i)) {
                FLog.d$default("PackageManager", "checkPreDownloadSubpackages current network is not WiFi", null, 4, null);
                StringBuilder sb = new StringBuilder("fail: network type does not match, '");
                String strA = com.finogeeks.lib.applet.modules.common.c.a(this.i);
                if (strA == null) {
                    strA = "none";
                }
                sb.append(strA);
                sb.append("' !== 'wifi'");
                dVar.a(sb.toString());
                return;
            }
            com.finogeeks.lib.applet.modules.ext.d.a(this, null, new f(arrayList, new e(new ArrayList(), new ArrayList(), packages.size(), packages, dVar), arrayList2), 1, null);
        }
    }

    private final void b(Package r4, FinCallback<Package> finCallback) {
        if (b(r4)) {
            finCallback.onSuccess(r4);
            return;
        }
        File fileB = b(this, r4, null, 2, null);
        if (!fileB.exists()) {
            try {
                InputStream inputStreamOpen = this.i.getAssets().open(r4.getName() + ".zip");
                Intrinsics.checkExpressionValueIsNotNull(inputStreamOpen, "activity.assets.open(packageFileName)");
                com.finogeeks.lib.applet.utils.s.a(inputStreamOpen, fileB.getAbsolutePath());
            } catch (Exception e2) {
                e2.printStackTrace();
                finCallback.onError(Error.ErrorCodeGetLocalSubPackageFileFailed, this.i.getString(R.string.fin_applet_error_code_get_local_subpackage_file_failed));
                return;
            }
        }
        b(r4, fileB, finCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Package r10, File file, FinCallback<Package> finCallback) {
        finCallback.onProgress(1, "unzipPackageSyncWithoutDuplicate start");
        ArrayList arrayList = new ArrayList();
        File fileC = c();
        a aVar = l;
        if (!aVar.b(fileC)) {
            arrayList.add("view-lazy.html");
            arrayList.add("view.html");
        }
        if (!aVar.a(fileC)) {
            arrayList.add("common.app.js");
            arrayList.add("pageframe.js");
            arrayList.add("webview.app.js");
        }
        a(r10, file, fileC, MapsKt.mapOf(TuplesKt.to("__subPackageConfig.json", aVar.b(r10)), TuplesKt.to("appservice.app.js", aVar.a(r10))), arrayList, new x(finCallback, r10, file));
    }

    public final void b(List<String> list) {
        if (list == null || list.isEmpty() || !j().addAll(list)) {
            return;
        }
        FLog.d$default("PackageManager", "onPackageJSLoad " + j(), null, 4, null);
    }

    private final File c(Package r2, FinAppInfo finAppInfo) {
        Activity activity = this.i;
        if (finAppInfo == null) {
            finAppInfo = h();
        }
        File fileC = c1.c(activity, finAppInfo, r2);
        Intrinsics.checkExpressionValueIsNotNull(fileC, "StorageUtil.getPackageAr…?: this.finAppInfo, pack)");
        return fileC;
    }

    public final File c() {
        File fileB = c1.b(this.i, h().getFinStoreConfig().getStoreName(), h().getFrameworkVersion(), h().getAppId());
        Intrinsics.checkExpressionValueIsNotNull(fileB, "StorageUtil.getMiniAppSo…inAppInfo.appId\n        )");
        return fileB;
    }

    private final void c(Package r5, FinCallback<Package> finCallback) {
        m mVar = new m(finCallback);
        n nVar = new n(r5, mVar, finCallback);
        FLogUtilsKt.logOfflinePackage("尝试获取分包：" + r5.getFilename());
        if (b(r5)) {
            FLogUtilsKt.logOfflinePackage("分包文件解压后的目录及相关文件已存在，开始加载");
            finCallback.onSuccess(r5);
            return;
        }
        FLogUtilsKt.logOfflinePackage("分包文件解压后的目录及相关文件不存在，开始检查分包文件");
        File fileB = b(this, r5, null, 2, null);
        if (fileB.exists()) {
            FLogUtilsKt.logOfflinePackage("分包文件已存在，开始解压并加载");
            b(r5, fileB, finCallback);
            return;
        }
        FLogUtilsKt.logOfflinePackage("分包文件不存在，开始从宿主应用获取");
        if (k() == null) {
            FLogUtilsKt.logOfflinePackage("宿主应用分包工厂类实例化失败，错误");
            mVar.a(Error.ErrorCodeNoPackageFactory, this.i.getString(R.string.fin_applet_error_code_no_package_factory));
        }
        nVar.a(fileB);
    }

    public final void c(List<String> list) {
        if (list == null || list.isEmpty() || !i().addAll(list)) {
            return;
        }
        FLog.d$default("PackageManager", "onPackageJSLoadCompleted " + i(), null, 4, null);
    }
}
