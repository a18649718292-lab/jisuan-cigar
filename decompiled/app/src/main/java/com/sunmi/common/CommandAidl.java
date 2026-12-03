package com.sunmi.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface CommandAidl extends IInterface {

    public static class Default implements CommandAidl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.sunmi.common.CommandAidl
        public boolean sendEscCommand(String str, byte[] bArr, ErrorListener errorListener) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.CommandAidl
        public boolean sendTsplCommand(String str, byte[] bArr, ErrorListener errorListener) throws RemoteException {
            return false;
        }
    }

    public static abstract class Stub extends Binder implements CommandAidl {
        private static final String DESCRIPTOR = "com.sunmi.common.CommandAidl";
        public static final int TRANSACTION_sendEscCommand = 1;
        public static final int TRANSACTION_sendTsplCommand = 2;

        public static class Proxy implements CommandAidl {
            public static CommandAidl sDefaultImpl;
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

            @Override // com.sunmi.common.CommandAidl
            public boolean sendEscCommand(String str, byte[] bArr, ErrorListener errorListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeStrongBinder(errorListener != null ? errorListener.asBinder() : null);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().sendEscCommand(str, bArr, errorListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.CommandAidl
            public boolean sendTsplCommand(String str, byte[] bArr, ErrorListener errorListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeStrongBinder(errorListener != null ? errorListener.asBinder() : null);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().sendTsplCommand(str, bArr, errorListener);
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

        public static CommandAidl asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof CommandAidl)) ? new Proxy(iBinder) : (CommandAidl) iInterfaceQueryLocalInterface;
        }

        public static CommandAidl getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(CommandAidl commandAidl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (commandAidl == null) {
                return false;
            }
            Proxy.sDefaultImpl = commandAidl;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                boolean zSendEscCommand = sendEscCommand(parcel.readString(), parcel.createByteArray(), ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(zSendEscCommand ? 1 : 0);
                return true;
            }
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            parcel.enforceInterface(DESCRIPTOR);
            boolean zSendTsplCommand = sendTsplCommand(parcel.readString(), parcel.createByteArray(), ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            parcel2.writeInt(zSendTsplCommand ? 1 : 0);
            return true;
        }
    }

    boolean sendEscCommand(String str, byte[] bArr, ErrorListener errorListener) throws RemoteException;

    boolean sendTsplCommand(String str, byte[] bArr, ErrorListener errorListener) throws RemoteException;
}
