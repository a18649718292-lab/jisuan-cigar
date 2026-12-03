package com.finogeeks.lib.applet.media.p006video.cast.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.f.b.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CastDeviceItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B(\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0014J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/ui/CastDeviceItemViewBinder;", "Lcom/finogeeks/lib/applet/externallib/multitype/ItemViewBinder;", "Lcom/finogeeks/lib/applet/media/video/cast/ui/CastDeviceItem;", "Lcom/finogeeks/lib/applet/media/video/cast/ui/CastDeviceItemViewBinder$ViewHolder;", "itemClick", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "bean", "", "(Lkotlin/jvm/functions/Function1;)V", "onBindViewHolder", "holder", "item", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "ViewHolder", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class CastDeviceItemViewBinder extends c<CastDeviceItem, ViewHolder> {
    private final Function1<CastDeviceItem, Unit> itemClick;

    /* JADX INFO: compiled from: CastDeviceItem.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0005\u001a\n \u0006*\u0004\u0018\u00010\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\t\u001a\n \u0006*\u0004\u0018\u00010\n0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/ui/CastDeviceItemViewBinder$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "iv_fin_cast_selected", "kotlin.jvm.PlatformType", "getIv_fin_cast_selected", "()Landroid/view/View;", "tv_fin_cast_dev_name", "Landroid/widget/TextView;", "getTv_fin_cast_dev_name", "()Landroid/widget/TextView;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        private final View iv_fin_cast_selected;
        private final TextView tv_fin_cast_dev_name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkParameterIsNotNull(itemView, "itemView");
            this.tv_fin_cast_dev_name = (TextView) itemView.findViewById(R.id.tv_fin_cast_dev_name);
            this.iv_fin_cast_selected = itemView.findViewById(R.id.iv_fin_cast_selected);
        }

        public final View getIv_fin_cast_selected() {
            return this.iv_fin_cast_selected;
        }

        public final TextView getTv_fin_cast_dev_name() {
            return this.tv_fin_cast_dev_name;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CastDeviceItemViewBinder(Function1<? super CastDeviceItem, Unit> itemClick) {
        Intrinsics.checkParameterIsNotNull(itemClick, "itemClick");
        this.itemClick = itemClick;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.b.c
    public void onBindViewHolder(ViewHolder holder, final CastDeviceItem item) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(item, "item");
        TextView tv_fin_cast_dev_name = holder.getTv_fin_cast_dev_name();
        Intrinsics.checkExpressionValueIsNotNull(tv_fin_cast_dev_name, "holder.tv_fin_cast_dev_name");
        tv_fin_cast_dev_name.setText(item.getName());
        View iv_fin_cast_selected = holder.getIv_fin_cast_selected();
        Intrinsics.checkExpressionValueIsNotNull(iv_fin_cast_selected, "holder.iv_fin_cast_selected");
        iv_fin_cast_selected.setVisibility(item.isSelected() ? 0 : 8);
        final View view = holder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        final long j = 500;
        view.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastDeviceItemViewBinder$onBindViewHolder$$inlined$clickWithTrigger$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View it) {
                view.setClickable(false);
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                this.itemClick.invoke(item);
                view.postDelayed(new Runnable() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastDeviceItemViewBinder$onBindViewHolder$$inlined$clickWithTrigger$1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        view.setClickable(true);
                    }
                }, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.finogeeks.lib.applet.f.b.c
    public ViewHolder onCreateViewHolder(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkParameterIsNotNull(inflater, "inflater");
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        View viewInflate = inflater.inflate(R.layout.fin_applet_cast_v_popup_rv_item_device, parent, false);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "inflater.inflate(\n      …      false\n            )");
        return new ViewHolder(viewInflate);
    }
}
