package com.finogeeks.lib.applet.page.n.webrtc;

import android.content.Context;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.l.event.FinEventSigner;
import com.finogeeks.lib.applet.model.Position;
import com.finogeeks.lib.applet.model.WebRTCVideo;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.sdk.p013event.handler.FinEventHandler;
import com.finogeeks.lib.applet.widget.FrameContainer;
import com.huawei.hms.network.embedded.q2;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.k.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WebRTCLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\b\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rR\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/webrtc/WebRTCLayout;", "Lcom/finogeeks/lib/applet/widget/FrameContainer;", q2.b, "Landroidx/fragment/app/FragmentActivity;", "pageCore", "Lcom/finogeeks/lib/applet/page/PageCore;", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/page/PageCore;)V", "finEventHandler", "com/finogeeks/lib/applet/page/components/webrtc/WebRTCLayout$finEventHandler$1", "Lcom/finogeeks/lib/applet/page/components/webrtc/WebRTCLayout$finEventHandler$1;", "invokeEvent", "", "event", "", "params", "callbackId", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class WebRTCLayout extends FrameContainer {
    private final b b;
    private final PageCore c;
    private HashMap d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.k.a$a */
    /* JADX INFO: compiled from: WebRTCLayout.kt */
    public static final class a implements ViewGroup.OnHierarchyChangeListener {
        a() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            WebRTCLayout.this.setVisibility(0);
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (WebRTCLayout.this.getChildCount() < 1) {
                WebRTCLayout.this.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.k.a$b */
    /* JADX INFO: compiled from: WebRTCLayout.kt */
    public static final class b implements FinEventHandler {
        b() {
        }

        private final void a(String str, String str2, Object obj) {
            if (obj == null) {
                WebRTCLayout.this.c.b(str2, CallbackHandlerKt.apiFailString(str));
            } else {
                WebRTCLayout.this.c.b(str2, CallbackHandlerKt.apiOkString(str));
            }
        }

        private final void b(String str, String str2, Object obj) {
            FrameLayout.LayoutParams layoutParams;
            if (obj == null) {
                WebRTCLayout.this.c.b(str2, CallbackHandlerKt.apiFailString(str));
                return;
            }
            WebRTCVideo webRTCVideo = (WebRTCVideo) obj;
            Position position = webRTCVideo.getParams().getPosition();
            if (position == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            } else {
                Context context = WebRTCLayout.this.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                int iA = m.a(context, (float) position.getWidth());
                Context context2 = WebRTCLayout.this.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iA, m.a(context2, (float) position.getHeight()));
                Context context3 = WebRTCLayout.this.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                layoutParams2.leftMargin = m.a(context3, (float) position.getLeft());
                Context context4 = WebRTCLayout.this.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context4, "context");
                layoutParams2.topMargin = m.a(context4, (float) position.getTop());
                layoutParams = layoutParams2;
            }
            WebRTCLayout.this.addView(webRTCVideo.getSurfaceView(), layoutParams);
            WebRTCLayout.this.c.b(str2, CallbackHandlerKt.apiOkString(str));
        }

        private final void c(String str, String str2, Object obj) {
            if (obj == null) {
                WebRTCLayout.this.c.b(str2, CallbackHandlerKt.apiFailString(str));
            } else {
                WebRTCLayout.this.c.b(str2, CallbackHandlerKt.apiOkString(str));
            }
        }

        private final void d(String str, String str2, Object obj) {
            if (obj == null) {
                WebRTCLayout.this.c.b(str2, CallbackHandlerKt.apiFailString(str));
            } else {
                WebRTCLayout.this.c.b(str2, CallbackHandlerKt.apiOkString(str));
            }
        }

        private final void e(String str, String str2, Object obj) {
            if (obj == null) {
                WebRTCLayout.this.c.b(str2, CallbackHandlerKt.apiFailString(str));
            } else {
                WebRTCLayout.this.c.b(str2, CallbackHandlerKt.apiOkString(str));
            }
        }

        private final void f(String str, String str2, Object obj) {
            boolean z;
            if (obj == null) {
                WebRTCLayout.this.c.b(str2, CallbackHandlerKt.apiFailString(str));
                return;
            }
            WebRTCVideo webRTCVideo = (WebRTCVideo) obj;
            Position position = webRTCVideo.getParams().getPosition();
            if (position != null) {
                SurfaceView surfaceView = webRTCVideo.getSurfaceView();
                ViewGroup.LayoutParams layoutParams = surfaceView.getLayoutParams();
                if (layoutParams == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                int i = layoutParams2.width;
                int i2 = layoutParams2.height;
                int i3 = layoutParams2.leftMargin;
                int i4 = layoutParams2.topMargin;
                Context context = WebRTCLayout.this.getContext();
                Double dValueOf = Double.valueOf(position.getWidth());
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                int iA = s.a(dValueOf, context);
                int iA2 = s.a(Double.valueOf(position.getHeight()), context);
                int iA3 = s.a(Double.valueOf(position.getLeft()), context);
                int iA4 = s.a(Double.valueOf(position.getTop()), context);
                boolean z2 = true;
                if (iA != i) {
                    layoutParams2.width = iA;
                    z = true;
                } else {
                    z = false;
                }
                if (iA2 != i2) {
                    layoutParams2.height = iA2;
                    z = true;
                }
                if (iA3 != i3) {
                    layoutParams2.leftMargin = iA3;
                    z = true;
                }
                if (iA4 != i4) {
                    layoutParams2.topMargin = iA4;
                } else {
                    z2 = z;
                }
                if (z2) {
                    surfaceView.requestLayout();
                }
            }
            WebRTCLayout.this.c.b(str2, CallbackHandlerKt.apiOkString(str));
        }

        @Override // com.finogeeks.lib.applet.sdk.p013event.handler.FinEventHandler
        public Object customInvoke(String event, Object obj) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            return FinEventHandler.a.a(this, event, obj);
        }

        @Override // com.finogeeks.lib.applet.sdk.p013event.handler.FinEventHandler
        public /* bridge */ /* synthetic */ Object invoke(String str, String str2, Object obj) {
            m226invoke(str, str2, obj);
            return Unit.INSTANCE;
        }

        @Override // com.finogeeks.lib.applet.sdk.p013event.handler.FinEventHandler
        public Object publish(String event, String str, Object obj) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            return FinEventHandler.a.b(this, event, str, obj);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public void m226invoke(String event, String str, Object obj) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            switch (event.hashCode()) {
                case -369927611:
                    if (event.equals("removeWebRTCAudio")) {
                        c(event, str, obj);
                    }
                    break;
                case -350891286:
                    if (event.equals("removeWebRTCVideo")) {
                        d(event, str, obj);
                    }
                    break;
                case 66227440:
                    if (event.equals("insertWebRTCAudio")) {
                        a(event, str, obj);
                    }
                    break;
                case 85263765:
                    if (event.equals("insertWebRTCVideo")) {
                        b(event, str, obj);
                    }
                    break;
                case 760720608:
                    if (event.equals("updateWebRTCAudio")) {
                        e(event, str, obj);
                    }
                    break;
                case 779756933:
                    if (event.equals("updateWebRTCVideo")) {
                        f(event, str, obj);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebRTCLayout(FragmentActivity activity, PageCore pageCore) {
        super(activity);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        this.c = pageCore;
        setOnHierarchyChangeListener(new a());
        this.b = new b();
    }

    @Override // com.finogeeks.lib.applet.widget.FrameContainer
    public void _$_clearFindViewByIdCache() {
        HashMap map = this.d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.finogeeks.lib.applet.widget.FrameContainer
    public View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new HashMap();
        }
        View view = (View) this.d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.d.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void a(String event, String str, String str2) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (str == null || str.length() == 0) {
            this.c.b(str2, CallbackHandlerKt.apiFailString(event));
        } else {
            com.finogeeks.lib.applet.sdk.p013event.helper.a.a.a(this.c.getE0(), event, str, str2, this.b, FinEventSigner.c.a(event, str, str2));
        }
    }
}
