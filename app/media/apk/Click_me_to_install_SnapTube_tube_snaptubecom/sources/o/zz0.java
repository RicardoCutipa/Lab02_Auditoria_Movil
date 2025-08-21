package o;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class zz0 {
    public final List a = new ArrayList();

    public void a(n98 n98Var) {
        this.a.add(n98Var);
    }

    public void b(Path path) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            zi8.b(path, (n98) this.a.get(size));
        }
    }
}
