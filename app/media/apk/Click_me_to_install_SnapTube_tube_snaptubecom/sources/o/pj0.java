package o;
/* loaded from: classes2.dex */
public abstract class pj0 {
    public static void a(long j, em5 em5Var, x68[] x68VarArr) {
        int i;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (em5Var.a() > 1) {
                int c = c(em5Var);
                int c2 = c(em5Var);
                int c3 = em5Var.c() + c2;
                if (c2 != -1 && c2 <= em5Var.a()) {
                    if (c == 4 && c2 >= 8) {
                        int z3 = em5Var.z();
                        int F = em5Var.F();
                        if (F == 49) {
                            i = em5Var.k();
                        } else {
                            i = 0;
                        }
                        int z4 = em5Var.z();
                        if (F == 47) {
                            em5Var.N(1);
                        }
                        if (z3 == 181 && ((F == 49 || F == 47) && z4 == 3)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (F == 49) {
                            if (i != 1195456820) {
                                z2 = false;
                            }
                            z &= z2;
                        }
                        if (z) {
                            b(j, em5Var, x68VarArr);
                        }
                    }
                } else {
                    ga4.i("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    c3 = em5Var.d();
                }
                em5Var.M(c3);
            } else {
                return;
            }
        }
    }

    public static void b(long j, em5 em5Var, x68[] x68VarArr) {
        int z = em5Var.z();
        if ((z & 64) != 0) {
            em5Var.N(1);
            int i = (z & 31) * 3;
            int c = em5Var.c();
            for (x68 x68Var : x68VarArr) {
                em5Var.M(c);
                x68Var.d(em5Var, i);
                x68Var.a(j, 1, i, 0, null);
            }
        }
    }

    public static int c(em5 em5Var) {
        int i = 0;
        while (em5Var.a() != 0) {
            int z = em5Var.z();
            i += z;
            if (z != 255) {
                return i;
            }
        }
        return -1;
    }
}
