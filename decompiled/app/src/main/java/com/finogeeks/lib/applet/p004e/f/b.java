package com.finogeeks.lib.applet.p004e.f;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.p004e.j.k;
import com.finogeeks.lib.applet.p004e.j.m.a;
import com.finogeeks.lib.applet.p004e.j.m.c;
import com.finogeeks.lib.applet.p004e.j.m.d;
import com.finogeeks.lib.applet.p004e.j.m.f;
import com.finogeeks.lib.applet.p004e.j.m.g;
import com.huawei.hms.network.embedded.g4;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import javax.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChromeDiscoveryHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements c {
    private final Context a;
    private final String b;

    @Nullable
    private d c;

    @Nullable
    private d d;

    public b(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    private void b(g gVar) throws JSONException {
        if (this.d == null) {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "app");
            jSONObject.put(ProtocolActivity.EXTRA_TITLE, c());
            jSONObject.put("id", "1");
            jSONObject.put("description", "");
            jSONObject.put("webSocketDebuggerUrl", "ws://" + this.b);
            jSONObject.put("devtoolsFrontendUrl", new Uri.Builder().scheme("http").authority("chrome-devtools-frontend.appspot.com").appendEncodedPath("serve_rev").appendEncodedPath("@9883bca270e5c0fdf116b98ce040ce741100a171").appendEncodedPath("devtools.html").appendQueryParameter("ws", this.b).build().toString());
            jSONArray.put(jSONObject);
            this.d = d.a(jSONArray.toString(), "application/json");
        }
        a(gVar, this.d);
    }

    private void c(g gVar) throws JSONException {
        if (this.c == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("WebKit-Version", "537.36 (@9883bca270e5c0fdf116b98ce040ce741100a171)");
            jSONObject.put("User-Agent", "Stetho");
            jSONObject.put("Protocol-Version", "1.1");
            jSONObject.put("Browser", b());
            jSONObject.put("Android-Package", this.a.getPackageName());
            this.c = d.a(jSONObject.toString(), "application/json");
        }
        a(gVar, this.c);
    }

    public void a(com.finogeeks.lib.applet.p004e.j.m.b bVar) {
        bVar.a(new a("/json"), this);
        bVar.a(new a("/json/version"), this);
        bVar.a(new a("/json/activate/1"), this);
    }

    @Override // com.finogeeks.lib.applet.p004e.j.m.c
    public boolean a(k kVar, f fVar, g gVar) {
        String path = fVar.d.getPath();
        try {
            if ("/json/version".equals(path)) {
                c(gVar);
            } else if ("/json".equals(path)) {
                b(gVar);
            } else if ("/json/activate/1".equals(path)) {
                a(gVar);
            } else {
                gVar.c = TypedValues.PositionType.TYPE_TRANSITION_EASING;
                gVar.d = "Not implemented";
                gVar.e = d.a("No support for " + path + "\n", "text/plain");
            }
            return true;
        } catch (JSONException e) {
            gVar.c = 500;
            gVar.d = "Internal server error";
            gVar.e = d.a(e.toString() + "\n", "text/plain");
            return true;
        }
    }

    private String c() {
        StringBuilder sb = new StringBuilder();
        sb.append(a());
        sb.append(" (powered by Stetho)");
        String strA = com.finogeeks.lib.applet.p004e.e.b.a();
        int iIndexOf = strA.indexOf(58);
        if (iIndexOf >= 0) {
            sb.append(strA.substring(iIndexOf));
        }
        return sb.toString();
    }

    private void a(g gVar) {
        a(gVar, d.a("Target activation ignored\n", "text/plain"));
    }

    private static void a(g gVar, d dVar) {
        gVar.c = 200;
        gVar.d = "OK";
        gVar.e = dVar;
    }

    private String b() {
        StringBuilder sb = new StringBuilder();
        PackageManager packageManager = this.a.getPackageManager();
        sb.append(a());
        sb.append(g4.n);
        try {
            sb.append(packageManager.getPackageInfo(this.a.getPackageName(), 0).versionName);
            return sb.toString();
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private CharSequence a() {
        return this.a.getPackageManager().getApplicationLabel(this.a.getApplicationInfo());
    }
}
