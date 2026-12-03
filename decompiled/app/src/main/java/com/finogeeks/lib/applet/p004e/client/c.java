package com.finogeeks.lib.applet.p004e.client;

import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import com.finogeeks.lib.applet.f.c.o;
import com.finogeeks.lib.applet.f.c.t;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.net.SocketFactory;

/* JADX INFO: compiled from: UnixSocketFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends SocketFactory implements o {
    private final Map<String, String> b = new LinkedHashMap();
    private final Map<String, String> c = new LinkedHashMap();
    private int d = 1;

    /* JADX INFO: compiled from: UnixSocketFactory.java */
    class a extends Socket {
        private LocalSocket b;

        a() {
        }

        @Override // java.net.Socket
        public void bind(SocketAddress socketAddress) throws IOException {
            this.b.bind(new LocalSocketAddress(socketAddress.toString()));
        }

        @Override // java.net.Socket
        public void connect(SocketAddress socketAddress, int i) throws IOException {
            String strA = c.this.a(((InetSocketAddress) socketAddress).getAddress());
            if (strA == null) {
                throw new IOException("can not find path with this socket");
            }
            LocalSocket localSocket = new LocalSocket();
            this.b = localSocket;
            localSocket.connect(new LocalSocketAddress(strA));
        }

        @Override // java.net.Socket
        public InputStream getInputStream() {
            return this.b.getInputStream();
        }

        @Override // java.net.Socket
        public OutputStream getOutputStream() {
            return this.b.getOutputStream();
        }

        @Override // java.net.Socket
        public boolean isConnected() {
            return this.b.isConnected();
        }
    }

    private synchronized String b(String str) {
        String string;
        string = this.b.get(str);
        if (string == null) {
            StringBuilder sb = new StringBuilder();
            int i = this.d;
            this.d = i + 1;
            sb.append(i);
            sb.append(".fino");
            string = sb.toString();
            this.b.put(str, string);
            this.c.put(string, str);
        }
        return string;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() {
        return new a();
    }

    public t a(String str, String str2, String str3, String str4) {
        t.a aVarC = new t.a().e("http").c(b(str));
        if (str2 != null) {
            aVarC.a(str2);
        }
        if (str3 != null) {
            aVarC.a(str3);
        }
        if (str4 != null) {
            aVarC.a(str4);
        }
        return aVarC.a();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized String a(InetAddress inetAddress) {
        return this.c.get(inetAddress.getHostName());
    }

    @Override // com.finogeeks.lib.applet.f.c.o
    public List<InetAddress> a(String str) {
        if (str.endsWith(".fino")) {
            return Collections.singletonList(InetAddress.getByAddress(str, new byte[]{0, 0, 0, 0}));
        }
        return o.a.a(str);
    }
}
