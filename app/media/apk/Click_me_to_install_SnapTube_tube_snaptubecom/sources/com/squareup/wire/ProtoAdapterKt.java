package com.squareup.wire;

import com.snaptube.extractor.pluginlib.models.Format;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;
import o.c66;
import o.cr3;
import o.d66;
import o.dd8;
import o.di4;
import o.e66;
import o.el0;
import o.ex3;
import o.j66;
import o.ln2;
import o.lp1;
import o.qd0;
import o.td0;
import o.ud0;
import o.ve6;
import o.wu0;
import o.zh8;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\u001a2\u0010\u0005\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0080\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a:\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0080\b¢\u0006\u0004\b\n\u0010\u000b\u001a0\u0010\u000e\u001a\u00020\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a(\u0010\u000e\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0004\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\u000e\u0010\u0011\u001a(\u0010\u0013\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0004\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a(\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0015\u001a\u00020\u0010H\u0080\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a(\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0015\u001a\u00020\u0012H\u0080\b¢\u0006\u0004\b\u0016\u0010\u0018\u001a(\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u001a\u001a\u00020\u0019H\u0080\b¢\u0006\u0004\b\u0016\u0010\u001b\u001a\u001e\u0010\u001d\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0004\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a,\u0010!\u001a\u0006\u0012\u0002\b\u00030\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010 \u001a\u00020\u001fH\u0080\b¢\u0006\u0004\b!\u0010\"\u001a,\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000#0\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b$\u0010%\u001a,\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000#0\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b&\u0010%\u001aJ\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010+0\u0001\"\u0004\b\u0000\u0010'\"\u0004\b\u0001\u0010(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001H\u0080\b¢\u0006\u0004\b,\u0010-\u001a\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u0001H\u0000¢\u0006\u0004\b/\u00100\u001a\u0015\u00101\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b1\u00100\u001a\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b2\u00100\u001a\u0015\u00103\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b3\u00100\u001a\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b4\u00100\u001a\u0015\u00105\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b5\u00100\u001a\u0015\u00107\u001a\b\u0012\u0004\u0012\u0002060\u0001H\u0000¢\u0006\u0004\b7\u00100\u001a\u0015\u00108\u001a\b\u0012\u0004\u0012\u0002060\u0001H\u0000¢\u0006\u0004\b8\u00100\u001a\u0015\u00109\u001a\b\u0012\u0004\u0012\u0002060\u0001H\u0000¢\u0006\u0004\b9\u00100\u001a\u0015\u0010:\u001a\b\u0012\u0004\u0012\u0002060\u0001H\u0000¢\u0006\u0004\b:\u00100\u001a\u0015\u0010;\u001a\b\u0012\u0004\u0012\u0002060\u0001H\u0000¢\u0006\u0004\b;\u00100\u001a\u0015\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u0001H\u0000¢\u0006\u0004\b=\u00100\u001a\u0015\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\u0001H\u0000¢\u0006\u0004\b?\u00100\u001a\u0015\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0001H\u0000¢\u0006\u0004\b@\u00100\u001a\u0015\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00120\u0001H\u0000¢\u0006\u0004\bA\u00100\u001a\u0019\u0010D\u001a\f\u0012\b\u0012\u00060Bj\u0002`C0\u0001H\u0000¢\u0006\u0004\bD\u00100\u001a\u0019\u0010G\u001a\f\u0012\b\u0012\u00060Ej\u0002`F0\u0001H\u0000¢\u0006\u0004\bG\u00100\u001a\u0015\u0010H\u001a\b\u0012\u0004\u0012\u00020\t0\u0001H\u0000¢\u0006\u0004\bH\u00100\u001a!\u0010I\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0002\b\u0003\u0018\u00010+0\u0001H\u0000¢\u0006\u0004\bI\u00100\u001a\u001b\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010#0\u0001H\u0000¢\u0006\u0004\bJ\u00100\u001a\u0017\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010K0\u0001H\u0000¢\u0006\u0004\bL\u00100\u001a\u0017\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010M0\u0001H\u0000¢\u0006\u0004\bN\u00100\u001a7\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001\"\b\b\u0000\u0010O*\u00020M2\f\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010Q\u001a\u00020\u001cH\u0000¢\u0006\u0004\bR\u0010S\"\u0014\u0010T\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bT\u0010U\"\u0014\u0010V\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bV\u0010U\"\u0014\u0010W\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bW\u0010U¨\u0006X"}, d2 = {"E", "Lcom/squareup/wire/ProtoAdapter;", "", Format.Fields.TAG, "value", "commonEncodedSizeWithTag", "(Lcom/squareup/wire/ProtoAdapter;ILjava/lang/Object;)I", "Lcom/squareup/wire/ProtoWriter;", "writer", "Lo/dd8;", "commonEncodeWithTag", "(Lcom/squareup/wire/ProtoAdapter;Lcom/squareup/wire/ProtoWriter;ILjava/lang/Object;)V", "Lo/td0;", "sink", "commonEncode", "(Lcom/squareup/wire/ProtoAdapter;Lo/td0;Ljava/lang/Object;)V", "", "(Lcom/squareup/wire/ProtoAdapter;Ljava/lang/Object;)[B", "Lokio/ByteString;", "commonEncodeByteString", "(Lcom/squareup/wire/ProtoAdapter;Ljava/lang/Object;)Lokio/ByteString;", "bytes", "commonDecode", "(Lcom/squareup/wire/ProtoAdapter;[B)Ljava/lang/Object;", "(Lcom/squareup/wire/ProtoAdapter;Lokio/ByteString;)Ljava/lang/Object;", "Lo/ud0;", "source", "(Lcom/squareup/wire/ProtoAdapter;Lo/ud0;)Ljava/lang/Object;", "", "commonToString", "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/squareup/wire/WireField$Label;", "label", "commonWithLabel", "(Lcom/squareup/wire/ProtoAdapter;Lcom/squareup/wire/WireField$Label;)Lcom/squareup/wire/ProtoAdapter;", "", "commonCreatePacked", "(Lcom/squareup/wire/ProtoAdapter;)Lcom/squareup/wire/ProtoAdapter;", "commonCreateRepeated", "K", "V", "keyAdapter", "valueAdapter", "", "commonNewMapAdapter", "(Lcom/squareup/wire/ProtoAdapter;Lcom/squareup/wire/ProtoAdapter;)Lcom/squareup/wire/ProtoAdapter;", "", "commonBool", "()Lcom/squareup/wire/ProtoAdapter;", "commonInt32", "commonUint32", "commonSint32", "commonFixed32", "commonSfixed32", "", "commonInt64", "commonUint64", "commonSint64", "commonFixed64", "commonSfixed64", "", "commonFloat", "", "commonDouble", "commonString", "commonBytes", "Ljava/time/Duration;", "Lcom/squareup/wire/Duration;", "commonDuration", "Ljava/time/Instant;", "Lcom/squareup/wire/Instant;", "commonInstant", "commonEmpty", "commonStructMap", "commonStructList", "", "commonStructNull", "", "commonStructValue", "T", "delegate", "typeUrl", "commonWrapper", "(Lcom/squareup/wire/ProtoAdapter;Ljava/lang/String;)Lcom/squareup/wire/ProtoAdapter;", "FIXED_BOOL_SIZE", "I", "FIXED_32_SIZE", "FIXED_64_SIZE", "wire-runtime"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes4.dex */
public final class ProtoAdapterKt {
    private static final int FIXED_32_SIZE = 4;
    private static final int FIXED_64_SIZE = 8;
    private static final int FIXED_BOOL_SIZE = 1;

    @NotNull
    public static final ProtoAdapter<Boolean> commonBool() {
        final FieldEncoding fieldEncoding = FieldEncoding.VARINT;
        final ex3 b = ve6.b(Boolean.TYPE);
        final Syntax syntax = Syntax.PROTO_2;
        final Boolean bool = Boolean.FALSE;
        return new ProtoAdapter<Boolean>(fieldEncoding, b, null, syntax, bool) { // from class: com.squareup.wire.ProtoAdapterKt$commonBool$1
            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Boolean bool2) {
                encode(protoWriter, bool2.booleanValue());
            }

            public int encodedSize(boolean z) {
                return 1;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ Boolean redact(Boolean bool2) {
                return redact(bool2.booleanValue());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public Boolean decode(@NotNull ProtoReader protoReader) throws IOException {
                boolean z;
                cr3.f(protoReader, "reader");
                int readVarint32 = protoReader.readVarint32();
                if (readVarint32 != 0) {
                    z = true;
                    if (readVarint32 != 1) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Invalid boolean value 0x");
                        String num = Integer.toString(readVarint32, el0.a(16));
                        cr3.e(num, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                        sb.append(StringsKt__StringsKt.m0(num, 2, '0'));
                        throw new IOException(sb.toString());
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }

            public void encode(@NotNull ProtoWriter protoWriter, boolean z) throws IOException {
                cr3.f(protoWriter, "writer");
                protoWriter.writeVarint32(z ? 1 : 0);
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ int encodedSize(Boolean bool2) {
                return encodedSize(bool2.booleanValue());
            }

            @NotNull
            public Boolean redact(boolean z) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @NotNull
    public static final ProtoAdapter<ByteString> commonBytes() {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final ex3 b = ve6.b(ByteString.class);
        final Syntax syntax = Syntax.PROTO_2;
        final ByteString byteString = ByteString.EMPTY;
        return new ProtoAdapter<ByteString>(fieldEncoding, b, null, syntax, byteString) { // from class: com.squareup.wire.ProtoAdapterKt$commonBytes$1
            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public ByteString decode(@NotNull ProtoReader protoReader) throws IOException {
                cr3.f(protoReader, "reader");
                return protoReader.readBytes();
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(@NotNull ProtoWriter protoWriter, @NotNull ByteString byteString2) throws IOException {
                cr3.f(protoWriter, "writer");
                cr3.f(byteString2, "value");
                protoWriter.writeBytes(byteString2);
            }

            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(@NotNull ByteString byteString2) {
                cr3.f(byteString2, "value");
                return byteString2.size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public ByteString redact(@NotNull ByteString byteString2) {
                cr3.f(byteString2, "value");
                throw new UnsupportedOperationException();
            }
        };
    }

    @NotNull
    public static final <E> ProtoAdapter<List<E>> commonCreatePacked(@NotNull ProtoAdapter<E> protoAdapter) {
        boolean z;
        cr3.f(protoAdapter, "$this$commonCreatePacked");
        if (protoAdapter.getFieldEncoding$wire_runtime() != FieldEncoding.LENGTH_DELIMITED) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new PackedProtoAdapter(protoAdapter);
        }
        throw new IllegalArgumentException("Unable to pack a length-delimited type.".toString());
    }

    @NotNull
    public static final <E> ProtoAdapter<List<E>> commonCreateRepeated(@NotNull ProtoAdapter<E> protoAdapter) {
        cr3.f(protoAdapter, "$this$commonCreateRepeated");
        return new RepeatedProtoAdapter(protoAdapter);
    }

    public static final <E> E commonDecode(@NotNull ProtoAdapter<E> protoAdapter, @NotNull byte[] bArr) {
        cr3.f(protoAdapter, "$this$commonDecode");
        cr3.f(bArr, "bytes");
        return protoAdapter.decode(new qd0().write(bArr));
    }

    @NotNull
    public static final ProtoAdapter<Double> commonDouble() {
        final FieldEncoding fieldEncoding = FieldEncoding.FIXED64;
        final ex3 b = ve6.b(Double.TYPE);
        final Syntax syntax = Syntax.PROTO_2;
        final Double valueOf = Double.valueOf(0.0d);
        return new ProtoAdapter<Double>(fieldEncoding, b, null, syntax, valueOf) { // from class: com.squareup.wire.ProtoAdapterKt$commonDouble$1
            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Double d) {
                encode(protoWriter, d.doubleValue());
            }

            public int encodedSize(double d) {
                return 8;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ Double redact(Double d) {
                return redact(d.doubleValue());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public Double decode(@NotNull ProtoReader protoReader) throws IOException {
                cr3.f(protoReader, "reader");
                lp1 lp1Var = lp1.a;
                return Double.valueOf(Double.longBitsToDouble(protoReader.readFixed64()));
            }

            public void encode(@NotNull ProtoWriter protoWriter, double d) throws IOException {
                cr3.f(protoWriter, "writer");
                protoWriter.writeFixed64(Double.doubleToLongBits(d));
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ int encodedSize(Double d) {
                return encodedSize(d.doubleValue());
            }

            @NotNull
            public Double redact(double d) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @NotNull
    public static final ProtoAdapter<Duration> commonDuration() {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final ex3 b = ve6.b(d66.a());
        final Syntax syntax = Syntax.PROTO_3;
        return new ProtoAdapter<Duration>(fieldEncoding, b, "type.googleapis.com/google.protobuf.Duration", syntax) { // from class: com.squareup.wire.ProtoAdapterKt$commonDuration$1
            private final int getSameSignNanos(Duration duration) {
                long seconds;
                int nano;
                int nano2;
                int nano3;
                seconds = duration.getSeconds();
                if (seconds < 0) {
                    nano2 = duration.getNano();
                    if (nano2 != 0) {
                        nano3 = duration.getNano();
                        return nano3 - 1000000000;
                    }
                }
                nano = duration.getNano();
                return nano;
            }

            private final long getSameSignSeconds(Duration duration) {
                long seconds;
                long seconds2;
                int nano;
                long seconds3;
                seconds = duration.getSeconds();
                if (seconds < 0) {
                    nano = duration.getNano();
                    if (nano != 0) {
                        seconds3 = duration.getSeconds();
                        return seconds3 + 1;
                    }
                }
                seconds2 = duration.getSeconds();
                return seconds2;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Duration duration) {
                encode2(protoWriter, e66.a(duration));
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ int encodedSize(Duration duration) {
                return encodedSize2(e66.a(duration));
            }

            @NotNull
            /* renamed from: redact  reason: avoid collision after fix types in other method */
            public Duration redact2(@NotNull Duration duration) {
                cr3.f(duration, "value");
                return duration;
            }

            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public Duration decode(@NotNull ProtoReader protoReader) {
                Duration ofSeconds;
                cr3.f(protoReader, "reader");
                long beginMessage = protoReader.beginMessage();
                long j = 0;
                int i = 0;
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag == -1) {
                        protoReader.endMessageAndGetUnknownFields(beginMessage);
                        ofSeconds = Duration.ofSeconds(j, i);
                        cr3.e(ofSeconds, "Duration.ofSeconds(seconds, nano)");
                        return ofSeconds;
                    } else if (nextTag == 1) {
                        j = ProtoAdapter.INT64.decode(protoReader).longValue();
                    } else if (nextTag != 2) {
                        protoReader.readUnknownField(nextTag);
                    } else {
                        i = ProtoAdapter.INT32.decode(protoReader).intValue();
                    }
                }
            }

            /* renamed from: encode  reason: avoid collision after fix types in other method */
            public void encode2(@NotNull ProtoWriter protoWriter, @NotNull Duration duration) {
                cr3.f(protoWriter, "writer");
                cr3.f(duration, "value");
                long sameSignSeconds = getSameSignSeconds(duration);
                if (sameSignSeconds != 0) {
                    ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(sameSignSeconds));
                }
                int sameSignNanos = getSameSignNanos(duration);
                if (sameSignNanos != 0) {
                    ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(sameSignNanos));
                }
            }

            /* renamed from: encodedSize  reason: avoid collision after fix types in other method */
            public int encodedSize2(@NotNull Duration duration) {
                cr3.f(duration, "value");
                long sameSignSeconds = getSameSignSeconds(duration);
                int encodedSizeWithTag = sameSignSeconds != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(sameSignSeconds)) : 0;
                int sameSignNanos = getSameSignNanos(duration);
                return sameSignNanos != 0 ? encodedSizeWithTag + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(sameSignNanos)) : encodedSizeWithTag;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ Duration redact(Duration duration) {
                return redact2(e66.a(duration));
            }
        };
    }

    @NotNull
    public static final ProtoAdapter<dd8> commonEmpty() {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final ex3 b = ve6.b(dd8.class);
        final Syntax syntax = Syntax.PROTO_3;
        return new ProtoAdapter<dd8>(fieldEncoding, b, "type.googleapis.com/google.protobuf.Empty", syntax) { // from class: com.squareup.wire.ProtoAdapterKt$commonEmpty$1
            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ dd8 decode(ProtoReader protoReader) {
                decode2(protoReader);
                return dd8.a;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(@NotNull ProtoWriter protoWriter, @NotNull dd8 dd8Var) {
                cr3.f(protoWriter, "writer");
                cr3.f(dd8Var, "value");
            }

            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(@NotNull dd8 dd8Var) {
                cr3.f(dd8Var, "value");
                return 0;
            }

            /* renamed from: redact  reason: avoid collision after fix types in other method */
            public void redact2(@NotNull dd8 dd8Var) {
                cr3.f(dd8Var, "value");
            }

            /* renamed from: decode  reason: avoid collision after fix types in other method */
            public void decode2(@NotNull ProtoReader protoReader) {
                cr3.f(protoReader, "reader");
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag == -1) {
                        protoReader.endMessageAndGetUnknownFields(beginMessage);
                        return;
                    }
                    protoReader.readUnknownField(nextTag);
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ dd8 redact(dd8 dd8Var) {
                redact2(dd8Var);
                return dd8.a;
            }
        };
    }

    public static final <E> void commonEncode(@NotNull ProtoAdapter<E> protoAdapter, @NotNull td0 td0Var, E e) {
        cr3.f(protoAdapter, "$this$commonEncode");
        cr3.f(td0Var, "sink");
        protoAdapter.encode(new ProtoWriter(td0Var), (ProtoWriter) e);
    }

    @NotNull
    public static final <E> ByteString commonEncodeByteString(@NotNull ProtoAdapter<E> protoAdapter, E e) {
        cr3.f(protoAdapter, "$this$commonEncodeByteString");
        qd0 qd0Var = new qd0();
        protoAdapter.encode((td0) qd0Var, (qd0) e);
        return qd0Var.readByteString();
    }

    public static final <E> void commonEncodeWithTag(@NotNull ProtoAdapter<E> protoAdapter, @NotNull ProtoWriter protoWriter, int i, @Nullable E e) {
        cr3.f(protoAdapter, "$this$commonEncodeWithTag");
        cr3.f(protoWriter, "writer");
        if (e == null) {
            return;
        }
        protoWriter.writeTag(i, protoAdapter.getFieldEncoding$wire_runtime());
        if (protoAdapter.getFieldEncoding$wire_runtime() == FieldEncoding.LENGTH_DELIMITED) {
            protoWriter.writeVarint32(protoAdapter.encodedSize(e));
        }
        protoAdapter.encode(protoWriter, (ProtoWriter) e);
    }

    public static final <E> int commonEncodedSizeWithTag(@NotNull ProtoAdapter<E> protoAdapter, int i, @Nullable E e) {
        cr3.f(protoAdapter, "$this$commonEncodedSizeWithTag");
        if (e == null) {
            return 0;
        }
        int encodedSize = protoAdapter.encodedSize(e);
        if (protoAdapter.getFieldEncoding$wire_runtime() == FieldEncoding.LENGTH_DELIMITED) {
            encodedSize += ProtoWriter.Companion.varint32Size$wire_runtime(encodedSize);
        }
        return encodedSize + ProtoWriter.Companion.tagSize$wire_runtime(i);
    }

    @NotNull
    public static final ProtoAdapter<Integer> commonFixed32() {
        final FieldEncoding fieldEncoding = FieldEncoding.FIXED32;
        final ex3 b = ve6.b(Integer.TYPE);
        final Syntax syntax = Syntax.PROTO_2;
        return new ProtoAdapter<Integer>(fieldEncoding, b, null, syntax, 0) { // from class: com.squareup.wire.ProtoAdapterKt$commonFixed32$1
            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Integer num) {
                encode(protoWriter, num.intValue());
            }

            public int encodedSize(int i) {
                return 4;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ Integer redact(Integer num) {
                return redact(num.intValue());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public Integer decode(@NotNull ProtoReader protoReader) throws IOException {
                cr3.f(protoReader, "reader");
                return Integer.valueOf(protoReader.readFixed32());
            }

            public void encode(@NotNull ProtoWriter protoWriter, int i) throws IOException {
                cr3.f(protoWriter, "writer");
                protoWriter.writeFixed32(i);
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ int encodedSize(Integer num) {
                return encodedSize(num.intValue());
            }

            @NotNull
            public Integer redact(int i) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @NotNull
    public static final ProtoAdapter<Long> commonFixed64() {
        final FieldEncoding fieldEncoding = FieldEncoding.FIXED64;
        final ex3 b = ve6.b(Long.TYPE);
        final Syntax syntax = Syntax.PROTO_2;
        return new ProtoAdapter<Long>(fieldEncoding, b, null, syntax, 0L) { // from class: com.squareup.wire.ProtoAdapterKt$commonFixed64$1
            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Long l) {
                encode(protoWriter, l.longValue());
            }

            public int encodedSize(long j) {
                return 8;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ Long redact(Long l) {
                return redact(l.longValue());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public Long decode(@NotNull ProtoReader protoReader) throws IOException {
                cr3.f(protoReader, "reader");
                return Long.valueOf(protoReader.readFixed64());
            }

            public void encode(@NotNull ProtoWriter protoWriter, long j) throws IOException {
                cr3.f(protoWriter, "writer");
                protoWriter.writeFixed64(j);
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ int encodedSize(Long l) {
                return encodedSize(l.longValue());
            }

            @NotNull
            public Long redact(long j) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @NotNull
    public static final ProtoAdapter<Float> commonFloat() {
        final FieldEncoding fieldEncoding = FieldEncoding.FIXED32;
        final ex3 b = ve6.b(Float.TYPE);
        final Syntax syntax = Syntax.PROTO_2;
        final Float valueOf = Float.valueOf(0.0f);
        return new ProtoAdapter<Float>(fieldEncoding, b, null, syntax, valueOf) { // from class: com.squareup.wire.ProtoAdapterKt$commonFloat$1
            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Float f) {
                encode(protoWriter, f.floatValue());
            }

            public int encodedSize(float f) {
                return 4;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ Float redact(Float f) {
                return redact(f.floatValue());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public Float decode(@NotNull ProtoReader protoReader) throws IOException {
                cr3.f(protoReader, "reader");
                ln2 ln2Var = ln2.a;
                return Float.valueOf(Float.intBitsToFloat(protoReader.readFixed32()));
            }

            public void encode(@NotNull ProtoWriter protoWriter, float f) throws IOException {
                cr3.f(protoWriter, "writer");
                protoWriter.writeFixed32(Float.floatToIntBits(f));
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ int encodedSize(Float f) {
                return encodedSize(f.floatValue());
            }

            @NotNull
            public Float redact(float f) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @NotNull
    public static final ProtoAdapter<Instant> commonInstant() {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final ex3 b = ve6.b(c66.a());
        final Syntax syntax = Syntax.PROTO_3;
        return new ProtoAdapter<Instant>(fieldEncoding, b, "type.googleapis.com/google.protobuf.Timestamp", syntax) { // from class: com.squareup.wire.ProtoAdapterKt$commonInstant$1
            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Instant instant) {
                encode2(protoWriter, j66.a(instant));
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ int encodedSize(Instant instant) {
                return encodedSize2(j66.a(instant));
            }

            @NotNull
            /* renamed from: redact  reason: avoid collision after fix types in other method */
            public Instant redact2(@NotNull Instant instant) {
                cr3.f(instant, "value");
                return instant;
            }

            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public Instant decode(@NotNull ProtoReader protoReader) {
                Instant ofEpochSecond;
                cr3.f(protoReader, "reader");
                long beginMessage = protoReader.beginMessage();
                long j = 0;
                int i = 0;
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag == -1) {
                        protoReader.endMessageAndGetUnknownFields(beginMessage);
                        ofEpochSecond = Instant.ofEpochSecond(j, i);
                        cr3.e(ofEpochSecond, "Instant.ofEpochSecond(epochSecond, nano)");
                        return ofEpochSecond;
                    } else if (nextTag == 1) {
                        j = ProtoAdapter.INT64.decode(protoReader).longValue();
                    } else if (nextTag != 2) {
                        protoReader.readUnknownField(nextTag);
                    } else {
                        i = ProtoAdapter.INT32.decode(protoReader).intValue();
                    }
                }
            }

            /* renamed from: encode  reason: avoid collision after fix types in other method */
            public void encode2(@NotNull ProtoWriter protoWriter, @NotNull Instant instant) {
                long epochSecond;
                int nano;
                cr3.f(protoWriter, "writer");
                cr3.f(instant, "value");
                epochSecond = instant.getEpochSecond();
                if (epochSecond != 0) {
                    ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(epochSecond));
                }
                nano = instant.getNano();
                if (nano != 0) {
                    ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(nano));
                }
            }

            /* renamed from: encodedSize  reason: avoid collision after fix types in other method */
            public int encodedSize2(@NotNull Instant instant) {
                long epochSecond;
                int nano;
                cr3.f(instant, "value");
                epochSecond = instant.getEpochSecond();
                int encodedSizeWithTag = epochSecond != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(epochSecond)) : 0;
                nano = instant.getNano();
                return nano != 0 ? encodedSizeWithTag + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(nano)) : encodedSizeWithTag;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ Instant redact(Instant instant) {
                return redact2(j66.a(instant));
            }
        };
    }

    @NotNull
    public static final ProtoAdapter<Integer> commonInt32() {
        final FieldEncoding fieldEncoding = FieldEncoding.VARINT;
        final ex3 b = ve6.b(Integer.TYPE);
        final Syntax syntax = Syntax.PROTO_2;
        return new ProtoAdapter<Integer>(fieldEncoding, b, null, syntax, 0) { // from class: com.squareup.wire.ProtoAdapterKt$commonInt32$1
            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Integer num) {
                encode(protoWriter, num.intValue());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ int encodedSize(Integer num) {
                return encodedSize(num.intValue());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ Integer redact(Integer num) {
                return redact(num.intValue());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public Integer decode(@NotNull ProtoReader protoReader) throws IOException {
                cr3.f(protoReader, "reader");
                return Integer.valueOf(protoReader.readVarint32());
            }

            public void encode(@NotNull ProtoWriter protoWriter, int i) throws IOException {
                cr3.f(protoWriter, "writer");
                protoWriter.writeSignedVarint32$wire_runtime(i);
            }

            public int encodedSize(int i) {
                return ProtoWriter.Companion.int32Size$wire_runtime(i);
            }

            @NotNull
            public Integer redact(int i) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @NotNull
    public static final ProtoAdapter<Long> commonInt64() {
        final FieldEncoding fieldEncoding = FieldEncoding.VARINT;
        final ex3 b = ve6.b(Long.TYPE);
        final Syntax syntax = Syntax.PROTO_2;
        return new ProtoAdapter<Long>(fieldEncoding, b, null, syntax, 0L) { // from class: com.squareup.wire.ProtoAdapterKt$commonInt64$1
            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Long l) {
                encode(protoWriter, l.longValue());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ int encodedSize(Long l) {
                return encodedSize(l.longValue());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ Long redact(Long l) {
                return redact(l.longValue());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public Long decode(@NotNull ProtoReader protoReader) throws IOException {
                cr3.f(protoReader, "reader");
                return Long.valueOf(protoReader.readVarint64());
            }

            public void encode(@NotNull ProtoWriter protoWriter, long j) throws IOException {
                cr3.f(protoWriter, "writer");
                protoWriter.writeVarint64(j);
            }

            public int encodedSize(long j) {
                return ProtoWriter.Companion.varint64Size$wire_runtime(j);
            }

            @NotNull
            public Long redact(long j) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @NotNull
    public static final <K, V> ProtoAdapter<Map<K, V>> commonNewMapAdapter(@NotNull ProtoAdapter<K> protoAdapter, @NotNull ProtoAdapter<V> protoAdapter2) {
        cr3.f(protoAdapter, "keyAdapter");
        cr3.f(protoAdapter2, "valueAdapter");
        return new MapProtoAdapter(protoAdapter, protoAdapter2);
    }

    @NotNull
    public static final ProtoAdapter<Integer> commonSfixed32() {
        return commonFixed32();
    }

    @NotNull
    public static final ProtoAdapter<Long> commonSfixed64() {
        return commonFixed64();
    }

    @NotNull
    public static final ProtoAdapter<Integer> commonSint32() {
        final FieldEncoding fieldEncoding = FieldEncoding.VARINT;
        final ex3 b = ve6.b(Integer.TYPE);
        final Syntax syntax = Syntax.PROTO_2;
        return new ProtoAdapter<Integer>(fieldEncoding, b, null, syntax, 0) { // from class: com.squareup.wire.ProtoAdapterKt$commonSint32$1
            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Integer num) {
                encode(protoWriter, num.intValue());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ int encodedSize(Integer num) {
                return encodedSize(num.intValue());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ Integer redact(Integer num) {
                return redact(num.intValue());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public Integer decode(@NotNull ProtoReader protoReader) throws IOException {
                cr3.f(protoReader, "reader");
                return Integer.valueOf(ProtoWriter.Companion.decodeZigZag32$wire_runtime(protoReader.readVarint32()));
            }

            public void encode(@NotNull ProtoWriter protoWriter, int i) throws IOException {
                cr3.f(protoWriter, "writer");
                protoWriter.writeVarint32(ProtoWriter.Companion.encodeZigZag32$wire_runtime(i));
            }

            public int encodedSize(int i) {
                ProtoWriter.Companion companion = ProtoWriter.Companion;
                return companion.varint32Size$wire_runtime(companion.encodeZigZag32$wire_runtime(i));
            }

            @NotNull
            public Integer redact(int i) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @NotNull
    public static final ProtoAdapter<Long> commonSint64() {
        final FieldEncoding fieldEncoding = FieldEncoding.VARINT;
        final ex3 b = ve6.b(Long.TYPE);
        final Syntax syntax = Syntax.PROTO_2;
        return new ProtoAdapter<Long>(fieldEncoding, b, null, syntax, 0L) { // from class: com.squareup.wire.ProtoAdapterKt$commonSint64$1
            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Long l) {
                encode(protoWriter, l.longValue());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ int encodedSize(Long l) {
                return encodedSize(l.longValue());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ Long redact(Long l) {
                return redact(l.longValue());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public Long decode(@NotNull ProtoReader protoReader) throws IOException {
                cr3.f(protoReader, "reader");
                return Long.valueOf(ProtoWriter.Companion.decodeZigZag64$wire_runtime(protoReader.readVarint64()));
            }

            public void encode(@NotNull ProtoWriter protoWriter, long j) throws IOException {
                cr3.f(protoWriter, "writer");
                protoWriter.writeVarint64(ProtoWriter.Companion.encodeZigZag64$wire_runtime(j));
            }

            public int encodedSize(long j) {
                ProtoWriter.Companion companion = ProtoWriter.Companion;
                return companion.varint64Size$wire_runtime(companion.encodeZigZag64$wire_runtime(j));
            }

            @NotNull
            public Long redact(long j) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @NotNull
    public static final ProtoAdapter<String> commonString() {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final ex3 b = ve6.b(String.class);
        final Syntax syntax = Syntax.PROTO_2;
        return new ProtoAdapter<String>(fieldEncoding, b, null, syntax, "") { // from class: com.squareup.wire.ProtoAdapterKt$commonString$1
            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public String decode(@NotNull ProtoReader protoReader) throws IOException {
                cr3.f(protoReader, "reader");
                return protoReader.readString();
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(@NotNull ProtoWriter protoWriter, @NotNull String str) throws IOException {
                cr3.f(protoWriter, "writer");
                cr3.f(str, "value");
                protoWriter.writeString(str);
            }

            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(@NotNull String str) {
                cr3.f(str, "value");
                return (int) zh8.b(str, 0, 0, 3, null);
            }

            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public String redact(@NotNull String str) {
                cr3.f(str, "value");
                throw new UnsupportedOperationException();
            }
        };
    }

    @NotNull
    public static final ProtoAdapter<List<?>> commonStructList() {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final ex3 b = ve6.b(Map.class);
        final Syntax syntax = Syntax.PROTO_3;
        return new ProtoAdapter<List<?>>(fieldEncoding, b, "type.googleapis.com/google.protobuf.ListValue", syntax) { // from class: com.squareup.wire.ProtoAdapterKt$commonStructList$1
            @Override // com.squareup.wire.ProtoAdapter
            @Nullable
            public List<?> decode(@NotNull ProtoReader protoReader) {
                cr3.f(protoReader, "reader");
                ArrayList arrayList = new ArrayList();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag == -1) {
                        protoReader.endMessageAndGetUnknownFields(beginMessage);
                        return arrayList;
                    } else if (nextTag != 1) {
                        protoReader.skip();
                    } else {
                        arrayList.add(ProtoAdapter.STRUCT_VALUE.decode(protoReader));
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(@NotNull ProtoWriter protoWriter, @Nullable List<?> list) {
                cr3.f(protoWriter, "writer");
                if (list == null) {
                    return;
                }
                Iterator<?> it2 = list.iterator();
                while (it2.hasNext()) {
                    ProtoAdapter.STRUCT_VALUE.encodeWithTag(protoWriter, 1, it2.next());
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(@Nullable List<?> list) {
                int i = 0;
                if (list == null) {
                    return 0;
                }
                Iterator<?> it2 = list.iterator();
                while (it2.hasNext()) {
                    i += ProtoAdapter.STRUCT_VALUE.encodedSizeWithTag(1, it2.next());
                }
                return i;
            }

            @Override // com.squareup.wire.ProtoAdapter
            @Nullable
            public List<Object> redact(@Nullable List<?> list) {
                if (list != null) {
                    ArrayList arrayList = new ArrayList(wu0.t(list, 10));
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(ProtoAdapter.STRUCT_VALUE.redact(it2.next()));
                    }
                    return arrayList;
                }
                return null;
            }
        };
    }

    @NotNull
    public static final ProtoAdapter<Map<String, ?>> commonStructMap() {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final ex3 b = ve6.b(Map.class);
        final Syntax syntax = Syntax.PROTO_3;
        return new ProtoAdapter<Map<String, ?>>(fieldEncoding, b, "type.googleapis.com/google.protobuf.Struct", syntax) { // from class: com.squareup.wire.ProtoAdapterKt$commonStructMap$1
            @Override // com.squareup.wire.ProtoAdapter
            @Nullable
            public Map<String, ?> decode(@NotNull ProtoReader protoReader) {
                cr3.f(protoReader, "reader");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag == -1) {
                        protoReader.endMessageAndGetUnknownFields(beginMessage);
                        return linkedHashMap;
                    } else if (nextTag != 1) {
                        protoReader.skip();
                    } else {
                        long beginMessage2 = protoReader.beginMessage();
                        String str = null;
                        Object obj = null;
                        while (true) {
                            int nextTag2 = protoReader.nextTag();
                            if (nextTag2 == -1) {
                                break;
                            } else if (nextTag2 == 1) {
                                str = ProtoAdapter.STRING.decode(protoReader);
                            } else if (nextTag2 != 2) {
                                protoReader.readUnknownField(nextTag2);
                            } else {
                                obj = ProtoAdapter.STRUCT_VALUE.decode(protoReader);
                            }
                        }
                        protoReader.endMessageAndGetUnknownFields(beginMessage2);
                        if (str != null) {
                            cr3.c(str);
                            linkedHashMap.put(str, obj);
                        }
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(@NotNull ProtoWriter protoWriter, @Nullable Map<String, ?> map) {
                cr3.f(protoWriter, "writer");
                if (map == null) {
                    return;
                }
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                    int encodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, key);
                    ProtoAdapter<Object> protoAdapter2 = ProtoAdapter.STRUCT_VALUE;
                    int encodedSizeWithTag2 = encodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, value);
                    protoWriter.writeTag(1, FieldEncoding.LENGTH_DELIMITED);
                    protoWriter.writeVarint32(encodedSizeWithTag2);
                    protoAdapter.encodeWithTag(protoWriter, 1, key);
                    protoAdapter2.encodeWithTag(protoWriter, 2, value);
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(@Nullable Map<String, ?> map) {
                int i = 0;
                if (map == null) {
                    return 0;
                }
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    int encodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, entry.getKey()) + ProtoAdapter.STRUCT_VALUE.encodedSizeWithTag(2, value);
                    ProtoWriter.Companion companion = ProtoWriter.Companion;
                    i += companion.tagSize$wire_runtime(1) + companion.varint32Size$wire_runtime(encodedSizeWithTag) + encodedSizeWithTag;
                }
                return i;
            }

            @Override // com.squareup.wire.ProtoAdapter
            @Nullable
            public Map<String, Object> redact(@Nullable Map<String, ?> map) {
                if (map != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(di4.d(map.size()));
                    Iterator<T> it2 = map.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        linkedHashMap.put(entry.getKey(), ProtoAdapter.STRUCT_VALUE.redact(entry));
                    }
                    return linkedHashMap;
                }
                return null;
            }
        };
    }

    @NotNull
    public static final ProtoAdapter commonStructNull() {
        final FieldEncoding fieldEncoding = FieldEncoding.VARINT;
        final ex3 b = ve6.b(Void.class);
        final Syntax syntax = Syntax.PROTO_3;
        return new ProtoAdapter(fieldEncoding, b, "type.googleapis.com/google.protobuf.NullValue", syntax) { // from class: com.squareup.wire.ProtoAdapterKt$commonStructNull$1
            @Override // com.squareup.wire.ProtoAdapter
            @Nullable
            public Void redact(@Nullable Void r1) {
                return null;
            }

            @Override // com.squareup.wire.ProtoAdapter
            @Nullable
            public Void decode(@NotNull ProtoReader protoReader) {
                cr3.f(protoReader, "reader");
                int readVarint32 = protoReader.readVarint32();
                if (readVarint32 == 0) {
                    return null;
                }
                throw new IOException("expected 0 but was " + readVarint32);
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(@NotNull ProtoWriter protoWriter, @Nullable Void r2) {
                cr3.f(protoWriter, "writer");
                protoWriter.writeVarint32(0);
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encodeWithTag(@NotNull ProtoWriter protoWriter, int i, @Nullable Void r4) {
                cr3.f(protoWriter, "writer");
                protoWriter.writeTag(i, getFieldEncoding$wire_runtime());
                encode(protoWriter, r4);
            }

            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(@Nullable Void r2) {
                return ProtoWriter.Companion.varint32Size$wire_runtime(0);
            }

            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSizeWithTag(int i, @Nullable Void r3) {
                int encodedSize = encodedSize(r3);
                ProtoWriter.Companion companion = ProtoWriter.Companion;
                return companion.tagSize$wire_runtime(i) + companion.varint32Size$wire_runtime(encodedSize);
            }
        };
    }

    @NotNull
    public static final ProtoAdapter<Object> commonStructValue() {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final ex3 b = ve6.b(Object.class);
        final Syntax syntax = Syntax.PROTO_3;
        return new ProtoAdapter<Object>(fieldEncoding, b, "type.googleapis.com/google.protobuf.Value", syntax) { // from class: com.squareup.wire.ProtoAdapterKt$commonStructValue$1
            @Override // com.squareup.wire.ProtoAdapter
            @Nullable
            public Object decode(@NotNull ProtoReader protoReader) {
                cr3.f(protoReader, "reader");
                long beginMessage = protoReader.beginMessage();
                Object obj = null;
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag == -1) {
                        protoReader.endMessageAndGetUnknownFields(beginMessage);
                        return obj;
                    }
                    switch (nextTag) {
                        case 1:
                            obj = ProtoAdapter.STRUCT_NULL.decode(protoReader);
                            break;
                        case 2:
                            obj = ProtoAdapter.DOUBLE.decode(protoReader);
                            break;
                        case 3:
                            obj = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 4:
                            obj = ProtoAdapter.BOOL.decode(protoReader);
                            break;
                        case 5:
                            obj = ProtoAdapter.STRUCT_MAP.decode(protoReader);
                            break;
                        case 6:
                            obj = ProtoAdapter.STRUCT_LIST.decode(protoReader);
                            break;
                        default:
                            protoReader.skip();
                            break;
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(@NotNull ProtoWriter protoWriter, @Nullable Object obj) {
                cr3.f(protoWriter, "writer");
                if (obj == null) {
                    ProtoAdapter.STRUCT_NULL.encodeWithTag(protoWriter, 1, obj);
                } else if (obj instanceof Number) {
                    ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 2, Double.valueOf(((Number) obj).doubleValue()));
                } else if (obj instanceof String) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, obj);
                } else if (obj instanceof Boolean) {
                    ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, obj);
                } else if (obj instanceof Map) {
                    ProtoAdapter.STRUCT_MAP.encodeWithTag(protoWriter, 5, (Map) obj);
                } else if (obj instanceof List) {
                    ProtoAdapter.STRUCT_LIST.encodeWithTag(protoWriter, 6, obj);
                } else {
                    throw new IllegalArgumentException("unexpected struct value: " + obj);
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encodeWithTag(@NotNull ProtoWriter protoWriter, int i, @Nullable Object obj) {
                cr3.f(protoWriter, "writer");
                if (obj == null) {
                    protoWriter.writeTag(i, getFieldEncoding$wire_runtime());
                    protoWriter.writeVarint32(encodedSize(obj));
                    encode(protoWriter, obj);
                    return;
                }
                super.encodeWithTag(protoWriter, i, obj);
            }

            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(@Nullable Object obj) {
                if (obj == null) {
                    return ProtoAdapter.STRUCT_NULL.encodedSizeWithTag(1, obj);
                }
                if (obj instanceof Number) {
                    return ProtoAdapter.DOUBLE.encodedSizeWithTag(2, Double.valueOf(((Number) obj).doubleValue()));
                }
                if (obj instanceof String) {
                    return ProtoAdapter.STRING.encodedSizeWithTag(3, obj);
                }
                if (obj instanceof Boolean) {
                    return ProtoAdapter.BOOL.encodedSizeWithTag(4, obj);
                }
                if (obj instanceof Map) {
                    return ProtoAdapter.STRUCT_MAP.encodedSizeWithTag(5, (Map) obj);
                }
                if (obj instanceof List) {
                    return ProtoAdapter.STRUCT_LIST.encodedSizeWithTag(6, obj);
                }
                throw new IllegalArgumentException("unexpected struct value: " + obj);
            }

            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSizeWithTag(int i, @Nullable Object obj) {
                if (obj == null) {
                    int encodedSize = encodedSize(obj);
                    ProtoWriter.Companion companion = ProtoWriter.Companion;
                    return companion.tagSize$wire_runtime(i) + companion.varint32Size$wire_runtime(encodedSize) + encodedSize;
                }
                return super.encodedSizeWithTag(i, obj);
            }

            @Override // com.squareup.wire.ProtoAdapter
            @Nullable
            public Object redact(@Nullable Object obj) {
                if (obj == null) {
                    return ProtoAdapter.STRUCT_NULL.redact(obj);
                }
                if (!(obj instanceof Number)) {
                    if (obj instanceof String) {
                        return null;
                    }
                    if (!(obj instanceof Boolean)) {
                        if (obj instanceof Map) {
                            return ProtoAdapter.STRUCT_MAP.redact((Map) obj);
                        }
                        if (obj instanceof List) {
                            return ProtoAdapter.STRUCT_LIST.redact(obj);
                        }
                        throw new IllegalArgumentException("unexpected struct value: " + obj);
                    }
                    return obj;
                }
                return obj;
            }
        };
    }

    @NotNull
    public static final <E> String commonToString(E e) {
        return String.valueOf(e);
    }

    @NotNull
    public static final ProtoAdapter<Integer> commonUint32() {
        final FieldEncoding fieldEncoding = FieldEncoding.VARINT;
        final ex3 b = ve6.b(Integer.TYPE);
        final Syntax syntax = Syntax.PROTO_2;
        return new ProtoAdapter<Integer>(fieldEncoding, b, null, syntax, 0) { // from class: com.squareup.wire.ProtoAdapterKt$commonUint32$1
            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Integer num) {
                encode(protoWriter, num.intValue());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ int encodedSize(Integer num) {
                return encodedSize(num.intValue());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ Integer redact(Integer num) {
                return redact(num.intValue());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public Integer decode(@NotNull ProtoReader protoReader) throws IOException {
                cr3.f(protoReader, "reader");
                return Integer.valueOf(protoReader.readVarint32());
            }

            public void encode(@NotNull ProtoWriter protoWriter, int i) throws IOException {
                cr3.f(protoWriter, "writer");
                protoWriter.writeVarint32(i);
            }

            public int encodedSize(int i) {
                return ProtoWriter.Companion.varint32Size$wire_runtime(i);
            }

            @NotNull
            public Integer redact(int i) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @NotNull
    public static final ProtoAdapter<Long> commonUint64() {
        final FieldEncoding fieldEncoding = FieldEncoding.VARINT;
        final ex3 b = ve6.b(Long.TYPE);
        final Syntax syntax = Syntax.PROTO_2;
        return new ProtoAdapter<Long>(fieldEncoding, b, null, syntax, 0L) { // from class: com.squareup.wire.ProtoAdapterKt$commonUint64$1
            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Long l) {
                encode(protoWriter, l.longValue());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ int encodedSize(Long l) {
                return encodedSize(l.longValue());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public /* bridge */ /* synthetic */ Long redact(Long l) {
                return redact(l.longValue());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.ProtoAdapter
            @NotNull
            public Long decode(@NotNull ProtoReader protoReader) throws IOException {
                cr3.f(protoReader, "reader");
                return Long.valueOf(protoReader.readVarint64());
            }

            public void encode(@NotNull ProtoWriter protoWriter, long j) throws IOException {
                cr3.f(protoWriter, "writer");
                protoWriter.writeVarint64(j);
            }

            public int encodedSize(long j) {
                return ProtoWriter.Companion.varint64Size$wire_runtime(j);
            }

            @NotNull
            public Long redact(long j) {
                throw new UnsupportedOperationException();
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <E> ProtoAdapter<?> commonWithLabel(@NotNull ProtoAdapter<E> protoAdapter, @NotNull WireField.Label label) {
        cr3.f(protoAdapter, "$this$commonWithLabel");
        cr3.f(label, "label");
        if (label.isRepeated()) {
            if (label.isPacked()) {
                return protoAdapter.asPacked();
            }
            return protoAdapter.asRepeated();
        }
        return protoAdapter;
    }

    @NotNull
    public static final <T> ProtoAdapter<T> commonWrapper(@NotNull final ProtoAdapter<T> protoAdapter, @NotNull final String str) {
        cr3.f(protoAdapter, "delegate");
        cr3.f(str, "typeUrl");
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final ex3 type = protoAdapter.getType();
        final Syntax syntax = Syntax.PROTO_3;
        return new ProtoAdapter<T>(fieldEncoding, type, str, syntax, null) { // from class: com.squareup.wire.ProtoAdapterKt$commonWrapper$1
            @Override // com.squareup.wire.ProtoAdapter
            @Nullable
            public T decode(@NotNull ProtoReader protoReader) {
                cr3.f(protoReader, "reader");
                long beginMessage = protoReader.beginMessage();
                T t = null;
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag == -1) {
                        protoReader.endMessageAndGetUnknownFields(beginMessage);
                        return t;
                    } else if (nextTag != 1) {
                        protoReader.readUnknownField(nextTag);
                    } else {
                        t = (T) ProtoAdapter.this.decode(protoReader);
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(@NotNull ProtoWriter protoWriter, @Nullable T t) {
                cr3.f(protoWriter, "writer");
                if (t != null) {
                    ProtoAdapter.this.encodeWithTag(protoWriter, 1, t);
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(@Nullable T t) {
                if (t == null) {
                    return 0;
                }
                return ProtoAdapter.this.encodedSizeWithTag(1, t);
            }

            @Override // com.squareup.wire.ProtoAdapter
            @Nullable
            public T redact(@Nullable T t) {
                if (t == null) {
                    return null;
                }
                return (T) ProtoAdapter.this.redact(t);
            }
        };
    }

    public static final <E> E commonDecode(@NotNull ProtoAdapter<E> protoAdapter, @NotNull ByteString byteString) {
        cr3.f(protoAdapter, "$this$commonDecode");
        cr3.f(byteString, "bytes");
        return protoAdapter.decode(new qd0().p0(byteString));
    }

    @NotNull
    public static final <E> byte[] commonEncode(@NotNull ProtoAdapter<E> protoAdapter, E e) {
        cr3.f(protoAdapter, "$this$commonEncode");
        qd0 qd0Var = new qd0();
        protoAdapter.encode((td0) qd0Var, (qd0) e);
        return qd0Var.readByteArray();
    }

    public static final <E> E commonDecode(@NotNull ProtoAdapter<E> protoAdapter, @NotNull ud0 ud0Var) {
        cr3.f(protoAdapter, "$this$commonDecode");
        cr3.f(ud0Var, "source");
        return protoAdapter.decode(new ProtoReader(ud0Var));
    }
}
