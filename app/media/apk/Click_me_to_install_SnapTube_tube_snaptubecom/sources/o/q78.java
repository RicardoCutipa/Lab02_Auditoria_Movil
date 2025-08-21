package o;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class q78 {
    public final List a = new ArrayList();

    /* loaded from: classes.dex */
    public static final class a {
        public final Class a;
        public final Class b;
        public final yj6 c;

        public a(Class cls, Class cls2, yj6 yj6Var) {
            this.a = cls;
            this.b = cls2;
            this.c = yj6Var;
        }

        public boolean a(Class cls, Class cls2) {
            if (this.a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.b)) {
                return true;
            }
            return false;
        }
    }

    public synchronized yj6 a(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return id8.b();
        }
        for (a aVar : this.a) {
            if (aVar.a(cls, cls2)) {
                return aVar.c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public synchronized List b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a aVar : this.a) {
            if (aVar.a(cls, cls2) && !arrayList.contains(aVar.b)) {
                arrayList.add(aVar.b);
            }
        }
        return arrayList;
    }

    public synchronized void c(Class cls, Class cls2, yj6 yj6Var) {
        this.a.add(new a(cls, cls2, yj6Var));
    }
}
