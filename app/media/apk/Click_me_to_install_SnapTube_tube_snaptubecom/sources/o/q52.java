package o;
/* loaded from: classes2.dex */
public final class q52 implements gd2 {

    /* loaded from: classes2.dex */
    public static final class a {
        public static final q52 a = new q52();
    }

    public static q52 a() {
        return a.a;
    }

    public static String b() {
        return (String) x16.c(p52.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // o.a76
    /* renamed from: c */
    public String get() {
        return b();
    }
}
