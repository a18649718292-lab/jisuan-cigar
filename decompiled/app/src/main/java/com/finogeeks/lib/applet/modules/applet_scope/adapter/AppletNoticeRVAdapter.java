package com.finogeeks.lib.applet.modules.applet_scope.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.p012rest.model.TemplateChannelInfo;
import com.finogeeks.lib.applet.p012rest.model.TemplateInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletNoticeRVAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0016J\u0016\u0010\u0015\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/adapter/AppletNoticeRVAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "appId", "", "list", "", "Lcom/finogeeks/lib/applet/rest/model/TemplateInfo;", "itemClick", "Lkotlin/Function1;", "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateItems", "newList", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletNoticeRVAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final String appId;
    private final Function1<TemplateInfo, Unit> itemClick;
    private List<TemplateInfo> list;

    /* JADX WARN: Multi-variable type inference failed */
    public AppletNoticeRVAdapter(String appId, List<TemplateInfo> list, Function1<? super TemplateInfo, Unit> itemClick) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(list, "list");
        Intrinsics.checkParameterIsNotNull(itemClick, "itemClick");
        this.appId = appId;
        this.list = list;
        this.itemClick = itemClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        final TemplateInfo templateInfo = this.list.get(position);
        View view = holder.itemView;
        TextView titleTv = (TextView) view.findViewById(R.id.titleTv);
        Intrinsics.checkExpressionValueIsNotNull(titleTv, "titleTv");
        titleTv.setText(templateInfo.getTitle());
        ArrayList arrayList = new ArrayList();
        for (TemplateChannelInfo templateChannelInfo : templateInfo.getChannels()) {
            if (templateChannelInfo.getChannelStatus() == 1) {
                arrayList.add(templateChannelInfo.getChannelName());
            }
        }
        if (arrayList.size() == 0) {
            TextView detailTv = (TextView) view.findViewById(R.id.detailTv);
            Intrinsics.checkExpressionValueIsNotNull(detailTv, "detailTv");
            detailTv.setText(view.getContext().getString(R.string.fat_message_not_receive));
        } else {
            TextView detailTv2 = (TextView) view.findViewById(R.id.detailTv);
            Intrinsics.checkExpressionValueIsNotNull(detailTv2, "detailTv");
            detailTv2.setText(CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null));
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.modules.applet_scope.adapter.AppletNoticeRVAdapter$onBindViewHolder$$inlined$apply$lambda$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.this$0.itemClick.invoke(templateInfo);
            }
        });
        View view2 = holder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view2, "holder.itemView");
        int width = view2.getWidth();
        if (width <= 0) {
            holder.itemView.post(new Runnable() { // from class: com.finogeeks.lib.applet.modules.applet_scope.adapter.AppletNoticeRVAdapter.onBindViewHolder.2
                @Override // java.lang.Runnable
                public final void run() {
                    View view3 = holder.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(view3, "holder.itemView");
                    TextView textView = (TextView) view3.findViewById(R.id.detailTv);
                    Intrinsics.checkExpressionValueIsNotNull(textView, "holder.itemView.detailTv");
                    View view4 = holder.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(view4, "holder.itemView");
                    textView.setMaxWidth((view4.getWidth() / 2) - 30);
                }
            });
            return;
        }
        View view3 = holder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view3, "holder.itemView");
        TextView textView = (TextView) view3.findViewById(R.id.detailTv);
        Intrinsics.checkExpressionValueIsNotNull(textView, "holder.itemView.detailTv");
        textView.setMaxWidth((width / 2) - 30);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        final View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.fin_applet_item_detail, parent, false);
        return new RecyclerView.ViewHolder(viewInflate) { // from class: com.finogeeks.lib.applet.modules.applet_scope.adapter.AppletNoticeRVAdapter.onCreateViewHolder.1
        };
    }

    public final void updateItems(List<TemplateInfo> newList) {
        Intrinsics.checkParameterIsNotNull(newList, "newList");
        this.list = newList;
        notifyDataSetChanged();
    }
}
