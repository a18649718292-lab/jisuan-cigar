package com.finogeeks.lib.applet.modules.applet_scope.adapter;

import android.view.View;
import android.widget.Switch;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletNoticeTypeViewHolder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/adapter/AppletNoticeTypeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "timeTV", "Landroid/widget/TextView;", "getTimeTV", "()Landroid/widget/TextView;", "titleTv", "getTitleTv", "valueSwitch", "Landroid/widget/Switch;", "getValueSwitch", "()Landroid/widget/Switch;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletNoticeTypeViewHolder extends RecyclerView.ViewHolder {
    private final TextView timeTV;
    private final TextView titleTv;
    private final Switch valueSwitch;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletNoticeTypeViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkParameterIsNotNull(itemView, "itemView");
        TextView textView = (TextView) itemView.findViewById(R.id.titleTv);
        Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.titleTv");
        this.titleTv = textView;
        Switch r0 = (Switch) itemView.findViewById(R.id.switchButton);
        Intrinsics.checkExpressionValueIsNotNull(r0, "itemView.switchButton");
        this.valueSwitch = r0;
        TextView textView2 = (TextView) itemView.findViewById(R.id.timeTv);
        Intrinsics.checkExpressionValueIsNotNull(textView2, "itemView.timeTv");
        this.timeTV = textView2;
    }

    public final TextView getTimeTV() {
        return this.timeTV;
    }

    public final TextView getTitleTv() {
        return this.titleTv;
    }

    public final Switch getValueSwitch() {
        return this.valueSwitch;
    }
}
