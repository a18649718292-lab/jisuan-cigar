package com.finogeeks.lib.applet.p004e.k;

import android.util.Base64;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.p004e.j.k;
import com.finogeeks.lib.applet.p004e.j.m.c;
import com.finogeeks.lib.applet.p004e.j.m.d;
import com.finogeeks.lib.applet.p004e.j.m.e;
import com.finogeeks.lib.applet.p004e.j.m.f;
import com.finogeeks.lib.applet.p004e.j.m.g;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: WebSocketHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements c {
    private final f a;

    public h(f fVar) {
        this.a = fVar;
    }

    private void b(k kVar, f fVar, g gVar) throws IOException {
        gVar.c = 101;
        gVar.d = "Switching Protocols";
        gVar.a("Upgrade", "websocket");
        gVar.a("Connection", "Upgrade");
        gVar.e = null;
        String strA = a(fVar, "Sec-WebSocket-Key");
        if (strA != null) {
            gVar.a("Sec-WebSocket-Accept", a(strA));
        }
        InputStream inputStreamA = kVar.a();
        OutputStream outputStreamB = kVar.b();
        com.finogeeks.lib.applet.p004e.j.m.h.a(gVar, new com.finogeeks.lib.applet.e.j.m.h.c(new BufferedOutputStream(outputStreamB)));
        new i(inputStreamA, outputStreamB, this.a).a();
    }

    @Override // com.finogeeks.lib.applet.p004e.j.m.c
    public boolean a(k kVar, f fVar, g gVar) throws IOException {
        if (a(fVar)) {
            b(kVar, fVar, gVar);
            return false;
        }
        gVar.c = TypedValues.PositionType.TYPE_TRANSITION_EASING;
        gVar.d = "Not Implemented";
        gVar.e = d.a("Not a supported WebSocket upgrade request\n", "text/plain");
        return true;
    }

    private static boolean a(f fVar) {
        return "websocket".equalsIgnoreCase(a(fVar, "Upgrade")) && "Upgrade".equals(a(fVar, "Connection")) && "13".equals(a(fVar, "Sec-WebSocket-Version"));
    }

    private static String a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(com.finogeeks.lib.applet.p004e.e.c.a(str + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"));
            return Base64.encodeToString(messageDigest.digest(), 2);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    @Nullable
    private static String a(e eVar, String str) {
        return eVar.a(str);
    }
}
