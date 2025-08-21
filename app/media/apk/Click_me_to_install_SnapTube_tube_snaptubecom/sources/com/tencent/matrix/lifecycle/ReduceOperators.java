package com.tencent.matrix.lifecycle;

import java.util.Collection;
import o.cr3;
import o.nf1;
import o.og3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ReduceOperators {
    public static final a d = new a(null);
    public static final vu2 a = new vu2() { // from class: com.tencent.matrix.lifecycle.ReduceOperators$Companion$OR$1
        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(invoke((Collection) obj));
        }

        public final boolean invoke(@NotNull Collection<? extends og3> collection) {
            cr3.f(collection, "statefuls");
            if (collection.isEmpty()) {
                return false;
            }
            for (og3 og3Var : collection) {
                if (og3Var.f()) {
                    return true;
                }
            }
            return false;
        }
    };
    public static final vu2 b = new vu2() { // from class: com.tencent.matrix.lifecycle.ReduceOperators$Companion$AND$1
        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(invoke((Collection) obj));
        }

        public final boolean invoke(@NotNull Collection<? extends og3> collection) {
            cr3.f(collection, "statefuls");
            if (collection.isEmpty()) {
                return true;
            }
            for (og3 og3Var : collection) {
                if (!og3Var.f()) {
                    return false;
                }
            }
            return true;
        }
    };
    public static final vu2 c = new vu2() { // from class: com.tencent.matrix.lifecycle.ReduceOperators$Companion$NONE$1
        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(invoke((Collection) obj));
        }

        public final boolean invoke(@NotNull Collection<? extends og3> collection) {
            cr3.f(collection, "statefuls");
            if (collection.isEmpty()) {
                return true;
            }
            for (og3 og3Var : collection) {
                if (og3Var.f()) {
                    return false;
                }
            }
            return true;
        }
    };

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final vu2 a() {
            return ReduceOperators.b;
        }

        public final vu2 b() {
            return ReduceOperators.a;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
