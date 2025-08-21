package com.youtube.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class TextsContainer extends Message<TextsContainer, Builder> {
    public static final ProtoAdapter<TextsContainer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.Text1#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<Text1> textContainer;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<TextsContainer, Builder> {
        public List<Text1> textContainer = Internal.newMutableList();

        public Builder textContainer(List<Text1> list) {
            Internal.checkElementsNotNull(list);
            this.textContainer = list;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public TextsContainer build() {
            return new TextsContainer(this.textContainer, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, TextsContainer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public TextsContainer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.textContainer.add(Text1.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, TextsContainer textsContainer) {
            Text1.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, textsContainer.textContainer);
            protoWriter.writeBytes(textsContainer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(TextsContainer textsContainer) {
            return Text1.ADAPTER.asRepeated().encodedSizeWithTag(1, textsContainer.textContainer) + textsContainer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public TextsContainer redact(TextsContainer textsContainer) {
            Builder newBuilder = textsContainer.newBuilder();
            Internal.redactElements(newBuilder.textContainer, Text1.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public TextsContainer(List<Text1> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextsContainer)) {
            return false;
        }
        TextsContainer textsContainer = (TextsContainer) obj;
        if (unknownFields().equals(textsContainer.unknownFields()) && this.textContainer.equals(textsContainer.textContainer)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int hashCode = (unknownFields().hashCode() * 37) + this.textContainer.hashCode();
            this.hashCode = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.textContainer.isEmpty()) {
            sb.append(", textContainer=");
            sb.append(this.textContainer);
        }
        StringBuilder replace = sb.replace(0, 2, "TextsContainer{");
        replace.append('}');
        return replace.toString();
    }

    public TextsContainer(List<Text1> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.textContainer = Internal.immutableCopyOf("textContainer", list);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.textContainer = Internal.copyOf("textContainer", this.textContainer);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
