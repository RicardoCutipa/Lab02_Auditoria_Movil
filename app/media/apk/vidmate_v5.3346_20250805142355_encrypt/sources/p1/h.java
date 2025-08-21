package p1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final String f3582a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3583b;

    /* renamed from: c  reason: collision with root package name */
    public final long f3584c;

    /* renamed from: d  reason: collision with root package name */
    public final long f3585d;
    public final long e;

    /* renamed from: f  reason: collision with root package name */
    public final long f3586f;

    /* renamed from: g  reason: collision with root package name */
    public final long f3587g;

    /* renamed from: h  reason: collision with root package name */
    public final Long f3588h;

    /* renamed from: i  reason: collision with root package name */
    public final Long f3589i;

    /* renamed from: j  reason: collision with root package name */
    public final Long f3590j;

    /* renamed from: k  reason: collision with root package name */
    public final Boolean f3591k;

    public h(String str, String str2, long j6, long j7, long j8, long j9, long j10, Long l6, Long l7, Long l8, Boolean bool) {
        a1.n.d(str);
        a1.n.d(str2);
        a1.n.b(j6 >= 0);
        a1.n.b(j7 >= 0);
        a1.n.b(j8 >= 0);
        a1.n.b(j10 >= 0);
        this.f3582a = str;
        this.f3583b = str2;
        this.f3584c = j6;
        this.f3585d = j7;
        this.e = j8;
        this.f3586f = j9;
        this.f3587g = j10;
        this.f3588h = l6;
        this.f3589i = l7;
        this.f3590j = l8;
        this.f3591k = bool;
    }

    public final h a(long j6, long j7) {
        return new h(this.f3582a, this.f3583b, this.f3584c, this.f3585d, this.e, this.f3586f, j6, Long.valueOf(j7), this.f3589i, this.f3590j, this.f3591k);
    }

    public final h b(Long l6, Long l7, Boolean bool) {
        Boolean bool2;
        if (bool != null && !bool.booleanValue()) {
            bool2 = null;
        } else {
            bool2 = bool;
        }
        return new h(this.f3582a, this.f3583b, this.f3584c, this.f3585d, this.e, this.f3586f, this.f3587g, this.f3588h, l6, l7, bool2);
    }

    public h(String str, String str2, long j6) {
        this(str, str2, 0L, 0L, 0L, j6, 0L, null, null, null, null);
    }
}
