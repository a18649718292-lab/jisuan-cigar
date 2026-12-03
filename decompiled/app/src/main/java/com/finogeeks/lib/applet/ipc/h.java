package com.finogeeks.lib.applet.ipc;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.Map;

/* JADX INFO: compiled from: IFinAppAidlServer.java */
/* JADX INFO: loaded from: classes.dex */
public interface h extends IInterface {
    Map a();

    void a(f fVar);

    void a(i iVar);

    void a(String str);

    void a(String str, Bitmap bitmap, f fVar);

    void a(String str, f fVar);

    void a(String str, String str2);

    void a(String str, String str2, f fVar);

    void a(String str, String str2, String str3);

    void a(String str, String str2, String str3, String str4, Bitmap bitmap, f fVar);

    void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i);

    void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, long j2, long j3, String str8, int i);

    void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, long j2, String str8, int i);

    void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, String str8, int i);

    void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, String str8, long j2, String str9, String str10, int i);

    void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j, int i);

    void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, int i);

    void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, long j2, int i);

    void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, String str10, int i);

    void a(String str, String str2, String str3, String str4, String str5, Map map, boolean z, boolean z2, boolean z3, f fVar);

    void a(String str, String str2, String str3, Map map, boolean z, boolean z2, boolean z3, f fVar);

    void a(String str, String str2, boolean z, boolean z2, boolean z3);

    void a(String str, boolean z);

    void a(String str, boolean z, boolean z2);

    void a(boolean z, String str, int i, String str2);

    void b(FinAppProcess finAppProcess);

    void b(f fVar);

    void b(i iVar);

    void b(String str);

    void b(String str, f fVar);

    void b(String str, String str2, f fVar);

    void b(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i);

    void b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j, int i);

    void b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, int i);

    void b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, long j2, int i);

    void c(FinAppProcess finAppProcess);

    void c(f fVar);

    void c(String str);

    void c(String str, f fVar);

    void c(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i);

    Map d();

    void d(FinAppProcess finAppProcess);

    void d(String str);

    void d(String str, f fVar);

    void d(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i);

    Map e();

    boolean e(String str);

    void f(FinAppProcess finAppProcess);

    void f(String str);

    boolean feedback(Bundle bundle);

    void finishRunningApplet(String str);

    String g();

    void g(String str);

    Map getWebViewCookie(String str);

    void h(String str);

    boolean launchApp(String str);

    void onActive(String str);

    void onInActive(String str);

    void onNavigationBarCloseButtonClicked(String str);

    void removeUsedApplet(String str);

    /* JADX INFO: compiled from: IFinAppAidlServer.java */
    public static abstract class a extends Binder implements h {
        public a() {
            attachInterface(this, "com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
        }

        public static h a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof h)) ? new C0098a(iBinder) : (h) iInterfaceQueryLocalInterface;
        }

        public static h b() {
            return C0098a.b;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    f(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    d(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    c(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    b(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    g(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    onActive(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    onInActive(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    h(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    d(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readInt() != 0, parcel.readString(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    f(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    b(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    c(parcel.readInt() != 0 ? FinAppProcess.INSTANCE.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readHashMap(getClass().getClassLoader()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 17:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readHashMap(getClass().getClassLoader()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 19:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 20:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 21:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    b(i.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 22:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(i.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 23:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    b(f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 24:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    b(parcel.readString(), parcel.readString(), f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 25:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    c(f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 26:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 27:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    boolean zE = e(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zE ? 1 : 0);
                    return true;
                case 28:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    boolean zLaunchApp = launchApp(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zLaunchApp ? 1 : 0);
                    return true;
                case 29:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    boolean zFeedback = feedback(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zFeedback ? 1 : 0);
                    return true;
                case 30:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    c(parcel.readString(), f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 31:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readInt() != 0 ? (Bitmap) Bitmap.CREATOR.createFromParcel(parcel) : null, f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 32:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    Map mapD = d();
                    parcel2.writeNoException();
                    parcel2.writeMap(mapD);
                    return true;
                case 33:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    b(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 34:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 35:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 36:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 37:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 38:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 39:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    d(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 40:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    c(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 41:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    b(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 42:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    b(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 43:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 44:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    b(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 45:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 46:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 47:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 48:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    d(parcel.readString(), f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 49:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (Bitmap) Bitmap.CREATOR.createFromParcel(parcel) : null, f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 50:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    finishRunningApplet(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 51:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    onNavigationBarCloseButtonClicked(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 52:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    Map mapA = a();
                    parcel2.writeNoException();
                    parcel2.writeMap(mapA);
                    return true;
                case 53:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    Map mapE = e();
                    parcel2.writeNoException();
                    parcel2.writeMap(mapE);
                    return true;
                case 54:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString(), f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 55:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    String strG = g();
                    parcel2.writeNoException();
                    parcel2.writeString(strG);
                    return true;
                case 56:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 57:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    Map webViewCookie = getWebViewCookie(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeMap(webViewCookie);
                    return true;
                case 58:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    a(parcel.readString(), f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 59:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    removeUsedApplet(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 60:
                    parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    b(parcel.readString(), f.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IFinAppAidlServer.java */
        private static class C0098a implements h {
            public static h b;
            private IBinder a;

            C0098a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (this.a.transact(3, parcelObtain, parcelObtain2, 0) || a.b() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.b().a(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void b(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (this.a.transact(5, parcelObtain, parcelObtain2, 0) || a.b() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.b().b(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void c(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (this.a.transact(4, parcelObtain, parcelObtain2, 0) || a.b() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.b().c(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void d(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (this.a.transact(2, parcelObtain, parcelObtain2, 0) || a.b() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.b().d(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public boolean e(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (!this.a.transact(27, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        return a.b().e(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void f(FinAppProcess finAppProcess) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.a.transact(1, parcelObtain, parcelObtain2, 0) || a.b() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.b().f(finAppProcess);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public boolean feedback(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.a.transact(29, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        return a.b().feedback(bundle);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void finishRunningApplet(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (this.a.transact(50, parcelObtain, parcelObtain2, 0) || a.b() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.b().finishRunningApplet(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void g(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (this.a.transact(7, parcelObtain, parcelObtain2, 0) || a.b() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.b().g(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public Map getWebViewCookie(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (!this.a.transact(57, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        return a.b().getWebViewCookie(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void h(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (this.a.transact(10, parcelObtain, parcelObtain2, 0) || a.b() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.b().h(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public boolean launchApp(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (!this.a.transact(28, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        return a.b().launchApp(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void onActive(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (this.a.transact(8, parcelObtain, parcelObtain2, 0) || a.b() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.b().onActive(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void onInActive(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (this.a.transact(9, parcelObtain, parcelObtain2, 0) || a.b() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.b().onInActive(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void onNavigationBarCloseButtonClicked(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (this.a.transact(51, parcelObtain, parcelObtain2, 0) || a.b() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.b().onNavigationBarCloseButtonClicked(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void removeUsedApplet(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (this.a.transact(59, parcelObtain, parcelObtain2, 0) || a.b() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.b().removeUsedApplet(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.a.transact(6, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(str, z);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void b(FinAppProcess finAppProcess) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.a.transact(14, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().b(finAppProcess);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void c(FinAppProcess finAppProcess) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.a.transact(15, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().c(finAppProcess);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void d(FinAppProcess finAppProcess) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    if (finAppProcess != null) {
                        parcelObtain.writeInt(1);
                        finAppProcess.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.a.transact(11, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().d(finAppProcess);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public String g() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    if (!this.a.transact(55, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        return a.b().g();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public Map e() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    if (!this.a.transact(53, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        return a.b().e();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void f(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (!this.a.transact(13, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().f(str);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(boolean z, String str, int i, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str2);
                    if (!this.a.transact(12, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(z, str, i, str2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void b(i iVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeStrongBinder(iVar != null ? iVar.asBinder() : null);
                    if (!this.a.transact(21, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().b(iVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void c(f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(25, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().c(fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public Map d() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    if (!this.a.transact(32, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        return a.b().d();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, String str3, Map map, boolean z, boolean z2, boolean z3, f fVar) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeMap(map);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    parcelObtain.writeInt(z3 ? 1 : 0);
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    try {
                        if (!this.a.transact(16, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                            a.b().a(str, str2, str3, map, z, z2, z3, fVar);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            parcelObtain2.readException();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void b(f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(23, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().b(fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void c(String str, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(30, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().c(str, fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void d(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    try {
                        if (!this.a.transact(39, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                            a.b().d(str, str2, str3, str4, str5, str6, str7, j, i);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            parcelObtain2.readException();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void b(String str, String str2, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(24, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().b(str, str2, fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void c(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    try {
                        if (!this.a.transact(40, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                            a.b().c(str, str2, str3, str4, str5, str6, str7, j, i);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            parcelObtain2.readException();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, String str3, String str4, String str5, Map map, boolean z, boolean z2, boolean z3, f fVar) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeMap(map);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    parcelObtain.writeInt(z3 ? 1 : 0);
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    try {
                        if (!this.a.transact(17, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                            a.b().a(str, str2, str3, str4, str5, map, z, z2, z3, fVar);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            parcelObtain2.readException();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void d(String str, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(48, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().d(str, fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void b(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    try {
                        if (!this.a.transact(33, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                            a.b().b(str, str2, str3, str4, str5, str6, str7, j, i);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            parcelObtain2.readException();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.a.transact(18, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(str, str2, str3);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeString(str8);
                    parcelObtain.writeString(str9);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    if (!this.a.transact(41, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().b(str, str2, str3, str4, str5, str6, str7, str8, str9, j, i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, boolean z, boolean z2, boolean z3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    parcelObtain.writeInt(z3 ? 1 : 0);
                    if (!this.a.transact(19, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(str, str2, z, z2, z3);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, boolean z, boolean z2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    if (!this.a.transact(20, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(str, z, z2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, long j2, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeString(str8);
                    parcelObtain.writeString(str9);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeInt(i);
                    if (!this.a.transact(42, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().b(str, str2, str3, str4, str5, str6, str7, str8, str9, j, j2, i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(i iVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeStrongBinder(iVar != null ? iVar.asBinder() : null);
                    if (!this.a.transact(22, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(iVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void b(String str, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(60, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().b(str, fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(26, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, Bitmap bitmap, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    if (bitmap != null) {
                        parcelObtain.writeInt(1);
                        bitmap.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(31, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(str, bitmap, fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    try {
                        if (!this.a.transact(34, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                            a.b().a(str, str2, str3, str4, str5, str6, str7, j, i);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            parcelObtain2.readException();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, long j2, String str8, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeString(str8);
                    parcelObtain.writeInt(i);
                    if (!this.a.transact(35, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(str, str2, str3, str4, str5, str6, str7, j, j2, str8, i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, String str8, long j2, String str9, String str10, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str8);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeString(str9);
                    parcelObtain.writeString(str10);
                    parcelObtain.writeInt(i);
                    if (!this.a.transact(36, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(str, str2, str3, str4, str5, str6, str7, j, str8, j2, str9, str10, i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j, int i) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeString(str8);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    try {
                        if (!this.a.transact(37, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                            a.b().a(str, str2, str3, str4, str5, str6, str7, str8, j, i);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            parcelObtain2.readException();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, long j2, long j3, String str8, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeLong(j3);
                    parcelObtain.writeString(str8);
                    parcelObtain.writeInt(i);
                    if (!this.a.transact(38, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(str, str2, str3, str4, str5, str6, str7, j, j2, j3, str8, i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, long j2, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeString(str8);
                    parcelObtain.writeString(str9);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeInt(i);
                    if (!this.a.transact(43, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(str, str2, str3, str4, str5, str6, str7, str8, str9, j, j2, i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeString(str8);
                    parcelObtain.writeString(str9);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    if (!this.a.transact(45, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(str, str2, str3, str4, str5, str6, str7, str8, str9, j, i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, String str10, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeString(str8);
                    parcelObtain.writeString(str9);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str10);
                    parcelObtain.writeInt(i);
                    if (!this.a.transact(46, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(str, str2, str3, str4, str5, str6, str7, str8, str9, j, str10, i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, String str8, int i) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    parcelObtain.writeString(str7);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str8);
                    parcelObtain.writeInt(i);
                    try {
                        if (!this.a.transact(47, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                            a.b().a(str, str2, str3, str4, str5, str6, str7, j, str8, i);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            parcelObtain2.readException();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, String str3, String str4, Bitmap bitmap, f fVar) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    if (bitmap != null) {
                        parcelObtain.writeInt(1);
                        bitmap.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    try {
                        if (!this.a.transact(49, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                            a.b().a(str, str2, str3, str4, bitmap, fVar);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            parcelObtain2.readException();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public Map a() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    if (!this.a.transact(52, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        return a.b().a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(54, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(str, str2, fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.a.transact(56, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(str, str2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.h
            public void a(String str, f fVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IFinAppAidlServer");
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(fVar != null ? fVar.asBinder() : null);
                    if (!this.a.transact(58, parcelObtain, parcelObtain2, 0) && a.b() != null) {
                        a.b().a(str, fVar);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
