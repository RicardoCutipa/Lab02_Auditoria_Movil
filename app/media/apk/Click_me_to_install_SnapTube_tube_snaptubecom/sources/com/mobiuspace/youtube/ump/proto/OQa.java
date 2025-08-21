package com.mobiuspace.youtube.ump.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
/* loaded from: classes3.dex */
public final class OQa extends Message<OQa, Builder> {
    public static final String DEFAULT_FIELD3 = "";
    public static final String DEFAULT_FIELD6 = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> field1;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 2)
    public final ByteString field2;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String field3;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer field4;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer field5;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String field6;
    public static final ProtoAdapter<OQa> ADAPTER = new a();
    public static final ByteString DEFAULT_FIELD2 = ByteString.EMPTY;
    public static final Integer DEFAULT_FIELD4 = 0;
    public static final Integer DEFAULT_FIELD5 = 0;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<OQa, Builder> {
        public List<String> field1 = Internal.newMutableList();
        public ByteString field2;
        public String field3;
        public Integer field4;
        public Integer field5;
        public String field6;

        public Builder field1(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.field1 = list;
            return this;
        }

        public Builder field2(ByteString byteString) {
            this.field2 = byteString;
            return this;
        }

        public Builder field3(String str) {
            this.field3 = str;
            return this;
        }

        public Builder field4(Integer num) {
            this.field4 = num;
            return this;
        }

        public Builder field5(Integer num) {
            this.field5 = num;
            return this;
        }

        public Builder field6(String str) {
            this.field6 = str;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public OQa build() {
            return new OQa(this.field1, this.field2, this.field3, this.field4, this.field5, this.field6, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, OQa.class, "type.googleapis.com/video_streaming.OQa", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public OQa decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 1:
                            builder.field1.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.field2(ProtoAdapter.BYTES.decode(protoReader));
                            break;
                        case 3:
                            builder.field3(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.field4(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.field5(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.field6(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            protoReader.readUnknownField(nextTag);
                            break;
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, OQa oQa) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, oQa.field1);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 2, oQa.field2);
            protoAdapter.encodeWithTag(protoWriter, 3, oQa.field3);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 4, oQa.field4);
            protoAdapter2.encodeWithTag(protoWriter, 5, oQa.field5);
            protoAdapter.encodeWithTag(protoWriter, 6, oQa.field6);
            protoWriter.writeBytes(oQa.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(OQa oQa) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int encodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(1, oQa.field1) + ProtoAdapter.BYTES.encodedSizeWithTag(2, oQa.field2) + protoAdapter.encodedSizeWithTag(3, oQa.field3);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return encodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, oQa.field4) + protoAdapter2.encodedSizeWithTag(5, oQa.field5) + protoAdapter.encodedSizeWithTag(6, oQa.field6) + oQa.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public OQa redact(OQa oQa) {
            Builder newBuilder = oQa.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public OQa(List<String> list, ByteString byteString, String str, Integer num, Integer num2, String str2) {
        this(list, byteString, str, num, num2, str2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OQa)) {
            return false;
        }
        OQa oQa = (OQa) obj;
        if (unknownFields().equals(oQa.unknownFields()) && this.field1.equals(oQa.field1) && Internal.equals(this.field2, oQa.field2) && Internal.equals(this.field3, oQa.field3) && Internal.equals(this.field4, oQa.field4) && Internal.equals(this.field5, oQa.field5) && Internal.equals(this.field6, oQa.field6)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.hashCode;
        if (i5 == 0) {
            int hashCode = ((unknownFields().hashCode() * 37) + this.field1.hashCode()) * 37;
            ByteString byteString = this.field2;
            int i6 = 0;
            if (byteString != null) {
                i = byteString.hashCode();
            } else {
                i = 0;
            }
            int i7 = (hashCode + i) * 37;
            String str = this.field3;
            if (str != null) {
                i2 = str.hashCode();
            } else {
                i2 = 0;
            }
            int i8 = (i7 + i2) * 37;
            Integer num = this.field4;
            if (num != null) {
                i3 = num.hashCode();
            } else {
                i3 = 0;
            }
            int i9 = (i8 + i3) * 37;
            Integer num2 = this.field5;
            if (num2 != null) {
                i4 = num2.hashCode();
            } else {
                i4 = 0;
            }
            int i10 = (i9 + i4) * 37;
            String str2 = this.field6;
            if (str2 != null) {
                i6 = str2.hashCode();
            }
            int i11 = i10 + i6;
            this.hashCode = i11;
            return i11;
        }
        return i5;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.field1.isEmpty()) {
            sb.append(", field1=");
            sb.append(Internal.sanitize(this.field1));
        }
        if (this.field2 != null) {
            sb.append(", field2=");
            sb.append(this.field2);
        }
        if (this.field3 != null) {
            sb.append(", field3=");
            sb.append(Internal.sanitize(this.field3));
        }
        if (this.field4 != null) {
            sb.append(", field4=");
            sb.append(this.field4);
        }
        if (this.field5 != null) {
            sb.append(", field5=");
            sb.append(this.field5);
        }
        if (this.field6 != null) {
            sb.append(", field6=");
            sb.append(Internal.sanitize(this.field6));
        }
        StringBuilder replace = sb.replace(0, 2, "OQa{");
        replace.append('}');
        return replace.toString();
    }

    public OQa(List<String> list, ByteString byteString, String str, Integer num, Integer num2, String str2, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.field1 = Internal.immutableCopyOf("field1", list);
        this.field2 = byteString;
        this.field3 = str;
        this.field4 = num;
        this.field5 = num2;
        this.field6 = str2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.field1 = Internal.copyOf(this.field1);
        builder.field2 = this.field2;
        builder.field3 = this.field3;
        builder.field4 = this.field4;
        builder.field5 = this.field5;
        builder.field6 = this.field6;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
