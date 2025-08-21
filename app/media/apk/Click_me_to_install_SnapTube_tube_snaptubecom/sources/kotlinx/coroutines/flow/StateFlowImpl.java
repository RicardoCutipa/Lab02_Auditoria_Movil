package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import o.cr3;
import o.dd8;
import o.en7;
import o.fn7;
import o.hz4;
import o.io2;
import o.jc5;
import o.l1;
import o.n1;
import o.nh0;
import o.vt7;
import o.zv2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class StateFlowImpl extends l1 implements hz4, nh0, zv2 {
    @NotNull
    private volatile /* synthetic */ Object _state;
    public int e;

    public StateFlowImpl(Object obj) {
        this._state = obj;
    }

    @Override // o.zv2
    public io2 a(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return en7.d(this, coroutineContext, i, bufferOverflow);
    }

    @Override // o.gz4
    public boolean b(Object obj) {
        setValue(obj);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b8, code lost:
        if (o.cr3.a(r11, r12) == false) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00af, B:40:0x00b4, B:50:0x00d5, B:52:0x00db, B:42:0x00ba, B:46:0x00c1, B:21:0x0060, B:24:0x0073, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00af, B:40:0x00b4, B:50:0x00d5, B:52:0x00db, B:42:0x00ba, B:46:0x00c1, B:21:0x0060, B:24:0x0073, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00db A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00af, B:40:0x00b4, B:50:0x00d5, B:52:0x00db, B:42:0x00ba, B:46:0x00c1, B:21:0x0060, B:24:0x0073, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [o.n1] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [o.l1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00d9 -> B:36:0x00ab). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00eb -> B:36:0x00ab). Please submit an issue!!! */
    @Override // o.g87, o.io2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object collect(o.jo2 r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StateFlowImpl.collect(o.jo2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // o.hz4
    public boolean d(Object obj, Object obj2) {
        if (obj == null) {
            obj = jc5.a;
        }
        if (obj2 == null) {
            obj2 = jc5.a;
        }
        return p(obj, obj2);
    }

    @Override // o.gz4, o.jo2
    public Object emit(Object obj, Continuation continuation) {
        setValue(obj);
        return dd8.a;
    }

    @Override // o.gz4
    public void f() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // o.hz4, o.dn7
    public Object getValue() {
        vt7 vt7Var = jc5.a;
        Object obj = this._state;
        if (obj == vt7Var) {
            return null;
        }
        return obj;
    }

    @Override // o.l1
    /* renamed from: n */
    public fn7 i() {
        return new fn7();
    }

    @Override // o.l1
    /* renamed from: o */
    public fn7[] j(int i) {
        return new fn7[i];
    }

    public final boolean p(Object obj, Object obj2) {
        int i;
        n1[] m;
        m();
        synchronized (this) {
            Object obj3 = this._state;
            if (obj != null && !cr3.a(obj3, obj)) {
                return false;
            }
            if (cr3.a(obj3, obj2)) {
                return true;
            }
            this._state = obj2;
            int i2 = this.e;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.e = i3;
                n1[] m2 = m();
                dd8 dd8Var = dd8.a;
                while (true) {
                    fn7[] fn7VarArr = (fn7[]) m2;
                    if (fn7VarArr != null) {
                        for (fn7 fn7Var : fn7VarArr) {
                            if (fn7Var != null) {
                                fn7Var.f();
                            }
                        }
                    }
                    synchronized (this) {
                        i = this.e;
                        if (i == i3) {
                            this.e = i3 + 1;
                            return true;
                        }
                        m = m();
                        dd8 dd8Var2 = dd8.a;
                    }
                    m2 = m;
                    i3 = i;
                }
            } else {
                this.e = i2 + 2;
                return true;
            }
        }
    }

    @Override // o.hz4
    public void setValue(Object obj) {
        if (obj == null) {
            obj = jc5.a;
        }
        p(null, obj);
    }
}
