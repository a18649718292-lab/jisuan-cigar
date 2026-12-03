package com.finogeeks.lib.applet.p009page.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.appletloadinglayout.IFinAppletLoadingPage;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ErrorView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/ErrorView;", "Landroid/widget/FrameLayout;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "callback", "Lcom/finogeeks/lib/applet/page/view/ErrorView$Callback;", "getCallback", "()Lcom/finogeeks/lib/applet/page/view/ErrorView$Callback;", "setCallback", "(Lcom/finogeeks/lib/applet/page/view/ErrorView$Callback;)V", "orientation", "", "onConfigurationChanged", "", "newConfig", "Landroid/content/res/Configuration;", "setTitle", ProtocolActivity.EXTRA_TITLE, "", "showNextButton", "show", "", "Callback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class ErrorView extends FrameLayout {
    private b b;
    private int c;
    private HashMap d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.b$a */
    /* JADX INFO: compiled from: ErrorView.kt */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b b = ErrorView.this.getB();
            if (b != null) {
                b.a();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.b$b */
    /* JADX INFO: compiled from: ErrorView.kt */
    public interface b {
        void a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorView(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        setBackgroundColor(ContextCompat.getColor(getContext(), R.color.fin_color_bg_pure_auto));
        Context context = getContext();
        IFinAppletLoadingPage l = host.getL();
        FrameLayout.inflate(context, l != null ? l.getFailureLayoutRes() : R.layout.fin_applet_fin_applet_default_failure_layout, this);
        TextView textView = (TextView) a(R.id.btnFailReload);
        if (textView != null) {
            textView.setOnClickListener(new a());
        }
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        Resources resources = context2.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        this.c = resources.getConfiguration().orientation;
    }

    public View a(int i) {
        if (this.d == null) {
            this.d = new HashMap();
        }
        View view = (View) this.d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.d.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void a(boolean z) {
        TextView textView = (TextView) a(R.id.btnFailReload);
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: getCallback, reason: from getter */
    public final b getB() {
        return this.b;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkParameterIsNotNull(newConfig, "newConfig");
        int i = this.c;
        int i2 = newConfig.orientation;
        if (i != i2) {
            this.c = i2;
            TextView textView = (TextView) findViewById(R.id.btnFailReload);
            ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) (layoutParams instanceof ViewGroup.MarginLayoutParams ? layoutParams : null);
            if (marginLayoutParams != null) {
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                marginLayoutParams.topMargin = (int) context.getResources().getDimension(R.dimen.fin_btn_fail_reload_margin);
                textView.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public final void setCallback(b bVar) {
        this.b = bVar;
    }

    public final void setTitle(String title) {
        Intrinsics.checkParameterIsNotNull(title, "title");
        TextView textView = (TextView) a(R.id.tvLoadingFailed);
        if (textView != null) {
            textView.setText(title);
        }
    }
}
