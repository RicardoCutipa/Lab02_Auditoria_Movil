package o;

import java.util.Set;
/* loaded from: classes2.dex */
public abstract class e0 implements my0 {
    @Override // o.my0
    public Object a(Class cls) {
        b76 d = d(cls);
        if (d == null) {
            return null;
        }
        return d.get();
    }

    @Override // o.my0
    public Set c(Class cls) {
        return (Set) b(cls).get();
    }
}
