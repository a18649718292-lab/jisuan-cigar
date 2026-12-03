package com.sunmi.common;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.sunmi.render.format.BarcodeFormat;
import com.sunmi.render.format.BitmapFormat;
import com.sunmi.render.format.Format;
import com.sunmi.render.format.QrFormat;
import com.sunmi.render.format.TextFormat;

/* JADX INFO: loaded from: classes2.dex */
public interface FlowAidl extends IInterface {

    public static class Default implements FlowAidl {
        @Override // com.sunmi.common.FlowAidl
        public boolean addBarCode(String str, String str2, BarcodeFormat barcodeFormat, ErrorListener errorListener) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.FlowAidl
        public boolean addBitmap(String str, Bitmap bitmap, BitmapFormat bitmapFormat, ErrorListener errorListener) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.FlowAidl
        public boolean addDividingline(String str, int i, int i2, ErrorListener errorListener) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.FlowAidl
        public boolean addQrCode(String str, String str2, QrFormat qrFormat, ErrorListener errorListener) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.FlowAidl
        public boolean addText(String str, String str2, TextFormat textFormat, ErrorListener errorListener) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.FlowAidl
        public boolean addTexts(String str, String[] strArr, int[] iArr, TextFormat[] textFormatArr, ErrorListener errorListener) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.sunmi.common.FlowAidl
        public boolean autoOut(String str, ErrorListener errorListener) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.FlowAidl
        public boolean enableTransMode(String str, boolean z) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.FlowAidl
        public boolean initLine(String str, Format format, ErrorListener errorListener) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.FlowAidl
        public boolean transCommit(String str, ResultListener resultListener) throws RemoteException {
            return false;
        }
    }

    public static abstract class Stub extends Binder implements FlowAidl {
        private static final String DESCRIPTOR = "com.sunmi.common.FlowAidl";
        public static final int TRANSACTION_addBarCode = 4;
        public static final int TRANSACTION_addBitmap = 6;
        public static final int TRANSACTION_addDividingline = 7;
        public static final int TRANSACTION_addQrCode = 5;
        public static final int TRANSACTION_addText = 2;
        public static final int TRANSACTION_addTexts = 3;
        public static final int TRANSACTION_autoOut = 8;
        public static final int TRANSACTION_enableTransMode = 9;
        public static final int TRANSACTION_initLine = 1;
        public static final int TRANSACTION_transCommit = 10;

