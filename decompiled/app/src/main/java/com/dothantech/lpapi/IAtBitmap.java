package com.dothantech.lpapi;

import android.graphics.Bitmap;
import android.graphics.Point;
import com.dothantech.printer.IDzPrinter;
import com.dothantech.printer.z;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IAtBitmap extends z {

    public interface DrawParamName {
        public static final String ANTI_COLOR = "FONT_ANTI_COLOR";
        public static final String CHARACTER_SET = "CHARACTER_SET";
        public static final String ERROR_CORRECTION = "ERROR_CORRECTION";
        public static final String FONT_NAME = "FONT_NAME";
        public static final String FONT_WRAP = "FONT_WRAP";
        public static final String MARGIN = "MARGIN";
        public static final String QRCODE_VERSION = "QRCODE_VERSION";
    }

    public interface ErrorCorrectionLevel {
        public static final int H = 3;
        public static final int L = 0;
        public static final int M = 1;
        public static final int Q = 2;
    }

    public interface FontStyle {
        public static final int BOLD = 1;
        public static final int BOLDITALIC = 3;
        public static final int ITALIC = 2;
        public static final int REGULAR = 0;
        public static final int STRIKEOUT = 8;
        public static final int UNDERLINE = 4;
    }

    public interface ItemAlignment {
        public static final int BOTTOM = 2;
        public static final int CENTER = 1;
        public static final int FAR = 2;
        public static final int LEFT = 0;
        public static final int MIDDLE = 1;
        public static final int NEAR = 0;
        public static final int RIGHT = 2;
        public static final int SAMEASITEM = 3;
        public static final int TOP = 0;
    }

    public interface LabelScaleUnit {
        public static final int MM01 = 1;
        public static final int PIXEL = 0;
    }

    public interface PenAlignment {
        public static final int CENTER = 0;
        public static final int INSET = 1;
    }

    public interface ResultCode {
        public static final int INVALID_FILE = 7;
        public static final int NOPAGEDIMENSION = 6;
        public static final int NOPRINTDATA = 5;
        public static final int OK = 0;
        public static final int PARAM_ERROR = 1;
        public static final int PRINTDATANOTREADY = 8;
        public static final int SYSTEM_ERROR = 2;
    }

    int abortJob();

    int draw1DBarcode(String str, int i, int i2, int i3, int i4);

    int draw1DBarcode(String str, int i, int i2, int i3, int i4, int i5, int i6);

    int draw2DDataMatrix(String str, int i, int i2, int i3);

    int draw2DDataMatrix(String str, int i, int i2, int i3, int i4);

    int draw2DPdf417(String str, int i, int i2, int i3, int i4);

    int draw2DQRCode(String str, int i, int i2, int i3);

    int draw2DQRCode(String str, int i, int i2, int i3, int i4);

    int drawBitmap(Bitmap bitmap, int i, int i2);

    int drawBitmap(Bitmap bitmap, int i, int i2, int i3, int i4);

    int drawBitmap(Bitmap bitmap, int i, int i2, int i3, int i4, int i5);

    int drawBitmap(InputStream inputStream, int i, int i2);

    int drawBitmap(InputStream inputStream, int i, int i2, int i3, int i4);

    int drawBitmap(InputStream inputStream, int i, int i2, int i3, int i4, int i5);

    int drawDashLine(int i, int i2, int i3, int i4, int i5, int i6, int i7);

    int drawDashLine(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9);

    int drawDashLine(int i, int i2, int i3, int i4, int i5, int[] iArr, int i6);

    int drawEllipse(int i, int i2, int i3, int i4);

    int drawEllipse(int i, int i2, int i3, int i4, int i5);

    int drawFillEllipse(int i, int i2, int i3);

    int drawFillEllipse(int i, int i2, int i3, int i4);

    int drawFillRectangle(int i, int i2, int i3, int i4);

    int drawFillRoundRectangle(int i, int i2, int i3, int i4, int i5);

    int drawFillRoundRectangle(int i, int i2, int i3, int i4, int i5, int i6);

    int drawLine(int i, int i2, int i3, int i4, int i5);

    int drawRectangle(int i, int i2, int i3, int i4, int i5);

    int drawRichText(String str, int i, int i2, int i3, int i4, int i5, int i6);

    int drawRoundRectangle(int i, int i2, int i3, int i4, int i5, int i6);

    int drawRoundRectangle(int i, int i2, int i3, int i4, int i5, int i6, int i7);

    int drawText(String str, int i, int i2, int i3);

    int drawText(String str, int i, int i2, int i3, int i4);

    int drawText(String str, int i, int i2, int i3, int i4, int i5, int i6, float f);

    int drawText(String str, int i, int i2, int i3, int i4, int i5, int i6, float f, boolean z, boolean z2);

    int endJob();

    int endPage();

    int getItemHorizontalAlignment();

    int getItemOrientation();

    int getItemPenAlignment();

    int getItemVerticalAlignment();

    int getJobPages(List<Bitmap> list);

    Point getStrPrintSize(String str, int i, int i2);

    int measureFontHeight(String str, int i, int i2, int i3, int i4, int i5, float f);

    void setBackground(int i);

    void setDPI(int i);

    void setDrawParam(String str, Object obj);

    int setItemHorizontalAlignment(int i);

    int setItemOrientation(int i);

    int setItemPenAlignment(int i);

    int setItemVerticalAlignment(int i);

    int startJob(int i, int i2);

    int startJob(int i, int i2, int i3);

    int startJob(int i, int i2, int i3, int i4);

    int startJob(int i, int i2, int i3, int i4, int i5, String str);

    int startPage();

    public static class Factory {
        public static IAtBitmap createInstance() {
            return createInstance(IDzPrinter.Factory.getInstance());
        }

        public static IAtBitmap createInstance(IDzPrinter iDzPrinter) {
            return new a(iDzPrinter);
        }
    }

    public static class BarcodeType1D {
        public static final int AUTO = 60;
        public static final int CODABAR = 26;
        public static final int CODE128 = 28;
        public static final int CODE128_A = 61;
        public static final int CODE128_B = 62;
        public static final int CODE128_C = 63;
        public static final int CODE39 = 24;
        public static final int CODE93 = 27;
        public static final int EAN13 = 22;
        public static final int EAN8 = 23;
        public static final int ECODE39 = 30;
        public static final int ISBN = 29;
        public static final int ITF25 = 25;
        public static final int UPC_A = 20;
        public static final int UPC_E = 21;

        static com.dothantech.h.a getFormat(int i) {
            switch (i) {
                case 20:
                    return com.dothantech.h.a.UPC_A;
                case 21:
                    return com.dothantech.h.a.UPC_E;
                case 22:
                    return com.dothantech.h.a.EAN_13;
                case 23:
                    return com.dothantech.h.a.EAN_8;
                case 24:
                    return com.dothantech.h.a.CODE_39;
                case 25:
                    return com.dothantech.h.a.ITF;
                case 26:
                    return com.dothantech.h.a.CODABAR;
                case 27:
                    return com.dothantech.h.a.CODE_93;
                case 28:
                    break;
                case 29:
                    return com.dothantech.h.a.ISBN;
                case 30:
                    return com.dothantech.h.a.ECODE_39;
                default:
                    switch (i) {
                        case 61:
                        case 62:
                        case 63:
                            break;
                        default:
                            return null;
                    }
                    break;
            }
            return com.dothantech.h.a.CODE_128;
        }
    }
}
