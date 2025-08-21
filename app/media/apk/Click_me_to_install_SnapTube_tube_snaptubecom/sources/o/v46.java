package o;

import java.util.concurrent.ExecutionException;
/* loaded from: classes4.dex */
public class v46 implements u46 {
    public final u46 a;
    public final u46 b;

    public v46(u46 u46Var, u46 u46Var2) {
        this.a = u46Var;
        this.b = u46Var2;
    }

    public static v46 a(u46 u46Var, u46 u46Var2) {
        return new v46(u46Var, u46Var2);
    }

    @Override // o.u46
    public Object process(Object obj) {
        try {
            return this.b.process(this.a.process(obj));
        } catch (Exception e) {
            throw new ExecutionException(e);
        }
    }
}
