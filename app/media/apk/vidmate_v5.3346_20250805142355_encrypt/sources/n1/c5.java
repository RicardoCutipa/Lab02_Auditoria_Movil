package n1;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class c5 {

    /* renamed from: c  reason: collision with root package name */
    public static final c5 f2771c = new c5();

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f2773b = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final f4 f2772a = new f4();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [n1.t4] */
    /* JADX WARN: Type inference failed for: r3v7, types: [n1.t4] */
    public final <T> e5<T> a(Class<T> cls) {
        r4 o6;
        r4 r4Var;
        Class<?> cls2;
        Charset charset = l3.f2928a;
        if (cls != null) {
            e5<T> e5Var = (e5) this.f2773b.get(cls);
            if (e5Var == null) {
                f4 f4Var = this.f2772a;
                f4Var.getClass();
                Class<?> cls3 = g5.f2836a;
                if (!i3.class.isAssignableFrom(cls) && (cls2 = g5.f2836a) != null && !cls2.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                }
                l4 b6 = f4Var.f2811a.b(cls);
                if (b6.b()) {
                    if (i3.class.isAssignableFrom(cls)) {
                        r4Var = new t4(g5.f2839d, z2.f3179a, b6.c());
                    } else {
                        p5<?, ?> p5Var = g5.f2837b;
                        x2<?> x2Var = z2.f3180b;
                        if (x2Var != null) {
                            r4Var = new t4(p5Var, x2Var, b6.c());
                        } else {
                            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                        }
                    }
                    o6 = r4Var;
                } else {
                    boolean z5 = false;
                    if (i3.class.isAssignableFrom(cls)) {
                        if (b6.a() == 1) {
                            z5 = true;
                        }
                        if (z5) {
                            o6 = r4.o(b6, w4.f3120b, y3.f3171b, g5.f2839d, z2.f3179a, m4.f2947b);
                        } else {
                            o6 = r4.o(b6, w4.f3120b, y3.f3171b, g5.f2839d, null, m4.f2947b);
                        }
                    } else {
                        if (b6.a() == 1) {
                            z5 = true;
                        }
                        if (z5) {
                            u4 u4Var = w4.f3119a;
                            a4 a4Var = y3.f3170a;
                            p5<?, ?> p5Var2 = g5.f2837b;
                            x2<?> x2Var2 = z2.f3180b;
                            if (x2Var2 != null) {
                                o6 = r4.o(b6, u4Var, a4Var, p5Var2, x2Var2, m4.f2946a);
                            } else {
                                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                            }
                        } else {
                            o6 = r4.o(b6, w4.f3119a, y3.f3170a, g5.f2838c, null, m4.f2946a);
                        }
                    }
                }
                e5<T> e5Var2 = (e5) this.f2773b.putIfAbsent(cls, o6);
                if (e5Var2 != null) {
                    return e5Var2;
                }
                return o6;
            }
            return e5Var;
        }
        throw new NullPointerException("messageType");
    }
}
