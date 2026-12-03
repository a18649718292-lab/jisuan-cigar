package com.finogeeks.lib.applet.service.j2v8;

import android.webkit.ValueCallback;
import com.finogeeks.lib.applet.service.IJSEngine;
import com.huawei.hms.network.embedded.w9;
import kotlin.Metadata;

/* JADX INFO: compiled from: IJ2V8Engine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH&J.\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0012\b\u0002\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u0011H&J4\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH&J8\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\f2\u001e\u0010\u001a\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f0\u001c0\u001b2\u0006\u0010\u0018\u001a\u00020\fH&J \u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H'J(\u0010\"\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\bH&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010&\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(H&J\b\u0010)\u001a\u00020\u0003H'J\b\u0010*\u001a\u00020\u0003H&J\b\u0010+\u001a\u00020\u0003H&¨\u0006,"}, d2 = {"Lcom/finogeeks/lib/applet/service/j2v8/IJ2V8Engine;", "Lcom/finogeeks/lib/applet/service/IJSEngine;", "cancelTask", "", "task", "Ljava/lang/Runnable;", "createAudioDataBuffer", "size", "", "createBigDataBuffer", "createZipDataBuffer", "key", "", "executeJavaScript", "script", "uri", "valueCallback", "Landroid/webkit/ValueCallback;", "injectArrayBufferMap", "target", "map", "", "", w9.n, "id", "injectArrayBufferTriple", "tripleList", "", "Lkotlin/Triple;", "injectAudioDataBuffer", "buffer", "", "isLastFrame", "", "injectBigDataBuffer", "width", "height", "postTask", "postTaskDelayed", "delay", "", "releaseAudioDataBuffer", "releaseBigDataBuffer", "releaseZipDataBuffer", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IJ2V8Engine extends IJSEngine {

    /* JADX INFO: compiled from: IJ2V8Engine.kt */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(IJ2V8Engine iJ2V8Engine, String str, String str2, ValueCallback valueCallback, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeJavaScript");
            }
            if ((i & 4) != 0) {
                valueCallback = null;
            }
            iJ2V8Engine.a(str, str2, (ValueCallback<String>) valueCallback);
        }
    }

    void a(String str, String str2, ValueCallback<String> valueCallback);

    void createAudioDataBuffer(int size);

    void injectAudioDataBuffer(String target, byte[] buffer, boolean isLastFrame);

    void releaseAudioDataBuffer();
}
