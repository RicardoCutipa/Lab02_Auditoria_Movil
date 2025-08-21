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
public final class SingleHeroImage extends Message<SingleHeroImage, Builder> {
    public static final ProtoAdapter<SingleHeroImage> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 1)
    public final Thumbnail leftThumbnail;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<SingleHeroImage, Builder> {
        public Thumbnail leftThumbnail;

        public Builder leftThumbnail(Thumbnail thumbnail) {
            this.leftThumbnail = thumbnail;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public SingleHeroImage build() {
            return new SingleHeroImage(this.leftThumbnail, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, SingleHeroImage.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public SingleHeroImage decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.leftThumbnail(Thumbnail.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, SingleHeroImage singleHeroImage) {
            Thumbnail thumbnail = singleHeroImage.leftThumbnail;
            if (thumbnail != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 1, thumbnail);
            }
            protoWriter.writeBytes(singleHeroImage.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(SingleHeroImage singleHeroImage) {
            int i;
            Thumbnail thumbnail = singleHeroImage.leftThumbnail;
            if (thumbnail != null) {
                i = Thumbnail.ADAPTER.encodedSizeWithTag(1, thumbnail);
            } else {
                i = 0;
            }
            return i + singleHeroImage.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public SingleHeroImage redact(SingleHeroImage singleHeroImage) {
            Builder newBuilder = singleHeroImage.newBuilder();
            Thumbnail thumbnail = newBuilder.leftThumbnail;
            if (thumbnail != null) {
                newBuilder.leftThumbnail = Thumbnail.ADAPTER.redact(thumbnail);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public SingleHeroImage(Thumbnail thumbnail) {
        this(thumbnail, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SingleHeroImage)) {
            return false;
        }
        SingleHeroImage singleHeroImage = (SingleHeroImage) obj;
        if (unknownFields().equals(singleHeroImage.unknownFields()) && Internal.equals(this.leftThumbnail, singleHeroImage.leftThumbnail)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Thumbnail thumbnail = this.leftThumbnail;
            if (thumbnail != null) {
                i = thumbnail.hashCode();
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
        if (this.leftThumbnail != null) {
            sb.append(", leftThumbnail=");
            sb.append(this.leftThumbnail);
        }
        StringBuilder replace = sb.replace(0, 2, "SingleHeroImage{");
        replace.append('}');
        return replace.toString();
    }

    public SingleHeroImage(Thumbnail thumbnail, ByteString byteString) {
        super(ADAPTER, byteString);
        this.leftThumbnail = thumbnail;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.leftThumbnail = this.leftThumbnail;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
