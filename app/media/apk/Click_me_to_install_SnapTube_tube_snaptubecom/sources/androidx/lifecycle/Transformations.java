package androidx.lifecycle;

import androidx.lifecycle.Transformations;
import o.cr3;
import o.dd8;
import o.mv2;
import o.rd5;
import o.uv2;
import o.vu2;
import o.xp4;
/* loaded from: classes.dex */
public abstract class Transformations {

    /* loaded from: classes.dex */
    public static final class a implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public a(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public static final LiveData a(LiveData liveData, final vu2 vu2Var) {
        cr3.f(liveData, "<this>");
        cr3.f(vu2Var, "transform");
        final xp4 xp4Var = new xp4();
        xp4Var.q(liveData, new a(new vu2() { // from class: androidx.lifecycle.Transformations$map$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m9invoke(obj);
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m9invoke(Object obj) {
                xp4.this.p(vu2Var.invoke(obj));
            }
        }));
        return xp4Var;
    }

    public static final LiveData b(LiveData liveData, final vu2 vu2Var) {
        cr3.f(liveData, "<this>");
        cr3.f(vu2Var, "transform");
        final xp4 xp4Var = new xp4();
        xp4Var.q(liveData, new rd5() { // from class: androidx.lifecycle.Transformations$switchMap$1
            public LiveData a;

            @Override // o.rd5
            public void onChanged(Object obj) {
                LiveData liveData2 = (LiveData) vu2.this.invoke(obj);
                LiveData liveData3 = this.a;
                if (liveData3 == liveData2) {
                    return;
                }
                if (liveData3 != null) {
                    xp4 xp4Var2 = xp4Var;
                    cr3.c(liveData3);
                    xp4Var2.r(liveData3);
                }
                this.a = liveData2;
                if (liveData2 != null) {
                    xp4 xp4Var3 = xp4Var;
                    cr3.c(liveData2);
                    final xp4 xp4Var4 = xp4Var;
                    xp4Var3.q(liveData2, new Transformations.a(new vu2() { // from class: androidx.lifecycle.Transformations$switchMap$1$onChanged$1
                        {
                            super(1);
                        }

                        @Override // o.vu2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m10invoke(obj2);
                            return dd8.a;
                        }

                        /* renamed from: invoke  reason: collision with other method in class */
                        public final void m10invoke(Object obj2) {
                            xp4.this.p(obj2);
                        }
                    }));
                }
            }
        });
        return xp4Var;
    }
}
