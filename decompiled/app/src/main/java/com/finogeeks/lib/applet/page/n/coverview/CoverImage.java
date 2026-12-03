package com.finogeeks.lib.applet.page.n.coverview;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.CoverParams;
import com.finogeeks.lib.applet.page.PageCore;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CoverImage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$BG\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011B-\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0013J\u0018\u0010\u001b\u001a\u00020\u001c2\u000e\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\u001eH\u0016J\u0016\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/CoverImage;", "Lcom/finogeeks/lib/applet/page/components/coverview/NonScrollCoverView;", "Lcom/finogeeks/lib/applet/page/components/coverview/CoverImageAdapter;", f.X, "Landroid/content/Context;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "parent", "Landroid/widget/FrameLayout;", "coverParams", "Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "pageCore", "Lcom/finogeeks/lib/applet/page/PageCore;", "eventCallback", "Lcom/finogeeks/lib/applet/page/components/coverview/ICover$Callback;", "imageCallback", "Lcom/finogeeks/lib/applet/page/components/coverview/CoverImage$Callback;", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/main/host/Host;Landroid/widget/FrameLayout;Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;Lcom/finogeeks/lib/applet/page/PageCore;Lcom/finogeeks/lib/applet/page/components/coverview/ICover$Callback;Lcom/finogeeks/lib/applet/page/components/coverview/CoverImage$Callback;)V", "callback", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/page/components/coverview/ICover$Callback;Lcom/finogeeks/lib/applet/page/components/coverview/CoverImage$Callback;)V", "getCallback", "()Lcom/finogeeks/lib/applet/page/components/coverview/ICover$Callback;", "coverAdapter", "getCoverAdapter", "()Lcom/finogeeks/lib/applet/page/components/coverview/CoverImageAdapter;", "getHost$finapplet_release", "()Lcom/finogeeks/lib/applet/main/host/Host;", "addChild", "", "cover", "Lcom/finogeeks/lib/applet/page/components/coverview/ICover;", "Lcom/finogeeks/lib/applet/page/components/coverview/CoverAdapter;", "onCoverImageLoaded", "width", "", "height", "Callback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class CoverImage extends NonScrollCoverView<CoverImageAdapter> {
    private final CoverImageAdapter j;
    private final Host k;
    private final ICover.a l;
    private final a m;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.b$a */
    /* JADX INFO: compiled from: CoverImage.kt */
    public interface a {
        void a(CoverImage coverImage, int i, int i2);
    }

    private CoverImage(Context context, Host host, ICover.a aVar, a aVar2) {
        super(context);
        this.k = host;
        this.l = aVar;
        this.m = aVar2;
        this.j = new CoverImageAdapter(context, this);
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.NonScrollCoverView, com.finogeeks.lib.applet.page.n.coverview.ICover
    public void a(ICover<? extends CoverAdapter> cover) {
        Intrinsics.checkParameterIsNotNull(cover, "cover");
        if (cover instanceof View) {
            cover.getCoverParams().setInScrollCoverView(getCoverParams().getInScrollCoverView());
        }
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    /* JADX INFO: renamed from: getCallback, reason: from getter */
    public ICover.a getL() {
        return this.l;
    }

    /* JADX INFO: renamed from: getHost$finapplet_release, reason: from getter */
    public final Host getK() {
        return this.k;
    }

    @Override // com.finogeeks.lib.applet.page.n.coverview.ICover
    /* JADX INFO: renamed from: getCoverAdapter, reason: from getter */
    public CoverImageAdapter getJ() {
        return this.j;
    }

    public final void a(int i, int i2) {
        a aVar = this.m;
        if (aVar != null) {
            aVar.a(this, i, i2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoverImage(Context context, Host host, FrameLayout parent, CoverParams coverParams, PageCore pageCore, ICover.a aVar, a aVar2) {
        this(context, host, aVar, aVar2);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
        a(parent, coverParams, pageCore);
    }
}
