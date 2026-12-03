package com.finogeeks.lib.applet.page.n.coverview;

import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.CoverParams;
import com.finogeeks.lib.applet.page.n.coverview.CoverAdapter;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.i, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ICover.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001$J\u0018\u0010 \u001a\u00020!2\u000e\u0010\"\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0000H&J\u0010\u0010#\u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u0016H&R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u00020\u0016X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\u0000X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/ICover;", "T", "Lcom/finogeeks/lib/applet/page/components/coverview/CoverAdapter;", "", "callback", "Lcom/finogeeks/lib/applet/page/components/coverview/ICover$Callback;", "getCallback", "()Lcom/finogeeks/lib/applet/page/components/coverview/ICover$Callback;", "childTouchDownEvent", "", "getChildTouchDownEvent", "()Z", "setChildTouchDownEvent", "(Z)V", "contentView", "Landroid/widget/FrameLayout;", "getContentView", "()Landroid/widget/FrameLayout;", "coverAdapter", "getCoverAdapter", "()Lcom/finogeeks/lib/applet/page/components/coverview/CoverAdapter;", "coverParams", "Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "getCoverParams", "()Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "setCoverParams", "(Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;)V", "parentCover", "getParentCover", "()Lcom/finogeeks/lib/applet/page/components/coverview/ICover;", "setParentCover", "(Lcom/finogeeks/lib/applet/page/components/coverview/ICover;)V", "addChild", "", "cover", "update", "Callback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface ICover<T extends CoverAdapter> {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.i$a */
    /* JADX INFO: compiled from: ICover.kt */
    public interface a {
        void a(ICover<? extends CoverAdapter> iCover, MotionEvent motionEvent);

        void b(ICover<? extends CoverAdapter> iCover, MotionEvent motionEvent);

        void c(ICover<? extends CoverAdapter> iCover, MotionEvent motionEvent);

        void d(ICover<? extends CoverAdapter> iCover, MotionEvent motionEvent);

        void f(ICover<? extends CoverAdapter> iCover, MotionEvent motionEvent);
    }

    void a(ICover<? extends CoverAdapter> iCover);

    void a(CoverParams coverParams);

    a getCallback();

    FrameLayout getContentView();

    T getCoverAdapter();

    CoverParams getCoverParams();

    ICover<? extends CoverAdapter> getParentCover();

    void setChildTouchDownEvent(boolean z);

    void setCoverParams(CoverParams coverParams);
}
