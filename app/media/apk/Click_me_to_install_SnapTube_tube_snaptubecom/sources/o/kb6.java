package o;

import java.util.ArrayList;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes2.dex */
public class kb6 {
    public final Object[] a;
    public final Class[] b;

    public kb6(List list) {
        if (list == null) {
            this.a = null;
            this.b = null;
            return;
        }
        int size = list.size();
        this.a = new Object[size];
        this.b = new Class[size];
        for (int i = 0; i < size; i++) {
            jb6 jb6Var = (jb6) list.get(i);
            this.a[i] = jb6Var.d();
            this.b[i] = jb6Var.f().i();
        }
    }

    public static kb6 a(Object... objArr) {
        if (objArr != null && objArr.length % 2 == 0) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < objArr.length; i += 2) {
                Object obj = objArr[i];
                Object obj2 = objArr[i + 1];
                if (obj instanceof hb6) {
                    arrayList.add(new jb6((hb6) obj, obj2));
                } else if (obj instanceof Class) {
                    arrayList.add(new jb6((Class) obj, obj2));
                } else if (obj instanceof String) {
                    try {
                        arrayList.add(new jb6((String) obj, obj2));
                    } catch (ClassNotFoundException unused) {
                        throw new IllegalArgumentException("params error type, in " + i + " of params");
                    }
                } else {
                    throw new IllegalArgumentException("params error type, in " + i + " of params");
                }
            }
            return new kb6(arrayList);
        }
        throw new IllegalArgumentException("params can't be null or length odd");
    }

    public static String d(Class[] clsArr) {
        String str = null;
        if (clsArr != null) {
            for (Class cls : clsArr) {
                if (str == null) {
                    str = cls.getName();
                } else {
                    str = str + RequestTimeModel.DELIMITER + cls.getName();
                }
            }
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public Class[] b() {
        return this.b;
    }

    public Object[] c() {
        return this.a;
    }
}
