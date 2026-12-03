package com.dothantech.data;

import com.dothantech.common.aa;

/* JADX INFO: compiled from: PackageBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public class i {
    public final byte[] a;
    protected int b;

    public i() {
        this(1000);
    }

    public i(int i) {
        this.b = 0;
        this.a = new byte[i];
    }

    public i(byte[] bArr, int i) {
        this(i > 1000 ? i : 1000);
        if (bArr == null || i <= 0) {
            return;
        }
        i = i > bArr.length ? bArr.length : i;
        com.dothantech.common.f.a(this.a, 0, bArr, 0, i);
        this.b = i;
    }

    public final boolean a(byte[] bArr, int i) {
        if (bArr == null) {
            int i2 = this.b;
            if (i2 + i > this.a.length) {
                return false;
            }
            this.b = i2 + i;
            return true;
        }
        int iMin = Math.min(bArr.length, i);
        if (iMin < 0) {
            iMin = 0;
        }
        int i3 = this.b;
        int i4 = i3 + iMin;
        byte[] bArr2 = this.a;
        if (i4 > bArr2.length) {
            return false;
        }
        com.dothantech.common.f.a(bArr2, i3, bArr, 0, iMin);
        this.b += iMin;
        return true;
    }

    public final boolean a(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        return a(bArr, bArr.length);
    }

    public final boolean a(f fVar) {
        int iD = fVar.d();
        int i = this.b;
        int i2 = i + iD;
        byte[] bArr = this.a;
        if (i2 > bArr.length) {
            return false;
        }
        byte[] bArrE = fVar.e();
        if (bArrE != null && bArrE.length > 0) {
            com.dothantech.common.f.a(bArr, i, bArrE, 0, bArrE.length);
        }
        this.b += iD;
        return true;
    }

    public final boolean a(byte b2) {
        return a(new f(b2));
    }

    public final boolean a(byte b2, byte[] bArr) {
        return a(new f(b2, bArr));
    }

    public final boolean a(byte b2, byte[] bArr, int i) {
        return a(new f((byte) 37, bArr, 0, 4));
    }

    public final boolean a(byte b2, byte b3) {
        return a(new f(b2, b3));
    }

    public final boolean a(byte b2, byte b3, byte b4) {
        return a(new f(b2, b3, b4));
    }

    public final boolean a(byte b2, short s, boolean z) {
        return a(new f(b2, s, true));
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a.length - this.b;
    }

    public String toString() {
        return com.dothantech.common.f.a(this.a, 0, this.b, com.dothantech.common.f.a.c);
    }

    /* JADX INFO: compiled from: PackageBuffer.java */
    public static class b extends i {
        protected b c;

        public b() {
            this.c = null;
        }

        public b(int i) {
            super(8);
            this.c = null;
        }

        public b(byte[] bArr, int i) {
            this(null, i, null);
        }

        private b(byte[] bArr, int i, b bVar) {
            super(bArr, i);
            this.c = null;
        }

        public final b c() {
            return this.c;
        }
    }

    /* JADX INFO: compiled from: PackageBuffer.java */
    public static class a {
        private b a;
        private b b;

        public final b a() {
            return this.a;
        }

        public final boolean a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            int length = (bArr2 != null ? bArr2.length : 0) + 2;
            b bVar = this.b;
            if (bVar == null || length > bVar.b()) {
                b bVar2 = new b(null, length);
                b bVar3 = this.b;
                if (bVar3 == null) {
                    this.b = bVar2;
                    this.a = bVar2;
                } else {
                    bVar3.c = bVar2;
                    this.b = bVar2;
                }
            }
            if (this.b.a(bArr)) {
                return (bArr2 == null || this.b.a(bArr2)) && this.b.a(bArr3);
            }
            return false;
        }

        public final boolean a(byte[] bArr, int i) {
            if (bArr == null || bArr.length <= 0) {
                return false;
            }
            if (i > bArr.length) {
                i = bArr.length;
            }
            b bVar = this.b;
            if (bVar == null || i > bVar.b()) {
                b bVar2 = new b(null, i);
                b bVar3 = this.b;
                if (bVar3 == null) {
                    this.b = bVar2;
                    this.a = bVar2;
                } else {
                    bVar3.c = bVar2;
                    this.b = bVar2;
                }
            }
            return this.b.a(bArr, i);
        }

        public final boolean a(byte[] bArr) {
            if (bArr == null) {
                return false;
            }
            return a(bArr, bArr.length);
        }

        public final boolean a(f fVar) {
            if (fVar == null) {
                return false;
            }
            byte[] bArrE = fVar.e();
            return a(bArrE, bArrE.length);
        }

        public final boolean a(byte b, byte b2) {
            return a(new f(b, b2));
        }

        public final boolean a(b bVar) {
            b bVar2 = this.b;
            if (bVar2 == null) {
                this.a = bVar;
                this.b = bVar;
            } else {
                bVar2.c = bVar;
                this.b = bVar;
            }
            bVar.c = null;
            return true;
        }

        public final int b() {
            int i = 0;
            for (b bVarC = this.a; bVarC != null; bVarC = bVarC.c()) {
                i++;
            }
            return i;
        }

        public final int c() {
            int iA = 0;
            for (b bVarC = this.a; bVarC != null; bVarC = bVarC.c()) {
                iA += bVarC.a();
            }
            return iA;
        }

        public final boolean a(a aVar) {
            if (aVar == null) {
                return false;
            }
            b bVarC = aVar.a;
            while (bVarC != null) {
                if (!(bVarC == null ? false : a(bVarC.a, bVarC.a()))) {
                    return false;
                }
                bVarC = bVarC.c();
            }
            return true;
        }

        public final boolean b(a aVar) {
            b bVar;
            if (aVar == null || (bVar = aVar.a) == null || bVar.b <= 0) {
                return false;
            }
            b bVar2 = this.b;
            if (bVar2 == null) {
                this.a = aVar.a;
            } else {
                bVar2.c = aVar.a;
            }
            this.b = aVar.b;
            aVar.b = null;
            aVar.a = null;
            return true;
        }
    }

    /* JADX INFO: compiled from: PackageBuffer.java */
    public static class c implements aa {
        private a a;
        private b b;

        public c(a aVar) {
            this.a = aVar;
            c();
        }

        @Override // com.dothantech.common.aa
        public final boolean a() {
            return this.b == null;
        }

        @Override // com.dothantech.common.aa
        public final boolean b() {
            return this.b == this.a.a();
        }

        @Override // com.dothantech.common.aa
        public final boolean c() {
            b bVarA = this.a.a();
            this.b = bVarA;
            return bVarA != null;
        }

        @Override // com.dothantech.common.aa
        public final int d() {
            b bVar = this.b;
            if (bVar == null) {
                return 0;
            }
            return bVar.a();
        }

        @Override // com.dothantech.common.aa
        public final i a(int i) {
            b bVar = this.b;
            if (bVar == null || bVar.a() > i) {
                return null;
            }
            if (this.b.c() == null || this.b.a() + this.b.c().a() > i) {
                b bVar2 = this.b;
                this.b = bVar2.c();
                return bVar2;
            }
            i iVar = new i(i);
            while (true) {
                b bVar3 = this.b;
                if (bVar3 == null || !iVar.a(bVar3.a, this.b.a())) {
                    return iVar;
                }
                this.b = this.b.c();
            }
        }
    }
}
