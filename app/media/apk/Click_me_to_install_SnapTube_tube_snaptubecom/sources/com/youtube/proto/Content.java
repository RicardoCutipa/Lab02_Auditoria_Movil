package com.youtube.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class Content extends Message<Content, Builder> {
    public static final ProtoAdapter<Content> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.VerticalListRenderer#ADAPTER", tag = 57988071)
    public final VerticalListRenderer verticalListRenderer;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<Content, Builder> {
        public VerticalListRenderer verticalListRenderer;

        public Builder verticalListRenderer(VerticalListRenderer verticalListRenderer) {
            this.verticalListRenderer = verticalListRenderer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public Content build() {
            return new Content(this.verticalListRenderer, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, Content.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public Content decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 57988071) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.verticalListRenderer(VerticalListRenderer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, Content content) {
            VerticalListRenderer verticalListRenderer = content.verticalListRenderer;
            if (verticalListRenderer != null) {
                VerticalListRenderer.ADAPTER.encodeWithTag(protoWriter, 57988071, verticalListRenderer);
            }
            protoWriter.writeBytes(content.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(Content content) {
            int i;
            VerticalListRenderer verticalListRenderer = content.verticalListRenderer;
            if (verticalListRenderer != null) {
                i = VerticalListRenderer.ADAPTER.encodedSizeWithTag(57988071, verticalListRenderer);
            } else {
                i = 0;
            }
            return i + content.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public Content redact(Content content) {
            Builder newBuilder = content.newBuilder();
            VerticalListRenderer verticalListRenderer = newBuilder.verticalListRenderer;
            if (verticalListRenderer != null) {
                newBuilder.verticalListRenderer = VerticalListRenderer.ADAPTER.redact(verticalListRenderer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public Content(VerticalListRenderer verticalListRenderer) {
        this(verticalListRenderer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Content)) {
            return false;
        }
        Content content = (Content) obj;
        if (unknownFields().equals(content.unknownFields()) && Internal.equals(this.verticalListRenderer, content.verticalListRenderer)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            VerticalListRenderer verticalListRenderer = this.verticalListRenderer;
            if (verticalListRenderer != null) {
                i = verticalListRenderer.hashCode();
            } else {
                i = 0;
            }
            int i3 = hashCode + i;
            this.hashCode = i3;
            return i3;
        }
        return i2;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.verticalListRenderer != null) {
            sb.append(", verticalListRenderer=");
            sb.append(this.verticalListRenderer);
        }
        StringBuilder replace = sb.replace(0, 2, "Content{");
        replace.append('}');
        return replace.toString();
    }

    public Content(VerticalListRenderer verticalListRenderer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.verticalListRenderer = verticalListRenderer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.verticalListRenderer = this.verticalListRenderer;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
