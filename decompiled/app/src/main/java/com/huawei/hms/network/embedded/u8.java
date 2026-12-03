package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
public final class u8 {
    public final List<a7> a;
    public int b = 0;
    public boolean c;
    public boolean d;

    public u8(List<a7> list) {
        this.a = list;
    }

    private boolean b(SSLSocket sSLSocket) {
        for (int i = this.b; i < this.a.size(); i++) {
            if (this.a.get(i).a(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public a7 a(SSLSocket sSLSocket) throws IOException {
        a7 a7Var;
        int i = this.b;
        int size = this.a.size();
        while (true) {
            if (i >= size) {
                a7Var = null;
                break;
            }
            a7Var = this.a.get(i);
            i++;
            if (a7Var.a(sSLSocket)) {
                this.b = i;
                break;
            }
        }
        if (a7Var != null) {
            this.c = b(sSLSocket);
            c8.a.a(a7Var, sSLSocket, this.d);
            return a7Var;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.d + ", modes=" + this.a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    public boolean a(IOException iOException) {
        this.d = true;
        if (!this.c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return iOException instanceof SSLException;
    }
}
