package o;

import java.util.concurrent.Executor;
/* loaded from: classes2.dex */
public final class l62 implements gd2 {

    /* loaded from: classes2.dex */
    public static final class a {
        public static final l62 a = new l62();
    }

    public static l62 a() {
        return a.a;
    }

    public static Executor b() {
        return (Executor) x16.c(k62.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // o.a76
    /* renamed from: c */
    public Executor get() {
        return b();
    }
}
