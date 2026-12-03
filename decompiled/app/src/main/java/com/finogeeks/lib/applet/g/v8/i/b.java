package com.finogeeks.lib.applet.g.v8.i;

import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.V8Array;
import com.eclipsesource.v8.V8Object;
import com.eclipsesource.v8.V8Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: V8Map.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final V8Object a(V8 newMap) {
        Intrinsics.checkParameterIsNotNull(newMap, "$this$newMap");
        V8Object v8ObjectExecuteObjectScript = newMap.executeObjectScript("new Map();");
        Intrinsics.checkExpressionValueIsNotNull(v8ObjectExecuteObjectScript, "executeObjectScript(\"new Map();\")");
        return v8ObjectExecuteObjectScript;
    }

    public static final boolean b(V8Object isMap) {
        Intrinsics.checkParameterIsNotNull(isMap, "$this$isMap");
        if (isMap.getRuntime().getType("v8Ext_isMap") != 7) {
            isMap.getRuntime().executeScript("\n    function v8Ext_isMap(obj) {\n        return obj instanceof Map;\n    }\n");
        }
        return isMap.getRuntime().executeBooleanFunction("v8Ext_isMap", new V8Array(isMap.getRuntime()).push(isMap));
    }

    private static final void a(V8Object v8Object) {
        b(v8Object);
    }

    public static final V8Object a(V8Object set, String key, V8Value value) {
        Intrinsics.checkParameterIsNotNull(set, "$this$set");
        Intrinsics.checkParameterIsNotNull(key, "key");
        Intrinsics.checkParameterIsNotNull(value, "value");
        a(set);
        set.executeFunction("set", new V8Array(set.getRuntime()).push(key).push(value));
        return set;
    }
}
