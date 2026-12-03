package com.finogeeks.lib.applet.page.n.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.interfaces.INativeView;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.model.HideNativeViewParams;
import com.finogeeks.lib.applet.model.InvokeNativeViewTaskParams;
import com.finogeeks.lib.applet.model.NativeViewEvent;
import com.finogeeks.lib.applet.model.NativeViewStyle;
import com.finogeeks.lib.applet.model.ShowNativeViewParams;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.m;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.UserMessageType;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.media.Camera;
import com.finogeeks.lib.applet.page.n.media.LivePlayer;
import com.finogeeks.lib.applet.page.n.media.LivePusher;
import com.finogeeks.lib.applet.widget.FrameContainer;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.umeng.analytics.pro.f;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.j.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: NativeView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\"B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0012\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u000fJ!\u0010\u0014\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0014\u0010\u000fJ!\u0010\u0015\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001f0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!¨\u0006#"}, d2 = {"Lcom/finogeeks/lib/applet/page/components/view/NativeView;", "", "Landroid/content/Context;", f.X, "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "Landroid/widget/FrameLayout;", "nativeLayout", "<init>", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/page/PageCore;Landroid/widget/FrameLayout;)V", "", "params", "callbackId", "", "hideNativeView", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "invokeNativeViewTask", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "showNativeView", "updateNativeView", "Landroid/content/Context;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "", "Lcom/finogeeks/lib/applet/interfaces/INativeView;", "iNativeViews", "Ljava/util/Map;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/widget/FrameContainer;", "nativeViews", "Lcom/finogeeks/lib/applet/page/PageCore;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class NativeView {
    private final Host a;
    private final Map<String, FrameContainer> b;
    private final Map<String, INativeView> c;
    private final Context d;
    private final PageCore e;
    private final FrameLayout f;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.j.a$a */
    /* JADX INFO: compiled from: NativeView.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.j.a$b */
    /* JADX INFO: compiled from: NativeView.kt */
    public static final class b implements INativeView.ICallback {
        final /* synthetic */ String b;

        b(String str) {
            this.b = str;
        }

        @Override // com.finogeeks.lib.applet.interfaces.INativeView.ICallback
        public void onFail(Map<String, ? extends Object> data) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            PageCore pageCore = NativeView.this.e;
            String str = this.b;
            Gson gSon = CommonKt.getGSon();
            Map mutableMap = MapsKt.toMutableMap(data);
            mutableMap.put("errMsg", "invokeNativeViewTask:fail");
            pageCore.b(str, gSon.toJson(mutableMap));
        }

        @Override // com.finogeeks.lib.applet.interfaces.INativeView.ICallback
        public void onSuccess(Map<String, ? extends Object> data) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            PageCore pageCore = NativeView.this.e;
            String str = this.b;
            Gson gSon = CommonKt.getGSon();
            Map mutableMap = MapsKt.toMutableMap(data);
            mutableMap.put("errMsg", "invokeNativeViewTask:ok");
            pageCore.b(str, gSon.toJson(mutableMap));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.j.a$c */
    /* JADX INFO: compiled from: NativeView.kt */
    public static final class c implements INativeView.ICallback {
        final /* synthetic */ ICallback a;

        c(ICallback iCallback) {
            this.a = iCallback;
        }

        @Override // com.finogeeks.lib.applet.interfaces.INativeView.ICallback
        public void onFail(Map<String, ? extends Object> data) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            this.a.onFail(new JSONObject(data));
        }

        @Override // com.finogeeks.lib.applet.interfaces.INativeView.ICallback
        public void onSuccess(Map<String, ? extends Object> data) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            this.a.onSuccess(new JSONObject(data));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.n.j.a$d */
    /* JADX INFO: compiled from: NativeView.kt */
    public static final class d implements INativeView.EventChannel {
        final /* synthetic */ ShowNativeViewParams b;

        d(ShowNativeViewParams showNativeViewParams) {
            this.b = showNativeViewParams;
        }

        @Override // com.finogeeks.lib.applet.interfaces.INativeView.EventChannel
        public void send(String eventName, Map<String, ? extends Object> detail) {
            Intrinsics.checkParameterIsNotNull(eventName, "eventName");
            Intrinsics.checkParameterIsNotNull(detail, "detail");
            PageCore.a(NativeView.this.e, "custom_event_onNativeViewTask", CommonKt.getGSon().toJson(new NativeViewEvent(eventName, this.b.getNativeViewId(), detail)), null, null, 12, null);
        }
    }

    static {
        new a(null);
    }

    public NativeView(Context context, PageCore pageCore, FrameLayout nativeLayout) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(pageCore, "pageCore");
        Intrinsics.checkParameterIsNotNull(nativeLayout, "nativeLayout");
        this.d = context;
        this.e = pageCore;
        this.f = nativeLayout;
        this.a = pageCore.getE0();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
    }

    public final void b(String str, String str2) {
        INativeView iNativeView;
        View childAt;
        FLog.d$default("NativeView", "invokeNativeViewTask " + str + ", " + str2, null, 4, null);
        try {
            InvokeNativeViewTaskParams invokeNativeViewTaskParams = (InvokeNativeViewTaskParams) CommonKt.getGSon().fromJson(str, InvokeNativeViewTaskParams.class);
            FrameContainer frameContainer = this.b.get(invokeNativeViewTaskParams.getNativeViewId());
            if (frameContainer == null || (iNativeView = this.c.get(invokeNativeViewTaskParams.getNativeViewId())) == null || (childAt = frameContainer.getChildAt(0)) == null) {
                return;
            }
            Context context = this.d;
            Intrinsics.checkExpressionValueIsNotNull(invokeNativeViewTaskParams, "invokeNativeViewTaskParams");
            iNativeView.onInvokeNativeViewTask(context, invokeNativeViewTaskParams, childAt, new b(str2));
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e5  */
    public final void c(String str, String str2) {
        INativeView camera;
        FLog.d$default("NativeView", "showNativeView " + str + ", " + str2, null, 4, null);
        try {
            ShowNativeViewParams showNativeViewParams = (ShowNativeViewParams) CommonKt.getGSon().fromJson(str, ShowNativeViewParams.class);
            FrameContainer frameContainer = new FrameContainer(this.d);
            NativeViewStyle style = showNativeViewParams.getStyle();
            if (style == null) {
                Intrinsics.throwNpe();
            }
            Context context = this.d;
            Float width = style.getWidth();
            if (width == null) {
                Intrinsics.throwNpe();
            }
            int iA = m.a(context, width.floatValue());
            Context context2 = this.d;
            Float height = style.getHeight();
            if (height == null) {
                Intrinsics.throwNpe();
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, m.a(context2, height.floatValue()));
            Context context3 = this.d;
            Float top = style.getTop();
            layoutParams.topMargin = m.a(context3, top != null ? top.floatValue() : 0.0f);
            Context context4 = this.d;
            Float left = style.getLeft();
            layoutParams.leftMargin = m.a(context4, left != null ? left.floatValue() : 0.0f);
            frameContainer.setLayoutParams(layoutParams);
            frameContainer.setTag(showNativeViewParams.getNativeViewId());
            this.f.setVisibility(0);
            String type = showNativeViewParams.getType();
            int iHashCode = type.hashCode();
            if (iHashCode != -1367751899) {
                if (iHashCode != 1739829986) {
                    if (iHashCode == 1748661576 && type.equals("live-pusher")) {
                        camera = new LivePusher(this.a);
                    } else {
                        camera = null;
                    }
                } else if (type.equals("live-player")) {
                    camera = new LivePlayer(this.a);
                } else {
                    camera = null;
                }
            } else if (type.equals(UserMessageType.CAMERA)) {
                camera = new Camera(this.a);
            } else {
                camera = null;
            }
            if (camera == null) {
                Map<String, String> mapF = this.a.F();
                String str3 = mapF != null ? mapF.get(showNativeViewParams.getType()) : null;
                if (u.b((CharSequence) str3)) {
                    Class<?> cls = Class.forName(str3);
                    try {
                        Object objNewInstance = cls.getConstructor(Host.class).newInstance(this.e.getE0());
                        if (objNewInstance == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.interfaces.INativeView");
                        }
                        camera = (INativeView) objNewInstance;
                        if (camera == null) {
                            Object objNewInstance2 = cls.newInstance();
                            if (objNewInstance2 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.interfaces.INativeView");
                            }
                            camera = (INativeView) objNewInstance2;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            if (camera != null) {
                this.c.put(showNativeViewParams.getNativeViewId(), camera);
                Context context5 = this.d;
                Intrinsics.checkExpressionValueIsNotNull(showNativeViewParams, "showNativeViewParams");
                frameContainer.addView(camera.onCreateView(context5, showNativeViewParams, new d(showNativeViewParams)), -1, -1);
            }
            this.f.addView(frameContainer);
            this.b.put(showNativeViewParams.getNativeViewId(), frameContainer);
            PageCore pageCore = this.e;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("nativeViewId", showNativeViewParams.getNativeViewId());
            jsonObject.addProperty("errMsg", "showNativeView:ok");
            pageCore.b(str2, jsonObject.toString());
        } catch (Exception unused2) {
        }
    }

    public final void d(String str, String str2) {
        View childAt;
        FLog.d$default("NativeView", "updateNativeView " + str + ", " + str2, null, 4, null);
        try {
            ShowNativeViewParams showNativeViewParams = (ShowNativeViewParams) CommonKt.getGSon().fromJson(str, ShowNativeViewParams.class);
            FrameContainer frameContainer = this.b.get(showNativeViewParams.getNativeViewId());
            if (frameContainer != null) {
                NativeViewStyle style = showNativeViewParams.getStyle();
                if (style != null) {
                    ViewGroup.LayoutParams layoutParams = frameContainer.getLayoutParams();
                    if (layoutParams == null) {
                        throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    }
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    Float width = style.getWidth();
                    if (width != null) {
                        layoutParams2.width = m.a(this.d, width.floatValue());
                    }
                    Float height = style.getHeight();
                    if (height != null) {
                        layoutParams2.height = m.a(this.d, height.floatValue());
                    }
                    Float top = style.getTop();
                    if (top != null) {
                        layoutParams2.topMargin = m.a(this.d, top.floatValue());
                    }
                    Float left = style.getLeft();
                    if (left != null) {
                        layoutParams2.leftMargin = m.a(this.d, left.floatValue());
                    }
                    frameContainer.requestLayout();
                }
                INativeView iNativeView = this.c.get(showNativeViewParams.getNativeViewId());
                if (iNativeView != null && (childAt = frameContainer.getChildAt(0)) != null) {
                    Context context = this.d;
                    Intrinsics.checkExpressionValueIsNotNull(showNativeViewParams, "showNativeViewParams");
                    iNativeView.onUpdateView(context, showNativeViewParams, childAt);
                }
                PageCore pageCore = this.e;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("nativeViewId", showNativeViewParams.getNativeViewId());
                jsonObject.addProperty("errMsg", "updateNativeView:ok");
                pageCore.b(str2, jsonObject.toString());
            }
        } catch (Exception unused) {
        }
    }

    public final void a(String str, String str2) {
        FLog.d$default("NativeView", "hideNativeView " + str + ", " + str2, null, 4, null);
        try {
            HideNativeViewParams hideNativeViewParams = (HideNativeViewParams) CommonKt.getGSon().fromJson(str, HideNativeViewParams.class);
            FrameContainer frameContainer = this.b.get(hideNativeViewParams.getNativeViewId());
            if (frameContainer != null) {
                INativeView iNativeView = this.c.get(hideNativeViewParams.getNativeViewId());
                if (iNativeView != null) {
                    View childAt = frameContainer.getChildAt(0);
                    if (childAt != null) {
                        iNativeView.onDestroyView(this.d, hideNativeViewParams.getNativeViewId(), childAt);
                    }
                    this.c.remove(hideNativeViewParams.getNativeViewId());
                }
                this.b.remove(hideNativeViewParams.getNativeViewId());
                this.f.removeView(frameContainer);
                PageCore pageCore = this.e;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("nativeViewId", hideNativeViewParams.getNativeViewId());
                jsonObject.addProperty("errMsg", "hideNativeView:ok");
                pageCore.b(str2, jsonObject.toString());
            }
        } catch (Exception unused) {
        }
    }

    public final void a(String params, ICallback callback) {
        INativeView iNativeView;
        View childAt;
        Intrinsics.checkParameterIsNotNull(params, "params");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("NativeView", "invokeNativeViewTask " + params, null, 4, null);
        try {
            InvokeNativeViewTaskParams invokeNativeViewTaskParams = (InvokeNativeViewTaskParams) CommonKt.getGSon().fromJson(params, InvokeNativeViewTaskParams.class);
            FrameContainer frameContainer = this.b.get(invokeNativeViewTaskParams.getNativeViewId());
            if (frameContainer == null || (iNativeView = this.c.get(invokeNativeViewTaskParams.getNativeViewId())) == null || (childAt = frameContainer.getChildAt(0)) == null) {
                return;
            }
            Context context = this.d;
            Intrinsics.checkExpressionValueIsNotNull(invokeNativeViewTaskParams, "invokeNativeViewTaskParams");
            iNativeView.onInvokeNativeViewTask(context, invokeNativeViewTaskParams, childAt, new c(callback));
        } catch (Exception unused) {
        }
    }
}
