package x;

import android.os.Build;
/* compiled from: Constraints.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: i  reason: collision with root package name */
    public static final b f4593i = new b(new a());

    /* renamed from: a  reason: collision with root package name */
    public i f4594a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4595b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4596c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4597d;
    public boolean e;

    /* renamed from: f  reason: collision with root package name */
    public long f4598f;

    /* renamed from: g  reason: collision with root package name */
    public long f4599g;

    /* renamed from: h  reason: collision with root package name */
    public c f4600h;

    /* compiled from: Constraints.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public c f4601a = new c();
    }

    public b() {
        this.f4594a = i.NOT_REQUIRED;
        this.f4598f = -1L;
        this.f4599g = -1L;
        this.f4600h = new c();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f4595b != bVar.f4595b || this.f4596c != bVar.f4596c || this.f4597d != bVar.f4597d || this.e != bVar.e || this.f4598f != bVar.f4598f || this.f4599g != bVar.f4599g || this.f4594a != bVar.f4594a) {
            return false;
        }
        return this.f4600h.equals(bVar.f4600h);
    }

    public final int hashCode() {
        long j6 = this.f4598f;
        long j7 = this.f4599g;
        return this.f4600h.hashCode() + (((((((((((((this.f4594a.hashCode() * 31) + (this.f4595b ? 1 : 0)) * 31) + (this.f4596c ? 1 : 0)) * 31) + (this.f4597d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31) + ((int) (j7 ^ (j7 >>> 32)))) * 31);
    }

    public b(a aVar) {
        i iVar = i.NOT_REQUIRED;
        this.f4594a = iVar;
        this.f4598f = -1L;
        this.f4599g = -1L;
        this.f4600h = new c();
        this.f4595b = false;
        int i6 = Build.VERSION.SDK_INT;
        this.f4596c = false;
        this.f4594a = iVar;
        this.f4597d = false;
        this.e = false;
        if (i6 >= 24) {
            this.f4600h = aVar.f4601a;
            this.f4598f = -1L;
            this.f4599g = -1L;
        }
    }

    public b(b bVar) {
        this.f4594a = i.NOT_REQUIRED;
        this.f4598f = -1L;
        this.f4599g = -1L;
        this.f4600h = new c();
        this.f4595b = bVar.f4595b;
        this.f4596c = bVar.f4596c;
        this.f4594a = bVar.f4594a;
        this.f4597d = bVar.f4597d;
        this.e = bVar.e;
        this.f4600h = bVar.f4600h;
    }
}
