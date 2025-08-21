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
public final class Video extends Message<Video, Builder> {
    public static final ProtoAdapter<Video> ADAPTER = new a();
    public static final String DEFAULT_VIDEOID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 4)
    public final TextContainer descriptionText;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 7)
    public final TextContainer lengthText;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 5)
    public final TextContainer publishTimeText;
    @WireField(adapter = "com.youtube.proto.ImageList#ADAPTER", tag = 2)
    public final ImageList thumbnails;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 3)
    public final TextContainer titleText;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String videoId;
    @WireField(adapter = "com.youtube.proto.TextsContainer#ADAPTER", tag = 6)
    public final TextsContainer viewCountText;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<Video, Builder> {
        public TextContainer descriptionText;
        public TextContainer lengthText;
        public TextContainer publishTimeText;
        public ImageList thumbnails;
        public TextContainer titleText;
        public String videoId;
        public TextsContainer viewCountText;

        public Builder descriptionText(TextContainer textContainer) {
            this.descriptionText = textContainer;
            return this;
        }

        public Builder lengthText(TextContainer textContainer) {
            this.lengthText = textContainer;
            return this;
        }

        public Builder publishTimeText(TextContainer textContainer) {
            this.publishTimeText = textContainer;
            return this;
        }

        public Builder thumbnails(ImageList imageList) {
            this.thumbnails = imageList;
            return this;
        }

        public Builder titleText(TextContainer textContainer) {
            this.titleText = textContainer;
            return this;
        }

        public Builder videoId(String str) {
            this.videoId = str;
            return this;
        }

        public Builder viewCountText(TextsContainer textsContainer) {
            this.viewCountText = textsContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public Video build() {
            return new Video(this.videoId, this.thumbnails, this.titleText, this.descriptionText, this.publishTimeText, this.viewCountText, this.lengthText, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, Video.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public Video decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 1:
                            builder.videoId(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.thumbnails(ImageList.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.titleText(TextContainer.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.descriptionText(TextContainer.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.publishTimeText(TextContainer.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.viewCountText(TextsContainer.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.lengthText(TextContainer.ADAPTER.decode(protoReader));
                            break;
                        default:
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, Video video) {
            String str = video.videoId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            ImageList imageList = video.thumbnails;
            if (imageList != null) {
                ImageList.ADAPTER.encodeWithTag(protoWriter, 2, imageList);
            }
            TextContainer textContainer = video.titleText;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 3, textContainer);
            }
            TextContainer textContainer2 = video.descriptionText;
            if (textContainer2 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 4, textContainer2);
            }
            TextContainer textContainer3 = video.publishTimeText;
            if (textContainer3 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 5, textContainer3);
            }
            TextsContainer textsContainer = video.viewCountText;
            if (textsContainer != null) {
                TextsContainer.ADAPTER.encodeWithTag(protoWriter, 6, textsContainer);
            }
            TextContainer textContainer4 = video.lengthText;
            if (textContainer4 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 7, textContainer4);
            }
            protoWriter.writeBytes(video.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(Video video) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            String str = video.videoId;
            int i7 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            ImageList imageList = video.thumbnails;
            if (imageList != null) {
                i2 = ImageList.ADAPTER.encodedSizeWithTag(2, imageList);
            } else {
                i2 = 0;
            }
            int i8 = i + i2;
            TextContainer textContainer = video.titleText;
            if (textContainer != null) {
                i3 = TextContainer.ADAPTER.encodedSizeWithTag(3, textContainer);
            } else {
                i3 = 0;
            }
            int i9 = i8 + i3;
            TextContainer textContainer2 = video.descriptionText;
            if (textContainer2 != null) {
                i4 = TextContainer.ADAPTER.encodedSizeWithTag(4, textContainer2);
            } else {
                i4 = 0;
            }
            int i10 = i9 + i4;
            TextContainer textContainer3 = video.publishTimeText;
            if (textContainer3 != null) {
                i5 = TextContainer.ADAPTER.encodedSizeWithTag(5, textContainer3);
            } else {
                i5 = 0;
            }
            int i11 = i10 + i5;
            TextsContainer textsContainer = video.viewCountText;
            if (textsContainer != null) {
                i6 = TextsContainer.ADAPTER.encodedSizeWithTag(6, textsContainer);
            } else {
                i6 = 0;
            }
            int i12 = i11 + i6;
            TextContainer textContainer4 = video.lengthText;
            if (textContainer4 != null) {
                i7 = TextContainer.ADAPTER.encodedSizeWithTag(7, textContainer4);
            }
            return i12 + i7 + video.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public Video redact(Video video) {
            Builder newBuilder = video.newBuilder();
            ImageList imageList = newBuilder.thumbnails;
            if (imageList != null) {
                newBuilder.thumbnails = ImageList.ADAPTER.redact(imageList);
            }
            TextContainer textContainer = newBuilder.titleText;
            if (textContainer != null) {
                newBuilder.titleText = TextContainer.ADAPTER.redact(textContainer);
            }
            TextContainer textContainer2 = newBuilder.descriptionText;
            if (textContainer2 != null) {
                newBuilder.descriptionText = TextContainer.ADAPTER.redact(textContainer2);
            }
            TextContainer textContainer3 = newBuilder.publishTimeText;
            if (textContainer3 != null) {
                newBuilder.publishTimeText = TextContainer.ADAPTER.redact(textContainer3);
            }
            TextsContainer textsContainer = newBuilder.viewCountText;
            if (textsContainer != null) {
                newBuilder.viewCountText = TextsContainer.ADAPTER.redact(textsContainer);
            }
            TextContainer textContainer4 = newBuilder.lengthText;
            if (textContainer4 != null) {
                newBuilder.lengthText = TextContainer.ADAPTER.redact(textContainer4);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public Video(String str, ImageList imageList, TextContainer textContainer, TextContainer textContainer2, TextContainer textContainer3, TextsContainer textsContainer, TextContainer textContainer4) {
        this(str, imageList, textContainer, textContainer2, textContainer3, textsContainer, textContainer4, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Video)) {
            return false;
        }
        Video video = (Video) obj;
        if (unknownFields().equals(video.unknownFields()) && Internal.equals(this.videoId, video.videoId) && Internal.equals(this.thumbnails, video.thumbnails) && Internal.equals(this.titleText, video.titleText) && Internal.equals(this.descriptionText, video.descriptionText) && Internal.equals(this.publishTimeText, video.publishTimeText) && Internal.equals(this.viewCountText, video.viewCountText) && Internal.equals(this.lengthText, video.lengthText)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = this.hashCode;
        if (i7 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.videoId;
            int i8 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i9 = (hashCode + i) * 37;
            ImageList imageList = this.thumbnails;
            if (imageList != null) {
                i2 = imageList.hashCode();
            } else {
                i2 = 0;
            }
            int i10 = (i9 + i2) * 37;
            TextContainer textContainer = this.titleText;
            if (textContainer != null) {
                i3 = textContainer.hashCode();
            } else {
                i3 = 0;
            }
            int i11 = (i10 + i3) * 37;
            TextContainer textContainer2 = this.descriptionText;
            if (textContainer2 != null) {
                i4 = textContainer2.hashCode();
            } else {
                i4 = 0;
            }
            int i12 = (i11 + i4) * 37;
            TextContainer textContainer3 = this.publishTimeText;
            if (textContainer3 != null) {
                i5 = textContainer3.hashCode();
            } else {
                i5 = 0;
            }
            int i13 = (i12 + i5) * 37;
            TextsContainer textsContainer = this.viewCountText;
            if (textsContainer != null) {
                i6 = textsContainer.hashCode();
            } else {
                i6 = 0;
            }
            int i14 = (i13 + i6) * 37;
            TextContainer textContainer4 = this.lengthText;
            if (textContainer4 != null) {
                i8 = textContainer4.hashCode();
            }
            int i15 = i14 + i8;
            this.hashCode = i15;
            return i15;
        }
        return i7;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.videoId != null) {
            sb.append(", videoId=");
            sb.append(this.videoId);
        }
        if (this.thumbnails != null) {
            sb.append(", thumbnails=");
            sb.append(this.thumbnails);
        }
        if (this.titleText != null) {
            sb.append(", titleText=");
            sb.append(this.titleText);
        }
        if (this.descriptionText != null) {
            sb.append(", descriptionText=");
            sb.append(this.descriptionText);
        }
        if (this.publishTimeText != null) {
            sb.append(", publishTimeText=");
            sb.append(this.publishTimeText);
        }
        if (this.viewCountText != null) {
            sb.append(", viewCountText=");
            sb.append(this.viewCountText);
        }
        if (this.lengthText != null) {
            sb.append(", lengthText=");
            sb.append(this.lengthText);
        }
        StringBuilder replace = sb.replace(0, 2, "Video{");
        replace.append('}');
        return replace.toString();
    }

    public Video(String str, ImageList imageList, TextContainer textContainer, TextContainer textContainer2, TextContainer textContainer3, TextsContainer textsContainer, TextContainer textContainer4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.videoId = str;
        this.thumbnails = imageList;
        this.titleText = textContainer;
        this.descriptionText = textContainer2;
        this.publishTimeText = textContainer3;
        this.viewCountText = textsContainer;
        this.lengthText = textContainer4;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.videoId = this.videoId;
        builder.thumbnails = this.thumbnails;
        builder.titleText = this.titleText;
        builder.descriptionText = this.descriptionText;
        builder.publishTimeText = this.publishTimeText;
        builder.viewCountText = this.viewCountText;
        builder.lengthText = this.lengthText;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
