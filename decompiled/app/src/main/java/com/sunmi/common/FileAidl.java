package com.sunmi.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.sunmi.render.format.FileFormat;

/* JADX INFO: loaded from: classes2.dex */
public interface FileAidl extends IInterface {

    public static class Default implements FileAidl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.sunmi.common.FileAidl
        public boolean printFile(String str, String str2, FileFormat fileFormat, ResultListener resultListener) throws RemoteException {
            return false;
        }
    }

    public static abstract class Stub extends Binder implements FileAidl {
        private static final String DESCRIPTOR = "com.sunmi.common.FileAidl";
        public static final int TRANSACTION_printFile = 1;

        public static class Proxy implements FileAidl {
            public static FileAidl sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.sunmi.common.FileAidl
            public boolean printFile(String str, String str2, FileFormat fileFormat, ResultListener resultListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (fileFormat != null) {
                        parcelObtain.writeInt(1);
                        fileFormat.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(resultListener != null ? resultListener.asBinder() : null);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().printFile(str, str2, fileFormat, resultListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static FileAidl asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof FileAidl)) ? new Proxy(iBinder) : (FileAidl) iInterfaceQueryLocalInterface;
        }

        public static FileAidl getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(FileAidl fileAidl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (fileAidl == null) {
                return false;
            }
            Proxy.sDefaultImpl = fileAidl;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            parcel.enforceInterface(DESCRIPTOR);
            boolean zPrintFile = printFile(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? FileFormat.CREATOR.createFromParcel(parcel) : null, ResultListener.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            parcel2.writeInt(zPrintFile ? 1 : 0);
            return true;
        }
    }

    boolean printFile(String str, String str2, FileFormat fileFormat, ResultListener resultListener) throws RemoteException;
}
