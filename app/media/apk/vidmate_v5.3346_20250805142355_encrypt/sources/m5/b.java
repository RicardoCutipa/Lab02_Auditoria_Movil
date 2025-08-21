package m5;
/* compiled from: Header.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: d  reason: collision with root package name */
    public static final q5.g f2518d = q5.g.i(":");
    public static final q5.g e = q5.g.i(":status");

    /* renamed from: f  reason: collision with root package name */
    public static final q5.g f2519f = q5.g.i(":method");

    /* renamed from: g  reason: collision with root package name */
    public static final q5.g f2520g = q5.g.i(":path");

    /* renamed from: h  reason: collision with root package name */
    public static final q5.g f2521h = q5.g.i(":scheme");

    /* renamed from: i  reason: collision with root package name */
    public static final q5.g f2522i = q5.g.i(":authority");

    /* renamed from: a  reason: collision with root package name */
    public final q5.g f2523a;

    /* renamed from: b  reason: collision with root package name */
    public final q5.g f2524b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2525c;

    public b(String str, String str2) {
        this(q5.g.i(str), q5.g.i(str2));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!this.f2523a.equals(bVar.f2523a) || !this.f2524b.equals(bVar.f2524b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f2524b.hashCode() + ((this.f2523a.hashCode() + 527) * 31);
    }

    public final String toString() {
        return h5.c.k("%s: %s", this.f2523a.r(), this.f2524b.r());
    }

    public b(q5.g gVar, String str) {
        this(gVar, q5.g.i(str));
    }

    public b(q5.g gVar, q5.g gVar2) {
        this.f2523a = gVar;
        this.f2524b = gVar2;
        this.f2525c = gVar2.o() + gVar.o() + 32;
    }
}
