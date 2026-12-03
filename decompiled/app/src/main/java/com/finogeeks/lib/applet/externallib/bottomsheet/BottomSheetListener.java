package com.finogeeks.lib.applet.externallib.bottomsheet;

import android.view.MenuItem;

/* JADX INFO: loaded from: classes.dex */
public interface BottomSheetListener {
    public static final int DISMISS_EVENT_BUTTON_NEGATIVE = -2;
    public static final int DISMISS_EVENT_BUTTON_NEUTRAL = -3;
    public static final int DISMISS_EVENT_BUTTON_POSITIVE = -1;
    public static final int DISMISS_EVENT_MANUAL = -5;
    public static final int DISMISS_EVENT_SWIPE = -4;

    public @interface DismissEvent {
    }

    void onSheetDismissed(BottomSheet bottomSheet, Object obj, int i);

    void onSheetItemSelected(BottomSheet bottomSheet, MenuItem menuItem, Object obj);

    void onSheetShown(BottomSheet bottomSheet, Object obj);
}
