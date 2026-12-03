package com.finogeeks.lib.applet.modules.barcode.u.a.a;

import android.content.Intent;
import android.os.Bundle;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.zxing.DecodeHintType;
import java.util.EnumMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: DecodeHintManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    static {
        Pattern.compile(",");
    }

    public static Map<DecodeHintType, Object> a(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || extras.isEmpty()) {
            return null;
        }
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        for (DecodeHintType decodeHintType : DecodeHintType.values()) {
            if (decodeHintType != DecodeHintType.CHARACTER_SET && decodeHintType != DecodeHintType.NEED_RESULT_POINT_CALLBACK && decodeHintType != DecodeHintType.POSSIBLE_FORMATS) {
                String strName = decodeHintType.name();
                if (extras.containsKey(strName)) {
                    if (decodeHintType.getValueType().equals(Void.class)) {
                        enumMap.put(decodeHintType, Boolean.TRUE);
                    } else {
                        Object obj = extras.get(strName);
                        if (decodeHintType.getValueType().isInstance(obj)) {
                            enumMap.put(decodeHintType, obj);
                        } else {
                            FLog.w("DecodeHintManager", "Ignoring hint " + decodeHintType + " because it is not assignable from " + obj);
                        }
                    }
                }
            }
        }
        FLog.i("DecodeHintManager", "Hints from the Intent: " + enumMap);
        return enumMap;
    }
}
