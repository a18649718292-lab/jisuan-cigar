package com.finogeeks.lib.applet.page.n.h.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.externallib.picker.LinkagePickerView;
import com.finogeeks.lib.applet.page.n.h.model.RegionModel;
import com.finogeeks.lib.applet.widget.OrientationListenLayout;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: RegionPickerDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B¬\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012O\b\u0002\u0010\u0010\u001aI\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u000bH\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000RU\u0010\u0010\u001aI\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/picker/dialog/RegionPickerDialog;", "Lcom/finogeeks/lib/applet/page/components/picker/dialog/BasePickerDialog;", f.X, "Landroid/content/Context;", "level", "", "levelModelList", "", "Lcom/finogeeks/lib/applet/page/components/picker/model/RegionModel;", "selectedItemPosition", "Lkotlin/Triple;", "", ProtocolActivity.EXTRA_TITLE, "onCancel", "Lkotlin/Function0;", "", "onConfirm", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "provinceIndex", "cityIndex", "areaIndex", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Lkotlin/Triple;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "getContentViewId", "initView", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class RegionPickerDialog extends com.finogeeks.lib.applet.page.n.h.dialog.a {
    private final String b;
    private final List<RegionModel> c;
    private final Triple<Integer, Integer, Integer> d;
    private final String e;
    private final Function0<Unit> f;
    private final Function3<Integer, Integer, Integer, Unit> g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.e$a */
    /* JADX INFO: compiled from: RegionPickerDialog.kt */
    static final class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            Function0 function0 = RegionPickerDialog.this.f;
            if (function0 != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.e$b */
    /* JADX INFO: compiled from: RegionPickerDialog.kt */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RegionPickerDialog.this.cancel();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.e$c */
    /* JADX INFO: compiled from: RegionPickerDialog.kt */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Function3 function3 = RegionPickerDialog.this.g;
            if (function3 != null) {
            }
            RegionPickerDialog.this.dismiss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RegionPickerDialog(Context context, String level, List<RegionModel> levelModelList, Triple<Integer, Integer, Integer> selectedItemPosition, String str, Function0<Unit> function0, Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(level, "level");
        Intrinsics.checkParameterIsNotNull(levelModelList, "levelModelList");
        Intrinsics.checkParameterIsNotNull(selectedItemPosition, "selectedItemPosition");
        this.b = level;
        this.c = levelModelList;
        this.d = selectedItemPosition;
        this.e = str;
        this.f = function0;
        this.g = function3;
    }

    @Override // com.finogeeks.lib.applet.page.n.h.dialog.a
    public int a() {
        return R.layout.fin_applet_region_picker_dialog;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x00cd  */
    @Override // com.finogeeks.lib.applet.page.n.h.dialog.a
    public void b() {
        String a2;
        String strC;
        setOnCancelListener(new a());
        ((OrientationListenLayout) findViewById(R.id.root)).setOnOrientationChangedListener(this);
        ((LinkagePickerView) findViewById(R.id.lpv)).setAutoFitTextSize(true);
        ((LinkagePickerView) findViewById(R.id.lpv)).setTextFormatter(new com.finogeeks.lib.applet.page.n.h.b.c());
        ((LinkagePickerView) findViewById(R.id.lpv)).a(this.c, new com.finogeeks.lib.applet.page.n.h.d.c());
        ((LinkagePickerView) findViewById(R.id.lpv)).setVisibleItems(7);
        String str = this.b;
        int iHashCode = str.hashCode();
        if (iHashCode != -987485392) {
            if (iHashCode == 3053931 && str.equals("city")) {
                ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage1WheelView().setVisibility(0);
                ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2WheelView().setVisibility(0);
                ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3WheelView().setVisibility(8);
            } else {
                ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage1WheelView().setVisibility(0);
                ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2WheelView().setVisibility(0);
                ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3WheelView().setVisibility(0);
            }
        } else if (str.equals("province")) {
            ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage1WheelView().setVisibility(0);
            ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2WheelView().setVisibility(8);
            ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3WheelView().setVisibility(8);
        } else {
            ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage1WheelView().setVisibility(0);
            ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2WheelView().setVisibility(0);
            ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3WheelView().setVisibility(0);
        }
        ((LinkagePickerView) findViewById(R.id.lpv)).setTextSize(18.0f);
        ((LinkagePickerView) findViewById(R.id.lpv)).setCurved(true);
        ((LinkagePickerView) findViewById(R.id.lpv)).setSelectedTextColorRes(R.color.fin_color_text_picker_auto);
        ((LinkagePickerView) findViewById(R.id.lpv)).setNormalTextColorRes(R.color.fin_color_unselected_text_picker_auto);
        ((LinkagePickerView) findViewById(R.id.lpv)).setShowDivider(true);
        ((LinkagePickerView) findViewById(R.id.lpv)).setDividerColorRes(R.color.fin_color_divider_picker_auto);
        ((LinkagePickerView) findViewById(R.id.lpv)).setDividerHeight(0.5f);
        ((LinkagePickerView) findViewById(R.id.lpv)).setLineSpacing(17.0f);
        String str2 = this.e;
        if (str2 == null || str2.length() == 0) {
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
        ((Button) findViewById(R.id.btnCancel)).setOnClickListener(new b());
        ((Button) findViewById(R.id.btnConfirm)).setOnClickListener(new c());
        ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage1WheelView().setAccessibilitySelectionEventEnabled(false);
        ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2WheelView().setAccessibilitySelectionEventEnabled(false);
        ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3WheelView().setAccessibilitySelectionEventEnabled(false);
        ((LinkagePickerView) findViewById(R.id.lpv)).a(this.d.getFirst().intValue(), this.d.getSecond().intValue(), this.d.getThird().intValue());
        ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage1WheelView().setAccessibilitySelectionEventEnabled(true);
        ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2WheelView().setAccessibilitySelectionEventEnabled(true);
        ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3WheelView().setAccessibilitySelectionEventEnabled(true);
        RegionModel regionModel = (RegionModel) ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage1SelectedItem();
        String str3 = null;
        String a3 = regionModel != null ? regionModel.getA() : null;
        RegionModel.a aVar = (RegionModel.a) ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2SelectedItem();
        if (aVar == null || (a2 = aVar.getA()) == null || ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage2WheelView().getVisibility() != 0) {
            a2 = null;
        }
        RegionModel.a.C0109a c0109a = (RegionModel.a.C0109a) ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3SelectedItem();
        if (c0109a != null && (strC = c0109a.c()) != null && ((LinkagePickerView) findViewById(R.id.lpv)).getLinkage3WheelView().getVisibility() == 0) {
            str3 = strC;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{a3, a2, str3}), " ", null, null, 0, null, null, 62, null);
        OrientationListenLayout root = (OrientationListenLayout) findViewById(R.id.root);
        Intrinsics.checkExpressionValueIsNotNull(root, "root");
        a(root, strJoinToString$default);
    }
}
