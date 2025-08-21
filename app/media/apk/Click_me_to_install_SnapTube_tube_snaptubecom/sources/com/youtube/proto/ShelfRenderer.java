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
public final class ShelfRenderer extends Message<ShelfRenderer, Builder> {
    public static final ProtoAdapter<ShelfRenderer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.Content#ADAPTER", tag = 5)
    public final Content content;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 1)
    public final TextContainer title;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ShelfRenderer, Builder> {
        public Content content;
        public TextContainer title;

        public Builder content(Content content) {
            this.content = content;
            return this;
        }

        public Builder title(TextContainer textContainer) {
            this.title = textContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ShelfRenderer build() {
            return new ShelfRenderer(this.title, this.content, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ShelfRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ShelfRenderer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 5) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.content(Content.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.title(TextContainer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ShelfRenderer shelfRenderer) {
            TextContainer textContainer = shelfRenderer.title;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 1, textContainer);
            }
            Content content = shelfRenderer.content;
            if (content != null) {
                Content.ADAPTER.encodeWithTag(protoWriter, 5, content);
            }
            protoWriter.writeBytes(shelfRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ShelfRenderer shelfRenderer) {
            int i;
            TextContainer textContainer = shelfRenderer.title;
            int i2 = 0;
            if (textContainer != null) {
                i = TextContainer.ADAPTER.encodedSizeWithTag(1, textContainer);
            } else {
                i = 0;
            }
            Content content = shelfRenderer.content;
            if (content != null) {
                i2 = Content.ADAPTER.encodedSizeWithTag(5, content);
            }
            return i + i2 + shelfRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ShelfRenderer redact(ShelfRenderer shelfRenderer) {
            Builder newBuilder = shelfRenderer.newBuilder();
            TextContainer textContainer = newBuilder.title;
            if (textContainer != null) {
                newBuilder.title = TextContainer.ADAPTER.redact(textContainer);
            }
            Content content = newBuilder.content;
            if (content != null) {
                newBuilder.content = Content.ADAPTER.redact(content);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ShelfRenderer(TextContainer textContainer, Content content) {
        this(textContainer, content, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ShelfRenderer)) {
            return false;
        }
        ShelfRenderer shelfRenderer = (ShelfRenderer) obj;
        if (unknownFields().equals(shelfRenderer.unknownFields()) && Internal.equals(this.title, shelfRenderer.title) && Internal.equals(this.content, shelfRenderer.content)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            TextContainer textContainer = this.title;
            int i3 = 0;
            if (textContainer != null) {
                i = textContainer.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            Content content = this.content;
            if (content != null) {
                i3 = content.hashCode();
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
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        StringBuilder replace = sb.replace(0, 2, "ShelfRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public ShelfRenderer(TextContainer textContainer, Content content, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = textContainer;
        this.content = content;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.content = this.content;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
