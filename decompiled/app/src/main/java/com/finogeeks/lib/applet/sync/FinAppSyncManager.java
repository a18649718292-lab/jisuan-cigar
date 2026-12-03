package com.finogeeks.lib.applet.sync;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.i.pack.PackageManager;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.model.FinAppUnzippedInfo;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.ext.d;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.i1;
import com.finogeeks.lib.applet.utils.l1;
import com.finogeeks.lib.applet.utils.s;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.n.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppSyncManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/sync/FinAppSyncManager;", "", "<init>", "()V", "Landroid/content/Context;", f.X, "", "appId", "appType", "appVersion", "appMd5", "appFtpkgSha256", "finAppStoreName", "frameworkVersion", "", "isSubpackagesLoad", "isOpenNewVersionApp", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Z", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;", "callback", "", "syncMiniApp", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/modules/callback/FinSimpleCallback;)V", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppSyncManager {
    public static final a a = new a(null);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.c$a */
    /* JADX INFO: compiled from: FinAppSyncManager.kt */
    public static final class a {
        private a() {
        }

        public final void a(Context context, String appId, String appType, String appVersion, String appMd5, String appFtpkgSha256, String finAppStoreName, String frameworkVersion, boolean z) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(appId, "appId");
            Intrinsics.checkParameterIsNotNull(appType, "appType");
            Intrinsics.checkParameterIsNotNull(appVersion, "appVersion");
            Intrinsics.checkParameterIsNotNull(appMd5, "appMd5");
            Intrinsics.checkParameterIsNotNull(appFtpkgSha256, "appFtpkgSha256");
            Intrinsics.checkParameterIsNotNull(finAppStoreName, "finAppStoreName");
            Intrinsics.checkParameterIsNotNull(frameworkVersion, "frameworkVersion");
            c1.a(context, finAppStoreName, frameworkVersion, appId, new FinAppUnzippedInfo(appId, appType, appVersion, appMd5, appFtpkgSha256, z));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.c$b */
    /* JADX INFO: compiled from: FinAppSyncManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/modules/ext/AnkoAsyncContext;", "Lcom/finogeeks/lib/applet/sync/FinAppSyncManager;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<FinAppSyncManager>, Unit> {
        final /* synthetic */ Host c;
        final /* synthetic */ FragmentActivity d;
        final /* synthetic */ Function3 e;
        final /* synthetic */ FinSimpleCallback f;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.c$b$a */
        /* JADX INFO: compiled from: FinAppSyncManager.kt */
        public static final class a implements i1 {
            final /* synthetic */ Ref.ObjectRef b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ String f;
            final /* synthetic */ String g;
            final /* synthetic */ String h;
            final /* synthetic */ String i;

            a(Ref.ObjectRef objectRef, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
                this.b = objectRef;
                this.c = str;
                this.d = str2;
                this.e = str3;
                this.f = str4;
                this.g = str5;
                this.h = str6;
                this.i = str7;
            }

            @Override // com.finogeeks.lib.applet.utils.i1
            public void onFailure(String str) {
                FLog.d$default("FinAppSyncManager", "onFailure : " + str, null, 4, null);
                b.this.e.invoke(false, Integer.valueOf(Error.ErrorCodeAppUnZipError), b.this.d.getString(R.string.fin_applet_unzip_failed));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.finogeeks.lib.applet.utils.i1
            public void onSuccess() {
                FLog.d$default("FinAppSyncManager", "onSuccess", null, 4, null);
                b.this.f.onProgress(104, String.valueOf(new File((String) this.b.element).length()));
                b.this.e.invoke(true, null, null);
                a aVar = FinAppSyncManager.a;
                FragmentActivity fragmentActivity = b.this.d;
                String str = this.c;
                String str2 = this.d;
                String str3 = this.e;
                String str4 = this.f;
                String str5 = this.g;
                String finAppStoreName = this.h;
                Intrinsics.checkExpressionValueIsNotNull(finAppStoreName, "finAppStoreName");
                String frameworkVersion = this.i;
                Intrinsics.checkExpressionValueIsNotNull(frameworkVersion, "frameworkVersion");
                aVar.a(fragmentActivity, str, str2, str3, str4, str5, finAppStoreName, frameworkVersion, false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Host host, FragmentActivity fragmentActivity, Function3 function3, FinSimpleCallback finSimpleCallback) {
            super(1);
            this.c = host;
            this.d = fragmentActivity;
            this.e = function3;
            this.f = finSimpleCallback;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.String] */
        public final void a(com.finogeeks.lib.applet.modules.ext.b<FinAppSyncManager> receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            FinAppInfo c = this.c.getC();
            String appId = c.getAppId();
            String str = appId != null ? appId : "";
            String appType = c.getAppType();
            String str2 = appType != null ? appType : "";
            String appVersion = c.getAppVersion();
            String str3 = appVersion != null ? appVersion : "";
            String md5 = c.getMd5();
            String str4 = md5 != null ? md5 : "";
            String ftpkgSha256 = c.getFtpkgSha256();
            String str5 = ftpkgSha256 != null ? ftpkgSha256 : "";
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = c.getAppPath();
            String finAppStoreName = c.getFinStoreConfig().getStoreName();
            boolean zIsLocalAssetsApplet = c.isLocalAssetsApplet();
            String frameworkVersion = c.getFrameworkVersion();
            List<Package> packages = c.getPackages();
            PackageManager packageManager = this.c.v().getPackageManager();
            packageManager.b(!(packages == null || packages.isEmpty()));
            File fileB = c1.b(this.d, finAppStoreName, frameworkVersion, str);
            Intrinsics.checkExpressionValueIsNotNull(fileB, "StorageUtil.getMiniAppSo…      appId\n            )");
            String absolutePath = fileB.getAbsolutePath();
            if (packageManager.getF()) {
                if (packages == null || packages.isEmpty()) {
                    this.e.invoke(false, Integer.valueOf(Error.ErrorCodePackageJsonNull), u.a(this.d.getString(R.string.fin_applet_package_json_null), null, 1, null));
                    return;
                }
                if (zIsLocalAssetsApplet) {
                    packageManager.a(packages, this.e);
                    return;
                }
                FinAppSyncManager finAppSyncManager = FinAppSyncManager.this;
                FragmentActivity fragmentActivity = this.d;
                Intrinsics.checkExpressionValueIsNotNull(finAppStoreName, "finAppStoreName");
                Intrinsics.checkExpressionValueIsNotNull(frameworkVersion, "frameworkVersion");
                if (!finAppSyncManager.a(fragmentActivity, str, str2, str3, str4, str5, finAppStoreName, frameworkVersion, true)) {
                    this.e.invoke(true, null, null);
                    return;
                }
                s.b(absolutePath);
                FinAppSyncManager.a.a(this.d, str, str2, str3, str4, str5, finAppStoreName, frameworkVersion, true);
                this.e.invoke(true, null, null);
                return;
            }
            FinAppSyncManager finAppSyncManager2 = FinAppSyncManager.this;
            FragmentActivity fragmentActivity2 = this.d;
            Intrinsics.checkExpressionValueIsNotNull(finAppStoreName, "finAppStoreName");
            Intrinsics.checkExpressionValueIsNotNull(frameworkVersion, "frameworkVersion");
            if (!finAppSyncManager2.a(fragmentActivity2, str, str2, str3, str4, str5, finAppStoreName, frameworkVersion, false)) {
                this.e.invoke(true, null, null);
                return;
            }
            if (zIsLocalAssetsApplet) {
                try {
                    String str6 = str + ".zip";
                    InputStream inputStreamOpen = this.d.getAssets().open(str6);
                    Intrinsics.checkExpressionValueIsNotNull(inputStreamOpen, "activity.assets.open(appFileName)");
                    objectRef.element = c1.b(this.d, c) + str6;
                    s.a(inputStreamOpen, (String) objectRef.element);
                } catch (IOException e) {
                    e.printStackTrace();
                    objectRef.element = null;
                }
            }
            String str7 = (String) objectRef.element;
            if (str7 == null || StringsKt.isBlank(str7)) {
                this.e.invoke(false, Integer.valueOf(Error.ErrorCodeAppletPathNull), u.a(this.d.getString(R.string.fin_applet_path_null), null, 1, null));
                return;
            }
            File fileD = packageManager.d();
            if (!com.finogeeks.lib.applet.m.a.a.a(str)) {
                s.b(absolutePath);
                if (fileD.exists()) {
                    s.b(fileD.getAbsolutePath());
                }
                this.f.onProgress(103, null);
                l1.a((String) objectRef.element, absolutePath, (24 & 4) != 0 ? null : b0.a("miniprogram" + str), (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : new a(objectRef, str, str2, str3, str4, str5, finAppStoreName, frameworkVersion));
                return;
            }
            s.b(absolutePath);
            this.f.onProgress(103, null);
            if (com.finogeeks.lib.applet.m.a.a.b().makeDecompress(new File(c1.b(this.d, finAppStoreName, str, str2, str3, str4) + s.a(str, (Boolean) true)).getAbsolutePath(), fileD.getAbsolutePath()) != 0) {
                this.e.invoke(false, Integer.valueOf(Error.ErrorCodeAppUnZipError), this.d.getString(R.string.fin_applet_unzip_failed));
                return;
            }
            this.f.onProgress(104, String.valueOf(new File((String) objectRef.element).length()));
            this.e.invoke(true, null, null);
            FinAppSyncManager.a.a(this.d, str, str2, str3, str4, str5, finAppStoreName, frameworkVersion, false);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<FinAppSyncManager> bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.c$c */
    /* JADX INFO: compiled from: FinAppSyncManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "", WiseOpenHianalyticsData.UNION_RESULT, "", "code", "", "message", "", "invoke", "(ZLjava/lang/Integer;Ljava/lang/String;)V"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function3<Boolean, Integer, String, Unit> {
        final /* synthetic */ FragmentActivity b;
        final /* synthetic */ FinSimpleCallback c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.c$c$a */
        /* JADX INFO: compiled from: FinAppSyncManager.kt */
        static final class a implements Runnable {
            final /* synthetic */ boolean c;
            final /* synthetic */ Integer d;
            final /* synthetic */ String e;

            a(boolean z, Integer num, String str) {
                this.c = z;
                this.d = num;
                this.e = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (com.finogeeks.lib.applet.modules.ext.a.d(c.this.b)) {
                    return;
                }
                if (this.c) {
                    c.this.c.onSuccess(null);
                    return;
                }
                Integer num = this.d;
                if (num == null || this.e == null) {
                    c.this.c.onError(-1, "");
                } else {
                    c.this.c.onError(num.intValue(), this.e);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(FragmentActivity fragmentActivity, FinSimpleCallback finSimpleCallback) {
            super(3);
            this.b = fragmentActivity;
            this.c = finSimpleCallback;
        }

        public final void a(boolean z, Integer num, String str) {
            this.b.runOnUiThread(new a(z, num, str));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, String str) {
            a(bool.booleanValue(), num, str);
            return Unit.INSTANCE;
        }
    }

    public final void a(Host host, FinSimpleCallback<Object> callback) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FragmentActivity l = host.getL();
        d.a(this, null, new b(host, l, new c(l, callback), callback), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) {
        FinAppUnzippedInfo finAppUnzippedInfoD = c1.d(context, str6, str7, str);
        if (finAppUnzippedInfoD != null) {
            String appFtpkgSha256 = finAppUnzippedInfoD.getAppFtpkgSha256();
            boolean zAreEqual = ((appFtpkgSha256 == null || appFtpkgSha256.length() == 0) && str5.length() == 0) ? false : Intrinsics.areEqual(finAppUnzippedInfoD.getAppFtpkgSha256(), str5);
            if (Intrinsics.areEqual(finAppUnzippedInfoD.getAppVersion(), str3) && Intrinsics.areEqual(finAppUnzippedInfoD.getAppType(), str2) && ((Intrinsics.areEqual(finAppUnzippedInfoD.getAppMd5(), str4) || zAreEqual) && finAppUnzippedInfoD.isSubpackagesLoad() == z)) {
                return false;
            }
        }
        return true;
    }
}
