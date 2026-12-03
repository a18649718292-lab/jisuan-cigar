package com.dothantech.lpapi;

import android.bluetooth.BluetoothDevice;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.dothantech.b.b;
import com.dothantech.h.e;
import com.dothantech.printer.IDzPrinter;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LPAPI {
    protected final IAtBitmap mBitmap;
    protected final IDzPrinter mPrinter;

    public static class BarcodeType extends IAtBitmap.BarcodeType1D {
    }

    public interface Callback extends IDzPrinter.IDzPrinterCallback {
    }

    public interface FontStyle extends IAtBitmap.FontStyle {
    }

    public interface ItemAlignment extends IAtBitmap.ItemAlignment {
    }

    public interface OnConnectPrinterCallback {
        void onResult(boolean z);
    }

    public interface OnScanPrintersCallback {
        void onResult(List<String> list);
    }

    public interface PenAlignment extends IAtBitmap.PenAlignment {
    }

    public interface PrintParamName extends IDzPrinter.PrintParamName {
    }

    public interface PrintParamValue extends IDzPrinter.PrintParamValue {
    }

    private static int MM_2_01MM(double d) {
        return (int) (d * 100.0d);
    }

    public static class Factory {
        public static IDzPrinter.PrinterAddress getPrinterAddress(BluetoothDevice bluetoothDevice) {
            return b.c(bluetoothDevice);
        }

        public static boolean hasWaterMark(String str, byte[] bArr, int i) {
            return e.a(str, bArr, i);
        }

        public static LPAPI createInstance() {
            return createInstance(null);
        }

        public static LPAPI createInstance(Callback callback) {
            return createInstance(null, callback);
        }

        public static LPAPI createInstance(Bundle bundle, Callback callback) {
            return new LPAPI(null, bundle, callback);
        }
    }

    protected LPAPI() {
        this(null);
    }

    protected LPAPI(Callback callback) {
        this(null, callback);
    }

    protected LPAPI(IDzPrinter iDzPrinter, Callback callback) {
        this(iDzPrinter, null, callback);
    }

    protected LPAPI(IDzPrinter iDzPrinter, Bundle bundle, Callback callback) {
        com.dothantech.view.a.a();
        iDzPrinter = iDzPrinter == null ? IDzPrinter.Factory.getInstance(bundle) : iDzPrinter;
        this.mPrinter = iDzPrinter;
        IAtBitmap iAtBitmapCreateInstance = IAtBitmap.Factory.createInstance(iDzPrinter);
        this.mBitmap = iAtBitmapCreateInstance;
        if (bundle != null && bundle.containsKey(IDzPrinter.PrintParamName.PRINT_DPI)) {
            iAtBitmapCreateInstance.setDPI(bundle.getInt(IDzPrinter.PrintParamName.PRINT_DPI));
        }
        iDzPrinter.init(null, callback);
    }

    public void setPrinterConfigParams(Bundle bundle) {
        IDzPrinter iDzPrinter = this.mPrinter;
        if (iDzPrinter == null) {
            return;
        }
        iDzPrinter.setPrinterConfigParams(bundle);
    }

    public boolean discovery() {
        return this.mPrinter.discovery();
    }

    public void stopDiscovery() {
        this.mPrinter.cancel(131072);
    }

    public void scanPrinters(final OnScanPrintersCallback onScanPrintersCallback) {
        discovery();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.dothantech.lpapi.LPAPI.1
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList = new ArrayList();
                List<IDzPrinter.PrinterAddress> discoveriedPrinterAddresses = LPAPI.this.mPrinter.getDiscoveriedPrinterAddresses();
                if (discoveriedPrinterAddresses != null) {
                    for (IDzPrinter.PrinterAddress printerAddress : discoveriedPrinterAddresses) {
                        if (!TextUtils.isEmpty(printerAddress.shownName)) {
                            arrayList.add(printerAddress.shownName);
                        }
                    }
                }
                if (LPAPI.this.getPrinterState().group() == IDzPrinter.PrinterState.Connected.group()) {
                    arrayList.add(0, LPAPI.this.getPrinterName());
                }
                LPAPI.this.stopDiscovery();
                OnScanPrintersCallback onScanPrintersCallback2 = onScanPrintersCallback;
                if (onScanPrintersCallback2 != null) {
                    onScanPrintersCallback2.onResult(arrayList);
                }
            }
        }, 3000L);
    }

    public boolean isDeviceSupported(BluetoothDevice bluetoothDevice, String str) {
        return IDzPrinter.Factory.isPrinterSupported(bluetoothDevice, str);
    }

    @JavascriptInterface
    public boolean isPrinterSupported(String str, String str2) {
        return IDzPrinter.Factory.isPrinterSupported(str, str2);
    }

    @JavascriptInterface
    public String getAllPrinters(String str) {
        List<IDzPrinter.PrinterAddress> allPrinters = IDzPrinter.Factory.getAllPrinters(str);
        String str2 = "";
        if (allPrinters == null || allPrinters.isEmpty()) {
            return "";
        }
        Iterator<IDzPrinter.PrinterAddress> it = allPrinters.iterator();
        while (it.hasNext()) {
            str2 = str2 + "," + it.next().shownName;
        }
        return str2.substring(1);
    }

    public List<IDzPrinter.PrinterAddress> getAllPrinterAddresses(String str) {
        return IDzPrinter.Factory.getAllPrinters(str);
    }

    @JavascriptInterface
    public String getFirstPrinter(String str) {
        IDzPrinter.PrinterAddress firstPrinterAddress = getFirstPrinterAddress(str);
        return firstPrinterAddress == null ? "" : firstPrinterAddress.shownName;
    }

    public IDzPrinter.PrinterAddress getFirstPrinterAddress(String str) {
        IDzPrinter.PrinterAddress searchedFirstPrinterAddress = getSearchedFirstPrinterAddress(str);
        return searchedFirstPrinterAddress != null ? searchedFirstPrinterAddress : IDzPrinter.Factory.getFirstPrinter(str);
    }

    private IDzPrinter.PrinterAddress getSearchedFirstPrinterAddress(String str) {
        List<IDzPrinter.PrinterAddress> discoveriedPrinterAddresses = this.mPrinter.getDiscoveriedPrinterAddresses();
        if (discoveriedPrinterAddresses != null && discoveriedPrinterAddresses.size() != 0) {
            if (TextUtils.isEmpty(str)) {
                return discoveriedPrinterAddresses.get(0);
            }
            List listAsList = Arrays.asList(str.split(";"));
            for (IDzPrinter.PrinterAddress printerAddress : discoveriedPrinterAddresses) {
                if (printerAddress != null && listAsList.contains(printerAddress.shownName)) {
                    return printerAddress;
                }
            }
        }
        return null;
    }

    @JavascriptInterface
    public boolean openPrinter(String str) {
        IDzPrinter.PrinterAddress firstPrinterAddress = getFirstPrinterAddress(str);
        return firstPrinterAddress != null && this.mPrinter.connect(firstPrinterAddress);
    }

    @JavascriptInterface
    public void openPrinter(String str, final OnConnectPrinterCallback onConnectPrinterCallback) {
        IDzPrinter.PrinterAddress printerAddress;
        List<IDzPrinter.PrinterAddress> discoveriedPrinterAddresses = this.mPrinter.getDiscoveriedPrinterAddresses();
        if (discoveriedPrinterAddresses == null || discoveriedPrinterAddresses.size() == 0) {
            if (onConnectPrinterCallback != null) {
                onConnectPrinterCallback.onResult(false);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            printerAddress = discoveriedPrinterAddresses.get(0);
        } else {
            Iterator<IDzPrinter.PrinterAddress> it = discoveriedPrinterAddresses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    printerAddress = null;
                    break;
                }
                IDzPrinter.PrinterAddress next = it.next();
                if (next != null && str.equalsIgnoreCase(next.shownName)) {
                    printerAddress = next;
                    break;
                }
            }
        }
        if (printerAddress != null) {
            this.mPrinter.connect(printerAddress, new IDzPrinter.IActionCallback() { // from class: com.dothantech.lpapi.LPAPI.2
                @Override // com.dothantech.printer.IDzPrinter.IActionCallback
                public void onProgress(IDzPrinter.GeneralProgress generalProgress, Object obj) {
                    OnConnectPrinterCallback onConnectPrinterCallback2;
                    if (generalProgress == IDzPrinter.GeneralProgress.Success || generalProgress == IDzPrinter.GeneralProgress.Success2) {
                        OnConnectPrinterCallback onConnectPrinterCallback3 = onConnectPrinterCallback;
                        if (onConnectPrinterCallback3 != null) {
                            onConnectPrinterCallback3.onResult(true);
                            return;
                        }
                        return;
                    }
                    if ((generalProgress == IDzPrinter.GeneralProgress.Failed || generalProgress == IDzPrinter.GeneralProgress.Cancelled || generalProgress == IDzPrinter.GeneralProgress.Timeout) && (onConnectPrinterCallback2 = onConnectPrinterCallback) != null) {
                        onConnectPrinterCallback2.onResult(false);
                    }
                }
            });
        } else if (onConnectPrinterCallback != null) {
            onConnectPrinterCallback.onResult(false);
        }
    }

    public boolean openPrinter(BluetoothDevice bluetoothDevice) {
        return this.mPrinter.connect(bluetoothDevice);
    }

    public boolean openPrinterByAddress(IDzPrinter.PrinterAddress printerAddress) {
        return this.mPrinter.connect(printerAddress);
    }

    @JavascriptInterface
    public boolean openPrinterSync(String str) {
        IDzPrinter.PrinterAddress firstPrinterAddress = getFirstPrinterAddress(str);
        return firstPrinterAddress != null && this.mPrinter.connectSync(firstPrinterAddress);
    }

    public boolean openPrinterByAddressSync(IDzPrinter.PrinterAddress printerAddress) {
        return this.mPrinter.connectSync(printerAddress);
    }

    @JavascriptInterface
    public String getPrinterName() {
        IDzPrinter.PrinterInfo printerInfo = this.mPrinter.getPrinterInfo();
        return printerInfo == null ? "" : printerInfo.deviceName;
    }

    public IDzPrinter.PrinterInfo getPrinterInfo() {
        return this.mPrinter.getPrinterInfo();
    }

    public IDzPrinter.PrinterState getPrinterState() {
        return this.mPrinter.getPrinterState();
    }

    /* JADX INFO: renamed from: com.dothantech.lpapi.LPAPI$3, reason: invalid class name */
    /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$dothantech$printer$IDzPrinter$PrinterState;

        static {
            int[] iArr = new int[IDzPrinter.PrinterState.values().length];
            $SwitchMap$com$dothantech$printer$IDzPrinter$PrinterState = iArr;
            try {
                iArr[IDzPrinter.PrinterState.Disconnected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dothantech$printer$IDzPrinter$PrinterState[IDzPrinter.PrinterState.Connecting.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @JavascriptInterface
    public boolean isPrinterOpened() {
        int i = AnonymousClass3.$SwitchMap$com$dothantech$printer$IDzPrinter$PrinterState[this.mPrinter.getPrinterState().ordinal()];
        return (i == 1 || i == 2) ? false : true;
    }

    @JavascriptInterface
    public void cancel() {
        this.mPrinter.cancel();
    }

    @JavascriptInterface
    public void closePrinter() {
        this.mPrinter.disconnect();
    }

    @JavascriptInterface
    public boolean reopenPrinter() {
        return this.mPrinter.reconnect();
    }

    @JavascriptInterface
    public boolean reopenPrinterSync() {
        return this.mPrinter.reconnectSync();
    }

    @JavascriptInterface
    public void quit() {
        this.mPrinter.quit();
    }

    public void setPrintPageGapType(int i) {
        IDzPrinter.Factory.setPrintPageGapType(i);
    }

    public void setPrintPageGapLength(int i) {
        IDzPrinter.Factory.setPrintPageGapLength(i);
    }

    public void setPrintDarkness(int i) {
        IDzPrinter.Factory.setPrintDarkness(i);
    }

    public void setPrintSpeed(int i) {
        IDzPrinter.Factory.setPrintSpeed(i);
    }

    public boolean printBitmap(Bitmap bitmap, Bundle bundle) {
        return this.mPrinter.print(bitmap, bundle);
    }

    public boolean printATBitmap(IAtBitmap iAtBitmap, Bundle bundle) {
        return this.mPrinter.print(iAtBitmap, bundle);
    }

    public boolean waitPrinterState(IDzPrinter.PrinterState printerState, int i) {
        return this.mPrinter.waitPrinterState(printerState, i);
    }

    @JavascriptInterface
    public boolean startJob(double d, double d2, int i) {
        this.mBitmap.setItemOrientation(0);
        this.mBitmap.setItemHorizontalAlignment(0);
        this.mBitmap.setItemVerticalAlignment(0);
        this.mBitmap.setItemPenAlignment(0);
        return this.mBitmap.startJob(MM_2_01MM(d), MM_2_01MM(d2), 0, i, 1, null) == 0;
    }

    @JavascriptInterface
    public void abortJob() {
        this.mBitmap.abortJob();
    }

    @JavascriptInterface
    public boolean commitJob() {
        return commitJobWithParam(null);
    }

    public boolean commitJobWithParam(Bundle bundle) {
        this.mBitmap.endJob();
        return this.mPrinter.print(this.mBitmap, bundle);
    }

    @JavascriptInterface
    public boolean startPage() {
        return this.mBitmap.startPage() == 0;
    }

    @JavascriptInterface
    public void endPage() {
        this.mBitmap.endPage();
    }

    @JavascriptInterface
    public void endJob() {
        this.mBitmap.endJob();
    }

    public List<Bitmap> getJobPages() {
        return this.mBitmap.a();
    }

    @JavascriptInterface
    public void setDrawParam(String str, Object obj) {
        this.mBitmap.setDrawParam(str, obj);
    }

    @JavascriptInterface
    public int getItemOrientation() {
        return this.mBitmap.getItemOrientation();
    }

    @JavascriptInterface
    public void setItemOrientation(int i) {
        this.mBitmap.setItemOrientation(i);
    }

    @JavascriptInterface
    public int getItemHorizontalAlignment() {
        return this.mBitmap.getItemHorizontalAlignment();
    }

    @JavascriptInterface
    public void setItemHorizontalAlignment(int i) {
        this.mBitmap.setItemHorizontalAlignment(i);
    }

    @JavascriptInterface
    public int getItemVerticalAlignment() {
        return this.mBitmap.getItemVerticalAlignment();
    }

    @JavascriptInterface
    public void setItemVerticalAlignment(int i) {
        this.mBitmap.setItemVerticalAlignment(i);
    }

    @JavascriptInterface
    public int getItemPenAlignment() {
        return this.mBitmap.getItemPenAlignment();
    }

    @JavascriptInterface
    public void setItemPenAlignment(int i) {
        this.mBitmap.setItemPenAlignment(i);
    }

    @JavascriptInterface
    public void setBackground(int i) {
        this.mBitmap.setBackground(i);
    }

    @JavascriptInterface
    public boolean drawText(String str, double d, double d2, double d3, double d4, double d5) {
        return drawTextRegular(str, d, d2, d3, d4, d5, 0, 0.0f);
    }

    public boolean drawText(String str, double d, double d2, double d3, double d4, double d5, int i) {
        return drawTextRegular(str, d, d2, d3, d4, d5, i, 0.0f);
    }

    public boolean drawTextRegular(String str, double d, double d2, double d3, double d4, double d5, int i) {
        return drawTextRegular(str, d, d2, d3, d4, d5, i, 0.0f);
    }

    @JavascriptInterface
    public boolean drawTextRegular(String str, double d, double d2, double d3, double d4, double d5, int i, float f) {
        return this.mBitmap.drawText(str, MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), MM_2_01MM(d5), i, f) == 0;
    }

    @JavascriptInterface
    public boolean drawRichText(String str, double d, double d2, double d3, double d4, double d5, int i) {
        return this.mBitmap.drawRichText(str, MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), MM_2_01MM(d5), i) == 0;
    }

    @JavascriptInterface
    public boolean drawTextWithIndent(String str, double d, double d2, double d3, double d4, double d5, int i, float f) {
        return this.mBitmap.drawText(str, MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), MM_2_01MM(d5), i, f, true, true) == 0;
    }

    @JavascriptInterface
    public boolean drawTextWithScale(String str, double d, double d2, double d3, double d4, double d5, int i, float f, boolean z) {
        return this.mBitmap.drawText(str, MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), MM_2_01MM(d5), i, f, z, false) == 0;
    }

    @JavascriptInterface
    public double measureFontHeight(String str, double d, double d2, double d3, double d4, double d5, float f) {
        return ((double) this.mBitmap.measureFontHeight(str, MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), MM_2_01MM(d5), f)) / 100.0d;
    }

    @JavascriptInterface
    public boolean draw1DBarcode(String str, int i, double d, double d2, double d3, double d4, double d5) {
        return this.mBitmap.draw1DBarcode(str, i, MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), MM_2_01MM(d5)) == 0;
    }

    @JavascriptInterface
    public boolean draw2DQRCode(String str, double d, double d2, double d3) {
        return this.mBitmap.draw2DQRCode(str, MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d3)) == 0;
    }

    public boolean draw2DDataMatrix(String str, double d, double d2, double d3) {
        return this.mBitmap.draw2DDataMatrix(str, MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d3)) == 0;
    }

    @JavascriptInterface
    public boolean drawRectangle(double d, double d2, double d3, double d4, double d5) {
        return this.mBitmap.drawRectangle(MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), MM_2_01MM(d5)) == 0;
    }

    @JavascriptInterface
    public boolean fillRectangle(double d, double d2, double d3, double d4) {
        return this.mBitmap.drawFillRectangle(MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4)) == 0;
    }

    @JavascriptInterface
    public boolean drawRoundRectangle(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        return this.mBitmap.drawRoundRectangle(MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), MM_2_01MM(d5), MM_2_01MM(d6), MM_2_01MM(d7)) == 0;
    }

    @JavascriptInterface
    public boolean fillRoundRectangle(double d, double d2, double d3, double d4, double d5, double d6) {
        return this.mBitmap.drawFillRoundRectangle(MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), MM_2_01MM(d5), MM_2_01MM(d6)) == 0;
    }

    @JavascriptInterface
    public boolean drawEllipse(double d, double d2, double d3, double d4, double d5) {
        return this.mBitmap.drawEllipse(MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), MM_2_01MM(d5)) == 0;
    }

    @JavascriptInterface
    public boolean fillEllipse(double d, double d2, double d3, double d4) {
        return this.mBitmap.drawFillEllipse(MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4)) == 0;
    }

    @JavascriptInterface
    public boolean drawCircle(double d, double d2, double d3, double d4) {
        return this.mBitmap.drawEllipse(MM_2_01MM(d - d3), MM_2_01MM(d2 - d3), MM_2_01MM(d3 * 2.0d), MM_2_01MM(d4)) == 0;
    }

    @JavascriptInterface
    public boolean fillCircle(double d, double d2, double d3) {
        return this.mBitmap.drawFillEllipse(MM_2_01MM(d - d3), MM_2_01MM(d2 - d3), MM_2_01MM(d3 * 2.0d)) == 0;
    }

    @JavascriptInterface
    public boolean drawLine(double d, double d2, double d3, double d4, double d5) {
        return this.mBitmap.drawLine(MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), MM_2_01MM(d5)) == 0;
    }

    @JavascriptInterface
    public boolean drawDashLine(double d, double d2, double d3, double d4, double d5, double[] dArr, int i) {
        if (dArr == null) {
            return false;
        }
        int length = dArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = MM_2_01MM(dArr[i2]);
        }
        return this.mBitmap.drawDashLine(MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), MM_2_01MM(d5), iArr, i) == 0;
    }

    @JavascriptInterface
    public boolean drawDashLine2(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        return this.mBitmap.drawDashLine(MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), MM_2_01MM(d5), MM_2_01MM(d6), MM_2_01MM(d7)) == 0;
    }

    @JavascriptInterface
    public boolean drawDashLine4(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        return this.mBitmap.drawDashLine(MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), MM_2_01MM(d5), MM_2_01MM(d6), MM_2_01MM(d7), MM_2_01MM(d8), MM_2_01MM(d9)) == 0;
    }

    public boolean drawBitmap(Bitmap bitmap, double d, double d2, double d3, double d4) {
        return this.mBitmap.drawBitmap(bitmap, MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4)) == 0;
    }

    public boolean drawBitmapWithActualSize(Bitmap bitmap, double d, double d2) {
        return this.mBitmap.drawBitmap(bitmap, MM_2_01MM(d), MM_2_01MM(d2)) == 0;
    }

    public boolean drawBitmapWithThreshold(Bitmap bitmap, double d, double d2, double d3, double d4, int i) {
        return this.mBitmap.drawBitmap(bitmap, MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), i) == 0;
    }

    @JavascriptInterface
    public boolean drawBitmapStream(InputStream inputStream, double d, double d2, double d3, double d4) {
        return this.mBitmap.drawBitmap(inputStream, MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4)) == 0;
    }

    @JavascriptInterface
    public boolean drawBitmapStreamWithActualSize(InputStream inputStream, double d, double d2) {
        return this.mBitmap.drawBitmap(inputStream, MM_2_01MM(d), MM_2_01MM(d2)) == 0;
    }

    @JavascriptInterface
    public boolean drawBitmapStreamWithThreshold(InputStream inputStream, double d, double d2, double d3, double d4, int i) {
        return this.mBitmap.drawBitmap(inputStream, MM_2_01MM(d), MM_2_01MM(d2), MM_2_01MM(d3), MM_2_01MM(d4), i) == 0;
    }
}
