package com.finogeeks.lib.applet.p009page.components.canvas.webgl;

import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.wsjsq_rn_app.privacysupport.ProtocolInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: WebGLNative.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002 !B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0082 J\t\u0010\u0011\u001a\u00020\u0010H\u0082 J\u0011\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0082 J)\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0010H\u0082 J1\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0010H\u0082 J\u0011\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u0010H\u0082 J\u0019\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0010H\u0082 R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/webgl/WebGLNative;", "", "()V", "TAG", "", "extANGLEInstancedArrays", "Lcom/finogeeks/lib/applet/page/components/canvas/webgl/WebGLNative$ANGLEInstancedArrays;", "getExtANGLEInstancedArrays", "()Lcom/finogeeks/lib/applet/page/components/canvas/webgl/WebGLNative$ANGLEInstancedArrays;", "extOESVertexArrayObject", "Lcom/finogeeks/lib/applet/page/components/canvas/webgl/WebGLNative$OESVertexArrayObject;", "getExtOESVertexArrayObject", "()Lcom/finogeeks/lib/applet/page/components/canvas/webgl/WebGLNative$OESVertexArrayObject;", "bindVertexArrayOES", "", "va", "", "createVertexArrayOES", "deleteVertexArrayOES", "drawArraysInstancedANGLE", "mode", ProtocolInfo.TYPE_FIRST, "count", "primcount", "drawElementsInstancedANGLE", "type", TypedValues.CycleType.S_WAVE_OFFSET, "isVertexArrayOESv", "", "vertexAttribDivisorANGLE", "index", "divisor", "ANGLEInstancedArrays", "OESVertexArrayObject", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class WebGLNative {
    public static final WebGLNative INSTANCE = new WebGLNative();
    private static final String TAG = "WebGLNative";
    private static final ANGLEInstancedArrays extANGLEInstancedArrays;
    private static final OESVertexArrayObject extOESVertexArrayObject;

    /* JADX INFO: compiled from: WebGLNative.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&J0\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H&¨\u0006\u000f"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/webgl/WebGLNative$ANGLEInstancedArrays;", "", "drawArraysInstancedANGLE", "", "mode", "", ProtocolInfo.TYPE_FIRST, "count", "primcount", "drawElementsInstancedANGLE", "type", TypedValues.CycleType.S_WAVE_OFFSET, "vertexAttribDivisorANGLE", "index", "divisor", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface ANGLEInstancedArrays {
        void drawArraysInstancedANGLE(int mode, int first, int count, int primcount);

        void drawElementsInstancedANGLE(int mode, int count, int type, int offset, int primcount);

        void vertexAttribDivisorANGLE(int index, int divisor);
    }

    /* JADX INFO: compiled from: WebGLNative.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/webgl/WebGLNative$OESVertexArrayObject;", "", "bindVertexArrayOES", "", "va", "", "createVertexArrayOES", "deleteVertexArrayOES", "isVertexArrayOESv", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface OESVertexArrayObject {
        void bindVertexArrayOES(int va);

        int createVertexArrayOES();

        void deleteVertexArrayOES(int va);

        boolean isVertexArrayOESv(int va);
    }

    static {
        System.loadLibrary("webgl");
        extOESVertexArrayObject = new OESVertexArrayObject() { // from class: com.finogeeks.lib.applet.page.components.canvas.webgl.WebGLNative$extOESVertexArrayObject$1
            @Override // com.finogeeks.lib.applet.page.components.canvas.webgl.WebGLNative.OESVertexArrayObject
            public void bindVertexArrayOES(int va) {
                Log.d("WebGLNative", "bindVertexArrayOES");
                WebGLNative.INSTANCE.bindVertexArrayOES(va);
            }

            @Override // com.finogeeks.lib.applet.page.components.canvas.webgl.WebGLNative.OESVertexArrayObject
            public int createVertexArrayOES() {
                Log.d("WebGLNative", "createVertexArrayOES");
                return WebGLNative.INSTANCE.createVertexArrayOES();
            }

            @Override // com.finogeeks.lib.applet.page.components.canvas.webgl.WebGLNative.OESVertexArrayObject
            public void deleteVertexArrayOES(int va) {
                Log.d("WebGLNative", "deleteVertexArrayOES");
                WebGLNative.INSTANCE.deleteVertexArrayOES(va);
            }

            @Override // com.finogeeks.lib.applet.page.components.canvas.webgl.WebGLNative.OESVertexArrayObject
            public boolean isVertexArrayOESv(int va) {
                Log.d("WebGLNative", "isVertexArrayOESv");
                return WebGLNative.INSTANCE.isVertexArrayOESv(va);
            }
        };
        extANGLEInstancedArrays = new ANGLEInstancedArrays() { // from class: com.finogeeks.lib.applet.page.components.canvas.webgl.WebGLNative$extANGLEInstancedArrays$1
            @Override // com.finogeeks.lib.applet.page.components.canvas.webgl.WebGLNative.ANGLEInstancedArrays
            public void drawArraysInstancedANGLE(int mode, int first, int count, int primcount) {
                Log.d("WebGLNative", "drawArraysInstancedANGLE");
                WebGLNative.INSTANCE.drawArraysInstancedANGLE(mode, first, count, primcount);
            }

            @Override // com.finogeeks.lib.applet.page.components.canvas.webgl.WebGLNative.ANGLEInstancedArrays
            public void drawElementsInstancedANGLE(int mode, int count, int type, int offset, int primcount) {
                Log.d("WebGLNative", "drawElementsInstancedANGLE");
                WebGLNative.INSTANCE.drawElementsInstancedANGLE(mode, count, type, offset, primcount);
            }

            @Override // com.finogeeks.lib.applet.page.components.canvas.webgl.WebGLNative.ANGLEInstancedArrays
            public void vertexAttribDivisorANGLE(int index, int divisor) {
                Log.d("WebGLNative", "vertexAttribDivisorANGLE");
                WebGLNative.INSTANCE.vertexAttribDivisorANGLE(index, divisor);
            }
        };
    }

    private WebGLNative() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void bindVertexArrayOES(int va);

    /* JADX INFO: Access modifiers changed from: private */
    public final native int createVertexArrayOES();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void deleteVertexArrayOES(int va);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void drawArraysInstancedANGLE(int mode, int first, int count, int primcount);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void drawElementsInstancedANGLE(int mode, int count, int type, int offset, int primcount);

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean isVertexArrayOESv(int va);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void vertexAttribDivisorANGLE(int index, int divisor);

    public final ANGLEInstancedArrays getExtANGLEInstancedArrays() {
        return extANGLEInstancedArrays;
    }

    public final OESVertexArrayObject getExtOESVertexArrayObject() {
        return extOESVertexArrayObject;
    }
}
