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
public final class GridPlaylistRender extends Message<GridPlaylistRender, Builder> {
    public static final ProtoAdapter<GridPlaylistRender> ADAPTER = new a();
    public static final String DEFAULT_PLAYLISTID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.AuthorRender#ADAPTER", tag = 3)
    public final AuthorRender author;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String playlistId;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 8)
    public final TextContainer publishedTimeText;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 2)
    public final Thumbnail thumbnail;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 9)
    public final TextContainer videoCountShortText;
    @WireField(adapter = "com.youtube.proto.TextsContainer#ADAPTER", tag = 5)
    public final TextsContainer videoCountText;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<GridPlaylistRender, Builder> {
        public AuthorRender author;
        public String playlistId;
        public TextContainer publishedTimeText;
        public Thumbnail thumbnail;
        public TextContainer videoCountShortText;
        public TextsContainer videoCountText;

        public Builder author(AuthorRender authorRender) {
            this.author = authorRender;
            return this;
        }

        public Builder playlistId(String str) {
            this.playlistId = str;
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

        public Builder videoCountShortText(TextContainer textContainer) {
            this.videoCountShortText = textContainer;
            return this;
        }

        public Builder videoCountText(TextsContainer textsContainer) {
            this.videoCountText = textsContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public GridPlaylistRender build() {
            return new GridPlaylistRender(this.playlistId, this.thumbnail, this.author, this.videoCountText, this.publishedTimeText, this.videoCountShortText, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, GridPlaylistRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public GridPlaylistRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                if (nextTag != 5) {
                                    if (nextTag != 8) {
                                        if (nextTag != 9) {
                                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        } else {
                                            builder.videoCountShortText(TextContainer.ADAPTER.decode(protoReader));
                                        }
                                    } else {
                                        builder.publishedTimeText(TextContainer.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.videoCountText(TextsContainer.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.author(AuthorRender.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.thumbnail(Thumbnail.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.playlistId(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, GridPlaylistRender gridPlaylistRender) {
            String str = gridPlaylistRender.playlistId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            Thumbnail thumbnail = gridPlaylistRender.thumbnail;
            if (thumbnail != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 2, thumbnail);
            }
            AuthorRender authorRender = gridPlaylistRender.author;
            if (authorRender != null) {
                AuthorRender.ADAPTER.encodeWithTag(protoWriter, 3, authorRender);
            }
            TextsContainer textsContainer = gridPlaylistRender.videoCountText;
            if (textsContainer != null) {
                TextsContainer.ADAPTER.encodeWithTag(protoWriter, 5, textsContainer);
            }
            TextContainer textContainer = gridPlaylistRender.publishedTimeText;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 8, textContainer);
            }
            TextContainer textContainer2 = gridPlaylistRender.videoCountShortText;
            if (textContainer2 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 9, textContainer2);
            }
            protoWriter.writeBytes(gridPlaylistRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(GridPlaylistRender gridPlaylistRender) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            String str = gridPlaylistRender.playlistId;
            int i6 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            Thumbnail thumbnail = gridPlaylistRender.thumbnail;
            if (thumbnail != null) {
                i2 = Thumbnail.ADAPTER.encodedSizeWithTag(2, thumbnail);
            } else {
                i2 = 0;
            }
            int i7 = i + i2;
            AuthorRender authorRender = gridPlaylistRender.author;
            if (authorRender != null) {
                i3 = AuthorRender.ADAPTER.encodedSizeWithTag(3, authorRender);
            } else {
                i3 = 0;
            }
            int i8 = i7 + i3;
            TextsContainer textsContainer = gridPlaylistRender.videoCountText;
            if (textsContainer != null) {
                i4 = TextsContainer.ADAPTER.encodedSizeWithTag(5, textsContainer);
            } else {
                i4 = 0;
            }
            int i9 = i8 + i4;
            TextContainer textContainer = gridPlaylistRender.publishedTimeText;
            if (textContainer != null) {
                i5 = TextContainer.ADAPTER.encodedSizeWithTag(8, textContainer);
            } else {
                i5 = 0;
            }
            int i10 = i9 + i5;
            TextContainer textContainer2 = gridPlaylistRender.videoCountShortText;
            if (textContainer2 != null) {
                i6 = TextContainer.ADAPTER.encodedSizeWithTag(9, textContainer2);
            }
            return i10 + i6 + gridPlaylistRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public GridPlaylistRender redact(GridPlaylistRender gridPlaylistRender) {
            Builder newBuilder = gridPlaylistRender.newBuilder();
            Thumbnail thumbnail = newBuilder.thumbnail;
            if (thumbnail != null) {
                newBuilder.thumbnail = Thumbnail.ADAPTER.redact(thumbnail);
            }
            AuthorRender authorRender = newBuilder.author;
            if (authorRender != null) {
                newBuilder.author = AuthorRender.ADAPTER.redact(authorRender);
            }
            TextsContainer textsContainer = newBuilder.videoCountText;
            if (textsContainer != null) {
                newBuilder.videoCountText = TextsContainer.ADAPTER.redact(textsContainer);
            }
            TextContainer textContainer = newBuilder.publishedTimeText;
            if (textContainer != null) {
                newBuilder.publishedTimeText = TextContainer.ADAPTER.redact(textContainer);
            }
            TextContainer textContainer2 = newBuilder.videoCountShortText;
            if (textContainer2 != null) {
                newBuilder.videoCountShortText = TextContainer.ADAPTER.redact(textContainer2);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public GridPlaylistRender(String str, Thumbnail thumbnail, AuthorRender authorRender, TextsContainer textsContainer, TextContainer textContainer, TextContainer textContainer2) {
        this(str, thumbnail, authorRender, textsContainer, textContainer, textContainer2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GridPlaylistRender)) {
            return false;
        }
        GridPlaylistRender gridPlaylistRender = (GridPlaylistRender) obj;
        if (unknownFields().equals(gridPlaylistRender.unknownFields()) && Internal.equals(this.playlistId, gridPlaylistRender.playlistId) && Internal.equals(this.thumbnail, gridPlaylistRender.thumbnail) && Internal.equals(this.author, gridPlaylistRender.author) && Internal.equals(this.videoCountText, gridPlaylistRender.videoCountText) && Internal.equals(this.publishedTimeText, gridPlaylistRender.publishedTimeText) && Internal.equals(this.videoCountShortText, gridPlaylistRender.videoCountShortText)) {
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
            String str = this.playlistId;
            int i7 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i8 = (hashCode + i) * 37;
            Thumbnail thumbnail = this.thumbnail;
            if (thumbnail != null) {
                i2 = thumbnail.hashCode();
            } else {
                i2 = 0;
            }
            int i9 = (i8 + i2) * 37;
            AuthorRender authorRender = this.author;
            if (authorRender != null) {
                i3 = authorRender.hashCode();
            } else {
                i3 = 0;
            }
            int i10 = (i9 + i3) * 37;
            TextsContainer textsContainer = this.videoCountText;
            if (textsContainer != null) {
                i4 = textsContainer.hashCode();
            } else {
                i4 = 0;
            }
            int i11 = (i10 + i4) * 37;
            TextContainer textContainer = this.publishedTimeText;
            if (textContainer != null) {
                i5 = textContainer.hashCode();
            } else {
                i5 = 0;
            }
            int i12 = (i11 + i5) * 37;
            TextContainer textContainer2 = this.videoCountShortText;
            if (textContainer2 != null) {
                i7 = textContainer2.hashCode();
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
        if (this.playlistId != null) {
            sb.append(", playlistId=");
            sb.append(this.playlistId);
        }
        if (this.thumbnail != null) {
            sb.append(", thumbnail=");
            sb.append(this.thumbnail);
        }
        if (this.author != null) {
            sb.append(", author=");
            sb.append(this.author);
        }
        if (this.videoCountText != null) {
            sb.append(", videoCountText=");
            sb.append(this.videoCountText);
        }
        if (this.publishedTimeText != null) {
            sb.append(", publishedTimeText=");
            sb.append(this.publishedTimeText);
        }
        if (this.videoCountShortText != null) {
            sb.append(", videoCountShortText=");
            sb.append(this.videoCountShortText);
        }
        StringBuilder replace = sb.replace(0, 2, "GridPlaylistRender{");
        replace.append('}');
        return replace.toString();
    }

    public GridPlaylistRender(String str, Thumbnail thumbnail, AuthorRender authorRender, TextsContainer textsContainer, TextContainer textContainer, TextContainer textContainer2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.playlistId = str;
        this.thumbnail = thumbnail;
        this.author = authorRender;
        this.videoCountText = textsContainer;
        this.publishedTimeText = textContainer;
        this.videoCountShortText = textContainer2;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.playlistId = this.playlistId;
        builder.thumbnail = this.thumbnail;
        builder.author = this.author;
        builder.videoCountText = this.videoCountText;
        builder.publishedTimeText = this.publishedTimeText;
        builder.videoCountShortText = this.videoCountShortText;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
