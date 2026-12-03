package com.finogeeks.lib.applet.modules.store;

import com.huawei.hms.network.embedded.g4;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinAppletType.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/modules/store/FinAppletType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TRIAL", "TEMPORARY", "REMOTE_DEBUG", "REVIEW", "RELEASE", "DEVELOPMENT", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public enum FinAppletType {
    TRIAL("trial"),
    TEMPORARY("temporary"),
    REMOTE_DEBUG("remoteDebug"),
    REVIEW("review"),
    RELEASE("release"),
    DEVELOPMENT("development");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: FinAppletType.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/modules/store/FinAppletType$Companion;", "", "()V", "parse", "Lcom/finogeeks/lib/applet/modules/store/FinAppletType;", "value", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final FinAppletType parse(String value) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            if (Intrinsics.areEqual(value, FinAppletType.TRIAL.getValue())) {
                return FinAppletType.TRIAL;
            }
            if (Intrinsics.areEqual(value, FinAppletType.TEMPORARY.getValue())) {
                return FinAppletType.TEMPORARY;
            }
            if (Intrinsics.areEqual(value, FinAppletType.REMOTE_DEBUG.getValue())) {
                return FinAppletType.REMOTE_DEBUG;
            }
            if (Intrinsics.areEqual(value, FinAppletType.REVIEW.getValue())) {
                return FinAppletType.REVIEW;
            }
            if (Intrinsics.areEqual(value, FinAppletType.RELEASE.getValue())) {
                return FinAppletType.RELEASE;
            }
            if (Intrinsics.areEqual(value, FinAppletType.DEVELOPMENT.getValue())) {
                return FinAppletType.DEVELOPMENT;
            }
            throw new IllegalArgumentException("No enum constant " + FinAppletType.class + "(value = " + value + g4.l);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    FinAppletType(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final FinAppletType parse(String str) {
        return INSTANCE.parse(str);
    }

    public final String getValue() {
        return this.value;
    }
}
