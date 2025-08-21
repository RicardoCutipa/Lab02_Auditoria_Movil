package com.youtube.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class CommonMetadata extends Message<CommonMetadata, Builder> {
    public static final ProtoAdapter<CommonMetadata> ADAPTER = new a();
    private static final long serialVersionUID = 0;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<CommonMetadata, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public CommonMetadata build() {
            return new CommonMetadata(super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, CommonMetadata.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public CommonMetadata decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, CommonMetadata commonMetadata) {
            protoWriter.writeBytes(commonMetadata.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(CommonMetadata commonMetadata) {
            return commonMetadata.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public CommonMetadata redact(CommonMetadata commonMetadata) {
            Builder newBuilder = commonMetadata.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public CommonMetadata() {
        this(ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        return obj instanceof CommonMetadata;
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder replace = new StringBuilder().replace(0, 2, "CommonMetadata{");
        replace.append('}');
        return replace.toString();
    }

    public CommonMetadata(ByteString byteString) {
        super(ADAPTER, byteString);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
