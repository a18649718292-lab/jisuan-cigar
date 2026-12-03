package com.finogeeks.lib.applet.service.j2v8;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.V8Array;
import com.eclipsesource.v8.V8ArrayBuffer;
import com.eclipsesource.v8.V8Object;
import com.eclipsesource.v8.V8Value;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.i.pack.PackageManager;
import com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender;
import com.finogeeks.lib.applet.jsbridge.IJSExecutor;
import com.finogeeks.lib.applet.jsbridge.JSInterface;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.load.IFinAppletLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.webview.FinAppletUserAgent;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.sdk.api.AppletCustomJSInjectionHandler;
import com.finogeeks.lib.applet.service.AbsJSEngine;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.service.j2v8.timer.Timer;
import com.finogeeks.lib.applet.utils.ActionQueue;
import com.finogeeks.lib.applet.utils.c1;
import com.finogeeks.lib.applet.utils.d1;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.w9;
import java.io.File;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: J2V8Engine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0004\u0086\u0001\u0087\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u0013J\u0019\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u0011J\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010#J2\u0010*\u001a\u00020\u000b2!\u0010)\u001a\u001d\u0012\u0013\u0012\u00110%¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u000b0$H\u0004¢\u0006\u0004\b*\u0010+J3\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010\u00072\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010-J\u001f\u00101\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u0007H\u0004¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b3\u00104J;\u0010:\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00072\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u000206052\u0006\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u0010;J?\u0010?\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00072\u001e\u0010>\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00070=0<2\u0006\u00109\u001a\u00020\u0007H\u0016¢\u0006\u0004\b?\u0010@J/\u0010C\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010A\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020\u000eH\u0016¢\u0006\u0004\bC\u0010DJ\u001d\u0010G\u001a\u00020\u000b2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0<H\u0016¢\u0006\u0004\bG\u0010HJ\u001f\u0010J\u001a\u00020\u000b2\u000e\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010<H\u0016¢\u0006\u0004\bJ\u0010HJ\u000f\u0010K\u001a\u00020\u000bH\u0016¢\u0006\u0004\bK\u0010\u0013J\u0019\u0010M\u001a\u0004\u0018\u00010\u00072\u0006\u0010L\u001a\u00020\u0007H\u0016¢\u0006\u0004\bM\u0010NJ-\u0010P\u001a\u00020\u000b2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020E0<2\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u000bH\u0016¢\u0006\u0004\bR\u0010\u0013J\r\u0010S\u001a\u00020\u000b¢\u0006\u0004\bS\u0010\u0013J\u001f\u0010W\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\u00072\u0006\u0010V\u001a\u00020UH\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020%H\u0004¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020%H\u0004¢\u0006\u0004\b[\u0010ZJ-\u0010]\u001a\u00020\u000b2\b\u0010T\u001a\u0004\u0018\u00010\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\b\u0010\\\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u000bH\u0016¢\u0006\u0004\b_\u0010\u0013J\u000f\u0010`\u001a\u00020\u000bH\u0016¢\u0006\u0004\b`\u0010\u0013J\u0019\u0010a\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\ba\u0010\u001fJ\u0019\u0010b\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\bb\u0010\u001fJ?\u0010e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072$\u0010)\u001a \u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u00020\u000b0cH\u0002¢\u0006\u0004\be\u0010fR\u0018\u0010h\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010iR\u0018\u0010l\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\"\u0010n\u001a\u00020\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bn\u0010p\"\u0004\bq\u0010rR7\u0010y\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070sj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u001b\u0010~\u001a\u00020z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010v\u001a\u0004\b|\u0010}R%\u0010/\u001a\u00020.8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0004\b/\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0005\b\u0082\u0001\u00104R\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/service/j2v8/J2V8Engine;", "Lcom/finogeeks/lib/applet/service/AbsJSEngine;", "Lcom/finogeeks/lib/applet/service/j2v8/IJ2V8Engine;", "Lcom/finogeeks/lib/applet/service/AppService;", "appService", "<init>", "(Lcom/finogeeks/lib/applet/service/AppService;)V", "", "script", "Landroid/webkit/ValueCallback;", "valueCallback", "", "executeJavaScript", "(Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "", "size", "createAudioDataBuffer", "(I)V", "releaseAudioDataBuffer", "()V", "target", "", "buffer", "", "isLastFrame", "injectAudioDataBuffer", "(Ljava/lang/String;[BZ)V", "destroy", "clearExecuteJSQueue", "params", "clearTimeout", "(Ljava/lang/String;)V", "createBigDataBuffer", "key", "createZipDataBuffer", "(Ljava/lang/String;I)V", "Lkotlin/Function1;", "Ljava/lang/Runnable;", "Lkotlin/ParameterName;", "name", "runnable", com.umeng.ccg.a.z, "executeJSQueueActions", "(Lkotlin/jvm/functions/Function1;)V", "uri", "(Ljava/lang/String;Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "Lcom/eclipsesource/v8/V8;", "v8", "userAgent", "init", "(Lcom/eclipsesource/v8/V8;Ljava/lang/String;)V", "initGameEnvIfNeed", "(Lcom/eclipsesource/v8/V8;)V", "", "", "map", w9.n, "id", "injectArrayBufferMap", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "", "Lkotlin/Triple;", "tripleList", "injectArrayBufferTriple", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "width", "height", "injectBigDataBuffer", "(Ljava/lang/String;[BII)V", "Lcom/finogeeks/lib/applet/rest/model/Package;", WiseOpenHianalyticsData.UNION_RESULT, "injectPackageJSs", "(Ljava/util/List;)V", "jsContentList", "loadExtJSList", "loadGameService", "path", "loadJSFile", "(Ljava/lang/String;)Ljava/lang/String;", "packages", "loadPackageJS", "(Ljava/util/List;Landroid/webkit/ValueCallback;)V", "loadSubpackagesService", "loadWholePackageService", "event", "Lcom/finogeeks/lib/applet/service/j2v8/timer/TimerTask;", "timerTask", "onTimerEvent", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/service/j2v8/timer/TimerTask;)V", "postToExecuteJSQueue", "(Ljava/lang/Runnable;)V", "postToExecuteJSQueueAtFront", "viewIds", "publish", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "releaseBigDataBuffer", "releaseZipDataBuffer", "setInterval", "setTimeout", "Lkotlin/Function4;", "", "setTimer", "(Ljava/lang/String;Lkotlin/jvm/functions/Function4;)V", "Lcom/eclipsesource/v8/V8ArrayBuffer;", "audioDataBuffer", "Lcom/eclipsesource/v8/V8ArrayBuffer;", "bigDataBuffer", "Lcom/finogeeks/lib/applet/utils/ActionQueue;", "executeJSQueue", "Lcom/finogeeks/lib/applet/utils/ActionQueue;", "isServiceJSLoad", "Z", "()Z", "setServiceJSLoad", "(Z)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "scriptMap$delegate", "Lkotlin/Lazy;", "getScriptMap", "()Ljava/util/HashMap;", "scriptMap", "Lcom/finogeeks/lib/applet/service/j2v8/timer/Timer;", "timer$delegate", "getTimer", "()Lcom/finogeeks/lib/applet/service/j2v8/timer/Timer;", "timer", "Lcom/eclipsesource/v8/V8;", "getV8", "()Lcom/eclipsesource/v8/V8;", "setV8", "Lcom/eclipsesource/v8/V8Object;", "zipDataV8Object", "Lcom/eclipsesource/v8/V8Object;", "Companion", "Log", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class J2V8Engine extends AbsJSEngine implements IJ2V8Engine {
    static final /* synthetic */ KProperty[] m = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(J2V8Engine.class), "scriptMap", "getScriptMap()Ljava/util/HashMap;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(J2V8Engine.class), "timer", "getTimer()Lcom/finogeeks/lib/applet/service/j2v8/timer/Timer;"))};
    public V8 f;
    private ActionQueue g;
    private volatile boolean h;
    private final Lazy i;
    private final Lazy j;
    private V8ArrayBuffer k;
    private V8ArrayBuffer l;

    /* JADX INFO: compiled from: J2V8Engine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J%\u0010\u0007\u001a\u00020\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\t\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/service/j2v8/J2V8Engine$Log;", "", "()V", "d", "", NotificationCompat.CATEGORY_MESSAGE, "", "testlog", "message", "", "([Ljava/lang/Object;)V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Log {
        public final void d(String msg) {
            Intrinsics.checkParameterIsNotNull(msg, "msg");
            FLog.d$default("J2V8Engine", "log d: " + msg, null, 4, null);
        }

        public final void testlog(Object... message) {
            Intrinsics.checkParameterIsNotNull(message, "message");
            FLog.d$default("J2V8Engine", "log message: " + ArraysKt.joinToString$default(message, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), null, 4, null);
        }
    }

    /* JADX INFO: compiled from: J2V8Engine.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: J2V8Engine.kt */
    static final class b extends Lambda implements Function1<ActionQueue.a, Unit> {
        final /* synthetic */ Function1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(J2V8Engine j2V8Engine, Function1 function1) {
            super(1);
            this.b = function1;
        }

        public final void a(ActionQueue.a it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            this.b.invoke(it.a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ActionQueue.a aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: J2V8Engine.kt */
    static final class c extends Lambda implements Function1<V8, Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ ValueCallback e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, String str2, ValueCallback valueCallback) {
            super(1);
            this.c = str;
            this.d = str2;
            this.e = valueCallback;
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0070  */
        /* JADX WARN: Code duplicated, block: B:37:0x0075  */
        public final void a(V8 receiver) throws Throwable {
            V8Object object;
            Throwable th;
            V8Array v8ArrayPush;
            Exception e;
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                Object objExecuteScript = receiver.executeScript(this.c, this.d);
                if (!(objExecuteScript instanceof V8Array)) {
                    ValueCallback valueCallback = this.e;
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(objExecuteScript != null ? objExecuteScript.toString() : null);
                        return;
                    }
                    return;
                }
                try {
                    object = J2V8Engine.this.q().getObject("JSON");
                    try {
                        v8ArrayPush = new V8Array(J2V8Engine.this.q()).push((V8Value) objExecuteScript);
                        try {
                            try {
                                Object objExecuteFunction = object.executeFunction("stringify", v8ArrayPush);
                                String string = objExecuteFunction != null ? objExecuteFunction.toString() : null;
                                ValueCallback valueCallback2 = this.e;
                                if (valueCallback2 != null) {
                                    valueCallback2.onReceiveValue(string);
                                }
                                if (object != null) {
                                    object.close();
                                }
                                if (v8ArrayPush == null) {
                                    return;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                e.printStackTrace();
                                if (object != null) {
                                    object.close();
                                }
                                if (v8ArrayPush == null) {
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (object != null) {
                                object.close();
                            }
                            if (v8ArrayPush != null) {
                                v8ArrayPush.close();
                            }
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        v8ArrayPush = null;
                    } catch (Throwable th3) {
                        th = th3;
                        v8ArrayPush = null;
                        if (object != null) {
                            object.close();
                        }
                        if (v8ArrayPush != null) {
                            v8ArrayPush.close();
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    object = null;
                    e = e4;
                    v8ArrayPush = null;
                } catch (Throwable th4) {
                    object = null;
                    th = th4;
                    v8ArrayPush = null;
                }
                v8ArrayPush.close();
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(V8 v8) throws Throwable {
            a(v8);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: J2V8Engine.kt */
    static final class d extends Lambda implements Function2<String, Class<?>[], Unit> {
        final /* synthetic */ V8Object b;
        final /* synthetic */ JSInterface c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(V8Object v8Object, JSInterface jSInterface) {
            super(2);
            this.b = v8Object;
            this.c = jSInterface;
        }

        public final void a(String functionName, Class<?>[] parameterTypes) {
            Intrinsics.checkParameterIsNotNull(functionName, "functionName");
            Intrinsics.checkParameterIsNotNull(parameterTypes, "parameterTypes");
            this.b.registerJavaMethod(this.c, functionName, functionName, parameterTypes);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Class<?>[] clsArr) {
            a(str, clsArr);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: J2V8Engine.kt */
    static final class e extends Lambda implements Function1<V8, Unit> {
        final /* synthetic */ byte[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(byte[] bArr) {
            super(1);
            this.b = bArr;
        }

        public final void a(V8 receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.executeScript(new String(this.b, Charsets.UTF_8));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(V8 v8) {
            a(v8);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: J2V8Engine.kt */
    static final class f extends Lambda implements Function1<V8, Unit> {
        final /* synthetic */ File b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(File file) {
            super(1);
            this.b = file;
        }

        public final void a(V8 receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.executeScript(FilesKt.readText$default(this.b, null, 1, null));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(V8 v8) {
            a(v8);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: J2V8Engine.kt */
    static final class g extends Lambda implements Function0<HashMap<String, String>> {
        public static final g b = new g();

        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, String> invoke() {
            return new HashMap<>();
        }
    }

    /* JADX INFO: compiled from: J2V8Engine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "timeoutID", "", "callbackId", "delay", "", "timer", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class h extends Lambda implements Function4<Integer, Integer, Long, Long, Unit> {

        /* JADX INFO: compiled from: J2V8Engine.kt */
        static final class a extends Lambda implements Function1<com.finogeeks.lib.applet.service.j2v8.timer.b, Unit> {
            a() {
                super(1);
            }

            public final void a(com.finogeeks.lib.applet.service.j2v8.timer.b timerTask) {
                Intrinsics.checkParameterIsNotNull(timerTask, "timerTask");
                J2V8Engine.this.a("onSetInterval", timerTask);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.service.j2v8.timer.b bVar) {
                a(bVar);
                return Unit.INSTANCE;
            }
        }

        h() {
            super(4);
        }

        public final void a(int i, int i2, long j, long j2) {
            J2V8Engine.this.u().a(new com.finogeeks.lib.applet.service.j2v8.timer.b(i, i2, j, j2, new a()));
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Long l, Long l2) {
            a(num.intValue(), num2.intValue(), l.longValue(), l2.longValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: J2V8Engine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "timeoutID", "", "callbackId", "delay", "", "timer", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class i extends Lambda implements Function4<Integer, Integer, Long, Long, Unit> {

        /* JADX INFO: compiled from: J2V8Engine.kt */
        static final class a extends Lambda implements Function1<com.finogeeks.lib.applet.service.j2v8.timer.b, Unit> {
            a() {
                super(1);
            }

            public final void a(com.finogeeks.lib.applet.service.j2v8.timer.b timerTask) {
                Intrinsics.checkParameterIsNotNull(timerTask, "timerTask");
                J2V8Engine.this.a("onSetTimeout", timerTask);
                J2V8Engine.this.u().a(timerTask.c());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.service.j2v8.timer.b bVar) {
                a(bVar);
                return Unit.INSTANCE;
            }
        }

        i() {
            super(4);
        }

        public final void a(int i, int i2, long j, long j2) {
            J2V8Engine.this.u().b(new com.finogeeks.lib.applet.service.j2v8.timer.b(i, i2, j, j2, new a()));
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Long l, Long l2) {
            a(num.intValue(), num2.intValue(), l.longValue(), l2.longValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: J2V8Engine.kt */
    static final class j extends Lambda implements Function0<Timer> {
        public static final j b = new j();

        j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Timer invoke() {
            return new Timer();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J2V8Engine(AppService appService) {
        super(appService);
        Intrinsics.checkParameterIsNotNull(appService, "appService");
        this.i = LazyKt.lazy(g.b);
        this.j = LazyKt.lazy(j.b);
    }

    private final void b(V8 v8) {
        if (i().isGame() && !d().isDestroyed()) {
            v8.executeScript("function nativeCreateProxy(obj) {\n    return new Proxy(obj, {\n        set: function (target, key, value) {\n            var oldValue = target[key];\n            if (oldValue == undefined) {\n                oldValue = null;\n            }\n            target[key] = value;\n            target.onPropertyUpdate(target, key, value, oldValue);\n            return true;\n        }\n    })\n}");
            V8Object v8Object = new V8Object(v8);
            Log log = new Log();
            v8.add("log", v8Object);
            v8Object.registerJavaMethod(log, "d", "d", new Class[]{String.class});
            v8Object.close();
            V8NativeGlobal.b bVar = V8NativeGlobal.d;
            FragmentActivity fragmentActivityD = d();
            if (fragmentActivityD == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.FinAppHomeActivity");
            }
            V8Object v8ObjectA = bVar.a((FinAppHomeActivity) fragmentActivityD, this).a();
            v8.add("NativeGlobal", v8ObjectA);
            v8ObjectA.close();
        }
    }

    private final void t() {
        synchronized (this) {
            ActionQueue actionQueue = this.g;
            if (actionQueue != null) {
                actionQueue.a();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Timer u() {
        Lazy lazy = this.j;
        KProperty kProperty = m[1];
        return (Timer) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.service.IJSEngine
    public final void c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.IJ2V8Engine
    public void createAudioDataBuffer(int size) {
        V8ArrayBuffer v8ArrayBuffer = this.l;
        if (v8ArrayBuffer == null) {
            V8 v8 = this.f;
            if (v8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8");
            }
            this.l = new V8ArrayBuffer(v8, size);
            V8 v9 = this.f;
            if (v9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8");
            }
            v9.add("audioDataBuffer", this.l);
            return;
        }
        if (v8ArrayBuffer == null) {
            Intrinsics.throwNpe();
        }
        if (size > v8ArrayBuffer.limit()) {
            V8ArrayBuffer v8ArrayBuffer2 = this.l;
            if (v8ArrayBuffer2 == null) {
                Intrinsics.throwNpe();
            }
            v8ArrayBuffer2.close();
            V8 v10 = this.f;
            if (v10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8");
            }
            this.l = new V8ArrayBuffer(v10, size);
            V8 v11 = this.f;
            if (v11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8");
            }
            v11.add("audioDataBuffer", this.l);
        }
    }

    @Override // com.finogeeks.lib.applet.service.AbsJSEngine, com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void d(String str, String str2, String str3) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1155072910) {
                if (iHashCode != -557126809) {
                    if (iHashCode == 1199445972 && str.equals("custom_event_setInterval")) {
                        c(str2);
                        return;
                    }
                } else if (str.equals("custom_event_clearTimeout")) {
                    b(str2);
                    return;
                }
            } else if (str.equals("custom_event_setTimeout")) {
                d(str2);
                return;
            }
        }
        super.d(str, str2, str3);
    }

    @Override // com.finogeeks.lib.applet.service.IJSEngine
    public void destroy() {
        t();
        u().a();
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSExecutor
    public void executeJavaScript(String script, ValueCallback<String> valueCallback) {
        Intrinsics.checkParameterIsNotNull(script, "script");
        a(script, (String) null, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.IJ2V8Engine
    public void injectAudioDataBuffer(String target, byte[] buffer, boolean isLastFrame) {
        Intrinsics.checkParameterIsNotNull(target, "target");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        int length = buffer.length;
        V8ArrayBuffer v8ArrayBuffer = this.l;
        if (v8ArrayBuffer == null || length != v8ArrayBuffer.limit()) {
            V8 v8 = this.f;
            if (v8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8");
            }
            this.l = new V8ArrayBuffer(v8, buffer.length);
            V8 v9 = this.f;
            if (v9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8");
            }
            v9.add("audioDataBuffer", this.l);
        } else {
            V8ArrayBuffer v8ArrayBuffer2 = this.l;
            if (v8ArrayBuffer2 != null) {
                v8ArrayBuffer2.rewind();
            }
        }
        V8ArrayBuffer v8ArrayBuffer3 = this.l;
        if (v8ArrayBuffer3 != null) {
            v8ArrayBuffer3.put(buffer);
        }
        if (this.l != null) {
            String str = "window.bigData({ target: '" + target + "', data: { buffer: audioDataBuffer, isLastFrame: " + isLastFrame + "}})";
            try {
                V8 v10 = this.f;
                if (v10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("v8");
                }
                v10.executeScript(str);
            } catch (Throwable th) {
                FLog.e("J2V8Engine", "injectAudioDataBuffer failed", th);
            }
        }
    }

    public final HashMap<String, String> p() {
        Lazy lazy = this.i;
        KProperty kProperty = m[0];
        return (HashMap) lazy.getValue();
    }

    public final V8 q() {
        V8 v8 = this.f;
        if (v8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8");
        }
        return v8;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    protected final boolean getH() {
        return this.h;
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.IJ2V8Engine
    public void releaseAudioDataBuffer() {
        V8ArrayBuffer v8ArrayBuffer = this.l;
        if (v8ArrayBuffer != null) {
            v8ArrayBuffer.close();
        }
        this.l = null;
    }

    public void s() {
        V8ArrayBuffer v8ArrayBuffer = this.k;
        if (v8ArrayBuffer != null) {
            v8ArrayBuffer.close();
        }
        this.k = null;
    }

    @Override // com.finogeeks.lib.applet.service.AbsJSEngine
    public void c(List<Package> result) {
        Intrinsics.checkParameterIsNotNull(result, "result");
        File fileC = m().c();
        if (i().isLazyLoading()) {
            if (!m().e("common.app.js")) {
                m().f("common.app.js");
                if (com.finogeeks.lib.applet.m.a.a.a(f().getAppId())) {
                    for (Package r7 : result) {
                        boolean zA = m().a(r7);
                        Boolean independent = r7.getIndependent();
                        boolean zBooleanValue = independent != null ? independent.booleanValue() : false;
                        if (zA || zBooleanValue) {
                            byte[] bArrC = com.finogeeks.lib.applet.m.a.a.c(com.finogeeks.lib.applet.m.a.a.b(fileC.getAbsolutePath() + File.separator + r7.getName() + c1.a), "common.app.js");
                            if (bArrC == null) {
                                break;
                            }
                            IJSExecutor.a.a(this, new String(bArrC, Charsets.UTF_8), null, 2, null);
                            break;
                        }
                    }
                } else {
                    File file = new File(fileC, "common.app.js");
                    if (file.exists()) {
                        IJSExecutor.a.a(this, FilesKt.readText$default(file, null, 1, null), null, 2, null);
                    }
                }
            }
        } else if (!m().e("pageframe.js")) {
            m().f("pageframe.js");
            if (com.finogeeks.lib.applet.m.a.a.a(f().getAppId())) {
                for (Package r8 : result) {
                    boolean zA2 = m().a(r8);
                    Boolean independent2 = r8.getIndependent();
                    boolean zBooleanValue2 = independent2 != null ? independent2.booleanValue() : false;
                    if (zA2 || zBooleanValue2) {
                        byte[] bArrC2 = com.finogeeks.lib.applet.m.a.a.c(com.finogeeks.lib.applet.m.a.a.b(fileC.getAbsolutePath() + File.separator + r8.getName() + c1.a), "pageframe.js");
                        if (bArrC2 == null) {
                            break;
                        }
                        IJSExecutor.a.a(this, new String(bArrC2, Charsets.UTF_8), null, 2, null);
                        break;
                    }
                }
            } else {
                File file2 = new File(fileC, "pageframe.js");
                if (file2.exists()) {
                    IJSExecutor.a.a(this, FilesKt.readText$default(file2, null, 1, null), null, 2, null);
                }
            }
        }
        if (!com.finogeeks.lib.applet.m.a.a.a(f().getAppId())) {
            for (String str : a(result)) {
                m().f(str);
                File file3 = new File(fileC, str);
                if (file3.exists()) {
                    String str2 = "http://app/" + file3.getName();
                    HashMap<String, String> mapP = p();
                    String absolutePath = file3.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath, "file.absolutePath");
                    mapP.put(str2, absolutePath);
                    IJ2V8Engine.a.a(this, FilesKt.readText$default(file3, null, 1, null), str2, null, 4, null);
                }
            }
            return;
        }
        for (Map.Entry<String, List<String>> entry : b(result).entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            m().b(value);
            long jB = com.finogeeks.lib.applet.m.a.a.b(fileC.getAbsolutePath() + File.separator + key + c1.a);
            for (String str3 : value) {
                byte[] bArrC3 = com.finogeeks.lib.applet.m.a.a.c(jB, str3);
                if (bArrC3 != null) {
                    String str4 = "http://app/" + str3;
                    p().put(str4, str3);
                    IJ2V8Engine.a.a(this, new String(bArrC3, Charsets.UTF_8), str4, null, 4, null);
                }
            }
        }
    }

    public final void a(V8 v8) {
        Intrinsics.checkParameterIsNotNull(v8, "<set-?>");
        this.f = v8;
    }

    protected final void a(boolean z) {
        this.h = z;
    }

    protected final void a(V8 v8, String userAgent) {
        Intrinsics.checkParameterIsNotNull(v8, "v8");
        Intrinsics.checkParameterIsNotNull(userAgent, "userAgent");
        this.f = v8;
        com.finogeeks.lib.applet.service.d.a(getB(), v8);
        v8.add("isAndroidJ2V8", "true");
        V8Object v8Object = new V8Object(v8);
        v8Object.add("userAgent", FinAppletUserAgent.a.b(d(), userAgent));
        v8.add("navigator", v8Object);
        v8Object.close();
        JSInterface jSInterface = new JSInterface(getB(), this);
        V8Object v8Object2 = new V8Object(v8);
        v8.add("FinChatJSCore", v8Object2);
        b(v8);
        d dVar = new d(v8Object2, jSInterface);
        Class<?>[] clsArr = {String.class, String.class, String.class};
        Class<?>[] clsArr2 = {String.class, String.class, Integer.TYPE};
        dVar.a("publishHandler", clsArr);
        dVar.a("webPublishHandler", clsArr);
        dVar.a("invokeHandler", clsArr2);
        dVar.a("webInvokeHandler", clsArr2);
        v8Object2.close();
        Log log = new Log();
        Method[] declaredMethods = Log.class.getDeclaredMethods();
        Intrinsics.checkExpressionValueIsNotNull(declaredMethods, "Log::class.java.declaredMethods");
        for (Method it : declaredMethods) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            v8.registerJavaMethod(log, it.getName(), it.getName(), it.getParameterTypes());
        }
    }

    private final void d(String str) {
        a(str, new i());
    }

    protected final void b(Runnable runnable) {
        Intrinsics.checkParameterIsNotNull(runnable, "runnable");
        synchronized (this) {
            if (this.g == null) {
                this.g = new ActionQueue();
            }
            ActionQueue actionQueue = this.g;
            if (actionQueue == null) {
                Intrinsics.throwNpe();
            }
            actionQueue.b(runnable);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void b(String str) {
        Integer numValueOf;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        try {
            numValueOf = Integer.valueOf(Integer.parseInt(str));
        } catch (Exception e2) {
            e2.printStackTrace();
            numValueOf = null;
        }
        if (numValueOf != null) {
            u().a(numValueOf.intValue());
        }
    }

    private final void c(String str) {
        a(str, new h());
    }

    protected final void a(Runnable runnable) {
        Intrinsics.checkParameterIsNotNull(runnable, "runnable");
        synchronized (this) {
            if (this.g == null) {
                this.g = new ActionQueue();
            }
            ActionQueue actionQueue = this.g;
            if (actionQueue == null) {
                Intrinsics.throwNpe();
            }
            actionQueue.a(runnable);
            Unit unit = Unit.INSTANCE;
        }
    }

    protected final void a(Function1<? super Runnable, Unit> action) {
        Intrinsics.checkParameterIsNotNull(action, "action");
        synchronized (this) {
            ActionQueue actionQueue = this.g;
            if (actionQueue != null) {
                actionQueue.a(new b(this, action));
            }
            this.g = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.finogeeks.lib.applet.service.j2v8.IJ2V8Engine
    public void a(String script, String str, ValueCallback<String> valueCallback) {
        Intrinsics.checkParameterIsNotNull(script, "script");
        if (StringsKt.isBlank(script)) {
            return;
        }
        V8 v8 = this.f;
        if (v8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8");
        }
        com.finogeeks.lib.applet.service.j2v8.c.a(v8, new c(script, str, valueCallback));
    }

    public void a(int i2) {
        if (this.k == null) {
            V8 v8 = this.f;
            if (v8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8");
            }
            this.k = new V8ArrayBuffer(v8, i2);
            V8 v9 = this.f;
            if (v9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8");
            }
            v9.add("arraybuffer", this.k);
        }
    }

    public void a(String target, byte[] buffer, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(target, "target");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        V8ArrayBuffer v8ArrayBuffer = this.k;
        if (v8ArrayBuffer != null) {
            v8ArrayBuffer.rewind();
        }
        V8ArrayBuffer v8ArrayBuffer2 = this.k;
        if (v8ArrayBuffer2 != null) {
            v8ArrayBuffer2.put(buffer);
        }
        if (this.k != null) {
            String str = "window.bigData({ target: '" + target + "', data: { buffer: {buffer:arraybuffer}, width: " + i2 + ", height: " + i3 + " }})";
            try {
                V8 v8 = this.f;
                if (v8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("v8");
                }
                v8.executeScript(str);
            } catch (Throwable th) {
                FLog.e("J2V8Engine", "injectBigDataBuffer failed", th);
            }
        }
    }

    public void a(String target, List<? extends Triple<String, ? extends Object, String>> tripleList, String id) {
        String str;
        Intrinsics.checkParameterIsNotNull(target, "target");
        Intrinsics.checkParameterIsNotNull(tripleList, "tripleList");
        Intrinsics.checkParameterIsNotNull(id, "id");
        V8 v8 = this.f;
        if (v8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8");
        }
        V8Object v8Object = new V8Object(v8);
        String strSubstring = "";
        for (Iterator<? extends Triple<String, ? extends Object, String>> it = tripleList.iterator(); it.hasNext(); it = it) {
            Triple<String, ? extends Object, String> next = it.next();
            String strComponent1 = next.component1();
            Object objComponent2 = next.component2();
            String strComponent3 = next.component3();
            StringBuilder sb = new StringBuilder();
            sb.append(strSubstring);
            if (!(!Intrinsics.areEqual(strComponent3, "binary"))) {
                V8 v9 = this.f;
                if (v9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("v8");
                }
                if (objComponent2 != null) {
                    byte[] bArr = (byte[]) objComponent2;
                    V8ArrayBuffer v8ArrayBuffer = new V8ArrayBuffer(v9, bArr.length);
                    v8ArrayBuffer.put(bArr);
                    v8Object.add(strComponent1, v8ArrayBuffer);
                    str = "{data:readZipData['" + strComponent1 + "'], fileName:'" + strComponent1 + "', encode:'" + strComponent3 + "'},";
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.ByteArray");
                }
            } else if (objComponent2 != null) {
                v8Object.add(strComponent1, (String) objComponent2);
                str = "{data:readZipData['" + strComponent1 + "'], fileName:'" + strComponent1 + "', encode:'" + strComponent3 + "'},";
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            sb.append(str);
            strSubstring = sb.toString();
        }
        if (!TextUtils.isEmpty(strSubstring)) {
            int length = strSubstring.length() - 1;
            if (strSubstring == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = strSubstring.substring(0, length);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        V8 v10 = this.f;
        if (v10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8");
        }
        v10.add("readZipData", v8Object);
        String str2 = "window.bigData({ target: '" + target + "', id:'" + id + "' ,data: [" + strSubstring + "]})";
        try {
            V8 v11 = this.f;
            if (v11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8");
            }
            v11.executeScript(str2);
        } catch (Throwable th) {
            FLog.e("J2V8Engine", "injectArrayBufferTriple failed", th);
        }
    }

    public void a(String target, Map<String, Object> map, String encoding, String id) {
        String str;
        Intrinsics.checkParameterIsNotNull(target, "target");
        Intrinsics.checkParameterIsNotNull(map, "map");
        Intrinsics.checkParameterIsNotNull(encoding, "encoding");
        Intrinsics.checkParameterIsNotNull(id, "id");
        V8 v8 = this.f;
        if (v8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8");
        }
        V8Object v8Object = new V8Object(v8);
        String strSubstring = "";
        for (Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator(); it.hasNext(); it = it) {
            Map.Entry<String, Object> next = it.next();
            String key = next.getKey();
            Object value = next.getValue();
            StringBuilder sb = new StringBuilder();
            sb.append(strSubstring);
            if (!(!Intrinsics.areEqual(encoding, "binary"))) {
                V8 v9 = this.f;
                if (v9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("v8");
                }
                if (value != null) {
                    byte[] bArr = (byte[]) value;
                    V8ArrayBuffer v8ArrayBuffer = new V8ArrayBuffer(v9, bArr.length);
                    v8ArrayBuffer.put(bArr);
                    v8Object.add(key, v8ArrayBuffer);
                    str = "{data:readZipData['" + key + "'], fileName:'" + key + "', encode:'" + encoding + "'},";
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.ByteArray");
                }
            } else if (value != null) {
                v8Object.add(key, (String) value);
                str = "{data:readZipData['" + key + "'], fileName:'" + key + "', encode:'" + encoding + "'},";
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            sb.append(str);
            strSubstring = sb.toString();
        }
        if (!TextUtils.isEmpty(strSubstring)) {
            int length = strSubstring.length() - 1;
            if (strSubstring == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = strSubstring.substring(0, length);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        V8 v10 = this.f;
        if (v10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("v8");
        }
        v10.add("readZipData", v8Object);
        String str2 = "window.bigData({ target: '" + target + "', id:'" + id + "' ,data: [" + strSubstring + "]})";
        try {
            V8 v11 = this.f;
            if (v11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8");
            }
            v11.executeScript(str2);
        } catch (Throwable th) {
            FLog.e("J2V8Engine", "injectArrayBufferMap failed", th);
        }
    }

    @Override // com.finogeeks.lib.applet.service.IJSEngine
    public void a() {
        IFinAppletLoader.a.a(getB().u(), "load_service_start", null, 0L, false, null, 22, null);
        byte[] bArrA = d1.a(d(), i(), "script/service.js");
        if (bArrA != null) {
            IJSExecutor.a.a(this, new String(bArrA, Charsets.UTF_8), null, 2, null);
        } else {
            File serviceJsFile = c1.i(d(), i().getFinStoreConfig().getStoreName(), i().getFrameworkVersion());
            if (!serviceJsFile.exists()) {
                return;
            }
            Intrinsics.checkExpressionValueIsNotNull(serviceJsFile, "serviceJsFile");
            IJSExecutor.a.a(this, FilesKt.readText$default(serviceJsFile, null, 1, null), null, 2, null);
        }
        if (FinAppProcessClient.INSTANCE.getAppletCustomJSInjectionHandler() != null) {
            AppletCustomJSInjectionHandler appletCustomJSInjectionHandler = FinAppProcessClient.INSTANCE.getAppletCustomJSInjectionHandler();
            if (appletCustomJSInjectionHandler == null) {
                Intrinsics.throwNpe();
            }
            List<String> jSContentList = appletCustomJSInjectionHandler.getJSContentList(d(), i());
            if (jSContentList != null && !jSContentList.isEmpty()) {
                Iterator<String> it = jSContentList.iterator();
                while (it.hasNext()) {
                    IJSExecutor.a.a(this, it.next(), null, 2, null);
                }
            }
        }
        if (i().isGame()) {
            return;
        }
        o();
    }

    @Override // com.finogeeks.lib.applet.service.IJSEngine
    public void a(List<Package> packages, ValueCallback<String> valueCallback) {
        Intrinsics.checkParameterIsNotNull(packages, "packages");
        Intrinsics.checkParameterIsNotNull(valueCallback, "valueCallback");
        PackageManager packageManagerM = m();
        File fileC = packageManagerM.c();
        if (com.finogeeks.lib.applet.m.a.a.a(f().getAppId())) {
            for (Map.Entry<String, List<String>> entry : b(packages).entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                packageManagerM.b(value);
                long jB = com.finogeeks.lib.applet.m.a.a.b(fileC.getAbsolutePath() + File.separator + key + c1.a);
                for (String str : value) {
                    byte[] bArrC = com.finogeeks.lib.applet.m.a.a.c(jB, str);
                    if (bArrC != null) {
                        String str2 = "http://app/" + str;
                        p().put(str2, str);
                        IJ2V8Engine.a.a(this, new String(bArrC, Charsets.UTF_8), str2, null, 4, null);
                    }
                }
            }
        } else {
            Iterator<T> it = a(packages).iterator();
            while (it.hasNext()) {
                File file = new File(fileC, (String) it.next());
                if (file.exists()) {
                    String str3 = "http://app/" + file.getName();
                    HashMap<String, String> mapP = p();
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath, "packageJsFile.absolutePath");
                    mapP.put(str3, absolutePath);
                    IJ2V8Engine.a.a(this, FilesKt.readText$default(file, null, 1, null), str3, null, 4, null);
                }
            }
        }
        valueCallback.onReceiveValue(null);
    }

    @Override // com.finogeeks.lib.applet.service.IJSEngine
    public String a(String path) {
        Intrinsics.checkParameterIsNotNull(path, "path");
        String miniAppSourcePathWithoutSeparator = f().getMiniAppSourcePathWithoutSeparator(d());
        if (com.finogeeks.lib.applet.m.a.a.a(f().getAppId())) {
            byte[] bArrA = d1.a(getB(), path, miniAppSourcePathWithoutSeparator);
            if (bArrA == null) {
                return null;
            }
            V8 v8 = this.f;
            if (v8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8");
            }
            com.finogeeks.lib.applet.service.j2v8.c.a(v8, new e(bArrA));
        } else {
            File file = new File(miniAppSourcePathWithoutSeparator, path);
            if (!file.exists()) {
                return null;
            }
            V8 v9 = this.f;
            if (v9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("v8");
            }
            com.finogeeks.lib.applet.service.j2v8.c.a(v9, new f(file));
        }
        return null;
    }

    private final void a(String str, Function4<? super Integer, ? super Integer, ? super Long, ? super Long, Unit> function4) {
        JSONObject jSONObject;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e2) {
            e2.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject == null || !jSONObject.has("timeoutID")) {
            return;
        }
        function4.invoke(Integer.valueOf(jSONObject.optInt("timeoutID")), Integer.valueOf(jSONObject.optInt("callbackId")), Long.valueOf(jSONObject.optLong("delay")), Long.valueOf(jSONObject.optLong("timer")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, com.finogeeks.lib.applet.service.j2v8.timer.b bVar) {
        IJSBridgeEventSender.a.b(getD(), str, new JSONObject().put("timeoutID", bVar.c()).put("callbackId", bVar.a()).toString(), null, null, 12, null);
    }
}
