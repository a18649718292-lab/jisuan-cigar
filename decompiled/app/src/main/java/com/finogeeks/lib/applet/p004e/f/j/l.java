package com.finogeeks.lib.applet.p004e.f.j;

import android.os.SystemClock;
import com.finogeeks.lib.applet.debugger.inspector.protocol.module.Console;
import com.finogeeks.lib.applet.debugger.inspector.protocol.module.Network;
import com.finogeeks.lib.applet.debugger.inspector.protocol.module.a;
import com.finogeeks.lib.applet.p004e.e.c;
import com.huawei.hms.network.base.common.trans.FileBinary;
import com.huawei.hms.network.embedded.x0;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetworkEventReporterImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements k {
    private static k c;
    private final AtomicInteger a = new AtomicInteger(0);

    @Nullable
    private p b;

    private l() {
    }

    public static synchronized k b() {
        if (c == null) {
            c = new l();
        }
        return c;
    }

    @Nullable
    private m c() {
        m mVarD = m.d();
        if (mVarD == null || !mVarD.a()) {
            return null;
        }
        return mVarD;
    }

    private void e(String str, String str2) {
        m mVarC = c();
        if (mVarC != null) {
            Network.f fVar = new Network.f();
            fVar.requestId = str;
            fVar.timestamp = e() / 1000.0d;
            fVar.errorText = str2;
            fVar.type = a.OTHER;
            mVarC.a("Network.loadingFailed", fVar);
        }
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public void a(k.b bVar) {
        m mVarC = c();
        if (mVarC != null) {
            Network.h hVar = new Network.h();
            hVar.url = bVar.a();
            hVar.method = bVar.method();
            hVar.headers = a((k.a) bVar);
            hVar.postData = a(mVarC, bVar);
            String strF = bVar.f();
            Integer numH = bVar.h();
            Network.d dVar = new Network.d();
            dVar.type = Network.e.SCRIPT;
            dVar.stackTrace = new ArrayList();
            dVar.stackTrace.add(new Console.a(strF, strF, numH != null ? numH.intValue() : 0, 0));
            Network.i iVar = new Network.i();
            iVar.requestId = bVar.j();
            iVar.frameId = "1";
            iVar.loaderId = "1";
            iVar.documentURL = bVar.a();
            iVar.request = hVar;
            iVar.timestamp = e() / 1000.0d;
            iVar.initiator = dVar;
            iVar.redirectResponse = null;
            iVar.type = a.OTHER;
            mVarC.a("Network.requestWillBeSent", iVar);
        }
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public void d(String str, String str2) {
        m mVarC = c();
        if (mVarC != null) {
            Network.p pVar = new Network.p();
            pVar.requestId = str;
            pVar.timestamp = e() / 1000.0d;
            pVar.errorMessage = str2;
            mVarC.a("Network.webSocketFrameError", pVar);
        }
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public boolean isEnabled() {
        return c() != null;
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public void c(String str, String str2) {
        e(str, str2);
    }

    private void c(String str) {
        m mVarC = c();
        if (mVarC != null) {
            Network.g gVar = new Network.g();
            gVar.requestId = str;
            gVar.timestamp = e() / 1000.0d;
            mVarC.a("Network.loadingFinished", gVar);
        }
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public void b(String str) {
        c(str);
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public void b(String str, String str2) {
        e(str, str2);
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public void b(String str, int i, int i2) {
        m mVarC = c();
        if (mVarC != null) {
            Network.b bVar = new Network.b();
            bVar.requestId = str;
            bVar.timestamp = e() / 1000.0d;
            bVar.dataLength = i;
            bVar.encodedDataLength = i2;
            mVarC.a("Network.dataReceived", bVar);
        }
    }

    @Nonnull
    private p d() {
        if (this.b == null) {
            this.b = new p();
        }
        return this.b;
    }

    private static long e() {
        return SystemClock.elapsedRealtime();
    }

    private static Network.o c(k.f fVar) {
        Network.o oVar = new Network.o();
        oVar.opcode = fVar.c();
        oVar.mask = fVar.d();
        oVar.payloadData = fVar.a();
        return oVar;
    }

    @Nullable
    private String b(k.a aVar) {
        return aVar.a(x0.KEY_CONTENT_TYPE);
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public void b(k.f fVar) {
        m mVarC = c();
        if (mVarC != null) {
            Network.q qVar = new Network.q();
            qVar.requestId = fVar.b();
            qVar.timestamp = e() / 1000.0d;
            qVar.response = c(fVar);
            mVarC.a("Network.webSocketFrameReceived", qVar);
        }
    }

    @Nullable
    private static String a(m mVar, k.b bVar) {
        try {
            byte[] bArrD = bVar.d();
            if (bArrD != null) {
                return new String(bArrD, c.a);
            }
            return null;
        } catch (IOException | OutOfMemoryError e) {
            com.finogeeks.lib.applet.p004e.f.g.a.a(mVar, Console.d.WARNING, Console.e.NETWORK, "Could not reproduce POST body: " + e);
            return null;
        }
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public void a(k.d dVar) {
        m mVarC = c();
        if (mVarC != null) {
            Network.k kVar = new Network.k();
            kVar.url = dVar.a();
            kVar.status = dVar.i();
            kVar.statusText = dVar.g();
            kVar.headers = a((k.a) dVar);
            String strB = b(dVar);
            kVar.mimeType = strB != null ? d().b(strB) : FileBinary.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM;
            kVar.connectionReused = dVar.e();
            kVar.connectionId = dVar.l();
            kVar.fromDiskCache = Boolean.valueOf(dVar.k());
            Network.l lVar = new Network.l();
            lVar.requestId = dVar.b();
            lVar.frameId = "1";
            lVar.loaderId = "1";
            lVar.timestamp = e() / 1000.0d;
            lVar.response = kVar;
            lVar.type = a(a(dVar, mVarC), strB, d());
            mVarC.a("Network.responseReceived", lVar);
        }
    }

    @Nullable
    private static a a(k.d dVar, m mVar) {
        a aVarA = a(dVar, mVar.b());
        if (aVarA != null) {
            mVar.c().a(dVar.b(), aVarA);
        }
        return aVarA;
    }

    private static a a(a aVar, String str, p pVar) {
        if (aVar != null) {
            return aVar.a().a();
        }
        return str != null ? pVar.a(str) : a.OTHER;
    }

    @Nullable
    static a a(k.d dVar, @Nullable e eVar) {
        if (eVar == null) {
            return null;
        }
        int iC = dVar.c();
        for (int i = 0; i < iC; i++) {
            c cVarA = eVar.a(dVar.a(i));
            if (cVarA != null) {
                return cVarA.a(dVar.a(i), dVar.b(i));
            }
        }
        return null;
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public InputStream a(String str, @Nullable String str2, @Nullable String str3, @Nullable InputStream inputStream, s sVar) {
        m mVarC = c();
        if (mVarC != null) {
            if (inputStream == null) {
                sVar.a();
                return null;
            }
            a aVarA = str2 != null ? d().a(str2) : null;
            try {
                return g.a(mVarC, str, inputStream, mVarC.c().a(str, aVarA != null && aVarA == a.IMAGE), str3, sVar);
            } catch (IOException unused) {
                com.finogeeks.lib.applet.p004e.f.g.a.a(mVarC, Console.d.ERROR, Console.e.NETWORK, "Error writing response body data for request #" + str);
            }
        }
        return inputStream;
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public void a(String str, int i, int i2) {
        b(str, i, i2);
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public String a() {
        return String.valueOf(this.a.getAndIncrement());
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public void a(String str, String str2) {
        m mVarC = c();
        if (mVarC != null) {
            Network.n nVar = new Network.n();
            nVar.requestId = str;
            nVar.url = str2;
            mVarC.a("Network.webSocketCreated", nVar);
        }
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public void a(String str) {
        m mVarC = c();
        if (mVarC != null) {
            Network.m mVar = new Network.m();
            mVar.requestId = str;
            mVar.timestamp = e() / 1000.0d;
            mVarC.a("Network.webSocketClosed", mVar);
        }
    }

    @Override // com.finogeeks.lib.applet.p004e.f.j.k
    public void a(k.f fVar) {
        m mVarC = c();
        if (mVarC != null) {
            Network.r rVar = new Network.r();
            rVar.requestId = fVar.b();
            rVar.timestamp = e() / 1000.0d;
            rVar.response = c(fVar);
            mVarC.a("Network.webSocketFrameSent", rVar);
        }
    }

    private static JSONObject a(k.a aVar) {
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < aVar.c(); i++) {
            String strA = aVar.a(i);
            String strB = aVar.b(i);
            try {
                if (jSONObject.has(strA)) {
                    jSONObject.put(strA, jSONObject.getString(strA) + "\n" + strB);
                } else {
                    jSONObject.put(strA, strB);
                }
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
        return jSONObject;
    }
}
