package com.tencent.matrix.lifecycle.supervisor;

import android.app.Application;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import com.tencent.matrix.lifecycle.ReduceOperators;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner;
import kotlin.text.StringsKt__StringsKt;
import o.ab3;
import o.af3;
import o.ag3;
import o.cr3;
import o.d46;
import o.gy4;
import o.hj4;
import o.i14;
import o.ij4;
import o.mn1;
import o.ng3;
import o.pg3;
import o.tu2;
import o.vu2;
import o.ws7;
import o.z83;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ProcessSupervisor implements af3 {
    public static final i14 b;
    public static volatile Application c;
    public static ws7 d;
    public static final i14 e;
    public static final ab3 f;
    public static final z83 g;
    public static final z83 h;
    public static final z83 i;
    public static final ProcessSupervisor j;
    public final /* synthetic */ af3 a = ProcessSubordinate.f.c();

    /* loaded from: classes4.dex */
    public static final class a implements z83, pg3 {
        public final gy4 a;

        /* renamed from: com.tencent.matrix.lifecycle.supervisor.ProcessSupervisor$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0473a extends gy4 implements ag3 {
            public final /* synthetic */ ProcessSupervisor f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0473a(ProcessSupervisor processSupervisor, vu2 vu2Var, pg3[] pg3VarArr) {
                super(vu2Var, pg3VarArr);
                this.f = processSupervisor;
            }

            @Override // o.ag3
            public boolean c() {
                return ag3.a.a(this);
            }
        }

        public a() {
            this(null, 1, null);
        }

        @Override // o.mg3
        public void a(ng3 ng3Var) {
            cr3.f(ng3Var, "observer");
            this.a.a(ng3Var);
        }

        @Override // o.og3
        public boolean f() {
            return this.a.f();
        }

        public a(gy4 gy4Var) {
            cr3.f(gy4Var, "delegate");
            this.a = gy4Var;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* synthetic */ a(o.gy4 r6, int r7, o.nf1 r8) {
            /*
                r5 = this;
                r8 = 1
                r7 = r7 & r8
                if (r7 == 0) goto L2d
                com.tencent.matrix.lifecycle.supervisor.ProcessSupervisor$a$a r6 = new com.tencent.matrix.lifecycle.supervisor.ProcessSupervisor$a$a
                com.tencent.matrix.lifecycle.supervisor.ProcessSupervisor r7 = com.tencent.matrix.lifecycle.supervisor.ProcessSupervisor.j
                com.tencent.matrix.lifecycle.ReduceOperators$a r0 = com.tencent.matrix.lifecycle.ReduceOperators.d
                o.vu2 r0 = r0.a()
                o.z83 r1 = r7.d()
                o.pg3 r1 = com.tencent.matrix.lifecycle.b.d(r1, r8)
                o.z83 r2 = r7.c()
                o.pg3 r2 = com.tencent.matrix.lifecycle.b.c(r2)
                o.pg3 r2 = com.tencent.matrix.lifecycle.b.d(r2, r8)
                r3 = 2
                o.pg3[] r3 = new o.pg3[r3]
                r4 = 0
                r3[r4] = r1
                r3[r8] = r2
                r6.<init>(r7, r0, r3)
            L2d:
                r5.<init>(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.matrix.lifecycle.supervisor.ProcessSupervisor.a.<init>(o.gy4, int, o.nf1):void");
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends mn1 implements z83 {
        public b(vu2 vu2Var, pg3 pg3Var, String str) {
            super(vu2Var, pg3Var, str);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends mn1 implements z83 {
        public c(vu2 vu2Var, pg3 pg3Var, String str) {
            super(vu2Var, pg3Var, str);
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends mn1 implements ab3 {
        public d(vu2 vu2Var, pg3 pg3Var, String str) {
            super(vu2Var, pg3Var, str);
        }
    }

    static {
        ProcessSupervisor processSupervisor = new ProcessSupervisor();
        j = processSupervisor;
        b = kotlin.b.b(new tu2() { // from class: com.tencent.matrix.lifecycle.supervisor.ProcessSupervisor$tag$2
            @Override // o.tu2
            @NotNull
            public final String invoke() {
                String h2;
                StringBuilder sb = new StringBuilder();
                sb.append("Matrix.ProcessSupervisor_");
                h2 = ProcessSupervisor.j.h();
                sb.append(h2);
                return sb.toString();
            }
        });
        e = kotlin.b.b(new tu2() { // from class: com.tencent.matrix.lifecycle.supervisor.ProcessSupervisor$isSupervisor$2
            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                return Boolean.valueOf(m219invoke());
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final boolean m219invoke() {
                Application application;
                ServiceInfo serviceInfo;
                Application application2;
                Application application3;
                Application application4;
                ProcessSupervisor processSupervisor2 = ProcessSupervisor.j;
                application = ProcessSupervisor.c;
                if (application != null) {
                    try {
                        application3 = ProcessSupervisor.c;
                        cr3.c(application3);
                        PackageManager packageManager = application3.getPackageManager();
                        application4 = ProcessSupervisor.c;
                        cr3.c(application4);
                        ServiceInfo[] serviceInfoArr = packageManager.getPackageInfo(application4.getPackageName(), 4).services;
                        cr3.e(serviceInfoArr, "application!!.packageMan…ES\n            ).services");
                        int length = serviceInfoArr.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            serviceInfo = serviceInfoArr[i2];
                            if (cr3.a(serviceInfo.name, SupervisorService.class.getName())) {
                                break;
                            }
                        }
                    } catch (Throwable th) {
                        hj4.d("Matrix.ProcessSupervisor", th, "", new Object[0]);
                    }
                    serviceInfo = null;
                    ProcessSupervisor processSupervisor3 = ProcessSupervisor.j;
                    application2 = ProcessSupervisor.c;
                    cr3.c(application2);
                    return cr3.a(ij4.b(application2), serviceInfo != null ? serviceInfo.processName : null) || SupervisorService.i.c();
                }
                throw new IllegalStateException("Supervisor NOT initialized yet or Supervisor is disabled!!!");
            }
        });
        ReduceOperators.a aVar = ReduceOperators.d;
        f = new d(aVar.b(), ProcessUILifecycleOwner.y.l(), "StartedStateOwner");
        g = new c(aVar.a(), ProcessExplicitBackgroundOwner.f, "ExplicitBackgroundOwner");
        h = new b(aVar.a(), d46.e, "DeepBackgroundOwner");
        i = new a(null, 1, null);
    }

    public final z83 c() {
        return h;
    }

    public final z83 d() {
        return g;
    }

    public final ws7 e() {
        return d;
    }

    public final String f() {
        return (String) b.getValue();
    }

    public final boolean g() {
        return ((Boolean) e.getValue()).booleanValue();
    }

    public final String h() {
        if (ij4.e(c)) {
            return "Main";
        }
        String b2 = ij4.b(c);
        cr3.e(b2, "MatrixUtil.getProcessName(application)");
        Object[] array = StringsKt__StringsKt.C0(b2, new String[]{":"}, false, 0, 6, null).toArray(new String[0]);
        if (array != null) {
            String[] strArr = (String[]) array;
            if (strArr.length > 1) {
                return strArr[1];
            }
            return "unknown";
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
