package o;

import java.util.Arrays;
/* loaded from: classes4.dex */
public abstract class yk3 extends gy4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(vu2 vu2Var, pg3... pg3VarArr) {
        super(vu2Var, (pg3[]) Arrays.copyOf(pg3VarArr, pg3VarArr.length));
        cr3.f(vu2Var, "reduceOperator");
        cr3.f(pg3VarArr, "args");
    }
}
