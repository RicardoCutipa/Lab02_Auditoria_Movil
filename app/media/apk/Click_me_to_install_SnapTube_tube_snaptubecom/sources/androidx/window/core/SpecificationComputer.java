package androidx.window.core;

import com.snaptube.extractor.pluginlib.models.Format;
import kotlin.Metadata;
import o.cr3;
import o.mb4;
import o.nf1;
import o.ph;
import o.vj8;
import o.vu2;
import o.wd0;
/* loaded from: classes.dex */
public abstract class SpecificationComputer {
    public static final a a = new a(null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/window/core/SpecificationComputer$VerificationMode;", "", "(Ljava/lang/String;I)V", "STRICT", "LOG", "QUIET", "window_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes.dex */
    public enum VerificationMode {
        STRICT,
        LOG,
        QUIET
    }

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ SpecificationComputer b(a aVar, Object obj, String str, VerificationMode verificationMode, mb4 mb4Var, int i, Object obj2) {
            if ((i & 2) != 0) {
                verificationMode = wd0.a.a();
            }
            if ((i & 4) != 0) {
                mb4Var = ph.a;
            }
            return aVar.a(obj, str, verificationMode, mb4Var);
        }

        public final SpecificationComputer a(Object obj, String str, VerificationMode verificationMode, mb4 mb4Var) {
            cr3.f(obj, "<this>");
            cr3.f(str, Format.Fields.TAG);
            cr3.f(verificationMode, "verificationMode");
            cr3.f(mb4Var, "logger");
            return new vj8(obj, str, verificationMode, mb4Var);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public abstract Object a();

    public final String b(Object obj, String str) {
        cr3.f(obj, "value");
        cr3.f(str, "message");
        return str + " value: " + obj;
    }

    public abstract SpecificationComputer c(String str, vu2 vu2Var);
}
