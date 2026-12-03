package com.finogeeks.mop.plugins.apis.media;

import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.StatFs;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.service.IJSEngine;
import com.finogeeks.lib.applet.service.j2v8.J2V8Engine;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.mop.plugins.apis.media.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AudioFrameManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u00017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u000fJ'\u0010\u0018\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u000fJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u000fJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101R\u0016\u00106\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00101¨\u00068"}, d2 = {"Lcom/finogeeks/mop/plugins/apis/media/AudioFrameManager;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "", "invokeByJSSDK", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Z)V", "Ljava/nio/ByteBuffer;", "byteBuffer", "", "byteBufferToByteArray", "(Ljava/nio/ByteBuffer;)[B", "", "clearResources", "()V", "data", "isLastFrame", "handleAudioDataForJ2V8", "([BZ)V", "init", TypedValues.AttributesType.S_FRAME, "", "frameSize", "pushData", "([BJZ)V", "Ljava/lang/Thread;", "startIOThread", "()Ljava/lang/Thread;", "stop", "stopWithDelay", "Lorg/json/JSONObject;", "jsonObject", "subscribeHandler", "(Lorg/json/JSONObject;)V", "audioBuffer", "Ljava/nio/ByteBuffer;", "availableBytes", "J", "Ljava/io/File;", "cacheFile", "Ljava/io/File;", "Ljava/io/FileOutputStream;", "fos", "Ljava/io/FileOutputStream;", "Ljava/util/concurrent/LinkedBlockingQueue;", "frameByteQueue", "Ljava/util/concurrent/LinkedBlockingQueue;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Z", "Landroid/os/Handler;", "ioHandler", "Landroid/os/Handler;", "isInit", "isUsingJ2V8", "Companion", "plugins_release"}, k = 1, mv = {1, 4, 0})
public final class AudioFrameManager {
    private boolean a;
    private Handler b;
    private File c;
    private long d;
    private FileOutputStream e;
    private boolean f;
    private ByteBuffer g;
    private final LinkedBlockingQueue<byte[]> h;
    private final Host i;
    private final boolean j;

    /* JADX INFO: renamed from: com.finogeeks.mop.plugins.apis.media.a$a */
    /* JADX INFO: compiled from: AudioFrameManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.mop.plugins.apis.media.a$b */
    /* JADX INFO: compiled from: AudioFrameManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: com.finogeeks.mop.plugins.apis.media.a$b$a */
        /* JADX INFO: compiled from: AudioFrameManager.kt */
        public static final class a extends Handler {
            final /* synthetic */ Ref.LongRef b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Ref.LongRef longRef, Looper looper, Looper looper2) {
                super(looper2);
                this.b = longRef;
            }

