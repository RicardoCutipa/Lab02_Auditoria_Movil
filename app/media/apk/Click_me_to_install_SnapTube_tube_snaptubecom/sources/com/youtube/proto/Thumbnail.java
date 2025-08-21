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
public final class Thumbnail extends Message<Thumbnail, Builder> {
    public static final ProtoAdapter<Thumbnail> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.Image#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<Image> images;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<Thumbnail, Builder> {
        public List<Image> images = Internal.newMutableList();

        public Builder images(List<Image> list) {
            Internal.checkElementsNotNull(list);
            this.images = list;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public Thumbnail build() {
            return new Thumbnail(this.images, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, Thumbnail.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public Thumbnail decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.images.add(Image.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, Thumbnail thumbnail) {
            Image.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, thumbnail.images);
            protoWriter.writeBytes(thumbnail.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(Thumbnail thumbnail) {
            return Image.ADAPTER.asRepeated().encodedSizeWithTag(1, thumbnail.images) + thumbnail.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public Thumbnail redact(Thumbnail thumbnail) {
            Builder newBuilder = thumbnail.newBuilder();
            Internal.redactElements(newBuilder.images, Image.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public Thumbnail(List<Image> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Thumbnail)) {
            return false;
        }
        Thumbnail thumbnail = (Thumbnail) obj;
        if (unknownFields().equals(thumbnail.unknownFields()) && this.images.equals(thumbnail.images)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int hashCode = (unknownFields().hashCode() * 37) + this.images.hashCode();
            this.hashCode = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.images.isEmpty()) {
            sb.append(", images=");
            sb.append(this.images);
        }
        StringBuilder replace = sb.replace(0, 2, "Thumbnail{");
        replace.append('}');
        return replace.toString();
    }

    public Thumbnail(List<Image> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.images = Internal.immutableCopyOf("images", list);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.images = Internal.copyOf("images", this.images);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
