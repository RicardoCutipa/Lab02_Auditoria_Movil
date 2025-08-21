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
public final class GridVideoRender extends Message<GridVideoRender, Builder> {
    public static final ProtoAdapter<GridVideoRender> ADAPTER = new a();
    public static final String DEFAULT_VIDEOID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.AuthorRender#ADAPTER", tag = 4)
    public final AuthorRender author;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 7)
    public final TextContainer lengthText;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 5)
    public final TextContainer publishedTimeText;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 2)
    public final Thumbnail thumbnail;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 3)
    public final TextContainer title;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String videoId;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 6)
    public final TextContainer viewCountText;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<GridVideoRender, Builder> {
        public AuthorRender author;
        public TextContainer lengthText;
        public TextContainer publishedTimeText;
        public Thumbnail thumbnail;
        public TextContainer title;
        public String videoId;
        public TextContainer viewCountText;

        public Builder author(AuthorRender authorRender) {
            this.author = authorRender;
            return this;
        }

        public Builder lengthText(TextContainer textContainer) {
            this.lengthText = textContainer;
            return this;
        }

        public Builder publishedTimeText(TextContainer textContainer) {
            this.publishedTimeText = textContainer;
            return this;
        }

        public Builder thumbnail(Thumbnail thumbnail) {
            this.thumbnail = thumbnail;
            return this;
        }

        public Builder title(TextContainer textContainer) {
            this.title = textContainer;
            return this;
        }

        public Builder videoId(String str) {
            this.videoId = str;
            return this;
        }

        public Builder viewCountText(TextContainer textContainer) {
            this.viewCountText = textContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public GridVideoRender build() {
            return new GridVideoRender(this.videoId, this.thumbnail, this.title, this.author, this.publishedTimeText, this.viewCountText, this.lengthText, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, GridVideoRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public GridVideoRender decode(ProtoReader protoReader) {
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
                            builder.thumbnail(Thumbnail.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.title(TextContainer.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.author(AuthorRender.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.publishedTimeText(TextContainer.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.viewCountText(TextContainer.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GridVideoRender gridVideoRender) {
            String str = gridVideoRender.videoId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            Thumbnail thumbnail = gridVideoRender.thumbnail;
            if (thumbnail != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 2, thumbnail);
            }
            TextContainer textContainer = gridVideoRender.title;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 3, textContainer);
            }
            AuthorRender authorRender = gridVideoRender.author;
            if (authorRender != null) {
                AuthorRender.ADAPTER.encodeWithTag(protoWriter, 4, authorRender);
            }
            TextContainer textContainer2 = gridVideoRender.publishedTimeText;
            if (textContainer2 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 5, textContainer2);
            }
            TextContainer textContainer3 = gridVideoRender.viewCountText;
            if (textContainer3 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 6, textContainer3);
            }
            TextContainer textContainer4 = gridVideoRender.lengthText;
            if (textContainer4 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 7, textContainer4);
            }
            protoWriter.writeBytes(gridVideoRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(GridVideoRender gridVideoRender) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            String str = gridVideoRender.videoId;
            int i7 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            Thumbnail thumbnail = gridVideoRender.thumbnail;
            if (thumbnail != null) {
                i2 = Thumbnail.ADAPTER.encodedSizeWithTag(2, thumbnail);
            } else {
                i2 = 0;
            }
            int i8 = i + i2;
            TextContainer textContainer = gridVideoRender.title;
            if (textContainer != null) {
                i3 = TextContainer.ADAPTER.encodedSizeWithTag(3, textContainer);
            } else {
                i3 = 0;
            }
            int i9 = i8 + i3;
            AuthorRender authorRender = gridVideoRender.author;
            if (authorRender != null) {
                i4 = AuthorRender.ADAPTER.encodedSizeWithTag(4, authorRender);
            } else {
                i4 = 0;
            }
            int i10 = i9 + i4;
            TextContainer textContainer2 = gridVideoRender.publishedTimeText;
            if (textContainer2 != null) {
                i5 = TextContainer.ADAPTER.encodedSizeWithTag(5, textContainer2);
            } else {
                i5 = 0;
            }
            int i11 = i10 + i5;
            TextContainer textContainer3 = gridVideoRender.viewCountText;
            if (textContainer3 != null) {
                i6 = TextContainer.ADAPTER.encodedSizeWithTag(6, textContainer3);
            } else {
                i6 = 0;
            }
            int i12 = i11 + i6;
            TextContainer textContainer4 = gridVideoRender.lengthText;
            if (textContainer4 != null) {
                i7 = TextContainer.ADAPTER.encodedSizeWithTag(7, textContainer4);
            }
            return i12 + i7 + gridVideoRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public GridVideoRender redact(GridVideoRender gridVideoRender) {
            Builder newBuilder = gridVideoRender.newBuilder();
            Thumbnail thumbnail = newBuilder.thumbnail;
            if (thumbnail != null) {
                newBuilder.thumbnail = Thumbnail.ADAPTER.redact(thumbnail);
            }
            TextContainer textContainer = newBuilder.title;
            if (textContainer != null) {
                newBuilder.title = TextContainer.ADAPTER.redact(textContainer);
            }
            AuthorRender authorRender = newBuilder.author;
            if (authorRender != null) {
                newBuilder.author = AuthorRender.ADAPTER.redact(authorRender);
            }
            TextContainer textContainer2 = newBuilder.publishedTimeText;
            if (textContainer2 != null) {
                newBuilder.publishedTimeText = TextContainer.ADAPTER.redact(textContainer2);
            }
            TextContainer textContainer3 = newBuilder.viewCountText;
            if (textContainer3 != null) {
                newBuilder.viewCountText = TextContainer.ADAPTER.redact(textContainer3);
            }
            TextContainer textContainer4 = newBuilder.lengthText;
            if (textContainer4 != null) {
                newBuilder.lengthText = TextContainer.ADAPTER.redact(textContainer4);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public GridVideoRender(String str, Thumbnail thumbnail, TextContainer textContainer, AuthorRender authorRender, TextContainer textContainer2, TextContainer textContainer3, TextContainer textContainer4) {
        this(str, thumbnail, textContainer, authorRender, textContainer2, textContainer3, textContainer4, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GridVideoRender)) {
            return false;
        }
        GridVideoRender gridVideoRender = (GridVideoRender) obj;
        if (unknownFields().equals(gridVideoRender.unknownFields()) && Internal.equals(this.videoId, gridVideoRender.videoId) && Internal.equals(this.thumbnail, gridVideoRender.thumbnail) && Internal.equals(this.title, gridVideoRender.title) && Internal.equals(this.author, gridVideoRender.author) && Internal.equals(this.publishedTimeText, gridVideoRender.publishedTimeText) && Internal.equals(this.viewCountText, gridVideoRender.viewCountText) && Internal.equals(this.lengthText, gridVideoRender.lengthText)) {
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
            Thumbnail thumbnail = this.thumbnail;
            if (thumbnail != null) {
                i2 = thumbnail.hashCode();
            } else {
                i2 = 0;
            }
            int i10 = (i9 + i2) * 37;
            TextContainer textContainer = this.title;
            if (textContainer != null) {
                i3 = textContainer.hashCode();
            } else {
                i3 = 0;
            }
            int i11 = (i10 + i3) * 37;
            AuthorRender authorRender = this.author;
            if (authorRender != null) {
                i4 = authorRender.hashCode();
            } else {
                i4 = 0;
            }
            int i12 = (i11 + i4) * 37;
            TextContainer textContainer2 = this.publishedTimeText;
            if (textContainer2 != null) {
                i5 = textContainer2.hashCode();
            } else {
                i5 = 0;
            }
            int i13 = (i12 + i5) * 37;
            TextContainer textContainer3 = this.viewCountText;
            if (textContainer3 != null) {
                i6 = textContainer3.hashCode();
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
        if (this.thumbnail != null) {
            sb.append(", thumbnail=");
            sb.append(this.thumbnail);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.author != null) {
            sb.append(", author=");
            sb.append(this.author);
        }
        if (this.publishedTimeText != null) {
            sb.append(", publishedTimeText=");
            sb.append(this.publishedTimeText);
        }
        if (this.viewCountText != null) {
            sb.append(", viewCountText=");
            sb.append(this.viewCountText);
        }
        if (this.lengthText != null) {
            sb.append(", lengthText=");
            sb.append(this.lengthText);
        }
        StringBuilder replace = sb.replace(0, 2, "GridVideoRender{");
        replace.append('}');
        return replace.toString();
    }

    public GridVideoRender(String str, Thumbnail thumbnail, TextContainer textContainer, AuthorRender authorRender, TextContainer textContainer2, TextContainer textContainer3, TextContainer textContainer4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.videoId = str;
        this.thumbnail = thumbnail;
        this.title = textContainer;
        this.author = authorRender;
        this.publishedTimeText = textContainer2;
        this.viewCountText = textContainer3;
        this.lengthText = textContainer4;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.videoId = this.videoId;
        builder.thumbnail = this.thumbnail;
        builder.title = this.title;
        builder.author = this.author;
        builder.publishedTimeText = this.publishedTimeText;
        builder.viewCountText = this.viewCountText;
        builder.lengthText = this.lengthText;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
