package com.finogeeks.lib.applet.page;

import com.finogeeks.lib.applet.api.device.l;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.webview.h;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.s;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PageJSBridge.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends com.finogeeks.lib.applet.jsbridge.a {
    private a b;
    private h c;
    private Host d;

    /* JADX INFO: compiled from: PageJSBridge.java */
    public interface a {
        void a(h hVar, String str, String str2, String str3);

        void b(h hVar, String str, String str2, String str3);
    }

    public k(h hVar) {
        this.c = hVar;
        this.d = hVar.b;
    }

    public void a(a aVar) {
        this.b = aVar;
    }

    @Override // com.finogeeks.lib.applet.jsbridge.a, com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void b(String str, String str2, String str3) {
        a aVar = this.b;
        if (aVar != null) {
            aVar.a(this.c, str, str2, str3);
        }
    }

    @Override // com.finogeeks.lib.applet.jsbridge.a, com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void c(String str, String str2) {
        this.c.executeJavaScript(String.format("javascript:FinChatJSBridge.invokeCallbackHandler(%s,%s)", str, str2), null);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.a, com.finogeeks.lib.applet.jsbridge.IJSBridge
    public void d(String str, String str2, String str3) {
        if ("custom_event_DOMContentLoaded".equals(str)) {
            this.c.setDomContentLoaded(true);
        } else if ("custom_event_viewReady".equals(str)) {
            this.c.setViewReady(true);
        }
        a aVar = this.b;
        if (aVar != null) {
            aVar.b(this.c, str, str2, str3);
        }
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridge
    /* JADX INFO: renamed from: getBridgeTag */
    public String getS() {
        return "PageJSBridge@" + this.c.getViewId();
    }

    @Override // com.finogeeks.lib.applet.jsbridge.a, com.finogeeks.lib.applet.jsbridge.IJSBridge
    public String a(String str, String str2) {
        str.hashCode();
        switch (str) {
            case "loadJsFiles":
                return d(str, str2);
            case "getSystemInfoSync":
            case "getSystemInfo":
                return c(str);
            default:
                return null;
        }
    }

    public JSONObject b(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errMsg", str + ":ok");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    private String c(String str) {
        byte b;
        long jNanoTime = System.nanoTime();
        try {
            JSONObject jSONObjectF = new l(this.d).f();
            int iHashCode = str.hashCode();
            if (iHashCode != -1641549650) {
                if (iHashCode == 344806259 && str.equals("getSystemInfo")) {
                    b = 0;
                } else {
                    b = -1;
                }
            } else if (str.equals("getSystemInfoSync")) {
                b = 1;
            } else {
                b = -1;
            }
            if (b != 0) {
                if (b != 1) {
                    return null;
                }
                JSONObject jSONObjectB = b(str);
                jSONObjectB.put("data", jSONObjectF);
                return jSONObjectB.toString();
            }
            jSONObjectF.put("errMsg", str + ":ok");
            return jSONObjectF.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if ("getSystemInfoSync".equals(str)) {
                FLog.d("PageJSBridge", "getSystemInfoSync cost time:" + a(jNanoTime) + "ms");
            }
        }
    }

    private String d(String str, String str2) {
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str2).optJSONArray("paths");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            String miniAppSourcePathWithoutSeparator = this.d.getAppConfig().getMiniAppSourcePathWithoutSeparator(this.c.getContext());
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                if (com.finogeeks.lib.applet.m.a.a.a(this.d.getAppId())) {
                    a(miniAppSourcePathWithoutSeparator, jSONArrayOptJSONArray.optString(i), jSONArray);
                } else {
                    jSONArray.put(s.e(new File(miniAppSourcePathWithoutSeparator, jSONArrayOptJSONArray.optString(i))));
                }
            }
            return b(str).put("scripts", jSONArray).toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void a(String str, String str2, JSONArray jSONArray) {
        byte[] bArrA = d1.a(this.d, str2, str);
        if (bArrA != null) {
            jSONArray.put(new String(bArrA));
            return;
        }
        FLog.e("PageJSBridge", "loadJsFile failed for file: " + str2);
    }

    private long a(long j) {
        return (System.nanoTime() - j) / 1000000;
    }
}
