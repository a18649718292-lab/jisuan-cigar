package com.finogeeks.lib.applet.ipc;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: IBitmapCallback.java */
/* JADX INFO: loaded from: classes.dex */
public interface g extends IInterface {
    void a(Bitmap bitmap);

    /* JADX INFO: compiled from: IBitmapCallback.java */
    public static abstract class a extends Binder implements g {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.ipc.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IBitmapCallback.java */
        private static class C0097a implements g {
            public static g b;
            private IBinder a;

            C0097a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // com.finogeeks.lib.applet.ipc.g
            public void a(Bitmap bitmap) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.finogeeks.lib.applet.ipc.IBitmapCallback");
                    if (bitmap != null) {
                        parcelObtain.writeInt(1);
                        bitmap.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.a.transact(1, parcelObtain, parcelObtain2, 0) || a.a() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.a().a(bitmap);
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
        }

        public a() {
            attachInterface(this, "com.finogeeks.lib.applet.ipc.IBitmapCallback");
        }

        public static g a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.finogeeks.lib.applet.ipc.IBitmapCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof g)) ? new C0097a(iBinder) : (g) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.finogeeks.lib.applet.ipc.IBitmapCallback");
                return true;
            }
            parcel.enforceInterface("com.finogeeks.lib.applet.ipc.IBitmapCallback");
            a(parcel.readInt() != 0 ? (Bitmap) Bitmap.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }

        public static g a() {
            return C0097a.b;
        }
    }
}
