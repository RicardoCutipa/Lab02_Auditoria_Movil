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
public final class SuggestList extends Message<SuggestList, Builder> {
    public static final ProtoAdapter<SuggestList> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.SuggestContent#ADAPTER", tag = 5)
    public final SuggestContent content;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 1)
    public final TextContainer title;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<SuggestList, Builder> {
        public SuggestContent content;
        public TextContainer title;

        public Builder content(SuggestContent suggestContent) {
            this.content = suggestContent;
            return this;
        }

        public Builder title(TextContainer textContainer) {
            this.title = textContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public SuggestList build() {
            return new SuggestList(this.title, this.content, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, SuggestList.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public SuggestList decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, SuggestList suggestList) {
            TextContainer textContainer = suggestList.title;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 1, textContainer);
            }
            SuggestContent suggestContent = suggestList.content;
            if (suggestContent != null) {
                SuggestContent.ADAPTER.encodeWithTag(protoWriter, 5, suggestContent);
            }
            protoWriter.writeBytes(suggestList.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(SuggestList suggestList) {
            int i;
            TextContainer textContainer = suggestList.title;
            int i2 = 0;
            if (textContainer != null) {
                i = TextContainer.ADAPTER.encodedSizeWithTag(1, textContainer);
            } else {
                i = 0;
            }
            SuggestContent suggestContent = suggestList.content;
            if (suggestContent != null) {
                i2 = SuggestContent.ADAPTER.encodedSizeWithTag(5, suggestContent);
            }
            return i + i2 + suggestList.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public SuggestList redact(SuggestList suggestList) {
            Builder newBuilder = suggestList.newBuilder();
            TextContainer textContainer = newBuilder.title;
            if (textContainer != null) {
                newBuilder.title = TextContainer.ADAPTER.redact(textContainer);
            }
            SuggestContent suggestContent = newBuilder.content;
            if (suggestContent != null) {
                newBuilder.content = SuggestContent.ADAPTER.redact(suggestContent);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public SuggestList(TextContainer textContainer, SuggestContent suggestContent) {
        this(textContainer, suggestContent, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SuggestList)) {
            return false;
        }
        SuggestList suggestList = (SuggestList) obj;
        if (unknownFields().equals(suggestList.unknownFields()) && Internal.equals(this.title, suggestList.title) && Internal.equals(this.content, suggestList.content)) {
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
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        StringBuilder replace = sb.replace(0, 2, "SuggestList{");
        replace.append('}');
        return replace.toString();
    }

    public SuggestList(TextContainer textContainer, SuggestContent suggestContent, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = textContainer;
        this.content = suggestContent;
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
