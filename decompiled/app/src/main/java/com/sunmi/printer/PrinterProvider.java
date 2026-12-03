package com.sunmi.printer;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface PrinterProvider extends IInterface {

    public static class Default implements PrinterProvider {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.sunmi.printer.PrinterProvider
        public IBinder provider(String str, String str2) throws RemoteException {
            return null;
        }

        @Override // com.sunmi.printer.PrinterProvider
        public List<String> queryOnlinePrinter() throws RemoteException {
            return null;
        }

        @Override // com.sunmi.printer.PrinterProvider
        public void registerListen(IQueryPrinter iQueryPrinter) throws RemoteException {
        }

        @Override // com.sunmi.printer.PrinterProvider
        public void unRegisterListen(IQueryPrinter iQueryPrinter) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements PrinterProvider {
        private static final String DESCRIPTOR = "com.sunmi.printer.PrinterProvider";
        public static final int TRANSACTION_provider = 2;
        public static final int TRANSACTION_queryOnlinePrinter = 1;
        public static final int TRANSACTION_registerListen = 3;
        public static final int TRANSACTION_unRegisterListen = 4;

        public static class Proxy implements PrinterProvider {
            public static PrinterProvider sDefaultImpl;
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

            @Override // com.sunmi.printer.PrinterProvider
            public IBinder provider(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().provider(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readStrongBinder();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printer.PrinterProvider
            public List<String> queryOnlinePrinter() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().queryOnlinePrinter();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printer.PrinterProvider
            public void registerListen(IQueryPrinter iQueryPrinter) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iQueryPrinter != null ? iQueryPrinter.asBinder() : null);
                    if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerListen(iQueryPrinter);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printer.PrinterProvider
            public void unRegisterListen(IQueryPrinter iQueryPrinter) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iQueryPrinter != null ? iQueryPrinter.asBinder() : null);
                    if (this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unRegisterListen(iQueryPrinter);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static PrinterProvider asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof PrinterProvider)) ? new Proxy(iBinder) : (PrinterProvider) iInterfaceQueryLocalInterface;
        }

        public static PrinterProvider getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(PrinterProvider printerProvider) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (printerProvider == null) {
                return false;
            }
            Proxy.sDefaultImpl = printerProvider;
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
                List<String> listQueryOnlinePrinter = queryOnlinePrinter();
                parcel2.writeNoException();
                parcel2.writeStringList(listQueryOnlinePrinter);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                IBinder iBinderProvider = provider(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStrongBinder(iBinderProvider);
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                registerListen(IQueryPrinter.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i != 4) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(DESCRIPTOR);
            unRegisterListen(IQueryPrinter.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }
    }

    IBinder provider(String str, String str2) throws RemoteException;

    List<String> queryOnlinePrinter() throws RemoteException;

    void registerListen(IQueryPrinter iQueryPrinter) throws RemoteException;

    void unRegisterListen(IQueryPrinter iQueryPrinter) throws RemoteException;
}
