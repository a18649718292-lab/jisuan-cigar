package com.finogeeks.lib.applet.main.state.download;

import android.app.Activity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.i.framework.FrameworkUtils;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.main.event.IFinAppletEventCallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.state.IFinAppletState;
import com.finogeeks.lib.applet.main.state.result.FinAppletFailureState;
import com.finogeeks.lib.applet.main.state.result.FinAppletPageFailureState;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.store.FinAppletType;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.FrameworkInfo;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.finogeeks.lib.applet.sync.FinAppInfoManager;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.utils.s;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletCheckUpdateState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u00019B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\fJ)\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010%\u001a\u00020\n2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001cH\u0010¢\u0006\u0004\b#\u0010$J\u0017\u0010(\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b&\u0010'J3\u0010(\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010+\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010,J\u0017\u0010/\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0010¢\u0006\u0004\b-\u0010.J'\u00102\u001a\u00020\n2\u0006\u0010 \u001a\u00020\r2\u0006\u00100\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\u001cH\u0002¢\u0006\u0004\b2\u0010$J\u0017\u00104\u001a\u00020\n2\u0006\u00103\u001a\u00020\u0004H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b6\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00108¨\u0006:"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/download/FinAppletCheckUpdateState;", "Lcom/finogeeks/lib/applet/main/state/download/FinAppletDownloadState;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", ImagesContract.LOCAL, "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "finAppletEventCallback", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/db/entity/FinApplet;Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;)V", "", "checkUpdate", "()V", "", TypedValues.TransitionType.S_FROM, "finApplet", "Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;", Performance.EntryName.FRAMEWORK_INFO, "downloadApplet", "(ILcom/finogeeks/lib/applet/db/entity/FinApplet;Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;)V", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "", "hasNewVersion", "onAchieveAppletInfoSuccess", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;Z)V", "onCreate", "code", "", f.U, "onDownloadAppletError", "(ILjava/lang/String;Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;)V", "errorCode", ProtocolActivity.EXTRA_TITLE, "message", "onDownloadAppletFailure$finapplet_release", "(ILjava/lang/String;Ljava/lang/String;)V", "onDownloadAppletFailure", "onDownloadAppletSuccess$finapplet_release", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;)V", "onDownloadAppletSuccess", "Ljava/io/File;", "file", "deleteOldApplet", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;Ljava/io/File;Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;Z)V", "onGetAppletInfoFailure$finapplet_release", "(Ljava/lang/String;)V", "onGetAppletInfoFailure", "errorTitle", "errorMsg", "onGetAppletInfoFailureApi", WiseOpenHianalyticsData.UNION_RESULT, "updateLocalApplet", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;)V", "updateLocalFrameworkInfo", "(Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;)V", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletCheckUpdateState extends FinAppletDownloadState {
    public static final a l = new a(null);
    private final FinApplet k;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.a$a */
    /* JADX INFO: compiled from: FinAppletCheckUpdateState.kt */
    public static final class a {
        private a() {
        }

        public final void a(Host host, FinAppInfoManager finAppInfoManager, FinApplet localApplet, Function1<? super FinApplet, Unit> onSuccess, Function1<? super ApiError, Unit> onError) throws InterruptedException {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(finAppInfoManager, "finAppInfoManager");
            Intrinsics.checkParameterIsNotNull(localApplet, "localApplet");
            Intrinsics.checkParameterIsNotNull(onSuccess, "onSuccess");
            Intrinsics.checkParameterIsNotNull(onError, "onError");
            FinAppInfo c = host.getC();
            String appType = c.getAppType();
            if (Intrinsics.areEqual(appType, FinAppletType.RELEASE.getValue()) || Intrinsics.areEqual(appType, FinAppletType.REVIEW.getValue()) || c.isLocalInterfaceApplet()) {
                finAppInfoManager.a(c.getFrom(), host.isComponent(), c._componentAllowLoadApplet, c.isLocalInterfaceApplet(), u.g(c.getAppId()), appType, c.getSequence(), localApplet, c.getGrayAppletVersionConfigs(), c.getStartParams(), c.getExtraData(), onSuccess, onError);
            } else {
                finAppInfoManager.a(c.getFrom(), host.isComponent(), c._componentAllowLoadApplet, u.g(c.getCodeId()), c.getSequence(), appType, u.g(c.getCryptInfo()), (FinApplet) null, onSuccess, onError);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(FinApplet localApplet, FinApplet finApplet) {
            Intrinsics.checkParameterIsNotNull(localApplet, "localApplet");
            Intrinsics.checkParameterIsNotNull(finApplet, "finApplet");
            List<Package> packages = localApplet.getPackages();
            boolean z = packages == null || packages.isEmpty();
            List<Package> packages2 = finApplet.getPackages();
            return z != (packages2 == null || packages2.isEmpty()) || (Intrinsics.areEqual(localApplet.getVersion(), finApplet.getVersion()) ^ true) || (Intrinsics.areEqual(u.g(localApplet.getFileMd5()), finApplet.getFileMd5()) ^ true);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.a$b */
    /* JADX INFO: compiled from: FinAppletCheckUpdateState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class b implements Runnable {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.a$b$a */
        /* JADX INFO: compiled from: FinAppletCheckUpdateState.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", WiseOpenHianalyticsData.UNION_RESULT, "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function1<FinApplet, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.a$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FinAppletCheckUpdateState.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", Performance.EntryName.FRAMEWORK_INFO, "Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;", "invoke"}, k = 3, mv = {1, 1, 16})
            static final class C0140a extends Lambda implements Function1<FrameworkInfo, Unit> {
                final /* synthetic */ boolean c;
                final /* synthetic */ FinApplet d;

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.a$b$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FinAppletCheckUpdateState.kt */
                public static final class C0141a extends FinSimpleCallback<File> {
                    final /* synthetic */ FrameworkInfo b;

                    C0141a(FrameworkInfo frameworkInfo) {
                        this.b = frameworkInfo;
                    }

                    @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                    public void onError(int i, String str) {
                        FLog.d$default("CheckUpdateState", "Pre downloadSubpackages onError " + i + ", " + str, null, 4, null);
                        FinAppletCheckUpdateState.this.a(i, u.g(str), this.b);
                    }

                    @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
                    public void onSuccess(File file) {
                        Intrinsics.checkParameterIsNotNull(file, "file");
                        FLog.d$default("CheckUpdateState", "Pre downloadSubpackages onSuccess", null, 4, null);
                        C0140a c0140a = C0140a.this;
                        FinAppletCheckUpdateState.this.a(c0140a.d, (File) null, this.b, false);
                        FinAppletCheckUpdateState.this.a(this.b);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0140a(boolean z, FinApplet finApplet) {
                    super(1);
                    this.c = z;
                    this.d = finApplet;
                }

                public final void a(FrameworkInfo frameworkInfo) throws Throwable {
                    Intrinsics.checkParameterIsNotNull(frameworkInfo, "frameworkInfo");
                    if (FinAppletCheckUpdateState.this.g().getFrameworkInfo() == null) {
                        FinAppletCheckUpdateState.this.g().setFrameworkInfo(frameworkInfo);
                    }
                    String version = frameworkInfo.getVersion();
                    if (this.c) {
                        List<Package> packages = this.d.getPackages();
                        if (packages == null || packages.isEmpty()) {
                            FinAppletCheckUpdateState finAppletCheckUpdateState = FinAppletCheckUpdateState.this;
                            finAppletCheckUpdateState.a(finAppletCheckUpdateState.g().getFrom(), this.d, frameworkInfo);
                            return;
                        } else {
                            FinAppletCheckUpdateState finAppletCheckUpdateState2 = FinAppletCheckUpdateState.this;
                            finAppletCheckUpdateState2.a(true, version, this.d, finAppletCheckUpdateState2.g().getStartParams(), (FinCallback<File>) new C0141a(frameworkInfo));
                            return;
                        }
                    }
                    if ((!Intrinsics.areEqual(FinAppletCheckUpdateState.this.k.getFrameworkVersion(), version)) && com.finogeeks.lib.applet.m.a.a.a(FinAppletCheckUpdateState.this.g().getAppId())) {
                        for (Package r1 : FinAppletCheckUpdateState.this.g().getPackages()) {
                            File fileD = FinAppletCheckUpdateState.this.k().getPackageManager().d(r1.getName());
                            if (fileD.exists()) {
                                File newPackFile = c1.b(FinAppletCheckUpdateState.this.getB(), FinAppletCheckUpdateState.this.k.getFinStoreName(), version, FinAppletCheckUpdateState.this.g().getAppId());
                                StringBuilder sb = new StringBuilder();
                                Intrinsics.checkExpressionValueIsNotNull(newPackFile, "newPackFile");
                                sb.append(newPackFile.getAbsolutePath());
                                sb.append(File.separator);
                                sb.append(r1.getName());
                                sb.append(c1.a);
                                s.b(fileD.getAbsolutePath(), sb.toString());
                            }
                        }
                    }
                    FinAppletCheckUpdateState.this.c(this.d);
                    FinAppletCheckUpdateState.this.a(frameworkInfo);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(FrameworkInfo frameworkInfo) throws Throwable {
                    a(frameworkInfo);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.a$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FinAppletCheckUpdateState.kt */
            static final class C0142b extends Lambda implements Function2<String, Integer, Unit> {
                public static final C0142b b = new C0142b();

                C0142b() {
                    super(2);
                }

                public final void a(String failureInfo, int i) {
                    Intrinsics.checkParameterIsNotNull(failureInfo, "failureInfo");
                    FLog.d$default("CheckUpdateState", "getFramework failed : " + failureInfo + ' ' + i, null, 4, null);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                    a(str, num.intValue());
                    return Unit.INSTANCE;
                }
            }

            a() {
                super(1);
            }

            public final void a(FinApplet result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                FLog.d$default("CheckUpdateState", "startAppThenCheckUpdate getAppletInfo onSuccess", null, 4, null);
                IFinAppletState iFinAppletStateA = FinAppletCheckUpdateState.this.i().h().a();
                FinAppletCheckUpdateState.this.getE().d((iFinAppletStateA instanceof FinAppletFailureState) || (iFinAppletStateA instanceof FinAppletPageFailureState));
                FinAppletCheckUpdateState.this.getE().j();
                IFinAppletEventCallback.a.a(FinAppletCheckUpdateState.this.getI(), "get_applet_info_done", false, null, 4, null);
                FinAppletCheckUpdateState.this.g().setInfo(result.getInfo());
                FinAppletCheckUpdateState.this.g().setWechatLoginInfo(result.getWechatLoginInfo());
                FinAppletCheckUpdateState.this.g().setAppTag(result.getAppTag());
                FinAppletCheckUpdateState.this.g().setBackgroundFetchUrl(result.getBackgroundFetchUrl());
                FinAppletCheckUpdateState.this.g().setPreFetchUrl(result.getPreFetchUrl());
                FinAppletCheckUpdateState.this.g().setPrivacySettingType(result.getPrivacySettingType());
                FinAppletCheckUpdateState.this.k.setInfo(result.getInfo());
                FinAppletCheckUpdateState.this.k.setIcon(result.getIcon());
                FinAppletCheckUpdateState.this.k.setGroupName(result.getGroupName());
                FinAppletCheckUpdateState.this.k.setName(result.getName());
                FinAppletCheckUpdateState.this.k.setNeedCrt(result.isNeedCrt());
                FinAppletCheckUpdateState.this.k.setDeveloperStatus(result.getDeveloperStatus());
                FinAppletCheckUpdateState.this.k.setWechatLoginInfo(result.getWechatLoginInfo());
                FinAppletCheckUpdateState.this.k.setAppTag(result.getAppTag());
                FinAppletCheckUpdateState.this.k.setBackgroundFetchUrl(result.getBackgroundFetchUrl());
                FinAppletCheckUpdateState.this.k.setPreFetchUrl(result.getPreFetchUrl());
                FinAppletCheckUpdateState.this.k.setPrivacySettingType(result.getPrivacySettingType());
                boolean zA = FinAppletCheckUpdateState.l.a(FinAppletCheckUpdateState.this.k, result);
                String hashcode = result.getHashcode();
                if (hashcode != null && hashcode.length() != 0 && !zA) {
                    FinAppletCheckUpdateState.this.k.setHashcode(result.getHashcode());
                }
                FinAppletCheckUpdateState finAppletCheckUpdateState = FinAppletCheckUpdateState.this;
                finAppletCheckUpdateState.b(finAppletCheckUpdateState.k);
                if (result.isNeedCrt()) {
                    FinAppletCheckUpdateState.this.b(result.getGroupId());
                } else {
                    FinAppletCheckUpdateState.this.a(result.getGroupId());
                }
                FLog.d$default("CheckUpdateState", "applet checkUpdate," + result.getId() + ",hasNewVersion:" + zA, null, 4, null);
                FinAppletCheckUpdateState finAppletCheckUpdateState2 = FinAppletCheckUpdateState.this;
                finAppletCheckUpdateState2.b(finAppletCheckUpdateState2.g(), zA);
                if (FinAppletCheckUpdateState.this.g().isOfflineWeb()) {
                    if (zA) {
                        List<Package> packages = result.getPackages();
                        if (packages != null && !packages.isEmpty()) {
                            FinAppletCheckUpdateState.this.a(result, (File) null, (FrameworkInfo) null, true);
                            return;
                        } else {
                            FinAppletCheckUpdateState finAppletCheckUpdateState3 = FinAppletCheckUpdateState.this;
                            finAppletCheckUpdateState3.a(finAppletCheckUpdateState3.g().getFrom(), result, (FrameworkInfo) null);
                            return;
                        }
                    }
                    return;
                }
                FrameworkInfo frameworkInfo = FinAppletCheckUpdateState.this.g().getFrameworkInfo();
                if (u.b((CharSequence) (frameworkInfo != null ? frameworkInfo.getFtpkgUrl() : null))) {
                    String storeName = FinAppletCheckUpdateState.this.l().getStoreName();
                    String version = FinAppletCheckUpdateState.this.g().getFrameworkInfo().getVersion();
                    File fileN = c1.n(FinAppletCheckUpdateState.this.getB(), storeName, version);
                    if (fileN.length() <= 0) {
                        fileN.delete();
                        FrameworkUtils frameworkUtils = FrameworkUtils.a;
                        Activity b = FinAppletCheckUpdateState.this.getB();
                        Intrinsics.checkExpressionValueIsNotNull(storeName, "storeName");
                        frameworkUtils.a(b, storeName, version);
                        c1.j(FinAppletCheckUpdateState.this.getB(), storeName).delete();
                    }
                }
                FinAppletCheckUpdateState.this.u().a(FinAppletCheckUpdateState.this.g().getFrom(), result, FinAppletCheckUpdateState.this.l(), false, (Map<String, ? extends Object>) FinAppletCheckUpdateState.this.g().getExtraData(), (Function1<? super FrameworkInfo, Unit>) new C0140a(zA, result), (Function2<? super String, ? super Integer, Unit>) C0142b.b);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FinApplet finApplet) {
                a(finApplet);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FinAppletCheckUpdateState.kt */
        static final class C0143b extends Lambda implements Function1<ApiError, Unit> {
            C0143b() {
                super(1);
            }

            public final void a(ApiError it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                FLog.e$default("CheckUpdateState", "startAppThenCheckUpdate getAppletInfo error : " + it.getError(), null, 4, null);
                FinAppletCheckUpdateState.this.getE().d(true);
                FinAppletCheckUpdateState.this.getE().j();
                int errorLocalCode = it.getErrorLocalCode(FinAppletCheckUpdateState.this.getB());
                if (ApiError.INSTANCE.isNeedAlert(errorLocalCode)) {
                    if (com.finogeeks.lib.applet.modules.ext.s.b((int) Integer.valueOf(it.getStatusCode()), 4) || com.finogeeks.lib.applet.modules.ext.s.b((int) Integer.valueOf(it.getStatusCode()), 5)) {
                        FinAppletCheckUpdateState finAppletCheckUpdateState = FinAppletCheckUpdateState.this;
                        finAppletCheckUpdateState.c(errorLocalCode, it.getErrorTitle(finAppletCheckUpdateState.getB()), it.getErrorMsg(FinAppletCheckUpdateState.this.getB()));
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ApiError apiError) {
                a(apiError);
                return Unit.INSTANCE;
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public final void run() throws InterruptedException {
            IFinAppletEventCallback.a.a(FinAppletCheckUpdateState.this.getI(), "get_applet_info_start", false, null, 4, null);
            FinAppletCheckUpdateState.l.a(FinAppletCheckUpdateState.this.getE(), FinAppletCheckUpdateState.this.h(), FinAppletCheckUpdateState.this.k, new a(), new C0143b());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.a$c */
    /* JADX INFO: compiled from: FinAppletCheckUpdateState.kt */
    public static final class c extends FinSimpleCallback<File> {
        final /* synthetic */ FinApplet b;
        final /* synthetic */ FrameworkInfo c;

        c(FinApplet finApplet, FrameworkInfo frameworkInfo) {
            this.b = finApplet;
            this.c = frameworkInfo;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            FinAppletCheckUpdateState.this.a(i, u.g(str), this.c);
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(File result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            FinAppletCheckUpdateState.this.getI().a("download_applet_done", false, MapsKt.mapOf(TuplesKt.to("packageSize", Long.valueOf(result.length()))));
            FLog.d$default("CheckUpdateState", "startAppThenCheckUpdate downloadApplet onSuccess", null, 4, null);
            FinAppletCheckUpdateState.this.a(this.b, result, this.c, true);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.a$d */
    /* JADX INFO: compiled from: FinAppletCheckUpdateState.kt */
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ boolean c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z) {
            super(0);
            this.c = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppletCheckUpdateState.this.i().a(true, this.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletCheckUpdateState(Host host, FinApplet local, IFinAppletEventCallback finAppletEventCallback) {
        super(host, finAppletEventCallback);
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(local, "local");
        Intrinsics.checkParameterIsNotNull(finAppletEventCallback, "finAppletEventCallback");
        this.k = local;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(FinApplet finApplet) {
        this.k.setRequestType(finApplet.getRequestType());
        this.k.setId(finApplet.getId());
        this.k.setDescription(finApplet.getDescription());
        this.k.setCoreDescription(finApplet.getCoreDescription());
        this.k.setAppletType(finApplet.getAppletType());
        this.k.setDeveloper(finApplet.getDeveloper());
        this.k.setDeveloperStatus(finApplet.getDeveloperStatus());
        this.k.setGroupId(finApplet.getGroupId());
        this.k.setGroupName(finApplet.getGroupName());
        this.k.setIcon(finApplet.getIcon());
        this.k.setInfo(finApplet.getInfo());
        this.k.setName(finApplet.getName());
        this.k.setThumbnail(finApplet.getThumbnail());
        this.k.setTimeLastUsed(finApplet.getTimeLastUsed());
        this.k.setUrl(finApplet.getUrl());
        this.k.setTimeLastUsed(System.currentTimeMillis());
        this.k.setVersion(finApplet.getVersion());
        this.k.setVersionDescription(finApplet.getVersionDescription());
        this.k.setSequence(finApplet.getSequence());
        this.k.setFileMd5(u.g(finApplet.getFileMd5()));
        this.k.setApiUrl(finApplet.getApiUrl());
        if (!this.k.isOfflineWeb()) {
            this.k.setFrameworkInfo(finApplet.getFrameworkInfo());
        }
        this.k.setInGrayRelease(finApplet.getInGrayRelease());
        this.k.setPath(finApplet.getPath());
        this.k.setNeedCrt(finApplet.isNeedCrt());
        this.k.setPackages(finApplet.getPackages());
        this.k.setCreatedBy(finApplet.getCreatedBy());
        this.k.setCreatedTime(finApplet.getCreatedTime());
        this.k.setWechatLoginInfo(finApplet.getWechatLoginInfo());
        this.k.setAppTag(finApplet.getAppTag());
        this.k.setPrivacySettingType(finApplet.getPrivacySettingType());
        this.k.setProjectType(finApplet.getProjectType());
        this.k.setPackageConfig(finApplet.getPackageConfig());
        this.k.setExtraData(finApplet.getExtraData());
        this.k.setFtpkgSha256(finApplet.getFtpkgSha256());
        this.k.setFtpkgUrl(finApplet.getFtpkgUrl());
        this.k.setPreFetchUrl(finApplet.getPreFetchUrl());
        this.k.setBackgroundFetchUrl(finApplet.getBackgroundFetchUrl());
        String hashcode = finApplet.getHashcode();
        if (hashcode != null && hashcode.length() != 0) {
            this.k.setHashcode(finApplet.getHashcode());
        }
        b(this.k);
    }

    private final void w() {
        FLog.d$default("CheckUpdateState", "checkUpdate start", null, 4, null);
        this.k.setRequestType(g().getRequestType());
        f1.a().postDelayed(new b(), 1500L);
    }

    @Override // com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() {
        super.p();
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(FinAppInfo finAppInfo, boolean z) {
        a(finAppInfo, new d(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, FinApplet finApplet, FrameworkInfo frameworkInfo) {
        String version;
        IFinAppletEventCallback.a.a(getI(), "download_applet_start", false, null, 4, null);
        if (frameworkInfo == null || (version = frameworkInfo.getVersion()) == null) {
            version = "";
        }
        f().a(i, finApplet, version, new c(finApplet, frameworkInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FinApplet finApplet, File file, FrameworkInfo frameworkInfo, boolean z) {
        if (frameworkInfo != null) {
            finApplet.setFrameworkInfo(frameworkInfo);
        }
        finApplet.setTimeLastUsed(System.currentTimeMillis());
        if (file != null) {
            finApplet.setPath(file.getAbsolutePath());
        }
        c(finApplet);
        a(g());
        if (z) {
            a(this.k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FrameworkInfo frameworkInfo) {
        FrameworkInfo frameworkInfo2 = this.k.getFrameworkInfo();
        if (frameworkInfo2 == null || (!Intrinsics.areEqual(frameworkInfo2.getDownMd5(), frameworkInfo.getDownMd5())) || (!Intrinsics.areEqual(frameworkInfo2.getFtpkgSha256(), frameworkInfo.getFtpkgSha256()))) {
            this.k.setFrameworkInfo(frameworkInfo);
            b(this.k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, String str, FrameworkInfo frameworkInfo) {
        if (frameworkInfo != null) {
            a(frameworkInfo);
        }
        a(i, str, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(int i, String str, String str2) {
        i().a(true, i, str, str2);
    }

    @Override // com.finogeeks.lib.applet.main.state.download.FinAppletDownloadState
    public void a(FinAppInfo finAppInfo) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Host.a(getE(), finAppInfo, false, 2, (Object) null);
        i().b(true);
    }

    @Override // com.finogeeks.lib.applet.main.state.download.FinAppletDownloadState
    public void a(int i, String title, String message) {
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(message, "message");
        i().b(true, i, title, message);
    }
}
