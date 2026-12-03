package com.huawei.hms.network.embedded;

import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface q6 {
    public static final q6 a = new q6() { // from class: com.huawei.hms.network.embedded.q6$$ExternalSyntheticLambda0
        @Override // com.huawei.hms.network.embedded.q6
        public final t7 b(x7 x7Var, v7 v7Var) {
            return q6.CC.a(x7Var, v7Var);
        }
    };

    /* JADX INFO: renamed from: com.huawei.hms.network.embedded.q6$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            q6 q6Var = q6.a;
        }

        public static /* synthetic */ t7 a(x7 x7Var, v7 v7Var) throws IOException {
            return null;
        }
    }

    @Nullable
    t7 b(@Nullable x7 x7Var, v7 v7Var) throws IOException;
}
