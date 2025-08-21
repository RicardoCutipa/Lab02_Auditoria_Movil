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
public final class Suggestion extends Message<Suggestion, Builder> {
    public static final ProtoAdapter<Suggestion> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 2)
    public final TextContainer query;
    @WireField(adapter = "com.youtube.proto.ImageList#ADAPTER", tag = 1)
    public final ImageList thumbnails;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<Suggestion, Builder> {
        public TextContainer query;
        public ImageList thumbnails;

        public Builder query(TextContainer textContainer) {
            this.query = textContainer;
            return this;
        }

        public Builder thumbnails(ImageList imageList) {
            this.thumbnails = imageList;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public Suggestion build() {
            return new Suggestion(this.query, this.thumbnails, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, Suggestion.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public Suggestion decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.query(TextContainer.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.thumbnails(ImageList.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, Suggestion suggestion) {
            TextContainer textContainer = suggestion.query;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 2, textContainer);
            }
            ImageList imageList = suggestion.thumbnails;
            if (imageList != null) {
                ImageList.ADAPTER.encodeWithTag(protoWriter, 1, imageList);
            }
            protoWriter.writeBytes(suggestion.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(Suggestion suggestion) {
            int i;
            TextContainer textContainer = suggestion.query;
            int i2 = 0;
            if (textContainer != null) {
                i = TextContainer.ADAPTER.encodedSizeWithTag(2, textContainer);
            } else {
                i = 0;
            }
            ImageList imageList = suggestion.thumbnails;
            if (imageList != null) {
                i2 = ImageList.ADAPTER.encodedSizeWithTag(1, imageList);
            }
            return i + i2 + suggestion.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public Suggestion redact(Suggestion suggestion) {
            Builder newBuilder = suggestion.newBuilder();
            TextContainer textContainer = newBuilder.query;
            if (textContainer != null) {
                newBuilder.query = TextContainer.ADAPTER.redact(textContainer);
            }
            ImageList imageList = newBuilder.thumbnails;
            if (imageList != null) {
                newBuilder.thumbnails = ImageList.ADAPTER.redact(imageList);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public Suggestion(TextContainer textContainer, ImageList imageList) {
        this(textContainer, imageList, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Suggestion)) {
            return false;
        }
        Suggestion suggestion = (Suggestion) obj;
        if (unknownFields().equals(suggestion.unknownFields()) && Internal.equals(this.query, suggestion.query) && Internal.equals(this.thumbnails, suggestion.thumbnails)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            TextContainer textContainer = this.query;
            int i3 = 0;
            if (textContainer != null) {
                i = textContainer.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            ImageList imageList = this.thumbnails;
            if (imageList != null) {
                i3 = imageList.hashCode();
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
        if (this.query != null) {
            sb.append(", query=");
            sb.append(this.query);
        }
        if (this.thumbnails != null) {
            sb.append(", thumbnails=");
            sb.append(this.thumbnails);
        }
        StringBuilder replace = sb.replace(0, 2, "Suggestion{");
        replace.append('}');
        return replace.toString();
    }

    public Suggestion(TextContainer textContainer, ImageList imageList, ByteString byteString) {
        super(ADAPTER, byteString);
        this.query = textContainer;
        this.thumbnails = imageList;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.query = this.query;
        builder.thumbnails = this.thumbnails;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
