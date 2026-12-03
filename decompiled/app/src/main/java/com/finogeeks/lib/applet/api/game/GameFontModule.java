package com.finogeeks.lib.applet.api.game;

import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.inner.d;
import com.finogeeks.lib.applet.interfaces.inner.f;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.utils.d1;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.game.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: GameFontModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002\u0006\t\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/finogeeks/lib/applet/api/game/GameFontModule;", "Lcom/finogeeks/lib/applet/api/game/GameInnerApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "com/finogeeks/lib/applet/api/game/GameFontModule$getTextLineHeight$1", "getTextLineHeight", "()Lcom/finogeeks/lib/applet/api/game/GameFontModule$getTextLineHeight$1;", "com/finogeeks/lib/applet/api/game/GameFontModule$loadFont$1", "loadFont", "()Lcom/finogeeks/lib/applet/api/game/GameFontModule$loadFont$1;", "Lcom/finogeeks/lib/applet/main/host/Host;", "", "", "Lcom/finogeeks/lib/applet/interfaces/inner/IAction;", "supportedActions", "Ljava/util/Map;", "getSupportedActions", "()Ljava/util/Map;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class GameFontModule extends GameInnerApi {
    private final Map<String, d> d;
    private final Host e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.game.b$a */
    /* JADX INFO: compiled from: GameFontModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.game.b$b */
    /* JADX INFO: compiled from: GameFontModule.kt */
    public static final class b extends f {
        private final Paint a = new Paint();

        b() {
        }

        @Override // com.finogeeks.lib.applet.interfaces.inner.a
        public String a(String event, JSONObject data) {
            int i;
            Intrinsics.checkParameterIsNotNull(event, "event");
            Intrinsics.checkParameterIsNotNull(data, "data");
            String strOptString = data.optString("fontStyle", "normal");
            String strOptString2 = data.optString("fontWeight", "normal");
            double dOptDouble = data.optDouble("fontSize", 16.0d);
            String strOptString3 = data.optString("fontFamily");
            String strOptString4 = data.optString("text");
            this.a.reset();
            boolean zAreEqual = Intrinsics.areEqual(strOptString, "italic");
            boolean zAreEqual2 = Intrinsics.areEqual(strOptString2, "bold");
            if (zAreEqual && zAreEqual2) {
                i = 3;
            } else if (zAreEqual) {
                i = 2;
            } else {
                i = zAreEqual2 ? 1 : 0;
            }
            this.a.setTypeface(Typeface.create(strOptString3, i));
            this.a.measureText(strOptString4);
            this.a.setTextSize((float) dOptDouble);
            String string = CallbackHandlerKt.apiOk(event).put("data", String.valueOf(this.a.getFontMetricsInt().bottom - this.a.getFontMetricsInt().top)).toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "apiOk(event).put(\n      …\n            ).toString()");
            return string;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.game.b$c */
    /* JADX INFO: compiled from: GameFontModule.kt */
    public static final class c extends f {
        c() {
        }

        @Override // com.finogeeks.lib.applet.interfaces.inner.a
        public String a(String event, JSONObject data) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            Intrinsics.checkParameterIsNotNull(data, "data");
            String strOptString = data.optString("path");
            if (strOptString == null) {
                return CallbackHandlerKt.apiFailString(event, "path not found");
            }
            File fontFile = GameFontModule.this.e.getAppConfig().getMiniAppSourcePendingFile(GameFontModule.this.getA(), strOptString);
            if (com.finogeeks.lib.applet.m.a.a.a(GameFontModule.this.e.getAppId())) {
                fontFile = d1.c(GameFontModule.this.e, strOptString);
            }
            if (!fontFile.exists()) {
                return CallbackHandlerKt.apiFailString(event, "Font file not exists");
            }
            GameManager gameManagerC = GameFontModule.this.c();
            Intrinsics.checkExpressionValueIsNotNull(fontFile, "fontFile");
            String string = CallbackHandlerKt.apiOk(event).put("data", gameManagerC.a(fontFile)).toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "apiOk(event).put(\"data\",…ontFamilyName).toString()");
            return string;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameFontModule(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        FragmentActivity l = host.getL();
        if (l == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.main.FinAppHomeActivity");
        }
        super((FinAppHomeActivity) l);
        this.e = host;
        this.d = MapsKt.mapOf(TuplesKt.to("loadFontSync", f()), TuplesKt.to("getTextLineHeight", e()));
    }

    private final b e() {
        return new b();
    }

    private final c f() {
        return new c();
    }

    @Override // com.finogeeks.lib.applet.interfaces.inner.IApiInner
    public Map<String, d> a() {
        return this.d;
    }
}
