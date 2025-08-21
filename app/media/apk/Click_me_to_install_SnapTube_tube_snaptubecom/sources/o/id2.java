package o;

import androidx.window.core.SpecificationComputer;
import androidx.window.core.WindowStrictModeException;
import com.snaptube.extractor.pluginlib.models.Format;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes.dex */
public final class id2 extends SpecificationComputer {
    public final Object b;
    public final String c;
    public final String d;
    public final mb4 e;
    public final SpecificationComputer.VerificationMode f;
    public final WindowStrictModeException g;

    /* loaded from: classes.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SpecificationComputer.VerificationMode.values().length];
            iArr[SpecificationComputer.VerificationMode.STRICT.ordinal()] = 1;
            iArr[SpecificationComputer.VerificationMode.LOG.ordinal()] = 2;
            iArr[SpecificationComputer.VerificationMode.QUIET.ordinal()] = 3;
            a = iArr;
        }
    }

    public id2(Object obj, String str, String str2, mb4 mb4Var, SpecificationComputer.VerificationMode verificationMode) {
        cr3.f(obj, "value");
        cr3.f(str, Format.Fields.TAG);
        cr3.f(str2, "message");
        cr3.f(mb4Var, "logger");
        cr3.f(verificationMode, "verificationMode");
        this.b = obj;
        this.c = str;
        this.d = str2;
        this.e = mb4Var;
        this.f = verificationMode;
        WindowStrictModeException windowStrictModeException = new WindowStrictModeException(b(obj, str2));
        StackTraceElement[] stackTrace = windowStrictModeException.getStackTrace();
        cr3.e(stackTrace, "stackTrace");
        Object[] array = ArraysKt___ArraysKt.u(stackTrace, 2).toArray(new StackTraceElement[0]);
        if (array != null) {
            windowStrictModeException.setStackTrace((StackTraceElement[]) array);
            this.g = windowStrictModeException;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    @Override // androidx.window.core.SpecificationComputer
    public Object a() {
        int i = a.a[this.f.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return null;
            }
            this.e.a(this.c, b(this.b, this.d));
            return null;
        }
        throw this.g;
    }

    @Override // androidx.window.core.SpecificationComputer
    public SpecificationComputer c(String str, vu2 vu2Var) {
        cr3.f(str, "message");
        cr3.f(vu2Var, "condition");
        return this;
    }
}
