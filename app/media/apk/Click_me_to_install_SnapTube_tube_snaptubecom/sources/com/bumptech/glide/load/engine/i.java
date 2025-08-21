package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.engine.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o.g06;
import o.jj6;
import o.pj5;
import o.w16;
/* loaded from: classes.dex */
public class i {
    public final Class a;
    public final g06 b;
    public final List c;
    public final String d;

    public i(Class cls, Class cls2, Class cls3, List list, g06 g06Var) {
        this.a = cls;
        this.b = g06Var;
        this.c = (List) w16.c(list);
        this.d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public jj6 a(com.bumptech.glide.load.data.a aVar, pj5 pj5Var, int i, int i2, e.a aVar2) {
        List list = (List) w16.d(this.b.a());
        try {
            return b(aVar, pj5Var, i, i2, aVar2, list);
        } finally {
            this.b.b(list);
        }
    }

    public final jj6 b(com.bumptech.glide.load.data.a aVar, pj5 pj5Var, int i, int i2, e.a aVar2, List list) {
        int size = this.c.size();
        jj6 jj6Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                jj6Var = ((e) this.c.get(i3)).a(aVar, i, i2, pj5Var, aVar2);
            } catch (GlideException e) {
                list.add(e);
            }
            if (jj6Var != null) {
                break;
            }
        }
        if (jj6Var != null) {
            return jj6Var;
        }
        throw new GlideException(this.d, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.c.toArray()) + '}';
    }
}
