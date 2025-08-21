package o;

import android.os.Looper;
/* loaded from: classes4.dex */
public interface y08 {
    public static final y08 a = new a();
    public static final y08 b = new b();

    /* loaded from: classes4.dex */
    public static class b implements y08 {
        @Override // o.y08
        public void a(fe0 fe0Var) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return;
            }
            throw new IllegalStateException("Event bus " + fe0Var + " accessed from non-main thread " + Looper.myLooper());
        }
    }

    void a(fe0 fe0Var);

    /* loaded from: classes4.dex */
    public static class a implements y08 {
        @Override // o.y08
        public void a(fe0 fe0Var) {
        }
    }
}
