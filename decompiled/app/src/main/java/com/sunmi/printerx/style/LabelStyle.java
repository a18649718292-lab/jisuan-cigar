package com.sunmi.printerx.style;

import com.sunmi.printerx.enums.Align;
import com.sunmi.printerx.enums.RenderColor;
import com.sunmi.render.format.Format;
import com.sunmi.render.format.LabelFormat;

/* JADX INFO: loaded from: classes2.dex */
public class LabelStyle extends BaseStyle {
    private LabelFormat labelFormat = new LabelFormat();

    private LabelStyle() {
    }

    public static LabelStyle getStyle() {
        return new LabelStyle();
    }

    public LabelStyle enableBack(boolean z) {
        this.labelFormat.enableBack = z ? 1 : 2;
        return this;
    }

    public LabelStyle enableMirror(boolean z) {
        this.labelFormat.enableMirror = z ? 1 : 2;
        return this;
    }

    public LabelStyle enableReverse(boolean z) {
        this.labelFormat.enableReverse = z ? 1 : 2;
        return this;
    }

    public LabelStyle enableTear(boolean z) {
        this.labelFormat.enableTear = z ? 1 : 2;
        return this;
    }

    @Override // com.sunmi.printerx.style.BaseStyle
    public LabelFormat format() {
        Format format = super.format();
        LabelFormat labelFormat = this.labelFormat;
        labelFormat.width = format.width;
        labelFormat.height = format.height;
        labelFormat.xOffset = format.xOffset;
        labelFormat.yOffset = format.yOffset;
        labelFormat.align = format.align;
        labelFormat.renderColor = format.renderColor;
        return labelFormat;
    }

    @Override // com.sunmi.printerx.style.BaseStyle
    public LabelStyle setAlign(Align align) {
        super.setAlign(align);
        return this;
    }

    @Override // com.sunmi.printerx.style.BaseStyle
    public LabelStyle setHeight(int i) {
        super.setHeight(i);
        return this;
    }

    @Override // com.sunmi.printerx.style.BaseStyle
    public LabelStyle setPosX(int i) {
        super.setPosX(i);
        return this;
    }

    @Override // com.sunmi.printerx.style.BaseStyle
    public LabelStyle setPosY(int i) {
        super.setPosY(i);
        return this;
    }

    @Override // com.sunmi.printerx.style.BaseStyle
    public LabelStyle setRenderColor(RenderColor renderColor) {
        super.setRenderColor(renderColor);
        return this;
    }

    @Override // com.sunmi.printerx.style.BaseStyle
    public LabelStyle setWidth(int i) {
        super.setWidth(i);
        return this;
    }

    public static LabelFormat format(BaseStyle baseStyle) {
        Format format = baseStyle.format();
        LabelFormat labelFormat = new LabelFormat();
        labelFormat.width = format.width;
        labelFormat.height = format.height;
        labelFormat.xOffset = format.xOffset;
        labelFormat.yOffset = format.yOffset;
        labelFormat.align = format.align;
        labelFormat.renderColor = format.renderColor;
        return labelFormat;
    }
}
