package com.finogeeks.lib.applet.page.n.h.helper;

import android.app.Activity;
import android.content.Context;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.huawei.hms.network.ai.a0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DatePickerHelper.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a c = new a();
    private static final ArrayList<String> a = CollectionsKt.arrayListOf("yyyy", "yyyy-MM", "yyyy-MM-dd");
    private static final ArrayList<String> b = CollectionsKt.arrayListOf("yyyy-MM-dd", "yyyy-MM", "yyyy");

    private a() {
    }

    public final String a(String valueA, String valueB) {
        Intrinsics.checkParameterIsNotNull(valueA, "valueA");
        Intrinsics.checkParameterIsNotNull(valueB, "valueB");
        Iterator<String> it = b.iterator();
        Date date = null;
        Date date2 = null;
        while (it.hasNext()) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(it.next(), Locale.CHINA);
            try {
                date = simpleDateFormat.parse(valueA);
            } catch (Exception unused) {
            }
            try {
                date2 = simpleDateFormat.parse(valueB);
            } catch (Exception unused2) {
            }
            if (date != null && date2 != null) {
                break;
            }
        }
        return (date == null || date2 == null || date.compareTo(date2) > 0) ? valueA : valueB;
    }

    public final String b(String valueA, String valueB) {
        Intrinsics.checkParameterIsNotNull(valueA, "valueA");
        Intrinsics.checkParameterIsNotNull(valueB, "valueB");
        Iterator<String> it = b.iterator();
        Date date = null;
        Date date2 = null;
        while (it.hasNext()) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(it.next(), Locale.CHINA);
            try {
                date = simpleDateFormat.parse(valueA);
            } catch (Exception unused) {
            }
            try {
                date2 = simpleDateFormat.parse(valueB);
            } catch (Exception unused2) {
            }
            if (date != null && date2 != null) {
                break;
            }
        }
        return (date == null || date2 == null || date.compareTo(date2) <= 0) ? valueA : valueB;
    }

    public final String c(String value, String defValue) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        Intrinsics.checkParameterIsNotNull(defValue, "defValue");
        Iterator<String> it = a.iterator();
        while (it.hasNext()) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(it.next(), Locale.CHINA);
            try {
                Date date = simpleDateFormat.parse(value);
                if (date != null && Intrinsics.areEqual(simpleDateFormat.format(date), value)) {
                    return value;
                }
            } catch (Exception unused) {
            }
        }
        return defValue;
    }

    public final String a(String value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        List listSplit$default = StringsKt.split$default((CharSequence) value, new String[]{a0.n}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 3) {
            return value;
        }
        return ((String) listSplit$default.get(0)) + '-' + StringsKt.padStart((String) listSplit$default.get(1), 2, '0') + '-' + StringsKt.padStart((String) listSplit$default.get(2), 2, '0');
    }

    public final String b(String value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        if (value.length() != 1) {
            return value;
        }
        return "0" + value;
    }

    public final List<com.finogeeks.lib.applet.page.n.h.model.a> a(Context context, int i, int i2, int i3, int i4, int i5, int i6) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        ArrayList arrayList = new ArrayList();
        if (i <= i4) {
            int i7 = i;
            while (true) {
                com.finogeeks.lib.applet.page.n.h.model.a aVar = new com.finogeeks.lib.applet.page.n.h.model.a(i7 + context.getString(R.string.fin_time_picker_year), null, 0, 0, 14, null);
                if (i7 == i) {
                    aVar.b(i2 - 1);
                    aVar.a(i == i4 ? i5 - 1 : 11);
                } else if (i7 == i4) {
                    aVar.b(0);
                    aVar.a(i5 - 1);
                } else {
                    aVar.b(0);
                    aVar.a(11);
                }
                a(context, i7, aVar, i, i2, i3, i4, i5, i6);
                arrayList.add(aVar);
                if (i7 == i4) {
                    break;
                }
                i7++;
            }
        }
        return arrayList;
    }

    private final void a(Context context, int i, com.finogeeks.lib.applet.page.n.h.model.a aVar, int i2, int i3, int i4, int i5, int i6, int i7) {
        for (int i8 = 1; i8 <= 12; i8++) {
            com.finogeeks.lib.applet.page.n.h.model.a aVar2 = new com.finogeeks.lib.applet.page.n.h.model.a(i8 + context.getString(R.string.fin_time_picker_month), null, 0, 0, 14, null);
            if (i == i2 && i8 == i3) {
                aVar2.b(i4 - 1);
                aVar2.a(a(i, i8) - 1);
            } else if (i == i5 && i8 == i6) {
                aVar2.b(0);
                aVar2.a(i7 - 1);
            } else {
                aVar2.b(0);
                aVar2.a(a(i, i8) - 1);
            }
            a(context, i, i8, aVar2);
            aVar.b().add(aVar2);
        }
    }

    private final void a(Context context, int i, int i2, com.finogeeks.lib.applet.page.n.h.model.a aVar) {
        int iA = a(i, i2);
        int i3 = 1;
        if (1 > iA) {
            return;
        }
        while (true) {
            aVar.b().add(new com.finogeeks.lib.applet.page.n.h.model.a(i3 + context.getString(R.string.fin_time_picker_day), null, 0, 0, 14, null));
            if (i3 == iA) {
                return;
            } else {
                i3++;
            }
        }
    }

    private final int a(int i, int i2) {
        switch (i2) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 2:
                return (i % 4 != 0 || (i % 100 == 0 && i % 400 != 0)) ? 28 : 29;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            default:
                return 0;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String a(Activity activity, String value) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(value, "value");
        Locale locale = FinAppEnv.INSTANCE.getFinAppConfig().getLocale();
        if (locale == null) {
            locale = Locale.CHINESE;
        }
        if (Intrinsics.areEqual(locale, Locale.CHINESE) || Intrinsics.areEqual(locale, Locale.CHINA)) {
            return value;
        }
        if (StringsKt.contains$default((CharSequence) value, (CharSequence) "年", false, 2, (Object) null)) {
            return StringsKt.removeSuffix(value, (CharSequence) "年");
        }
        if (StringsKt.contains$default((CharSequence) value, (CharSequence) "月", false, 2, (Object) null)) {
            switch (value.hashCode()) {
                case 27895:
                    if (value.equals("1月")) {
                        value = activity.getString(R.string.fin_time_picker_month_1);
                    }
                    break;
                case 27926:
                    if (value.equals("2月")) {
                        value = activity.getString(R.string.fin_time_picker_month_2);
                    }
                    break;
                case 27957:
                    if (value.equals("3月")) {
                        value = activity.getString(R.string.fin_time_picker_month_3);
                    }
                    break;
                case 27988:
                    if (value.equals("4月")) {
                        value = activity.getString(R.string.fin_time_picker_month_4);
                    }
                    break;
                case 28019:
                    if (value.equals("5月")) {
                        value = activity.getString(R.string.fin_time_picker_month_5);
                    }
                    break;
                case 28050:
                    if (value.equals("6月")) {
                        value = activity.getString(R.string.fin_time_picker_month_6);
                    }
                    break;
                case 28081:
                    if (value.equals("7月")) {
                        value = activity.getString(R.string.fin_time_picker_month_7);
                    }
                    break;
                case 28112:
                    if (value.equals("8月")) {
                        value = activity.getString(R.string.fin_time_picker_month_8);
                    }
                    break;
                case 28143:
                    if (value.equals("9月")) {
                        value = activity.getString(R.string.fin_time_picker_month_9);
                    }
                    break;
                case 74953:
                    if (value.equals("10月")) {
                        value = activity.getString(R.string.fin_time_picker_month_10);
                    }
                    break;
                case 74984:
                    if (value.equals("11月")) {
                        value = activity.getString(R.string.fin_time_picker_month_11);
                    }
                    break;
                case 75015:
                    if (value.equals("12月")) {
                        value = activity.getString(R.string.fin_time_picker_month_12);
                    }
                    break;
            }
        } else if (StringsKt.contains$default((CharSequence) value, (CharSequence) "日", false, 2, (Object) null)) {
            value = StringsKt.removeSuffix(value, (CharSequence) "日");
        }
        Intrinsics.checkExpressionValueIsNotNull(value, "if (value.contains(\"月\"))…      value\n            }");
        return value;
    }
}
