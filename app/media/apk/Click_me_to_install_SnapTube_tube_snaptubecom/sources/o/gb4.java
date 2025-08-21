package o;

import android.util.Log;
/* loaded from: classes.dex */
public abstract class gb4 {
    public static gb4 a = null;
    public static final int b = 20;

    /* loaded from: classes.dex */
    public static class a extends gb4 {
        public int c;

        public a(int i) {
            super(i);
            this.c = i;
        }

        @Override // o.gb4
        public void a(String str, String str2, Throwable... thArr) {
            if (this.c <= 3) {
                if (thArr != null && thArr.length >= 1) {
                    Log.d(str, str2, thArr[0]);
                } else {
                    Log.d(str, str2);
                }
            }
        }

        @Override // o.gb4
        public void b(String str, String str2, Throwable... thArr) {
            if (this.c <= 6) {
                if (thArr != null && thArr.length >= 1) {
                    Log.e(str, str2, thArr[0]);
                } else {
                    Log.e(str, str2);
                }
            }
        }

        @Override // o.gb4
        public void d(String str, String str2, Throwable... thArr) {
            if (this.c <= 4) {
                if (thArr != null && thArr.length >= 1) {
                    Log.i(str, str2, thArr[0]);
                } else {
                    Log.i(str, str2);
                }
            }
        }

        @Override // o.gb4
        public void g(String str, String str2, Throwable... thArr) {
            if (this.c <= 2) {
                if (thArr != null && thArr.length >= 1) {
                    Log.v(str, str2, thArr[0]);
                } else {
                    Log.v(str, str2);
                }
            }
        }

        @Override // o.gb4
        public void h(String str, String str2, Throwable... thArr) {
            if (this.c <= 5) {
                if (thArr != null && thArr.length >= 1) {
                    Log.w(str, str2, thArr[0]);
                } else {
                    Log.w(str, str2);
                }
            }
        }
    }

    public gb4(int i) {
    }

    public static synchronized gb4 c() {
        gb4 gb4Var;
        synchronized (gb4.class) {
            try {
                if (a == null) {
                    a = new a(3);
                }
                gb4Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gb4Var;
    }

    public static synchronized void e(gb4 gb4Var) {
        synchronized (gb4.class) {
            a = gb4Var;
        }
    }

    public static String f(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        int i = b;
        if (length >= i) {
            sb.append(str.substring(0, i));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public abstract void a(String str, String str2, Throwable... thArr);

    public abstract void b(String str, String str2, Throwable... thArr);

    public abstract void d(String str, String str2, Throwable... thArr);

    public abstract void g(String str, String str2, Throwable... thArr);

    public abstract void h(String str, String str2, Throwable... thArr);
}
