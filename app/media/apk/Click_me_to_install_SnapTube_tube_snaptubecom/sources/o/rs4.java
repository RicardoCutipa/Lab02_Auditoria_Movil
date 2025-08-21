package o;
/* loaded from: classes2.dex */
public class rs4 implements nm7 {
    public final int a;
    public final nm7[] b;
    public final ss4 c;

    public rs4(int i, nm7... nm7VarArr) {
        this.a = i;
        this.b = nm7VarArr;
        this.c = new ss4(i);
    }

    @Override // o.nm7
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        nm7[] nm7VarArr;
        if (stackTraceElementArr.length <= this.a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (nm7 nm7Var : this.b) {
            if (stackTraceElementArr2.length <= this.a) {
                break;
            }
            stackTraceElementArr2 = nm7Var.a(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > this.a) {
            return this.c.a(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }
}
