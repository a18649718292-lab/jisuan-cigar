package com.finogeeks.lib.applet.f.e.p.a;

import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.e.e;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.Reader;

/* JADX INFO: compiled from: GsonResponseBodyConverter.java */
/* JADX INFO: loaded from: classes.dex */
final class c<T> implements e<d0, T> {
    private final Gson a;
    private final TypeAdapter<T> b;

    c(Gson gson, TypeAdapter<T> typeAdapter) {
        this.a = gson;
        this.b = typeAdapter;
    }

    @Override // com.finogeeks.lib.applet.f.e.e
    public T a(d0 d0Var) {
        JsonReader jsonReader;
        Reader readerC = d0Var.c();
        try {
            jsonReader = this.a.newJsonReader(readerC);
        } catch (IllegalAccessError | NoSuchMethodError unused) {
            jsonReader = new JsonReader(readerC);
        }
        try {
            T t = this.b.read2(jsonReader);
            if (jsonReader.peek() != JsonToken.END_DOCUMENT) {
                throw new JsonIOException("JSON document was not fully consumed.");
            }
            d0Var.close();
            return t;
        } catch (Throwable th) {
            d0Var.close();
            throw th;
        }
    }
}
