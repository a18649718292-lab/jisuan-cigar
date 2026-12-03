package com.finogeeks.lib.applet.page;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.f, reason: from Kotlin metadata */
/* JADX INFO: compiled from: OnPageDisplayListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/page/OnPageDisplayListener;", "", "beforeNavigateBack", "", "onHide", "closeType", "", "onPop", "onPush", "onShow", "openType", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface OnPageDisplayListener {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.f$a */
    /* JADX INFO: compiled from: OnPageDisplayListener.kt */
    public static final class a {
        public static void a(OnPageDisplayListener onPageDisplayListener) {
        }

        public static void a(OnPageDisplayListener onPageDisplayListener, String closeType) {
            Intrinsics.checkParameterIsNotNull(closeType, "closeType");
            if (Intrinsics.areEqual(closeType, "navigateBack")) {
                onPageDisplayListener.a();
            }
            if (Intrinsics.areEqual(closeType, "navigateTo")) {
                onPageDisplayListener.b();
            }
        }

        public static void b(OnPageDisplayListener onPageDisplayListener) {
        }

        public static void b(OnPageDisplayListener onPageDisplayListener, String openType) {
            Intrinsics.checkParameterIsNotNull(openType, "openType");
        }

        public static void c(OnPageDisplayListener onPageDisplayListener) {
        }
    }

    void a();

    void a(String str);

    void b();

    void b(String str);

    void c();
}
