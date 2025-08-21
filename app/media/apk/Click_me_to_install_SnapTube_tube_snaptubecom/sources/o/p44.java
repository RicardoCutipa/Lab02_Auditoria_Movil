package o;

import androidx.lifecycle.LiveData;
/* loaded from: classes3.dex */
public abstract class p44 {

    /* loaded from: classes3.dex */
    public static final class a implements rd5 {
        public final /* synthetic */ rd5 a;
        public final /* synthetic */ LiveData b;

        public a(rd5 rd5Var, LiveData liveData) {
            this.a = rd5Var;
            this.b = liveData;
        }

        @Override // o.rd5
        public void onChanged(Object obj) {
            this.a.onChanged(obj);
            this.b.n(this);
        }
    }

    /* loaded from: classes3.dex */
    public static final class b implements rd5 {
        public final /* synthetic */ rd5 a;
        public final /* synthetic */ LiveData b;

        public b(rd5 rd5Var, LiveData liveData) {
            this.a = rd5Var;
            this.b = liveData;
        }

        @Override // o.rd5
        public void onChanged(Object obj) {
            if (obj != null) {
                rd5 rd5Var = this.a;
                LiveData liveData = this.b;
                rd5Var.onChanged(obj);
                liveData.n(this);
            }
        }
    }

    public static final LiveData b(LiveData liveData, j24 j24Var, rd5 rd5Var) {
        cr3.f(liveData, "<this>");
        cr3.f(j24Var, "lifecycleOwner");
        cr3.f(rd5Var, "observer");
        liveData.i(j24Var, new a(rd5Var, liveData));
        return liveData;
    }

    public static final void c(LiveData liveData, j24 j24Var, rd5 rd5Var) {
        cr3.f(liveData, "<this>");
        cr3.f(j24Var, "lifecycleOwner");
        cr3.f(rd5Var, "observer");
        liveData.i(j24Var, new b(rd5Var, liveData));
    }

    public static final void d(final LiveData liveData, final rd5 rd5Var) {
        cr3.f(liveData, "<this>");
        cr3.f(rd5Var, "observer");
        q18.c(new Runnable() { // from class: o.o44
            @Override // java.lang.Runnable
            public final void run() {
                p44.e(LiveData.this, rd5Var);
            }
        });
    }

    public static final void e(LiveData liveData, rd5 rd5Var) {
        cr3.f(liveData, "$this_safeObserveForever");
        cr3.f(rd5Var, "$observer");
        liveData.j(rd5Var);
    }
}
