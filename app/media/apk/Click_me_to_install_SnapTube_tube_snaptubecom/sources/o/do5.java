package o;

import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public class do5 {
    public final String a;
    public final long b;
    public final List c;
    public final List d;
    public final tk1 e;

    public do5(String str, long j, List list, List list2) {
        this(str, j, list, list2, null);
    }

    public int a(int i) {
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((zc) this.c.get(i2)).b == i) {
                return i2;
            }
        }
        return -1;
    }

    public do5(String str, long j, List list, List list2, tk1 tk1Var) {
        this.a = str;
        this.b = j;
        this.c = Collections.unmodifiableList(list);
        this.d = Collections.unmodifiableList(list2);
        this.e = tk1Var;
    }
}
