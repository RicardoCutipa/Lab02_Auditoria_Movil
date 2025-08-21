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
public final class CollageHeroImage extends Message<CollageHeroImage, Builder> {
    public static final ProtoAdapter<CollageHeroImage> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 3)
    public final Thumbnail bottomRightThumbnail;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 1)
    public final Thumbnail leftThumbnail;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 2)
    public final Thumbnail topRightThumbnail;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<CollageHeroImage, Builder> {
        public Thumbnail bottomRightThumbnail;
        public Thumbnail leftThumbnail;
        public Thumbnail topRightThumbnail;

        public Builder bottomRightThumbnail(Thumbnail thumbnail) {
            this.bottomRightThumbnail = thumbnail;
            return this;
        }

        public Builder leftThumbnail(Thumbnail thumbnail) {
            this.leftThumbnail = thumbnail;
            return this;
        }

        public Builder topRightThumbnail(Thumbnail thumbnail) {
            this.topRightThumbnail = thumbnail;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public CollageHeroImage build() {
            return new CollageHeroImage(this.leftThumbnail, this.topRightThumbnail, this.bottomRightThumbnail, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, CollageHeroImage.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public CollageHeroImage decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.bottomRightThumbnail(Thumbnail.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.topRightThumbnail(Thumbnail.ADAPTER.decode(protoReader));
                        }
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
        public void encode(ProtoWriter protoWriter, CollageHeroImage collageHeroImage) {
            Thumbnail thumbnail = collageHeroImage.leftThumbnail;
            if (thumbnail != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 1, thumbnail);
            }
            Thumbnail thumbnail2 = collageHeroImage.topRightThumbnail;
            if (thumbnail2 != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 2, thumbnail2);
            }
            Thumbnail thumbnail3 = collageHeroImage.bottomRightThumbnail;
            if (thumbnail3 != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 3, thumbnail3);
            }
            protoWriter.writeBytes(collageHeroImage.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(CollageHeroImage collageHeroImage) {
            int i;
            int i2;
            Thumbnail thumbnail = collageHeroImage.leftThumbnail;
            int i3 = 0;
            if (thumbnail != null) {
                i = Thumbnail.ADAPTER.encodedSizeWithTag(1, thumbnail);
            } else {
                i = 0;
            }
            Thumbnail thumbnail2 = collageHeroImage.topRightThumbnail;
            if (thumbnail2 != null) {
                i2 = Thumbnail.ADAPTER.encodedSizeWithTag(2, thumbnail2);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            Thumbnail thumbnail3 = collageHeroImage.bottomRightThumbnail;
            if (thumbnail3 != null) {
                i3 = Thumbnail.ADAPTER.encodedSizeWithTag(3, thumbnail3);
            }
            return i4 + i3 + collageHeroImage.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public CollageHeroImage redact(CollageHeroImage collageHeroImage) {
            Builder newBuilder = collageHeroImage.newBuilder();
            Thumbnail thumbnail = newBuilder.leftThumbnail;
            if (thumbnail != null) {
                newBuilder.leftThumbnail = Thumbnail.ADAPTER.redact(thumbnail);
            }
            Thumbnail thumbnail2 = newBuilder.topRightThumbnail;
            if (thumbnail2 != null) {
                newBuilder.topRightThumbnail = Thumbnail.ADAPTER.redact(thumbnail2);
            }
            Thumbnail thumbnail3 = newBuilder.bottomRightThumbnail;
            if (thumbnail3 != null) {
                newBuilder.bottomRightThumbnail = Thumbnail.ADAPTER.redact(thumbnail3);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public CollageHeroImage(Thumbnail thumbnail, Thumbnail thumbnail2, Thumbnail thumbnail3) {
        this(thumbnail, thumbnail2, thumbnail3, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CollageHeroImage)) {
            return false;
        }
        CollageHeroImage collageHeroImage = (CollageHeroImage) obj;
        if (unknownFields().equals(collageHeroImage.unknownFields()) && Internal.equals(this.leftThumbnail, collageHeroImage.leftThumbnail) && Internal.equals(this.topRightThumbnail, collageHeroImage.topRightThumbnail) && Internal.equals(this.bottomRightThumbnail, collageHeroImage.bottomRightThumbnail)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3 = this.hashCode;
        if (i3 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Thumbnail thumbnail = this.leftThumbnail;
            int i4 = 0;
            if (thumbnail != null) {
                i = thumbnail.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            Thumbnail thumbnail2 = this.topRightThumbnail;
            if (thumbnail2 != null) {
                i2 = thumbnail2.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            Thumbnail thumbnail3 = this.bottomRightThumbnail;
            if (thumbnail3 != null) {
                i4 = thumbnail3.hashCode();
            }
            int i7 = i6 + i4;
            this.hashCode = i7;
            return i7;
        }
        return i3;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.leftThumbnail != null) {
            sb.append(", leftThumbnail=");
            sb.append(this.leftThumbnail);
        }
        if (this.topRightThumbnail != null) {
            sb.append(", topRightThumbnail=");
            sb.append(this.topRightThumbnail);
        }
        if (this.bottomRightThumbnail != null) {
            sb.append(", bottomRightThumbnail=");
            sb.append(this.bottomRightThumbnail);
        }
        StringBuilder replace = sb.replace(0, 2, "CollageHeroImage{");
        replace.append('}');
        return replace.toString();
    }

    public CollageHeroImage(Thumbnail thumbnail, Thumbnail thumbnail2, Thumbnail thumbnail3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.leftThumbnail = thumbnail;
        this.topRightThumbnail = thumbnail2;
        this.bottomRightThumbnail = thumbnail3;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.leftThumbnail = this.leftThumbnail;
        builder.topRightThumbnail = this.topRightThumbnail;
        builder.bottomRightThumbnail = this.bottomRightThumbnail;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
