package com.finogeeks.lib.applet.main.state;

import com.finogeeks.lib.applet.main.state.download.FinAppletCheckUpdateState;
import com.finogeeks.lib.applet.main.state.download.FinAppletCryptDownloadState;
import com.finogeeks.lib.applet.main.state.download.FinAppletDirectDownloadState;
import com.finogeeks.lib.applet.main.state.download.FinAppletNormalDownloadState;
import com.finogeeks.lib.applet.main.state.download.d;
import com.finogeeks.lib.applet.main.state.download.e;
import com.finogeeks.lib.applet.main.state.download.f;
import com.finogeeks.lib.applet.main.state.download.i;
import com.finogeeks.lib.applet.main.state.download.j;
import com.finogeeks.lib.applet.main.state.download.l;
import com.finogeeks.lib.applet.main.state.download.m;
import com.finogeeks.lib.applet.main.state.download.n;
import com.finogeeks.lib.applet.main.state.load.FinAppletHasCacheLaunchState;
import com.finogeeks.lib.applet.main.state.load.FinAppletPageLoadState;
import com.finogeeks.lib.applet.main.state.load.FinAppletServiceLoadState;
import com.finogeeks.lib.applet.main.state.load.FinGameServiceLoadState;
import com.finogeeks.lib.applet.main.state.load.g;
import com.finogeeks.lib.applet.main.state.result.FinAppletFailureState;
import com.finogeeks.lib.applet.main.state.result.FinAppletPageFailureState;
import com.finogeeks.lib.applet.main.state.result.FinAppletSuccessState;
import com.finogeeks.lib.applet.main.state.start.FinAppletColdStartState;
import com.finogeeks.lib.applet.main.state.start.FinAppletHotStartState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: IFinAppletState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\nJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/IFinAppletState;", "", "", "onCreate", "()V", "onDestroy", "", "getName", "()Ljava/lang/String;", "name", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public interface IFinAppletState {
    public static final a a = a.a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.c$a */
    /* JADX INFO: compiled from: IFinAppletState.kt */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }

        public final String a(IFinAppletState state) {
            Intrinsics.checkParameterIsNotNull(state, "state");
            if (state instanceof FinAppletCheckUpdateState) {
                return "FinAppletCheckUpdateState";
            }
            if (state instanceof FinAppletCryptDownloadState) {
                return "FinAppletCryptDownloadState";
            }
            if (state instanceof FinAppletDirectDownloadState) {
                return "FinAppletDirectDownloadState";
            }
            if (state instanceof i) {
                return "FinAppletGetAppletInfoState";
            }
            if (state instanceof j) {
                return "FinAppletGetFrameworkInfoState";
            }
            if (state instanceof e) {
                return "FinAppletDownloadFrameworkState";
            }
            if (state instanceof m) {
                return "FinAppletUnzipFrameworkState";
            }
            if (state instanceof d) {
                return "FinAppletDownloadAppletState";
            }
            if (state instanceof l) {
                return "FinAppletUnzipAppletState";
            }
            if (state instanceof f) {
                return "FinAppletDownloadPackageState";
            }
            if (state instanceof n) {
                return "FinAppletUnzipPackageState";
            }
            if (state instanceof FinAppletNormalDownloadState) {
                return "FinAppletNormalDownloadState";
            }
            if (state instanceof com.finogeeks.lib.applet.main.state.f.a) {
                return "FinAppletIdleState";
            }
            if (state instanceof FinAppletHasCacheLaunchState) {
                return "FinAppletHasCacheLaunchState";
            }
            if (state instanceof FinAppletPageLoadState) {
                return "FinAppletPageLoadState";
            }
            if (state instanceof FinAppletServiceLoadState) {
                return "FinAppletServiceLoadState";
            }
            if (state instanceof com.finogeeks.lib.applet.main.state.load.f) {
                return "FinAppletServiceReadyState";
            }
            if (state instanceof g) {
                return "FinAppletServiceStartState";
            }
            if (state instanceof FinGameServiceLoadState) {
                return "FinGameServiceLoadState";
            }
            if (state instanceof FinAppletFailureState) {
                return "FinAppletFailureState";
            }
            if (state instanceof FinAppletPageFailureState) {
                return "FinAppletPageFailureState";
            }
            if (state instanceof FinAppletSuccessState) {
                return "FinAppletSuccessState";
            }
            if (state instanceof FinAppletColdStartState) {
                return "FinAppletColdStartState";
            }
            if (state instanceof FinAppletHotStartState) {
                return "FinAppletHotStartState";
            }
            throw new ClassCastException("请补全 when (state) 条件判断，state is " + state.getClass().getName());
        }
    }

    String getName();
}
