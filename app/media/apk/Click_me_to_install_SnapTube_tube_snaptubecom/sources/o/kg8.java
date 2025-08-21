package o;

import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import o.wu;
/* loaded from: classes4.dex */
public class kg8 {
    public final je4 b = new je4(15);
    public final Executor a = new cg0(5, 1000, "url size detector");

    /* loaded from: classes4.dex */
    public static class b extends wu {
        public final List d;
        public final Map e;

        public b(List list, Map map, wu.c cVar) {
            super(cVar);
            this.d = list;
            this.e = map;
        }
    }

    /* loaded from: classes4.dex */
    public class c implements Runnable {
        public final b a;

        @Override // java.lang.Runnable
        public void run() {
            long j;
            for (String str : this.a.d) {
                if (this.a.e()) {
                    return;
                }
                synchronized (kg8.this.b) {
                    try {
                        Long l = (Long) kg8.this.b.get(str);
                        if (l != null) {
                            j = l.longValue();
                        } else {
                            j = 0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (j <= 0) {
                    try {
                        j = new jg8(str, this.a.e, null).f();
                        synchronized (kg8.this.b) {
                            kg8.this.b.put(str, Long.valueOf(j));
                        }
                        if (this.a.e()) {
                            return;
                        }
                    } catch (Exception unused) {
                    }
                }
                this.a.g(new ql5(str, Long.valueOf(j)));
            }
            this.a.f();
        }

        public c(b bVar) {
            this.a = bVar;
        }
    }

    public void b(wu wuVar) {
        this.a.execute(new c((b) wuVar));
    }
}
