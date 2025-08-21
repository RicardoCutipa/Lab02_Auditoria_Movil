package o;

import com.google.android.datatransport.Priority;
/* loaded from: classes2.dex */
public abstract class o42 {
    public static o42 d(Object obj) {
        return new ry(null, obj, Priority.DEFAULT);
    }

    public static o42 e(Object obj) {
        return new ry(null, obj, Priority.HIGHEST);
    }

    public abstract Integer a();

    public abstract Object b();

    public abstract Priority c();
}
