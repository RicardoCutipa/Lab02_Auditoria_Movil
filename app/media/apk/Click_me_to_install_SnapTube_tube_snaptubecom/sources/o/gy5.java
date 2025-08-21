package o;

import android.util.SparseArray;
/* loaded from: classes2.dex */
public abstract class gy5 {
    public static volatile Class a;

    /* loaded from: classes2.dex */
    public static class a {
        public final Class a;
        public final Object b;

        public a(Class cls, Object obj) {
            this.a = cls;
            this.b = obj;
        }
    }

    public static void a(String str, SparseArray sparseArray) {
        if (a == null) {
            if (nx5.a() == null) {
                return;
            }
            try {
                a = Class.forName("com.snaptube.util.ProductionEnv", true, nx5.a().getClassLoader());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        try {
            int size = sparseArray.size();
            Class<?>[] clsArr = new Class[size];
            Object[] objArr = new Object[size];
            for (int i = 0; i < size; i++) {
                a aVar = (a) sparseArray.get(i);
                if (aVar != null) {
                    clsArr[i] = aVar.a;
                    objArr[i] = aVar.b;
                }
            }
            a.getMethod(str, clsArr).invoke(null, objArr);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void b(Throwable th) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.append(0, new a(Throwable.class, th));
        a("throwExceptForDebugging", sparseArray);
    }
}
