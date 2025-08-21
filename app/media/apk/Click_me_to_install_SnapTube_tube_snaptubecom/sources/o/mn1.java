package o;

import com.tencent.matrix.lifecycle.supervisor.ProcessSubordinate;
import com.tencent.matrix.lifecycle.supervisor.ProcessSupervisor;
import com.tencent.matrix.lifecycle.supervisor.ProcessToken;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import o.ag3;
/* loaded from: classes4.dex */
public abstract class mn1 extends gy4 implements ag3 {
    public final pg3 f;
    public final String g;
    public static final a i = new a(null);
    public static final ConcurrentHashMap h = new ConcurrentHashMap();

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: o.mn1$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0542a implements ng3, ag3 {
            public final /* synthetic */ Map.Entry a;
            public final /* synthetic */ jv2 b;

            public C0542a(Map.Entry entry, jv2 jv2Var) {
                this.a = entry;
                this.b = jv2Var;
            }

            @Override // o.ag3
            public boolean c() {
                return ag3.a.a(this);
            }

            @Override // o.ng3
            public void d() {
                this.b.invoke(this.a.getKey(), Boolean.FALSE);
            }

            @Override // o.ng3
            public void e() {
                this.b.invoke(this.a.getKey(), Boolean.TRUE);
            }
        }

        public a() {
        }

        public final void a(String str, com.tencent.matrix.lifecycle.a aVar) {
            cr3.f(str, "name");
            cr3.f(aVar, "source");
            mn1 mn1Var = (mn1) mn1.h.get(str);
            if (mn1Var != null) {
                mn1Var.r(aVar);
            }
        }

        public final void b(jv2 jv2Var) {
            cr3.f(jv2Var, "observer");
            for (Map.Entry entry : mn1.h.entrySet()) {
                ((mn1) entry.getValue()).a(new C0542a(entry, jv2Var));
            }
        }

        public final void c(String str, com.tencent.matrix.lifecycle.a aVar) {
            cr3.f(str, "name");
            cr3.f(aVar, "source");
            mn1 mn1Var = (mn1) mn1.h.get(str);
            if (mn1Var != null) {
                mn1Var.y(aVar);
            }
        }

        public final void d(ProcessToken processToken, String str) {
            cr3.f(processToken, "supervisorToken");
            cr3.f(str, "scene");
            if (ProcessSupervisor.j.g()) {
                for (Map.Entry entry : mn1.h.entrySet()) {
                    boolean f = ((mn1) entry.getValue()).f();
                    String f2 = ProcessSupervisor.j.f();
                    hj4.c(f2, "syncStates: " + ((String) entry.getKey()) + ' ' + f, new Object[0]);
                    ProcessSubordinate.f.b().c(processToken, str, (String) entry.getKey(), f);
                }
                return;
            }
            throw new IllegalStateException("call forbidden");
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn1(vu2 vu2Var, pg3 pg3Var, String str) {
        super(vu2Var, new pg3[0]);
        cr3.f(vu2Var, "reduceOperator");
        cr3.f(pg3Var, "attachedSource");
        cr3.f(str, "name");
        this.f = pg3Var;
        this.g = str;
        h.put(str, this);
    }

    @Override // o.ag3
    public boolean c() {
        return ag3.a.a(this);
    }

    public String toString() {
        return "DispatcherStateOwner_" + this.g;
    }
}
