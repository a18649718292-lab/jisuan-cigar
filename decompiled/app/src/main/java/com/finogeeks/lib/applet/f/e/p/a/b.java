package com.finogeeks.lib.applet.f.e.p.a;

import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.v;
import com.finogeeks.lib.applet.f.e.e;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: GsonRequestBodyConverter.java */
/* JADX INFO: loaded from: classes.dex */
final class b<T> implements e<T, b0> {
    private static final v c = v.a("application/json; charset=UTF-8");
    private final Gson a;
    private final TypeAdapter<T> b;

    b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.a = gson;
        this.b = typeAdapter;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    @Override // com.finogeeks.lib.applet.f.e.e
    public b0 a(T t) throws IOException {
        JsonWriter jsonWriter;
        JsonWriter jsonWriterNewJsonWriter;
        com.finogeeks.lib.applet.f.d.c cVar = new com.finogeeks.lib.applet.f.d.c();
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(cVar.r(), StandardCharsets.UTF_8);
        try {
            jsonWriterNewJsonWriter = this.a.newJsonWriter(outputStreamWriter);
        } catch (IllegalAccessError unused) {
            Method methodA = a();
            if (methodA != null) {
                try {
                    methodA.setAccessible(true);
                    jsonWriter = (JsonWriter) methodA.invoke(this.a, outputStreamWriter);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                    e.printStackTrace();
                    jsonWriter = null;
                    if (jsonWriter == null) {
                        jsonWriter = new JsonWriter(outputStreamWriter);
                        jsonWriter.setHtmlSafe(this.a.htmlSafe());
                        jsonWriter.setSerializeNulls(this.a.serializeNulls());
                    }
                    jsonWriterNewJsonWriter = jsonWriter;
                    this.b.write(jsonWriterNewJsonWriter, t);
                    jsonWriterNewJsonWriter.close();
                    return b0.a(c, cVar.s());
                }
            } else {
                jsonWriter = null;
            }
            if (jsonWriter == null) {
                jsonWriter = new JsonWriter(outputStreamWriter);
                jsonWriter.setHtmlSafe(this.a.htmlSafe());
                jsonWriter.setSerializeNulls(this.a.serializeNulls());
            }
            jsonWriterNewJsonWriter = jsonWriter;
        }
        this.b.write(jsonWriterNewJsonWriter, t);
        jsonWriterNewJsonWriter.close();
        return b0.a(c, cVar.s());
    }

    private Method a() {
        for (Method method : this.a.getClass().getDeclaredMethods()) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 1 && parameterTypes[0] == Writer.class && method.getReturnType() == JsonWriter.class) {
                return method;
            }
        }
        return null;
    }
}
