package o;

import java.util.Objects;
import o.t90;
import o.wm2;
/* loaded from: classes2.dex */
public final class um2 extends t90 {

    /* loaded from: classes2.dex */
    public static final class b implements t90.f {
        public final an2 a;
        public final int b;
        public final wm2.a c;

        @Override // o.t90.f
        public t90.e a(mb2 mb2Var, long j) {
            long position = mb2Var.getPosition();
            long c = c(mb2Var);
            long peekPosition = mb2Var.getPeekPosition();
            mb2Var.advancePeekPosition(Math.max(6, this.a.c));
            long c2 = c(mb2Var);
            long peekPosition2 = mb2Var.getPeekPosition();
            if (c <= j && c2 > j) {
                return t90.e.e(peekPosition);
            }
            if (c2 <= j) {
                return t90.e.f(c2, peekPosition2);
            }
            return t90.e.d(c, position);
        }

        @Override // o.t90.f
        public /* synthetic */ void b() {
            u90.a(this);
        }

        public final long c(mb2 mb2Var) {
            while (mb2Var.getPeekPosition() < mb2Var.getLength() - 6 && !wm2.h(mb2Var, this.a, this.b, this.c)) {
                mb2Var.advancePeekPosition(1);
            }
            if (mb2Var.getPeekPosition() >= mb2Var.getLength() - 6) {
                mb2Var.advancePeekPosition((int) (mb2Var.getLength() - mb2Var.getPeekPosition()));
                return this.a.j;
            }
            return this.c.a;
        }

        public b(an2 an2Var, int i) {
            this.a = an2Var;
            this.b = i;
            this.c = new wm2.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public um2(final an2 an2Var, int i, long j, long j2) {
        super(new t90.d() { // from class: o.tm2
            @Override // o.t90.d
            public final long a(long j3) {
                return an2.this.k(j3);
            }
        }, new b(an2Var, i), an2Var.h(), 0L, an2Var.j, j, j2, an2Var.e(), Math.max(6, an2Var.c));
        Objects.requireNonNull(an2Var);
    }
}
