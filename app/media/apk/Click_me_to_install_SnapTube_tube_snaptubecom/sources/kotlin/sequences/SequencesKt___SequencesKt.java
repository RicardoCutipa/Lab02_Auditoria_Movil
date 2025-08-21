package kotlin.sequences;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import o.b88;
import o.cr3;
import o.d37;
import o.dn2;
import o.i37;
import o.ix3;
import o.oj2;
import o.ox1;
import o.pq7;
import o.sx1;
import o.uu0;
import o.vu0;
import o.vu2;
import o.yw7;
import o.zu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public class SequencesKt___SequencesKt extends i37 {

    /* loaded from: classes5.dex */
    public static final class a implements Iterable, ix3 {
        public final /* synthetic */ d37 a;

        public a(d37 d37Var) {
            this.a = d37Var;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.a.iterator();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements d37 {
        public final /* synthetic */ d37 a;

        public b(d37 d37Var) {
            this.a = d37Var;
        }

        @Override // o.d37
        public Iterator iterator() {
            List F = SequencesKt___SequencesKt.F(this.a);
            zu0.v(F);
            return F.iterator();
        }
    }

    /* loaded from: classes5.dex */
    public static final class c implements d37 {
        public final /* synthetic */ d37 a;
        public final /* synthetic */ Comparator b;

        public c(d37 d37Var, Comparator comparator) {
            this.a = d37Var;
            this.b = comparator;
        }

        @Override // o.d37
        public Iterator iterator() {
            List F = SequencesKt___SequencesKt.F(this.a);
            zu0.w(F, this.b);
            return F.iterator();
        }
    }

    public static d37 A(d37 d37Var) {
        cr3.f(d37Var, "<this>");
        return new b(d37Var);
    }

    public static d37 B(d37 d37Var, Comparator comparator) {
        cr3.f(d37Var, "<this>");
        cr3.f(comparator, "comparator");
        return new c(d37Var, comparator);
    }

    public static d37 C(d37 d37Var, vu2 vu2Var) {
        cr3.f(d37Var, "<this>");
        cr3.f(vu2Var, "predicate");
        return new yw7(d37Var, vu2Var);
    }

    public static Collection D(d37 d37Var, Collection collection) {
        cr3.f(d37Var, "<this>");
        cr3.f(collection, "destination");
        for (Object obj : d37Var) {
            collection.add(obj);
        }
        return collection;
    }

    public static List E(d37 d37Var) {
        cr3.f(d37Var, "<this>");
        Iterator it2 = d37Var.iterator();
        if (!it2.hasNext()) {
            return vu0.j();
        }
        Object next = it2.next();
        if (!it2.hasNext()) {
            return uu0.d(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it2.hasNext()) {
            arrayList.add(it2.next());
        }
        return arrayList;
    }

    public static List F(d37 d37Var) {
        cr3.f(d37Var, "<this>");
        return (List) D(d37Var, new ArrayList());
    }

    public static Iterable k(d37 d37Var) {
        cr3.f(d37Var, "<this>");
        return new a(d37Var);
    }

    public static d37 l(d37 d37Var, int i) {
        cr3.f(d37Var, "<this>");
        if (i >= 0) {
            if (i != 0) {
                if (d37Var instanceof sx1) {
                    return ((sx1) d37Var).a(i);
                }
                return new ox1(d37Var, i);
            }
            return d37Var;
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static d37 m(d37 d37Var, vu2 vu2Var) {
        cr3.f(d37Var, "<this>");
        cr3.f(vu2Var, "predicate");
        return new oj2(d37Var, true, vu2Var);
    }

    public static d37 n(d37 d37Var, vu2 vu2Var) {
        cr3.f(d37Var, "<this>");
        cr3.f(vu2Var, "predicate");
        return new oj2(d37Var, false, vu2Var);
    }

    public static d37 o(d37 d37Var) {
        cr3.f(d37Var, "<this>");
        d37 n = n(d37Var, new vu2() { // from class: kotlin.sequences.SequencesKt___SequencesKt$filterNotNull$1
            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@Nullable Object obj) {
                return Boolean.valueOf(obj == null);
            }
        });
        cr3.d(n, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return n;
    }

    public static Object p(d37 d37Var) {
        cr3.f(d37Var, "<this>");
        Iterator it2 = d37Var.iterator();
        if (it2.hasNext()) {
            return it2.next();
        }
        throw new NoSuchElementException("Sequence is empty.");
    }

    public static Object q(d37 d37Var) {
        cr3.f(d37Var, "<this>");
        Iterator it2 = d37Var.iterator();
        if (!it2.hasNext()) {
            return null;
        }
        return it2.next();
    }

    public static d37 r(d37 d37Var, vu2 vu2Var) {
        cr3.f(d37Var, "<this>");
        cr3.f(vu2Var, "transform");
        return new dn2(d37Var, vu2Var, SequencesKt___SequencesKt$flatMap$2.INSTANCE);
    }

    public static d37 s(d37 d37Var, vu2 vu2Var) {
        cr3.f(d37Var, "<this>");
        cr3.f(vu2Var, "transform");
        return new dn2(d37Var, vu2Var, SequencesKt___SequencesKt$flatMap$1.INSTANCE);
    }

    public static final Appendable t(d37 d37Var, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vu2 vu2Var) {
        cr3.f(d37Var, "<this>");
        cr3.f(appendable, "buffer");
        cr3.f(charSequence, "separator");
        cr3.f(charSequence2, "prefix");
        cr3.f(charSequence3, "postfix");
        cr3.f(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : d37Var) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            pq7.a(appendable, obj, vu2Var);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String u(d37 d37Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vu2 vu2Var) {
        cr3.f(d37Var, "<this>");
        cr3.f(charSequence, "separator");
        cr3.f(charSequence2, "prefix");
        cr3.f(charSequence3, "postfix");
        cr3.f(charSequence4, "truncated");
        String sb = ((StringBuilder) t(d37Var, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, vu2Var)).toString();
        cr3.e(sb, "toString(...)");
        return sb;
    }

    public static /* synthetic */ String v(d37 d37Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vu2 vu2Var, int i2, Object obj) {
        CharSequence charSequence5;
        int i3;
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence6 = "";
        if ((i2 & 2) != 0) {
            charSequence5 = "";
        } else {
            charSequence5 = charSequence2;
        }
        if ((i2 & 4) == 0) {
            charSequence6 = charSequence3;
        }
        if ((i2 & 8) != 0) {
            i3 = -1;
        } else {
            i3 = i;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            vu2Var = null;
        }
        return u(d37Var, charSequence, charSequence5, charSequence6, i3, charSequence7, vu2Var);
    }

    public static Object w(d37 d37Var) {
        cr3.f(d37Var, "<this>");
        Iterator it2 = d37Var.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            while (it2.hasNext()) {
                next = it2.next();
            }
            return next;
        }
        throw new NoSuchElementException("Sequence is empty.");
    }

    public static d37 x(d37 d37Var, vu2 vu2Var) {
        cr3.f(d37Var, "<this>");
        cr3.f(vu2Var, "transform");
        return new b88(d37Var, vu2Var);
    }

    public static d37 y(d37 d37Var, vu2 vu2Var) {
        cr3.f(d37Var, "<this>");
        cr3.f(vu2Var, "transform");
        return o(new b88(d37Var, vu2Var));
    }

    public static d37 z(d37 d37Var, d37 d37Var2) {
        cr3.f(d37Var, "<this>");
        cr3.f(d37Var2, "elements");
        return SequencesKt__SequencesKt.f(SequencesKt__SequencesKt.j(d37Var, d37Var2));
    }
}
