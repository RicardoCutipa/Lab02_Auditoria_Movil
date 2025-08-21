package o;

import com.wandoujia.em.common.protomodel.CardData;
import java.util.List;
/* loaded from: classes4.dex */
public final class v33 extends CardData {
    public final long a;
    public final long b;
    public final List c;
    public final String d;
    public final long e;

    public /* synthetic */ v33(long j, long j2, List list, String str, long j3, int i, nf1 nf1Var) {
        this(j, j2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? "" : str, j3);
    }

    public final long a() {
        return this.b;
    }

    public final String b() {
        return this.d;
    }

    public final List c() {
        return this.c;
    }

    public final long d() {
        return this.a;
    }

    public final long e() {
        return this.e;
    }

    public v33(long j, long j2, List list, String str, long j3) {
        this.a = j;
        this.b = j2;
        this.c = list;
        this.d = str;
        this.e = j3;
    }
}
