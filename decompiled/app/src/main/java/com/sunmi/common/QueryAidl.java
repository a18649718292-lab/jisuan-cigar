package com.sunmi.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface QueryAidl extends IInterface {

    public static class Default implements QueryAidl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.sunmi.common.QueryAidl
        public String getAccessoryInfo(String str, String str2) throws RemoteException {
            return null;
        }

        @Override // com.sunmi.common.QueryAidl
        public String getInfo(String str, String str2) throws RemoteException {
            return null;
        }

        @Override // com.sunmi.common.QueryAidl
        public int getInnerParam(String str, String str2) throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.common.QueryAidl
        public int getStatus(String str) throws RemoteException {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements QueryAidl {
        private static final String DESCRIPTOR = "com.sunmi.common.QueryAidl";
        public static final int TRANSACTION_getAccessoryInfo = 4;
        public static final int TRANSACTION_getInfo = 2;
        public static final int TRANSACTION_getInnerParam = 3;
        public static final int TRANSACTION_getStatus = 1;

        public static class Proxy implements QueryAidl {
            public static QueryAidl sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.sunmi.common.QueryAidl
            public String getAccessoryInfo(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAccessoryInfo(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.QueryAidl
            public String getInfo(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getInfo(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.QueryAidl
            public int getInnerParam(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getInnerParam(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.sunmi.common.QueryAidl
            public int getStatus(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getStatus(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static QueryAidl asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof QueryAidl)) ? new Proxy(iBinder) : (QueryAidl) iInterfaceQueryLocalInterface;
        }

        public static QueryAidl getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(QueryAidl queryAidl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (queryAidl == null) {
                return false;
            }
            Proxy.sDefaultImpl = queryAidl;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                int status = getStatus(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(status);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                String info = getInfo(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(info);
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                int innerParam = getInnerParam(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(innerParam);
                return true;
            }
            if (i != 4) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(DESCRIPTOR);
            String accessoryInfo = getAccessoryInfo(parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(accessoryInfo);
            return true;
        }
    }

    String getAccessoryInfo(String str, String str2) throws RemoteException;

    String getInfo(String str, String str2) throws RemoteException;

    int getInnerParam(String str, String str2) throws RemoteException;

    int getStatus(String str) throws RemoteException;
}
