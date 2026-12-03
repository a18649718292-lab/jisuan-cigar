package com.finogeeks.lib.applet.ipc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: IApiCallback.java */
/* JADX INFO: loaded from: classes.dex */
public interface f extends IInterface {
    void a(int i, String str);

    void onCancel();

    void onSuccess(String str);

    /* JADX INFO: compiled from: IApiCallback.java */
    public static abstract class a extends Binder implements f {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IApiCallback.java */
        private static class C0096a implements f {
            public static f b;
            private IBinder a;

            C0096a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void a(int i, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IApiCallback");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    if (this.a.transact(2, parcelObtain, parcelObtain2, 0) || a.a() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.a().a(i, str);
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

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onCancel() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IApiCallback");
                    if (this.a.transact(3, parcelObtain, parcelObtain2, 0) || a.a() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.a().onCancel();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onSuccess(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IApiCallback");
                    parcelObtain.writeString(str);
                    if (this.a.transact(1, parcelObtain, parcelObtain2, 0) || a.a() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.a().onSuccess(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "com.finogeeks.lib.applet.ipc.IApiCallback");
        }

        public static f a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.finogeeks.lib.applet.ipc.IApiCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof f)) ? new C0096a(iBinder) : (f) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IApiCallback");
                onSuccess(parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IApiCallback");
                a(parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i != 3) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.finogeeks.lib.applet.ipc.IApiCallback");
                return true;
            }
            parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IApiCallback");
            onCancel();
            parcel2.writeNoException();
            return true;
        }

        public static f a() {
            return C0096a.b;
        }
    }
}
