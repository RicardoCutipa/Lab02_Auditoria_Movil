package o;

import java.util.List;
/* loaded from: classes5.dex */
public interface q51 {
    public static final a a = a.a;
    public static final q51 b = new a.C0551a();

    /* loaded from: classes5.dex */
    public static final class a {
        public static final /* synthetic */ a a = new a();

        /* renamed from: o.q51$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0551a implements q51 {
            @Override // o.q51
            public List loadForRequest(m73 m73Var) {
                cr3.f(m73Var, "url");
                return vu0.j();
            }

            @Override // o.q51
            public void saveFromResponse(m73 m73Var, List list) {
                cr3.f(m73Var, "url");
                cr3.f(list, "cookies");
            }
        }
    }

    List loadForRequest(m73 m73Var);

    void saveFromResponse(m73 m73Var, List list);
}
