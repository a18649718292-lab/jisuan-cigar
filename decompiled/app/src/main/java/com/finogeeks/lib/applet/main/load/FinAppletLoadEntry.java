package com.finogeeks.lib.applet.main.load;

import android.app.Activity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.main.event.IFinAppletEventCallback;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.state.IFinAppletStateManager;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.store.FinAppletType;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.sync.FinAppDownloader;
import com.finogeeks.lib.applet.sync.FinAppInfoManager;
import com.huawei.hms.network.embedded.q2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletLoadEntry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u00013B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\fJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010'\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010-\u001a\u00020*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102¨\u00064"}, d2 = {"Lcom/finogeeks/lib/applet/main/load/FinAppletLoadEntry;", "Lcom/finogeeks/lib/applet/main/load/IFinAppletLoadEntry;", "Landroid/app/Activity;", q2.b, "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "finAppletEventCallback", "<init>", "(Landroid/app/Activity;Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;)V", "", "loadAppletInAssets", "()V", "loadCryptDownloadApplet", "", "isCryptDownload", "loadCryptOrDirectDownloadApplet", "(Z)V", "loadDevelopmentApplet", "loadLocalApplet", "loadLocalInterfaceApplet", "loadNormalDownloadApplet", "loadReleaseApplet", "loadRemoteDebugApplet", "loadReviewApplet", "loadTemporaryApplet", "loadTrialApplet", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "finApplet", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "loadWithCache", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;Lcom/finogeeks/lib/applet/client/FinAppInfo;)V", "needUseLatest", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;Lcom/finogeeks/lib/applet/client/FinAppInfo;)Z", "Landroid/app/Activity;", "Lcom/finogeeks/lib/applet/sync/FinAppDownloader;", "getFinAppDownloader", "()Lcom/finogeeks/lib/applet/sync/FinAppDownloader;", "finAppDownloader", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "Lcom/finogeeks/lib/applet/main/load/IFinAppletLoader;", "getFinAppletLoader", "()Lcom/finogeeks/lib/applet/main/load/IFinAppletLoader;", "finAppletLoader", "Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;", "getFinAppletStateManager", "()Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;", "finAppletStateManager", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletLoadEntry implements d {
    private final FinAppInfo a;
    private final Activity b;
    private final Host c;
    private final IFinAppletEventCallback d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.a$a */
    /* JADX INFO: compiled from: FinAppletLoadEntry.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.a$b */
    /* JADX INFO: compiled from: FinAppletLoadEntry.kt */
    static final class b implements Runnable {
        final /* synthetic */ FinAppProcessClient.AppletLoadingCallback c;
        final /* synthetic */ FinAppInfo d;

        b(FinAppProcessClient.AppletLoadingCallback appletLoadingCallback, FinAppInfo finAppInfo) {
            this.c = appletLoadingCallback;
            this.d = finAppInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FinAppProcessClient.AppletLoadingCallback appletLoadingCallback = this.c;
            FinAppInfo appInfo = this.d;
            Intrinsics.checkExpressionValueIsNotNull(appInfo, "appInfo");
            appletLoadingCallback.showCustomContent(appInfo, FinAppletLoadEntry.this.b, new FinAppProcessClient.AppletCustomContentHandler());
        }
    }

    static {
        new a(null);
    }

    public FinAppletLoadEntry(Activity activity, Host host, IFinAppletEventCallback finAppletEventCallback) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(finAppletEventCallback, "finAppletEventCallback");
        this.b = activity;
        this.c = host;
        this.d = finAppletEventCallback;
        this.a = host.getC();
    }

    private final FinAppDownloader j() {
        return k().g();
    }

    private final IFinAppletLoader k() {
        return this.c.u();
    }

    private final IFinAppletStateManager l() {
        return k().h();
    }

    private final void m() {
        com.finogeeks.lib.applet.m.a.a.c(this.a.getAppId());
        a(true);
    }

    private final void n() {
        com.finogeeks.lib.applet.m.a.a.c(this.a.getAppId());
        FinApplet finAppletB = j().b(this.a.getAppId(), this.a.getAppType());
        if (finAppletB == null || b(finAppletB, this.a)) {
            FLog.d$default("FinAppletLoadEntry", "loadNormalDownloadApplet, load without cache", null, 4, null);
            l().c(finAppletB, this.d);
        } else {
            FLog.d$default("FinAppletLoadEntry", "loadNormalDownloadApplet, load with cache", null, 4, null);
            a(finAppletB, this.a);
        }
    }

    @Override // com.finogeeks.lib.applet.main.load.d
    public void b() {
        n();
    }

    @Override // com.finogeeks.lib.applet.main.load.d
    public void c() {
        m();
    }

    @Override // com.finogeeks.lib.applet.main.load.d
    public void d() {
        m();
    }

    @Override // com.finogeeks.lib.applet.main.load.d
    public void e() {
        a();
    }

    @Override // com.finogeeks.lib.applet.main.load.d
    public void f() {
        n();
    }

    @Override // com.finogeeks.lib.applet.main.load.d
    public void g() {
        a(this.a.isFromManager() || this.c.isComponent());
    }

    @Override // com.finogeeks.lib.applet.main.load.d
    public void h() {
        n();
    }

    @Override // com.finogeeks.lib.applet.main.load.d
    public void i() {
        m();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    private final boolean b(FinApplet finApplet, FinAppInfo finAppInfo) {
        boolean z;
        if (finAppInfo.isForceUpdate()) {
            return true;
        }
        if (finAppInfo.isLocalInterfaceApplet()) {
            return false;
        }
        if (!Intrinsics.areEqual(finApplet.getApiUrl(), finAppInfo.getFinStoreConfig().getApiServer())) {
            return true;
        }
        if (Intrinsics.areEqual(finAppInfo.getAppType(), FinAppletType.TEMPORARY.getValue()) || Intrinsics.areEqual(finAppInfo.getAppType(), FinAppletType.REMOTE_DEBUG.getValue()) || Intrinsics.areEqual(finAppInfo.getAppType(), FinAppletType.REVIEW.getValue())) {
            Integer sequence = finAppInfo.getSequence();
            int sequence2 = finApplet.getSequence();
            if (sequence != null && sequence.intValue() == sequence2) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if (z) {
            return z;
        }
        if (Intrinsics.areEqual(finAppInfo.getAppType(), FinAppletType.TRIAL.getValue()) || Intrinsics.areEqual(finAppInfo.getAppType(), FinAppletType.DEVELOPMENT.getValue())) {
            return !Intrinsics.areEqual(finAppInfo.getCodeId(), finApplet.getCodeId());
        }
        return false;
    }

    @Override // com.finogeeks.lib.applet.main.load.d
    public void a() {
        this.c.V();
        Host host = this.c;
        if (host instanceof AppHost) {
            ((AppHost) host).Z().a((Boolean) false, Boolean.valueOf(!((AppHost) this.c).h0()));
        }
        k().a(false, false);
        k().b(false);
    }

    private final void a(boolean z) {
        FinApplet finAppletB = j().b(this.a.getAppId(), this.a.getAppType());
        if (finAppletB != null) {
            this.a.setFrameworkVersion(finAppletB.getFrameworkVersion());
            this.a.setFrameworkInfo(finAppletB.getFrameworkInfo());
        }
        if (finAppletB != null && !b(finAppletB, this.a)) {
            FLog.d$default("FinAppletLoadEntry", "loadCryptOrDirectDownloadApplet, crypt:" + z + ", load whit cache", null, 4, null);
            a(finAppletB, this.a);
            return;
        }
        FLog.d$default("FinAppletLoadEntry", "loadCryptOrDirectDownloadApplet, crypt:" + z + ", load without cache", null, 4, null);
        if (z) {
            l().a(this.d);
        } else {
            l().b(this.d);
        }
    }

    private final void a(FinApplet finApplet, FinAppInfo finAppInfo) {
        List<Package> packages = finApplet.getPackages();
        boolean z = packages == null || packages.isEmpty();
        boolean zB = u.b((CharSequence) finApplet.getFtpkgUrl());
        this.c.v().getPackageManager().b(!z);
        this.c.v().getPackageManager().a(zB);
        com.finogeeks.lib.applet.m.a.a.a(finAppInfo.getAppId(), zB);
        if (FinAppInfoManager.f.a(this.c.isComponent(), finAppInfo._componentAllowLoadApplet, finApplet)) {
            IFinAppletStateManager iFinAppletStateManagerL = l();
            String string = this.b.getString(R.string.fat_incorrect_project_type, new Object[]{Integer.valueOf(finApplet.getProjectType())});
            Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…e, finApplet.projectType)");
            iFinAppletStateManagerL.a(new Error(Error.ErrorCodeIncorrectProjectType, "", string), false);
            return;
        }
        FinAppProcessClient.AppletLoadingCallback appletLoadingCallback = FinAppProcessClient.INSTANCE.getAppletLoadingCallback();
        if (appletLoadingCallback != null) {
            FinAppInfo appInfo = finApplet.toFinAppInfo();
            Intrinsics.checkExpressionValueIsNotNull(appInfo, "appInfo");
            if (appletLoadingCallback.shouldShowCustomContent(appInfo)) {
                this.b.runOnUiThread(new b(appletLoadingCallback, appInfo));
            }
        }
        k().a(true);
        l().b(finApplet, this.d);
    }
}
