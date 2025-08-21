package o;

import java.util.List;
/* loaded from: classes.dex */
public class ji implements ui {
    public final List a;

    public ji(List list) {
        this.a = list;
    }

    @Override // o.ui
    public u40 a() {
        if (((oy3) this.a.get(0)).h()) {
            return new vz5(this.a);
        }
        return new hn5(this.a);
    }

    @Override // o.ui
    public List b() {
        return this.a;
    }

    @Override // o.ui
    public boolean c() {
        if (this.a.size() != 1 || !((oy3) this.a.get(0)).h()) {
            return false;
        }
        return true;
    }
}