            @Override // android.os.Handler
            public void handleMessage(Message msg) throws JSONException, IOException {
                ByteBuffer byteBuffer;
                Intrinsics.checkParameterIsNotNull(msg, "msg");
                if (msg.arg1 == -1) {
                    FileOutputStream fileOutputStream = AudioFrameManager.this.e;
                    if (fileOutputStream != null) {
                        AudioFrameManager.this.e = null;
                        fileOutputStream.close();
                    }
                    Handler handler = AudioFrameManager.this.b;
                    if (handler != null) {
                        AudioFrameManager.this.b = null;
                        handler.getLooper().quit();
                        return;
                    }
                    return;
                }
                Object obj = msg.obj;
                byte[] bArr = (byte[]) (obj instanceof byte[] ? obj : null);
                if (bArr != null) {
                    long j = msg.getData().getLong("frameSize");
                    boolean z = msg.getData().getBoolean("isLastFrame");
                    if (AudioFrameManager.this.g == null || (byteBuffer = AudioFrameManager.this.g) == null || byteBuffer.limit() != ((int) j)) {
                        AudioFrameManager.this.g = ByteBuffer.allocate((int) j);
                    }
                    if (!AudioFrameManager.this.f) {
                        File file = AudioFrameManager.this.c;
                        if ((file != null ? file.length() : 0L) >= AudioFrameManager.this.d / ((long) 2)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("errMsg", "onFrameRecorded:fail frame cache is up to limit");
                            AudioFrameManager.this.a(jSONObject);
                            return;
                        }
                        FileOutputStream fileOutputStream2 = AudioFrameManager.this.e;
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.write(bArr);
                        }
                        FileOutputStream fileOutputStream3 = AudioFrameManager.this.e;
                        if (fileOutputStream3 != null) {
                            fileOutputStream3.flush();
                        }
                        File file2 = AudioFrameManager.this.c;
                        if (file2 == null) {
                            return;
                        }
                        long length = file2.length() - this.b.element;
                        if (length < j && !z) {
                            return;
                        }
                        if (!z) {
                            length = j;
                        }
                        String strCreateTempUrl = FinFileResourceUtil.createTempUrl(file2, TuplesKt.to(TypedValues.CycleType.S_WAVE_OFFSET, String.valueOf(this.b.element)), TuplesKt.to("frameSize", String.valueOf(length)), TuplesKt.to("event", "onFrameRecorded"));
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(ImagesContract.URL, strCreateTempUrl);
                        jSONObject3.put("isLastFrame", z);
                        jSONObject2.put("data", jSONObject3);
                        jSONObject2.put("method", "onFrameRecorded");
                        AudioFrameManager.this.a(jSONObject2);
                        this.b.element += j;
                    } else if (z) {
                        AudioFrameManager.this.a(bArr, true);
                    } else {
                        ByteBuffer byteBuffer2 = AudioFrameManager.this.g;
                        if (byteBuffer2 == null) {
                            Intrinsics.throwNpe();
                        }
                        if (byteBuffer2.remaining() >= bArr.length) {
                            ByteBuffer byteBuffer3 = AudioFrameManager.this.g;
                            if (byteBuffer3 == null) {
                                Intrinsics.throwNpe();
                            }
                            byteBuffer3.put(bArr);
                        } else {
                            ByteBuffer byteBuffer4 = AudioFrameManager.this.g;
                            if (byteBuffer4 == null) {
                                Intrinsics.throwNpe();
                            }
                            int iRemaining = byteBuffer4.remaining();
                            ByteBuffer byteBuffer5 = AudioFrameManager.this.g;
                            if (byteBuffer5 == null) {
                                Intrinsics.throwNpe();
                            }
                            byteBuffer5.put(bArr, 0, iRemaining);
                            AudioFrameManager audioFrameManager = AudioFrameManager.this;
                            ByteBuffer byteBuffer6 = audioFrameManager.g;
                            if (byteBuffer6 == null) {
                                Intrinsics.throwNpe();
                            }
                            AudioFrameManager.this.a(audioFrameManager.a(byteBuffer6), false);
                            ByteBuffer byteBuffer7 = AudioFrameManager.this.g;
                            if (byteBuffer7 == null) {
                                Intrinsics.throwNpe();
                            }
                            byteBuffer7.rewind();
                            ByteBuffer byteBuffer8 = AudioFrameManager.this.g;
                            if (byteBuffer8 == null) {
                                Intrinsics.throwNpe();
                            }
                            byteBuffer8.put(bArr, iRemaining, bArr.length - iRemaining);
                        }
                    }
                    if (z) {
                        AudioFrameManager.this.e();
                    }
                }
            }
        }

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
            Looper.prepare();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                Intrinsics.checkExpressionValueIsNotNull(looperMyLooper, "Looper.myLooper() ?: return@thread");
                Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = 0L;
                AudioFrameManager.this.b = new a(longRef, looperMyLooper, looperMyLooper);
                Looper.loop();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.mop.plugins.apis.media.a$c */
    /* JADX INFO: compiled from: AudioFrameManager.kt */
    static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            File file = AudioFrameManager.this.c;
            if (file != null) {
                file.delete();
            }
            AudioFrameManager.this.c();
        }
    }

    static {
        new a(null);
    }

    public AudioFrameManager(Host host, boolean z) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.i = host;
        this.j = z;
        this.h = new LinkedBlockingQueue<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        this.h.clear();
        this.g = null;
        this.e = null;
        this.c = null;
        this.b = null;
    }

    private final Thread d() {
        return ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : false, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : null, (21 & 16) != 0 ? -1 : 0, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        Handler handler = this.b;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.arg1 = -1;
            messageObtainMessage.sendToTarget();
        }
        this.a = false;
        new Handler(Looper.getMainLooper()).postDelayed(new c(), 1000L);
    }

    public final void b() {
        Handler handler = this.b;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.arg1 = -1;
            messageObtainMessage.sendToTarget();
        }
        this.a = false;
        File file = this.c;
        if (file != null) {
            file.delete();
        }
        c();
    }

    public final void a() {
        if (this.a) {
            return;
        }
        boolean z = this.i.getJSEngine() instanceof J2V8Engine;
        this.f = z;
        if (!z) {
            File tempFinFile = FinFileResourceUtil.getTempFinFile(this.i.getL(), this.i.getAppConfig(), System.currentTimeMillis() + "_audioframe.tmp");
            if (tempFinFile.exists()) {
                tempFinFile.delete();
            }
            this.e = new FileOutputStream(tempFinFile, true);
            this.c = tempFinFile;
            File dataDirectory = Environment.getDataDirectory();
            Intrinsics.checkExpressionValueIsNotNull(dataDirectory, "dataDirectory");
            this.d = new StatFs(dataDirectory.getAbsolutePath()).getAvailableBytes();
        }
        this.h.clear();
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] a(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byte[] bArr = new byte[iLimit];
        for (int i = 0; i < iLimit; i++) {
            bArr[i] = byteBuffer.get(i);
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(byte[] bArr, boolean z) {
        IJSEngine jSEngine = this.i.getJSEngine();
        if (jSEngine != null) {
            J2V8Engine j2V8Engine = (J2V8Engine) jSEngine;
            j2V8Engine.createAudioDataBuffer(bArr.length);
            j2V8Engine.injectAudioDataBuffer("recorderManager", bArr, z);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.service.j2v8.J2V8Engine");
    }

    public final void a(byte[] bArr, long j, boolean z) {
        Handler handler = this.b;
        if (handler != null) {
            if (this.h.isEmpty() && bArr != null) {
                this.h.add(bArr);
                return;
            }
            if (bArr != null) {
                this.h.add(bArr);
            }
            Message msg = handler.obtainMessage();
            msg.obj = this.h.poll();
            Intrinsics.checkExpressionValueIsNotNull(msg, "msg");
            Bundle bundle = new Bundle();
            bundle.putLong("frameSize", j);
            bundle.putBoolean("isLastFrame", z);
            msg.setData(bundle);
            msg.sendToTarget();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(JSONObject jSONObject) {
        if (this.j) {
            HostBase.sendToWebJSBridge$default(this.i, "onRecorderManager", jSONObject.toString(), -1, null, 8, null);
        } else {
            HostBase.sendToServiceJSBridge$default(this.i, "onRecorderManager", jSONObject.toString(), null, null, 12, null);
        }
    }
}
