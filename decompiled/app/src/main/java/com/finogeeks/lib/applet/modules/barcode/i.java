package com.finogeeks.lib.applet.modules.barcode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: DefaultDecoderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements f {
    private Collection<BarcodeFormat> a;
    private Map<DecodeHintType, ?> b;
    private String c;
    private int d;

    public i() {
    }

    @Override // com.finogeeks.lib.applet.modules.barcode.f
    public e a(Map<DecodeHintType, ?> map) {
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        enumMap.putAll(map);
        Map<DecodeHintType, ?> map2 = this.b;
        if (map2 != null) {
            enumMap.putAll(map2);
        }
        Collection<BarcodeFormat> collection = this.a;
        if (collection != null) {
            enumMap.put(DecodeHintType.POSSIBLE_FORMATS, collection);
        }
        String str = this.c;
        if (str != null) {
            enumMap.put(DecodeHintType.CHARACTER_SET, str);
        }
        MultiFormatReader multiFormatReader = new MultiFormatReader();
        multiFormatReader.setHints(enumMap);
        int i = this.d;
        if (i != 1) {
            return i != 2 ? new e(multiFormatReader) : new l(multiFormatReader);
        }
        return new k(multiFormatReader);
    }

    public i(Collection<BarcodeFormat> collection, Map<DecodeHintType, ?> map, String str, int i) {
        this.a = collection;
        this.b = map;
        this.c = str;
        this.d = i;
    }
}
