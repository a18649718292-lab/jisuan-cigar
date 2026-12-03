package com.finogeeks.lib.applet.interfaces.inner;

import android.content.Intent;
import com.finogeeks.lib.applet.interfaces.IApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.interfaces.a.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: IApiInner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b`\u0018\u00002\u00020\u0001:\u0001!J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0016¢\u0006\u0002\u0010\nJ'\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0097\u0002J \u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016J,\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010\u001c\u001a\u00020\fH\u0016J\u0012\u0010\u001d\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001f\u001a\u00020\fH\u0016J\b\u0010 \u001a\u00020\fH\u0016R\u001e\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/interfaces/inner/IApiInner;", "Lcom/finogeeks/lib/applet/interfaces/IApi;", "supportedActions", "", "", "Lcom/finogeeks/lib/applet/interfaces/inner/IAction;", "getSupportedActions", "()Ljava/util/Map;", "apis", "", "()[Ljava/lang/String;", "invoke", "", "event", "param", "Lorg/json/JSONObject;", "callback", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "invokeAsync", "params", "invokeSync", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onCreate", "onDestroy", "onNewIntent", "intent", "onPause", "onResume", "UnsupportedApiException", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IApiInner extends IApi {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.interfaces.a.e$b */
    /* JADX INFO: compiled from: IApiInner.kt */
    public static final class b extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String apiName) {
            super("The api(" + apiName + ") not supported");
            Intrinsics.checkParameterIsNotNull(apiName, "apiName");
        }
    }

    String a(String str, String str2);

    Map<String, d> a();

    void a(String str, String str2, ICallback iCallback);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.interfaces.a.e$a */
    /* JADX INFO: compiled from: IApiInner.kt */
    public static final class a {
        public static void a(IApiInner iApiInner, int i, int i2, Intent intent, ICallback iCallback) {
        }

        public static void a(IApiInner iApiInner, Intent intent) {
        }

        public static String[] a(IApiInner iApiInner) {
            Object[] array = iApiInner.a().keySet().toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }

        public static void b(IApiInner iApiInner) {
        }

        public static void c(IApiInner iApiInner) {
        }

        public static void d(IApiInner iApiInner) {
        }

        public static void e(IApiInner iApiInner) {
        }

        public static void a(IApiInner iApiInner, String event, String params, ICallback callback) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            Intrinsics.checkParameterIsNotNull(params, "params");
            Intrinsics.checkParameterIsNotNull(callback, "callback");
            d dVar = iApiInner.a().get(event);
            if (dVar != null) {
                dVar.a(event, params, callback);
                return;
            }
            throw new b(event);
        }

        public static String a(IApiInner iApiInner, String event, String params) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            Intrinsics.checkParameterIsNotNull(params, "params");
            d dVar = iApiInner.a().get(event);
            if (dVar != null) {
                return dVar.a(event, params);
            }
            return null;
        }

        @Deprecated(message = "Do not use this, use IApiInner.invokeAsync(String, String, ICallback)", replaceWith = @ReplaceWith(expression = "com.finogeeks.lib.applet.interfaces.inner.IApiInner.invokeAsync", imports = {}))
        public static void a(IApiInner iApiInner, String str, JSONObject jSONObject, ICallback iCallback) {
            throw new UnsupportedOperationException("Do not use this, use IApiInner.invokeAsync(String, String, ICallback)");
        }
    }
}
