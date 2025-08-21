package o;

import com.snaptube.extractor.pluginlib.models.ExtractResult;
import java.util.List;
import o.ma2;
/* loaded from: classes4.dex */
public class qc6 implements ma2.a {
    public final int a;
    public final List b;
    public final xa2 c;

    public qc6(int i, List list, xa2 xa2Var) {
        this.a = i;
        this.b = list;
        this.c = xa2Var;
    }

    @Override // o.ma2.a
    public ExtractResult a(xa2 xa2Var) {
        if (this.a < this.b.size()) {
            return ((ma2) this.b.get(this.a)).a(new qc6(this.a + 1, this.b, this.c));
        }
        throw new AssertionError("extractor chain index out of bound");
    }

    @Override // o.ma2.a
    public xa2 request() {
        return this.c;
    }
}
