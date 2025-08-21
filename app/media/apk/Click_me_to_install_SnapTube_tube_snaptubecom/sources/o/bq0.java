package o;

import com.mbridge.msdk.MBridgeConstans;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public class bq0 {
    public static bq0 e;
    public List a = new ArrayList();
    public BigDecimal c = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
    public boolean d = true;
    public Map b = new HashMap();

    /* loaded from: classes2.dex */
    public interface a {
        void a(boolean z, j50 j50Var);

        void b(boolean z);
    }

    public static bq0 f() {
        if (e == null) {
            e = new bq0();
        }
        return e;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050 A[LOOP:1: B:19:0x004a->B:21:0x0050, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.util.List r6, boolean r7) {
        /*
            r5 = this;
            r0 = 0
            r1 = 0
        L2:
            int r2 = r6.size()
            if (r0 >= r2) goto L5e
            java.lang.Object r2 = r6.get(r0)
            o.j50 r2 = (o.j50) r2
            if (r2 != 0) goto L11
            return
        L11:
            if (r7 == 0) goto L20
            java.util.Map r3 = r5.b
            java.lang.String r4 = r2.z()
            java.lang.Object r3 = r3.put(r4, r2)
            if (r3 != 0) goto L5b
            goto L2c
        L20:
            java.util.Map r3 = r5.b
            java.lang.String r4 = r2.z()
            java.lang.Object r3 = r3.remove(r4)
            if (r3 == 0) goto L5b
        L2c:
            java.math.BigDecimal r1 = new java.math.BigDecimal
            long r3 = r2.e()
            r1.<init>(r3)
            java.math.BigDecimal r3 = r5.c
            if (r7 == 0) goto L3e
            java.math.BigDecimal r1 = r3.add(r1)
            goto L42
        L3e:
            java.math.BigDecimal r1 = r3.subtract(r1)
        L42:
            r5.c = r1
            java.util.List r1 = r5.a
            java.util.Iterator r1 = r1.iterator()
        L4a:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L5a
            java.lang.Object r3 = r1.next()
            o.bq0$a r3 = (o.bq0.a) r3
            r3.a(r7, r2)
            goto L4a
        L5a:
            r1 = 1
        L5b:
            int r0 = r0 + 1
            goto L2
        L5e:
            java.util.List r6 = r5.a
            java.util.Iterator r6 = r6.iterator()
        L64:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L74
            java.lang.Object r7 = r6.next()
            o.bq0$a r7 = (o.bq0.a) r7
            r7.b(r1)
            goto L64
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.bq0.a(java.util.List, boolean):void");
    }

    public void b(List list) {
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                c((j50) it2.next(), true);
            }
        }
    }

    public void c(j50 j50Var, boolean z) {
        a(Collections.singletonList(j50Var), z);
    }

    public void d(a aVar) {
        if (!this.a.contains(aVar)) {
            this.a.add(aVar);
        }
    }

    public void e(boolean z) {
        this.c = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        if (z) {
            this.b.clear();
            this.a.clear();
        } else if (this.a.size() == 0) {
            this.b.clear();
        }
    }

    public List g() {
        return new ArrayList(this.b.values());
    }

    public BigDecimal h() {
        return this.c;
    }

    public boolean i() {
        return this.d;
    }

    public void j(List list) {
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                k((j50) it2.next());
            }
        }
    }

    public void k(j50 j50Var) {
        c(j50Var, false);
    }

    public void l(a aVar) {
        this.a.remove(aVar);
    }

    public void m(boolean z) {
        this.d = z;
    }
}
