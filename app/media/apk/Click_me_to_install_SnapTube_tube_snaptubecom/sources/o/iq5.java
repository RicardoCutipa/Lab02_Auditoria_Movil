package o;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;
/* loaded from: classes2.dex */
public abstract class iq5 extends Fragment {
    public final LinkedHashSet b = new LinkedHashSet();

    public boolean A2(uf5 uf5Var) {
        return this.b.add(uf5Var);
    }

    public void B2() {
        this.b.clear();
    }
}
