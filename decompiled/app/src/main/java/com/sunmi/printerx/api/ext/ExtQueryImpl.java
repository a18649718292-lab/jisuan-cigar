package com.sunmi.printerx.api.ext;

import android.os.RemoteException;
import com.sunmi.extprinterservice.ExtPrinterService;
import com.sunmi.printerx.SdkException;
import com.sunmi.printerx.api.QueryApi;
import com.sunmi.printerx.enums.AccessoryInfo;
import com.sunmi.printerx.enums.PrinterInfo;
import com.sunmi.printerx.enums.PrinterParam;
import com.sunmi.printerx.enums.PrinterType;
import com.sunmi.printerx.enums.Status;

/* JADX INFO: loaded from: classes2.dex */
public class ExtQueryImpl extends ExtImpl implements QueryApi {

    /* JADX INFO: renamed from: com.sunmi.printerx.api.ext.ExtQueryImpl$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$sunmi$printerx$enums$PrinterInfo;

        static {
            PrinterInfo.values();
            int[] iArr = new int[11];
            $SwitchMap$com$sunmi$printerx$enums$PrinterInfo = iArr;
            try {
                iArr[PrinterInfo.TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sunmi$printerx$enums$PrinterInfo[PrinterInfo.NAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sunmi$printerx$enums$PrinterInfo[PrinterInfo.PAPER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sunmi$printerx$enums$PrinterInfo[PrinterInfo.GRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public ExtQueryImpl(ExtPrinterService extPrinterService) {
        super(extPrinterService);
    }

    private Status transToStatus(int i) {
        if (i == -1) {
            return Status.OFFLINE;
        }
        if (i == 0) {
            return Status.READY;
        }
        if (i == 1) {
            return Status.ERR_COVER;
        }
        if (i == 2) {
            return Status.ERR_PAPER_OUT;
        }
        if (i != 3) {
            return i != 4 ? Status.UNKNOWN : Status.ERR_PRINTER_HOT;
        }
        return Status.WARN_THERMAL_PAPER;
    }

    @Override // com.sunmi.printerx.api.QueryApi
    public String getAccessoryInfo(AccessoryInfo accessoryInfo) throws SdkException {
        return "";
    }

    @Override // com.sunmi.printerx.api.QueryApi
    public String getInfo(PrinterInfo printerInfo) throws SdkException {
        if (ExtImpl.impl == null) {
            throw new SdkException(SdkException.NOT_CONNECT);
        }
        int iOrdinal = printerInfo.ordinal();
        if (iOrdinal == 1) {
            return "Sunmi Printer";
        }
        if (iOrdinal == 7) {
            return PrinterType.THERMAL.toString();
        }
        if (iOrdinal == 8) {
            return "576";
        }
        if (iOrdinal == 9) {
            return "false";
        }
        throw new SdkException(SdkException.NOT_READ);
    }

    @Override // com.sunmi.printerx.api.QueryApi
    public int getParam(PrinterParam printerParam) throws SdkException {
        return -1;
    }

    @Override // com.sunmi.printerx.api.QueryApi
    public Status getStatus() throws SdkException {
        ExtPrinterService extPrinterService = ExtImpl.impl;
        if (extPrinterService == null) {
            throw new SdkException(SdkException.NOT_CONNECT);
        }
        try {
            return transToStatus(extPrinterService.getPrinterStatus());
        } catch (RemoteException e) {
            throw new SdkException(e.getMessage());
        }
    }
}
