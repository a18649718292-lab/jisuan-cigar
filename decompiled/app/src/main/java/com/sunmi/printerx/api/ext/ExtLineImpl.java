package com.sunmi.printerx.api.ext;

import android.graphics.Bitmap;
import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.network.okhttp.PublicSuffixDatabase;
import com.sunmi.extprinterservice.ExtPrinterService;
import com.sunmi.printerx.SdkException;
import com.sunmi.printerx.api.LineApi;
import com.sunmi.printerx.api.PrintResult;
import com.sunmi.printerx.enums.DividingLine;
import com.sunmi.printerx.style.BarcodeStyle;
import com.sunmi.printerx.style.BaseStyle;
import com.sunmi.printerx.style.BitmapStyle;
import com.sunmi.printerx.style.QrStyle;
import com.sunmi.printerx.style.TextStyle;
import com.sunmi.printerx.utils.BitmapUtils;
import com.sunmi.printerx.utils.Logger;
import com.sunmi.render.format.Format;

/* JADX INFO: loaded from: classes2.dex */
public class ExtLineImpl extends ExtImpl implements LineApi {
    private int alignCache;

    /* JADX INFO: renamed from: com.sunmi.printerx.api.ext.ExtLineImpl$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$sunmi$printerx$enums$DividingLine;

        static {
            DividingLine.values();
            int[] iArr = new int[3];
            $SwitchMap$com$sunmi$printerx$enums$DividingLine = iArr;
            try {
                iArr[DividingLine.EMPTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sunmi$printerx$enums$DividingLine[DividingLine.SOLID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sunmi$printerx$enums$DividingLine[DividingLine.DOTTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ExtLineImpl(ExtPrinterService extPrinterService) {
        super(extPrinterService);
    }

    @Override // com.sunmi.printerx.api.LineApi
    public void addText(String str, TextStyle textStyle) throws SdkException {
        if (ExtImpl.impl == null) {
            throw new SdkException(SdkException.NOT_CONNECT);
        }
        try {
            int i = textStyle.format().textWidthRatio * 16;
            int i2 = textStyle.format().textHeightRatio;
            ExtImpl.impl.sendRawData(textStyle.format().xOffset > 0 ? new byte[]{27, 92, (byte) (textStyle.format().xOffset & 255), (byte) ((textStyle.format().xOffset >> 8) & 255), 29, PublicSuffixDatabase.i, (byte) (i + i2), 27, 32, (byte) textStyle.format().textSpace, 28, 45, textStyle.format().enUnderline ? (byte) 1 : (byte) 0, 29, 66, textStyle.format().enAntiColor ? (byte) 1 : (byte) 0, 27, 69, textStyle.format().enBold ? (byte) 1 : (byte) 0} : new byte[]{29, PublicSuffixDatabase.i, (byte) (i + i2), 27, 32, (byte) textStyle.format().textSpace, 28, 45, textStyle.format().enUnderline ? (byte) 1 : (byte) 0, 29, 66, textStyle.format().enAntiColor ? (byte) 1 : (byte) 0, 27, 69, textStyle.format().enBold ? (byte) 1 : (byte) 0});
            ExtImpl.impl.printText(str);
        } catch (RemoteException e) {
            Logger.e(e.getMessage());
        }
    }

    @Override // com.sunmi.printerx.api.LineApi
    public void autoOut() throws SdkException {
        ExtPrinterService extPrinterService = ExtImpl.impl;
        if (extPrinterService == null) {
            throw new SdkException(SdkException.NOT_CONNECT);
        }
        try {
            extPrinterService.cutPaper(2, 0);
        } catch (RemoteException e) {
            Logger.e(e.getMessage());
        }
    }

    @Override // com.sunmi.printerx.api.LineApi
    public void enableTransMode(boolean z) throws SdkException {
        ExtPrinterService extPrinterService = ExtImpl.impl;
        if (extPrinterService == null) {
            throw new SdkException(SdkException.NOT_CONNECT);
        }
        try {
            if (z) {
                extPrinterService.startTransBuffer();
            } else {
                extPrinterService.endTransBuffer();
            }
        } catch (RemoteException e) {
            Logger.e(e.getMessage());
        }
    }

    @Override // com.sunmi.printerx.api.LineApi
    public void initLine(BaseStyle baseStyle) throws SdkException {
        ExtPrinterService extPrinterService = ExtImpl.impl;
        if (extPrinterService == null) {
            throw new SdkException(SdkException.NOT_CONNECT);
        }
        try {
            extPrinterService.printerInit();
            Format format = baseStyle.format();
            int i = format.align;
            if (i > 0) {
                ExtImpl.impl.setAlignMode(i - 1);
                this.alignCache = format.align;
            } else {
                this.alignCache = 1;
            }
            int i2 = format.height;
            if (i2 >= 0) {
                ExtImpl.impl.sendRawData(new byte[]{27, 51, (byte) i2});
            }
            int i3 = format.xOffset;
            if (i3 > 0) {
                ExtImpl.impl.sendRawData(new byte[]{29, 76, (byte) (i3 & 255), (byte) ((i3 >> 8) & 255)});
            }
            int i4 = format.width;
            if (i4 > 0) {
                ExtImpl.impl.sendRawData(new byte[]{29, 87, (byte) (i4 & 255), (byte) ((i4 >> 8) & 255)});
            }
        } catch (RemoteException e) {
            Logger.e(e.getMessage());
        }
    }

    @Override // com.sunmi.printerx.api.LineApi
    public void printBarCode(String str, BarcodeStyle barcodeStyle) throws SdkException {
        if (ExtImpl.impl == null) {
            throw new SdkException(SdkException.NOT_CONNECT);
        }
        try {
            if (barcodeStyle.format().align > 0) {
                ExtImpl.impl.setAlignMode(barcodeStyle.format().align - 1);
            }
            ExtImpl.impl.printBarCode(str, barcodeStyle.format().symbology, barcodeStyle.format().dotWidth, barcodeStyle.format().barHeight, barcodeStyle.format().readable);
            int i = this.alignCache;
            if (i > 0) {
                ExtImpl.impl.setAlignMode(i - 1);
            }
        } catch (RemoteException e) {
            Logger.e(e.getMessage());
        }
    }

    @Override // com.sunmi.printerx.api.LineApi
    public void printBitmap(Bitmap bitmap, BitmapStyle bitmapStyle) throws SdkException {
        if (ExtImpl.impl == null) {
            throw new SdkException(SdkException.NOT_CONNECT);
        }
        try {
            if (bitmapStyle.format().align > 0) {
                ExtImpl.impl.setAlignMode(bitmapStyle.format().align - 1);
            }
            int width = bitmapStyle.format().width;
            int height = bitmapStyle.format().height;
            if (width > 0 || height > 0) {
                if (width <= 0) {
                    width = bitmap.getWidth();
                }
                if (height <= 0) {
                    height = bitmap.getHeight();
                }
                bitmap = BitmapUtils.scale(bitmap, width, height);
            }
            ExtImpl.impl.printBitmap(bitmap, 0);
            int i = this.alignCache;
            if (i > 0) {
                ExtImpl.impl.setAlignMode(i - 1);
            }
        } catch (RemoteException e) {
            Logger.e(e.getMessage());
        }
    }

    @Override // com.sunmi.printerx.api.LineApi
    public void printDividingLine(DividingLine dividingLine, int i) throws SdkException {
        if (ExtImpl.impl == null) {
            throw new SdkException(SdkException.NOT_CONNECT);
        }
        if (i <= 0) {
            throw new SdkException(SdkException.NOT_PARAM + i);
        }
        try {
            int iOrdinal = dividingLine.ordinal();
            if (iOrdinal == 0) {
                ExtImpl.impl.sendRawData(new byte[]{27, 74, (byte) i});
            } else if (iOrdinal == 1) {
                ExtImpl.impl.sendRawData(BitmapUtils.getSolid(72, i));
            } else if (iOrdinal == 2) {
                ExtImpl.impl.sendRawData(BitmapUtils.getDotted(72, i));
            }
        } catch (RemoteException e) {
            Logger.e(e.getMessage());
        }
    }

    @Override // com.sunmi.printerx.api.LineApi
    public void printQrCode(String str, QrStyle qrStyle) throws SdkException {
        if (ExtImpl.impl == null) {
            throw new SdkException(SdkException.NOT_CONNECT);
        }
        try {
            if (qrStyle.format().align > 0) {
                ExtImpl.impl.setAlignMode(qrStyle.format().align - 1);
            }
            ExtImpl.impl.printQrCode(str, qrStyle.format().dotSize, qrStyle.format().errorLevel);
            int i = this.alignCache;
            if (i > 0) {
                ExtImpl.impl.setAlignMode(i - 1);
            }
        } catch (RemoteException e) {
            Logger.e(e.getMessage());
        }
    }

    @Override // com.sunmi.printerx.api.LineApi
    public void printText(String str, TextStyle textStyle) throws SdkException {
        if (!TextUtils.isEmpty(str) && !str.endsWith("\n")) {
            str = str + "\n";
        }
        addText(str, textStyle);
    }

    @Override // com.sunmi.printerx.api.LineApi
    public void printTexts(String[] strArr, int[] iArr, TextStyle[] textStyleArr) throws SdkException {
        if (ExtImpl.impl == null) {
            throw new SdkException(SdkException.NOT_CONNECT);
        }
        try {
            int length = iArr.length;
            int[] iArr2 = new int[length];
            int i = 0;
            for (int i2 : iArr) {
                i += i2;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = (iArr[i4] * 48) / i;
                iArr2[i4] = i5;
                if (i5 == 0) {
                    iArr2[i4] = 1;
                }
                i3 += iArr2[i4];
            }
            if (48 > i3) {
                int i6 = length - 1;
                iArr2[i6] = iArr2[i6] + (48 - i3);
            }
            int length2 = textStyleArr.length;
            int[] iArr3 = new int[length2];
            for (int i7 = 0; i7 < length2; i7++) {
                if (textStyleArr[i7].format().align > 0) {
                    iArr3[i7] = textStyleArr[i7].format().align - 1;
                } else {
                    iArr3[i7] = textStyleArr[i7].format().align;
                }
            }
            ExtImpl.impl.printerInit();
            ExtImpl.impl.printColumnsText(strArr, iArr2, iArr3);
        } catch (RemoteException e) {
            Logger.e(e.getMessage());
        }
    }

    @Override // com.sunmi.printerx.api.LineApi
    public void printTrans(PrintResult printResult) throws SdkException {
        ExtPrinterService extPrinterService = ExtImpl.impl;
        if (extPrinterService == null) {
            throw new SdkException(SdkException.NOT_CONNECT);
        }
        try {
            boolean zEndTransBuffer = extPrinterService.endTransBuffer();
            if (printResult != null) {
                printResult.onResult(zEndTransBuffer ? 0 : -1, "");
            }
        } catch (RemoteException e) {
            Logger.e(e.getMessage());
        }
    }
}
