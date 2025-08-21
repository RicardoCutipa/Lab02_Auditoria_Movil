package o;

import java.util.List;
/* loaded from: classes3.dex */
public class r51 implements q51 {
    public com.snaptube.mixed_list.dagger.a c;

    public r51(com.snaptube.mixed_list.dagger.a aVar) {
        this.c = aVar;
    }

    @Override // o.q51
    public List loadForRequest(m73 m73Var) {
        return this.c.f(m73Var);
    }

    @Override // o.q51
    public void saveFromResponse(m73 m73Var, List list) {
        this.c.a(list);
    }
}
