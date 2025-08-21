package o;
/* loaded from: classes4.dex */
public class km7 extends t50 {
    public c d;

    /* loaded from: classes4.dex */
    public interface b extends a {

        /* loaded from: classes4.dex */
        public static final class a {
            public static void a(b bVar) {
                a.C0536a.a(bVar);
            }

            public static void b(b bVar) {
                a.C0536a.b(bVar);
            }
        }

        km7 S();
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a();
    }

    public final c c() {
        return this.d;
    }

    @Override // o.t50, com.chad.library.adapter.base.viewholder.multiselect.MultiSelector
    public void clearSelections() {
        super.clearSelections();
        c cVar = this.d;
        if (cVar != null) {
            cVar.a();
        }
    }

    public final void d(c cVar) {
        this.d = cVar;
    }

    @Override // o.t50, com.chad.library.adapter.base.viewholder.multiselect.MultiSelector
    public void setSelected(int i, long j, boolean z) {
        super.setSelected(i, j, z);
        c cVar = this.d;
        if (cVar != null) {
            cVar.a();
        }
    }

    /* loaded from: classes4.dex */
    public interface a {
        void m1();

        void p();

        /* renamed from: o.km7$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0536a {
            public static void a(a aVar) {
            }

            public static void b(a aVar) {
            }
        }
    }
}
