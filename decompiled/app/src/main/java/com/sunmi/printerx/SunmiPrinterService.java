package com.sunmi.printerx;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.sunmi.printerx.utils.SystemPropertyUtil;
import com.sunmi.trans.TransBean;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public interface SunmiPrinterService extends IInterface {

    public static abstract class Stub extends Binder implements SunmiPrinterService {
        private static final String DESCRIPTOR = "woyou.aidlservice.jiuiv5.IWoyouService";
        public static final int TRANSACTION_autoOutPaper = 56;
        public static final int TRANSACTION_clearBuffer = 28;
        public static final int TRANSACTION_commitPrint = 22;
        public static final int TRANSACTION_commitPrinterBuffer = 23;
        public static final int TRANSACTION_commitPrinterBufferWithCallback = 29;
        public static final int TRANSACTION_cutPaper = 33;
        public static final int TRANSACTION_enterPrinterBuffer = 24;
        public static final int TRANSACTION_exitPrinterBuffer = 25;
        public static final int TRANSACTION_exitPrinterBufferWithCallback = 30;
        public static final int TRANSACTION_getCutPaperTimes = 34;
        public static final int TRANSACTION_getDrawerStatus = 51;
        public static final int TRANSACTION_getFirmwareStatus = 2;
        public static final int TRANSACTION_getFontName = 48;
        public static final int TRANSACTION_getForcedDouble = 43;
        public static final int TRANSACTION_getForcedRowHeight = 47;
        public static final int TRANSACTION_getOpenDrawerTimes = 36;
        public static final int TRANSACTION_getPrintedLength = 9;
        public static final int TRANSACTION_getPrinterBBMDistance = 41;
        public static final int TRANSACTION_getPrinterDensity = 54;
        public static final int TRANSACTION_getPrinterFactory = 27;
        public static final int TRANSACTION_getPrinterModal = 8;
        public static final int TRANSACTION_getPrinterMode = 40;
        public static final int TRANSACTION_getPrinterPaper = 50;
        public static final int TRANSACTION_getPrinterSerialNo = 6;
        public static final int TRANSACTION_getPrinterVersion = 7;
        public static final int TRANSACTION_getServiceVersion = 3;
        public static final int TRANSACTION_isForcedAntiWhite = 44;
        public static final int TRANSACTION_isForcedBold = 45;
        public static final int TRANSACTION_isForcedUnderline = 46;
        public static final int TRANSACTION_labelLocate = 58;
        public static final int TRANSACTION_labelOutput = 59;
        public static final int TRANSACTION_lineWrap = 10;
        public static final int TRANSACTION_openDrawer = 35;
        public static final int TRANSACTION_print2DCode = 55;
        public static final int TRANSACTION_printBarCode = 19;
        public static final int TRANSACTION_printBitmap = 18;
        public static final int TRANSACTION_printBitmapCustom = 42;
        public static final int TRANSACTION_printColumnsString = 31;
        public static final int TRANSACTION_printColumnsText = 17;
        public static final int TRANSACTION_printOriginalText = 21;
        public static final int TRANSACTION_printQRCode = 20;
        public static final int TRANSACTION_printText = 15;
        public static final int TRANSACTION_printTextWithFont = 16;
        public static final int TRANSACTION_printerInit = 4;
        public static final int TRANSACTION_printerSelfChecking = 5;
        public static final int TRANSACTION_sendLCDBitmap = 39;
        public static final int TRANSACTION_sendLCDCommand = 37;
        public static final int TRANSACTION_sendLCDDoubleString = 49;
        public static final int TRANSACTION_sendLCDFillString = 52;
        public static final int TRANSACTION_sendLCDMultiString = 53;
        public static final int TRANSACTION_sendLCDString = 38;
        public static final int TRANSACTION_sendRAWData = 11;
        public static final int TRANSACTION_setAlignment = 12;
        public static final int TRANSACTION_setFontName = 13;
        public static final int TRANSACTION_setFontSize = 14;
        public static final int TRANSACTION_setPrinterStyle = 57;
        public static final int TRANSACTION_tax = 26;
        public static final int TRANSACTION_updateFirmware = 1;
        public static final int TRANSACTION_updatePrinterState = 32;
        public static final int TRANSACTION_STOP = 9527;
        public static final int[][] TRANSCTION_DATASHEET = {new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, 5, TRANSACTION_STOP, 0, -9, -9, -9, -9, -9, -9, -9, TRANSACTION_STOP, -8, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, -14, -14, -13, -13, -12, -12}, new int[]{-1, 3, 3, 3, TRANSACTION_STOP, TRANSACTION_STOP, 8, 8, 1, 1, -10, -10, -10, -10, -3, -3, -3, -10, -10, TRANSACTION_STOP, -2, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, -10, -4, -10, -10, -10, -10, -10, -9, -9, TRANSACTION_STOP, TRANSACTION_STOP}, new int[]{0, 0, 0, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, -5, 7, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, 0, -15, -15, -15, -15, -15, -15, -15, TRANSACTION_STOP, -14, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, -20, -20, -19, -19, TRANSACTION_STOP, TRANSACTION_STOP}, new int[]{-1, 3, 3, 3, TRANSACTION_STOP, TRANSACTION_STOP, 5, 5, 1, 1, -10, -10, -10, -10, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, -10, -10, TRANSACTION_STOP, -6, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, TRANSACTION_STOP, -13, -13, TRANSACTION_STOP, TRANSACTION_STOP, -15, -15, TRANSACTION_STOP, -16, TRANSACTION_STOP, TRANSACTION_STOP}};

        public static class Proxy implements SunmiPrinterService {
            private static final String IP_INVALID_CALL = "invalid interface call temporarily";
            private static final String IP_MODEL_CALL = "this model does not support this method!";
            private static final String IP_SYSTEM_CALL = "only system calls are supported";
            private static final String IP_VERSION_CALL = "this version does not support this method!";
            private IBinder mRemote;
            private int[] transaction_table;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
                setTable();
            }

            private void setTable() {
                String upperCase = SystemPropertyUtil.getProperty("ro.sunmi.hardware", "").toUpperCase(Locale.ENGLISH);
                if (upperCase.contains("V2") || upperCase.contains("P2") || upperCase.contains("P1") || upperCase.contains("V1S") || "QBAO_H1".equals(upperCase)) {
                    this.transaction_table = Stub.TRANSCTION_DATASHEET[0];
                    return;
                }
                if (upperCase.contains("MINI") && (upperCase.contains("T1") || upperCase.contains("T2"))) {
                    this.transaction_table = Stub.TRANSCTION_DATASHEET[1];
                    return;
                }
                if (upperCase.contains("V1")) {
                    this.transaction_table = Stub.TRANSCTION_DATASHEET[2];
                    return;
                }
                if (upperCase.contains("T1") || upperCase.contains("T2") || upperCase.contains("S2")) {
                    this.transaction_table = Stub.TRANSCTION_DATASHEET[3];
                } else if (upperCase.equals("VSTC")) {
                    this.transaction_table = Stub.TRANSCTION_DATASHEET[0];
                } else {
                    this.transaction_table = Stub.TRANSCTION_DATASHEET[3];
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void autoOutPaper(ICallback iCallback) throws RemoteException {
                if (this.transaction_table[34] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[34] + 56, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void clearBuffer() throws RemoteException {
                if (this.transaction_table[5] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[5] + 28, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void commitPrint(TransBean[] transBeanArr, ICallback iCallback) throws RemoteException {
                if (this.transaction_table[19] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeTypedArray(transBeanArr, 0);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    if (!this.mRemote.transact(22, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void commitPrinterBuffer() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[0] + 23, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void commitPrinterBufferWithCallback(ICallback iCallback) throws RemoteException {
                if (this.transaction_table[6] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[6] + 29, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void cutPaper(ICallback iCallback) throws RemoteException {
                if (this.transaction_table[10] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[10] + 33, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void enterPrinterBuffer(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(this.transaction_table[1] + 24, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void exitPrinterBuffer(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(this.transaction_table[2] + 25, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void exitPrinterBufferWithCallback(boolean z, ICallback iCallback) throws RemoteException {
                if (this.transaction_table[6] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[7] + 30, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public int getCutPaperTimes() throws RemoteException {
                if (this.transaction_table[11] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[11] + 34, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public boolean getDrawerStatus() throws RemoteException {
                if (this.transaction_table[29] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[29] + 51, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public int getFirmwareStatus() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public int getFontName() throws RemoteException {
                if (this.transaction_table[26] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[26] + 48, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public int getForcedDouble() throws RemoteException {
                if (this.transaction_table[21] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[21] + 43, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public int getForcedRowHeight() throws RemoteException {
                if (this.transaction_table[25] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[25] + 47, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public int getOpenDrawerTimes() throws RemoteException {
                if (this.transaction_table[13] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[13] + 36, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void getPrintedLength(ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.dataAvail() == 4) {
                        int i = parcelObtain2.readInt();
                        if (iCallback != null && i != -1) {
                            iCallback.onReturnString(String.valueOf(i));
                        }
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public int getPrinterBBMDistance() throws RemoteException {
                if (this.transaction_table[18] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[18] + 41, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public int getPrinterDensity() throws RemoteException {
                if (this.transaction_table[32] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[32] + 54, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void getPrinterFactory(ICallback iCallback) throws RemoteException {
                if (this.transaction_table[4] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[4] + 27, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public String getPrinterModal() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public int getPrinterMode() throws RemoteException {
                if (this.transaction_table[17] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[17] + 40, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public int getPrinterPaper() throws RemoteException {
                if (this.transaction_table[28] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[28] + 50, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public String getPrinterSerialNo() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public String getPrinterVersion() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public String getServiceVersion() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public boolean isForcedAntiWhite() throws RemoteException {
                if (this.transaction_table[22] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[22] + 44, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public boolean isForcedBold() throws RemoteException {
                if (this.transaction_table[23] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[23] + 45, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public boolean isForcedUnderline() throws RemoteException {
                if (this.transaction_table[24] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[24] + 46, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void labelLocate() throws RemoteException {
                if (this.transaction_table[36] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[36] + 58, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void labelOutput() throws RemoteException {
                if (this.transaction_table[37] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[37] + 59, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void lineWrap(int i, ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void openDrawer(ICallback iCallback) throws RemoteException {
                if (this.transaction_table[12] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[12] + 35, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void print2DCode(String str, int i, int i2, int i3, ICallback iCallback) throws RemoteException {
                if (this.transaction_table[33] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[33] + 55, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void printBarCode(String str, int i, int i2, int i3, int i4, ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void printBitmap(Bitmap bitmap, ICallback iCallback) throws RemoteException {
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
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void printBitmapCustom(Bitmap bitmap, int i, ICallback iCallback) throws RemoteException {
                if (this.transaction_table[20] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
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
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[20] + 42, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void printColumnsString(String[] strArr, int[] iArr, int[] iArr2, ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeIntArray(iArr);
                    parcelObtain.writeIntArray(iArr2);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[8] + 31, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void printColumnsText(String[] strArr, int[] iArr, int[] iArr2, ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeIntArray(iArr);
                    parcelObtain.writeIntArray(iArr2);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void printOriginalText(String str, ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void printQRCode(String str, int i, int i2, ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void printText(String str, ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void printTextWithFont(String str, String str2, float f, ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeFloat(f);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void printerInit(ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void printerSelfChecking(ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain2.readException();
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void sendLCDBitmap(Bitmap bitmap, ILcdCallback iLcdCallback) throws RemoteException {
                if (this.transaction_table[16] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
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
                    parcelObtain.writeStrongBinder(iLcdCallback != null ? iLcdCallback.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[16] + 39, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void sendLCDCommand(int i) throws RemoteException {
                if (this.transaction_table[14] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(this.transaction_table[14] + 37, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void sendLCDDoubleString(String str, String str2, ILcdCallback iLcdCallback) throws RemoteException {
                if (this.transaction_table[27] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongBinder(iLcdCallback != null ? iLcdCallback.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[27] + 49, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void sendLCDFillString(String str, int i, boolean z, ILcdCallback iLcdCallback) throws RemoteException {
                if (this.transaction_table[30] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeStrongBinder(iLcdCallback != null ? iLcdCallback.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[30] + 52, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void sendLCDMultiString(String[] strArr, int[] iArr, ILcdCallback iLcdCallback) throws RemoteException {
                if (this.transaction_table[31] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeIntArray(iArr);
                    parcelObtain.writeStrongBinder(iLcdCallback != null ? iLcdCallback.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[31] + 53, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void sendLCDString(String str, ILcdCallback iLcdCallback) throws RemoteException {
                if (this.transaction_table[15] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iLcdCallback != null ? iLcdCallback.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[15] + 38, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void sendRAWData(byte[] bArr, ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void setAlignment(int i, ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void setFontName(String str, ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void setFontSize(float f, ICallback iCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeFloat(f);
                    parcelObtain.writeStrongBinder(iCallback != null ? iCallback.asBinder() : null);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void setPrinterStyle(int i, int i2) throws RemoteException {
                if (this.transaction_table[35] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(this.transaction_table[35] + 57, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void tax(byte[] bArr, ITax iTax) throws RemoteException {
                if (this.transaction_table[3] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeStrongBinder(iTax != null ? iTax.asBinder() : null);
                    if (!this.mRemote.transact(this.transaction_table[3] + 26, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public void updateFirmware() throws RemoteException {
                throw new RemoteException(IP_SYSTEM_CALL);
            }

            @Override // com.sunmi.printerx.SunmiPrinterService
            public int updatePrinterState() throws RemoteException {
                if (this.transaction_table[9] == 9527) {
                    throw new RemoteException(IP_MODEL_CALL);
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(this.transaction_table[9] + 32, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException(IP_VERSION_CALL);
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static SunmiPrinterService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof SunmiPrinterService)) ? new Proxy(iBinder) : (SunmiPrinterService) iInterfaceQueryLocalInterface;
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
                    updateFirmware();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    int firmwareStatus = getFirmwareStatus();
                    parcel2.writeNoException();
                    parcel2.writeInt(firmwareStatus);
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    String serviceVersion = getServiceVersion();
                    parcel2.writeNoException();
                    parcel2.writeString(serviceVersion);
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    printerInit(ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    printerSelfChecking(ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    String printerSerialNo = getPrinterSerialNo();
                    parcel2.writeNoException();
                    parcel2.writeString(printerSerialNo);
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    String printerVersion = getPrinterVersion();
                    parcel2.writeNoException();
                    parcel2.writeString(printerVersion);
                    return true;
                case 8:
                    parcel.enforceInterface(DESCRIPTOR);
                    String printerModal = getPrinterModal();
                    parcel2.writeNoException();
                    parcel2.writeString(printerModal);
                    return true;
                case 9:
                    parcel.enforceInterface(DESCRIPTOR);
                    getPrintedLength(ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(0);
                    return true;
                case 10:
                    parcel.enforceInterface(DESCRIPTOR);
                    lineWrap(parcel.readInt(), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendRAWData(parcel.createByteArray(), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface(DESCRIPTOR);
                    setAlignment(parcel.readInt(), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface(DESCRIPTOR);
                    setFontName(parcel.readString(), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface(DESCRIPTOR);
                    setFontSize(parcel.readFloat(), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface(DESCRIPTOR);
                    printText(parcel.readString(), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface(DESCRIPTOR);
                    printTextWithFont(parcel.readString(), parcel.readString(), parcel.readFloat(), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 17:
                    parcel.enforceInterface(DESCRIPTOR);
                    printColumnsText(parcel.createStringArray(), parcel.createIntArray(), parcel.createIntArray(), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface(DESCRIPTOR);
                    printBitmap(parcel.readInt() != 0 ? (Bitmap) Bitmap.CREATOR.createFromParcel(parcel) : null, ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 19:
                    parcel.enforceInterface(DESCRIPTOR);
                    printBarCode(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 20:
                    parcel.enforceInterface(DESCRIPTOR);
                    printQRCode(parcel.readString(), parcel.readInt(), parcel.readInt(), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 21:
                    parcel.enforceInterface(DESCRIPTOR);
                    printOriginalText(parcel.readString(), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 22:
                    parcel.enforceInterface(DESCRIPTOR);
                    commitPrint((TransBean[]) parcel.createTypedArray(TransBean.CREATOR), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 23:
                    parcel.enforceInterface(DESCRIPTOR);
                    commitPrinterBuffer();
                    parcel2.writeNoException();
                    return true;
                case 24:
                    parcel.enforceInterface(DESCRIPTOR);
                    enterPrinterBuffer(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 25:
                    parcel.enforceInterface(DESCRIPTOR);
                    exitPrinterBuffer(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 26:
                    parcel.enforceInterface(DESCRIPTOR);
                    tax(parcel.createByteArray(), ITax.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 27:
                    parcel.enforceInterface(DESCRIPTOR);
                    getPrinterFactory(ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 28:
                    parcel.enforceInterface(DESCRIPTOR);
                    clearBuffer();
                    parcel2.writeNoException();
                    return true;
                case 29:
                    parcel.enforceInterface(DESCRIPTOR);
                    commitPrinterBufferWithCallback(ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 30:
                    parcel.enforceInterface(DESCRIPTOR);
                    exitPrinterBufferWithCallback(parcel.readInt() != 0, ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 31:
                    parcel.enforceInterface(DESCRIPTOR);
                    printColumnsString(parcel.createStringArray(), parcel.createIntArray(), parcel.createIntArray(), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 32:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iUpdatePrinterState = updatePrinterState();
                    parcel2.writeNoException();
                    parcel2.writeInt(iUpdatePrinterState);
                    return true;
                case 33:
                    parcel.enforceInterface(DESCRIPTOR);
                    cutPaper(ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 34:
                    parcel.enforceInterface(DESCRIPTOR);
                    int cutPaperTimes = getCutPaperTimes();
                    parcel2.writeNoException();
                    parcel2.writeInt(cutPaperTimes);
                    return true;
                case 35:
                    parcel.enforceInterface(DESCRIPTOR);
                    openDrawer(ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 36:
                    parcel.enforceInterface(DESCRIPTOR);
                    int openDrawerTimes = getOpenDrawerTimes();
                    parcel2.writeNoException();
                    parcel2.writeInt(openDrawerTimes);
                    return true;
                case 37:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendLCDCommand(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 38:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendLCDString(parcel.readString(), ILcdCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 39:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendLCDBitmap(parcel.readInt() != 0 ? (Bitmap) Bitmap.CREATOR.createFromParcel(parcel) : null, ILcdCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 40:
                    parcel.enforceInterface(DESCRIPTOR);
                    int printerMode = getPrinterMode();
                    parcel2.writeNoException();
                    parcel2.writeInt(printerMode);
                    return true;
                case 41:
                    parcel.enforceInterface(DESCRIPTOR);
                    int printerBBMDistance = getPrinterBBMDistance();
                    parcel2.writeNoException();
                    parcel2.writeInt(printerBBMDistance);
                    return true;
                case 42:
                    parcel.enforceInterface(DESCRIPTOR);
                    printBitmapCustom(parcel.readInt() != 0 ? (Bitmap) Bitmap.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 43:
                    parcel.enforceInterface(DESCRIPTOR);
                    int forcedDouble = getForcedDouble();
                    parcel2.writeNoException();
                    parcel2.writeInt(forcedDouble);
                    return true;
                case 44:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsForcedAntiWhite = isForcedAntiWhite();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsForcedAntiWhite ? 1 : 0);
                    return true;
                case 45:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsForcedBold = isForcedBold();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsForcedBold ? 1 : 0);
                    return true;
                case 46:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsForcedUnderline = isForcedUnderline();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsForcedUnderline ? 1 : 0);
                    return true;
                case 47:
                    parcel.enforceInterface(DESCRIPTOR);
                    int forcedRowHeight = getForcedRowHeight();
                    parcel2.writeNoException();
                    parcel2.writeInt(forcedRowHeight);
                    return true;
                case 48:
                    parcel.enforceInterface(DESCRIPTOR);
                    int fontName = getFontName();
                    parcel2.writeNoException();
                    parcel2.writeInt(fontName);
                    return true;
                case 49:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendLCDDoubleString(parcel.readString(), parcel.readString(), ILcdCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 50:
                    parcel.enforceInterface(DESCRIPTOR);
                    int printerPaper = getPrinterPaper();
                    parcel2.writeNoException();
                    parcel2.writeInt(printerPaper);
                    return true;
                case 51:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean drawerStatus = getDrawerStatus();
                    parcel2.writeNoException();
                    parcel2.writeInt(drawerStatus ? 1 : 0);
                    return true;
                case 52:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendLCDFillString(parcel.readString(), parcel.readInt(), parcel.readInt() != 0, ILcdCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 53:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendLCDMultiString(parcel.createStringArray(), parcel.createIntArray(), ILcdCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 54:
                    parcel.enforceInterface(DESCRIPTOR);
                    int printerDensity = getPrinterDensity();
                    parcel2.writeNoException();
                    parcel2.writeInt(printerDensity);
                    return true;
                case 55:
                    parcel.enforceInterface(DESCRIPTOR);
                    print2DCode(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 56:
                    parcel.enforceInterface(DESCRIPTOR);
                    autoOutPaper(ICallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 57:
                    parcel.enforceInterface(DESCRIPTOR);
                    setPrinterStyle(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 58:
                    parcel.enforceInterface(DESCRIPTOR);
                    labelLocate();
                    parcel2.writeNoException();
                    return true;
                case 59:
                    parcel.enforceInterface(DESCRIPTOR);
                    labelOutput();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void autoOutPaper(ICallback iCallback) throws RemoteException;

    void clearBuffer() throws RemoteException;

    void commitPrint(TransBean[] transBeanArr, ICallback iCallback) throws RemoteException;

    void commitPrinterBuffer() throws RemoteException;

    void commitPrinterBufferWithCallback(ICallback iCallback) throws RemoteException;

    void cutPaper(ICallback iCallback) throws RemoteException;

    void enterPrinterBuffer(boolean z) throws RemoteException;

    void exitPrinterBuffer(boolean z) throws RemoteException;

    void exitPrinterBufferWithCallback(boolean z, ICallback iCallback) throws RemoteException;

    int getCutPaperTimes() throws RemoteException;

    boolean getDrawerStatus() throws RemoteException;

    int getFirmwareStatus() throws RemoteException;

    int getFontName() throws RemoteException;

    int getForcedDouble() throws RemoteException;

    int getForcedRowHeight() throws RemoteException;

    int getOpenDrawerTimes() throws RemoteException;

    void getPrintedLength(ICallback iCallback) throws RemoteException;

    int getPrinterBBMDistance() throws RemoteException;

    int getPrinterDensity() throws RemoteException;

    void getPrinterFactory(ICallback iCallback) throws RemoteException;

    String getPrinterModal() throws RemoteException;

    int getPrinterMode() throws RemoteException;

    int getPrinterPaper() throws RemoteException;

    String getPrinterSerialNo() throws RemoteException;

    String getPrinterVersion() throws RemoteException;

    String getServiceVersion() throws RemoteException;

    boolean isForcedAntiWhite() throws RemoteException;

    boolean isForcedBold() throws RemoteException;

    boolean isForcedUnderline() throws RemoteException;

    void labelLocate() throws RemoteException;

    void labelOutput() throws RemoteException;

    void lineWrap(int i, ICallback iCallback) throws RemoteException;

    void openDrawer(ICallback iCallback) throws RemoteException;

    void print2DCode(String str, int i, int i2, int i3, ICallback iCallback) throws RemoteException;

    void printBarCode(String str, int i, int i2, int i3, int i4, ICallback iCallback) throws RemoteException;

    void printBitmap(Bitmap bitmap, ICallback iCallback) throws RemoteException;

    void printBitmapCustom(Bitmap bitmap, int i, ICallback iCallback) throws RemoteException;

    void printColumnsString(String[] strArr, int[] iArr, int[] iArr2, ICallback iCallback) throws RemoteException;

    void printColumnsText(String[] strArr, int[] iArr, int[] iArr2, ICallback iCallback) throws RemoteException;

    void printOriginalText(String str, ICallback iCallback) throws RemoteException;

    void printQRCode(String str, int i, int i2, ICallback iCallback) throws RemoteException;

    void printText(String str, ICallback iCallback) throws RemoteException;

    void printTextWithFont(String str, String str2, float f, ICallback iCallback) throws RemoteException;

    void printerInit(ICallback iCallback) throws RemoteException;

    void printerSelfChecking(ICallback iCallback) throws RemoteException;

    void sendLCDBitmap(Bitmap bitmap, ILcdCallback iLcdCallback) throws RemoteException;

    void sendLCDCommand(int i) throws RemoteException;

    void sendLCDDoubleString(String str, String str2, ILcdCallback iLcdCallback) throws RemoteException;

    void sendLCDFillString(String str, int i, boolean z, ILcdCallback iLcdCallback) throws RemoteException;

    void sendLCDMultiString(String[] strArr, int[] iArr, ILcdCallback iLcdCallback) throws RemoteException;

    void sendLCDString(String str, ILcdCallback iLcdCallback) throws RemoteException;

    void sendRAWData(byte[] bArr, ICallback iCallback) throws RemoteException;

    void setAlignment(int i, ICallback iCallback) throws RemoteException;

    void setFontName(String str, ICallback iCallback) throws RemoteException;

    void setFontSize(float f, ICallback iCallback) throws RemoteException;

    void setPrinterStyle(int i, int i2) throws RemoteException;

    void tax(byte[] bArr, ITax iTax) throws RemoteException;

    void updateFirmware() throws RemoteException;

    int updatePrinterState() throws RemoteException;
}
