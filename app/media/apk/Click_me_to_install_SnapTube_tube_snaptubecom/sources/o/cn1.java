package o;

import java.io.File;
import o.vm1;
/* loaded from: classes.dex */
public abstract class cn1 implements vm1.a {
    public final long a;
    public final a b;

    /* loaded from: classes.dex */
    public interface a {
        File a();
    }

    public cn1(a aVar, long j) {
        this.a = j;
        this.b = aVar;
    }

    @Override // o.vm1.a
    public vm1 build() {
        File a2 = this.b.a();
        if (a2 == null) {
            return null;
        }
        if (!a2.isDirectory() && !a2.mkdirs()) {
            return null;
        }
        return dn1.c(a2, this.a);
    }
}
