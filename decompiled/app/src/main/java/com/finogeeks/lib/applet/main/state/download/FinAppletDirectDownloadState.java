package com.finogeeks.lib.applet.main.state.download;

import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.i.framework.FrameworkManager;
import com.finogeeks.lib.applet.main.event.IFinAppletEventCallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.p012rest.model.FrameworkInfo;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.sdk.model.Performance;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletDirectDownloadState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/download/FinAppletDirectDownloadState;", "Lcom/finogeeks/lib/applet/main/state/download/FinAppletDownloadState;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "finAppletEventCallback", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;)V", "", "directlyDownloadAppThenStart", "()V", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "finApplet", "Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;", Performance.EntryName.FRAMEWORK_INFO, "downloadApplet", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;)V", "onCreate", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletDirectDownloadState extends FinAppletDownloadState {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.c$a */
    /* JADX INFO: compiled from: FinAppletDirectDownloadState.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.c$b */
    /* JADX INFO: compiled from: FinAppletDirectDownloadState.kt */
    static final class b extends Lambda implements Function1<FrameworkInfo, Unit> {
        final /* synthetic */ FinApplet c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(FinApplet finApplet) {
            super(1);
            this.c = finApplet;
        }

        public final void a(FrameworkInfo frameworkInfo) {
            Intrinsics.checkParameterIsNotNull(frameworkInfo, "frameworkInfo");
            FinAppletDirectDownloadState finAppletDirectDownloadState = FinAppletDirectDownloadState.this;
            FinApplet finApplet = this.c;
            Intrinsics.checkExpressionValueIsNotNull(finApplet, "finApplet");
            finAppletDirectDownloadState.a(finApplet, frameworkInfo);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FrameworkInfo frameworkInfo) {
            a(frameworkInfo);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.c$c */
    /* JADX INFO: compiled from: FinAppletDirectDownloadState.kt */
    static final class c extends Lambda implements Function2<String, Integer, Unit> {
        c() {
            super(2);
        }

        public final void a(String failureInfo, int i) {
            Intrinsics.checkParameterIsNotNull(failureInfo, "failureInfo");
            FinAppletDirectDownloadState.this.a(i, failureInfo, failureInfo);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
            a(str, num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.c$d */
    /* JADX INFO: compiled from: FinAppletDirectDownloadState.kt */
    public static final class d extends FinSimpleCallback<File> {
        final /* synthetic */ FinApplet b;

        d(FinApplet finApplet) {
            this.b = finApplet;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            FinAppletDirectDownloadState.this.a(i, u.g(str), u.g(str));
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(File result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            FinAppletDirectDownloadState.this.getI().a("download_applet_done", true, MapsKt.mapOf(TuplesKt.to("packageSize", Long.valueOf(result.length()))));
            this.b.setPath(result.getAbsolutePath());
            FinAppletDirectDownloadState.this.b(this.b);
            FinAppletDirectDownloadState.this.g().setAppPath(this.b.getPath());
            FinAppletDirectDownloadState finAppletDirectDownloadState = FinAppletDirectDownloadState.this;
            finAppletDirectDownloadState.a(finAppletDirectDownloadState.g(), true);
            FinAppletDirectDownloadState finAppletDirectDownloadState2 = FinAppletDirectDownloadState.this;
            finAppletDirectDownloadState2.a(finAppletDirectDownloadState2.g());
            FinAppletDirectDownloadState.this.a(this.b);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletDirectDownloadState(Host host, IFinAppletEventCallback finAppletEventCallback) {
        super(host, finAppletEventCallback);
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(finAppletEventCallback, "finAppletEventCallback");
    }

    private final void w() {
        if (!com.finogeeks.lib.applet.modules.common.c.b(getB())) {
            String string = getB().getString(R.string.fin_applet_network_cannot_connect);
            Intrinsics.checkExpressionValueIsNotNull(string, "activity.getString(R.str…t_network_cannot_connect)");
            b(10001, "", u.b(string, e().getAppletText()));
            return;
        }
        FinApplet finApplet = g().toFinApplet();
        List<Package> packages = g().getPackages();
        getE().v().getPackageManager().b(!(packages == null || packages.isEmpty()));
        boolean zB = u.b((CharSequence) g().getFtpkgUrl());
        getE().v().getPackageManager().a(zB);
        com.finogeeks.lib.applet.m.a.a.a(g().getAppId(), zB);
        if (g().isOfflineWeb()) {
            Intrinsics.checkExpressionValueIsNotNull(finApplet, "finApplet");
            a(finApplet, (FrameworkInfo) null);
        } else {
            FrameworkManager frameworkManagerU = u();
            int from = g().getFrom();
            Intrinsics.checkExpressionValueIsNotNull(finApplet, "finApplet");
            frameworkManagerU.a(from, finApplet, l(), true, (Map<String, ? extends Object>) ((16 & 16) != 0 ? null : null), (Function1<? super FrameworkInfo, Unit>) new b(finApplet), (Function2<? super String, ? super Integer, Unit>) new c());
        }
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
            f().a(g().getFrom(), finApplet, frameworkInfo != null ? frameworkInfo.getVersion() : null, new d(finApplet));
        } else {
            a(g(), true);
            a(g(), finApplet);
            a(finApplet);
        }
    }
}
