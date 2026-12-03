package com.sunmi.printerx.style;

import com.sunmi.printerx.enums.Align;
import com.sunmi.printerx.enums.HumanReadable;
import com.sunmi.printerx.enums.Rotate;
import com.sunmi.printerx.enums.Symbology;
import com.sunmi.render.format.BarcodeFormat;

/* JADX INFO: loaded from: classes2.dex */
public class BarcodeStyle {
    private final BarcodeFormat barcodeFormat;

    private BarcodeStyle() {
        BarcodeFormat barcodeFormat = new BarcodeFormat();
        this.barcodeFormat = barcodeFormat;
        barcodeFormat.dotWidth = 2;
        barcodeFormat.barHeight = 162;
        barcodeFormat.readable = 0;
        barcodeFormat.symbology = 8;
        barcodeFormat.width = -1;
        barcodeFormat.height = -1;
        barcodeFormat.xOffset = 0;
        barcodeFormat.yOffset = 0;
        barcodeFormat.align = 0;
        barcodeFormat.rotate = 0;
    }

    public static BarcodeStyle getStyle() {
        return new BarcodeStyle();
    }

    public BarcodeFormat format() {
        return this.barcodeFormat;
    }

    public BarcodeStyle setAlign(Align align) {
        this.barcodeFormat.align = align.ordinal();
        return this;
    }

    public BarcodeStyle setBarHeight(int i) {
        this.barcodeFormat.barHeight = i;
        return this;
    }

    public BarcodeStyle setDotWidth(int i) {
        this.barcodeFormat.dotWidth = i;
        return this;
    }

    public BarcodeStyle setHeight(int i) {
        this.barcodeFormat.height = i;
        return this;
    }

    public BarcodeStyle setPosX(int i) {
        this.barcodeFormat.xOffset = i;
        return this;
    }

    public BarcodeStyle setPosY(int i) {
        this.barcodeFormat.yOffset = i;
        return this;
    }

    public BarcodeStyle setReadable(HumanReadable humanReadable) {
        this.barcodeFormat.readable = humanReadable.ordinal();
        return this;
    }

    public BarcodeStyle setRotate(Rotate rotate) {
        this.barcodeFormat.rotate = rotate.ordinal();
        return this;
    }

    public BarcodeStyle setSymbology(Symbology symbology) {
        this.barcodeFormat.symbology = symbology.getCode();
        return this;
    }

    public BarcodeStyle setWidth(int i) {
        this.barcodeFormat.width = i;
        return this;
    }
}
