package com.finogeeks.lib.applet.page.n.input;

import com.finogeeks.lib.applet.page.KeyboardHeightObserver;
import kotlin.Pair;

/* JADX INFO: compiled from: ITextEditorManager.kt */
/* JADX INFO: loaded from: classes.dex */
public interface c extends KeyboardHeightObserver {
    TextEditorEditText a(String str);

    void a();

    void a(TextEditor textEditor);

    void a(Float f, Integer num);

    void a(String str, String str2);

    long b();

    TextEditorEditText b(String str);

    void b(String str, String str2);

    int c();

    void c(String str, String str2);

    Pair<Integer, Integer> d();

    void d(String str, String str2);

    TextEditorsLayout e();

    void e(String str, String str2);

    void f();

    void f(String str, String str2);

    void g(String str, String str2);

    void h(String str, String str2);

    void onDestroy();

    void onPause();

    void onResume();
}
