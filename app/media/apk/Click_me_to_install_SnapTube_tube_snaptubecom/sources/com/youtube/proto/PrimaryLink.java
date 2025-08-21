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
public final class PrimaryLink extends Message<PrimaryLink, Builder> {
    public static final ProtoAdapter<PrimaryLink> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.EndpointRender#ADAPTER", tag = 1)
    public final EndpointRender endpoint;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 3)
    public final TextContainer title;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PrimaryLink, Builder> {
        public EndpointRender endpoint;
        public TextContainer title;

        public Builder endpoint(EndpointRender endpointRender) {
            this.endpoint = endpointRender;
            return this;
        }

        public Builder title(TextContainer textContainer) {
            this.title = textContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public PrimaryLink build() {
            return new PrimaryLink(this.endpoint, this.title, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PrimaryLink.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PrimaryLink decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 3) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.title(TextContainer.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.endpoint(EndpointRender.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PrimaryLink primaryLink) {
            EndpointRender endpointRender = primaryLink.endpoint;
            if (endpointRender != null) {
                EndpointRender.ADAPTER.encodeWithTag(protoWriter, 1, endpointRender);
            }
            TextContainer textContainer = primaryLink.title;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 3, textContainer);
            }
            protoWriter.writeBytes(primaryLink.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PrimaryLink primaryLink) {
            int i;
            EndpointRender endpointRender = primaryLink.endpoint;
            int i2 = 0;
            if (endpointRender != null) {
                i = EndpointRender.ADAPTER.encodedSizeWithTag(1, endpointRender);
            } else {
                i = 0;
            }
            TextContainer textContainer = primaryLink.title;
            if (textContainer != null) {
                i2 = TextContainer.ADAPTER.encodedSizeWithTag(3, textContainer);
            }
            return i + i2 + primaryLink.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PrimaryLink redact(PrimaryLink primaryLink) {
            Builder newBuilder = primaryLink.newBuilder();
            EndpointRender endpointRender = newBuilder.endpoint;
            if (endpointRender != null) {
                newBuilder.endpoint = EndpointRender.ADAPTER.redact(endpointRender);
            }
            TextContainer textContainer = newBuilder.title;
            if (textContainer != null) {
                newBuilder.title = TextContainer.ADAPTER.redact(textContainer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PrimaryLink(EndpointRender endpointRender, TextContainer textContainer) {
        this(endpointRender, textContainer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrimaryLink)) {
            return false;
        }
        PrimaryLink primaryLink = (PrimaryLink) obj;
        if (unknownFields().equals(primaryLink.unknownFields()) && Internal.equals(this.endpoint, primaryLink.endpoint) && Internal.equals(this.title, primaryLink.title)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            EndpointRender endpointRender = this.endpoint;
            int i3 = 0;
            if (endpointRender != null) {
                i = endpointRender.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            TextContainer textContainer = this.title;
            if (textContainer != null) {
                i3 = textContainer.hashCode();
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
        if (this.endpoint != null) {
            sb.append(", endpoint=");
            sb.append(this.endpoint);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        StringBuilder replace = sb.replace(0, 2, "PrimaryLink{");
        replace.append('}');
        return replace.toString();
    }

    public PrimaryLink(EndpointRender endpointRender, TextContainer textContainer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.endpoint = endpointRender;
        this.title = textContainer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.endpoint = this.endpoint;
        builder.title = this.title;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
