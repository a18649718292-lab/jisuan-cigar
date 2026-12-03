package com.finogeeks.lib.applet.utils;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: InputUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007\u001a\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0007"}, d2 = {"closeSoftKeyboard", "", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "et", "Landroid/widget/EditText;", "openSoftKeyboard", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class z {

    /* JADX INFO: compiled from: InputUtil.kt */
    static final class a extends Lambda implements Function2<Context, View, Unit> {
        public static final a b = new a();

        a() {
            super(2);
        }

        public final void a(Context context, View view) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(view, "view");
            try {
                Object systemService = view.getContext().getSystemService("input_method");
                if (systemService == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                }
                view.clearFocus();
                ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Context context, View view) {
            a(context, view);
            return Unit.INSTANCE;
        }
    }

    public static final void a(EditText et) {
        Intrinsics.checkParameterIsNotNull(et, "et");
        et.setFocusable(true);
        et.setFocusableInTouchMode(true);
        et.requestFocus();
        Object systemService = et.getContext().getSystemService("input_method");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        }
        ((InputMethodManager) systemService).showSoftInput(et, 0);
    }

    public static /* synthetic */ void a(Context context, EditText editText, int i, Object obj) {
        if ((i & 2) != 0) {
            editText = null;
        }
        a(context, editText);
    }

    public static final void a(Context context, EditText editText) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        a aVar = a.b;
        if (editText != null) {
            aVar.a(context, editText);
            return;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.getCurrentFocus() != null) {
                View currentFocus = activity.getCurrentFocus();
                if (currentFocus == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(currentFocus, "context.currentFocus!!");
                aVar.a(context, currentFocus);
            }
        }
    }
}
