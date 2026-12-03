package com.finogeeks.lib.applet.page.n.h.helper;

import android.app.Activity;
import android.content.Context;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.h.dialog.DatePickerDialog;
import com.finogeeks.lib.applet.page.n.h.dialog.MultiplePickerDialog;
import com.finogeeks.lib.applet.page.n.h.dialog.NormalPickerDialog;
import com.finogeeks.lib.applet.page.n.h.dialog.RegionPickerDialog;
import com.finogeeks.lib.applet.page.n.h.dialog.TimePickerDialog;
import com.finogeeks.lib.applet.page.n.h.model.RegionModel;
import com.google.gson.reflect.TypeToken;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import com.huawei.hms.network.ai.a0;
import com.huawei.hms.network.embedded.q2;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.c.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PickerHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J$\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J*\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u001bJ*\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u001bJ*\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u001bJ*\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u001bJ*\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u001bJ*\u0010 \u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/picker/helper/PickerHelper;", "", "()V", "SHOW_PICKER_THROTTLED_TIME", "", "TAG", "", "multiplePickerDialogRef", "Ljava/lang/ref/WeakReference;", "Lcom/finogeeks/lib/applet/page/components/picker/dialog/MultiplePickerDialog;", "regionModelList", "", "Lcom/finogeeks/lib/applet/page/components/picker/model/RegionModel;", "getCustomRegionModelList", "getInnerRegionModelList", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "getRegionForFramework", "Lkotlin/Pair;", "params", "getRegionModelList", "showDatePickerView", "", q2.b, "Landroid/app/Activity;", "callbackId", "pageCore", "Lcom/finogeeks/lib/applet/page/PageCore;", "showMultiPickerView", "showPickerView", "showRegionPickerView", "showTimePickerView", "updateMultiPickerView", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class PickerHelper {
    private static List<RegionModel> a;
    private static WeakReference<MultiplePickerDialog> b;
    public static final PickerHelper c = new PickerHelper();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.c.b$a */
    /* JADX INFO: compiled from: PickerHelper.kt */
    public static final class a extends TypeToken<List<RegionModel>> {
        a() {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.c.b$b */
    /* JADX INFO: compiled from: PickerHelper.kt */
    public static final class b extends TypeToken<List<RegionModel>> {
        b() {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.c.b$c */
    /* JADX INFO: compiled from: PickerHelper.kt */
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ PageCore b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PageCore pageCore, String str) {
            super(0);
            this.b = pageCore;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.b.b(this.c, CallbackHandlerKt.apiCancelString("showDatePickerView"));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.c.b$d */
    /* JADX INFO: compiled from: PickerHelper.kt */
    static final class d extends Lambda implements Function3<String, String, String, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ PageCore c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, PageCore pageCore, String str2) {
            super(3);
            this.b = str;
            this.c = pageCore;
            this.d = str2;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x005a  */
        /* JADX WARN: Instruction removed from duplicated block: B:13:0x005a, please report this as an issue */
        public final void a(String year, String month, String day) throws JSONException {
            String strB;
            Intrinsics.checkParameterIsNotNull(year, "year");
            Intrinsics.checkParameterIsNotNull(month, "month");
            Intrinsics.checkParameterIsNotNull(day, "day");
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk("showDatePickerView");
            String str = this.b;
            int iHashCode = str.hashCode();
            if (iHashCode != 3704893) {
                if (iHashCode == 104080000 && str.equals("month")) {
                    strB = com.finogeeks.lib.applet.page.n.h.helper.a.c.b(year) + a0.n + com.finogeeks.lib.applet.page.n.h.helper.a.c.b(month);
                } else {
                    strB = com.finogeeks.lib.applet.page.n.h.helper.a.c.b(year) + a0.n + com.finogeeks.lib.applet.page.n.h.helper.a.c.b(month) + a0.n + com.finogeeks.lib.applet.page.n.h.helper.a.c.b(day);
                }
            } else if (str.equals("year")) {
                strB = com.finogeeks.lib.applet.page.n.h.helper.a.c.b(year);
            } else {
                strB = com.finogeeks.lib.applet.page.n.h.helper.a.c.b(year) + a0.n + com.finogeeks.lib.applet.page.n.h.helper.a.c.b(month) + a0.n + com.finogeeks.lib.applet.page.n.h.helper.a.c.b(day);
            }
            jSONObjectApiOk.put("value", strB);
            this.c.b(this.d, jSONObjectApiOk.toString());
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3) throws JSONException {
            a(str, str2, str3);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.c.b$e */
    /* JADX INFO: compiled from: PickerHelper.kt */
    static final class e extends Lambda implements Function2<Integer, Integer, Unit> {
        final /* synthetic */ PageCore b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(PageCore pageCore) {
            super(2);
            this.b = pageCore;
        }

        public final void a(int i, int i2) throws JSONException {
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk("onMultiPickerViewChange");
            jSONObjectApiOk.put("column", i);
            jSONObjectApiOk.put("current", i2);
            PageCore.a(this.b, "onMultiPickerViewChange", jSONObjectApiOk.toString(), null, null, 12, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) throws JSONException {
            a(num.intValue(), num2.intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.c.b$f */
    /* JADX INFO: compiled from: PickerHelper.kt */
    static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ PageCore b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(PageCore pageCore, String str) {
            super(0);
            this.b = pageCore;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PickerHelper pickerHelper = PickerHelper.c;
            PickerHelper.b = null;
            this.b.b(this.c, CallbackHandlerKt.apiCancelString("showMultiPickerView"));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.c.b$g */
    /* JADX INFO: compiled from: PickerHelper.kt */
    static final class g extends Lambda implements Function1<JSONArray, Unit> {
        final /* synthetic */ PageCore b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(PageCore pageCore, String str) {
            super(1);
            this.b = pageCore;
            this.c = str;
        }

        public final void a(JSONArray currentJson) throws JSONException {
            Intrinsics.checkParameterIsNotNull(currentJson, "currentJson");
            PickerHelper pickerHelper = PickerHelper.c;
            PickerHelper.b = null;
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk("showMultiPickerView");
            jSONObjectApiOk.put("current", currentJson);
            this.b.b(this.c, jSONObjectApiOk.toString());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JSONArray jSONArray) throws JSONException {
            a(jSONArray);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.c.b$h */
    /* JADX INFO: compiled from: PickerHelper.kt */
    static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ PageCore b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(PageCore pageCore, String str) {
            super(0);
            this.b = pageCore;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.b.b(this.c, CallbackHandlerKt.apiCancelString("showPickerView"));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.c.b$i */
    /* JADX INFO: compiled from: PickerHelper.kt */
    static final class i extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ PageCore b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(PageCore pageCore, String str) {
            super(1);
            this.b = pageCore;
            this.c = str;
        }

        public final void a(int i) throws JSONException {
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk("showPickerView");
            jSONObjectApiOk.put("index", i);
            this.b.b(this.c, jSONObjectApiOk.toString());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) throws JSONException {
            a(num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.c.b$j */
    /* JADX INFO: compiled from: PickerHelper.kt */
    static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ PageCore b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(PageCore pageCore, String str) {
            super(0);
            this.b = pageCore;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.b.b(this.c, CallbackHandlerKt.apiCancelString("showMultiPickerView"));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.c.b$k */
    /* JADX INFO: compiled from: PickerHelper.kt */
    static final class k extends Lambda implements Function3<Integer, Integer, Integer, Unit> {
        final /* synthetic */ PageCore b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(PageCore pageCore, String str) {
            super(3);
            this.b = pageCore;
            this.c = str;
        }

        public final void a(int i, int i2, int i3) throws JSONException {
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk("showMultiPickerView");
            jSONObjectApiOk.put("current", new JSONArray().put(i).put(i2).put(i3));
            this.b.b(this.c, jSONObjectApiOk.toString());
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3) throws JSONException {
            a(num.intValue(), num2.intValue(), num3.intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.c.b$l */
    /* JADX INFO: compiled from: PickerHelper.kt */
    static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ PageCore b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(PageCore pageCore, String str) {
            super(0);
            this.b = pageCore;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.b.b(this.c, CallbackHandlerKt.apiCancelString("showDatePickerView"));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.c.b$m */
    /* JADX INFO: compiled from: PickerHelper.kt */
    static final class m extends Lambda implements Function2<String, String, Unit> {
        final /* synthetic */ PageCore b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(PageCore pageCore, String str) {
            super(2);
            this.b = pageCore;
            this.c = str;
        }

        public final void a(String hour, String minute) throws JSONException {
            Intrinsics.checkParameterIsNotNull(hour, "hour");
            Intrinsics.checkParameterIsNotNull(minute, "minute");
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk("showDatePickerView");
            jSONObjectApiOk.put("value", com.finogeeks.lib.applet.page.n.h.helper.c.a.a(hour) + ":" + com.finogeeks.lib.applet.page.n.h.helper.c.a.a(minute));
            this.b.b(this.c, jSONObjectApiOk.toString());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) throws JSONException {
            a(str, str2);
            return Unit.INSTANCE;
        }
    }

    private PickerHelper() {
    }

    public final void b(Context context, String str, String str2, PageCore pageCore) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        try {
            JSONObject jSONObject = new JSONObject(str != null ? str : "{}");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("array");
            if (jSONArrayOptJSONArray != null) {
                int iOptInt = jSONObject.optInt("current");
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                int i2 = 0;
                while (i2 < length) {
                    String strOptString = jSONArrayOptJSONArray.optString(i2);
                    Intrinsics.checkExpressionValueIsNotNull(strOptString, "array.optString(i)");
                    arrayList.add(new com.finogeeks.lib.applet.page.n.h.model.a(strOptString, null, 0, 0, 14, null));
                    i2++;
                    jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                }
                new NormalPickerDialog(context, arrayList, iOptInt, jSONObject.optString("headerText"), new h(pageCore, str2), new i(pageCore, str2)).show();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            pageCore.b(str2, CallbackHandlerKt.apiFailString("showPickerView"));
        }
    }

    public final void c(Context context, String str, String str2, PageCore pageCore) {
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        JSONArray jSONArrayOptJSONArray2;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        if (str == null) {
            str = "{}";
        }
        JSONObject jSONObject = new JSONObject(str);
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("array");
        if (jSONArrayOptJSONArray3 == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("current")) == null) {
            return;
        }
        String strOptString2 = jSONObject.optString("level");
        if (strOptString2 == null) {
            strOptString2 = AgConnectInfo.AgConnectKey.REGION;
        }
        String str3 = strOptString2;
        List<RegionModel> listB = b(context);
        JSONArray jSONArrayOptJSONArray4 = jSONArrayOptJSONArray3.optJSONArray(0);
        if ((jSONArrayOptJSONArray4 != null ? jSONArrayOptJSONArray4.length() : 0) <= listB.size() || (jSONArrayOptJSONArray2 = jSONArrayOptJSONArray3.optJSONArray(0)) == null || (strOptString = jSONArrayOptJSONArray2.optString(0)) == null) {
            strOptString = "";
        }
        if (strOptString.length() > 0) {
            RegionModel regionModel = new RegionModel(strOptString, "", "", new ArrayList());
            RegionModel.a aVar = new RegionModel.a(strOptString, "", "", new ArrayList());
            RegionModel.a.C0109a c0109a = new RegionModel.a.C0109a(strOptString, "", "");
            aVar.b().add(c0109a);
            regionModel.c().add(aVar);
            for (RegionModel regionModel2 : listB) {
                Iterator<RegionModel.a> it = regionModel2.c().iterator();
                while (it.hasNext()) {
                    it.next().b().add(0, c0109a);
                }
                regionModel2.c().add(0, aVar);
            }
            listB.add(0, regionModel);
        }
        new RegionPickerDialog(context, str3, listB, new Triple(Integer.valueOf(jSONArrayOptJSONArray.optInt(0)), Integer.valueOf(jSONArrayOptJSONArray.optInt(1)), Integer.valueOf(jSONArrayOptJSONArray.optInt(2))), jSONObject.optString("headerText"), new j(pageCore, str2), new k(pageCore, str2)).show();
    }

    public final void d(Context context, String str, String str2, PageCore pageCore) {
        String strOptString;
        String strOptString2;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        try {
            JSONObject jSONObject = new JSONObject(str != null ? str : "{}");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("range");
            if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("start")) == null) {
                strOptString = "";
            }
            if (jSONObjectOptJSONObject == null || (strOptString2 = jSONObjectOptJSONObject.optString("end")) == null) {
                strOptString2 = "";
            }
            String strOptString3 = jSONObject.optString("current");
            String str3 = strOptString3 != null ? strOptString3 : "";
            String strOptString4 = jSONObject.optString("headerText");
            ArrayList arrayList = new ArrayList();
            String strC = com.finogeeks.lib.applet.page.n.h.helper.c.a.c(strOptString, "00:00");
            List listSplit$default = StringsKt.split$default((CharSequence) strC, new String[]{":"}, false, 0, 6, (Object) null);
            String strC2 = com.finogeeks.lib.applet.page.n.h.helper.c.a.c(strOptString2, "23:59");
            List listSplit$default2 = StringsKt.split$default((CharSequence) strC2, new String[]{":"}, false, 0, 6, (Object) null);
            List listSplit$default3 = StringsKt.split$default((CharSequence) com.finogeeks.lib.applet.page.n.h.helper.c.a.b(com.finogeeks.lib.applet.page.n.h.helper.c.a.a(com.finogeeks.lib.applet.page.n.h.helper.c.a.c(str3, "00:00"), strC), strC2), new String[]{":"}, false, 0, 6, (Object) null);
            arrayList.addAll(com.finogeeks.lib.applet.page.n.h.helper.c.a.a(context, Integer.parseInt((String) listSplit$default.get(0)), Integer.parseInt((String) listSplit$default.get(1)), Integer.parseInt((String) listSplit$default2.get(0)), Integer.parseInt((String) listSplit$default2.get(1))));
            new TimePickerDialog(context, arrayList, new Pair(Integer.parseInt((String) listSplit$default3.get(0)) + context.getString(R.string.fin_time_picker_hour), Integer.parseInt((String) listSplit$default3.get(1)) + context.getString(R.string.fin_time_picker_minute)), strOptString4, new l(pageCore, str2), new m(pageCore, str2)).show();
        } catch (Exception e2) {
            e2.printStackTrace();
            pageCore.b(str2, CallbackHandlerKt.apiFailString("showDatePickerView"));
        }
    }

    public final void e(Context context, String str, String str2, PageCore pageCore) {
        MultiplePickerDialog multiplePickerDialog;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        try {
            WeakReference<MultiplePickerDialog> weakReference = b;
            if (weakReference == null || (multiplePickerDialog = weakReference.get()) == null) {
                return;
            }
            Intrinsics.checkExpressionValueIsNotNull(multiplePickerDialog, "multiplePickerDialogRef?.get() ?: return");
            JSONObject jSONObject = new JSONObject(str != null ? str : "{}");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("array");
            if (jSONArrayOptJSONArray != null) {
                int iOptInt = jSONObject.optInt("column");
                int iOptInt2 = jSONObject.optInt("current");
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i2);
                    Intrinsics.checkExpressionValueIsNotNull(strOptString, "array.optString(i)");
                    arrayList.add(new com.finogeeks.lib.applet.page.n.h.model.a(strOptString, null, 0, 0, 14, null));
                }
                multiplePickerDialog.a(iOptInt, iOptInt2, arrayList);
                pageCore.b(str2, CallbackHandlerKt.apiOkString("updateMultiPickerView"));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            pageCore.b(str2, CallbackHandlerKt.apiFailString("updateMultiPickerView"));
        }
    }

    public final void a(Context context, String str, String str2, PageCore pageCore) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        try {
            JSONObject jSONObject = new JSONObject(str != null ? str : "{}");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("array");
            if (jSONArrayOptJSONArray2 == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("current")) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray2.length();
            int i2 = 0;
            while (i2 < length) {
                JSONArray jSONArrayOptJSONArray3 = jSONArrayOptJSONArray2.optJSONArray(i2);
                if (jSONArrayOptJSONArray3 == null) {
                    jSONArrayOptJSONArray3 = new JSONArray();
                }
                ArrayList arrayList2 = new ArrayList();
                int length2 = jSONArrayOptJSONArray3.length();
                int i3 = 0;
                while (i3 < length2) {
                    String strOptString = jSONArrayOptJSONArray3.optString(i3);
                    Intrinsics.checkExpressionValueIsNotNull(strOptString, "subArray.optString(j)");
                    arrayList2.add(new com.finogeeks.lib.applet.page.n.h.model.a(strOptString, null, 0, 0, 14, null));
                    i3++;
                    jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
                }
                arrayList.add(arrayList2);
                i2++;
                jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList.size();
            if (size >= 0) {
                int i4 = 0;
                while (true) {
                    arrayList3.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i4)));
                    if (i4 == size) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            WeakReference<MultiplePickerDialog> weakReference = new WeakReference<>(new MultiplePickerDialog(context, arrayList, arrayList3, jSONObject.optString("headerText"), new e(pageCore), new f(pageCore, str2), new g(pageCore, str2)));
            b = weakReference;
            MultiplePickerDialog multiplePickerDialog = weakReference.get();
            if (multiplePickerDialog != null) {
                multiplePickerDialog.show();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            pageCore.b(str2, CallbackHandlerKt.apiFailString("showMultiPickerView"));
        }
    }

    private final List<RegionModel> b(Context context) throws IOException {
        if (a == null) {
            List<RegionModel> listA = a();
            if (listA == null) {
                listA = a(context);
            }
            a = listA;
        }
        List<RegionModel> list = a;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("regionModelList");
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((RegionModel) it.next()).a());
        }
        return TypeIntrinsics.asMutableList(arrayList);
    }

    public final void a(Activity activity, String str, String str2, PageCore pageCore) {
        String strOptString;
        String strOptString2;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        try {
            JSONObject jSONObject = new JSONObject(str != null ? str : "{}");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("range");
            if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("start")) == null) {
                strOptString = "";
            }
            if (jSONObjectOptJSONObject == null || (strOptString2 = jSONObjectOptJSONObject.optString("end")) == null) {
                strOptString2 = "";
            }
            String strOptString3 = jSONObject.optString("current");
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            String strOptString4 = jSONObject.optString("fields");
            String str3 = strOptString4 != null ? strOptString4 : "";
            String strOptString5 = jSONObject.optString("headerText");
            ArrayList arrayList = new ArrayList();
            String strC = com.finogeeks.lib.applet.page.n.h.helper.a.c.c(com.finogeeks.lib.applet.page.n.h.helper.a.c.a(strOptString), "1900-01-01");
            List listSplit$default = StringsKt.split$default((CharSequence) strC, new String[]{a0.n}, false, 0, 6, (Object) null);
            String strC2 = com.finogeeks.lib.applet.page.n.h.helper.a.c.c(com.finogeeks.lib.applet.page.n.h.helper.a.c.a(strOptString2), "2100-12-31");
            List listSplit$default2 = StringsKt.split$default((CharSequence) strC2, new String[]{a0.n}, false, 0, 6, (Object) null);
            String strA = com.finogeeks.lib.applet.page.n.h.helper.a.c.a(strOptString3);
            com.finogeeks.lib.applet.page.n.h.helper.a aVar = com.finogeeks.lib.applet.page.n.h.helper.a.c;
            String str4 = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date());
            Intrinsics.checkExpressionValueIsNotNull(str4, "SimpleDateFormat(\"yyyy-M…ale.CHINA).format(Date())");
            List listSplit$default3 = StringsKt.split$default((CharSequence) com.finogeeks.lib.applet.page.n.h.helper.a.c.b(com.finogeeks.lib.applet.page.n.h.helper.a.c.a(aVar.c(strA, str4), strC), strC2), new String[]{a0.n}, false, 0, 6, (Object) null);
            com.finogeeks.lib.applet.page.n.h.helper.a aVar2 = com.finogeeks.lib.applet.page.n.h.helper.a.c;
            String str5 = (String) CollectionsKt.getOrNull(listSplit$default, 0);
            int i2 = str5 != null ? Integer.parseInt(str5) : 1900;
            String str6 = (String) CollectionsKt.getOrNull(listSplit$default, 1);
            int i3 = str6 != null ? Integer.parseInt(str6) : 1;
            String str7 = (String) CollectionsKt.getOrNull(listSplit$default, 2);
            int i4 = str7 != null ? Integer.parseInt(str7) : 1;
            String str8 = (String) CollectionsKt.getOrNull(listSplit$default2, 0);
            int i5 = str8 != null ? Integer.parseInt(str8) : 2100;
            String str9 = (String) CollectionsKt.getOrNull(listSplit$default2, 1);
            int i6 = str9 != null ? Integer.parseInt(str9) : 12;
            String str10 = (String) CollectionsKt.getOrNull(listSplit$default2, 2);
            arrayList.addAll(aVar2.a(activity, i2, i3, i4, i5, i6, str10 != null ? Integer.parseInt(str10) : 31));
            StringBuilder sb = new StringBuilder();
            String str11 = (String) CollectionsKt.getOrNull(listSplit$default3, 0);
            sb.append(str11 != null ? Integer.parseInt(str11) : 1900);
            sb.append(activity.getString(R.string.fin_time_picker_year));
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            String str12 = (String) CollectionsKt.getOrNull(listSplit$default3, 1);
            sb2.append(str12 != null ? Integer.parseInt(str12) : 1);
            sb2.append(activity.getString(R.string.fin_time_picker_month));
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            String str13 = (String) CollectionsKt.getOrNull(listSplit$default3, 2);
            sb3.append(str13 != null ? Integer.parseInt(str13) : 1);
            sb3.append(activity.getString(R.string.fin_time_picker_day));
            new DatePickerDialog(activity, arrayList, new Triple(string, string2, sb3.toString()), str3, strOptString5, new c(pageCore, str2), new d(str3, pageCore, str2)).show();
        } catch (Exception e2) {
            e2.printStackTrace();
            pageCore.b(str2, CallbackHandlerKt.apiFailString("showDatePickerView"));
        }
    }

    public final Pair<String, String> a(Context context, String str) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        JSONObject jSONObject = null;
        if (str != null) {
            try {
                if (str.length() != 0) {
                    jSONObject = new JSONObject(str);
                }
            } catch (Exception unused) {
            }
        }
        if (jSONObject != null && Intrinsics.areEqual(jSONObject.optString("type"), "json")) {
            return TuplesKt.to(CommonKt.getGSon().toJson(b(context)), "json");
        }
        List<RegionModel> listB = b(context);
        StringBuilder sb = new StringBuilder();
        for (RegionModel regionModel : listB) {
            sb.append(regionModel.getC() + ' ' + regionModel.getA() + ' ' + regionModel.getB() + '\n');
            for (RegionModel.a aVar : regionModel.c()) {
                sb.append(aVar.getC() + ' ' + aVar.getA() + ' ' + aVar.getB() + '\n');
                for (RegionModel.a.C0109a c0109a : aVar.b()) {
                    sb.append(c0109a.b() + ' ' + c0109a.c() + ' ' + c0109a.d() + '\n');
                }
            }
        }
        if (StringsKt.last(sb) == '\n') {
            StringsKt.dropLast(sb, 1);
        }
        return TuplesKt.to(sb.toString(), "");
    }

    private final List<RegionModel> a(Context context) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open("picker/region.json");
        Intrinsics.checkExpressionValueIsNotNull(inputStreamOpen, "context.assets.open(\"picker/region.json\")");
        Object objFromJson = CommonKt.getGSon().fromJson(new String(ByteStreamsKt.readBytes(inputStreamOpen), Charsets.UTF_8), new b().getType());
        Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gSon.fromJson<MutableLis…del>>(jsonStr, typeToken)");
        return (List) objFromJson;
    }

    private final List<RegionModel> a() {
        try {
            String pickerRegionPath = FinAppEnv.INSTANCE.getFinAppConfig().getPickerRegionPath();
            if (pickerRegionPath != null && pickerRegionPath.length() != 0) {
                return (List) CommonKt.getGSon().fromJson(FilesKt.readText$default(new File(FinAppEnv.INSTANCE.getFinAppConfig().getPickerRegionPath()), null, 1, null), new a().getType());
            }
            return null;
        } catch (Exception e2) {
            FLog.w("PickerHelper", null, e2);
            return null;
        }
    }
}
