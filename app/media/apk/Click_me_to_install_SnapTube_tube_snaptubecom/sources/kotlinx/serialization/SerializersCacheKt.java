package kotlinx.serialization;

import java.util.List;
import o.a47;
import o.ae0;
import o.b47;
import o.cr3;
import o.ex3;
import o.f47;
import o.fg0;
import o.jv2;
import o.ux3;
import o.vu2;
import o.vx3;
import o.yl5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public abstract class SerializersCacheKt {
    public static final a47 a = fg0.a(new vu2() { // from class: kotlinx.serialization.SerializersCacheKt$SERIALIZERS_CACHE$1
        @Override // o.vu2
        @Nullable
        public final ux3 invoke(@NotNull ex3 ex3Var) {
            cr3.f(ex3Var, "it");
            return b47.d(ex3Var);
        }
    });
    public static final a47 b = fg0.a(new vu2() { // from class: kotlinx.serialization.SerializersCacheKt$SERIALIZERS_CACHE_NULLABLE$1
        @Override // o.vu2
        @Nullable
        public final ux3 invoke(@NotNull ex3 ex3Var) {
            ux3 t;
            cr3.f(ex3Var, "it");
            ux3 d2 = b47.d(ex3Var);
            if (d2 == null || (t = ae0.t(d2)) == null) {
                return null;
            }
            return t;
        }
    });
    public static final yl5 c = fg0.b(new jv2() { // from class: kotlinx.serialization.SerializersCacheKt$PARAMETRIZED_SERIALIZERS_CACHE$1
        @Override // o.jv2
        @Nullable
        public final ux3 invoke(@NotNull ex3 ex3Var, @NotNull List<? extends vx3> list) {
            cr3.f(ex3Var, "clazz");
            cr3.f(list, "types");
            List g = b47.g(f47.a(), list, true);
            cr3.c(g);
            return b47.a(ex3Var, list, g);
        }
    });
    public static final yl5 d = fg0.b(new jv2() { // from class: kotlinx.serialization.SerializersCacheKt$PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$1
        @Override // o.jv2
        @Nullable
        public final ux3 invoke(@NotNull ex3 ex3Var, @NotNull List<? extends vx3> list) {
            ux3 t;
            cr3.f(ex3Var, "clazz");
            cr3.f(list, "types");
            List g = b47.g(f47.a(), list, true);
            cr3.c(g);
            ux3 a2 = b47.a(ex3Var, list, g);
            if (a2 == null || (t = ae0.t(a2)) == null) {
                return null;
            }
            return t;
        }
    });

    public static final ux3 a(ex3 ex3Var, boolean z) {
        cr3.f(ex3Var, "clazz");
        if (!z) {
            ux3 a2 = a.a(ex3Var);
            if (a2 == null) {
                return null;
            }
            return a2;
        }
        return b.a(ex3Var);
    }

    public static final Object b(ex3 ex3Var, List list, boolean z) {
        cr3.f(ex3Var, "clazz");
        cr3.f(list, "types");
        if (!z) {
            return c.a(ex3Var, list);
        }
        return d.a(ex3Var, list);
    }
}
