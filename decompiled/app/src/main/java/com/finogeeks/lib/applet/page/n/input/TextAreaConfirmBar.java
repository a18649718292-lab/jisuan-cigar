package com.finogeeks.lib.applet.page.n.input;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import com.finogeeks.lib.applet.utils.ThemeModeUtil;
import com.finogeeks.lib.applet.utils.z;
import com.umeng.analytics.pro.f;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.g, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TextAreaConfirmBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0015B\u001b\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/input/TextAreaConfirmBar;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/page/components/keyboard/IKeyboardExtension;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", f.X, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "callback", "Lcom/finogeeks/lib/applet/page/components/input/TextAreaConfirmBar$Callback;", "getCallback", "()Lcom/finogeeks/lib/applet/page/components/input/TextAreaConfirmBar$Callback;", "setCallback", "(Lcom/finogeeks/lib/applet/page/components/input/TextAreaConfirmBar$Callback;)V", "onDetachedFromWindowByDestroy", "", "onKeyboardHide", "onKeyboardShow", "height", "", "Callback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class TextAreaConfirmBar extends FrameLayout implements com.finogeeks.lib.applet.p009page.components.keyboard.a, ViewAttachLifecycleListener {
    private b b;
    private HashMap c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.g$a */
    /* JADX INFO: compiled from: TextAreaConfirmBar.kt */
    static final class a implements View.OnClickListener {
        final /* synthetic */ Context c;

        a(Context context) {
            this.c = context;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b b = TextAreaConfirmBar.this.getB();
            if (b != null) {
                b.a();
            }
            z.a(this.c, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.d.g$b */
    /* JADX INFO: compiled from: TextAreaConfirmBar.kt */
    public interface b {
        void a();

        int b();
    }

    public /* synthetic */ TextAreaConfirmBar(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public View a(int i) {
        if (this.c == null) {
            this.c = new HashMap();
        }
        View view = (View) this.c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.c.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public void a() {
    }

    public void b(int i) {
        FinAppConfig.UIConfig uiConfig = FinAppEnv.INSTANCE.getFinAppConfig().getUiConfig();
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        if (ThemeModeUtil.isNeedSetDarkMode(uiConfig, context)) {
            ((FrameLayout) a(R.id.flRoot)).setBackgroundResource(R.drawable.fin_applet_selector_text_area_confirm_bar_dark);
        } else {
            ((FrameLayout) a(R.id.flRoot)).setBackgroundResource(R.drawable.fin_applet_selector_text_area_confirm_bar_light);
        }
        b bVar = this.b;
        int iB = bVar != null ? bVar.b() : 0;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        ((FrameLayout.LayoutParams) layoutParams).bottomMargin = i - iB;
        requestLayout();
    }

    /* JADX INFO: renamed from: getCallback, reason: from getter */
    public final b getB() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
        ViewAttachLifecycleListener.b.a(this);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        this.b = null;
    }

    public final void setCallback(b bVar) {
        this.b = bVar;
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextAreaConfirmBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        LayoutInflater.from(context).inflate(R.layout.fin_applet_text_area_confirm_bar, this);
        ((TextView) a(R.id.tvComplete)).setOnClickListener(new a(context));
    }
}
