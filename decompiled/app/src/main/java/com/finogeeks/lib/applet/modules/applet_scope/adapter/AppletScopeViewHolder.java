package com.finogeeks.lib.applet.modules.applet_scope.adapter;

import android.view.View;
import android.widget.Switch;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.finogeeks.lib.applet.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletScopeViewHolder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/adapter/AppletScopeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "titleTv", "Landroid/widget/TextView;", "getTitleTv", "()Landroid/widget/TextView;", "valueSwitch", "Landroid/widget/Switch;", "getValueSwitch", "()Landroid/widget/Switch;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletScopeViewHolder extends RecyclerView.ViewHolder {
    private final TextView titleTv;
    private final Switch valueSwitch;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletScopeViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkParameterIsNotNull(itemView, "itemView");
        TextView textView = (TextView) itemView.findViewById(R.id.titleTv);
        Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.titleTv");
        this.titleTv = textView;
        Switch r3 = (Switch) itemView.findViewById(R.id.valueSwitch);
        Intrinsics.checkExpressionValueIsNotNull(r3, "itemView.valueSwitch");
        this.valueSwitch = r3;
    }

    public final TextView getTitleTv() {
        return this.titleTv;
    }

    public final Switch getValueSwitch() {
        return this.valueSwitch;
    }
}
