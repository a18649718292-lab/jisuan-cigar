package com.finogeeks.lib.applet.ipc;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteCallbackList;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FinAppAIDLService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001PB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0003J1\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001d\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001d\u0010\u0013J\u0017\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010!J\u0015\u0010#\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b#\u0010\u001bJ\u0015\u0010$\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\u001bJ'\u0010'\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b-\u0010!J\u0015\u0010.\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b.\u0010/J%\u00102\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r¢\u0006\u0004\b2\u0010(J4\u00106\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0017\u00105\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\t03¢\u0006\u0002\b4H\u0002¢\u0006\u0004\b6\u00107J;\u0010;\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u00108\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010:\u001a\u0004\u0018\u0001092\u0006\u0010*\u001a\u00020\u0010¢\u0006\u0004\b;\u0010<J9\u0010=\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u00108\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010:\u001a\u0002092\u0006\u0010*\u001a\u00020\u0010¢\u0006\u0004\b=\u0010>J%\u0010@\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u0010¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\t¢\u0006\u0004\bB\u0010\u0003J\u0015\u0010C\u001a\u00020\t2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\bC\u0010,J5\u0010H\u001a\u00020\t2\b\u0010D\u001a\u0004\u0018\u00010\r2\b\u0010E\u001a\u0004\u0018\u00010\r2\b\u0010F\u001a\u0004\u0018\u00010\r2\b\u0010G\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bH\u0010IR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020)0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Lcom/finogeeks/lib/applet/ipc/FinAppAIDLService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "onDestroy", "Lcom/finogeeks/lib/applet/ipc/FinAppProcess;", "finAppProcess", "", "name", "params", "Lcom/finogeeks/lib/applet/ipc/IApiCallback$Stub;", "apiCallback", "callInAppletProcess", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/ipc/IApiCallback$Stub;)V", "", "snapShotWholePage", "Lcom/finogeeks/lib/applet/ipc/IBitmapCallback$Stub;", "bitmapCallback", "capturePicture", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;ZLcom/finogeeks/lib/applet/ipc/IBitmapCallback$Stub;)V", "closeApplet", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;)V", "funcName", "dispatchToAppletProcess", "getAppletInfoFromRunning", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;)Ljava/lang/String;", "getCurrentWebViewURL", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;Lcom/finogeeks/lib/applet/ipc/IApiCallback$Stub;)V", "getCurrentWebViewUserAgent", "killDuplicateApplet", "moveTaskToFront", "appId", WiseOpenHianalyticsData.UNION_RESULT, "onNavigateBackApp", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/ipc/IFinAppCallback;", "callback", "registerListener", "(Lcom/finogeeks/lib/applet/ipc/IFinAppCallback;)V", "reloadCurrentWebView", "removeAllCookies", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;)Z", "eventId", "data", "reportEvent", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", com.umeng.ccg.a.z, "runRemoteCallbacks", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;Lkotlin/jvm/functions/Function1;)V", "event", "", "viewId", "sendToServiceJSBridge", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/finogeeks/lib/applet/ipc/IApiCallback$Stub;)V", "sendToWebJSBridge", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;Ljava/lang/String;Ljava/lang/String;ILcom/finogeeks/lib/applet/ipc/IApiCallback$Stub;)V", "script", "serviceExecuteJavaScript", "(Lcom/finogeeks/lib/applet/ipc/FinAppProcess;Ljava/lang/String;Lcom/finogeeks/lib/applet/ipc/IApiCallback$Stub;)V", "syncApps", "unregisterListener", "userId", "channel", "phone", "memberUserId", "updateAppConfig", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/RemoteCallbackList;", "callbackList", "Landroid/os/RemoteCallbackList;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppAIDLService extends Service {
    private final RemoteCallbackList<com.finogeeks.lib.applet.ipc.i> b = new RemoteCallbackList<>();
    private final Handler c = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class b extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(FinAppProcess finAppProcess, String str, String str2, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(1);
            this.b = finAppProcess;
            this.c = str;
            this.d = str2;
            this.e = aVar;
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.b(this.b, this.c, this.d, this.e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class c extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ boolean c;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.g.a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(FinAppProcess finAppProcess, boolean z, com.finogeeks.lib.applet.ipc.g.a aVar) {
            super(1);
            this.b = finAppProcess;
            this.c = z;
            this.d = aVar;
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(this.b, this.c, this.d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class d extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        final /* synthetic */ FinAppProcess b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(FinAppProcess finAppProcess) {
            super(1);
            this.b = finAppProcess;
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(this.b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class e extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(FinAppProcess finAppProcess, String str, String str2, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(1);
            this.b = finAppProcess;
            this.c = str;
            this.d = str2;
            this.e = aVar;
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(this.b, this.c, this.d, this.e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class f extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(1);
            this.b = finAppProcess;
            this.c = aVar;
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class g extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(1);
            this.b = finAppProcess;
            this.c = aVar;
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.b(this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class h extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        final /* synthetic */ FinAppProcess b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(FinAppProcess finAppProcess) {
            super(1);
            this.b = finAppProcess;
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.e(this.b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class i extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(FinAppProcess finAppProcess, String str, String str2) {
            super(1);
            this.b = finAppProcess;
            this.c = str;
            this.d = str2;
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.b(this.b, this.c, this.d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class j extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(1);
            this.b = finAppProcess;
            this.c = aVar;
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.c(this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class k extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(FinAppProcess finAppProcess, String str, String str2) {
            super(1);
            this.b = finAppProcess;
            this.c = str;
            this.d = str2;
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(this.b, this.c, this.d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinAppProcess c;
        final /* synthetic */ Function1 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(FinAppProcess finAppProcess, Function1 function1) {
            super(0);
            this.c = finAppProcess;
            this.d = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            synchronized (FinAppAIDLService.this.b) {
                try {
                    int iBeginBroadcast = FinAppAIDLService.this.b.beginBroadcast();
                    FLog.d$default("FinAppAIDLService", "runRemoteCallbacks number : " + iBeginBroadcast, null, 4, null);
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        try {
                            if (this.c == null) {
                                Function1 function1 = this.d;
                                IInterface broadcastItem = FinAppAIDLService.this.b.getBroadcastItem(i);
                                Intrinsics.checkExpressionValueIsNotNull(broadcastItem, "callbackList.getBroadcastItem(i)");
                                function1.invoke(broadcastItem);
                            } else {
                                com.finogeeks.lib.applet.ipc.i callback = (com.finogeeks.lib.applet.ipc.i) FinAppAIDLService.this.b.getBroadcastItem(i);
                                Intrinsics.checkExpressionValueIsNotNull(callback, "callback");
                                if (callback.i() == this.c.getB() && Intrinsics.areEqual(callback.h(), this.c.getF())) {
                                    this.d.invoke(callback);
                                }
                            }
                        } catch (Throwable th) {
                            FinAppAIDLService.this.b.finishBroadcast();
                            throw th;
                        }
                    }
                    FinAppAIDLService.this.b.finishBroadcast();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class m implements Runnable {
        final /* synthetic */ l b;

        m(l lVar) {
            this.b = lVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.b.invoke2();
                FLog.d$default("FinAppAIDLService", "Delay runRemoteCallbacks success", null, 4, null);
            } catch (Exception e) {
                FLog.e("FinAppAIDLService", "Delay runRemoteCallbacks error:", e);
            }
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class n extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ Integer e;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(FinAppProcess finAppProcess, String str, String str2, Integer num, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(1);
            this.b = finAppProcess;
            this.c = str;
            this.d = str2;
            this.e = num;
            this.f = aVar;
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            FinAppProcess finAppProcess = this.b;
            String str = this.c;
            String str2 = this.d;
            Integer num = this.e;
            receiver.b(finAppProcess, str, str2, num != null ? num.intValue() : 0, this.f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class o extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(FinAppProcess finAppProcess, String str, String str2, int i, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(1);
            this.b = finAppProcess;
            this.c = str;
            this.d = str2;
            this.e = i;
            this.f = aVar;
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(this.b, this.c, this.d, this.e, this.f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class p extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        final /* synthetic */ FinAppProcess b;
        final /* synthetic */ String c;
        final /* synthetic */ com.finogeeks.lib.applet.ipc.f.a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(FinAppProcess finAppProcess, String str, com.finogeeks.lib.applet.ipc.f.a aVar) {
            super(1);
            this.b = finAppProcess;
            this.c = str;
            this.d = aVar;
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(this.b, this.c, this.d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class q extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        public static final q b = new q();

        q() {
            super(1);
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.f();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: FinAppAIDLService.kt */
    static final class r extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.i, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(String str, String str2, String str3, String str4) {
            super(1);
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
        }

        public final void a(com.finogeeks.lib.applet.ipc.i receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(this.b, this.c, this.d, this.e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.i iVar) {
            a(iVar);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    public final void b(com.finogeeks.lib.applet.ipc.i callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        synchronized (this.b) {
            this.b.unregister(callback);
        }
    }

    public final void c(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f.a apiCallback) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(apiCallback, "apiCallback");
        a(finAppProcess, new j(finAppProcess, apiCallback));
    }

    public final void d(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        synchronized (this.b) {
            try {
                int iBeginBroadcast = this.b.beginBroadcast();
                FLog.d$default("FinAppAIDLService", "runRemoteCallbacks number : " + iBeginBroadcast, null, 4, null);
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        com.finogeeks.lib.applet.ipc.i callback = (com.finogeeks.lib.applet.ipc.i) this.b.getBroadcastItem(i2);
                        try {
                            Intrinsics.checkExpressionValueIsNotNull(callback, "callback");
                            if (callback.i() == finAppProcess.getB()) {
                                callback.b();
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    } catch (Throwable th2) {
                        this.b.finishBroadcast();
                        throw th2;
                    }
                }
                this.b.finishBroadcast();
            } catch (Exception e2) {
                FLog.d("FinAppAIDLService", "moveTaskToFront", e2);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean e(FinAppProcess finAppProcess) {
        boolean zI;
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        synchronized (this.b) {
            zI = false;
            try {
                int iBeginBroadcast = this.b.beginBroadcast();
                FLog.d$default("FinAppAIDLService", "runRemoteCallbacks number : " + iBeginBroadcast, null, 4, null);
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        com.finogeeks.lib.applet.ipc.i callback = (com.finogeeks.lib.applet.ipc.i) this.b.getBroadcastItem(i2);
                        try {
                            Intrinsics.checkExpressionValueIsNotNull(callback, "callback");
                            if (callback.i() == finAppProcess.getB() && Intrinsics.areEqual(callback.h(), finAppProcess.getF())) {
                                zI = callback.i(finAppProcess.getF());
                                break;
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    } catch (Throwable th2) {
                        this.b.finishBroadcast();
                        throw th2;
                    }
                }
                this.b.finishBroadcast();
            } catch (Exception e2) {
                FLog.d("FinAppAIDLService", "removeAllCookies", e2);
            }
            Unit unit = Unit.INSTANCE;
        }
        return zI;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new FinAppAIDLServiceBinder(this).asBinder();
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            this.c.removeCallbacksAndMessages(null);
            this.b.kill();
        } catch (Exception e2) {
            FLog.d("FinAppAIDLService", " onDestroy", e2);
        }
        super.onDestroy();
    }

    public final void a(com.finogeeks.lib.applet.ipc.i callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        synchronized (this.b) {
            this.b.register(callback);
        }
    }

    public final void c(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        a((FinAppProcess) null, new h(finAppProcess));
    }

    public final void b(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f.a apiCallback) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(apiCallback, "apiCallback");
        a(finAppProcess, new g(finAppProcess, apiCallback));
    }

    public final void a() {
        a(this, (FinAppProcess) null, q.b, 1, (Object) null);
    }

    public final void b(FinAppProcess finAppProcess, String funcName, String str, com.finogeeks.lib.applet.ipc.f.a aVar) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(funcName, "funcName");
        a(finAppProcess, new e(finAppProcess, funcName, str, aVar));
    }

    public final void a(FinAppProcess finAppProcess, boolean z, com.finogeeks.lib.applet.ipc.g.a bitmapCallback) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(bitmapCallback, "bitmapCallback");
        a(finAppProcess, new c(finAppProcess, z, bitmapCallback));
    }

    public final void b(FinAppProcess finAppProcess, String eventId, String data) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        Intrinsics.checkParameterIsNotNull(data, "data");
        a(finAppProcess, new k(finAppProcess, eventId, data));
    }

    public final void a(FinAppProcess finAppProcess, String script, com.finogeeks.lib.applet.ipc.f.a callback) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(script, "script");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        a(finAppProcess, new p(finAppProcess, script, callback));
    }

    public final String b(FinAppProcess finAppProcess) {
        String strC;
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        synchronized (this.b) {
            strC = null;
            try {
                int iBeginBroadcast = this.b.beginBroadcast();
                FLog.d$default("FinAppAIDLService", "runRemoteCallbacks number : " + iBeginBroadcast, null, 4, null);
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        com.finogeeks.lib.applet.ipc.i callback = (com.finogeeks.lib.applet.ipc.i) this.b.getBroadcastItem(i2);
                        try {
                            Intrinsics.checkExpressionValueIsNotNull(callback, "callback");
                            if (callback.i() == finAppProcess.getB()) {
                                strC = callback.c();
                                break;
                            }
                            continue;
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    } catch (Throwable th2) {
                        this.b.finishBroadcast();
                        throw th2;
                    }
                }
                this.b.finishBroadcast();
            } catch (Exception e2) {
                FLog.d("FinAppAIDLService", "getAppletInfoFromRunning", e2);
            }
            Unit unit = Unit.INSTANCE;
        }
        return strC;
    }

    public final void a(FinAppProcess finAppProcess, String str, String str2, int i2, com.finogeeks.lib.applet.ipc.f.a callback) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        a(finAppProcess, new o(finAppProcess, str, str2, i2, callback));
    }

    public final void a(FinAppProcess finAppProcess, String str, String str2, Integer num, com.finogeeks.lib.applet.ipc.f.a callback) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        a(finAppProcess, new n(finAppProcess, str, str2, num, callback));
    }

    public final void a(FinAppProcess finAppProcess, com.finogeeks.lib.applet.ipc.f.a apiCallback) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(apiCallback, "apiCallback");
        a(finAppProcess, new f(finAppProcess, apiCallback));
    }

    public final void a(FinAppProcess finAppProcess, String name, String str, com.finogeeks.lib.applet.ipc.f.a aVar) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(name, "name");
        a(finAppProcess, new b(finAppProcess, name, str, aVar));
    }

    public final void a(FinAppProcess finAppProcess) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        a(finAppProcess, new d(finAppProcess));
    }

    public final void a(FinAppProcess finAppProcess, String appId, String str) {
        Intrinsics.checkParameterIsNotNull(finAppProcess, "finAppProcess");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        a(finAppProcess, new i(finAppProcess, appId, str));
    }

    public final void a(String str, String str2, String str3, String str4) {
        a(this, (FinAppProcess) null, new r(str, str2, str3, str4), 1, (Object) null);
    }

    static /* synthetic */ void a(FinAppAIDLService finAppAIDLService, FinAppProcess finAppProcess, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            finAppProcess = null;
        }
        finAppAIDLService.a(finAppProcess, (Function1<? super com.finogeeks.lib.applet.ipc.i, Unit>) function1);
    }

    private final void a(FinAppProcess finAppProcess, Function1<? super com.finogeeks.lib.applet.ipc.i, Unit> function1) {
        l lVar = new l(finAppProcess, function1);
        try {
            lVar.invoke2();
        } catch (Exception e2) {
            FLog.e("FinAppAIDLService", "runRemoteCallbacks error:", e2);
            this.c.postDelayed(new m(lVar), 500L);
        }
    }
}
