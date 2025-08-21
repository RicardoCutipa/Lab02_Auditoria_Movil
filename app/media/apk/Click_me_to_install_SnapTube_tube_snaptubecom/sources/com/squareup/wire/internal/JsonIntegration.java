package com.squareup.wire.internal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.bx3;
import o.cr3;
import o.ex3;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\b*+,-./01B\u0007¢\u0006\u0004\b\u0004\u0010\u0005JG\u0010\r\u001a\u00028\u0001\"\b\b\u0002\u0010\u0006*\u00020\u0003\"\b\b\u0003\u0010\u0007*\u00020\u00032\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\t2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00112\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00028\u00012\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00028\u00012\u0006\u0010\u001a\u001a\u00028\u0001H&¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001f\u001a\u00028\u00012\u0006\u0010\b\u001a\u00028\u00002\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u001e\u001a\u00028\u0001H&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00028\u00012\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0004\b!\u0010\u001cJ\u001b\u0010#\u001a\u00028\u00012\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030\u0011H&¢\u0006\u0004\b#\u0010$JC\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010'\"\b\b\u0002\u0010\u0006*\u00020\u0003\"\b\b\u0003\u0010\u0007*\u00020\u00032\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030%2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b(\u0010)¨\u00062"}, d2 = {"Lcom/squareup/wire/internal/JsonIntegration;", "F", "A", "", "<init>", "()V", "M", "B", "framework", "Lcom/squareup/wire/Syntax;", "syntax", "Lcom/squareup/wire/internal/FieldOrOneOfBinding;", "field", "jsonAdapter", "(Ljava/lang/Object;Lcom/squareup/wire/Syntax;Lcom/squareup/wire/internal/FieldOrOneOfBinding;)Ljava/lang/Object;", "Lcom/squareup/wire/ProtoAdapter;", "protoAdapter", "Lcom/squareup/wire/internal/JsonFormatter;", "jsonFormatter", "(Lcom/squareup/wire/Syntax;Lcom/squareup/wire/ProtoAdapter;)Lcom/squareup/wire/internal/JsonFormatter;", "mapKeyJsonFormatter", "(Lcom/squareup/wire/ProtoAdapter;)Lcom/squareup/wire/internal/JsonFormatter;", "Ljava/lang/reflect/Type;", "type", "frameworkAdapter", "(Ljava/lang/Object;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "elementAdapter", "listAdapter", "(Ljava/lang/Object;)Ljava/lang/Object;", "keyFormatter", "valueAdapter", "mapAdapter", "(Ljava/lang/Object;Lcom/squareup/wire/internal/JsonFormatter;Ljava/lang/Object;)Ljava/lang/Object;", "structAdapter", "jsonStringAdapter", "formatterAdapter", "(Lcom/squareup/wire/internal/JsonFormatter;)Ljava/lang/Object;", "Lcom/squareup/wire/internal/RuntimeMessageAdapter;", PubnativeInsightCrashModel.ERROR_ADAPTER, "", "jsonAdapters", "(Lcom/squareup/wire/internal/RuntimeMessageAdapter;Ljava/lang/Object;)Ljava/util/List;", "a", "b", com.snaptube.player_guide.c.a, "d", "e", com.snaptube.player_guide.f.c, "g", com.mbridge.msdk.c.h.a, "wire-runtime"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes4.dex */
public abstract class JsonIntegration<F, A> {

    /* loaded from: classes4.dex */
    public static final class a implements JsonFormatter {
        public static final a a = new a();

        @Override // com.squareup.wire.internal.JsonFormatter
        /* renamed from: a */
        public ByteString fromString(String str) {
            cr3.f(str, "value");
            return ByteString.Companion.a(str);
        }

        @Override // com.squareup.wire.internal.JsonFormatter
        /* renamed from: b */
        public String toStringOrNumber(ByteString byteString) {
            cr3.f(byteString, "value");
            return byteString.base64();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements JsonFormatter {
        public static final b a = new b();

        @Override // com.squareup.wire.internal.JsonFormatter
        /* renamed from: a */
        public Integer fromString(String str) {
            cr3.f(str, "value");
            return Integer.valueOf(Integer.parseInt(str));
        }

        public String b(int i) {
            return String.valueOf(i);
        }

        @Override // com.squareup.wire.internal.JsonFormatter
        public /* bridge */ /* synthetic */ Object toStringOrNumber(Object obj) {
            return b(((Number) obj).intValue());
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements JsonFormatter {
        public static final c a = new c();

        @Override // com.squareup.wire.internal.JsonFormatter
        /* renamed from: a */
        public Long fromString(String str) {
            long longValueExact;
            cr3.f(str, "value");
            try {
                longValueExact = Long.parseLong(str);
            } catch (Exception unused) {
                longValueExact = new BigDecimal(str).longValueExact();
            }
            return Long.valueOf(longValueExact);
        }

        public String b(long j) {
            return String.valueOf(j);
        }

        @Override // com.squareup.wire.internal.JsonFormatter
        public /* bridge */ /* synthetic */ Object toStringOrNumber(Object obj) {
            return b(((Number) obj).longValue());
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements JsonFormatter {
        public static final d a = new d();

        @Override // com.squareup.wire.internal.JsonFormatter
        /* renamed from: a */
        public String fromString(String str) {
            cr3.f(str, "value");
            return str;
        }

        @Override // com.squareup.wire.internal.JsonFormatter
        /* renamed from: b */
        public String toStringOrNumber(String str) {
            cr3.f(str, "value");
            return str;
        }
    }

    /* loaded from: classes4.dex */
    public static final class e implements JsonFormatter {
        public static final e a = new e();

        @Override // com.squareup.wire.internal.JsonFormatter
        /* renamed from: a */
        public Integer fromString(String str) {
            cr3.f(str, "value");
            long parseDouble = (long) Double.parseDouble(str);
            if (parseDouble >= 2147483647L) {
                parseDouble -= 4294967296L;
            }
            return Integer.valueOf((int) parseDouble);
        }

        public Object b(int i) {
            if (i < 0) {
                return Long.valueOf(i + 4294967296L);
            }
            return Integer.valueOf(i);
        }

        @Override // com.squareup.wire.internal.JsonFormatter
        public /* bridge */ /* synthetic */ Object toStringOrNumber(Object obj) {
            return b(((Number) obj).intValue());
        }
    }

    /* loaded from: classes4.dex */
    public static final class f implements JsonFormatter {
        public static final f a = new f();

        @Override // com.squareup.wire.internal.JsonFormatter
        /* renamed from: a */
        public Integer fromString(String str) {
            cr3.f(str, "value");
            return Integer.valueOf((int) Long.parseLong(str));
        }

        public Object b(int i) {
            if (i < 0) {
                return String.valueOf(i + 4294967296L);
            }
            return String.valueOf(i);
        }

        @Override // com.squareup.wire.internal.JsonFormatter
        public /* bridge */ /* synthetic */ Object toStringOrNumber(Object obj) {
            return b(((Number) obj).intValue());
        }
    }

    /* loaded from: classes4.dex */
    public static final class g implements JsonFormatter {
        public static final g c = new g();
        public static final BigInteger a = new BigInteger("18446744073709551616");
        public static final BigInteger b = BigInteger.valueOf(Long.MAX_VALUE);

        @Override // com.squareup.wire.internal.JsonFormatter
        /* renamed from: a */
        public Long fromString(String str) {
            BigInteger bigInteger;
            long longValue;
            cr3.f(str, "value");
            try {
                bigInteger = new BigInteger(str);
            } catch (Exception unused) {
                bigInteger = new BigDecimal(str).toBigInteger();
            }
            if (bigInteger.compareTo(b) > 0) {
                longValue = bigInteger.subtract(a).longValue();
            } else {
                longValue = bigInteger.longValue();
            }
            return Long.valueOf(longValue);
        }

        public Object b(long j) {
            Object valueOf;
            if (j < 0) {
                valueOf = a.add(BigInteger.valueOf(j));
            } else {
                valueOf = Long.valueOf(j);
            }
            cr3.e(valueOf, "when {\n        value < 0…    else -> value\n      }");
            return valueOf;
        }

        @Override // com.squareup.wire.internal.JsonFormatter
        public /* bridge */ /* synthetic */ Object toStringOrNumber(Object obj) {
            return b(((Number) obj).longValue());
        }
    }

    /* loaded from: classes4.dex */
    public static final class h implements JsonFormatter {
        public static final h a = new h();

        @Override // com.squareup.wire.internal.JsonFormatter
        /* renamed from: a */
        public Long fromString(String str) {
            cr3.f(str, "value");
            return g.c.fromString(str);
        }

        public String b(long j) {
            return g.c.b(j).toString();
        }

        @Override // com.squareup.wire.internal.JsonFormatter
        public /* bridge */ /* synthetic */ Object toStringOrNumber(Object obj) {
            return b(((Number) obj).longValue());
        }
    }

    private final <M, B> A jsonAdapter(F f2, Syntax syntax, FieldOrOneOfBinding<M, B> fieldOrOneOfBinding) {
        Class cls;
        A frameworkAdapter;
        if (fieldOrOneOfBinding.getSingleAdapter().isStruct$wire_runtime()) {
            return structAdapter(f2);
        }
        JsonFormatter<?> jsonFormatter = jsonFormatter(syntax, fieldOrOneOfBinding.getSingleAdapter());
        if (jsonFormatter != null) {
            frameworkAdapter = formatterAdapter(jsonFormatter);
        } else {
            ex3 type = fieldOrOneOfBinding.getSingleAdapter().getType();
            if (type != null) {
                cls = bx3.b(type);
            } else {
                cls = null;
            }
            if (cls != null) {
                frameworkAdapter = frameworkAdapter(f2, cls);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.Type");
            }
        }
        if (fieldOrOneOfBinding.getLabel().isRepeated()) {
            return listAdapter(frameworkAdapter);
        }
        return fieldOrOneOfBinding.isMap() ? mapAdapter(f2, mapKeyJsonFormatter(fieldOrOneOfBinding.getKeyAdapter()), frameworkAdapter) : frameworkAdapter;
    }

    private final JsonFormatter<?> jsonFormatter(Syntax syntax, ProtoAdapter<?> protoAdapter) {
        if (cr3.a(protoAdapter, ProtoAdapter.BYTES) || cr3.a(protoAdapter, ProtoAdapter.BYTES_VALUE)) {
            return a.a;
        }
        if (cr3.a(protoAdapter, ProtoAdapter.DURATION)) {
            return DurationJsonFormatter.INSTANCE;
        }
        if (cr3.a(protoAdapter, ProtoAdapter.INSTANT)) {
            return InstantJsonFormatter.INSTANCE;
        }
        if (protoAdapter instanceof EnumAdapter) {
            return new EnumJsonFormatter((EnumAdapter) protoAdapter);
        }
        if (syntax == Syntax.PROTO_2) {
            if (!cr3.a(protoAdapter, ProtoAdapter.UINT64) && !cr3.a(protoAdapter, ProtoAdapter.UINT64_VALUE)) {
                return null;
            }
            return g.c;
        } else if (cr3.a(protoAdapter, ProtoAdapter.UINT32) || cr3.a(protoAdapter, ProtoAdapter.FIXED32) || cr3.a(protoAdapter, ProtoAdapter.UINT32_VALUE)) {
            return e.a;
        } else {
            if (cr3.a(protoAdapter, ProtoAdapter.INT64) || cr3.a(protoAdapter, ProtoAdapter.SFIXED64) || cr3.a(protoAdapter, ProtoAdapter.SINT64) || cr3.a(protoAdapter, ProtoAdapter.INT64_VALUE)) {
                return c.a;
            }
            if (!cr3.a(protoAdapter, ProtoAdapter.FIXED64) && !cr3.a(protoAdapter, ProtoAdapter.UINT64) && !cr3.a(protoAdapter, ProtoAdapter.UINT64_VALUE)) {
                return null;
            }
            return h.a;
        }
    }

    private final JsonFormatter<?> mapKeyJsonFormatter(ProtoAdapter<?> protoAdapter) {
        if (cr3.a(protoAdapter, ProtoAdapter.STRING)) {
            return d.a;
        }
        if (cr3.a(protoAdapter, ProtoAdapter.INT32) || cr3.a(protoAdapter, ProtoAdapter.SINT32) || cr3.a(protoAdapter, ProtoAdapter.SFIXED32)) {
            return b.a;
        }
        if (cr3.a(protoAdapter, ProtoAdapter.FIXED32) || cr3.a(protoAdapter, ProtoAdapter.UINT32)) {
            return f.a;
        }
        if (cr3.a(protoAdapter, ProtoAdapter.INT64) || cr3.a(protoAdapter, ProtoAdapter.SFIXED64) || cr3.a(protoAdapter, ProtoAdapter.SINT64)) {
            return c.a;
        }
        if (cr3.a(protoAdapter, ProtoAdapter.FIXED64) || cr3.a(protoAdapter, ProtoAdapter.UINT64)) {
            return h.a;
        }
        throw new IllegalStateException(("Unexpected map key type: " + protoAdapter.getType()).toString());
    }

    public abstract A formatterAdapter(@NotNull JsonFormatter<?> jsonFormatter);

    public abstract A frameworkAdapter(F f2, @NotNull Type type);

    @NotNull
    public final <M, B> List<A> jsonAdapters(@NotNull RuntimeMessageAdapter<M, B> runtimeMessageAdapter, F f2) {
        cr3.f(runtimeMessageAdapter, PubnativeInsightCrashModel.ERROR_ADAPTER);
        Object[] array = runtimeMessageAdapter.getFields().values().toArray(new FieldOrOneOfBinding[0]);
        if (array != null) {
            FieldOrOneOfBinding<M, B>[] fieldOrOneOfBindingArr = (FieldOrOneOfBinding[]) array;
            ArrayList arrayList = new ArrayList(fieldOrOneOfBindingArr.length);
            for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding : fieldOrOneOfBindingArr) {
                arrayList.add(jsonAdapter(f2, runtimeMessageAdapter.getSyntax(), fieldOrOneOfBinding));
            }
            return arrayList;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public abstract A listAdapter(A a2);

    public abstract A mapAdapter(F f2, @NotNull JsonFormatter<?> jsonFormatter, A a2);

    public abstract A structAdapter(F f2);
}
