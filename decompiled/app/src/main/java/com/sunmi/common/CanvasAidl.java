package com.sunmi.common;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.sunmi.render.format.AreaFormat;
import com.sunmi.render.format.BarcodeFormat;
import com.sunmi.render.format.BitmapFormat;
import com.sunmi.render.format.LabelFormat;
import com.sunmi.render.format.QrFormat;
import com.sunmi.render.format.TextFormat;

/* JADX INFO: loaded from: classes2.dex */
public interface CanvasAidl extends IInterface {

    public static class Default implements CanvasAidl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.sunmi.common.CanvasAidl
        public boolean initCanvas(String str, LabelFormat labelFormat, ErrorListener errorListener) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.CanvasAidl
        public boolean printCanvas(String str, int i, ResultListener resultListener) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.CanvasAidl
        public boolean renderArea(String str, AreaFormat areaFormat, ErrorListener errorListener) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.CanvasAidl
        public boolean renderBarCode(String str, String str2, BarcodeFormat barcodeFormat, ErrorListener errorListener) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.CanvasAidl
        public boolean renderBitmap(String str, Bitmap bitmap, BitmapFormat bitmapFormat, ErrorListener errorListener) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.CanvasAidl
        public boolean renderQrCode(String str, String str2, QrFormat qrFormat, ErrorListener errorListener) throws RemoteException {
            return false;
        }

        @Override // com.sunmi.common.CanvasAidl
        public boolean renderText(String str, String str2, TextFormat textFormat, ErrorListener errorListener) throws RemoteException {
            return false;
        }
    }

    public static abstract class Stub extends Binder implements CanvasAidl {
        private static final String DESCRIPTOR = "com.sunmi.common.CanvasAidl";
        public static final int TRANSACTION_initCanvas = 1;
        public static final int TRANSACTION_printCanvas = 7;
        public static final int TRANSACTION_renderArea = 6;
        public static final int TRANSACTION_renderBarCode = 3;
        public static final int TRANSACTION_renderBitmap = 5;
        public static final int TRANSACTION_renderQrCode = 4;
        public static final int TRANSACTION_renderText = 2;

        public static class Proxy implements CanvasAidl {
            public static CanvasAidl sDefaultImpl;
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

            @Override // com.sunmi.common.CanvasAidl
            public boolean initCanvas(String str, LabelFormat labelFormat, ErrorListener errorListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (labelFormat != null) {
                        parcelObtain.writeInt(1);
                        labelFormat.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(errorListener != null ? errorListener.asBinder() : null);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().initCanvas(str, labelFormat, errorListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.CanvasAidl
            public boolean printCanvas(String str, int i, ResultListener resultListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(resultListener != null ? resultListener.asBinder() : null);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().printCanvas(str, i, resultListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.CanvasAidl
            public boolean renderArea(String str, AreaFormat areaFormat, ErrorListener errorListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (areaFormat != null) {
                        parcelObtain.writeInt(1);
                        areaFormat.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(errorListener != null ? errorListener.asBinder() : null);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().renderArea(str, areaFormat, errorListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.CanvasAidl
            public boolean renderBarCode(String str, String str2, BarcodeFormat barcodeFormat, ErrorListener errorListener) throws RemoteException {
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
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().renderBarCode(str, str2, barcodeFormat, errorListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.CanvasAidl
            public boolean renderBitmap(String str, Bitmap bitmap, BitmapFormat bitmapFormat, ErrorListener errorListener) throws RemoteException {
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
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().renderBitmap(str, bitmap, bitmapFormat, errorListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.CanvasAidl
            public boolean renderQrCode(String str, String str2, QrFormat qrFormat, ErrorListener errorListener) throws RemoteException {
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
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().renderQrCode(str, str2, qrFormat, errorListener);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.common.CanvasAidl
            public boolean renderText(String str, String str2, TextFormat textFormat, ErrorListener errorListener) throws RemoteException {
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
                        return Stub.getDefaultImpl().renderText(str, str2, textFormat, errorListener);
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

        public static CanvasAidl asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof CanvasAidl)) ? new Proxy(iBinder) : (CanvasAidl) iInterfaceQueryLocalInterface;
        }

        public static CanvasAidl getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(CanvasAidl canvasAidl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (canvasAidl == null) {
                return false;
            }
            Proxy.sDefaultImpl = canvasAidl;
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
                    boolean zInitCanvas = initCanvas(parcel.readString(), parcel.readInt() != 0 ? LabelFormat.CREATOR.createFromParcel(parcel) : null, ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zInitCanvas ? 1 : 0);
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zRenderText = renderText(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? TextFormat.CREATOR.createFromParcel(parcel) : null, ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRenderText ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zRenderBarCode = renderBarCode(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? BarcodeFormat.CREATOR.createFromParcel(parcel) : null, ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRenderBarCode ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zRenderQrCode = renderQrCode(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? QrFormat.CREATOR.createFromParcel(parcel) : null, ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRenderQrCode ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zRenderBitmap = renderBitmap(parcel.readString(), parcel.readInt() != 0 ? (Bitmap) Bitmap.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? BitmapFormat.CREATOR.createFromParcel(parcel) : null, ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRenderBitmap ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zRenderArea = renderArea(parcel.readString(), parcel.readInt() != 0 ? AreaFormat.CREATOR.createFromParcel(parcel) : null, ErrorListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRenderArea ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zPrintCanvas = printCanvas(parcel.readString(), parcel.readInt(), ResultListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zPrintCanvas ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    boolean initCanvas(String str, LabelFormat labelFormat, ErrorListener errorListener) throws RemoteException;

    boolean printCanvas(String str, int i, ResultListener resultListener) throws RemoteException;

    boolean renderArea(String str, AreaFormat areaFormat, ErrorListener errorListener) throws RemoteException;

    boolean renderBarCode(String str, String str2, BarcodeFormat barcodeFormat, ErrorListener errorListener) throws RemoteException;

    boolean renderBitmap(String str, Bitmap bitmap, BitmapFormat bitmapFormat, ErrorListener errorListener) throws RemoteException;

    boolean renderQrCode(String str, String str2, QrFormat qrFormat, ErrorListener errorListener) throws RemoteException;

    boolean renderText(String str, String str2, TextFormat textFormat, ErrorListener errorListener) throws RemoteException;
}
