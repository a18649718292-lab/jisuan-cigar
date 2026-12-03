package com.finogeeks.lib.applet.api.account_info;

import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SyncApi;
import com.finogeeks.lib.applet.main.host.Host;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.account_info.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AccountInfoModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\"\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/api/account_info/AccountInfoModule;", "Lcom/finogeeks/lib/applet/api/SyncApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "miniProgramJson", "", "getAccountInfo", "(Lorg/json/JSONObject;)V", "getAccountInfoSync", "(Ljava/lang/String;)Ljava/lang/String;", "getOfflineAccountInfo", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class AccountInfoModule extends SyncApi {
    private final Host a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.account_info.a$a */
    /* JADX INFO: compiled from: AccountInfoModule.kt */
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
    public AccountInfoModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host;
    }

    private final String a(String str) throws JSONException {
        JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(str);
        JSONObject jSONObject = new JSONObject();
        jSONObjectApiOk.put("data", jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("miniProgram", jSONObject2);
        a(jSONObject2);
        String string = jSONObjectApiOk.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultJson.toString()");
        return string;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"getAccountInfoSync"};
    }

    @Override // com.finogeeks.lib.applet.api.SyncApi
    public String invoke(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        if (event.hashCode() == 495464320 && event.equals("getAccountInfoSync")) {
            return a(event);
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    private final void a(JSONObject jSONObject) throws JSONException {
        jSONObject.put("appId", this.a.getAppId());
        String appType = this.a.getC().getAppType();
        if (appType != null) {
            switch (appType) {
                case "remoteDebug":
                    jSONObject.put("envVersion", "develop");
                    break;
                case "review":
                    jSONObject.put("envVersion", "review");
                    break;
                case "development":
                    jSONObject.put("envVersion", "develop");
                    break;
                case "trial":
                    jSONObject.put("envVersion", "trial");
                    break;
                case "release":
                    jSONObject.put("envVersion", "release");
                    break;
                case "temporary":
                    jSONObject.put("envVersion", "develop");
                    break;
                default:
                    jSONObject.put("envVersion", "");
                    break;
            }
        } else {
            jSONObject.put("envVersion", "");
        }
        jSONObject.put("version", this.a.getC().getAppVersion());
    }
}
