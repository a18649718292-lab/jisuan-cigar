package com.finogeeks.lib.applet.i.domain;

/* JADX INFO: compiled from: DomainChecker.kt */
/* JADX INFO: loaded from: classes.dex */
public enum b {
    LEGAL,
    ILLEGAL_IN_BLACKLIST,
    ILLEGAL_NOT_IN_DOMAIN_LIST,
    ILLEGAL_PORT_EXCEEDS_LIMIT;

    public final boolean a() {
        return this == ILLEGAL_IN_BLACKLIST;
    }

    public final boolean b() {
        return this == LEGAL;
    }

    public final boolean c() {
        return this == ILLEGAL_NOT_IN_DOMAIN_LIST;
    }

    public final boolean d() {
        return this == ILLEGAL_PORT_EXCEEDS_LIMIT;
    }
}