        public static class Proxy implements FlowAidl {
            public static FlowAidl sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.sunmi.common.FlowAidl
            public boolean addBarCode(String str, String str2, BarcodeFormat barcodeFormat, ErrorListener errorListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (barcodeFormat != null) {
                        parcelObtain.writeInt(1);
                        barcodeFormat.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(errorListener != null ? errorListener.asBinder() : null);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().addBarCode(str, str2, barcodeFormat, errorListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.FlowAidl
            public boolean addBitmap(String str, Bitmap bitmap, BitmapFormat bitmapFormat, ErrorListener errorListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (bitmap != null) {
                        parcelObtain.writeInt(1);
                        bitmap.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (bitmapFormat != null) {
                        parcelObtain.writeInt(1);
                        bitmapFormat.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(errorListener != null ? errorListener.asBinder() : null);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().addBitmap(str, bitmap, bitmapFormat, errorListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.FlowAidl
            public boolean addDividingline(String str, int i, int i2, ErrorListener errorListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeStrongBinder(errorListener != null ? errorListener.asBinder() : null);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().addDividingline(str, i, i2, errorListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.FlowAidl
            public boolean addQrCode(String str, String str2, QrFormat qrFormat, ErrorListener errorListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (qrFormat != null) {
                        parcelObtain.writeInt(1);
                        qrFormat.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(errorListener != null ? errorListener.asBinder() : null);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().addQrCode(str, str2, qrFormat, errorListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.FlowAidl
            public boolean addText(String str, String str2, TextFormat textFormat, ErrorListener errorListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (textFormat != null) {
                        parcelObtain.writeInt(1);
                        textFormat.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(errorListener != null ? errorListener.asBinder() : null);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().addText(str, str2, textFormat, errorListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.FlowAidl
            public boolean addTexts(String str, String[] strArr, int[] iArr, TextFormat[] textFormatArr, ErrorListener errorListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeIntArray(iArr);
                    parcelObtain.writeTypedArray(textFormatArr, 0);
                    parcelObtain.writeStrongBinder(errorListener != null ? errorListener.asBinder() : null);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().addTexts(str, strArr, iArr, textFormatArr, errorListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.sunmi.common.FlowAidl
            public boolean autoOut(String str, ErrorListener errorListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(errorListener != null ? errorListener.asBinder() : null);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().autoOut(str, errorListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.FlowAidl
            public boolean enableTransMode(String str, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().enableTransMode(str, z);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.sunmi.common.FlowAidl
            public boolean initLine(String str, Format format, ErrorListener errorListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (format != null) {
                        parcelObtain.writeInt(1);
                        format.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(errorListener != null ? errorListener.asBinder() : null);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().initLine(str, format, errorListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.FlowAidl
            public boolean transCommit(String str, ResultListener resultListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(resultListener != null ? resultListener.asBinder() : null);
                    if (!this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().transCommit(str, resultListener);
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

        public static FlowAidl asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof FlowAidl)) ? new Proxy(iBinder) : (FlowAidl) iInterfaceQueryLocalInterface;
        }

        public static FlowAidl getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(FlowAidl flowAidl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (flowAidl == null) {
                return false;
            }
            Proxy.sDefaultImpl = flowAidl;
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
                    boolean zInitLine = initLine(parcel.readString(), parcel.readInt() != 0 ? Format.CREATOR.createFromParcel(parcel) : null, ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zInitLine ? 1 : 0);
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zAddText = addText(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? TextFormat.CREATOR.createFromParcel(parcel) : null, ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zAddText ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zAddTexts = addTexts(parcel.readString(), parcel.createStringArray(), parcel.createIntArray(), (TextFormat[]) parcel.createTypedArray(TextFormat.CREATOR), ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zAddTexts ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zAddBarCode = addBarCode(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? BarcodeFormat.CREATOR.createFromParcel(parcel) : null, ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zAddBarCode ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zAddQrCode = addQrCode(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? QrFormat.CREATOR.createFromParcel(parcel) : null, ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zAddQrCode ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zAddBitmap = addBitmap(parcel.readString(), parcel.readInt() != 0 ? (Bitmap) Bitmap.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? BitmapFormat.CREATOR.createFromParcel(parcel) : null, ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zAddBitmap ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zAddDividingline = addDividingline(parcel.readString(), parcel.readInt(), parcel.readInt(), ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zAddDividingline ? 1 : 0);
                    return true;
                case 8:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zAutoOut = autoOut(parcel.readString(), ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zAutoOut ? 1 : 0);
                    return true;
                case 9:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zEnableTransMode = enableTransMode(parcel.readString(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    parcel2.writeInt(zEnableTransMode ? 1 : 0);
                    return true;
                case 10:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zTransCommit = transCommit(parcel.readString(), ResultListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zTransCommit ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    boolean addBarCode(String str, String str2, BarcodeFormat barcodeFormat, ErrorListener errorListener) throws RemoteException;

    boolean addBitmap(String str, Bitmap bitmap, BitmapFormat bitmapFormat, ErrorListener errorListener) throws RemoteException;

    boolean addDividingline(String str, int i, int i2, ErrorListener errorListener) throws RemoteException;

    boolean addQrCode(String str, String str2, QrFormat qrFormat, ErrorListener errorListener) throws RemoteException;

    boolean addText(String str, String str2, TextFormat textFormat, ErrorListener errorListener) throws RemoteException;

    boolean addTexts(String str, String[] strArr, int[] iArr, TextFormat[] textFormatArr, ErrorListener errorListener) throws RemoteException;

    boolean autoOut(String str, ErrorListener errorListener) throws RemoteException;

    boolean enableTransMode(String str, boolean z) throws RemoteException;

    boolean initLine(String str, Format format, ErrorListener errorListener) throws RemoteException;

    boolean transCommit(String str, ResultListener resultListener) throws RemoteException;
}
