package o;
/* loaded from: classes2.dex */
public final class t52 implements gd2 {

    /* loaded from: classes2.dex */
    public static final class a {
        public static final t52 a = new t52();
    }

    public static t52 a() {
        return a.a;
    }

    public static o52 c() {
        return (o52) x16.c(p52.d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // o.a76
    /* renamed from: b */
    public o52 get() {
        return c();
    }
}
