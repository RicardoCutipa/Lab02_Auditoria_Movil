package o;

import okio.ByteString;
/* loaded from: classes.dex */
public final class lt2 extends fq2 {
    public static final a b = new a(null);
    public static final ByteString c = ByteString.Companion.b("0021F904");
    public final qd0 a;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt2(bi7 bi7Var) {
        super(bi7Var);
        cr3.f(bi7Var, "delegate");
        this.a = new qd0();
    }

    private final long j(ByteString byteString) {
        long j = -1;
        while (true) {
            j = this.a.indexOf(byteString.getByte(0), j + 1);
            if (j != -1 && (!request(byteString.size()) || !this.a.p(j, byteString))) {
            }
        }
        return j;
    }

    private final boolean request(long j) {
        if (this.a.x() >= j) {
            return true;
        }
        long x = j - this.a.x();
        if (super.read(this.a, x) == x) {
            return true;
        }
        return false;
    }

    public final long a(qd0 qd0Var, long j) {
        return tb6.d(this.a.read(qd0Var, j), 0L);
    }

    @Override // o.fq2, o.bi7
    public long read(qd0 qd0Var, long j) {
        cr3.f(qd0Var, "sink");
        request(j);
        if (this.a.x() == 0) {
            if (j != 0) {
                return -1L;
            }
            return 0L;
        }
        long j2 = 0;
        while (true) {
            long j3 = j(c);
            if (j3 == -1) {
                break;
            }
            j2 += a(qd0Var, j3 + 4);
            if (request(5L) && this.a.m(4L) == 0 && this.a.m(1L) < 2) {
                qd0Var.writeByte(this.a.m(0L));
                qd0Var.writeByte(10);
                qd0Var.writeByte(0);
                this.a.skip(3L);
            }
        }
        if (j2 < j) {
            j2 += a(qd0Var, j - j2);
        }
        if (j2 == 0) {
            return -1L;
        }
        return j2;
    }
}
