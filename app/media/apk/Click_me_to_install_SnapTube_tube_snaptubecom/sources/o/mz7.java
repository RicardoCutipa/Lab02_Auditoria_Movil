package o;

import java.util.Locale;
/* loaded from: classes.dex */
public abstract class mz7 {
    public static final lz7 a = new e(null, false);
    public static final lz7 b = new e(null, true);
    public static final lz7 c;
    public static final lz7 d;
    public static final lz7 e;
    public static final lz7 f;

    /* loaded from: classes.dex */
    public static class a implements c {
        static final a b = new a(true);
        private final boolean a;

        private a(boolean z) {
            this.a = z;
        }

        @Override // o.mz7.c
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                int a = mz7.a(Character.getDirectionality(charSequence.charAt(i)));
                if (a != 0) {
                    if (a == 1) {
                        if (!this.a) {
                            return 1;
                        }
                    } else {
                        continue;
                        i++;
                    }
                } else if (this.a) {
                    return 0;
                }
                z = true;
                i++;
            }
            if (z) {
                return this.a ? 1 : 0;
            }
            return 2;
        }
    }

    /* loaded from: classes.dex */
    public static class b implements c {
        static final b a = new b();

        private b() {
        }

        @Override // o.mz7.c
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int i4 = 2;
            while (i < i3 && i4 == 2) {
                i4 = mz7.b(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return i4;
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        int a(CharSequence charSequence, int i, int i2);
    }

    /* loaded from: classes.dex */
    public static abstract class d implements lz7 {
        private final c a;

        public d(c cVar) {
            this.a = cVar;
        }

        private boolean c(CharSequence charSequence, int i, int i2) {
            int a = this.a.a(charSequence, i, i2);
            if (a == 0) {
                return true;
            }
            if (a != 1) {
                return b();
            }
            return false;
        }

        @Override // o.lz7
        public boolean a(CharSequence charSequence, int i, int i2) {
            if (charSequence != null && i >= 0 && i2 >= 0 && charSequence.length() - i2 >= i) {
                if (this.a == null) {
                    return b();
                }
                return c(charSequence, i, i2);
            }
            throw new IllegalArgumentException();
        }

        public abstract boolean b();
    }

    /* loaded from: classes.dex */
    public static class e extends d {
        private final boolean b;

        public e(c cVar, boolean z) {
            super(cVar);
            this.b = z;
        }

        @Override // o.mz7.d
        public boolean b() {
            return this.b;
        }
    }

    /* loaded from: classes.dex */
    public static class f extends d {
        static final f b = new f();

        public f() {
            super(null);
        }

        @Override // o.mz7.d
        public boolean b() {
            if (j08.a(Locale.getDefault()) == 1) {
                return true;
            }
            return false;
        }
    }

    static {
        b bVar = b.a;
        c = new e(bVar, false);
        d = new e(bVar, true);
        e = new e(a.b, false);
        f = f.b;
    }

    public static int a(int i) {
        if (i == 0) {
            return 1;
        }
        if (i != 1 && i != 2) {
            return 2;
        }
        return 0;
    }

    public static int b(int i) {
        if (i != 0) {
            if (i == 1 || i == 2) {
                return 0;
            }
            switch (i) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
