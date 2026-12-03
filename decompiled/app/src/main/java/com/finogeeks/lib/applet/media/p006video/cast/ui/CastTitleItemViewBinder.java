package com.finogeeks.lib.applet.media.p006video.cast.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.f.b.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CastTitleItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0014¨\u0006\u000f"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/ui/CastTitleItemViewBinder;", "Lcom/finogeeks/lib/applet/externallib/multitype/ItemViewBinder;", "Lcom/finogeeks/lib/applet/media/video/cast/ui/CastTitleItem;", "Lcom/finogeeks/lib/applet/media/video/cast/ui/CastTitleItemViewBinder$ViewHolder;", "()V", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "ViewHolder", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class CastTitleItemViewBinder extends c<CastTitleItem, ViewHolder> {

    /* JADX INFO: compiled from: CastTitleItem.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0005\u001a\n \u0006*\u0004\u0018\u00010\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\t\u001a\n \u0006*\u0004\u0018\u00010\n0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/ui/CastTitleItemViewBinder$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "pb_fin_cast_loading", "kotlin.jvm.PlatformType", "getPb_fin_cast_loading", "()Landroid/view/View;", "tv_fin_cast_item_title", "Landroid/widget/TextView;", "getTv_fin_cast_item_title", "()Landroid/widget/TextView;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        private final View pb_fin_cast_loading;
        private final TextView tv_fin_cast_item_title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkParameterIsNotNull(itemView, "itemView");
            this.tv_fin_cast_item_title = (TextView) itemView.findViewById(R.id.tv_fin_cast_item_title);
            this.pb_fin_cast_loading = itemView.findViewById(R.id.pb_fin_cast_loading);
        }

        public final View getPb_fin_cast_loading() {
            return this.pb_fin_cast_loading;
        }

        public final TextView getTv_fin_cast_item_title() {
            return this.tv_fin_cast_item_title;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.b.c
    public void onBindViewHolder(ViewHolder holder, CastTitleItem item) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(item, "item");
        TextView tv_fin_cast_item_title = holder.getTv_fin_cast_item_title();
        Intrinsics.checkExpressionValueIsNotNull(tv_fin_cast_item_title, "holder.tv_fin_cast_item_title");
        tv_fin_cast_item_title.setText(item.getTitle());
        View pb_fin_cast_loading = holder.getPb_fin_cast_loading();
        Intrinsics.checkExpressionValueIsNotNull(pb_fin_cast_loading, "holder.pb_fin_cast_loading");
        pb_fin_cast_loading.setVisibility(item.isLoading() ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.b.c
    public ViewHolder onCreateViewHolder(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkParameterIsNotNull(inflater, "inflater");
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        View viewInflate = inflater.inflate(R.layout.fin_applet_cast_v_popup_rv_item_title, parent, false);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "inflater.inflate(\n      …      false\n            )");
        return new ViewHolder(viewInflate);
    }
}
