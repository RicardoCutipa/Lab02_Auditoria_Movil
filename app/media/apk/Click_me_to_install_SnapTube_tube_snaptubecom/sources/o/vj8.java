package o;

import androidx.window.core.SpecificationComputer;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes.dex */
public final class vj8 extends SpecificationComputer {
    public final Object b;
    public final String c;
    public final SpecificationComputer.VerificationMode d;
    public final mb4 e;

    public vj8(Object obj, String str, SpecificationComputer.VerificationMode verificationMode, mb4 mb4Var) {
        cr3.f(obj, "value");
        cr3.f(str, Format.Fields.TAG);
        cr3.f(verificationMode, "verificationMode");
        cr3.f(mb4Var, "logger");
        this.b = obj;
        this.c = str;
        this.d = verificationMode;
        this.e = mb4Var;
    }

    @Override // androidx.window.core.SpecificationComputer
    public Object a() {
        return this.b;
    }

    @Override // androidx.window.core.SpecificationComputer
    public SpecificationComputer c(String str, vu2 vu2Var) {
        cr3.f(str, "message");
        cr3.f(vu2Var, "condition");
        if (((Boolean) vu2Var.invoke(this.b)).booleanValue()) {
            return this;
        }
        return new id2(this.b, this.c, str, this.e, this.d);
    }
}
