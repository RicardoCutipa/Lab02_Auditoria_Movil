package kotlin.text;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import o.cr3;
import o.qi4;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.ES6Iterator;
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class Regex$findAll$2 extends FunctionReferenceImpl implements vu2 {
    public static final Regex$findAll$2 INSTANCE = new Regex$findAll$2();

    public Regex$findAll$2() {
        super(1, qi4.class, ES6Iterator.NEXT_METHOD, "next()Lkotlin/text/MatchResult;", 0);
    }

    @Override // o.vu2
    @Nullable
    public final qi4 invoke(@NotNull qi4 qi4Var) {
        cr3.f(qi4Var, "p0");
        return qi4Var.next();
    }
}
