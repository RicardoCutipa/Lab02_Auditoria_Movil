package com.tencent.matrix.lifecycle.supervisor;

import android.os.DeadObjectException;
import com.tencent.matrix.lifecycle.supervisor.ProcessSubordinate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import o.af3;
import o.cr3;
import o.dd8;
import o.hj4;
import o.i14;
import o.qg3;
import o.tu2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ProcessSubordinate {
    public static final ProcessSubordinate f = new ProcessSubordinate();
    public static final i14 a = b.b(new tu2() { // from class: com.tencent.matrix.lifecycle.supervisor.ProcessSubordinate$TAG$2
        @Override // o.tu2
        @NotNull
        public final String invoke() {
            return ProcessSupervisor.j.f() + ".Subordinate";
        }
    });
    public static final i14 b = b.b(new tu2() { // from class: com.tencent.matrix.lifecycle.supervisor.ProcessSubordinate$manager$2
        @Override // o.tu2
        @NotNull
        public final ProcessSubordinate.Manager invoke() {
            if (ProcessSupervisor.j.g()) {
                return new ProcessSubordinate.Manager();
            }
            throw new IllegalAccessException("NOT allow for subordinate processes");
        }
    });
    public static final ArrayList c = new ArrayList();
    public static final ArrayList d = new ArrayList();
    public static final af3 e = new a();

    /* loaded from: classes4.dex */
    public static final class Manager {
        public final i14 a = b.a(LazyThreadSafetyMode.SYNCHRONIZED, new tu2() { // from class: com.tencent.matrix.lifecycle.supervisor.ProcessSubordinate$Manager$subordinateProxies$2
            @Override // o.tu2
            @NotNull
            public final ConcurrentHashMap<ProcessToken, qg3> invoke() {
                return new ConcurrentHashMap<>();
            }
        });

        public final qg3 a(ProcessToken processToken, qg3 qg3Var) {
            cr3.f(processToken, "process");
            cr3.f(qg3Var, "subordinate");
            return (qg3) e().put(processToken, qg3Var);
        }

        public final void b(final String str, final String str2, final int i, final boolean z) {
            d(e(), new vu2() { // from class: com.tencent.matrix.lifecycle.supervisor.ProcessSubordinate$Manager$dispatchDeath$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Map.Entry) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull Map.Entry<ProcessToken, ? extends qg3> entry) {
                    cr3.f(entry, "it");
                    entry.getValue().U(str, str2, i, z);
                }
            });
        }

        public final void c(ProcessToken processToken, final String str, final String str2, final boolean z) {
            cr3.f(processToken, "supervisorToken");
            ConcurrentHashMap e = e();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : e.entrySet()) {
                if (!cr3.a((ProcessToken) entry.getKey(), processToken)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            d(linkedHashMap, new vu2() { // from class: com.tencent.matrix.lifecycle.supervisor.ProcessSubordinate$Manager$dispatchState$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Map.Entry) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull Map.Entry<ProcessToken, ? extends qg3> entry2) {
                    cr3.f(entry2, "it");
                    entry2.getValue().C(str, str2, z);
                }
            });
        }

        public final void d(Map map, vu2 vu2Var) {
            for (Map.Entry entry : map.entrySet()) {
                try {
                    vu2Var.invoke(entry);
                    dd8 dd8Var = dd8.a;
                } catch (Throwable th) {
                    ProcessSubordinate processSubordinate = ProcessSubordinate.f;
                    String d = processSubordinate.d();
                    hj4.d(d, th, ((ProcessToken) entry.getKey()).b() + ((ProcessToken) entry.getKey()).a(), new Object[0]);
                    if (th instanceof DeadObjectException) {
                        String d2 = processSubordinate.d();
                        hj4.b(d2, "remote process of proxy is dead, remove proxy: " + ((ProcessToken) entry.getKey()), new Object[0]);
                        e().remove(entry.getKey());
                    }
                }
            }
        }

        public final ConcurrentHashMap e() {
            return (ConcurrentHashMap) this.a.getValue();
        }

        public final qg3 f(ProcessToken processToken) {
            cr3.f(processToken, "process");
            return (qg3) e().remove(processToken);
        }
    }

    /* loaded from: classes4.dex */
    public static final class a implements af3 {
    }

    public final Manager b() {
        return (Manager) b.getValue();
    }

    public final af3 c() {
        return e;
    }

    public final String d() {
        return (String) a.getValue();
    }
}
