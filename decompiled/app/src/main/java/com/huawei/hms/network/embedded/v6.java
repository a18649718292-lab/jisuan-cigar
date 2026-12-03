package com.huawei.hms.network.embedded;

import com.huawei.hms.network.base.util.HttpUtils;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes2.dex */
public final class v6 {
    public static final v6 c = new a().a();
    public final Set<b> a;

    @Nullable
    public final qa b;

    public static final class a {
        public final List<b> a = new ArrayList();

        public a a(String str, String... strArr) {
            if (str == null) {
                throw new NullPointerException("pattern == null");
            }
            for (String str2 : strArr) {
                this.a.add(new b(str, str2));
            }
            return this;
        }

        public v6 a() {
            return new v6(new LinkedHashSet(this.a), null);
        }
    }

    public static final class b {
        public static final String e = "*.";
        public final String a;
        public final String b;
        public final String c;
        public final eb d;

        public b(String str, String str2) {
            StringBuilder sb;
            int i;
            this.a = str;
            if (str.startsWith(e)) {
                sb = new StringBuilder(HttpUtils.HTTP_PREFIX);
                str = str.substring(2);
            } else {
                sb = new StringBuilder(HttpUtils.HTTP_PREFIX);
            }
            sb.append(str);
            this.b = m7.f(sb.toString()).h();
            if (str2.startsWith("sha1/")) {
                this.c = "sha1/";
                i = 5;
            } else {
                if (!str2.startsWith("sha256/")) {
                    throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': " + str2);
                }
                this.c = "sha256/";
                i = 7;
            }
            this.d = eb.a(str2.substring(i));
            if (this.d != null) {
                return;
            }
            throw new IllegalArgumentException("pins must be base64: " + str2);
        }

        public boolean a(String str) {
            if (!this.a.startsWith(e)) {
                return str.equals(this.b);
            }
            int iIndexOf = str.indexOf(46);
            if ((str.length() - iIndexOf) - 1 == this.b.length()) {
                String str2 = this.b;
                if (str.regionMatches(false, iIndexOf + 1, str2, 0, str2.length())) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.a.equals(bVar.a) && this.c.equals(bVar.c) && this.d.equals(bVar.d)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.a.hashCode() + 527) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        public String toString() {
            return this.c + this.d.b();
        }
    }

    public v6(Set<b> set, @Nullable qa qaVar) {
        this.a = set;
        this.b = qaVar;
    }

    public static eb a(X509Certificate x509Certificate) {
        return eb.e(x509Certificate.getPublicKey().getEncoded()).g();
    }

    public static String a(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha256/" + b((X509Certificate) certificate).b();
    }

    public static eb b(X509Certificate x509Certificate) {
        return eb.e(x509Certificate.getPublicKey().getEncoded()).h();
    }

    public v6 a(@Nullable qa qaVar) {
        return Objects.equals(this.b, qaVar) ? this : new v6(this.a, qaVar);
    }

    public List<b> a(String str) {
        List<b> listEmptyList = Collections.emptyList();
        for (b bVar : this.a) {
            if (bVar.a(str)) {
                if (listEmptyList.isEmpty()) {
                    listEmptyList = new ArrayList<>();
                }
                listEmptyList.add(bVar);
            }
        }
        return listEmptyList;
    }

    public void a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<b> listA = a(str);
        if (listA.isEmpty()) {
            return;
        }
        qa qaVar = this.b;
        if (qaVar != null) {
            list = qaVar.a(list, str);
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i);
            int size2 = listA.size();
            eb ebVarB = null;
            eb ebVarA = null;
            for (int i2 = 0; i2 < size2; i2++) {
                b bVar = listA.get(i2);
                if (bVar.c.equals("sha256/")) {
                    if (ebVarB == null) {
                        ebVarB = b(x509Certificate);
                    }
                    if (bVar.d.equals(ebVarB)) {
                        return;
                    }
                } else {
                    if (!bVar.c.equals("sha1/")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + bVar.c);
                    }
                    if (ebVarA == null) {
                        ebVarA = a(x509Certificate);
                    }
                    if (bVar.d.equals(ebVarA)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            X509Certificate x509Certificate2 = (X509Certificate) list.get(i3);
            sb.append("\n    ");
            sb.append(a((Certificate) x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        int size4 = listA.size();
        for (int i4 = 0; i4 < size4; i4++) {
            b bVar2 = listA.get(i4);
            sb.append("\n    ");
            sb.append(bVar2);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    public void a(String str, Certificate... certificateArr) throws SSLPeerUnverifiedException {
        a(str, Arrays.asList(certificateArr));
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v6) {
            v6 v6Var = (v6) obj;
            if (Objects.equals(this.b, v6Var.b) && this.a.equals(v6Var.a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Objects.hashCode(this.b) * 31) + this.a.hashCode();
    }
}
