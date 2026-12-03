package com.dothantech.view;

import android.view.View;
import android.view.ViewGroup;
import com.dothantech.common.w;

/* JADX INFO: compiled from: DzView.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    static {
        w.a("DzView");
        new d();
    }

    private static <V extends View> V a(View view, Class<V> cls, boolean z) {
        V v;
        if (view == null || cls == null || !(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            V v2 = (V) viewGroup.getChildAt(i);
            if (v2 != null) {
                if (cls.isAssignableFrom(v2.getClass())) {
                    return v2;
                }
                if (z && (v = (V) a(v2, cls, true)) != null) {
                    return v;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <V extends View> V a(View view, Class<V> cls) {
        if (view == 0 || cls == null) {
            return null;
        }
        return cls.isAssignableFrom(view.getClass()) ? view : (V) a(view, cls, true);
    }
}
