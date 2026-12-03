package com.finogeeks.lib.applet.service;

import android.webkit.JavascriptInterface;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.components.canvas.CanvasManager;
import com.finogeeks.lib.applet.p009page.components.canvas.ICanvas;
import com.huawei.hms.network.embedded.q2;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeGlobal.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/finogeeks/lib/applet/service/NativeGlobal;", "", q2.b, "Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;", "(Lcom/finogeeks/lib/applet/main/FinAppHomeActivity;)V", "Canvas", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvas;", "canvasId", "", "createArrayBuffer", "Ljava/nio/Buffer;", "type", "data", "", "helloWorld", "", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class NativeGlobal {
    private static final String TAG = "NativeGlobal";
    private final FinAppHomeActivity activity;
    private static final HashMap<String, NativeGlobal> nativeGlobalCache = new HashMap<>();

    private NativeGlobal(FinAppHomeActivity finAppHomeActivity) {
        this.activity = finAppHomeActivity;
    }

    @JavascriptInterface
    public final ICanvas Canvas(String canvasId) {
        Intrinsics.checkParameterIsNotNull(canvasId, "canvasId");
        FLog.d$default(TAG, "Canvas create", null, 4, null);
        Object canvas = CanvasManager.INSTANCE.obtain(this.activity).getCanvas(canvasId);
        if (canvas != null) {
            return (ICanvas) canvas;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.page.components.canvas.ICanvas");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        r5 = r6.length;
        r0 = new int[r5];
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if (r1 >= r5) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        r0[r1] = (int) r6[r1];
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        r5 = java.nio.IntBuffer.wrap(r0);
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, "IntBuffer.wrap(IntArray(…oInt()\n                })");
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r5.equals("Int8Array") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (r5.equals("BigUint64Array") != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
    
        if (r5.equals("Uint8ClampedArray") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        if (r5.equals("Int16Array") != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0088, code lost:
    
        if (r5.equals("Uint8Array") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008a, code lost:
    
        r5 = r6.length;
        r0 = new byte[r5];
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008d, code lost:
    
        if (r1 >= r5) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
    
        r0[r1] = (byte) r6[r1];
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0098, code lost:
    
        r5 = java.nio.ByteBuffer.wrap(r0);
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, "ByteBuffer.wrap(ByteArra…Byte()\n                })");
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a8, code lost:
    
        if (r5.equals("Uint16Array") != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00aa, code lost:
    
        r5 = r6.length;
        r0 = new short[r5];
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ad, code lost:
    
        if (r1 >= r5) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00af, code lost:
    
        r0[r1] = (short) r6[r1];
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b8, code lost:
    
        r5 = java.nio.ShortBuffer.wrap(r0);
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, "ShortBuffer.wrap(ShortAr…hort()\n                })");
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00da, code lost:
    
        if (r5.equals("BigInt64Array") != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00dc, code lost:
    
        r5 = r6.length;
        r0 = new long[r5];
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00df, code lost:
    
        if (r1 >= r5) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e1, code lost:
    
        r0[r1] = (long) r6[r1];
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e9, code lost:
    
        r5 = java.nio.LongBuffer.wrap(r0);
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, "LongBuffer.wrap(LongArra…Long()\n                })");
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f2, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001a, code lost:
    
        if (r5.equals("Int32Array") != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r5.equals("Uint32Array") != false) goto L10;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.nio.Buffer createArrayBuffer(java.lang.String r5, double[] r6) {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.service.NativeGlobal.createArrayBuffer(java.lang.String, double[]):java.nio.Buffer");
    }

    @JavascriptInterface
    public final void helloWorld() {
        FLog.d$default(TAG, "helloWorld", null, 4, null);
    }

    public /* synthetic */ NativeGlobal(FinAppHomeActivity finAppHomeActivity, DefaultConstructorMarker defaultConstructorMarker) {
        this(finAppHomeActivity);
    }
}
