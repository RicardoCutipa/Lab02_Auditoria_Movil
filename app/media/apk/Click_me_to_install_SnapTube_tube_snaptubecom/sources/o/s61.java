package o;

import java.io.File;
import java.io.IOException;
/* loaded from: classes2.dex */
public class s61 {
    public final String a;
    public final zh2 b;

    public s61(String str, zh2 zh2Var) {
        this.a = str;
        this.b = zh2Var;
    }

    public boolean a() {
        try {
            return b().createNewFile();
        } catch (IOException e) {
            jb4 f = jb4.f();
            f.e("Error creating marker: " + this.a, e);
            return false;
        }
    }

    public final File b() {
        return this.b.d(this.a);
    }

    public boolean c() {
        return b().exists();
    }

    public boolean d() {
        return b().delete();
    }
}
