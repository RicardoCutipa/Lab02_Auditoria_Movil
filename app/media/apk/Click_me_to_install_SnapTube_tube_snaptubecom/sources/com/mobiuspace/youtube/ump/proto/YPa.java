package com.mobiuspace.youtube.ump.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;
/* loaded from: classes3.dex */
public final class YPa extends Message<YPa, Builder> {
    public static final ProtoAdapter<YPa> ADAPTER = new a();
    public static final Integer DEFAULT_FIELD1 = 0;
    public static final Integer DEFAULT_FIELD2 = 0;
    public static final Integer DEFAULT_FIELD3 = 0;
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer field1;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer field2;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer field3;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<YPa, Builder> {
        public Integer field1;
        public Integer field2;
        public Integer field3;

        public Builder field1(Integer num) {
            this.field1 = num;
            return this;
        }

        public Builder field2(Integer num) {
            this.field2 = num;
            return this;
        }

        public Builder field3(Integer num) {
            this.field3 = num;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public YPa build() {
            return new YPa(this.field1, this.field2, this.field3, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, YPa.class, "type.googleapis.com/video_streaming.YPa", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public YPa decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                protoReader.readUnknownField(nextTag);
                            } else {
                                builder.field3(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.field2(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.field1(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, YPa yPa) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, yPa.field1);
            protoAdapter.encodeWithTag(protoWriter, 2, yPa.field2);
            protoAdapter.encodeWithTag(protoWriter, 3, yPa.field3);
            protoWriter.writeBytes(yPa.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(YPa yPa) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, yPa.field1) + protoAdapter.encodedSizeWithTag(2, yPa.field2) + protoAdapter.encodedSizeWithTag(3, yPa.field3) + yPa.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public YPa redact(YPa yPa) {
            Builder newBuilder = yPa.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public YPa(Integer num, Integer num2, Integer num3) {
        this(num, num2, num3, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof YPa)) {
            return false;
        }
        YPa yPa = (YPa) obj;
        if (unknownFields().equals(yPa.unknownFields()) && Internal.equals(this.field1, yPa.field1) && Internal.equals(this.field2, yPa.field2) && Internal.equals(this.field3, yPa.field3)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3 = this.hashCode;
        if (i3 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Integer num = this.field1;
            int i4 = 0;
            if (num != null) {
                i = num.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            Integer num2 = this.field2;
            if (num2 != null) {
                i2 = num2.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            Integer num3 = this.field3;
            if (num3 != null) {
                i4 = num3.hashCode();
            }
            int i7 = i6 + i4;
            this.hashCode = i7;
            return i7;
        }
        return i3;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.field1 != null) {
            sb.append(", field1=");
            sb.append(this.field1);
        }
        if (this.field2 != null) {
            sb.append(", field2=");
            sb.append(this.field2);
        }
        if (this.field3 != null) {
            sb.append(", field3=");
            sb.append(this.field3);
        }
        StringBuilder replace = sb.replace(0, 2, "YPa{");
        replace.append('}');
        return replace.toString();
    }

    public YPa(Integer num, Integer num2, Integer num3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.field1 = num;
        this.field2 = num2;
        this.field3 = num3;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.field1 = this.field1;
        builder.field2 = this.field2;
        builder.field3 = this.field3;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
