package com.finogeeks.lib.applet.page.n.input.embed;

import android.graphics.Canvas;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.Surface;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient;
import com.finogeeks.lib.applet.page.n.embed.EmbeddedManager;
import com.finogeeks.lib.applet.page.n.input.TextEditorEditText;
import com.finogeeks.lib.applet.page.n.input.c;
import com.tencent.smtt.export.external.embeddedwidget.interfaces.IEmbeddedWidget;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.n.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TextEditorEmbeddedClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\n\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0004\u001a\u00020\u0006H&J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001a\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010#\u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010$\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010%\u001a\u00020\u0018H\u0002R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006&"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/input/embed/TextEditorEmbeddedClient;", "Lcom/finogeeks/lib/applet/page/components/embed/CommonEmbeddedWidgetClient;", "pageCore", "Lcom/finogeeks/lib/applet/page/PageCore;", "params", "", "", "widget", "Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/util/Map;Lcom/tencent/smtt/export/external/embeddedwidget/interfaces/IEmbeddedWidget;)V", "editText", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText;", "getEditText", "()Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText;", "setEditText", "(Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText;)V", "surfaceCreatedTime", "", "textEditorManager", "Lcom/finogeeks/lib/applet/page/components/input/ITextEditorManager;", "getTextEditorManager", "()Lcom/finogeeks/lib/applet/page/components/input/ITextEditorManager;", "getViewId", "init", "", "insertEmbeddedWidget", "onDispatchTouchEvent", "", "event", "Landroid/view/MotionEvent;", "onDraw", "canvas", "Landroid/graphics/Canvas;", "surface", "Landroid/view/Surface;", "onSurfaceCreated", "onTouchEvent", "performDraw", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class TextEditorEmbeddedClient extends CommonEmbeddedWidgetClient {
    private TextEditorEditText k;
    private long l;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.n.c$a */
    /* JADX INFO: compiled from: TextEditorEmbeddedClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class a implements Runnable {
        final /* synthetic */ String c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.n.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextEditorEmbeddedClient.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J-\u0010\u0002\u001a\u00020\u00032#\u0010\u0004\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00030\u0005H\u0016¨\u0006\n¸\u0006\u0000"}, d2 = {"com/finogeeks/lib/applet/page/components/input/embed/TextEditorEmbeddedClient$init$1$1$1", "Lcom/finogeeks/lib/applet/page/components/input/TextEditorEditText$Callback;", "onDraw", "", "onLockCanvas", "Lkotlin/Function1;", "Landroid/graphics/Canvas;", "Lkotlin/ParameterName;", "name", "canvas", "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class C0107a implements TextEditorEditText.a {
            final /* synthetic */ TextEditorEditText a;
            final /* synthetic */ a b;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.n.c$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TextEditorEmbeddedClient.kt */
            static final class C0108a extends Lambda implements Function0<Unit> {
                final /* synthetic */ Function1 c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0108a(Function1 function1) {
                    super(0);
                    this.c = function1;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Canvas canvasJ = TextEditorEmbeddedClient.this.j();
                    this.c.invoke(canvasJ);
                    TextEditorEmbeddedClient.this.a(canvasJ);
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.n.c$a$a$b */
            /* JADX INFO: compiled from: TextEditorEmbeddedClient.kt */
            static final class b implements Runnable {
                final /* synthetic */ C0108a b;

                b(C0108a c0108a) {
                    this.b = c0108a;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.invoke2();
                }
            }

            C0107a(TextEditorEditText textEditorEditText, a aVar) {
                this.a = textEditorEditText;
                this.b = aVar;
            }

            @Override // com.finogeeks.lib.applet.page.n.input.TextEditorEditText.a
            public void a(Function1<? super Canvas, Unit> onLockCanvas) {
                Intrinsics.checkParameterIsNotNull(onLockCanvas, "onLockCanvas");
                if (TextEditorEmbeddedClient.this.l == -1) {
                    onLockCanvas.invoke(null);
                    return;
                }
                C0108a c0108a = new C0108a(onLockCanvas);
                long jCurrentTimeMillis = ((long) 500) - (System.currentTimeMillis() - TextEditorEmbeddedClient.this.l);
                if (jCurrentTimeMillis <= 0) {
                    c0108a.invoke2();
                    return;
                }
                Handler handler = this.a.getHandler();
                if (handler != null) {
                    handler.postDelayed(new b(c0108a), jCurrentTimeMillis);
                }
            }
        }

        a(String str) {
            this.c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextEditorEmbeddedClient textEditorEmbeddedClient = TextEditorEmbeddedClient.this;
            TextEditorEditText textEditorEditTextA = textEditorEmbeddedClient.a(this.c);
            if (textEditorEditTextA != null) {
                textEditorEditTextA.setCallback(new C0107a(textEditorEditTextA, this));
                PageCore.a(textEditorEditTextA.getPageCore(), EmbeddedManager.i.b(String.valueOf(textEditorEditTextA.getE())), new JSONObject().put("viewId", textEditorEditTextA.getE()).toString(), null, null, 12, null);
            } else {
                textEditorEditTextA = null;
            }
            textEditorEmbeddedClient.a(textEditorEditTextA);
            TextEditorEmbeddedClient.this.m();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextEditorEmbeddedClient(PageCore pageCore, Map<String, String> params, IEmbeddedWidget widget) {
        super(pageCore, params, widget);
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(widget, "widget");
        this.l = -1L;
        l();
    }

    private final void l() {
        k().getH().setEmbedded(true);
        String str = c().get("data");
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        getD().runOnUiThread(new a(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        TextEditorEditText textEditorEditText = this.k;
        if (textEditorEditText != null) {
            textEditorEditText.draw(null);
        }
    }

    public abstract TextEditorEditText a(String str);

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient
    public void a(Canvas canvas, Surface surface) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient
    public boolean a(MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        return false;
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public String d() {
        TextEditorEditText textEditorEditText = this.k;
        if (textEditorEditText != null) {
            return String.valueOf(textEditorEditText.getE());
        }
        return null;
    }

    public final c k() {
        return getB().getP();
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient, com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public void onSurfaceCreated(Surface surface) {
        super.onSurfaceCreated(surface);
        this.l = System.currentTimeMillis();
        m();
    }

    @Override // com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient, com.finogeeks.lib.applet.page.n.embed.AbsEmbeddedWidgetClient
    public boolean onTouchEvent(MotionEvent event) {
        TextEditorEditText textEditorEditText;
        if (event == null || (textEditorEditText = this.k) == null) {
            return false;
        }
        return textEditorEditText.a(b(event));
    }

    public final void a(TextEditorEditText textEditorEditText) {
        this.k = textEditorEditText;
    }
}
