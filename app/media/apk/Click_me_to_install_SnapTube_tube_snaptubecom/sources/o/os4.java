package o;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class os4 {
    public final Map a = new HashMap();

    public boolean a(String str, int i) {
        int i2;
        cr3.f(str, "name");
        Integer num = (Integer) this.a.get(str);
        boolean z = false;
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = 0;
        }
        if ((i2 & i) != 0) {
            z = true;
        }
        this.a.put(str, Integer.valueOf(i | i2));
        return !z;
    }
}
