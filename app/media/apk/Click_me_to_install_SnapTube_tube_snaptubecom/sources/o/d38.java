package o;
/* loaded from: classes2.dex */
public final class d38 implements gd2 {

    /* loaded from: classes2.dex */
    public static final class a {
        public static final d38 a = new d38();
    }

    public static d38 a() {
        return a.a;
    }

    public static xt0 b() {
        return (xt0) x16.c(c38.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // o.a76
    /* renamed from: c */
    public xt0 get() {
        return b();
    }
}
