package com.finogeeks.lib.applet.main.state.download;

import android.app.Activity;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.i.framework.FrameworkUtils;
import com.finogeeks.lib.applet.main.event.IFinAppletEventCallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.load.FinResult;
import com.finogeeks.lib.applet.main.load.ParallelGetter;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.FrameworkInfo;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.utils.c1;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.k, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletNormalDownloadState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000fB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/download/FinAppletNormalDownloadState;", "Lcom/finogeeks/lib/applet/main/state/download/FinAppletDownloadState;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", ImagesContract.LOCAL, "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "finAppletEventCallback", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/db/entity/FinApplet;Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;)V", "", "onCreate", "()V", "parallelDownloadAppThenStart", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletNormalDownloadState extends FinAppletDownloadState {
    private final FinApplet k;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.k$a */
    /* JADX INFO: compiled from: FinAppletNormalDownloadState.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.k$b */
    /* JADX INFO: compiled from: FinAppletNormalDownloadState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n¸\u0006\u0000"}, d2 = {"com/finogeeks/lib/applet/main/state/download/FinAppletNormalDownloadState$parallelDownloadAppThenStart$3$1", "Lcom/finogeeks/lib/applet/main/load/ParallelGetter$FrameworkTask;", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "doInBackground", "", "params", "frameworkCallback", "Lcom/finogeeks/lib/applet/main/load/ParallelGetter$FrameworkResultCallback;", "cd", "Ljava/util/concurrent/CountDownLatch;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class b extends ParallelGetter.g<FinApplet> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.k$b$a */
        /* JADX INFO: compiled from: FinAppletNormalDownloadState.kt */
        static final class a extends Lambda implements Function1<FrameworkInfo, Unit> {
            final /* synthetic */ ParallelGetter.f c;
            final /* synthetic */ CountDownLatch d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ParallelGetter.f fVar, CountDownLatch countDownLatch) {
                super(1);
                this.c = fVar;
                this.d = countDownLatch;
            }

            public final void a(FrameworkInfo frameworkInfo) {
                Intrinsics.checkParameterIsNotNull(frameworkInfo, "frameworkInfo");
                FLog.d$default("NormalDownloadState", "getFramework onSuccess", null, 4, null);
                FinAppletNormalDownloadState.this.g().setFrameworkInfo(frameworkInfo);
                this.c.b(new FinResult(frameworkInfo, null));
                this.d.countDown();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FrameworkInfo frameworkInfo) {
                a(frameworkInfo);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.k$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FinAppletNormalDownloadState.kt */
        static final class C0145b extends Lambda implements Function2<String, Integer, Unit> {
            final /* synthetic */ ParallelGetter.f c;
            final /* synthetic */ CountDownLatch d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0145b(ParallelGetter.f fVar, CountDownLatch countDownLatch) {
                super(2);
                this.c = fVar;
                this.d = countDownLatch;
            }

            public final void a(String failureInfo, int i) {
                Intrinsics.checkParameterIsNotNull(failureInfo, "failureInfo");
                ApiError apiErrorWithError = ApiError.INSTANCE.withError(failureInfo, i);
                FinAppletNormalDownloadState finAppletNormalDownloadState = FinAppletNormalDownloadState.this;
                finAppletNormalDownloadState.b(apiErrorWithError.getErrorLocalCode(finAppletNormalDownloadState.getB()), apiErrorWithError.getErrorTitle(FinAppletNormalDownloadState.this.getB()), apiErrorWithError.getErrorMsg(FinAppletNormalDownloadState.this.getB()));
                this.c.a(new FinResult(null, apiErrorWithError));
                this.d.countDown();
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                a(str, num.intValue());
                return Unit.INSTANCE;
            }
        }

        b() {
        }

        @Override // com.finogeeks.lib.applet.main.load.ParallelGetter.g
        public void a(FinApplet params, ParallelGetter.f frameworkCallback, CountDownLatch cd) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            Intrinsics.checkParameterIsNotNull(frameworkCallback, "frameworkCallback");
            Intrinsics.checkParameterIsNotNull(cd, "cd");
            FinAppletNormalDownloadState.this.u().a(FinAppletNormalDownloadState.this.g().getFrom(), params, FinAppletNormalDownloadState.this.l(), true, (Map<String, ? extends Object>) FinAppletNormalDownloadState.this.g().getExtraData(), (Function1<? super FrameworkInfo, Unit>) new a(frameworkCallback, cd), (Function2<? super String, ? super Integer, Unit>) new C0145b(frameworkCallback, cd));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.k$c */
    /* JADX INFO: compiled from: FinAppletNormalDownloadState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001JN\u0010\u0004\u001a\u00020\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00050\u00072!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\u0007H\u0016¨\u0006\r"}, d2 = {"com/finogeeks/lib/applet/main/state/download/FinAppletNormalDownloadState$parallelDownloadAppThenStart$1", "Lcom/finogeeks/lib/applet/main/load/ParallelGetter$ASyncTask;", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "Lcom/finogeeks/lib/applet/rest/model/ApiError;", "start", "", "onSuccess", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", WiseOpenHianalyticsData.UNION_RESULT, "onFailure", f.U, "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class c extends ParallelGetter.a<FinApplet, ApiError> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ Integer d;
        final /* synthetic */ List e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.k$c$a */
        /* JADX INFO: compiled from: FinAppletNormalDownloadState.kt */
        static final class a extends Lambda implements Function1<FinApplet, Unit> {
            final /* synthetic */ Function1 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function1 function1) {
                super(1);
                this.c = function1;
            }

            public final void a(FinApplet result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                FLog.d$default("NormalDownloadState", "setPreGetAppletInfoTask onSuccess ", null, 4, null);
                IFinAppletEventCallback.a.a(FinAppletNormalDownloadState.this.getI(), "get_applet_info_done", true, null, 4, null);
                FinAppletNormalDownloadState.this.g().setAppId(u.a(result.getId(), c.this.b));
                FinAppletNormalDownloadState.this.g().setCodeId(result.getCodeId());
                FinAppletNormalDownloadState.this.g().setUserId(result.getDeveloper());
                FinAppletNormalDownloadState.this.g().setDeveloperStatus(result.getDeveloperStatus());
                FinAppletNormalDownloadState.this.g().setAppAvatar(result.getIcon());
                FinAppletNormalDownloadState.this.g().setAppDescription(result.getDescription());
                FinAppletNormalDownloadState.this.g().setCoreDescription(result.getCoreDescription());
                FinAppletNormalDownloadState.this.g().setAppTitle(result.getName());
                FinAppletNormalDownloadState.this.g().setAppThumbnail(result.getThumbnail());
                FinAppletNormalDownloadState.this.g().setAppVersion(result.getVersion());
                FinAppletNormalDownloadState.this.g().setAppVersionDescription(result.getVersionDescription());
                FinAppletNormalDownloadState.this.g().setSequence(Integer.valueOf(result.getSequence()));
                FinAppletNormalDownloadState.this.g().setGrayVersion(Boolean.valueOf(result.getInGrayRelease()));
                FinAppletNormalDownloadState.this.g().setGroupId(result.getGroupId());
                FinAppletNormalDownloadState.this.g().setGroupName(result.getGroupName());
                FinAppletNormalDownloadState.this.g().setInfo(result.getInfo());
                FinAppletNormalDownloadState.this.g().setCreatedBy(result.getCreatedBy());
                FinAppletNormalDownloadState.this.g().setCreatedTime(result.getCreatedTime());
                FinAppletNormalDownloadState.this.g().setMd5(result.getFileMd5());
                FinAppletNormalDownloadState.this.g().setPackages(result.getPackages());
                FinAppletNormalDownloadState.this.g().setWechatLoginInfo(result.getWechatLoginInfo());
                FinAppletNormalDownloadState.this.g().setAppTag(result.getAppTag());
                FinAppletNormalDownloadState.this.g().setPrivacySettingType(result.getPrivacySettingType());
                FinAppletNormalDownloadState.this.g().setProjectType(result.getProjectType());
                FinAppletNormalDownloadState.this.g().setPackageConfig(result.getPackageConfig());
                FinAppletNormalDownloadState.this.g().setExtraData(result.getExtraData());
                FinAppletNormalDownloadState.this.g().setFtpkgUrl(result.getFtpkgUrl());
                FinAppletNormalDownloadState.this.g().setFtpkgSha256(result.getFtpkgSha256());
                FinAppletNormalDownloadState.this.g().setPreFetchUrl(result.getPreFetchUrl());
                FinAppletNormalDownloadState.this.g().setBackgroundFetchUrl(result.getBackgroundFetchUrl());
                List<Package> packages = result.getPackages();
                FinAppletNormalDownloadState.this.getE().v().getPackageManager().b(!(packages == null || packages.isEmpty()));
                boolean zB = u.b((CharSequence) FinAppletNormalDownloadState.this.g().getFtpkgUrl());
                FinAppletNormalDownloadState.this.getE().v().getPackageManager().a(zB);
                com.finogeeks.lib.applet.m.a.a.a(FinAppletNormalDownloadState.this.g().getAppId(), zB);
                FinAppletNormalDownloadState finAppletNormalDownloadState = FinAppletNormalDownloadState.this;
                finAppletNormalDownloadState.a(finAppletNormalDownloadState.g(), true);
                if (result.isNeedCrt()) {
                    FinAppletNormalDownloadState.this.b(result.getGroupId());
                } else {
                    FinAppletNormalDownloadState.this.a(result.getGroupId());
                }
                this.c.invoke(result);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FinApplet finApplet) {
                a(finApplet);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.k$c$b */
        /* JADX INFO: compiled from: FinAppletNormalDownloadState.kt */
        static final class b extends Lambda implements Function1<ApiError, Unit> {
            final /* synthetic */ Function1 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Function1 function1) {
                super(1);
                this.c = function1;
            }

            public final void a(ApiError error) {
                Intrinsics.checkParameterIsNotNull(error, "error");
                FinAppletNormalDownloadState finAppletNormalDownloadState = FinAppletNormalDownloadState.this;
                finAppletNormalDownloadState.b(error.getErrorLocalCode(finAppletNormalDownloadState.getB()), error.getErrorTitle(FinAppletNormalDownloadState.this.getB()), error.getErrorMsg(FinAppletNormalDownloadState.this.getB()));
                this.c.invoke(error);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ApiError apiError) {
                a(apiError);
                return Unit.INSTANCE;
            }
        }

        c(String str, String str2, Integer num, List list) {
            this.b = str;
            this.c = str2;
            this.d = num;
            this.e = list;
        }

        @Override // com.finogeeks.lib.applet.main.load.ParallelGetter.a
        public void a(Function1<? super FinApplet, Unit> onSuccess, Function1<? super ApiError, Unit> onFailure) throws InterruptedException {
            Intrinsics.checkParameterIsNotNull(onSuccess, "onSuccess");
            Intrinsics.checkParameterIsNotNull(onFailure, "onFailure");
            IFinAppletEventCallback.a.a(FinAppletNormalDownloadState.this.getI(), "get_applet_info_start", true, null, 4, null);
            FinAppletNormalDownloadState.this.h().a(FinAppletNormalDownloadState.this.g().getFrom(), FinAppletNormalDownloadState.this.getE().isComponent(), FinAppletNormalDownloadState.this.g()._componentAllowLoadApplet, FinAppletNormalDownloadState.this.g().isLocalInterfaceApplet(), this.b, this.c, this.d, FinAppletNormalDownloadState.this.k, this.e, FinAppletNormalDownloadState.this.g().getStartParams(), (Map<String, ? extends Object>) FinAppletNormalDownloadState.this.g().getExtraData(), new a(onSuccess), new b(onFailure));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.k$d */
    /* JADX INFO: compiled from: FinAppletNormalDownloadState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/finogeeks/lib/applet/main/state/download/FinAppletNormalDownloadState$parallelDownloadAppThenStart$2", "Lcom/finogeeks/lib/applet/main/load/ParallelGetter$DownloadAppletTask;", FLogCommonTag.DOWNLOAD, "", "params", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "appletDownloadResult", "Lcom/finogeeks/lib/applet/main/load/ParallelGetter$AppletDownloadResultCallback;", "cd", "Ljava/util/concurrent/CountDownLatch;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class d extends ParallelGetter.e {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.k$d$a */
        /* JADX INFO: compiled from: FinAppletNormalDownloadState.kt */
        public static final class a extends FinSimpleCallback<File> {
            final /* synthetic */ ParallelGetter.b b;
            final /* synthetic */ CountDownLatch c;

            a(ParallelGetter.b bVar, CountDownLatch countDownLatch) {
                this.b = bVar;
                this.c = countDownLatch;
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            public void onError(int i, String str) {
                FLog.d$default("NormalDownloadState", "downloadApplet onFailure code:" + i + " error:" + str, null, 4, null);
                ApiError apiErrorWithError = str != null ? ApiError.INSTANCE.withError(str, i) : null;
                FinAppletNormalDownloadState finAppletNormalDownloadState = FinAppletNormalDownloadState.this;
                finAppletNormalDownloadState.a(apiErrorWithError != null ? apiErrorWithError.getErrorLocalCode(finAppletNormalDownloadState.getB()) : Error.ErrorCodeUnknown, u.g(apiErrorWithError != null ? apiErrorWithError.getErrorTitle(FinAppletNormalDownloadState.this.getB()) : null), u.g(apiErrorWithError != null ? apiErrorWithError.getErrorMsg(FinAppletNormalDownloadState.this.getB()) : null));
                this.b.a(new FinResult<>(null, apiErrorWithError));
                this.c.countDown();
            }

            @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
            public void onSuccess(File result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                FLog.d$default("NormalDownloadState", "downloadApplet onSuccess", null, 4, null);
                FinAppletNormalDownloadState.this.getI().a("download_applet_done", true, MapsKt.mapOf(TuplesKt.to("packageSize", Long.valueOf(result.length()))));
                this.b.a(new FinResult<>(new ParallelGetter.c(false, result), null));
                this.c.countDown();
            }
        }

        d() {
        }

        @Override // com.finogeeks.lib.applet.main.load.ParallelGetter.e
        public void b(FinApplet params, ParallelGetter.b appletDownloadResult, CountDownLatch cd) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            Intrinsics.checkParameterIsNotNull(appletDownloadResult, "appletDownloadResult");
            Intrinsics.checkParameterIsNotNull(cd, "cd");
            FinApplet finApplet = FinAppletNormalDownloadState.this.k;
            String hashcode = finApplet != null ? finApplet.getHashcode() : null;
            if (u.b((CharSequence) hashcode) && Intrinsics.areEqual(hashcode, params.getHashcode())) {
                appletDownloadResult.a(new FinResult<>(new ParallelGetter.c(false, null), null));
                cd.countDown();
            } else {
                IFinAppletEventCallback.a.a(FinAppletNormalDownloadState.this.getI(), "download_applet_start", true, null, 4, null);
                FinAppletNormalDownloadState.this.f().a(FinAppletNormalDownloadState.this.g().getFrom(), params, params.getFrameworkVersion(), new a(appletDownloadResult, cd));
            }
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletNormalDownloadState(Host host, FinApplet finApplet, IFinAppletEventCallback finAppletEventCallback) {
        super(host, finAppletEventCallback);
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(finAppletEventCallback, "finAppletEventCallback");
        this.k = finApplet;
    }

    private final void w() {
        FrameworkInfo frameworkInfoA;
        if (!com.finogeeks.lib.applet.modules.common.c.b(getB())) {
            String string = getB().getString(R.string.fin_applet_network_cannot_connect);
            Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…t_network_cannot_connect)");
            b(10001, "", u.b(string, e().getAppletText()));
            return;
        }
        ParallelGetter parallelGetterA = new ParallelGetter(getE()).a(new c(u.g(g().getAppId()), g().getAppType(), g().getSequence(), g().getGrayAppletVersionConfigs())).a(new d());
        boolean zP = false;
        if (g().isForceUpdate() || g().isLocalInterfaceApplet()) {
            frameworkInfoA = null;
        } else {
            String storeName = l().getStoreName();
            FrameworkUtils frameworkUtils = FrameworkUtils.a;
            Activity b2 = getB();
            Intrinsics.checkExpressionValueIsNotNull(storeName, "storeName");
            frameworkInfoA = frameworkUtils.a(b2, storeName);
            if (frameworkInfoA != null) {
                zP = c1.p(getB(), storeName, frameworkInfoA.getVersion());
            }
        }
        if (g().isForceUpdate() || frameworkInfoA == null || !zP) {
            parallelGetterA.a(new b());
        } else {
            parallelGetterA.a(frameworkInfoA);
        }
        parallelGetterA.a(new e());
    }

    @Override // com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() {
        super.p();
        w();
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.k$e */
    /* JADX INFO: compiled from: FinAppletNormalDownloadState.kt */
    public static final class e implements ParallelGetter.h {
        e() {
        }

        @Override // com.finogeeks.lib.applet.main.load.ParallelGetter.h
        public void a(FinApplet applet, FrameworkInfo frameworkInfo, ParallelGetter.c stats) {
            Intrinsics.checkParameterIsNotNull(applet, "applet");
            Intrinsics.checkParameterIsNotNull(stats, "stats");
            if (FinAppletNormalDownloadState.this.g().isOfflineWeb()) {
                FinAppletNormalDownloadState.this.g().setFrameworkInfo(new FrameworkInfo(null, null, FrameworkInfo.FRAMEWORK_EMPTY_VERSION, null, null, 0, null, null, 251, null));
            } else {
                FinAppletNormalDownloadState.this.g().setFrameworkInfo(frameworkInfo);
            }
            applet.setFrameworkInfo(FinAppletNormalDownloadState.this.g().getFrameworkInfo());
            if (stats.a() != null) {
                applet.setPath(stats.a().getAbsolutePath());
                FinAppletNormalDownloadState.this.g().setAppPath(applet.getPath());
            }
            if (stats.b()) {
                FinAppletNormalDownloadState finAppletNormalDownloadState = FinAppletNormalDownloadState.this;
                finAppletNormalDownloadState.a(finAppletNormalDownloadState.g(), applet);
            } else {
                FinAppletNormalDownloadState.this.b(applet);
                FinAppletNormalDownloadState finAppletNormalDownloadState2 = FinAppletNormalDownloadState.this;
                finAppletNormalDownloadState2.a(finAppletNormalDownloadState2.g(), false);
                FinAppletNormalDownloadState finAppletNormalDownloadState3 = FinAppletNormalDownloadState.this;
                finAppletNormalDownloadState3.a(finAppletNormalDownloadState3.g());
            }
            FinAppletNormalDownloadState.this.a(applet);
        }

        @Override // com.finogeeks.lib.applet.main.load.ParallelGetter.h
        public void b(ApiError apiError) {
            Intrinsics.checkParameterIsNotNull(apiError, "apiError");
            FLog.d$default("NormalDownloadState", "onGetAppletException " + apiError, null, 4, null);
            FinAppletNormalDownloadState finAppletNormalDownloadState = FinAppletNormalDownloadState.this;
            finAppletNormalDownloadState.a(apiError.getErrorLocalCode(finAppletNormalDownloadState.getB()), apiError.getErrorTitle(FinAppletNormalDownloadState.this.getB()), apiError.getErrorMsg(FinAppletNormalDownloadState.this.getB()));
        }

        @Override // com.finogeeks.lib.applet.main.load.ParallelGetter.h
        public void a(ApiError apiError) {
            Intrinsics.checkParameterIsNotNull(apiError, "apiError");
            FLog.d$default("NormalDownloadState", "onGetFrameworkException " + apiError, null, 4, null);
            FinAppletNormalDownloadState finAppletNormalDownloadState = FinAppletNormalDownloadState.this;
            finAppletNormalDownloadState.b(apiError.getErrorLocalCode(finAppletNormalDownloadState.getB()), apiError.getErrorTitle(FinAppletNormalDownloadState.this.getB()), apiError.getErrorMsg(FinAppletNormalDownloadState.this.getB()));
        }
    }
}
