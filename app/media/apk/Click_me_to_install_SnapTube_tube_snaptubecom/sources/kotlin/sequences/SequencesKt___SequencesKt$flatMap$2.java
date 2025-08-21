package kotlin.sequences;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import o.cr3;
import o.d37;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class SequencesKt___SequencesKt$flatMap$2 extends FunctionReferenceImpl implements vu2 {
    public static final SequencesKt___SequencesKt$flatMap$2 INSTANCE = new SequencesKt___SequencesKt$flatMap$2();

    public SequencesKt___SequencesKt$flatMap$2() {
        super(1, d37.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
    }

    @Override // o.vu2
    @NotNull
    public final Iterator<Object> invoke(@NotNull d37 d37Var) {
        cr3.f(d37Var, "p0");
        return d37Var.iterator();
    }
}
