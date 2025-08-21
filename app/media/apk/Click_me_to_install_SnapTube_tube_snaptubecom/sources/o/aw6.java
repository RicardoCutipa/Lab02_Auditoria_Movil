package o;

import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
/* loaded from: classes2.dex */
public final class aw6 extends TagPayloadReader {
    public long b;

    public aw6() {
        super(new xx1());
        this.b = C.TIME_UNSET;
    }

    public static Boolean e(em5 em5Var) {
        boolean z = true;
        if (em5Var.z() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static Object f(em5 em5Var, int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 8) {
                            if (i != 10) {
                                if (i != 11) {
                                    return null;
                                }
                                return g(em5Var);
                            }
                            return k(em5Var);
                        }
                        return i(em5Var);
                    }
                    return j(em5Var);
                }
                return l(em5Var);
            }
            return e(em5Var);
        }
        return h(em5Var);
    }

    public static Date g(em5 em5Var) {
        Date date = new Date((long) h(em5Var).doubleValue());
        em5Var.N(2);
        return date;
    }

    public static Double h(em5 em5Var) {
        return Double.valueOf(Double.longBitsToDouble(em5Var.s()));
    }

    public static HashMap i(em5 em5Var) {
        int D = em5Var.D();
        HashMap hashMap = new HashMap(D);
        for (int i = 0; i < D; i++) {
            String l = l(em5Var);
            Object f = f(em5Var, m(em5Var));
            if (f != null) {
                hashMap.put(l, f);
            }
        }
        return hashMap;
    }

    public static HashMap j(em5 em5Var) {
        HashMap hashMap = new HashMap();
        while (true) {
            String l = l(em5Var);
            int m = m(em5Var);
            if (m == 9) {
                return hashMap;
            }
            Object f = f(em5Var, m);
            if (f != null) {
                hashMap.put(l, f);
            }
        }
    }

    public static ArrayList k(em5 em5Var) {
        int D = em5Var.D();
        ArrayList arrayList = new ArrayList(D);
        for (int i = 0; i < D; i++) {
            Object f = f(em5Var, m(em5Var));
            if (f != null) {
                arrayList.add(f);
            }
        }
        return arrayList;
    }

    public static String l(em5 em5Var) {
        int F = em5Var.F();
        int c = em5Var.c();
        em5Var.N(F);
        return new String(em5Var.a, c, F);
    }

    public static int m(em5 em5Var) {
        return em5Var.z();
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean b(em5 em5Var) {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean c(em5 em5Var, long j) {
        if (m(em5Var) != 2 || !"onMetaData".equals(l(em5Var)) || m(em5Var) != 8) {
            return false;
        }
        HashMap i = i(em5Var);
        if (i.containsKey(IntentUtil.DURATION)) {
            double doubleValue = ((Double) i.get(IntentUtil.DURATION)).doubleValue();
            if (doubleValue > 0.0d) {
                this.b = (long) (doubleValue * 1000000.0d);
            }
        }
        return false;
    }

    public long d() {
        return this.b;
    }
}
