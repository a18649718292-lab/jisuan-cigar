package com.finogeeks.lib.applet.p009page.view.moremenu;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.main.host.AppHost;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NormalMoreMenu.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends MoreMenu {
    private HashMap G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppHost appHost) {
        super(appHost);
        Intrinsics.checkParameterIsNotNull(appHost, "appHost");
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.MoreMenu, com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    public View a(int i) {
        if (this.G == null) {
            this.G = new HashMap();
        }
        View view = (View) this.G.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.G.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.MoreMenu
    protected void a(int i, ViewGroup.MarginLayoutParams innerMenuItemsLayoutParams, int i2, ViewGroup.MarginLayoutParams registerMenuItemsLayoutParams, int i3) {
        Intrinsics.checkParameterIsNotNull(innerMenuItemsLayoutParams, "innerMenuItemsLayoutParams");
        Intrinsics.checkParameterIsNotNull(registerMenuItemsLayoutParams, "registerMenuItemsLayoutParams");
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.MoreMenu, com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    protected View b() {
        View viewInflate = View.inflate(getContext(), R.layout.fin_applet_more_menu_normal, this);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "View.inflate(context, R.…t_more_menu_normal, this)");
        return viewInflate;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    protected void d() {
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.MoreMenu
    protected MoreMenuAdapter e() {
        MoreMenuAdapter moreMenuAdapterE = super.e();
        moreMenuAdapterE.a(R.layout.fin_applet_item_more_menu_normal);
        return moreMenuAdapterE;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    protected int getContentBackgroundColor() {
        return ContextCompat.getColor(getContext(), R.color.fin_color_bg_normal_more_menu_auto);
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    protected int getContentBackgroundResource() {
        return R.drawable.fin_applet_shape_normal_more_menu;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.moremenu.AbsMoreMenu
    protected RecyclerView.ItemDecoration getItemDecoration() {
        return null;
    }
}
