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
public final class TextWrapper extends Message<TextWrapper, Builder> {
    public static final ProtoAdapter<TextWrapper> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 120280839)
    public final TextContainer text;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<TextWrapper, Builder> {
        public TextContainer text;

        public Builder text(TextContainer textContainer) {
            this.text = textContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public TextWrapper build() {
            return new TextWrapper(this.text, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, TextWrapper.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public TextWrapper decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 120280839) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.text(TextContainer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, TextWrapper textWrapper) {
            TextContainer textContainer = textWrapper.text;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 120280839, textContainer);
            }
            protoWriter.writeBytes(textWrapper.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(TextWrapper textWrapper) {
            int i;
            TextContainer textContainer = textWrapper.text;
            if (textContainer != null) {
                i = TextContainer.ADAPTER.encodedSizeWithTag(120280839, textContainer);
            } else {
                i = 0;
            }
            return i + textWrapper.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public TextWrapper redact(TextWrapper textWrapper) {
            Builder newBuilder = textWrapper.newBuilder();
            TextContainer textContainer = newBuilder.text;
            if (textContainer != null) {
                newBuilder.text = TextContainer.ADAPTER.redact(textContainer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public TextWrapper(TextContainer textContainer) {
        this(textContainer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextWrapper)) {
            return false;
        }
        TextWrapper textWrapper = (TextWrapper) obj;
        if (unknownFields().equals(textWrapper.unknownFields()) && Internal.equals(this.text, textWrapper.text)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            TextContainer textContainer = this.text;
            if (textContainer != null) {
                i = textContainer.hashCode();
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
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        StringBuilder replace = sb.replace(0, 2, "TextWrapper{");
        replace.append('}');
        return replace.toString();
    }

    public TextWrapper(TextContainer textContainer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = textContainer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
