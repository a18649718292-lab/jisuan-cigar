package com.finogeeks.lib.applet.main.state.download;

import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.main.event.IFinAppletEventCallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.FrameworkInfo;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletCryptDownloadState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/download/FinAppletCryptDownloadState;", "Lcom/finogeeks/lib/applet/main/state/download/FinAppletDownloadState;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "finAppletEventCallback", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;)V", "", "downloadAppThenStartWithCryptInfo", "()V", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "finApplet", "Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;", Performance.EntryName.FRAMEWORK_INFO, "downloadApplet", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;)V", "onCreate", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletCryptDownloadState extends FinAppletDownloadState {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.b$a */
    /* JADX INFO: compiled from: FinAppletCryptDownloadState.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.b$b */
    /* JADX INFO: compiled from: FinAppletCryptDownloadState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", WiseOpenHianalyticsData.UNION_RESULT, "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function1<FinApplet, Unit> {
        final /* synthetic */ Ref.ObjectRef c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.b$b$a */
        /* JADX INFO: compiled from: FinAppletCryptDownloadState.kt */
        static final class a extends Lambda implements Function1<FrameworkInfo, Unit> {
            final /* synthetic */ FinApplet c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(FinApplet finApplet) {
                super(1);
                this.c = finApplet;
            }

            public final void a(FrameworkInfo frameworkInfo) {
                Intrinsics.checkParameterIsNotNull(frameworkInfo, "frameworkInfo");
                FinAppletCryptDownloadState.this.a(this.c, frameworkInfo);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FrameworkInfo frameworkInfo) {
                a(frameworkInfo);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FinAppletCryptDownloadState.kt */
        static final class C0144b extends Lambda implements Function2<String, Integer, Unit> {
            C0144b() {
                super(2);
            }

            public final void a(String failureInfo, int i) {
                Intrinsics.checkParameterIsNotNull(failureInfo, "failureInfo");
                FinAppletCryptDownloadState.this.b(i, failureInfo, failureInfo);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                a(str, num.intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.ObjectRef objectRef, String str, String str2) {
            super(1);
            this.c = objectRef;
            this.d = str;
            this.e = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.lang.String] */
        public final void a(FinApplet result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            IFinAppletEventCallback.a.a(FinAppletCryptDownloadState.this.getI(), "get_applet_info_done", true, null, 4, null);
            String id = result.getId();
            if (id == null || StringsKt.isBlank(id)) {
                result.setId((String) this.c.element);
            }
            Ref.ObjectRef objectRef = this.c;
            ?? id2 = result.getId();
            Intrinsics.checkExpressionValueIsNotNull(id2, "result.id");
            objectRef.element = id2;
            FinAppletCryptDownloadState.this.g().setAppId((String) this.c.element);
            FinAppletCryptDownloadState.this.g().setCodeId(u.a(result.getCodeId(), this.d));
            FinAppletCryptDownloadState.this.g().setUserId(result.getDeveloper());
            FinAppletCryptDownloadState.this.g().setDeveloperStatus(result.getDeveloperStatus());
            FinAppletCryptDownloadState.this.g().setAppAvatar(result.getIcon());
            FinAppletCryptDownloadState.this.g().setAppDescription(result.getDescription());
            FinAppletCryptDownloadState.this.g().setCoreDescription(result.getCoreDescription());
            FinAppletCryptDownloadState.this.g().setAppTitle(result.getName());
            FinAppletCryptDownloadState.this.g().setAppThumbnail(result.getThumbnail());
            FinAppletCryptDownloadState.this.g().setAppVersion(result.getVersion());
            FinAppletCryptDownloadState.this.g().setAppVersionDescription(result.getVersionDescription());
            FinAppletCryptDownloadState.this.g().setSequence(Integer.valueOf(result.getSequence()));
            FinAppletCryptDownloadState.this.g().setGrayVersion(Boolean.valueOf(result.getInGrayRelease()));
            FinAppletCryptDownloadState.this.g().setGroupId(result.getGroupId());
            FinAppletCryptDownloadState.this.g().setGroupName(result.getGroupName());
            FinAppletCryptDownloadState.this.g().setInfo(result.getInfo());
            FinAppletCryptDownloadState.this.g().setCreatedBy(result.getCreatedBy());
            FinAppletCryptDownloadState.this.g().setCreatedTime(result.getCreatedTime());
            FinAppletCryptDownloadState.this.g().setMd5(result.getFileMd5());
            FinAppletCryptDownloadState.this.g().setPackages(result.getPackages());
            FinAppletCryptDownloadState.this.g().setWechatLoginInfo(result.getWechatLoginInfo());
            FinAppletCryptDownloadState.this.g().setAppTag(result.getAppTag());
            FinAppletCryptDownloadState.this.g().setPrivacySettingType(result.getPrivacySettingType());
            FinAppletCryptDownloadState.this.g().setProjectType(result.getProjectType());
            FinAppletCryptDownloadState.this.g().setPackageConfig(result.getPackageConfig());
            FinAppletCryptDownloadState.this.g().setFtpkgUrl(result.getFtpkgUrl());
            FinAppletCryptDownloadState.this.g().setFtpkgSha256(result.getFtpkgSha256());
            FinAppletCryptDownloadState.this.g().setPreFetchUrl(result.getPreFetchUrl());
            FinAppletCryptDownloadState.this.g().setBackgroundFetchUrl(result.getBackgroundFetchUrl());
            List<Package> packages = result.getPackages();
            FinAppletCryptDownloadState.this.getE().v().getPackageManager().b(!(packages == null || packages.isEmpty()));
            boolean zB = u.b((CharSequence) FinAppletCryptDownloadState.this.g().getFtpkgUrl());
            FinAppletCryptDownloadState.this.getE().v().getPackageManager().a(zB);
            com.finogeeks.lib.applet.m.a.a.a(FinAppletCryptDownloadState.this.g().getAppId(), zB);
            if (StringsKt.isBlank(this.e)) {
                FinAppletCryptDownloadState.this.a(this.d, (String) this.c.element);
            }
            FinAppletCryptDownloadState finAppletCryptDownloadState = FinAppletCryptDownloadState.this;
            finAppletCryptDownloadState.a(finAppletCryptDownloadState.g(), true);
            if (FinAppletCryptDownloadState.this.g().isOfflineWeb()) {
                FinAppletCryptDownloadState.this.a(result, (FrameworkInfo) null);
                return;
            }
            FinAppletCryptDownloadState.this.u().a(FinAppletCryptDownloadState.this.g().getFrom(), result, FinAppletCryptDownloadState.this.l(), true, (Map<String, ? extends Object>) ((16 & 16) != 0 ? null : null), (Function1<? super FrameworkInfo, Unit>) new a(result), (Function2<? super String, ? super Integer, Unit>) new C0144b());
            if (result.isNeedCrt()) {
                FinAppletCryptDownloadState.this.b(result.getGroupId());
            } else {
                FinAppletCryptDownloadState.this.a(result.getGroupId());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FinApplet finApplet) {
            a(finApplet);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.b$c */
    /* JADX INFO: compiled from: FinAppletCryptDownloadState.kt */
    static final class c extends Lambda implements Function1<ApiError, Unit> {
        c() {
            super(1);
        }

        public final void a(ApiError it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            FinAppletCryptDownloadState finAppletCryptDownloadState = FinAppletCryptDownloadState.this;
            finAppletCryptDownloadState.b(it.getErrorLocalCode(finAppletCryptDownloadState.getB()), it.getErrorTitle(FinAppletCryptDownloadState.this.getB()), it.getErrorMsg(FinAppletCryptDownloadState.this.getB()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ApiError apiError) {
            a(apiError);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.b$d */
    /* JADX INFO: compiled from: FinAppletCryptDownloadState.kt */
    public static final class d extends FinSimpleCallback<File> {
        final /* synthetic */ FinApplet b;

        d(FinApplet finApplet) {
            this.b = finApplet;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            FinAppletCryptDownloadState finAppletCryptDownloadState = FinAppletCryptDownloadState.this;
            String str2 = str != null ? str : "";
            if (str == null) {
                str = "";
            }
            finAppletCryptDownloadState.a(i, str2, str);
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(File result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            FinAppletCryptDownloadState.this.getI().a("download_applet_done", true, MapsKt.mapOf(TuplesKt.to("packageSize", Long.valueOf(result.length()))));
            this.b.setPath(result.getAbsolutePath());
            FinAppletCryptDownloadState.this.b(this.b);
            FinAppletCryptDownloadState.this.g().setAppPath(this.b.getPath());
            FinAppletCryptDownloadState finAppletCryptDownloadState = FinAppletCryptDownloadState.this;
            finAppletCryptDownloadState.a(finAppletCryptDownloadState.g(), false);
            FinAppletCryptDownloadState finAppletCryptDownloadState2 = FinAppletCryptDownloadState.this;
            finAppletCryptDownloadState2.a(finAppletCryptDownloadState2.g());
            FinAppletCryptDownloadState.this.a(this.b);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletCryptDownloadState(Host host, IFinAppletEventCallback finAppletEventCallback) {
        super(host, finAppletEventCallback);
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(finAppletEventCallback, "finAppletEventCallback");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.String] */
    private final void w() {
        if (!com.finogeeks.lib.applet.modules.common.c.b(getB())) {
            String string = getB().getString(R.string.fin_applet_network_cannot_connect);
            Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…t_network_cannot_connect)");
            b(10001, "", u.b(string, e().getAppletText()));
            return;
        }
        String appId = g().getAppId();
        if (appId == null) {
            appId = "";
        }
        String codeId = g().getCodeId();
        String str = codeId != null ? codeId : "";
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = u.a(appId, str);
        g().setAppId((String) objectRef.element);
        String appType = g().getAppType();
        String cryptInfo = g().getCryptInfo();
        String str2 = cryptInfo != null ? cryptInfo : "";
        IFinAppletEventCallback.a.a(getI(), "get_applet_info_start", true, null, 4, null);
        h().a(g().getFrom(), getE().isComponent(), g()._componentAllowLoadApplet, str, g().getSequence(), appType, str2, (FinApplet) null, new b(objectRef, str, appId), new c());
    }

    @Override // com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() {
        super.p();
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FinApplet finApplet, FrameworkInfo frameworkInfo) {
        if (g().isOfflineWeb()) {
            g().setFrameworkInfo(new FrameworkInfo(null, null, FrameworkInfo.FRAMEWORK_EMPTY_VERSION, null, null, 0, null, null, 251, null));
        } else {
            g().setFrameworkInfo(frameworkInfo);
        }
        finApplet.setFrameworkInfo(g().getFrameworkInfo());
        List<Package> packages = g().getPackages();
        if (packages == null || packages.isEmpty()) {
            IFinAppletEventCallback.a.a(getI(), "download_applet_start", true, null, 4, null);
            f().a(g().getFrom(), finApplet, g().getFrameworkVersion(), new d(finApplet));
        } else {
            a(g(), finApplet);
            a(finApplet);
        }
    }
}
