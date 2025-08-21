package o0;

import java.util.Arrays;
import o0.j;
/* compiled from: AutoValue_TransportContext.java */
/* loaded from: classes.dex */
public final class c extends j {

    /* renamed from: a  reason: collision with root package name */
    public final String f3262a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f3263b;

    /* renamed from: c  reason: collision with root package name */
    public final l0.d f3264c;

    /* compiled from: AutoValue_TransportContext.java */
    /* loaded from: classes.dex */
    public static final class a extends j.a {

        /* renamed from: a  reason: collision with root package name */
        public String f3265a;

        /* renamed from: b  reason: collision with root package name */
        public byte[] f3266b;

        /* renamed from: c  reason: collision with root package name */
        public l0.d f3267c;

        public final c a() {
            String str;
            if (this.f3265a == null) {
                str = " backendName";
            } else {
                str = "";
            }
            if (this.f3267c == null) {
                str = k3.e.e(str, " priority");
            }
            if (str.isEmpty()) {
                return new c(this.f3265a, this.f3266b, this.f3267c);
            }
            throw new IllegalStateException(k3.e.e("Missing required properties:", str));
        }

        public final a b(String str) {
            if (str != null) {
                this.f3265a = str;
                return this;
            }
            throw new NullPointerException("Null backendName");
        }

        public final a c(l0.d dVar) {
            if (dVar != null) {
                this.f3267c = dVar;
                return this;
            }
            throw new NullPointerException("Null priority");
        }
    }

    public c(String str, byte[] bArr, l0.d dVar) {
        this.f3262a = str;
        this.f3263b = bArr;
        this.f3264c = dVar;
    }

    @Override // o0.j
    public final String b() {
        return this.f3262a;
    }

    @Override // o0.j
    public final byte[] c() {
        return this.f3263b;
    }

    @Override // o0.j
    public final l0.d d() {
        return this.f3264c;
    }

    public final boolean equals(Object obj) {
        byte[] c6;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f3262a.equals(jVar.b())) {
            byte[] bArr = this.f3263b;
            if (jVar instanceof c) {
                c6 = ((c) jVar).f3263b;
            } else {
                c6 = jVar.c();
            }
            if (Arrays.equals(bArr, c6) && this.f3264c.equals(jVar.d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f3262a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f3263b)) * 1000003) ^ this.f3264c.hashCode();
    }
}
