package com.finogeeks.lib.applet.main.state.result;

import android.app.Application;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.i.framework.FrameworkUtils;
import com.finogeeks.lib.applet.ipc.h;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserver;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.lifecycle.LifecycleRegistry;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.load.IFinAppletLoader;
import com.finogeeks.lib.applet.main.state.AbsFinAppletState;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.report.AbsEventRecorder;
import com.finogeeks.lib.applet.modules.report.IEventRecorder;
import com.finogeeks.lib.applet.p009page.view.CapsuleView;
import com.finogeeks.lib.applet.p009page.view.NavigationBar;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.s;
import com.huawei.hms.network.embedded.g4;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.h.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletFailureState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001)B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0007\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0007\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\fJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/result/FinAppletFailureState;", "Lcom/finogeeks/lib/applet/main/state/AbsFinAppletState;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/model/Error;", f.U, "", "alert", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/model/Error;Z)V", "", "addLifecycleObserver", "()V", "", ProtocolActivity.EXTRA_TITLE, "message", "(Ljava/lang/String;Ljava/lang/String;)V", "clearPartAppletCache", "", "code", "getTitleByCode", "(I)Ljava/lang/String;", "errCode", "onAppFailure", "(ILjava/lang/String;)V", "onCreate", "onDestroy", "recordAppletStartFailEvent", "(Ljava/lang/String;)V", "removeLifecycleObserver", "Z", "Landroidx/appcompat/app/AlertDialog;", "disableAppDialog", "Landroidx/appcompat/app/AlertDialog;", "disableAppDialogMessage", "Ljava/lang/String;", "disableAppDialogTitle", "Lcom/finogeeks/lib/applet/model/Error;", "Lcom/finogeeks/lib/applet/lifecycle/LifecycleObserver;", "lifecycleObserver", "Lcom/finogeeks/lib/applet/lifecycle/LifecycleObserver;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletFailureState extends AbsFinAppletState {
    private LifecycleObserver g;
    private AlertDialog h;
    private String i;
    private String j;
    private final Error k;
    private final boolean l;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.h.a$a */
    /* JADX INFO: compiled from: FinAppletFailureState.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.h.a$b */
    /* JADX INFO: compiled from: FinAppletFailureState.kt */
    public static final class b extends LifecycleObserverAdapter {
        b() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onDestroy() {
            FinAppletFailureState.this.q();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.h.a$c */
    /* JADX INFO: compiled from: FinAppletFailureState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"createDialog", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.h.a$c$a */
        /* JADX INFO: compiled from: FinAppletFailureState.kt */
        static final class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                FinAppletFailureState.this.getE().l();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.h.a$c$b */
        /* JADX INFO: compiled from: FinAppletFailureState.kt */
        static final class b implements DialogInterface.OnDismissListener {
            b() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                FinAppletFailureState.this.u();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, String str2) {
            super(0);
            this.c = str;
            this.d = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppletFailureState.this.i = this.c;
            FinAppletFailureState.this.j = this.d;
            FinAppletFailureState finAppletFailureState = FinAppletFailureState.this;
            finAppletFailureState.h = new AlertDialog.Builder(finAppletFailureState.getB()).setTitle(this.c).setMessage(this.d).setPositiveButton(R.string.fin_applet_confirm, new a()).setCancelable(false).setOnDismissListener(new b()).create();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.h.a$d */
    /* JADX INFO: compiled from: FinAppletFailureState.kt */
    static final class d extends Lambda implements Function1<h, Unit> {
        final /* synthetic */ int c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i, String str) {
            super(1);
            this.c = i;
            this.d = str;
        }

        public final void a(h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(false, FinAppletFailureState.this.g().getAppId(), this.c, this.d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.h.a$e */
    /* JADX INFO: compiled from: FinAppletFailureState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class e implements Runnable {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.h.a$e$a */
        /* JADX INFO: compiled from: FinAppletFailureState.kt */
        static final class a implements View.OnClickListener {
            a(String str, String str2) {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinAppletFailureState.this.s();
                Host.a(FinAppletFailureState.this.getE(), null, null, null, 7, null);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.h.a$e$b */
        /* JADX INFO: compiled from: FinAppletFailureState.kt */
        static final class b extends Lambda implements Function1<String, String> {
            b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(String str) {
                String title;
                Error titleError = ApiError.INSTANCE.getTitleError(FinAppletFailureState.this.k.getErrCode());
                return (titleError == null || (title = titleError.getTitle()) == null) ? "" : title;
            }
        }

        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FinAppletFailureState finAppletFailureState = FinAppletFailureState.this;
            String strA = finAppletFailureState.a(finAppletFailureState.k.getErrCode());
            if (strA == null) {
                strA = u.a(u.a(FinAppletFailureState.this.k.getTitle(), new b()), null, 1, null);
            }
            String strA2 = u.a(FinAppletFailureState.this.k.getMessage(), null, 1, null);
            FinAppletFailureState finAppletFailureState2 = FinAppletFailureState.this;
            finAppletFailureState2.a(finAppletFailureState2.k.getErrCode(), strA2);
            if (FinAppletFailureState.this.getB().isDestroyed() || FinAppletFailureState.this.getB().isFinishing()) {
                return;
            }
            if (FinAppletFailureState.this.l) {
                FinAppletFailureState.this.a(strA, strA2 + g4.k + FinAppletFailureState.this.k.getErrCode() + g4.l);
                return;
            }
            IFinAppletLoadingPage iFinAppletLoadingPageN = FinAppletFailureState.this.n();
            if (iFinAppletLoadingPageN != null) {
                iFinAppletLoadingPageN.getLoadingLayout().setVisibility(8);
                CapsuleView capsuleViewD = FinAppletFailureState.this.d();
                if (capsuleViewD != null) {
                    capsuleViewD.a((Boolean) false, (Boolean) true);
                }
                if (true ^ Intrinsics.areEqual(strA, strA2)) {
                    iFinAppletLoadingPageN.onLoadingFailure(strA, strA2 + g4.k + FinAppletFailureState.this.k.getErrCode() + g4.l);
                    String str = strA2 + g4.k + FinAppletFailureState.this.k.getErrCode() + g4.l;
                    int errCode = FinAppletFailureState.this.k.getErrCode();
                    String appId = FinAppletFailureState.this.g().getAppId();
                    Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
                    iFinAppletLoadingPageN.onLoadingFailure(strA, str, errCode, appId);
                } else {
                    iFinAppletLoadingPageN.onLoadingFailure("", strA2 + g4.k + FinAppletFailureState.this.k.getErrCode() + g4.l);
                    String str2 = strA2 + g4.k + FinAppletFailureState.this.k.getErrCode() + g4.l;
                    int errCode2 = FinAppletFailureState.this.k.getErrCode();
                    String appId2 = FinAppletFailureState.this.g().getAppId();
                    Intrinsics.checkExpressionValueIsNotNull(appId2, "finAppInfo.appId");
                    iFinAppletLoadingPageN.onLoadingFailure("", str2, errCode2, appId2);
                }
                iFinAppletLoadingPageN.getFailureLayout().setVisibility(0);
                NavigationBar failedNavigationBar = iFinAppletLoadingPageN.getFailedNavigationBar();
                TextView textView = (TextView) iFinAppletLoadingPageN.getFailureLayout().findViewById(R.id.btnFailReload);
                failedNavigationBar.setVisibility(0);
                failedNavigationBar.setTitle("");
                if (textView != null) {
                    textView.setOnClickListener(new a(strA, strA2));
                }
            }
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletFailureState(Host host, Error error, boolean z) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(error, "error");
        this.k = error;
        this.l = z;
    }

    private final void t() {
        u();
        LifecycleRegistry lifecycleRegistry = getE().getLifecycleRegistry();
        b bVar = new b();
        this.g = bVar;
        lifecycleRegistry.addObserver(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        LifecycleObserver lifecycleObserver = this.g;
        if (lifecycleObserver != null) {
            getE().getLifecycleRegistry().removeObserver(lifecycleObserver);
        }
        this.g = null;
    }

    @Override // com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void p() {
        super.p();
        getB().runOnUiThread(new e());
        if (getB().isDestroyed() || getB().isFinishing()) {
            return;
        }
        FinApplet finAppletB = i().g().b(g().getAppId(), g().getAppType());
        if (finAppletB != null && i().b()) {
            j().a(finAppletB, i().a());
            i().a(false);
        }
        if (getE() instanceof AppHost) {
            ((AppHost) getE()).X();
        }
    }

    @Override // com.finogeeks.lib.applet.main.state.AbsFinAppletState
    public void q() {
        super.q();
        AlertDialog alertDialog = this.h;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.h = null;
    }

    public final void s() {
        if (Error.INSTANCE.shouldClearDiskCacheWithErrorCode(this.k)) {
            Application application = getE().getL().getApplication();
            FinApplet applet = g().toFinApplet();
            StoreManager.a aVar = StoreManager.n;
            Intrinsics.checkExpressionValueIsNotNull(application, "application");
            com.finogeeks.lib.applet.d.filestore.b bVarB = aVar.a(application, false).b();
            Intrinsics.checkExpressionValueIsNotNull(applet, "applet");
            String appId = applet.getId();
            String strG = u.g(applet.getFinStoreName());
            String strA = FrameworkUtils.a.a(applet, application, strG);
            File appletDirWithoutFramework = c1.l(application, strG, appId);
            StringBuilder sb = new StringBuilder("clearPartAppletCache appletDirWithoutFramework:");
            Intrinsics.checkExpressionValueIsNotNull(appletDirWithoutFramework, "appletDirWithoutFramework");
            sb.append(appletDirWithoutFramework.getAbsolutePath());
            FLog.d$default("FailureState", sb.toString(), null, 4, null);
            s.b(appletDirWithoutFramework.getAbsolutePath());
            File appArchive = c1.b(application, strG, appId);
            StringBuilder sb2 = new StringBuilder("clearPartAppletCache appArchive:");
            Intrinsics.checkExpressionValueIsNotNull(appArchive, "appArchive");
            sb2.append(appArchive.getAbsolutePath());
            FLog.d$default("FailureState", sb2.toString(), null, 4, null);
            s.b(appArchive.getAbsolutePath());
            File fileA = c1.a(application, strG, strA, appId);
            Intrinsics.checkExpressionValueIsNotNull(fileA, "StorageUtil.getMiniAppDi…          appId\n        )");
            String absolutePath = fileA.getAbsolutePath();
            FLog.d$default("FailureState", "clearPartAppletCache appPath:" + absolutePath, null, 4, null);
            s.b(absolutePath);
            ImageLoader imageLoader = ImageLoader.INSTANCE.get(application);
            if (u.b((CharSequence) applet.getIcon())) {
                String icon = applet.getIcon();
                Intrinsics.checkExpressionValueIsNotNull(icon, "applet.icon");
                File diskCacheFile = imageLoader.getDiskCacheFile(icon);
                String icon2 = applet.getIcon();
                Intrinsics.checkExpressionValueIsNotNull(icon2, "applet.icon");
                imageLoader.removeMemoryCache(icon2);
                s.b(diskCacheFile.getAbsolutePath());
            }
            if (u.b((CharSequence) applet.getThumbnail())) {
                String thumbnail = applet.getThumbnail();
                Intrinsics.checkExpressionValueIsNotNull(thumbnail, "applet.thumbnail");
                File diskCacheFile2 = imageLoader.getDiskCacheFile(thumbnail);
                String thumbnail2 = applet.getThumbnail();
                Intrinsics.checkExpressionValueIsNotNull(thumbnail2, "applet.thumbnail");
                imageLoader.removeMemoryCache(thumbnail2);
                s.b(diskCacheFile2.getAbsolutePath());
            }
            Intrinsics.checkExpressionValueIsNotNull(appId, "appId");
            bVarB.c(appId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        t();
        c cVar = new c(str, str2);
        if (this.h == null) {
            cVar.invoke2();
        } else if ((!Intrinsics.areEqual(this.i, str)) || (!Intrinsics.areEqual(this.j, str2))) {
            AlertDialog alertDialog = this.h;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            cVar.invoke2();
        }
        AlertDialog alertDialog2 = this.h;
        if (alertDialog2 != null) {
            alertDialog2.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, String str) {
        IFinAppletLoader.a.a(i(), "failure", null, 0L, false, null, 22, null);
        getE().a("onAppFailure", new d(i, str));
        a(str);
    }

    private final void a(String str) {
        AbsEventRecorder eventRecorder = CommonKt.getEventRecorder();
        String appId = g().getAppId();
        Intrinsics.checkExpressionValueIsNotNull(appId, "finAppInfo.appId");
        IEventRecorder.a.a(eventRecorder, appId, g().getAppVersion(), g().getSequence(), g().isGrayVersion(), g().getFrameworkVersion(), g().getGroupId(), g().getFinStoreConfig().getApiServer(), str, System.currentTimeMillis(), g().getFrom(), (IEventRecorder.c) null, 1024, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(int i) {
        if (i == 12023) {
            return getB().getString(R.string.fin_applet_error_code_download_framework_file_failed_title);
        }
        if (i != 12024) {
            return null;
        }
        return getB().getString(R.string.fin_applet_error_code_download_applet_file_failed_title);
    }
}
