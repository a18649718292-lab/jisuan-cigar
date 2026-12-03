package com.finogeeks.lib.applet.page.n.coverview;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.h.video.PlayerWindow;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayer;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.AnimateParams;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.CoverParams;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.FinalStyle;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.RemoveParams;
import com.finogeeks.lib.applet.page.PageCore;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.h, reason: from Kotlin metadata */
/* JADX INFO: compiled from: CoversManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001_BU\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ!\u0010\u001d\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010$JE\u0010(\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u00162\u0018\u0010'\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u000f0%H\u0016¢\u0006\u0004\b(\u0010)J#\u0010*\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b*\u0010\u001aJ#\u0010+\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b+\u0010\u001aJ#\u0010,\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b,\u0010\u001aJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/H\u0016¢\u0006\u0004\b\u0010\u00102J'\u00108\u001a\u00020\u000f2\u000e\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u000204032\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J'\u0010:\u001a\u00020\u000f2\u000e\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u000204032\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b:\u00109J'\u0010;\u001a\u00020\u000f2\u000e\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u000204032\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b;\u00109J'\u0010<\u001a\u00020\u000f2\u000e\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u000204032\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b<\u00109J'\u0010=\u001a\u00020\u000f2\u000e\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u000204032\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b=\u00109J'\u0010>\u001a\u00020\u000f2\u000e\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u000204032\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b>\u00109J+\u0010?\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b?\u0010@J#\u0010A\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bA\u0010\u001aJ#\u0010B\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bB\u0010\u001aJ#\u0010C\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bC\u0010\u001aJ/\u0010E\u001a\u00020\u000f2\u0006\u0010D\u001a\u00020\u00162\u000e\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u000204032\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bE\u0010FJ+\u0010G\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\bG\u0010@J#\u0010H\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bH\u0010\u001aJ#\u0010I\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bI\u0010\u001aJ#\u0010J\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bJ\u0010\u001aR#\u0010Q\u001a\n L*\u0004\u0018\u00010K0K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010RR\u001b\u0010W\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010N\u001a\u0004\bU\u0010VR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010XR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010YR\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010ZR4\u0010\u000b\u001a\"\u0012\f\u0012\n L*\u0004\u0018\u00010\n0\n0[j\u0010\u0012\f\u0012\n L*\u0004\u0018\u00010\n0\n`\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010]R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010^R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010R¨\u0006`"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/coverview/CoversManager;", "Lcom/finogeeks/lib/applet/page/components/coverview/ICoversManager;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "Lcom/finogeeks/lib/applet/page/components/coverview/CoversLayout;", "scrollCoversLayout", "fixedCoversLayout", "", "Landroid/widget/FrameLayout;", "otherParents", "", "handleTouchEvent", "Lkotlin/Function0;", "", "onCoverImageLoaded", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/page/PageCore;Lcom/finogeeks/lib/applet/page/components/coverview/CoversLayout;Lcom/finogeeks/lib/applet/page/components/coverview/CoversLayout;Ljava/util/List;ZLkotlin/jvm/functions/Function0;)V", "viewGroup", "addOtherParent", "(Landroid/widget/FrameLayout;)V", "", "params", "callbackId", "animateCoverView", "(Ljava/lang/String;Ljava/lang/String;)V", "methodName", "callbackFailure", "callbackSuccess", "Lcom/finogeeks/lib/applet/page/components/coverview/ICover$Callback;", "createCallback", "()Lcom/finogeeks/lib/applet/page/components/coverview/ICover$Callback;", "viewId", "Landroid/view/View;", "findByViewId", "(Ljava/lang/String;)Landroid/view/View;", "Lkotlin/Function2;", "Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "constructor", "insert", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "insertImageView", "insertScrollView", "insertTextView", "Lcom/finogeeks/lib/applet/page/components/coverview/CoverImage;", "coverImage", "", "width", "height", "(Lcom/finogeeks/lib/applet/page/components/coverview/CoverImage;II)V", "Lcom/finogeeks/lib/applet/page/components/coverview/ICover;", "Lcom/finogeeks/lib/applet/page/components/coverview/CoverAdapter;", "cover", "Landroid/view/MotionEvent;", "event", "onCoverViewScrollEvent", "(Lcom/finogeeks/lib/applet/page/components/coverview/ICover;Landroid/view/MotionEvent;)V", "onTapEvent", "onTouchCancelEvent", "onTouchEndEvent", "onTouchMoveEvent", "onTouchStartEvent", "remove", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "removeImageView", "removeScrollView", "removeTextView", "eventName", "sendTouchEvent", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/page/components/coverview/ICover;Landroid/view/MotionEvent;)V", "update", "updateImageView", "updateScrollView", "updateTextView", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "context$delegate", "Lkotlin/Lazy;", "getContext", "()Landroid/content/Context;", com.umeng.analytics.pro.f.X, "Lcom/finogeeks/lib/applet/page/components/coverview/CoversLayout;", "Lcom/google/gson/Gson;", "gSon$delegate", "getGSon", "()Lcom/google/gson/Gson;", "gSon", "Z", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lkotlin/jvm/functions/Function0;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "Lcom/finogeeks/lib/applet/page/PageCore;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class CoversManager implements j {
    static final /* synthetic */ KProperty[] j = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CoversManager.class), com.umeng.analytics.pro.f.X, "getContext()Landroid/content/Context;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CoversManager.class), "gSon", "getGSon()Lcom/google/gson/Gson;"))};
    private final Lazy a;
    private final Lazy b;
    private final ArrayList<FrameLayout> c;
    private final Host d;
    private final PageCore e;
    private final CoversLayout f;
    private final CoversLayout g;
    private final boolean h;
    private final Function0<Unit> i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.h$a */
    /* JADX INFO: compiled from: CoversManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.h$b */
    /* JADX INFO: compiled from: CoversManager.kt */
    static final class b implements Runnable {
        final /* synthetic */ float b;
        final /* synthetic */ float c;
        final /* synthetic */ Ref.ObjectRef d;

        b(float f, float f2, FinalStyle finalStyle, Ref.ObjectRef objectRef, float f3, float f4) {
            this.b = f;
            this.c = f2;
            this.d = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            if (((View) this.d.element).getVisibility() == 0 || this.b == 0.0f || this.c == 0.0f) {
                return;
            }
            ((View) this.d.element).setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.h$c */
    /* JADX INFO: compiled from: CoversManager.kt */
    static final class c implements Runnable {
        final /* synthetic */ float b;
        final /* synthetic */ float c;
        final /* synthetic */ Ref.ObjectRef d;

        c(float f, float f2, FinalStyle finalStyle, Ref.ObjectRef objectRef, float f3, float f4) {
            this.b = f;
            this.c = f2;
            this.d = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            if (this.b == 0.0f || this.c == 0.0f) {
                ((View) this.d.element).setVisibility(8);
            } else {
                ((View) this.d.element).setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.h$d */
    /* JADX INFO: compiled from: CoversManager.kt */
    static final class d extends Lambda implements Function0<Context> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Context invoke() {
            return CoversManager.this.f.getContext();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.h$e */
    /* JADX INFO: compiled from: CoversManager.kt */
    public static final class e implements ICover.a {
        e() {
        }

        @Override // com.finogeeks.lib.applet.page.n.coverview.ICover.a
        public void a(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
            Intrinsics.checkParameterIsNotNull(cover, "cover");
            Intrinsics.checkParameterIsNotNull(event, "event");
            CoversManager.this.c(cover, event);
        }

        @Override // com.finogeeks.lib.applet.page.n.coverview.ICover.a
        public void b(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
            Intrinsics.checkParameterIsNotNull(cover, "cover");
            Intrinsics.checkParameterIsNotNull(event, "event");
            CoversManager.this.d(cover, event);
        }

        @Override // com.finogeeks.lib.applet.page.n.coverview.ICover.a
        public void c(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
            Intrinsics.checkParameterIsNotNull(cover, "cover");
            Intrinsics.checkParameterIsNotNull(event, "event");
            CoversManager.this.e(cover, event);
        }

        @Override // com.finogeeks.lib.applet.page.n.coverview.ICover.a
        public void d(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
            Intrinsics.checkParameterIsNotNull(cover, "cover");
            Intrinsics.checkParameterIsNotNull(event, "event");
            CoversManager.this.f(cover, event);
        }

        @Override // com.finogeeks.lib.applet.page.n.coverview.ICover.a
        public void f(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
            Intrinsics.checkParameterIsNotNull(cover, "cover");
            Intrinsics.checkParameterIsNotNull(event, "event");
            CoversManager.this.b(cover, event);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.h$f */
    /* JADX INFO: compiled from: CoversManager.kt */
    static final class f extends Lambda implements Function0<Gson> {
        public static final f b = new f();

        f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Gson invoke() {
            return new Gson();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.h$g */
    /* JADX INFO: compiled from: CoversManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "frameLayout", "Landroid/widget/FrameLayout;", "coverParams", "Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class g extends Lambda implements Function2<FrameLayout, CoverParams, Unit> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.h$g$a */
        /* JADX INFO: compiled from: CoversManager.kt */
        public static final class a implements CoverImage.a {
            a() {
            }

            @Override // com.finogeeks.lib.applet.page.n.coverview.CoverImage.a
            public void a(CoverImage coverImage, int i, int i2) throws JSONException {
                Intrinsics.checkParameterIsNotNull(coverImage, "coverImage");
                CoversManager.this.a(coverImage, i, i2);
            }
        }

        g() {
            super(2);
        }

        public final void a(FrameLayout frameLayout, CoverParams coverParams) {
            Intrinsics.checkParameterIsNotNull(frameLayout, "frameLayout");
            Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
            Context context = CoversManager.this.b();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            new CoverImage(context, CoversManager.this.d, frameLayout, coverParams, CoversManager.this.e, CoversManager.this.a(), new a());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(FrameLayout frameLayout, CoverParams coverParams) {
            a(frameLayout, coverParams);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.h$h */
    /* JADX INFO: compiled from: CoversManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "frameLayout", "Landroid/widget/FrameLayout;", "coverParams", "Lcom/finogeeks/lib/applet/page/components/coverview/model/CoverParams;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class h extends Lambda implements Function2<FrameLayout, CoverParams, Unit> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.h$h$a */
        /* JADX INFO: compiled from: CoversManager.kt */
        public static final class a implements ScrollCoverView.a {
            a() {
            }

            @Override // com.finogeeks.lib.applet.page.n.coverview.ICover.a
            public void a(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
                Intrinsics.checkParameterIsNotNull(cover, "cover");
                Intrinsics.checkParameterIsNotNull(event, "event");
                CoversManager.this.c(cover, event);
            }

            @Override // com.finogeeks.lib.applet.page.n.coverview.ICover.a
            public void b(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
                Intrinsics.checkParameterIsNotNull(cover, "cover");
                Intrinsics.checkParameterIsNotNull(event, "event");
                CoversManager.this.d(cover, event);
            }

            @Override // com.finogeeks.lib.applet.page.n.coverview.ICover.a
            public void c(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
                Intrinsics.checkParameterIsNotNull(cover, "cover");
                Intrinsics.checkParameterIsNotNull(event, "event");
                CoversManager.this.e(cover, event);
            }

            @Override // com.finogeeks.lib.applet.page.n.coverview.ICover.a
            public void d(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
                Intrinsics.checkParameterIsNotNull(cover, "cover");
                Intrinsics.checkParameterIsNotNull(event, "event");
                CoversManager.this.f(cover, event);
            }

            @Override // com.finogeeks.lib.applet.page.n.coverview.ScrollCoverView.a
            public void e(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
                Intrinsics.checkParameterIsNotNull(cover, "cover");
                Intrinsics.checkParameterIsNotNull(event, "event");
                CoversManager.this.a(cover, event);
            }

            @Override // com.finogeeks.lib.applet.page.n.coverview.ICover.a
            public void f(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
                Intrinsics.checkParameterIsNotNull(cover, "cover");
                Intrinsics.checkParameterIsNotNull(event, "event");
                CoversManager.this.b(cover, event);
            }
        }

        h() {
            super(2);
        }

        public final void a(FrameLayout frameLayout, CoverParams coverParams) {
            Intrinsics.checkParameterIsNotNull(frameLayout, "frameLayout");
            Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
            Context context = CoversManager.this.b();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            new ScrollCoverView(context, frameLayout, coverParams, CoversManager.this.h ? new a() : null);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(FrameLayout frameLayout, CoverParams coverParams) {
            a(frameLayout, coverParams);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.b.h$i */
    /* JADX INFO: compiled from: CoversManager.kt */
    static final class i extends Lambda implements Function2<FrameLayout, CoverParams, Unit> {
        i() {
            super(2);
        }

        public final void a(FrameLayout frameLayout, CoverParams coverParams) {
            Intrinsics.checkParameterIsNotNull(frameLayout, "frameLayout");
            Intrinsics.checkParameterIsNotNull(coverParams, "coverParams");
            Context context = CoversManager.this.b();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            new com.finogeeks.lib.applet.page.n.coverview.e(context, frameLayout, coverParams, CoversManager.this.e, CoversManager.this.a());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(FrameLayout frameLayout, CoverParams coverParams) {
            a(frameLayout, coverParams);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    public CoversManager(Host host, PageCore pageCore, CoversLayout scrollCoversLayout, CoversLayout fixedCoversLayout, List<? extends FrameLayout> otherParents, boolean z, Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(scrollCoversLayout, "scrollCoversLayout");
        Intrinsics.checkParameterIsNotNull(fixedCoversLayout, "fixedCoversLayout");
        Intrinsics.checkParameterIsNotNull(otherParents, "otherParents");
        this.d = host;
        this.e = pageCore;
        this.f = scrollCoversLayout;
        this.g = fixedCoversLayout;
        this.h = z;
        this.i = function0;
        this.a = LazyKt.lazy(new d());
        this.b = LazyKt.lazy(f.b);
        this.c = new ArrayList<>(otherParents);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context b() {
        Lazy lazy = this.a;
        KProperty kProperty = j[0];
        return (Context) lazy.getValue();
    }

    private final Gson c() {
        Lazy lazy = this.b;
        KProperty kProperty = j[1];
        return (Gson) lazy.getValue();
    }

    public void g(String str, String str2) {
        a(str, str2, "removeImageView");
    }

    public void h(String str, String str2) {
        a(str, str2, "removeScrollView");
    }

    public void i(String str, String str2) {
        a(str, str2, "removeTextView");
    }

    public void j(String str, String str2) {
        b(str, str2, "updateImageView");
    }

    public void k(String str, String str2) {
        b(str, str2, "updateScrollView");
    }

    public void l(String str, String str2) {
        b(str, str2, "updateTextView");
    }

    public final void a(FrameLayout viewGroup) {
        Intrinsics.checkParameterIsNotNull(viewGroup, "viewGroup");
        this.c.add(viewGroup);
    }

    public void b(String str, String str2, String methodName) {
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        CoverParams coverParams = null;
        FLog.d$default("CoversManager", methodName + " : " + str + ", " + str2, null, 4, null);
        if (str == null || StringsKt.isBlank(str)) {
            b(str2, methodName);
            return;
        }
        try {
            coverParams = (CoverParams) c().fromJson(str, CoverParams.class);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (coverParams == null) {
            b(str2, methodName);
            return;
        }
        String viewId = coverParams.getViewId();
        KeyEvent.Callback callbackFindViewWithTag = this.f.findViewWithTag(viewId);
        if (callbackFindViewWithTag == null) {
            callbackFindViewWithTag = this.g.findViewWithTag(viewId);
        }
        if (callbackFindViewWithTag == null) {
            callbackFindViewWithTag = a(viewId);
        }
        if (callbackFindViewWithTag == null) {
            b(str2, methodName);
        } else if (!(callbackFindViewWithTag instanceof ICover)) {
            b(str2, methodName);
        } else {
            ((ICover) callbackFindViewWithTag).a(coverParams);
            c(str2, methodName);
        }
    }

    public void c(String str, String methodName) {
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        PageCore pageCore = this.e;
        if (pageCore != null) {
            pageCore.b(str, CallbackHandlerKt.apiOkString(methodName));
        }
    }

    public void d(String str, String str2) {
        a(str, str2, "insertImageView", new g());
    }

    public void e(String str, String str2) {
        a(str, str2, "insertScrollView", new h());
    }

    public void f(String str, String str2) {
        a(str, str2, "insertTextView", new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ICover.a a() {
        if (this.h) {
            return new e();
        }
        return null;
    }

    public void c(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
        Intrinsics.checkParameterIsNotNull(cover, "cover");
        Intrinsics.checkParameterIsNotNull(event, "event");
        a(cover instanceof CoverImage ? "custom_event_onCoverImageTouchCancelEvent" : "custom_event_onCoverViewTouchCancelEvent", cover, event);
    }

    public void d(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
        Intrinsics.checkParameterIsNotNull(cover, "cover");
        Intrinsics.checkParameterIsNotNull(event, "event");
        a(cover instanceof CoverImage ? "custom_event_onCoverImageTouchEndEvent" : "custom_event_onCoverViewTouchEndEvent", cover, event);
    }

    public void e(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
        Intrinsics.checkParameterIsNotNull(cover, "cover");
        Intrinsics.checkParameterIsNotNull(event, "event");
        a(cover instanceof CoverImage ? "custom_event_onCoverImageTouchMoveEvent" : "custom_event_onCoverViewTouchMoveEvent", cover, event);
    }

    public void f(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
        Intrinsics.checkParameterIsNotNull(cover, "cover");
        Intrinsics.checkParameterIsNotNull(event, "event");
        a(cover instanceof CoverImage ? "custom_event_onCoverImageTouchStartEvent" : "custom_event_onCoverViewTouchStartEvent", cover, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v16, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r7v49, types: [T, android.view.View] */
    public void a(String str, String str2) {
        float fA;
        int iA;
        AnimateParams animateParams = null;
        FLog.d$default("CoversManager", "animateCoverView : " + str + ", " + str2, null, 4, null);
        if (str == null || StringsKt.isBlank(str)) {
            b(str2, "animateCoverView");
            return;
        }
        try {
            animateParams = (AnimateParams) c().fromJson(str, AnimateParams.class);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (animateParams == null) {
            b(str2, "animateCoverView");
            return;
        }
        FinalStyle finalStyle = animateParams.getFinalStyle();
        if (finalStyle == null) {
            b(str2, "animateCoverView");
            return;
        }
        String viewId = animateParams.getViewId();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.f.findViewWithTag(viewId);
        if (((View) objectRef.element) == null) {
            objectRef.element = this.g.findViewWithTag(viewId);
        }
        if (((View) objectRef.element) == null) {
            objectRef.element = a(viewId);
        }
        View view = (View) objectRef.element;
        if (view == null) {
            b(str2, "animateCoverView");
            return;
        }
        if (!(view instanceof ICover)) {
            b(str2, "animateCoverView");
            return;
        }
        if (finalStyle.getOffsetTop() != null) {
            Context context = b();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            fA = m.a(context, s.a(finalStyle.getOffsetLeft()).floatValue());
            Context context2 = b();
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            iA = m.a(context2, s.a(finalStyle.getOffsetTop()).floatValue());
        } else {
            Context context3 = b();
            Intrinsics.checkExpressionValueIsNotNull(context3, "context");
            fA = m.a(context3, s.a(finalStyle.getLeft()).floatValue());
            Context context4 = b();
            Intrinsics.checkExpressionValueIsNotNull(context4, "context");
            iA = m.a(context4, s.a(finalStyle.getTop()).floatValue());
        }
        float f2 = iA;
        ViewPropertyAnimator duration = ((View) objectRef.element).animate().setDuration(animateParams.getDuration());
        float fFloatValue = s.a(finalStyle.getRotate()).floatValue();
        if (((View) objectRef.element).getRotation() != fFloatValue) {
            duration.rotation(fFloatValue);
        }
        float fFloatValue2 = s.a(finalStyle.getOpacity(), Float.valueOf(1.0f)).floatValue();
        if (((View) objectRef.element).getAlpha() != fFloatValue2) {
            duration.alpha(fFloatValue2);
        }
        float fFloatValue3 = s.a(finalStyle.getScaleX(), Float.valueOf(1.0f)).floatValue();
        if (((View) objectRef.element).getScaleX() != fFloatValue3) {
            duration.scaleX(fFloatValue3);
        }
        float fFloatValue4 = s.a(finalStyle.getScaleY(), Float.valueOf(1.0f)).floatValue();
        if (((View) objectRef.element).getScaleY() != fFloatValue4) {
            duration.scaleY(fFloatValue4);
        }
        if (((View) objectRef.element).getTranslationX() != fA) {
            duration.translationX(fA);
        }
        if (((View) objectRef.element).getTranslationY() != f2) {
            duration.translationY(f2);
        }
        float f3 = fA;
        duration.withStartAction(new b(fFloatValue3, fFloatValue4, finalStyle, objectRef, f3, f2));
        duration.withEndAction(new c(fFloatValue3, fFloatValue4, finalStyle, objectRef, f3, f2));
        duration.start();
        c(str2, "animateCoverView");
    }

    public /* synthetic */ CoversManager(Host host, PageCore pageCore, CoversLayout coversLayout, CoversLayout coversLayout2, List list, boolean z, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(host, pageCore, coversLayout, coversLayout2, list, (i2 & 32) != 0 ? true : z, (i2 & 64) != 0 ? null : function0);
    }

    public void b(String str, String methodName) {
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        PageCore pageCore = this.e;
        if (pageCore != null) {
            pageCore.b(str, CallbackHandlerKt.apiFailString(methodName));
        }
    }

    public void b(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
        Intrinsics.checkParameterIsNotNull(cover, "cover");
        Intrinsics.checkParameterIsNotNull(event, "event");
        a(cover instanceof CoverImage ? "custom_event_onCoverImageTapEvent" : "custom_event_onCoverViewTapEvent", cover, event);
    }

    public void a(String str, String str2, String methodName, Function2<? super FrameLayout, ? super CoverParams, Unit> constructor) {
        CoverParams coverParams;
        View viewA;
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        Intrinsics.checkParameterIsNotNull(constructor, "constructor");
        FLog.d$default("CoversManager", "insert " + methodName + " : " + str + ", " + str2, null, 4, null);
        if (str == null || StringsKt.isBlank(str)) {
            FLog.d$default("CoversManager", methodName + " : fail with NullOrBlank", null, 4, null);
            b(str2, methodName);
            return;
        }
        try {
            coverParams = (CoverParams) c().fromJson(str, CoverParams.class);
        } catch (Exception e2) {
            e2.printStackTrace();
            FLog.d$default("CoversManager", methodName + " : fail with " + e2.getMessage(), null, 4, null);
            coverParams = null;
        }
        if (coverParams == null) {
            b(str2, methodName);
            return;
        }
        Context contextB = b();
        if (!(contextB instanceof Activity)) {
            contextB = null;
        }
        Activity activity = (Activity) contextB;
        ViewGroup viewGroup = activity != null ? (ViewGroup) activity.findViewById(R.id.fin_applet_player_window) : null;
        if (!(viewGroup instanceof PlayerWindow)) {
            viewGroup = null;
        }
        PlayerWindow playerWindow = (PlayerWindow) viewGroup;
        String parentId = coverParams.getParentId();
        if (parentId == null || StringsKt.isBlank(parentId)) {
            if (playerWindow != null && playerWindow.h()) {
                constructor.invoke(playerWindow, coverParams);
            } else if (Intrinsics.areEqual((Object) coverParams.getFixed(), (Object) true)) {
                constructor.invoke(this.g, coverParams);
            } else {
                constructor.invoke(this.f, coverParams);
            }
        } else {
            FrameLayout frameLayoutN = (FrameLayout) this.f.findViewWithTag(parentId);
            if (frameLayoutN == null) {
                frameLayoutN = (FrameLayout) this.g.findViewWithTag(parentId);
            }
            if (frameLayoutN == null && (viewA = a(parentId)) != null && (viewA instanceof FrameLayout)) {
                frameLayoutN = (FrameLayout) viewA;
            }
            if (frameLayoutN == null) {
                FLog.d$default("CoversManager", methodName + " : fail with null parent cover view", null, 4, null);
                b(str2, methodName);
                return;
            }
            if (playerWindow != null && playerWindow.h() && (frameLayoutN instanceof VideoPlayer)) {
                frameLayoutN = playerWindow.n();
            }
            constructor.invoke(frameLayoutN, coverParams);
        }
        c(str2, methodName);
    }

    public void a(String str, String str2, String methodName) {
        RemoveParams removeParams;
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        FLog.d$default("CoversManager", methodName + " : " + str + ", " + str2, null, 4, null);
        if (str == null || StringsKt.isBlank(str)) {
            b(str2, methodName);
            return;
        }
        try {
            removeParams = (RemoveParams) c().fromJson(str, RemoveParams.class);
        } catch (Exception e2) {
            e2.printStackTrace();
            removeParams = null;
        }
        if (removeParams == null) {
            b(str2, methodName);
            return;
        }
        String viewId = removeParams.getViewId();
        View viewFindViewWithTag = this.f.findViewWithTag(viewId);
        if (viewFindViewWithTag == null) {
            viewFindViewWithTag = this.g.findViewWithTag(viewId);
        }
        if (viewFindViewWithTag == null) {
            Context contextB = b();
            if (!(contextB instanceof Activity)) {
                contextB = null;
            }
            Activity activity = (Activity) contextB;
            ViewGroup viewGroup = activity != null ? (ViewGroup) activity.findViewById(R.id.fin_applet_player_window) : null;
            if (!(viewGroup instanceof PlayerWindow)) {
                viewGroup = null;
            }
            PlayerWindow playerWindow = (PlayerWindow) viewGroup;
            if (playerWindow != null) {
                viewFindViewWithTag = playerWindow.findViewWithTag(viewId);
            }
        }
        if (viewFindViewWithTag == null) {
            viewFindViewWithTag = a(viewId);
        }
        if (viewFindViewWithTag == null) {
            b(str2, methodName);
            return;
        }
        if (!(viewFindViewWithTag instanceof ICover)) {
            b(str2, methodName);
            return;
        }
        ViewParent parent = viewFindViewWithTag.getParent();
        ViewGroup viewGroup2 = (ViewGroup) (parent instanceof ViewGroup ? parent : null);
        if (viewGroup2 != null) {
            viewGroup2.removeView(viewFindViewWithTag);
        }
        c(str2, methodName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.widget.FrameLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    private final View a(String str) {
        parent = 0;
        for (FrameLayout parent : this.c) {
            Intrinsics.checkExpressionValueIsNotNull(parent, "parent");
            if (!Intrinsics.areEqual(parent.getTag(), str)) {
                parent = parent.findViewWithTag(str);
            }
            if (parent != 0) {
                break;
            }
        }
        if (parent != 0) {
            return parent;
        }
        Context contextB = b();
        if (!(contextB instanceof Activity)) {
            contextB = null;
        }
        Activity activity = (Activity) contextB;
        ViewGroup viewGroup = activity != null ? (ViewGroup) activity.findViewById(R.id.fin_applet_player_window) : null;
        PlayerWindow playerWindow = (PlayerWindow) (viewGroup instanceof PlayerWindow ? viewGroup : null);
        return (playerWindow == null || !playerWindow.h()) ? parent : playerWindow.findViewWithTag(str);
    }

    private final void a(String str, ICover<? extends CoverAdapter> iCover, MotionEvent motionEvent) throws JSONException {
        if (this.e != null) {
            CoverParams coverParams = iCover.getCoverParams();
            String viewId = coverParams.getViewId();
            FLog.d$default("CoversManager", str + ' ' + viewId + ' ' + coverParams + ' ' + motionEvent.getActionIndex(), null, 4, null);
            PageCore.a(this.e, str, new JSONObject().put("viewId", viewId).put("touches", new JSONArray().put(new JSONObject().put("clientX", Float.valueOf(motionEvent.getX())).put("clientY", Float.valueOf(motionEvent.getY())).put("pageX", Float.valueOf(motionEvent.getRawX())).put("pageY", Float.valueOf(motionEvent.getRawY())).put("force", Float.valueOf(motionEvent.getPressure())).put("identifier", 0))).toString(), null, null, 12, null);
        }
    }

    public void a(ICover<? extends CoverAdapter> cover, MotionEvent event) throws JSONException {
        Intrinsics.checkParameterIsNotNull(cover, "cover");
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (this.e != null) {
            String viewId = cover.getCoverParams().getViewId();
            FLog.d$default("CoversManager", "onCoverViewScrollEvent " + viewId + ' ' + event.getActionIndex(), null, 4, null);
            if (cover instanceof ScrollCoverView) {
                PageCore.a(this.e, "custom_event_onCoverViewScrollEvent", new JSONObject().put("viewId", viewId).put("scrollTop", ((ScrollCoverView) cover).getScrollY()).toString(), null, null, 12, null);
            }
        }
    }

    public void a(CoverImage coverImage, int i2, int i3) throws JSONException {
        Intrinsics.checkParameterIsNotNull(coverImage, "coverImage");
        Function0<Unit> function0 = this.i;
        if (function0 != null) {
            function0.invoke();
            return;
        }
        if (this.e != null) {
            String viewId = coverImage.getCoverParams().getViewId();
            FLog.d$default("CoversManager", "onCoverImageViewLoad " + viewId + ", " + i2 + ", " + i3, null, 4, null);
            PageCore.a(this.e, "custom_event_onCoverImageViewLoad", new JSONObject().put("viewId", viewId).put("width", i2).put("height", i3).toString(), null, null, 12, null);
        }
    }
}
