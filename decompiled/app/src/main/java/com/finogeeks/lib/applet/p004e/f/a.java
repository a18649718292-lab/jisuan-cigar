package com.finogeeks.lib.applet.p004e.f;

import androidx.core.view.PointerIconCompat;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p004e.e.d;
import com.finogeeks.lib.applet.p004e.f.i.c;
import com.finogeeks.lib.applet.p004e.f.i.e;
import com.finogeeks.lib.applet.p004e.f.i.g.b;
import com.finogeeks.lib.applet.p004e.k.f;
import com.finogeeks.lib.applet.p004e.k.g;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChromeDevtoolsServer.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements f {
    private final com.finogeeks.lib.applet.p004e.h.a a;
    private final e b;
    private final Map<g, c> c = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.f.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChromeDevtoolsServer.java */
    static /* synthetic */ class C0060a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.finogeeks.lib.applet.p004e.f.i.g.a.EnumC0062a.values().length];
            a = iArr;
            try {
                iArr[com.finogeeks.lib.applet.p004e.f.i.g.a.EnumC0062a.METHOD_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public a(Iterable<com.finogeeks.lib.applet.p004e.f.k.a> iterable) {
        com.finogeeks.lib.applet.p004e.h.a aVar = new com.finogeeks.lib.applet.p004e.h.a();
        this.a = aVar;
        this.b = new e(aVar, iterable);
    }

    private void b(g gVar, int i, String str) {
        gVar.a(i, str);
    }

    @Override // com.finogeeks.lib.applet.p004e.k.f
    public void a(g gVar) {
        FLog.d("ChromeDevtoolsServer", "onOpen");
        this.c.put(gVar, new c(this.a, gVar));
    }

    private void b(c cVar, JSONObject jSONObject) throws f {
        com.finogeeks.lib.applet.p004e.f.i.g.c cVar2 = (com.finogeeks.lib.applet.p004e.f.i.g.c) this.a.a((Object) jSONObject, com.finogeeks.lib.applet.p004e.f.i.g.c.class);
        e eVarA = cVar.a(cVar2.id);
        if (eVarA == null) {
            throw new f(cVar2.id);
        }
        com.finogeeks.lib.applet.p004e.f.i.f fVar = eVarA.a;
        if (fVar != null) {
            fVar.a(cVar, cVar2);
        }
    }

    @Override // com.finogeeks.lib.applet.p004e.k.f
    public void a(g gVar, int i, String str) {
        FLog.d("ChromeDevtoolsServer", "onClose: reason=" + i + " " + str);
        c cVarRemove = this.c.remove(gVar);
        if (cVarRemove != null) {
            cVarRemove.b();
        }
    }

    @Override // com.finogeeks.lib.applet.p004e.k.f
    public void a(g gVar, byte[] bArr, int i) {
        FLog.d("ChromeDevtoolsServer", "Ignoring binary message of length " + i);
    }

    @Override // com.finogeeks.lib.applet.p004e.k.f
    public void a(g gVar, String str) throws Throwable {
        try {
            c cVar = this.c.get(gVar);
            d.a(cVar);
            a(cVar, str);
        } catch (d e) {
            FLog.i("ChromeDevtoolsServer", "Message could not be processed by implementation: " + e);
            b(gVar, PointerIconCompat.TYPE_COPY, e.getClass().getSimpleName());
        } catch (IOException e2) {
            FLog.v("ChromeDevtoolsServer", "Unexpected I/O exception processing message: " + e2);
            b(gVar, PointerIconCompat.TYPE_COPY, e2.getClass().getSimpleName());
        } catch (JSONException e3) {
            FLog.v("ChromeDevtoolsServer", "Unexpected JSON exception processing message", e3);
            b(gVar, PointerIconCompat.TYPE_COPY, e3.getClass().getSimpleName());
        }
    }

    private void a(c cVar, String str) throws Throwable {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("method")) {
            a(cVar, jSONObject);
        } else if (jSONObject.has(WiseOpenHianalyticsData.UNION_RESULT)) {
            b(cVar, jSONObject);
        } else {
            throw new d("Improper JSON-RPC message: " + str);
        }
    }

    private void a(c cVar, JSONObject jSONObject) throws Throwable {
        JSONObject jSONObject2;
        JSONObject jSONObjectA;
        String string;
        b bVar = (b) this.a.a((Object) jSONObject, b.class);
        try {
            jSONObjectA = this.b.a(cVar, bVar.method, bVar.params);
            jSONObject2 = null;
        } catch (com.finogeeks.lib.applet.p004e.f.i.b e) {
            a(e);
            jSONObject2 = (JSONObject) this.a.a(e.a(), JSONObject.class);
            jSONObjectA = null;
        }
        if (bVar.id != null) {
            com.finogeeks.lib.applet.p004e.f.i.g.c cVar2 = new com.finogeeks.lib.applet.p004e.f.i.g.c();
            cVar2.id = bVar.id.longValue();
            cVar2.result = jSONObjectA;
            cVar2.error = jSONObject2;
            try {
                string = ((JSONObject) this.a.a(cVar2, JSONObject.class)).toString();
            } catch (OutOfMemoryError e2) {
                cVar2.result = null;
                cVar2.error = (JSONObject) this.a.a((Object) e2.getMessage(), JSONObject.class);
                string = ((JSONObject) this.a.a(cVar2, JSONObject.class)).toString();
            }
            cVar.a().a(string);
        }
    }

    private static void a(com.finogeeks.lib.applet.p004e.f.i.b bVar) {
        com.finogeeks.lib.applet.p004e.f.i.g.a aVarA = bVar.a();
        if (C0060a.a[aVarA.code.ordinal()] != 1) {
            FLog.w("ChromeDevtoolsServer", "Error processing remote message", bVar);
            return;
        }
        FLog.d("ChromeDevtoolsServer", "Method not implemented: " + aVarA.message);
    }

    @Override // com.finogeeks.lib.applet.p004e.k.f
    public void a(g gVar, Throwable th) {
        FLog.e("ChromeDevtoolsServer", "onError: ex=" + th.toString());
    }
}
