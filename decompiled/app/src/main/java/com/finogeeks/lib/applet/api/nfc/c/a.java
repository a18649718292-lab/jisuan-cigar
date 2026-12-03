package com.finogeeks.lib.applet.api.nfc.c;

import android.nfc.NdefMessage;
import android.nfc.NdefRecord;
import android.nfc.Tag;
import android.nfc.tech.Ndef;
import android.util.Base64;
import com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper;
import java.util.ArrayList;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NFC.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final JSONArray a(NdefMessage toJSONArray) throws JSONException {
        Intrinsics.checkParameterIsNotNull(toJSONArray, "$this$toJSONArray");
        JSONArray jSONArray = new JSONArray();
        NdefRecord[] records = toJSONArray.getRecords();
        Intrinsics.checkExpressionValueIsNotNull(records, "this.records");
        for (NdefRecord it : records) {
            JSONObject jSONObject = new JSONObject();
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            jSONObject.put("id", Base64.encodeToString(it.getId(), 2));
            jSONObject.put("type", Base64.encodeToString(it.getType(), 2));
            jSONObject.put("payload", Base64.encodeToString(it.getPayload(), 2));
            jSONObject.put("tnf", Short.valueOf(it.getTnf()));
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public static final String[] b(Tag techNames) {
        Intrinsics.checkParameterIsNotNull(techNames, "$this$techNames");
        ArrayList arrayList = new ArrayList();
        for (String str : techNames.getTechList()) {
            String str2 = NfcTechWrapper.a.a().get(str);
            if (str2 != null && str2.length() != 0) {
                arrayList.add(str2);
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static final JSONObject c(Tag toJSONObject) throws JSONException {
        Intrinsics.checkParameterIsNotNull(toJSONObject, "$this$toJSONObject");
        JSONArray jSONArray = new JSONArray();
        for (String str : b(toJSONObject)) {
            jSONArray.put(str);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", Base64.encodeToString(toJSONObject.getId(), 2));
        jSONObject.put("techs", jSONArray);
        return jSONObject;
    }

    public static final boolean a(Tag hasNdefTech) {
        Intrinsics.checkParameterIsNotNull(hasNdefTech, "$this$hasNdefTech");
        String[] techList = hasNdefTech.getTechList();
        Intrinsics.checkExpressionValueIsNotNull(techList, "techList");
        return ArraysKt.contains(techList, Ndef.class.getName());
    }
}
