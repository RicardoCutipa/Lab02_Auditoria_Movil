package f4;

import com.tencent.shadow.core.common.StatItem;
import java.util.concurrent.Callable;
/* compiled from: ObservableCollectSingle.java */
/* loaded from: classes.dex */
public final class d<T, U> extends a2.a {

    /* renamed from: a  reason: collision with root package name */
    public final v3.g<T> f1343a;

    /* renamed from: b  reason: collision with root package name */
    public final Callable<? extends U> f1344b;

    /* renamed from: c  reason: collision with root package name */
    public final c.b f1345c;

    /* compiled from: ObservableCollectSingle.java */
    /* loaded from: classes.dex */
    public static final class a<T, U> implements v3.h<T>, x3.b {

        /* renamed from: a  reason: collision with root package name */
        public final v3.j<? super U> f1346a;

        /* renamed from: b  reason: collision with root package name */
        public final c.b f1347b;

        /* renamed from: c  reason: collision with root package name */
        public final U f1348c;

        /* renamed from: d  reason: collision with root package name */
        public x3.b f1349d;
        public boolean e;

        public a(v3.j<? super U> jVar, U u5, c.b bVar) {
            this.f1346a = jVar;
            this.f1347b = bVar;
            this.f1348c = u5;
        }

        @Override // v3.h
        public final void a(Throwable th) {
            if (this.e) {
                m4.a.b(th);
                return;
            }
            this.e = true;
            this.f1346a.a(th);
        }

        @Override // v3.h
        public final void b() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.f1346a.d((U) this.f1348c);
        }

        @Override // v3.h
        public final void c(x3.b bVar) {
            if (a4.b.i(this.f1349d, bVar)) {
                this.f1349d = bVar;
                this.f1346a.c(this);
            }
        }

        @Override // v3.h
        public final void e(T t6) {
            if (this.e) {
                return;
            }
            try {
                c.b bVar = this.f1347b;
                U u5 = this.f1348c;
                bVar.getClass();
                StatItem.lambda$getLogData$1((StringBuilder) u5, (String) t6);
            } catch (Throwable th) {
                this.f1349d.g();
                a(th);
            }
        }

        @Override // x3.b
        public final void g() {
            this.f1349d.g();
        }
    }

    public d(l lVar, com.tencent.shadow.core.common.a aVar, c.b bVar) {
        this.f1343a = lVar;
        this.f1344b = aVar;
        this.f1345c = bVar;
    }

    @Override // a2.a
    public final void q(v3.j<? super U> jVar) {
        try {
            U call = this.f1344b.call();
            b4.b.b(call, "The initialSupplier returned a null value");
            this.f1343a.d(new a(jVar, call, this.f1345c));
        } catch (Throwable th) {
            jVar.c(a4.c.INSTANCE);
            jVar.a(th);
        }
    }
}
