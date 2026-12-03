package com.finogeeks.lib.applet.modules.ext;

import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static final boolean a(JSONObject isEmpty) {
        Intrinsics.checkParameterIsNotNull(isEmpty, "$this$isEmpty");
        return isEmpty.length() < 1;
    }

    public static final boolean b(JSONObject jSONObject) {
        return jSONObject == null || a(jSONObject);
    }

    public static final <T> List<T> a(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (jSONArray.length() < 1) {
            return arrayList;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            if (obj != null) {
                if ((!(obj instanceof Object) ? null : obj) != null) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public static final JSONObject b(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            FLog.e$default("Json", "toJSONObject exception, " + e.getMessage(), null, 4, null);
            return null;
        }
    }

    public static final int a(JSONArray getColorChannel, int i) {
        Intrinsics.checkParameterIsNotNull(getColorChannel, "$this$getColorChannel");
        return Math.min(Math.max(0, getColorChannel.getInt(i)), 255);
    }

    public static final boolean a(JSONObject hasNonNullValueKeys, String... keys) {
        Intrinsics.checkParameterIsNotNull(hasNonNullValueKeys, "$this$hasNonNullValueKeys");
        Intrinsics.checkParameterIsNotNull(keys, "keys");
        if (keys.length == 0) {
            return false;
        }
        for (String str : keys) {
            if (!hasNonNullValueKeys.has(str) || hasNonNullValueKeys.opt(str) == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0036 A[RETURN, SYNTHETIC] */
    public static final boolean a(JsonElement jsonElement) {
        if (jsonElement != null && !(jsonElement instanceof JsonNull)) {
            if (jsonElement instanceof JsonArray) {
                if (((JsonArray) jsonElement).size() != 0) {
                    return false;
                }
            } else if (jsonElement instanceof JsonObject) {
                Set<Map.Entry<String, JsonElement>> setEntrySet = ((JsonObject) jsonElement).entrySet();
                if (s.a(setEntrySet != null ? Integer.valueOf(setEntrySet.size()) : null).intValue() != 0) {
                    return false;
                }
            } else if (jsonElement instanceof JsonPrimitive) {
                String string = jsonElement.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "this.toString()");
                return StringsKt.isBlank(string);
            }
        }
        return true;
    }

    public static final String a(String str, String str2, String str3) {
        if (str != null && !StringsKt.isBlank(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(str2)) {
                    return jSONObject.optString(str2);
                }
            } catch (JSONException e) {
                FLog.e$default("Json", "getStringValue exception, " + e.getMessage(), null, 4, null);
            }
        }
        return str3;
    }

    public static final int a(String str, String str2, int i) {
        if (str != null && !StringsKt.isBlank(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(str2)) {
                    return jSONObject.optInt(str2);
                }
            } catch (JSONException e) {
                FLog.e$default("Json", "getIntValue exception, " + e.getMessage(), null, 4, null);
            }
        }
        return i;
    }

    public static final int[] a(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            if (length > 0) {
                int[] iArr = new int[length];
                for (int i = 0; i < length; i++) {
                    iArr[i] = jSONArray.getInt(i);
                }
                return iArr;
            }
        } catch (JSONException e) {
            FLog.e("Json", "parseToIntArray " + str + " exception", e);
        }
        return new int[]{0};
    }
}
