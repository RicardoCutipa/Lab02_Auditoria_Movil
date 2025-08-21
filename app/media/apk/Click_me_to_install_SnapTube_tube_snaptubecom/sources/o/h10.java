package o;

import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public abstract class h10 implements ui {
    public final List a;

    public h10(List list) {
        this.a = list;
    }

    @Override // o.ui
    public List b() {
        return this.a;
    }

    @Override // o.ui
    public boolean c() {
        if (this.a.isEmpty()) {
            return true;
        }
        if (this.a.size() == 1 && ((oy3) this.a.get(0)).h()) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.a.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.a.toArray()));
        }
        return sb.toString();
    }
}
