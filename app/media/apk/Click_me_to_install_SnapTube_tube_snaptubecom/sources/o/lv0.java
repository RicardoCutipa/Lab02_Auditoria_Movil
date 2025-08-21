package o;

import java.util.Iterator;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
/* loaded from: classes3.dex */
public final class lv0 extends ji6 {
    public final ji6 a;
    public final ji6 b;

    public lv0(ji6 ji6Var, ji6 ji6Var2) {
        cr3.f(ji6Var, "left");
        cr3.f(ji6Var2, "right");
        this.a = ji6Var;
        this.b = ji6Var2;
    }

    @Override // o.ji6
    public Iterator a() {
        return SequencesKt___SequencesKt.z(SequencesKt__SequencesKt.c(this.a.a()), SequencesKt__SequencesKt.c(this.b.a())).iterator();
    }
}
