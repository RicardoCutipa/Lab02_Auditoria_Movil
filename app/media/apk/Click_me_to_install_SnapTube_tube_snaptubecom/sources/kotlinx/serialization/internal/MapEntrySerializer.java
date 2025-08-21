package kotlinx.serialization.internal;

import java.util.Map;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import o.cr3;
import o.cr7;
import o.dd8;
import o.gp0;
import o.ix3;
import o.j37;
import o.ny3;
import o.ux3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class MapEntrySerializer extends ny3 {
    public final j37 c;

    /* loaded from: classes5.dex */
    public static final class a implements Map.Entry, ix3 {
        public final Object a;
        public final Object b;

        public a(Object obj, Object obj2) {
            this.a = obj;
            this.b = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                return cr3.a(getKey(), aVar.getKey()) && cr3.a(getValue(), aVar.getValue());
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return ((getKey() == null ? 0 : getKey().hashCode()) * 31) + (getValue() != null ? getValue().hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public String toString() {
            return "MapEntry(key=" + getKey() + ", value=" + getValue() + ')';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapEntrySerializer(final ux3 ux3Var, final ux3 ux3Var2) {
        super(ux3Var, ux3Var2, null);
        cr3.f(ux3Var, "keySerializer");
        cr3.f(ux3Var2, "valueSerializer");
        this.c = SerialDescriptorsKt.c("kotlin.collections.Map.Entry", cr7.c.a, new j37[0], new vu2() { // from class: kotlinx.serialization.internal.MapEntrySerializer$descriptor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((gp0) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull gp0 gp0Var) {
                cr3.f(gp0Var, "$this$buildSerialDescriptor");
                gp0.b(gp0Var, "key", ux3.this.getDescriptor(), null, false, 12, null);
                gp0.b(gp0Var, "value", ux3Var2.getDescriptor(), null, false, 12, null);
            }
        });
    }

    @Override // o.ny3
    /* renamed from: d */
    public Object a(Map.Entry entry) {
        cr3.f(entry, "<this>");
        return entry.getKey();
    }

    @Override // o.ny3
    /* renamed from: e */
    public Object b(Map.Entry entry) {
        cr3.f(entry, "<this>");
        return entry.getValue();
    }

    @Override // o.ny3
    /* renamed from: f */
    public Map.Entry c(Object obj, Object obj2) {
        return new a(obj, obj2);
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return this.c;
    }
}
