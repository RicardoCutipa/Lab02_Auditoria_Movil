package o;

import java.util.List;
/* loaded from: classes.dex */
public class oi implements ui {
    public final gi a;
    public final gi b;

    public oi(gi giVar, gi giVar2) {
        this.a = giVar;
        this.b = giVar2;
    }

    @Override // o.ui
    public u40 a() {
        return new yk7(this.a.a(), this.b.a());
    }

    @Override // o.ui
    public List b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // o.ui
    public boolean c() {
        if (this.a.c() && this.b.c()) {
            return true;
        }
        return false;
    }
}
