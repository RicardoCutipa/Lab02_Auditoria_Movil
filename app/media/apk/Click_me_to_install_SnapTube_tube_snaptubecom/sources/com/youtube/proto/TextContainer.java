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
public final class TextContainer extends Message<TextContainer, Builder> {
    public static final ProtoAdapter<TextContainer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.Text1#ADAPTER", tag = 1)
    public final Text1 textContainer;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<TextContainer, Builder> {
        public Text1 textContainer;

        public Builder textContainer(Text1 text1) {
            this.textContainer = text1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public TextContainer build() {
            return new TextContainer(this.textContainer, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, TextContainer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public TextContainer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.textContainer(Text1.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, TextContainer textContainer) {
            Text1 text1 = textContainer.textContainer;
            if (text1 != null) {
                Text1.ADAPTER.encodeWithTag(protoWriter, 1, text1);
            }
            protoWriter.writeBytes(textContainer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(TextContainer textContainer) {
            int i;
            Text1 text1 = textContainer.textContainer;
            if (text1 != null) {
                i = Text1.ADAPTER.encodedSizeWithTag(1, text1);
            } else {
                i = 0;
            }
            return i + textContainer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public TextContainer redact(TextContainer textContainer) {
            Builder newBuilder = textContainer.newBuilder();
            Text1 text1 = newBuilder.textContainer;
            if (text1 != null) {
                newBuilder.textContainer = Text1.ADAPTER.redact(text1);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public TextContainer(Text1 text1) {
        this(text1, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextContainer)) {
            return false;
        }
        TextContainer textContainer = (TextContainer) obj;
        if (unknownFields().equals(textContainer.unknownFields()) && Internal.equals(this.textContainer, textContainer.textContainer)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Text1 text1 = this.textContainer;
            if (text1 != null) {
                i = text1.hashCode();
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
        if (this.textContainer != null) {
            sb.append(", textContainer=");
            sb.append(this.textContainer);
        }
        StringBuilder replace = sb.replace(0, 2, "TextContainer{");
        replace.append('}');
        return replace.toString();
    }

    public TextContainer(Text1 text1, ByteString byteString) {
        super(ADAPTER, byteString);
        this.textContainer = text1;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.textContainer = this.textContainer;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
