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
public final class ImageList extends Message<ImageList, Builder> {
    public static final ProtoAdapter<ImageList> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.Image#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<Image> images;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ImageList, Builder> {
        public List<Image> images = Internal.newMutableList();

        public Builder images(List<Image> list) {
            Internal.checkElementsNotNull(list);
            this.images = list;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ImageList build() {
            return new ImageList(this.images, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ImageList.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ImageList decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, ImageList imageList) {
            Image.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, imageList.images);
            protoWriter.writeBytes(imageList.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ImageList imageList) {
            return Image.ADAPTER.asRepeated().encodedSizeWithTag(1, imageList.images) + imageList.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ImageList redact(ImageList imageList) {
            Builder newBuilder = imageList.newBuilder();
            Internal.redactElements(newBuilder.images, Image.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ImageList(List<Image> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageList)) {
            return false;
        }
        ImageList imageList = (ImageList) obj;
        if (unknownFields().equals(imageList.unknownFields()) && this.images.equals(imageList.images)) {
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
        StringBuilder replace = sb.replace(0, 2, "ImageList{");
        replace.append('}');
        return replace.toString();
    }

    public ImageList(List<Image> list, ByteString byteString) {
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
