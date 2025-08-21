package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import o.b88;
import o.bx2;
import o.c31;
import o.cr3;
import o.d37;
import o.dn2;
import o.h37;
import o.tu2;
import o.v22;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public class SequencesKt__SequencesKt extends h37 {

    /* loaded from: classes5.dex */
    public static final class a implements d37 {
        public final /* synthetic */ Iterator a;

        public a(Iterator it2) {
            this.a = it2;
        }

        @Override // o.d37
        public Iterator iterator() {
            return this.a;
        }
    }

    public static d37 c(Iterator it2) {
        cr3.f(it2, "<this>");
        return d(new a(it2));
    }

    public static d37 d(d37 d37Var) {
        cr3.f(d37Var, "<this>");
        if (!(d37Var instanceof c31)) {
            return new c31(d37Var);
        }
        return d37Var;
    }

    public static d37 e() {
        return v22.a;
    }

    public static final d37 f(d37 d37Var) {
        cr3.f(d37Var, "<this>");
        return g(d37Var, new vu2() { // from class: kotlin.sequences.SequencesKt__SequencesKt$flatten$1
            @Override // o.vu2
            @NotNull
            public final Iterator<Object> invoke(@NotNull d37 d37Var2) {
                cr3.f(d37Var2, "it");
                return d37Var2.iterator();
            }
        });
    }

    public static final d37 g(d37 d37Var, vu2 vu2Var) {
        if (d37Var instanceof b88) {
            return ((b88) d37Var).d(vu2Var);
        }
        return new dn2(d37Var, new vu2() { // from class: kotlin.sequences.SequencesKt__SequencesKt$flatten$3
            @Override // o.vu2
            public final Object invoke(Object obj) {
                return obj;
            }
        }, vu2Var);
    }

    public static d37 h(final Object obj, vu2 vu2Var) {
        cr3.f(vu2Var, "nextFunction");
        if (obj == null) {
            return v22.a;
        }
        return new bx2(new tu2() { // from class: kotlin.sequences.SequencesKt__SequencesKt$generateSequence$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final Object invoke() {
                return obj;
            }
        }, vu2Var);
    }

    public static d37 i(tu2 tu2Var, vu2 vu2Var) {
        cr3.f(tu2Var, "seedFunction");
        cr3.f(vu2Var, "nextFunction");
        return new bx2(tu2Var, vu2Var);
    }

    public static final d37 j(Object... objArr) {
        cr3.f(objArr, "elements");
        if (objArr.length == 0) {
            return e();
        }
        return ArraysKt___ArraysKt.o(objArr);
    }
}
