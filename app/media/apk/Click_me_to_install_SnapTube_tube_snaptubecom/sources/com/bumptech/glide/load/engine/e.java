package com.bumptech.glide.load.engine;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import o.g06;
import o.jj6;
import o.oj6;
import o.pj5;
import o.w16;
import o.yj6;
/* loaded from: classes.dex */
public class e {
    public final Class a;
    public final List b;
    public final yj6 c;
    public final g06 d;
    public final String e;

    /* loaded from: classes.dex */
    public interface a {
        jj6 a(jj6 jj6Var);
    }

    public e(Class cls, Class cls2, Class cls3, List list, yj6 yj6Var, g06 g06Var) {
        this.a = cls;
        this.b = list;
        this.c = yj6Var;
        this.d = g06Var;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public jj6 a(com.bumptech.glide.load.data.a aVar, int i, int i2, pj5 pj5Var, a aVar2) {
        return this.c.a(aVar2.a(b(aVar, i, i2, pj5Var)), pj5Var);
    }

    public final jj6 b(com.bumptech.glide.load.data.a aVar, int i, int i2, pj5 pj5Var) {
        List list = (List) w16.d(this.d.a());
        try {
            return c(aVar, i, i2, pj5Var, list);
        } finally {
            this.d.b(list);
        }
    }

    public final jj6 c(com.bumptech.glide.load.data.a aVar, int i, int i2, pj5 pj5Var, List list) {
        int size = this.b.size();
        jj6 jj6Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            oj6 oj6Var = (oj6) this.b.get(i3);
            try {
                if (oj6Var.b(aVar.c(), pj5Var)) {
                    jj6Var = oj6Var.a(aVar.c(), i, i2, pj5Var);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + oj6Var, e);
                }
                list.add(e);
            }
            if (jj6Var != null) {
                break;
            }
        }
        if (jj6Var != null) {
            return jj6Var;
        }
        throw new GlideException(this.e, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }
}
