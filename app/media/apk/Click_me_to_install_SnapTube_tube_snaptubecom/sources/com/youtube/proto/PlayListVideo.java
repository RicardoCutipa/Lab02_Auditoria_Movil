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
public final class PlayListVideo extends Message<PlayListVideo, Builder> {
    public static final ProtoAdapter<PlayListVideo> ADAPTER = new a();
    public static final String DEFAULT_VIDEOID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 5)
    public final TextContainer author;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 6)
    public final TextContainer lengthText;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 4)
    public final TextContainer order;
    @WireField(adapter = "com.youtube.proto.ImageList#ADAPTER", tag = 2)
    public final ImageList thumbnails;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 3)
    public final TextContainer titleText;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String videoId;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PlayListVideo, Builder> {
        public TextContainer author;
        public TextContainer lengthText;
        public TextContainer order;
        public ImageList thumbnails;
        public TextContainer titleText;
        public String videoId;

        public Builder author(TextContainer textContainer) {
            this.author = textContainer;
            return this;
        }

        public Builder lengthText(TextContainer textContainer) {
            this.lengthText = textContainer;
            return this;
        }

        public Builder order(TextContainer textContainer) {
            this.order = textContainer;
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

        @Override // com.squareup.wire.Message.Builder
        public PlayListVideo build() {
            return new PlayListVideo(this.videoId, this.thumbnails, this.titleText, this.order, this.author, this.lengthText, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlayListVideo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlayListVideo decode(ProtoReader protoReader) {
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
                            builder.order(TextContainer.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.author(TextContainer.ADAPTER.decode(protoReader));
                            break;
                        case 6:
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
        public void encode(ProtoWriter protoWriter, PlayListVideo playListVideo) {
            String str = playListVideo.videoId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            ImageList imageList = playListVideo.thumbnails;
            if (imageList != null) {
                ImageList.ADAPTER.encodeWithTag(protoWriter, 2, imageList);
            }
            TextContainer textContainer = playListVideo.titleText;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 3, textContainer);
            }
            TextContainer textContainer2 = playListVideo.order;
            if (textContainer2 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 4, textContainer2);
            }
            TextContainer textContainer3 = playListVideo.author;
            if (textContainer3 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 5, textContainer3);
            }
            TextContainer textContainer4 = playListVideo.lengthText;
            if (textContainer4 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 6, textContainer4);
            }
            protoWriter.writeBytes(playListVideo.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlayListVideo playListVideo) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            String str = playListVideo.videoId;
            int i6 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            ImageList imageList = playListVideo.thumbnails;
            if (imageList != null) {
                i2 = ImageList.ADAPTER.encodedSizeWithTag(2, imageList);
            } else {
                i2 = 0;
            }
            int i7 = i + i2;
            TextContainer textContainer = playListVideo.titleText;
            if (textContainer != null) {
                i3 = TextContainer.ADAPTER.encodedSizeWithTag(3, textContainer);
            } else {
                i3 = 0;
            }
            int i8 = i7 + i3;
            TextContainer textContainer2 = playListVideo.order;
            if (textContainer2 != null) {
                i4 = TextContainer.ADAPTER.encodedSizeWithTag(4, textContainer2);
            } else {
                i4 = 0;
            }
            int i9 = i8 + i4;
            TextContainer textContainer3 = playListVideo.author;
            if (textContainer3 != null) {
                i5 = TextContainer.ADAPTER.encodedSizeWithTag(5, textContainer3);
            } else {
                i5 = 0;
            }
            int i10 = i9 + i5;
            TextContainer textContainer4 = playListVideo.lengthText;
            if (textContainer4 != null) {
                i6 = TextContainer.ADAPTER.encodedSizeWithTag(6, textContainer4);
            }
            return i10 + i6 + playListVideo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlayListVideo redact(PlayListVideo playListVideo) {
            Builder newBuilder = playListVideo.newBuilder();
            ImageList imageList = newBuilder.thumbnails;
            if (imageList != null) {
                newBuilder.thumbnails = ImageList.ADAPTER.redact(imageList);
            }
            TextContainer textContainer = newBuilder.titleText;
            if (textContainer != null) {
                newBuilder.titleText = TextContainer.ADAPTER.redact(textContainer);
            }
            TextContainer textContainer2 = newBuilder.order;
            if (textContainer2 != null) {
                newBuilder.order = TextContainer.ADAPTER.redact(textContainer2);
            }
            TextContainer textContainer3 = newBuilder.author;
            if (textContainer3 != null) {
                newBuilder.author = TextContainer.ADAPTER.redact(textContainer3);
            }
            TextContainer textContainer4 = newBuilder.lengthText;
            if (textContainer4 != null) {
                newBuilder.lengthText = TextContainer.ADAPTER.redact(textContainer4);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlayListVideo(String str, ImageList imageList, TextContainer textContainer, TextContainer textContainer2, TextContainer textContainer3, TextContainer textContainer4) {
        this(str, imageList, textContainer, textContainer2, textContainer3, textContainer4, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlayListVideo)) {
            return false;
        }
        PlayListVideo playListVideo = (PlayListVideo) obj;
        if (unknownFields().equals(playListVideo.unknownFields()) && Internal.equals(this.videoId, playListVideo.videoId) && Internal.equals(this.thumbnails, playListVideo.thumbnails) && Internal.equals(this.titleText, playListVideo.titleText) && Internal.equals(this.order, playListVideo.order) && Internal.equals(this.author, playListVideo.author) && Internal.equals(this.lengthText, playListVideo.lengthText)) {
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
        int i6 = this.hashCode;
        if (i6 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.videoId;
            int i7 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i8 = (hashCode + i) * 37;
            ImageList imageList = this.thumbnails;
            if (imageList != null) {
                i2 = imageList.hashCode();
            } else {
                i2 = 0;
            }
            int i9 = (i8 + i2) * 37;
            TextContainer textContainer = this.titleText;
            if (textContainer != null) {
                i3 = textContainer.hashCode();
            } else {
                i3 = 0;
            }
            int i10 = (i9 + i3) * 37;
            TextContainer textContainer2 = this.order;
            if (textContainer2 != null) {
                i4 = textContainer2.hashCode();
            } else {
                i4 = 0;
            }
            int i11 = (i10 + i4) * 37;
            TextContainer textContainer3 = this.author;
            if (textContainer3 != null) {
                i5 = textContainer3.hashCode();
            } else {
                i5 = 0;
            }
            int i12 = (i11 + i5) * 37;
            TextContainer textContainer4 = this.lengthText;
            if (textContainer4 != null) {
                i7 = textContainer4.hashCode();
            }
            int i13 = i12 + i7;
            this.hashCode = i13;
            return i13;
        }
        return i6;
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
        if (this.order != null) {
            sb.append(", order=");
            sb.append(this.order);
        }
        if (this.author != null) {
            sb.append(", author=");
            sb.append(this.author);
        }
        if (this.lengthText != null) {
            sb.append(", lengthText=");
            sb.append(this.lengthText);
        }
        StringBuilder replace = sb.replace(0, 2, "PlayListVideo{");
        replace.append('}');
        return replace.toString();
    }

    public PlayListVideo(String str, ImageList imageList, TextContainer textContainer, TextContainer textContainer2, TextContainer textContainer3, TextContainer textContainer4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.videoId = str;
        this.thumbnails = imageList;
        this.titleText = textContainer;
        this.order = textContainer2;
        this.author = textContainer3;
        this.lengthText = textContainer4;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.videoId = this.videoId;
        builder.thumbnails = this.thumbnails;
        builder.titleText = this.titleText;
        builder.order = this.order;
        builder.author = this.author;
        builder.lengthText = this.lengthText;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
