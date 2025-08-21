package g0;

import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: WorkProgressDao_Impl.java */
/* loaded from: classes.dex */
public final class n implements m {

    /* renamed from: a  reason: collision with root package name */
    public final p.h f1447a;

    /* renamed from: b  reason: collision with root package name */
    public final a f1448b;

    /* renamed from: c  reason: collision with root package name */
    public final b f1449c;

    /* compiled from: WorkProgressDao_Impl.java */
    /* loaded from: classes.dex */
    public class a extends p.m {
        public a(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* compiled from: WorkProgressDao_Impl.java */
    /* loaded from: classes.dex */
    public class b extends p.m {
        public b(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "DELETE FROM WorkProgress";
        }
    }

    public n(p.h hVar) {
        this.f1447a = hVar;
        new AtomicBoolean(false);
        this.f1448b = new a(hVar);
        this.f1449c = new b(hVar);
    }

    public final void a(String str) {
        this.f1447a.b();
        t.e a6 = this.f1448b.a();
        if (str == null) {
            a6.F(1);
        } else {
            a6.G(1, str);
        }
        this.f1447a.c();
        try {
            a6.H();
            this.f1447a.h();
        } finally {
            this.f1447a.f();
            this.f1448b.c(a6);
        }
    }

    public final void b() {
        this.f1447a.b();
        t.e a6 = this.f1449c.a();
        this.f1447a.c();
        try {
            a6.H();
            this.f1447a.h();
        } finally {
            this.f1447a.f();
            this.f1449c.c(a6);
        }
    }
}
