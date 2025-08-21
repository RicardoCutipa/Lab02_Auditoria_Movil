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
public final class RichHeaderContainer extends Message<RichHeaderContainer, Builder> {
    public static final ProtoAdapter<RichHeaderContainer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.RichHeaderRenderer#ADAPTER", tag = 117928329)
    public final RichHeaderRenderer richHeader;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<RichHeaderContainer, Builder> {
        public RichHeaderRenderer richHeader;

        public Builder richHeader(RichHeaderRenderer richHeaderRenderer) {
            this.richHeader = richHeaderRenderer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public RichHeaderContainer build() {
            return new RichHeaderContainer(this.richHeader, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, RichHeaderContainer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public RichHeaderContainer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 117928329) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.richHeader(RichHeaderRenderer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, RichHeaderContainer richHeaderContainer) {
            RichHeaderRenderer richHeaderRenderer = richHeaderContainer.richHeader;
            if (richHeaderRenderer != null) {
                RichHeaderRenderer.ADAPTER.encodeWithTag(protoWriter, 117928329, richHeaderRenderer);
            }
            protoWriter.writeBytes(richHeaderContainer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(RichHeaderContainer richHeaderContainer) {
            int i;
            RichHeaderRenderer richHeaderRenderer = richHeaderContainer.richHeader;
            if (richHeaderRenderer != null) {
                i = RichHeaderRenderer.ADAPTER.encodedSizeWithTag(117928329, richHeaderRenderer);
            } else {
                i = 0;
            }
            return i + richHeaderContainer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public RichHeaderContainer redact(RichHeaderContainer richHeaderContainer) {
            Builder newBuilder = richHeaderContainer.newBuilder();
            RichHeaderRenderer richHeaderRenderer = newBuilder.richHeader;
            if (richHeaderRenderer != null) {
                newBuilder.richHeader = RichHeaderRenderer.ADAPTER.redact(richHeaderRenderer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public RichHeaderContainer(RichHeaderRenderer richHeaderRenderer) {
        this(richHeaderRenderer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RichHeaderContainer)) {
            return false;
        }
        RichHeaderContainer richHeaderContainer = (RichHeaderContainer) obj;
        if (unknownFields().equals(richHeaderContainer.unknownFields()) && Internal.equals(this.richHeader, richHeaderContainer.richHeader)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            RichHeaderRenderer richHeaderRenderer = this.richHeader;
            if (richHeaderRenderer != null) {
                i = richHeaderRenderer.hashCode();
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
        if (this.richHeader != null) {
            sb.append(", richHeader=");
            sb.append(this.richHeader);
        }
        StringBuilder replace = sb.replace(0, 2, "RichHeaderContainer{");
        replace.append('}');
        return replace.toString();
    }

    public RichHeaderContainer(RichHeaderRenderer richHeaderRenderer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.richHeader = richHeaderRenderer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.richHeader = this.richHeader;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
