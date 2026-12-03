package com.dothantech.b;

import android.bluetooth.BluetoothSocket;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.dothantech.common.ab;
import com.dothantech.printer.IDzPrinter2;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.security.InvalidParameterException;
import java.util.UUID;

/* JADX INFO: compiled from: DataChannelSPP.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class s implements com.dothantech.data.e {
    private BluetoothSocket a;
    private InputStream b;
    private OutputStream c;
    private com.dothantech.f.a d;

    public s(BluetoothSocket bluetoothSocket) {
        this.b = bluetoothSocket.getInputStream();
        this.c = bluetoothSocket.getOutputStream();
        this.d = new t(this, this.b);
        this.a = bluetoothSocket;
    }

    private boolean b() {
        return this.a != null;
    }

    @Override // com.dothantech.data.e
    public final String d() {
        BluetoothSocket bluetoothSocket = this.a;
        if (bluetoothSocket == null) {
            return null;
        }
        return b.a(bluetoothSocket.getRemoteDevice());
    }

    @Override // com.dothantech.data.e
    public final boolean a(IDzPrinter2.PrinterParam printerParam) {
        return (printerParam.attributeFlags & 1) != 0;
    }

    @Override // com.dothantech.data.e
    public final boolean b(IDzPrinter2.PrinterParam printerParam) {
        return ab.f(printerParam.softwareVersion, "20230704") < 0;
    }

    @Override // com.dothantech.data.e
    public final void a(com.dothantech.data.j.a aVar) {
        this.d.a(aVar);
    }

    @Override // com.dothantech.data.e
    public final boolean a(byte[] bArr, int i, int i2, boolean z) {
        if (bArr == null || i2 <= 0 || i2 > bArr.length || !b()) {
            return false;
        }
        try {
            if (!z) {
                this.c.write(bArr, 0, i2);
                this.c.flush();
                return true;
            }
            while (i2 >= 20) {
                this.c.write(bArr, i, 20);
                this.c.flush();
                com.dothantech.common.a.a(5L);
                i += 20;
                i2 -= 20;
            }
            if (i2 <= 0) {
                return true;
            }
            this.c.write(bArr, i, i2);
            this.c.flush();
            com.dothantech.common.a.a(5L);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.dothantech.data.e
    public final void a() {
        if (b()) {
            b.a(this.a);
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
        }
    }

    public static int a(String str) {
        int i;
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            if (str.length() > 6) {
                return -1;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < str.length(); i3++) {
                int i4 = i2 << 5;
                char cCharAt = str.charAt(i3);
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    i = cCharAt - 'A';
                } else if (cCharAt >= 'a' && cCharAt <= 'z') {
                    i = cCharAt - 'a';
                } else {
                    if (cCharAt < '2' || cCharAt > '7') {
                        throw new InvalidParameterException();
                    }
                    i = cCharAt - 24;
                }
                i2 = i4 + ((byte) i);
            }
            return i2;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static boolean a(int i, boolean z) {
        return com.dothantech.common.j.a(com.dothantech.view.b.a(i), z);
    }

    public static String a(int i, String str) {
        String strA = com.dothantech.view.b.a(i);
        return strA == null ? str : strA;
    }

    public static int a(int i, int i2) {
        com.dothantech.common.u uVarA;
        String strA = com.dothantech.view.b.a(i);
        return (TextUtils.isEmpty(strA) || (uVarA = com.dothantech.common.u.a((Object) strA)) == null) ? i2 : uVarA.a;
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int length = str.length();
        if (length == 32) {
            str = str.substring(0, 8) + '-' + str.substring(8, 12) + '-' + str.substring(12, 16) + '-' + str.substring(16, 20) + '-' + str.substring(20, 32);
        } else if (length != 36) {
            return null;
        }
        try {
            if (UUID.fromString(str) != null) {
                return ab.c(str);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        Method methodA;
        if (context == null || broadcastReceiver == null || (methodA = com.dothantech.common.l.a(context.getClass(), "registerReceiver", (Class<?>[]) new Class[]{BroadcastReceiver.class, IntentFilter.class})) == null) {
            return null;
        }
        Object objA = com.dothantech.common.l.a(methodA, context, broadcastReceiver, intentFilter);
        if (objA instanceof Intent) {
            return (Intent) objA;
        }
        return null;
    }

    public static void a(Context context, BroadcastReceiver broadcastReceiver) {
        Method methodA;
        if (context == null || broadcastReceiver == null || (methodA = com.dothantech.common.l.a(context.getClass(), "unregisterReceiver", (Class<?>[]) new Class[]{BroadcastReceiver.class})) == null) {
            return;
        }
        com.dothantech.common.l.a(methodA, context, broadcastReceiver);
    }
}
