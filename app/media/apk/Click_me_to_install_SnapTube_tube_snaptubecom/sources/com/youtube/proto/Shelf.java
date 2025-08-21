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
public final class Shelf extends Message<Shelf, Builder> {
    public static final ProtoAdapter<Shelf> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.SuggestContent#ADAPTER", tag = 5)
    public final SuggestContent content;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 1)
    public final TextContainer titleText;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<Shelf, Builder> {
        public SuggestContent content;
        public TextContainer titleText;

        public Builder content(SuggestContent suggestContent) {
            this.content = suggestContent;
            return this;
        }

        public Builder titleText(TextContainer textContainer) {
            this.titleText = textContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public Shelf build() {
            return new Shelf(this.titleText, this.content, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, Shelf.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public Shelf decode(ProtoReader protoReader) {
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
                            builder.content(SuggestContent.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.titleText(TextContainer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, Shelf shelf) {
            TextContainer textContainer = shelf.titleText;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 1, textContainer);
            }
            SuggestContent suggestContent = shelf.content;
            if (suggestContent != null) {
                SuggestContent.ADAPTER.encodeWithTag(protoWriter, 5, suggestContent);
            }
            protoWriter.writeBytes(shelf.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(Shelf shelf) {
            int i;
            TextContainer textContainer = shelf.titleText;
            int i2 = 0;
            if (textContainer != null) {
                i = TextContainer.ADAPTER.encodedSizeWithTag(1, textContainer);
            } else {
                i = 0;
            }
            SuggestContent suggestContent = shelf.content;
            if (suggestContent != null) {
                i2 = SuggestContent.ADAPTER.encodedSizeWithTag(5, suggestContent);
            }
            return i + i2 + shelf.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public Shelf redact(Shelf shelf) {
            Builder newBuilder = shelf.newBuilder();
            TextContainer textContainer = newBuilder.titleText;
            if (textContainer != null) {
                newBuilder.titleText = TextContainer.ADAPTER.redact(textContainer);
            }
            SuggestContent suggestContent = newBuilder.content;
            if (suggestContent != null) {
                newBuilder.content = SuggestContent.ADAPTER.redact(suggestContent);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public Shelf(TextContainer textContainer, SuggestContent suggestContent) {
        this(textContainer, suggestContent, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Shelf)) {
            return false;
        }
        Shelf shelf = (Shelf) obj;
        if (unknownFields().equals(shelf.unknownFields()) && Internal.equals(this.titleText, shelf.titleText) && Internal.equals(this.content, shelf.content)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            TextContainer textContainer = this.titleText;
            int i3 = 0;
            if (textContainer != null) {
                i = textContainer.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            SuggestContent suggestContent = this.content;
            if (suggestContent != null) {
                i3 = suggestContent.hashCode();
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
        if (this.titleText != null) {
            sb.append(", titleText=");
            sb.append(this.titleText);
        }
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        StringBuilder replace = sb.replace(0, 2, "Shelf{");
        replace.append('}');
        return replace.toString();
    }

    public Shelf(TextContainer textContainer, SuggestContent suggestContent, ByteString byteString) {
        super(ADAPTER, byteString);
        this.titleText = textContainer;
        this.content = suggestContent;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.titleText = this.titleText;
        builder.content = this.content;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
