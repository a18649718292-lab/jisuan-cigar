package com.finogeeks.lib.applet.h.frame;

import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.StatFs;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SafetyApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.finogeeks.lib.applet.service.IJSEngine;
import com.finogeeks.lib.applet.service.j2v8.J2V8AsyncEngine;
import com.finogeeks.lib.applet.service.j2v8.J2V8Engine;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.f1;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.network.embedded.q2;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.h.c.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CameraFrameManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001=B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u0011J\r\u0010\u001c\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u0011R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b/\u00101\"\u0004\b2\u00103R\u0016\u00104\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00100R\u0016\u00105\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00100R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R,\u0010;\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0:098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/finogeeks/lib/applet/media/frame/CameraFrameManager;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "", "event", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Ljava/lang/String;)V", "", "rawFrame", "", "width", "height", "", "handleCameraDataForJ2V8", "([BII)V", "init", "()V", "pushFrameToProcess", "Lorg/json/JSONObject;", "jsonObject", "sendCameraFrame", "(Lorg/json/JSONObject;)V", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "sendUrlFromQueue", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "startProcessThread", "stop", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "", "availableBytes", "J", "Ljava/io/File;", "cacheFile", "Ljava/io/File;", "currentDestHeight", "I", "currentDestWidth", "Ljava/lang/String;", "Ljava/io/FileOutputStream;", "fos", "Ljava/io/FileOutputStream;", "Lcom/finogeeks/lib/applet/main/host/Host;", "", "isInit", "Z", "()Z", "setInit", "(Z)V", "isUsingJ2V8", "isV8ArrayBufferInited", "Landroid/os/Handler;", "processHandler", "Landroid/os/Handler;", "Ljava/util/concurrent/LinkedBlockingDeque;", "Lkotlin/Triple;", "urlQueue", "Ljava/util/concurrent/LinkedBlockingDeque;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CameraFrameManager {
    private final FragmentActivity a;
    private boolean b;
    private Handler c;
    private File d;
    private long e;
    private int f;
    private int g;
    private boolean h;
    private volatile FileOutputStream i;
    private final LinkedBlockingDeque<Triple<String, Integer, Integer>> j;
    private final Host k;
    private final String l;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.c.a$a */
    /* JADX INFO: compiled from: CameraFrameManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.c.a$b */
    /* JADX INFO: compiled from: CameraFrameManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ ICallback c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.c.a$b$a */
        /* JADX INFO: compiled from: CameraFrameManager.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ICallback iCallback = b.this.c;
                if (iCallback == null || !(iCallback instanceof SafetyApi.b) || ((SafetyApi.b) iCallback).b()) {
                    return;
                }
                iCallback.onSuccess(CallbackHandlerKt.apiOk("cameraFrameListenerRemove"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ICallback iCallback) {
            super(0);
            this.c = iCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws JSONException, InterruptedException {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws JSONException, InterruptedException {
            for (int i = 0; i < 10; i++) {
                if (!(!CameraFrameManager.this.j.isEmpty())) {
                    Thread.sleep(200L);
                }
            }
            Triple triple = (Triple) CameraFrameManager.this.j.take();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ImagesContract.URL, triple.getFirst());
            jSONObject.put("width", ((Number) triple.getSecond()).intValue());
            jSONObject.put("height", ((Number) triple.getThird()).intValue());
            CameraFrameManager.this.a(jSONObject);
            CameraFrameManager.this.a.runOnUiThread(new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.c.a$c */
    /* JADX INFO: compiled from: CameraFrameManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.c.a$c$a */
        /* JADX INFO: compiled from: CameraFrameManager.kt */
        public static final class a extends Handler {
            a(Looper looper, Looper looper2) {
                super(looper2);
            }

            @Override // android.os.Handler
            public void handleMessage(Message msg) throws JSONException, InterruptedException, IOException {
                Intrinsics.checkParameterIsNotNull(msg, "msg");
                if (msg.arg1 == -1) {
                    if (CameraFrameManager.this.k.u().m().getC()) {
                        IJSEngine jSEngine = CameraFrameManager.this.k.getJSEngine();
                        if (jSEngine == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.service.j2v8.J2V8AsyncEngine");
                        }
                        ((J2V8AsyncEngine) jSEngine).s();
                    }
                    FileOutputStream fileOutputStream = CameraFrameManager.this.i;
                    if (fileOutputStream != null) {
                        CameraFrameManager.this.i = null;
                        fileOutputStream.close();
                    }
                    Handler handler = CameraFrameManager.this.c;
                    if (handler != null) {
                        CameraFrameManager.this.c = null;
                        handler.getLooper().quit();
                        return;
                    }
                    return;
                }
                Object obj = msg.obj;
                if (!(obj instanceof byte[])) {
                    obj = null;
                }
                byte[] bArr = (byte[]) obj;
                int i = msg.getData().getInt("deviceOrientation");
                int i2 = msg.getData().getInt("width");
                int i3 = msg.getData().getInt("height");
                if (CameraFrameManager.this.k.u().m().getC()) {
                    if (bArr != null) {
                        CameraFrameManager.this.b(bArr, i2, i3);
                        return;
                    }
                    return;
                }
                File file = CameraFrameManager.this.d;
                if ((file != null ? file.length() : 0L) >= CameraFrameManager.this.e / ((long) 2)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("errMsg", CameraFrameManager.this.l + ":fail frame cache is up to limit");
                    CameraFrameManager.this.a(jSONObject);
                    return;
                }
                if (bArr != null) {
                    FileOutputStream fileOutputStream2 = CameraFrameManager.this.i;
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.write(bArr);
                    }
                    FileOutputStream fileOutputStream3 = CameraFrameManager.this.i;
                    if (fileOutputStream3 != null) {
                        fileOutputStream3.flush();
                    }
                    File file2 = CameraFrameManager.this.d;
                    if (file2 != null) {
                        long length = file2.length() - ((long) bArr.length);
                        CameraFrameManager.this.j.put(new Triple(FinFileResourceUtil.createTempUrl(file2, TuplesKt.to("skip", String.valueOf(length)), TuplesKt.to("length", String.valueOf(bArr.length)), TuplesKt.to("deviceOrientation", String.valueOf(i)), TuplesKt.to("originWidth", String.valueOf(i2)), TuplesKt.to("originHeight", String.valueOf(i3)), TuplesKt.to("width", String.valueOf(i2)), TuplesKt.to("height", String.valueOf(i3)), TuplesKt.to("event", CameraFrameManager.this.l)), Integer.valueOf(i2), Integer.valueOf(i3)));
                        if (length == 0) {
                            CameraFrameManager.this.a((ICallback) null);
                        }
                    }
                }
            }
        }

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Looper.prepare();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                Intrinsics.checkExpressionValueIsNotNull(looperMyLooper, "Looper.myLooper() ?: return@thread");
                CameraFrameManager.this.c = new a(looperMyLooper, looperMyLooper);
                Looper.loop();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.h.c.a$d */
    /* JADX INFO: compiled from: CameraFrameManager.kt */
    static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            File file = CameraFrameManager.this.d;
            if (file != null) {
                file.delete();
            }
        }
    }

    static {
        new a(null);
    }

    public CameraFrameManager(Host host, String event) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(event, "event");
        this.k = host;
        this.l = event;
        this.a = host.getL();
        this.j = new LinkedBlockingDeque<>();
    }

    private final void d() {
        ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : false, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : null, (21 & 16) != 0 ? -1 : 0, new c());
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    public final void c() {
        Handler handler = this.c;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage();
            Intrinsics.checkExpressionValueIsNotNull(messageObtainMessage, "it.obtainMessage()");
            messageObtainMessage.arg1 = -1;
            messageObtainMessage.sendToTarget();
        }
        this.b = false;
        f1.a().postDelayed(new d(), 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(byte[] bArr, int i, int i2) {
        IJSEngine jSEngine = this.k.getJSEngine();
        if (jSEngine == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.service.j2v8.J2V8AsyncEngine");
        }
        J2V8AsyncEngine j2V8AsyncEngine = (J2V8AsyncEngine) jSEngine;
        if (bArr != null) {
            j2V8AsyncEngine.a(UserMessageType.CAMERA, bArr, i, i2);
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        boolean c2 = this.k.u().m().getC();
        this.h = c2;
        if (!c2) {
            File tempFinFile = FinFileResourceUtil.getTempFinFile(this.a, this.k.getAppConfig(), FinFileResourceUtil.TEMP_FILE_CAMERA_FIX);
            if (tempFinFile.exists()) {
                tempFinFile.delete();
            }
            this.i = new FileOutputStream(tempFinFile, true);
            this.d = tempFinFile;
            File dataDirectory = Environment.getDataDirectory();
            Intrinsics.checkExpressionValueIsNotNull(dataDirectory, "dataDirectory");
            this.e = new StatFs(dataDirectory.getAbsolutePath()).getAvailableBytes();
            this.j.clear();
        }
        d();
    }

    public final void a(byte[] rawFrame, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(rawFrame, "rawFrame");
        if (this.h) {
            IJSEngine jSEngine = this.k.getJSEngine();
            if (jSEngine != null) {
                J2V8Engine j2V8Engine = (J2V8Engine) jSEngine;
                if (i > this.f || i2 > this.g) {
                    j2V8Engine.a(i * i2 * 4);
                    this.f = i;
                    this.g = i2;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.service.j2v8.J2V8Engine");
            }
        }
        Handler handler = this.c;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage();
            Intrinsics.checkExpressionValueIsNotNull(messageObtainMessage, "it.obtainMessage()");
            messageObtainMessage.obj = rawFrame;
            Bundle bundle = new Bundle();
            bundle.putInt("width", i);
            bundle.putInt("height", i2);
            bundle.putInt("deviceOrientation", ContextKt.screenOrientation(this.a));
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
        }
    }

    public final void a(ICallback iCallback) {
        ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : false, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : null, (21 & 16) != 0 ? -1 : 0, new b(iCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(JSONObject jSONObject) {
        this.k.sendToServiceJSBridge("cameraFrameListener", jSONObject.toString(), 0, null);
    }
}
