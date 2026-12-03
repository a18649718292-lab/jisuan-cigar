package com.finogeeks.lib.applet.p009page.components.canvas._2d.step;

import android.content.Context;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AsyncDrawAction.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J3\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\tH&¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/canvas/_2d/step/AsyncDrawAction;", "R", "Lcom/finogeeks/lib/applet/page/components/canvas/_2d/step/OnDrawAction;", "()V", "execute", "", f.X, "Landroid/content/Context;", "onResult", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class AsyncDrawAction<R> implements OnDrawAction {
    public abstract void execute(Context context, Function1<? super R, Unit> onResult);
}
