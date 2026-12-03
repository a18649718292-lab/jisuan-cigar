package com.finogeeks.lib.applet.page.n.h.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.externallib.wheel.WheelView;
import com.finogeeks.lib.applet.widget.OrientationListenLayout;
import com.umeng.analytics.pro.f;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: NormalPickerDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001Bj\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012%\b\u0002\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/picker/dialog/NormalPickerDialog;", "Lcom/finogeeks/lib/applet/page/components/picker/dialog/BasePickerDialog;", f.X, "Landroid/content/Context;", "levelModelList", "", "Lcom/finogeeks/lib/applet/page/components/picker/model/PickerLevelModel;", "selectedPosition", "", ProtocolActivity.EXTRA_TITLE, "", "onCancel", "Lkotlin/Function0;", "", "onConfirm", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "index", "(Landroid/content/Context;Ljava/util/List;ILjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getContentViewId", "initView", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class NormalPickerDialog extends com.finogeeks.lib.applet.page.n.h.dialog.a {
    private final List<com.finogeeks.lib.applet.page.n.h.model.a> b;
    private final int c;
    private final String d;
    private final Function0<Unit> e;
    private final Function1<Integer, Unit> f;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.d$a */
    /* JADX INFO: compiled from: NormalPickerDialog.kt */
    static final class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            Function0 function0 = NormalPickerDialog.this.e;
            if (function0 != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.d$b */
    /* JADX INFO: compiled from: NormalPickerDialog.kt */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NormalPickerDialog.this.cancel();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.h.a.d$c */
    /* JADX INFO: compiled from: NormalPickerDialog.kt */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Function1 function1 = NormalPickerDialog.this.f;
            if (function1 != null) {
            }
            NormalPickerDialog.this.dismiss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NormalPickerDialog(Context context, List<com.finogeeks.lib.applet.page.n.h.model.a> levelModelList, int i, String str, Function0<Unit> function0, Function1<? super Integer, Unit> function1) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(levelModelList, "levelModelList");
        this.b = levelModelList;
        this.c = i;
        this.d = str;
        this.e = function0;
        this.f = function1;
    }

    @Override // com.finogeeks.lib.applet.page.n.h.dialog.a
    public int a() {
        return R.layout.fin_applet_normal_picker_dialog;
    }

    @Override // com.finogeeks.lib.applet.page.n.h.dialog.a
    public void b() {
        setOnCancelListener(new a());
        ((OrientationListenLayout) findViewById(R.id.root)).setOnOrientationChangedListener(this);
        ((WheelView) findViewById(R.id.wv)).setAutoFitTextSize(true);
        ((WheelView) findViewById(R.id.wv)).setTextFormatter(new com.finogeeks.lib.applet.page.n.h.b.b());
        ((WheelView) findViewById(R.id.wv)).setData(this.b);
        ((WheelView) findViewById(R.id.wv)).setTextSize(18.0f);
        ((WheelView) findViewById(R.id.wv)).setCurved(true);
        ((WheelView) findViewById(R.id.wv)).setSelectedTextColorRes(R.color.fin_color_text_picker_auto);
        ((WheelView) findViewById(R.id.wv)).setNormalTextColorRes(R.color.fin_color_unselected_text_picker_auto);
        ((WheelView) findViewById(R.id.wv)).setVisibleItems(7);
        ((WheelView) findViewById(R.id.wv)).setShowDivider(true);
        ((WheelView) findViewById(R.id.wv)).setDividerColorRes(R.color.fin_color_divider_picker_auto);
        ((WheelView) findViewById(R.id.wv)).setDividerHeight(0.5f);
        ((WheelView) findViewById(R.id.wv)).setLineSpacing(17.0f);
        String str = this.d;
        if (str == null || str.length() == 0) {
            LinearLayout llTitle = (LinearLayout) findViewById(R.id.llTitle);
            Intrinsics.checkExpressionValueIsNotNull(llTitle, "llTitle");
            llTitle.setVisibility(8);
        } else {
            TextView tvTitle = (TextView) findViewById(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
            tvTitle.setText(this.d);
            LinearLayout llTitle2 = (LinearLayout) findViewById(R.id.llTitle);
            Intrinsics.checkExpressionValueIsNotNull(llTitle2, "llTitle");
            llTitle2.setVisibility(0);
        }
        ((Button) findViewById(R.id.btnCancel)).setOnClickListener(new b());
        ((Button) findViewById(R.id.btnConfirm)).setOnClickListener(new c());
        ((WheelView) findViewById(R.id.wv)).setAccessibilitySelectionEventEnabled(false);
        WheelView.a((WheelView) findViewById(R.id.wv), this.c, false, 0, 6, (Object) null);
        ((WheelView) findViewById(R.id.wv)).setAccessibilitySelectionEventEnabled(true);
        OrientationListenLayout root = (OrientationListenLayout) findViewById(R.id.root);
        Intrinsics.checkExpressionValueIsNotNull(root, "root");
        com.finogeeks.lib.applet.page.n.h.model.a aVar = (com.finogeeks.lib.applet.page.n.h.model.a) ((WheelView) findViewById(R.id.wv)).getSelectedItem();
        a(root, aVar != null ? aVar.a() : null);
    }
}
