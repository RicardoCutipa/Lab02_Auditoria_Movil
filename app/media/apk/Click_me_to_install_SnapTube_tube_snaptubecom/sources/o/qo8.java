package o;

import com.snaptube.util.ProductionEnv;
import java.util.HashMap;
import java.util.HashSet;
import java.util.regex.Pattern;
/* loaded from: classes3.dex */
public final class qo8 {
    public static final a c = new a(null);
    public static volatile qo8 d;
    public static boolean e;
    public final HashSet a = new HashSet();
    public final HashMap b = new HashMap();

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final qo8 a() {
            qo8 qo8Var = qo8.d;
            if (qo8Var == null) {
                synchronized (this) {
                    qo8Var = qo8.d;
                    if (qo8Var == null) {
                        qo8Var = new qo8();
                        qo8.d = qo8Var;
                    }
                }
            }
            return qo8Var;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static /* synthetic */ void f(qo8 qo8Var, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        qo8Var.e(str, str2, z);
    }

    public final int c(String str) {
        return t77.b(str, 0);
    }

    public final boolean d(String str, int i, String str2, String str3) {
        if (str == null || str.length() == 0 || str3 == null || str3.length() == 0) {
            return false;
        }
        HashSet hashSet = (HashSet) this.b.get(str);
        if (hashSet != null && hashSet.contains(str3)) {
            return false;
        }
        if (e) {
            ProductionEnv.debugLog("VideoPlayCounter", "skip guide " + str3 + " and " + str);
            return false;
        }
        int c2 = c(str);
        ProductionEnv.debugLog("VideoPlayCounter", " played Count = " + c2 + " and maxCount " + i);
        try {
            if (Pattern.compile(str2).matcher(String.valueOf(c2)).matches()) {
                return true;
            }
        } catch (Exception unused) {
        }
        if (c2 <= i) {
            return false;
        }
        return true;
    }

    public final void e(String str, String str2, boolean z) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            if (z) {
                t77.g(str2);
                return;
            }
            HashSet hashSet = (HashSet) this.b.get(str2);
            if (hashSet == null) {
                hashSet = new HashSet();
                this.b.put(str2, hashSet);
            }
            int size = hashSet.size();
            hashSet.add(str);
            if (size != hashSet.size()) {
                t77.g(str2);
            }
        }
    }
}
