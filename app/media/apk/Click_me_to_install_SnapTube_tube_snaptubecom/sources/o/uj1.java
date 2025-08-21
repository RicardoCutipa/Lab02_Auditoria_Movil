package o;

import java.util.List;
/* loaded from: classes2.dex */
public abstract class uj1 {

    /* loaded from: classes2.dex */
    public static final class a extends uj1 {
        public final List a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List list) {
            super(null);
            cr3.f(list, "list");
            this.a = list;
        }

        public final List a() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && cr3.a(this.a, ((a) obj).a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            List list = this.a;
            return "UriList(list=" + list + ")";
        }
    }

    public uj1() {
    }

    public /* synthetic */ uj1(nf1 nf1Var) {
        this();
    }
}
