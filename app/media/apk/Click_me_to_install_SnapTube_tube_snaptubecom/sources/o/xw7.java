package o;
/* loaded from: classes4.dex */
public abstract class xw7 {

    /* loaded from: classes4.dex */
    public class a implements pu2 {
        public final /* synthetic */ Object a;

        public a(Object obj) {
            this.a = obj;
        }

        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(Object obj) {
            return Boolean.valueOf(obj.equals(this.a));
        }
    }

    /* loaded from: classes4.dex */
    public class b implements qu2 {
        @Override // o.qu2
        /* renamed from: b */
        public Boolean a(Object obj, Object obj2) {
            return Boolean.valueOf(obj2.equals(obj));
        }
    }

    public static rx.c a(rx.c cVar, pu2 pu2Var) {
        return rx.c.f(cVar.A0(1).S(pu2Var), cVar.q0(1), new b()).e0(wv2.a).B0(wv2.b);
    }

    public static rx.c b(rx.c cVar, Object obj) {
        return cVar.B0(new a(obj));
    }
}
