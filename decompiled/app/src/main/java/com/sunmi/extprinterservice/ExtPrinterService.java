package com.sunmi.extprinterservice;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface ExtPrinterService extends IInterface {

    public static class Default implements ExtPrinterService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int cutPaper(int i, int i2) throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public boolean endTransBuffer() throws RemoteException {
            return false;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int flush() throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int getPrinterStatus() throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int lineWrap(int i) throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public void openDrawer() throws RemoteException {
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int pixelWrap(int i) throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int printBarCode(String str, int i, int i2, int i3, int i4) throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int printBitmap(Bitmap bitmap, int i) throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int printColumnsText(String[] strArr, int[] iArr, int[] iArr2) throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int printQrCode(String str, int i, int i2) throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int printText(String str) throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int printerInit() throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int sendRawData(byte[] bArr) throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int setAlignMode(int i) throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int setFontZoom(int i, int i2) throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int setHorizontalTab(int[] iArr) throws RemoteException {
            return 0;
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public void startTransBuffer() throws RemoteException {
        }

        @Override // com.sunmi.extprinterservice.ExtPrinterService
        public int tab() throws RemoteException {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements ExtPrinterService {
        private static final String DESCRIPTOR = "com.sunmi.extprinterservice.ExtPrinterService";
        public static final int TRANSACTION_cutPaper = 14;
        public static final int TRANSACTION_endTransBuffer = 19;
        public static final int TRANSACTION_flush = 6;
        public static final int TRANSACTION_getPrinterStatus = 3;
        public static final int TRANSACTION_lineWrap = 4;
        public static final int TRANSACTION_openDrawer = 17;
        public static final int TRANSACTION_pixelWrap = 5;
        public static final int TRANSACTION_printBarCode = 9;
        public static final int TRANSACTION_printBitmap = 11;
        public static final int TRANSACTION_printColumnsText = 16;
        public static final int TRANSACTION_printQrCode = 10;
        public static final int TRANSACTION_printText = 8;
        public static final int TRANSACTION_printerInit = 2;
        public static final int TRANSACTION_sendRawData = 1;
        public static final int TRANSACTION_setAlignMode = 13;
        public static final int TRANSACTION_setFontZoom = 15;
        public static final int TRANSACTION_setHorizontalTab = 12;
        public static final int TRANSACTION_startTransBuffer = 18;
        public static final int TRANSACTION_tab = 7;

        public static class Proxy implements ExtPrinterService {
            public static ExtPrinterService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int cutPaper(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(14, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().cutPaper(i, i2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public boolean endTransBuffer() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(19, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().endTransBuffer();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int flush() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().flush();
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

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int getPrinterStatus() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getPrinterStatus();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int lineWrap(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().lineWrap(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public void openDrawer() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(17, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().openDrawer();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int pixelWrap(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().pixelWrap(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int printBarCode(String str, int i, int i2, int i3, int i4) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    if (!this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().printBarCode(str, i, i2, i3, i4);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int printBitmap(Bitmap bitmap, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (bitmap != null) {
                        parcelObtain.writeInt(1);
                        bitmap.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().printBitmap(bitmap, i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int printColumnsText(String[] strArr, int[] iArr, int[] iArr2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeIntArray(iArr);
                    parcelObtain.writeIntArray(iArr2);
                    if (!this.mRemote.transact(16, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().printColumnsText(strArr, iArr, iArr2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int printQrCode(String str, int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().printQrCode(str, i, i2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int printText(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().printText(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int printerInit() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().printerInit();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int sendRawData(byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().sendRawData(bArr);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int setAlignMode(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(13, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setAlignMode(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int setFontZoom(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(15, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setFontZoom(i, i2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int setHorizontalTab(int[] iArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeIntArray(iArr);
                    if (!this.mRemote.transact(12, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setHorizontalTab(iArr);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public void startTransBuffer() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(18, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startTransBuffer();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.extprinterservice.ExtPrinterService
            public int tab() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().tab();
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

        public static ExtPrinterService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ExtPrinterService)) ? new Proxy(iBinder) : (ExtPrinterService) iInterfaceQueryLocalInterface;
        }

        public static ExtPrinterService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ExtPrinterService extPrinterService) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (extPrinterService == null) {
                return false;
            }
            Proxy.sDefaultImpl = extPrinterService;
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
            switch (i) {
                case 1:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iSendRawData = sendRawData(parcel.createByteArray());
                    parcel2.writeNoException();
                    parcel2.writeInt(iSendRawData);
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iPrinterInit = printerInit();
                    parcel2.writeNoException();
                    parcel2.writeInt(iPrinterInit);
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    int printerStatus = getPrinterStatus();
                    parcel2.writeNoException();
                    parcel2.writeInt(printerStatus);
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iLineWrap = lineWrap(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iLineWrap);
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iPixelWrap = pixelWrap(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iPixelWrap);
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iFlush = flush();
                    parcel2.writeNoException();
                    parcel2.writeInt(iFlush);
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iTab = tab();
                    parcel2.writeNoException();
                    parcel2.writeInt(iTab);
                    return true;
                case 8:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iPrintText = printText(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iPrintText);
                    return true;
                case 9:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iPrintBarCode = printBarCode(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iPrintBarCode);
                    return true;
                case 10:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iPrintQrCode = printQrCode(parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iPrintQrCode);
                    return true;
                case 11:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iPrintBitmap = printBitmap(parcel.readInt() != 0 ? (Bitmap) Bitmap.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iPrintBitmap);
                    return true;
                case 12:
                    parcel.enforceInterface(DESCRIPTOR);
                    int horizontalTab = setHorizontalTab(parcel.createIntArray());
                    parcel2.writeNoException();
                    parcel2.writeInt(horizontalTab);
                    return true;
                case 13:
                    parcel.enforceInterface(DESCRIPTOR);
                    int alignMode = setAlignMode(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(alignMode);
                    return true;
                case 14:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iCutPaper = cutPaper(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iCutPaper);
                    return true;
                case 15:
                    parcel.enforceInterface(DESCRIPTOR);
                    int fontZoom = setFontZoom(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(fontZoom);
                    return true;
                case 16:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iPrintColumnsText = printColumnsText(parcel.createStringArray(), parcel.createIntArray(), parcel.createIntArray());
                    parcel2.writeNoException();
                    parcel2.writeInt(iPrintColumnsText);
                    return true;
                case 17:
                    parcel.enforceInterface(DESCRIPTOR);
                    openDrawer();
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface(DESCRIPTOR);
                    startTransBuffer();
                    parcel2.writeNoException();
                    return true;
                case 19:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zEndTransBuffer = endTransBuffer();
                    parcel2.writeNoException();
                    parcel2.writeInt(zEndTransBuffer ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    int cutPaper(int i, int i2) throws RemoteException;

    boolean endTransBuffer() throws RemoteException;

    int flush() throws RemoteException;

    int getPrinterStatus() throws RemoteException;

    int lineWrap(int i) throws RemoteException;

    void openDrawer() throws RemoteException;

    int pixelWrap(int i) throws RemoteException;

    int printBarCode(String str, int i, int i2, int i3, int i4) throws RemoteException;

    int printBitmap(Bitmap bitmap, int i) throws RemoteException;

    int printColumnsText(String[] strArr, int[] iArr, int[] iArr2) throws RemoteException;

    int printQrCode(String str, int i, int i2) throws RemoteException;

    int printText(String str) throws RemoteException;

    int printerInit() throws RemoteException;

    int sendRawData(byte[] bArr) throws RemoteException;

    int setAlignMode(int i) throws RemoteException;

    int setFontZoom(int i, int i2) throws RemoteException;

    int setHorizontalTab(int[] iArr) throws RemoteException;

    void startTransBuffer() throws RemoteException;

    int tab() throws RemoteException;
}
