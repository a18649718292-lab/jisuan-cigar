package com.finogeeks.lib.applet.f.b;

/* JADX INFO: compiled from: BinderNotFoundException.java */
/* JADX INFO: loaded from: classes.dex */
class a extends RuntimeException {
    a(Class<?> cls) {
        super("Do you have registered {className}.class to the binder in the adapter/pool?".replace("{className}", cls.getSimpleName()));
    }
}
