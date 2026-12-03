package com.finogeeks.lib.applet.main.state.load;

import android.app.Activity;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.main.event.IFinAppletEventCallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.state.download.FinAppletDownloadState;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.FrameworkInfo;
import com.finogeeks.lib.applet.utils.c1;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.g.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletHasCacheLaunchState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/load/FinAppletHasCacheLaunchState;", "Lcom/finogeeks/lib/applet/main/state/download/FinAppletDownloadState;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", ImagesContract.LOCAL, "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "finAppletEventCallback", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/db/entity/FinApplet;Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;)V", "", "onCreate", "()V", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "onSyncDownloadedAppletInfo", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;)V", "startApp", "updateFinAppInfo", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletHasCacheLaunchState extends FinAppletDownloadState {
    private final FinApplet k;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.g.a$a */
    /* JADX INFO: compiled from: FinAppletHasCacheLaunchState.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.g.a$b */
    /* JADX INFO: compiled from: FinAppletHasCacheLaunchState.kt */
    static final class b extends Lambda implements Function0<Unit> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppletHasCacheLaunchState.this.i().a(false, false);
            FinAppletHasCacheLaunchState.this.i().b(false);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.g.a$c */
    /* JADX INFO: compiled from: FinAppletHasCacheLaunchState.kt */
    static final class c extends Lambda implements Function1<FrameworkInfo, Unit> {
        c() {
            super(1);
        }

        public final void a(FrameworkInfo frameworkInfo) {
            Intrinsics.checkParameterIsNotNull(frameworkInfo, "frameworkInfo");
            FinAppletHasCacheLaunchState.this.g().setFrameworkInfo(frameworkInfo);
            FinAppletHasCacheLaunchState finAppletHasCacheLaunchState = FinAppletHasCacheLaunchState.this;
            finAppletHasCacheLaunchState.b(finAppletHasCacheLaunchState.g());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FrameworkInfo frameworkInfo) {
            a(frameworkInfo);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.g.a$d */
    /* JADX INFO: compiled from: FinAppletHasCacheLaunchState.kt */
    static final class d extends Lambda implements Function2<String, Integer, Unit> {
        d() {
            super(2);
        }

        public final void a(String failureInfo, int i) {
            Intrinsics.checkParameterIsNotNull(failureInfo, "failureInfo");
            ApiError apiErrorWithError = ApiError.INSTANCE.withError(failureInfo, i);
            FinAppletHasCacheLaunchState finAppletHasCacheLaunchState = FinAppletHasCacheLaunchState.this;
            finAppletHasCacheLaunchState.b(apiErrorWithError.getErrorLocalCode(finAppletHasCacheLaunchState.getB()), apiErrorWithError.getErrorTitle(FinAppletHasCacheLaunchState.this.getB()), apiErrorWithError.getErrorMsg(FinAppletHasCacheLaunchState.this.getB()));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
            a(str, num.intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletHasCacheLaunchState(Host host, FinApplet local, IFinAppletEventCallback finAppletEventCallback) {
        super(host, finAppletEventCallback);
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(local, "local");
        Intrinsics.checkParameterIsNotNull(finAppletEventCallback, "finAppletEventCallback");
        this.k = local;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(FinAppInfo finAppInfo) {
        a(finAppInfo, new b());
    }

    private final void w() {
        x();
        this.k.setRequestType(g().getRequestType());
        if (g().isOfflineWeb()) {
            b(g());
        } else {
            Activity b2 = getB();
            String storeName = l().getStoreName();
            String frameworkVersion = this.k.getFrameworkVersion();
            if (frameworkVersion == null) {
                frameworkVersion = "";
            }
            if (c1.p(b2, storeName, frameworkVersion)) {
                b(g());
            } else {
                u().a(g().getFrom(), this.k, l(), false, g().getExtraData(), (Function1<? super FrameworkInfo, Unit>) new c(), (Function2<? super String, ? super Integer, Unit>) new d());
            }
        }
        a(this.k);
    }

    private final void x() {
        g().setAppId(this.k.getId());
        g().setCodeId(this.k.getCodeId());
        g().setAppType(this.k.getAppletType());
        g().setUserId(this.k.getDeveloper());
        g().setDeveloperStatus(this.k.getDeveloperStatus());
        g().setAppPath(this.k.getPath());
        g().setAppAvatar(this.k.getIcon());
        g().setAppDescription(this.k.getDescription());
        g().setCoreDescription(this.k.getCoreDescription());
        g().setAppTitle(this.k.getName());
        g().setAppThumbnail(this.k.getThumbnail());
        g().setAppVersion(this.k.getVersion());
        g().setAppVersionDescription(this.k.getVersionDescription());
        g().setSequence(Integer.valueOf(this.k.getSequence()));
        g().setGrayVersion(Boolean.valueOf(this.k.getInGrayRelease()));
        g().setGroupId(this.k.getGroupId());
        g().setGroupName(this.k.getGroupName());
        g().setInfo(this.k.getInfo());
        g().setFrameworkVersion(this.k.getFrameworkVersion());
        g().setFrameworkInfo(this.k.getFrameworkInfo());
        g().setCreatedBy(this.k.getCreatedBy());
        g().setCreatedTime(this.k.getCreatedTime());
        g().setMd5(this.k.getFileMd5());
        g().setPackages(this.k.getPackages());
        g().setWechatLoginInfo(this.k.getWechatLoginInfo());
        g().setAppTag(this.k.getAppTag());
        g().setPrivacySettingType(this.k.getPrivacySettingType());
        g().setProjectType(this.k.getProjectType());
        g().setPackageConfig(this.k.getPackageConfig());
        g().setFtpkgSha256(this.k.getFtpkgSha256());
        g().setFtpkgUrl(this.k.getFtpkgUrl());
        g().setPreFetchUrl(this.k.getPreFetchUrl());
        g().setBackgroundFetchUrl(this.k.getBackgroundFetchUrl());
    }

    @Override // com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() {
        super.p();
        w();
    }
}
