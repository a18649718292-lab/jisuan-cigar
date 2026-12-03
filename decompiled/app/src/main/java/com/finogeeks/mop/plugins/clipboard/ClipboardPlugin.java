package com.finogeeks.mop.plugins.clipboard;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.finogeeks.lib.applet.api.AppletApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.widget.ToastView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ClipboardPlugin.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001e¨\u0006 "}, d2 = {"Lcom/finogeeks/mop/plugins/clipboard/ClipboardPlugin;", "Lcom/finogeeks/lib/applet/api/AppletApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "appId", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Landroid/content/ClipboardManager;", "cm", "getClipboardData", "(Landroid/content/ClipboardManager;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "data", "", "showToastSDK", "setClipboardData", "(Landroid/content/ClipboardManager;Ljava/lang/String;ZLcom/finogeeks/lib/applet/interfaces/ICallback;)V", "showToast", "()V", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "clipboard_release"}, k = 1, mv = {1, 4, 0})
public final class ClipboardPlugin extends AppletApi {
    private final Host a;

    /* JADX INFO: compiled from: ClipboardPlugin.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipboardPlugin(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host;
    }

    private final void a(ClipboardManager clipboardManager, String str, boolean z, ICallback iCallback) {
        clipboardManager.setPrimaryClip(ClipData.newPlainText(null, str));
        iCallback.onSuccess(null);
        if (z) {
            a();
        }
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"setClipboardData", "getClipboardData"};
    }

    @Override // com.finogeeks.lib.applet.api.AppletApi
    public void invoke(String appId, String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Object systemService = getContext().getSystemService("clipboard");
        if (!(systemService instanceof ClipboardManager)) {
            systemService = null;
        }
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        if (clipboardManager == null) {
            callback.onFail();
            return;
        }
        int iHashCode = event.hashCode();
        if (iHashCode == -886619478) {
            if (event.equals("getClipboardData")) {
                a(clipboardManager, callback);
            }
        } else if (iHashCode == 1576904990 && event.equals("setClipboardData")) {
            String strOptString = param.optString("data");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "param.optString(\"data\")");
            a(clipboardManager, strOptString, param.optBoolean("showToastSDK", false), callback);
        }
    }

    private final void a() {
        ToastView toastView = this.a.getToastView();
        if (toastView != null) {
            toastView.showToast(getContext().getString(R.string.fin_applet_clipboard_toast_copied), "success", null, 1500L, false);
        }
    }

    private final void a(ClipboardManager clipboardManager, ICallback iCallback) {
        Object objCoerceToText;
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            objCoerceToText = primaryClip.getItemAt(0).coerceToText(getContext());
            Intrinsics.checkExpressionValueIsNotNull(objCoerceToText, "clipData.getItemAt(0).coerceToText(context)");
        } else {
            objCoerceToText = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("data", objCoerceToText);
            iCallback.onSuccess(jSONObject);
        } catch (JSONException unused) {
            FLog.e$default("ClipboardPlugin", "getClipboardData assemble result exception!", null, 4, null);
            iCallback.onFail();
        }
    }
}
