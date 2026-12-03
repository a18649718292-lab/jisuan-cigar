package com.finogeeks.lib.applet.page;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.j.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: KeyboardHeightObserver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/page/KeyboardHeightObserver;", "", "onKeyboardHeightChanged", "", "height", "", "orientation", "isOpen", "", "onOrientationChanged", "oldOrientation", "newOrientation", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface KeyboardHeightObserver {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.j.d$a */
    /* JADX INFO: compiled from: KeyboardHeightObserver.kt */
    public static final class a {
        public static void a(KeyboardHeightObserver keyboardHeightObserver, int i, int i2) {
        }
    }

    void a(int i, int i2);

    void a(int i, int i2, boolean z);
}
