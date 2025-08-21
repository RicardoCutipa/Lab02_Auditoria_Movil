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
public final class SabrError extends Message<SabrError, Builder> {
    public static final ProtoAdapter<SabrError> ADAPTER = new a();
    public static final Integer DEFAULT_CODE = 0;
    public static final String DEFAULT_TYPE = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer code;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String type;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<SabrError, Builder> {
        public Integer code;
        public String type;

        public Builder code(Integer num) {
            this.code = num;
            return this;
        }

        public Builder type(String str) {
            this.type = str;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public SabrError build() {
            return new SabrError(this.type, this.code, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, SabrError.class, "type.googleapis.com/video_streaming.SabrError", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public SabrError decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            protoReader.readUnknownField(nextTag);
                        } else {
                            builder.code(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.type(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, SabrError sabrError) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, sabrError.type);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, sabrError.code);
            protoWriter.writeBytes(sabrError.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(SabrError sabrError) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, sabrError.type) + ProtoAdapter.INT32.encodedSizeWithTag(2, sabrError.code) + sabrError.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public SabrError redact(SabrError sabrError) {
            Builder newBuilder = sabrError.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public SabrError(String str, Integer num) {
        this(str, num, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SabrError)) {
            return false;
        }
        SabrError sabrError = (SabrError) obj;
        if (unknownFields().equals(sabrError.unknownFields()) && Internal.equals(this.type, sabrError.type) && Internal.equals(this.code, sabrError.code)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.type;
            int i3 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            Integer num = this.code;
            if (num != null) {
                i3 = num.hashCode();
            }
            int i5 = i4 + i3;
            this.hashCode = i5;
            return i5;
        }
        return i2;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.type != null) {
            sb.append(", type=");
            sb.append(Internal.sanitize(this.type));
        }
        if (this.code != null) {
            sb.append(", code=");
            sb.append(this.code);
        }
        StringBuilder replace = sb.replace(0, 2, "SabrError{");
        replace.append('}');
        return replace.toString();
    }

    public SabrError(String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.code = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.code = this.code;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
