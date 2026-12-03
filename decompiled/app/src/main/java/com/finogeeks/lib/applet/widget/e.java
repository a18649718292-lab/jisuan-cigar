package com.finogeeks.lib.applet.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.WindowKt;
import com.finogeeks.lib.applet.modules.ext.w;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.ColorUtil;
import com.finogeeks.lib.applet.utils.z;

/* JADX INFO: compiled from: ModalDialog.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends Dialog {
    private View b;
    private TextView c;
    private TextView d;
    private ScrollView e;
    private EditText f;
    private TextView g;
    private TextView h;
    private View.OnClickListener i;
    private f j;

    /* JADX INFO: compiled from: ModalDialog.java */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (e.this.i != null) {
                e.this.i.onClick(view);
            }
            e.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: ModalDialog.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (e.this.j != null) {
                e.this.j.a(e.this.f.getText().toString(), e.this.a());
            }
            e.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: ModalDialog.java */
    class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            e.this.c.setText((CharSequence) null);
            e.this.c.setVisibility(8);
            e.this.d.setText((CharSequence) null);
            e.this.d.setVisibility(8);
            e.this.f.setText((CharSequence) null);
            e.this.f.setHint((CharSequence) null);
            e.this.f.setVisibility(8);
            e.this.g.setText((CharSequence) null);
            e.this.g.setVisibility(8);
            e.this.h.setText((CharSequence) null);
            e.this.h.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: ModalDialog.java */
    class d implements OrientationListenLayout.a {
        d() {
        }

        @Override // com.finogeeks.lib.applet.widget.OrientationListenLayout.a
        public void onOrientationChanged(int i) {
            e.this.c();
            WindowKt.updateStatusBar(e.this.getWindow(), e.this.getContext(), com.finogeeks.lib.applet.main.b.b(), null, -1);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.widget.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ModalDialog.java */
    class RunnableC0217e implements Runnable {
        RunnableC0217e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.a(e.this.f);
            e.this.f.setSelection(e.this.f.getText().length());
            FLog.d("ModalDialog", "mInput.realHeight=" + e.this.f.getHeight());
        }
    }

    /* JADX INFO: compiled from: ModalDialog.java */
    public interface f {
        void a(String str, boolean z);
    }

    public e(Context context) {
        this(context, R.style.FinAppletTheme_ModalDialog);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            WindowKt.updateStatusBar(getWindow(), getContext(), com.finogeeks.lib.applet.main.b.b(), null, -1);
        }
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        d(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            WindowKt.updateStatusBar(getWindow(), getContext(), com.finogeeks.lib.applet.main.b.b(), null, -1);
            int iC = c();
            super.show();
            getWindow().setLayout(iC, -2);
            if (a()) {
                this.f.postDelayed(new RunnableC0217e(), 100L);
            }
        } catch (Exception e) {
            e.printStackTrace();
            FLog.e("ModalDialog", "show dialog exception");
        }
    }

    public e(Context context, int i) {
        super(context, i);
        a(context);
    }

    private void a(Context context) {
        View viewInflate = View.inflate(context, R.layout.fin_applet_modal_dialog, null);
        this.b = viewInflate.findViewById(R.id.dlg_btn_view);
        this.c = (TextView) viewInflate.findViewById(R.id.dlg_title);
        this.d = (TextView) viewInflate.findViewById(R.id.dlg_msg);
        this.e = (ScrollView) viewInflate.findViewById(R.id.dlg_msg_scroller);
        this.f = (EditText) viewInflate.findViewById(R.id.dlg_input);
        this.g = (TextView) viewInflate.findViewById(R.id.dlg_left_btn);
        this.h = (TextView) viewInflate.findViewById(R.id.dlg_right_btn);
        this.g.setOnClickListener(new a());
        this.h.setOnClickListener(new b());
        setOnDismissListener(new c());
        OrientationListenLayout orientationListenLayout = new OrientationListenLayout(getContext());
        orientationListenLayout.setOnOrientationChangedListener(new d());
        orientationListenLayout.addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
        setContentView(orientationListenLayout);
    }

    public void b(String str) {
        try {
            this.g.setTextColor(ColorUtil.parseRGBA(str, -16777216));
        } catch (Exception unused) {
            FLog.e("ModalDialog", String.format("setLeftButtonTextColor(%s) parse color error", str));
        }
    }

    public void c(String str) {
        try {
            this.h.setTextColor(ColorUtil.parseRGBA(str, getContext().getResources().getColor(R.color.fin_modal_dialog_text_color_ok_btn_default)));
        } catch (Exception unused) {
            FLog.e("ModalDialog", String.format("setRightButtonTextColor(%s) parse color error", str));
        }
    }

    public void d(String str) {
        if (TextUtils.isEmpty(str)) {
            this.c.setVisibility(8);
        } else {
            this.c.setText(str);
            this.c.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int c() {
        if (getContext().getResources().getConfiguration().orientation == 2) {
            this.f.setMaxLines(2);
        } else {
            this.f.setMaxLines(6);
        }
        int iMin = Math.min(ContextKt.dp2pixels(getContext(), 320), getContext().getResources().getDisplayMetrics().widthPixels - (ContextKt.dp2pixels(getContext(), 16) * 2));
        int iMin2 = (Math.min(ContextKt.dp2pixels(getContext(), 580), getContext().getResources().getDisplayMetrics().heightPixels - (ContextKt.dp2pixels(getContext(), 80) * 2)) - ContextKt.dp2pixels(getContext(), 56)) - (ContextKt.dp2pixels(getContext(), 32) * 2);
        if (w.b(this.c)) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(iMin - (ContextKt.dp2pixels(getContext(), 24) * 2), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            iMin2 -= this.c.getMeasuredHeight() + ContextKt.dp2pixels(getContext(), 16);
        }
        int iDp2pixels = iMin - (ContextKt.dp2pixels(getContext(), 24) * 2);
        if (a()) {
            Editable text = this.f.getText();
            CharSequence hint = this.f.getHint();
            CharSequence charSequence = text.length() > hint.length() ? text : hint;
            this.f.setHint((CharSequence) null);
            this.f.setText(charSequence);
            this.f.measure(View.MeasureSpec.makeMeasureSpec(iDp2pixels, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = this.f.getMeasuredHeight();
            this.f.setText(" ");
            this.f.measure(View.MeasureSpec.makeMeasureSpec(iDp2pixels, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight2 = this.f.getMeasuredHeight();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < this.f.getMaxLines(); i++) {
                sb.append(" \n");
            }
            this.f.setText(sb);
            this.f.measure(View.MeasureSpec.makeMeasureSpec(iDp2pixels, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight3 = this.f.getMeasuredHeight();
            FLog.d("ModalDialog", "preDraw oneLineHeight=" + measuredHeight2 + " maxLinesHeight=" + measuredHeight3 + " contentHeight=" + measuredHeight);
            this.f.setMinHeight(measuredHeight2);
            int iMin3 = Math.min(iMin2, measuredHeight3);
            if (iMin3 >= measuredHeight2) {
                measuredHeight2 = iMin3;
            }
            this.f.setMaxHeight(measuredHeight2);
            this.f.setHint(hint);
            this.f.setText(text);
        } else {
            this.d.measure(View.MeasureSpec.makeMeasureSpec(iDp2pixels, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight4 = this.d.getMeasuredHeight();
            CharSequence text2 = this.d.getText();
            this.d.setText(" ");
            this.d.measure(View.MeasureSpec.makeMeasureSpec(iDp2pixels, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight5 = this.d.getMeasuredHeight();
            this.d.setText(text2);
            int iMax = Math.max(Math.min(measuredHeight4, iMin2), measuredHeight5);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.e.getLayoutParams();
            layoutParams.height = iMax;
            this.e.setLayoutParams(layoutParams);
        }
        return iMin;
    }

    public void b() {
        this.g.setVisibility(8);
        this.h.setBackgroundResource(R.drawable.fin_applet_bg_modal_ok_btn_single);
        if (this.h.getVisibility() == 0) {
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
        this.i = null;
    }

    public void a(int i) {
        this.c.setMaxLines(i);
    }

    public void a(String str) {
        a(str, false, null);
    }

    public void a(String str, boolean z, String str2) {
        if (z) {
            this.f.setVisibility(0);
            this.d.setVisibility(8);
            this.e.setVisibility(8);
            this.f.setText(str);
            this.f.setHint(str2);
            return;
        }
        this.f.setVisibility(8);
        this.d.setVisibility(0);
        this.e.setVisibility(0);
        this.d.setText(str);
    }

    public void a(int i, View.OnClickListener onClickListener) {
        a(getContext().getString(i), onClickListener);
    }

    public void a(String str, View.OnClickListener onClickListener) {
        this.b.setVisibility(0);
        this.g.setText(str);
        this.g.setVisibility(0);
        this.h.setBackgroundResource(R.drawable.fin_applet_bg_modal_ok_btn);
        this.i = onClickListener;
    }

    public void a(int i, f fVar) {
        a(getContext().getString(i), fVar);
    }

    public void a(String str, f fVar) {
        this.b.setVisibility(0);
        this.h.setText(str);
        this.h.setVisibility(0);
        this.j = fVar;
    }

    public boolean a() {
        return this.f.getVisibility() == 0;
    }
}
