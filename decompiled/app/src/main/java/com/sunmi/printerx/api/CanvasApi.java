package com.sunmi.printerx.api;

import android.graphics.Bitmap;
import com.sunmi.printerx.SdkException;
import com.sunmi.printerx.style.AreaStyle;
import com.sunmi.printerx.style.BarcodeStyle;
import com.sunmi.printerx.style.BaseStyle;
import com.sunmi.printerx.style.BitmapStyle;
import com.sunmi.printerx.style.QrStyle;
import com.sunmi.printerx.style.TextStyle;

/* JADX INFO: loaded from: classes2.dex */
public interface CanvasApi {
    void initCanvas(BaseStyle baseStyle) throws SdkException;

    void printCanvas(int i, PrintResult printResult) throws SdkException;

    void renderArea(AreaStyle areaStyle) throws SdkException;

    void renderBarCode(String str, BarcodeStyle barcodeStyle) throws SdkException;

    void renderBitmap(Bitmap bitmap, BitmapStyle bitmapStyle) throws SdkException;

    void renderQrCode(String str, QrStyle qrStyle) throws SdkException;

    void renderText(String str, TextStyle textStyle) throws SdkException;
}
