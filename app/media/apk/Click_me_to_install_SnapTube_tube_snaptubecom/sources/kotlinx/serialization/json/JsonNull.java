package kotlinx.serialization.json;

import kotlin.LazyThreadSafetyMode;
import o.i14;
import o.mv3;
import o.tu2;
import o.ux3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class JsonNull extends c {
    public static final JsonNull c = new JsonNull();
    public static final String d = "null";
    public static final /* synthetic */ i14 e = kotlin.b.a(LazyThreadSafetyMode.PUBLICATION, new tu2() { // from class: kotlinx.serialization.json.JsonNull$$cachedSerializer$delegate$1
        @Override // o.tu2
        @NotNull
        public final ux3 invoke() {
            return mv3.a;
        }
    });

    public JsonNull() {
        super(null);
    }

    @Override // kotlinx.serialization.json.c
    public String a() {
        return d;
    }
}
