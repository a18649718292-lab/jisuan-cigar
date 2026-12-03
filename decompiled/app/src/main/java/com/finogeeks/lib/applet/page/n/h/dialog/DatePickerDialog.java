package com.finogeeks.lib.applet.page.n.h.dialog;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.externallib.picker.LinkagePickerView;
import com.finogeeks.lib.applet.externallib.wheel.WheelView;
import com.finogeeks.lib.applet.widget.OrientationListenLayout;
import com.huawei.hms.network.embedded.q2;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: DatePickerDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B¬\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012O\b\u0002\u0010\u000f\u001aI\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000RU\u0010\u000f\u001aI\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/picker/dialog/DatePickerDialog;", "Lcom/finogeeks/lib/applet/page/components/picker/dialog/BasePickerDialog;", q2.b, "Landroid/app/Activity;", "levelModelList", "", "Lcom/finogeeks/lib/applet/page/components/picker/model/PickerLevelModel;", "selectedItem", "Lkotlin/Triple;", "", "fields", ProtocolActivity.EXTRA_TITLE, "onCancel", "Lkotlin/Function0;", "", "onConfirm", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "year", "month", "day", "(Landroid/app/Activity;Ljava/util/List;Lkotlin/Triple;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "getContentViewId", "", "initView", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class DatePickerDialog extends com.finogeeks.lib.applet.page.n.h.dialog.a {
    private final Activity b;
    private final List<com.finogeeks.lib.applet.page.n.h.model.a> c;
    private final Triple<String, String, String> d;
    private final String e;
    private final String f;
    private final Function0<Unit> g;
    private final Function3<String, String, String, Unit> h;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.b$a */
    /* JADX INFO: compiled from: DatePickerDialog.kt */
    static final class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            Function0 function0 = DatePickerDialog.this.g;
            if (function0 != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.b$b */
    /* JADX INFO: compiled from: DatePickerDialog.kt */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DatePickerDialog.this.cancel();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.b$c */
    /* JADX INFO: compiled from: DatePickerDialog.kt */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String strA;
            String strA2;
            String strA3;
            com.finogeeks.lib.applet.page.n.h.model.a aVar = (com.finogeeks.lib.applet.page.n.h.model.a) ((LinkagePickerView) DatePickerDialog.this.findViewById(R.id.lpv)).getLinkage1SelectedItem();
            if (aVar == null || (strA = aVar.a()) == null) {
                strA = "0000";
            }
            String str = strA;
            com.finogeeks.lib.applet.page.n.h.model.a aVar2 = (com.finogeeks.lib.applet.page.n.h.model.a) ((LinkagePickerView) DatePickerDialog.this.findViewById(R.id.lpv)).getLinkage2SelectedItem();
            if (aVar2 == null || (strA2 = aVar2.a()) == null) {
                strA2 = "00";
            }
            com.finogeeks.lib.applet.page.n.h.model.a aVar3 = (com.finogeeks.lib.applet.page.n.h.model.a) ((LinkagePickerView) DatePickerDialog.this.findViewById(R.id.lpv)).getLinkage3SelectedItem();
            String str2 = (aVar3 == null || (strA3 = aVar3.a()) == null) ? "00" : strA3;
            Function3 function3 = DatePickerDialog.this.h;
            if (function3 != null) {
                String string = DatePickerDialog.this.getContext().getString(R.string.fin_time_picker_year);
                Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.string.fin_time_picker_year)");
                String strReplace$default = StringsKt.replace$default(str, string, "", false, 4, (Object) null);
                String string2 = DatePickerDialog.this.getContext().getString(R.string.fin_time_picker_month);
                Intrinsics.checkExpressionValueIsNotNull(string2, "context.getString(R.string.fin_time_picker_month)");
                String strReplace$default2 = StringsKt.replace$default(strA2, string2, "", false, 4, (Object) null);
                String string3 = DatePickerDialog.this.getContext().getString(R.string.fin_time_picker_day);
                Intrinsics.checkExpressionValueIsNotNull(string3, "context.getString(R.string.fin_time_picker_day)");
            }
            DatePickerDialog.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.b$d */
    /* JADX INFO: compiled from: DatePickerDialog.kt */
    public static final class d implements com.finogeeks.lib.applet.externallib.picker.b.b {
        d() {
        }

        @Override // com.finogeeks.lib.applet.externallib.picker.b.b
        public void a(WheelView firstWv, WheelView wheelView, WheelView wheelView2) {
            Intrinsics.checkParameterIsNotNull(firstWv, "firstWv");
            if (wheelView != null && wheelView.getVisibility() == 0) {
                com.finogeeks.lib.applet.page.n.h.model.a aVar = (com.finogeeks.lib.applet.page.n.h.model.a) firstWv.getSelectedItem();
                wheelView.a(aVar != null ? aVar.d() : 0, aVar != null ? aVar.c() : 11, WheelView.e.CANT_SCROLL);
            }
            if (wheelView2 == null || wheelView2.getVisibility() != 0) {
                return;
            }
            com.finogeeks.lib.applet.page.n.h.model.a aVar2 = wheelView != null ? (com.finogeeks.lib.applet.page.n.h.model.a) wheelView.getSelectedItem() : null;
            wheelView2.a(aVar2 != null ? aVar2.d() : 0, aVar2 != null ? aVar2.c() : 30, WheelView.e.CANT_SCROLL);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DatePickerDialog(Activity activity, List<com.finogeeks.lib.applet.page.n.h.model.a> levelModelList, Triple<String, String, String> selectedItem, String fields, String str, Function0<Unit> function0, Function3<? super String, ? super String, ? super String, Unit> function3) {
        super(activity);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(levelModelList, "levelModelList");
        Intrinsics.checkParameterIsNotNull(selectedItem, "selectedItem");
        Intrinsics.checkParameterIsNotNull(fields, "fields");
        this.b = activity;
        this.c = levelModelList;
        this.d = selectedItem;
        this.e = fields;
        this.f = str;
        this.g = function0;
        this.h = function3;
    }

    @Override // com.finogeeks.lib.applet.page.n.h.dialog.a
    public int a() {
        return R.layout.fin_applet_datetime_picker_dialog;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x00aa  */
    @Override // com.finogeeks.lib.applet.page.n.h.dialog.a
    public void b() {
        String strA;
        String strA2;
        setOnCancelListener(new a());
        ((OrientationListenLayout) findViewById(R.id.root)).setOnOrientationChangedListener(this);
        ((LinkagePickerView) findViewById(R.id.lpv)).setResetSelectedPosition(false);
        ((LinkagePickerView) findViewById(R.id.lpv)).setAutoFitTextSize(true);
        String str = this.e;
        int iHashCode = str.hashCode();
        if (iHashCode != 3704893) {
            if (iHashCode == 104080000 && str.equals("month")) {
                ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage1WheelView().setVisibility(0);
                ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2WheelView().setVisibility(0);
                ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3WheelView().setVisibility(8);
            } else {
                ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage1WheelView().setVisibility(0);
                ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2WheelView().setVisibility(0);
                ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3WheelView().setVisibility(0);
            }
        } else if (str.equals("year")) {
            ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage1WheelView().setVisibility(0);
            ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2WheelView().setVisibility(8);
            ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3WheelView().setVisibility(8);
        } else {
            ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage1WheelView().setVisibility(0);
            ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2WheelView().setVisibility(0);
            ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3WheelView().setVisibility(0);
        }
        ((LinkagePickerView) findViewById(R.id.lpv)).setTextFormatter(new com.finogeeks.lib.applet.page.n.h.b.a(this.b));
        ((LinkagePickerView) findViewById(R.id.lpv)).a(this.c, new com.finogeeks.lib.applet.page.n.h.d.b());
        ((LinkagePickerView) findViewById(R.id.lpv)).setVisibleItems(7);
        ((LinkagePickerView) findViewById(R.id.lpv)).setTextSize(18.0f);
        ((LinkagePickerView) findViewById(R.id.lpv)).setCurved(true);
        ((LinkagePickerView) findViewById(R.id.lpv)).setSelectedTextColorRes(R.color.fin_color_text_picker_auto);
        ((LinkagePickerView) findViewById(R.id.lpv)).setNormalTextColorRes(R.color.fin_color_unselected_text_picker_auto);
        ((LinkagePickerView) findViewById(R.id.lpv)).setShowDivider(true);
        ((LinkagePickerView) findViewById(R.id.lpv)).setDividerColorRes(R.color.fin_color_divider_picker_auto);
        ((LinkagePickerView) findViewById(R.id.lpv)).setDividerHeight(0.5f);
        ((LinkagePickerView) findViewById(R.id.lpv)).setLineSpacing(17.0f);
        String str2 = this.f;
        if (str2 == null || str2.length() == 0) {
            LinearLayout llTitle = (LinearLayout) findViewById(R.id.llTitle);
            Intrinsics.checkExpressionValueIsNotNull(llTitle, "llTitle");
            llTitle.setVisibility(8);
        } else {
            TextView tvTitle = (TextView) findViewById(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
            tvTitle.setText(this.f);
            LinearLayout llTitle2 = (LinearLayout) findViewById(R.id.llTitle);
            Intrinsics.checkExpressionValueIsNotNull(llTitle2, "llTitle");
            llTitle2.setVisibility(0);
        }
        ((Button) findViewById(R.id.btnCancel)).setOnClickListener(new b());
        ((Button) findViewById(R.id.btnConfirm)).setOnClickListener(new c());
        ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage1WheelView().setAccessibilitySelectionEventEnabled(false);
        ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2WheelView().setAccessibilitySelectionEventEnabled(false);
        ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3WheelView().setAccessibilitySelectionEventEnabled(false);
        ((LinkagePickerView) findViewById(R.id.lpv)).a(com.finogeeks.lib.applet.page.n.h.helper.a.c.a(this.b, this.d.getFirst()), com.finogeeks.lib.applet.page.n.h.helper.a.c.a(this.b, this.d.getSecond()), com.finogeeks.lib.applet.page.n.h.helper.a.c.a(this.b, this.d.getThird()), true);
        ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage1WheelView().setAccessibilitySelectionEventEnabled(true);
        ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2WheelView().setAccessibilitySelectionEventEnabled(true);
        ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3WheelView().setAccessibilitySelectionEventEnabled(true);
        com.finogeeks.lib.applet.page.n.h.model.a aVar = (com.finogeeks.lib.applet.page.n.h.model.a) ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage1SelectedItem();
        String str3 = null;
        String strA3 = aVar != null ? aVar.a() : null;
        com.finogeeks.lib.applet.page.n.h.model.a aVar2 = (com.finogeeks.lib.applet.page.n.h.model.a) ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2SelectedItem();
        if (aVar2 == null || (strA = aVar2.a()) == null || ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2WheelView().getVisibility() != 0) {
            strA = null;
        }
        com.finogeeks.lib.applet.page.n.h.model.a aVar3 = (com.finogeeks.lib.applet.page.n.h.model.a) ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3SelectedItem();
        if (aVar3 != null && (strA2 = aVar3.a()) != null && ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3WheelView().getVisibility() == 0) {
            str3 = strA2;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{strA3, strA, str3}), " ", null, null, 0, null, null, 62, null);
        OrientationListenLayout root = (OrientationListenLayout) findViewById(R.id.root);
        Intrinsics.checkExpressionValueIsNotNull(root, "root");
        a(root, strJoinToString$default);
        ((LinkagePickerView) findViewById(R.id.lpv)).setOnLinkageSelectedListener(new d());
    }
}
