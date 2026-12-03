package com.finogeeks.lib.applet.h.video.player.danmu;

/* JADX INFO: compiled from: Direction.java */
/* JADX INFO: loaded from: classes.dex */
public enum d {
    RIGHT_LEFT(1),
    LEFT_RIGHT(2),
    UP_DOWN(3),
    DOWN_UP(4);

    public int b;

    d(int i) {
        this.b = i;
    }

    public static d a(int i) {
        if (i == 1) {
            return RIGHT_LEFT;
        }
        if (i == 2) {
            return LEFT_RIGHT;
        }
        if (i != 3) {
            return i != 4 ? RIGHT_LEFT : DOWN_UP;
        }
        return UP_DOWN;
    }
}
