package com.finogeeks.lib.applet.p009page.components.canvas;

import com.eclipsesource.v8.V8;
import kotlin.Metadata;

/* JADX INFO: compiled from: ICanvasContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0012J\b\u0010\n\u001a\u00020\u0001H&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/ICanvasContext;", "", "canvasType", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvasContext$Type;", "getCanvasType", "()Lcom/finogeeks/lib/applet/page/components/canvas/ICanvasContext$Type;", "iCanvas", "Lcom/finogeeks/lib/applet/page/components/canvas/ICanvas;", "getICanvas", "()Lcom/finogeeks/lib/applet/page/components/canvas/ICanvas;", "getContextAttributes", "initV8Runtime", "", "v8", "Lcom/eclipsesource/v8/V8;", "isContextLost", "", "isV8RuntimeInitialized", "Type", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface ICanvasContext {

    /* JADX INFO: compiled from: ICanvasContext.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public static final class DefaultImpls {
        public static boolean isV8RuntimeInitialized(ICanvasContext iCanvasContext) {
            return false;
        }
    }

    /* JADX INFO: compiled from: ICanvasContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/ICanvasContext$Type;", "", "name", "", "(Ljava/lang/String;ILjava/lang/String;)V", "TWO_D", "WEBGL", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public enum Type {
        TWO_D("2d"),
        WEBGL("webgl");

        Type(String str) {
        }
    }

    Type getCanvasType();

    Object getContextAttributes();

    ICanvas getICanvas();

    void initV8Runtime(V8 v8);

    boolean isContextLost();

    boolean isV8RuntimeInitialized();
}
