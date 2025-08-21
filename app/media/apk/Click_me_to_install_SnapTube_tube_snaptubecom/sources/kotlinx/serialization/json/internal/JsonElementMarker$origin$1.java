package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import o.cr3;
import o.j37;
import o.jv2;
import org.jetbrains.annotations.NotNull;
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class JsonElementMarker$origin$1 extends FunctionReferenceImpl implements jv2 {
    public JsonElementMarker$origin$1(Object obj) {
        super(2, obj, JsonElementMarker.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
    }

    @NotNull
    public final Boolean invoke(@NotNull j37 j37Var, int i) {
        boolean e;
        cr3.f(j37Var, "p0");
        e = ((JsonElementMarker) this.receiver).e(j37Var, i);
        return Boolean.valueOf(e);
    }

    @Override // o.jv2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((j37) obj, ((Number) obj2).intValue());
    }
}
