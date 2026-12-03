package com.finogeeks.lib.applet.p009page.view.moremenu;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.modules.ext.m;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.l, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PageMoreMenuItemView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/page/view/moremenu/PageMoreMenuItemView;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/page/view/moremenu/PageMoreMenu;", "pageMoreMenu", "<init>", "(Lcom/finogeeks/lib/applet/page/view/moremenu/PageMoreMenu;)V", "", "Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuItem;", "menuItems", "", "setData", "(Ljava/util/List;)V", "Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuAdapter;", "adapter", "Lcom/finogeeks/lib/applet/page/view/moremenu/MoreMenuAdapter;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class PageMoreMenuItemView extends FrameLayout {
    private final MoreMenuAdapter b;
    private HashMap c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.page.view.moremenu.l$a */
    /* JADX INFO: compiled from: PageMoreMenuItemView.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageMoreMenuItemView(PageMoreMenu pageMoreMenu) {
        super(pageMoreMenu.getContext());
        Intrinsics.checkParameterIsNotNull(pageMoreMenu, "pageMoreMenu");
        LayoutInflater.from(getContext()).inflate(R.layout.fin_applet_more_menu_page_item_view, this);
        RecyclerView recyclerView = (RecyclerView) a(R.id.rvMenuItems);
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 4));
        recyclerView.addItemDecoration(new k(4, m.a((View) recyclerView, 20.0f), m.a((View) recyclerView, 12.0f), m.a((View) recyclerView, 14.0f)));
        MoreMenuAdapter moreMenuAdapterE = pageMoreMenu.e();
        this.b = moreMenuAdapterE;
        recyclerView.setAdapter(moreMenuAdapterE);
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

    public final void setData(List<MoreMenuItem> menuItems) {
        Intrinsics.checkParameterIsNotNull(menuItems, "menuItems");
        this.b.a(menuItems);
    }
}
