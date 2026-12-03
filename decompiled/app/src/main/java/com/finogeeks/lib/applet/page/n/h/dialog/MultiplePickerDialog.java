package com.finogeeks.lib.applet.page.n.h.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.externallib.wheel.WheelView;
import com.finogeeks.lib.applet.externallib.wheel.adapter.ArrayWheelAdapter;
import com.finogeeks.lib.applet.widget.OrientationListenLayout;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: MultiplePickerDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B°\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012:\b\u0002\u0010\f\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0014\u0012%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\u0010\u0018J\b\u0010\u001d\u001a\u00020\tH\u0016J\b\u0010\u001e\u001a\u00020\u0012H\u0016J$\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\bR\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010\f\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/picker/dialog/MultiplePickerDialog;", "Lcom/finogeeks/lib/applet/page/components/picker/dialog/BasePickerDialog;", f.X, "Landroid/content/Context;", "levelModelList", "", "Lcom/finogeeks/lib/applet/page/components/picker/model/PickerLevelModel;", "selectedPosition", "", "", ProtocolActivity.EXTRA_TITLE, "", "onSelectedChange", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "column", "current", "", "onCancel", "Lkotlin/Function0;", "onConfirm", "Lkotlin/Function1;", "Lorg/json/JSONArray;", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "wheelViewList", "Ljava/util/ArrayList;", "Lcom/finogeeks/lib/applet/externallib/wheel/WheelView;", "Lkotlin/collections/ArrayList;", "getContentViewId", "initView", "update", "data", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class MultiplePickerDialog extends com.finogeeks.lib.applet.page.n.h.dialog.a {
    private final ArrayList<WheelView> b;
    private final List<List<com.finogeeks.lib.applet.page.n.h.model.a>> c;
    private List<Integer> d;
    private final String e;
    private final Function2<Integer, Integer, Unit> f;
    private final Function0<Unit> g;
    private final Function1<JSONArray, Unit> h;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.c$a */
    /* JADX INFO: compiled from: MultiplePickerDialog.kt */
    public static final class a implements com.finogeeks.lib.applet.externallib.wheel.d.b {
        final /* synthetic */ int b;
        final /* synthetic */ MultiplePickerDialog c;

        a(int i, MultiplePickerDialog multiplePickerDialog) {
            this.b = i;
            this.c = multiplePickerDialog;
        }

        @Override // com.finogeeks.lib.applet.externallib.wheel.d.b
        public void a(WheelView wheelView, ArrayWheelAdapter<?> adapter, int i) {
            Intrinsics.checkParameterIsNotNull(wheelView, "wheelView");
            Intrinsics.checkParameterIsNotNull(adapter, "adapter");
            Function2 function2 = this.c.f;
            if (function2 != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.c$b */
    /* JADX INFO: compiled from: MultiplePickerDialog.kt */
    static final class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            Function0 function0 = MultiplePickerDialog.this.g;
            if (function0 != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.c$c */
    /* JADX INFO: compiled from: MultiplePickerDialog.kt */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MultiplePickerDialog.this.cancel();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.c$d */
    /* JADX INFO: compiled from: MultiplePickerDialog.kt */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            JSONArray jSONArray = new JSONArray();
            for (WheelView wheelView : MultiplePickerDialog.this.b) {
                Intrinsics.checkExpressionValueIsNotNull(wheelView, "wheelView");
                if (wheelView.getVisibility() == 0) {
                    jSONArray.put(wheelView.getSelectedPosition());
                }
            }
            Function1 function1 = MultiplePickerDialog.this.h;
            if (function1 != null) {
            }
            MultiplePickerDialog.this.dismiss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MultiplePickerDialog(Context context, List<List<com.finogeeks.lib.applet.page.n.h.model.a>> levelModelList, List<Integer> selectedPosition, String str, Function2<? super Integer, ? super Integer, Unit> function2, Function0<Unit> function0, Function1<? super JSONArray, Unit> function1) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(levelModelList, "levelModelList");
        Intrinsics.checkParameterIsNotNull(selectedPosition, "selectedPosition");
        this.c = levelModelList;
        this.d = selectedPosition;
        this.e = str;
        this.f = function2;
        this.g = function0;
        this.h = function1;
        this.b = new ArrayList<>();
    }

    @Override // com.finogeeks.lib.applet.page.n.h.dialog.a
    public int a() {
        return R.layout.fin_applet_multiple_picker_dialog;
    }

    @Override // com.finogeeks.lib.applet.page.n.h.dialog.a
    public void b() {
        setOnCancelListener(new b());
        ((OrientationListenLayout) findViewById(R.id.root)).setOnOrientationChangedListener(this);
        int i = 0;
        for (Object obj : this.c) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            WheelView wheelView = new WheelView(context, null, 0, 6, null);
            wheelView.setAutoFitTextSize(true);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
            layoutParams.weight = 1.0f;
            wheelView.setLayoutParams(layoutParams);
            ((LinearLayout) findViewById(R.id.llWv)).addView(wheelView);
            this.b.add(wheelView);
            wheelView.setTextFormatter(new com.finogeeks.lib.applet.page.n.h.b.b());
            wheelView.setTextSize(18.0f);
            wheelView.setCurved(true);
            wheelView.setSelectedTextColorRes(R.color.fin_color_text_picker_auto);
            Context context2 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            wheelView.setNormalTextColor(context2.getResources().getColor(R.color.fin_color_unselected_text_picker_auto));
            wheelView.setVisibleItems(7);
            wheelView.setShowDivider(true);
            wheelView.setDividerColorRes(R.color.fin_color_divider_picker_auto);
            wheelView.setDividerHeight(0.5f);
            wheelView.setLineSpacing(17.0f);
            wheelView.setData((List) obj);
            wheelView.setAccessibilitySelectionEventEnabled(false);
            WheelView.a(wheelView, this.d.get(i).intValue(), false, 0, 6, (Object) null);
            wheelView.setAccessibilitySelectionEventEnabled(true);
            wheelView.setOnItemSelectedListener(new a(i, this));
            i = i2;
        }
        String str = this.e;
        if (str == null || str.length() == 0) {
            LinearLayout llTitle = (LinearLayout) findViewById(R.id.llTitle);
            Intrinsics.checkExpressionValueIsNotNull(llTitle, "llTitle");
            llTitle.setVisibility(8);
        } else {
            TextView tvTitle = (TextView) findViewById(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
            tvTitle.setText(this.e);
            LinearLayout llTitle2 = (LinearLayout) findViewById(R.id.llTitle);
            Intrinsics.checkExpressionValueIsNotNull(llTitle2, "llTitle");
            llTitle2.setVisibility(0);
        }
        ((Button) findViewById(R.id.btnCancel)).setOnClickListener(new c());
        ((Button) findViewById(R.id.btnConfirm)).setOnClickListener(new d());
        OrientationListenLayout root = (OrientationListenLayout) findViewById(R.id.root);
        Intrinsics.checkExpressionValueIsNotNull(root, "root");
        ArrayList<WheelView> arrayList = this.b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((WheelView) obj2).getVisibility() == 0) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            com.finogeeks.lib.applet.page.n.h.model.a aVar = (com.finogeeks.lib.applet.page.n.h.model.a) ((WheelView) it.next()).getSelectedItem();
            String strA = aVar != null ? aVar.a() : null;
            if (strA != null) {
                arrayList3.add(strA);
            }
        }
        a(root, CollectionsKt.joinToString$default(arrayList3, "，", null, null, 0, null, null, 62, null));
    }

    public final void a(int i, int i2, List<com.finogeeks.lib.applet.page.n.h.model.a> data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        WheelView wheelView = this.b.get(i);
        Intrinsics.checkExpressionValueIsNotNull(wheelView, "wheelViewList[column]");
        WheelView wheelView2 = wheelView;
        com.finogeeks.lib.applet.externallib.wheel.d.b q0 = wheelView2.getQ0();
        wheelView2.setOnItemSelectedListener(null);
        wheelView2.setData(data);
        WheelView.a(wheelView2, i2, false, 0, 6, (Object) null);
        wheelView2.setOnItemSelectedListener(q0);
    }
}
