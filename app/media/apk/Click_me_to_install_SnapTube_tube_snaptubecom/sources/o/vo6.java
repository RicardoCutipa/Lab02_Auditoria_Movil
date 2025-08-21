package o;

import java.io.File;
import java.util.concurrent.Callable;
import o.jt7;
/* loaded from: classes.dex */
public class vo6 implements jt7.c {
    public final String a;
    public final File b;
    public final Callable c;
    public final jt7.c d;

    public vo6(String str, File file, Callable callable, jt7.c cVar) {
        this.a = str;
        this.b = file;
        this.c = callable;
        this.d = cVar;
    }

    @Override // o.jt7.c
    public jt7 a(jt7.b bVar) {
        return new androidx.room.j(bVar.a, this.a, this.b, this.c, bVar.c.a, this.d.a(bVar));
    }
}
