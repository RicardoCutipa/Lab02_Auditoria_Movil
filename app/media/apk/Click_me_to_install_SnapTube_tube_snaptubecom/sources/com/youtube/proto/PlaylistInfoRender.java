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
public final class PlaylistInfoRender extends Message<PlaylistInfoRender, Builder> {
    public static final ProtoAdapter<PlaylistInfoRender> ADAPTER = new a();
    public static final String DEFAULT_PLAYLISTID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.AuthorRender#ADAPTER", tag = 7)
    public final AuthorRender author;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String playlistId;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 3)
    public final TextContainer title;
    @WireField(adapter = "com.youtube.proto.TextsContainer#ADAPTER", tag = 5)
    public final TextsContainer videoCountText;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 8)
    public final TextContainer viewText;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PlaylistInfoRender, Builder> {
        public AuthorRender author;
        public String playlistId;
        public TextContainer title;
        public TextsContainer videoCountText;
        public TextContainer viewText;

        public Builder author(AuthorRender authorRender) {
            this.author = authorRender;
            return this;
        }

        public Builder playlistId(String str) {
            this.playlistId = str;
            return this;
        }

        public Builder title(TextContainer textContainer) {
            this.title = textContainer;
            return this;
        }

        public Builder videoCountText(TextsContainer textsContainer) {
            this.videoCountText = textsContainer;
            return this;
        }

        public Builder viewText(TextContainer textContainer) {
            this.viewText = textContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public PlaylistInfoRender build() {
            return new PlaylistInfoRender(this.playlistId, this.title, this.videoCountText, this.author, this.viewText, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlaylistInfoRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlaylistInfoRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 3) {
                            if (nextTag != 5) {
                                if (nextTag != 7) {
                                    if (nextTag != 8) {
                                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.viewText(TextContainer.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.author(AuthorRender.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.videoCountText(TextsContainer.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.title(TextContainer.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, PlaylistInfoRender playlistInfoRender) {
            String str = playlistInfoRender.playlistId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            TextContainer textContainer = playlistInfoRender.title;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 3, textContainer);
            }
            TextsContainer textsContainer = playlistInfoRender.videoCountText;
            if (textsContainer != null) {
                TextsContainer.ADAPTER.encodeWithTag(protoWriter, 5, textsContainer);
            }
            AuthorRender authorRender = playlistInfoRender.author;
            if (authorRender != null) {
                AuthorRender.ADAPTER.encodeWithTag(protoWriter, 7, authorRender);
            }
            TextContainer textContainer2 = playlistInfoRender.viewText;
            if (textContainer2 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 8, textContainer2);
            }
            protoWriter.writeBytes(playlistInfoRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlaylistInfoRender playlistInfoRender) {
            int i;
            int i2;
            int i3;
            int i4;
            String str = playlistInfoRender.playlistId;
            int i5 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            TextContainer textContainer = playlistInfoRender.title;
            if (textContainer != null) {
                i2 = TextContainer.ADAPTER.encodedSizeWithTag(3, textContainer);
            } else {
                i2 = 0;
            }
            int i6 = i + i2;
            TextsContainer textsContainer = playlistInfoRender.videoCountText;
            if (textsContainer != null) {
                i3 = TextsContainer.ADAPTER.encodedSizeWithTag(5, textsContainer);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            AuthorRender authorRender = playlistInfoRender.author;
            if (authorRender != null) {
                i4 = AuthorRender.ADAPTER.encodedSizeWithTag(7, authorRender);
            } else {
                i4 = 0;
            }
            int i8 = i7 + i4;
            TextContainer textContainer2 = playlistInfoRender.viewText;
            if (textContainer2 != null) {
                i5 = TextContainer.ADAPTER.encodedSizeWithTag(8, textContainer2);
            }
            return i8 + i5 + playlistInfoRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlaylistInfoRender redact(PlaylistInfoRender playlistInfoRender) {
            Builder newBuilder = playlistInfoRender.newBuilder();
            TextContainer textContainer = newBuilder.title;
            if (textContainer != null) {
                newBuilder.title = TextContainer.ADAPTER.redact(textContainer);
            }
            TextsContainer textsContainer = newBuilder.videoCountText;
            if (textsContainer != null) {
                newBuilder.videoCountText = TextsContainer.ADAPTER.redact(textsContainer);
            }
            AuthorRender authorRender = newBuilder.author;
            if (authorRender != null) {
                newBuilder.author = AuthorRender.ADAPTER.redact(authorRender);
            }
            TextContainer textContainer2 = newBuilder.viewText;
            if (textContainer2 != null) {
                newBuilder.viewText = TextContainer.ADAPTER.redact(textContainer2);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlaylistInfoRender(String str, TextContainer textContainer, TextsContainer textsContainer, AuthorRender authorRender, TextContainer textContainer2) {
        this(str, textContainer, textsContainer, authorRender, textContainer2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaylistInfoRender)) {
            return false;
        }
        PlaylistInfoRender playlistInfoRender = (PlaylistInfoRender) obj;
        if (unknownFields().equals(playlistInfoRender.unknownFields()) && Internal.equals(this.playlistId, playlistInfoRender.playlistId) && Internal.equals(this.title, playlistInfoRender.title) && Internal.equals(this.videoCountText, playlistInfoRender.videoCountText) && Internal.equals(this.author, playlistInfoRender.author) && Internal.equals(this.viewText, playlistInfoRender.viewText)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.hashCode;
        if (i5 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.playlistId;
            int i6 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i7 = (hashCode + i) * 37;
            TextContainer textContainer = this.title;
            if (textContainer != null) {
                i2 = textContainer.hashCode();
            } else {
                i2 = 0;
            }
            int i8 = (i7 + i2) * 37;
            TextsContainer textsContainer = this.videoCountText;
            if (textsContainer != null) {
                i3 = textsContainer.hashCode();
            } else {
                i3 = 0;
            }
            int i9 = (i8 + i3) * 37;
            AuthorRender authorRender = this.author;
            if (authorRender != null) {
                i4 = authorRender.hashCode();
            } else {
                i4 = 0;
            }
            int i10 = (i9 + i4) * 37;
            TextContainer textContainer2 = this.viewText;
            if (textContainer2 != null) {
                i6 = textContainer2.hashCode();
            }
            int i11 = i10 + i6;
            this.hashCode = i11;
            return i11;
        }
        return i5;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.playlistId != null) {
            sb.append(", playlistId=");
            sb.append(this.playlistId);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.videoCountText != null) {
            sb.append(", videoCountText=");
            sb.append(this.videoCountText);
        }
        if (this.author != null) {
            sb.append(", author=");
            sb.append(this.author);
        }
        if (this.viewText != null) {
            sb.append(", viewText=");
            sb.append(this.viewText);
        }
        StringBuilder replace = sb.replace(0, 2, "PlaylistInfoRender{");
        replace.append('}');
        return replace.toString();
    }

    public PlaylistInfoRender(String str, TextContainer textContainer, TextsContainer textsContainer, AuthorRender authorRender, TextContainer textContainer2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.playlistId = str;
        this.title = textContainer;
        this.videoCountText = textsContainer;
        this.author = authorRender;
        this.viewText = textContainer2;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.playlistId = this.playlistId;
        builder.title = this.title;
        builder.videoCountText = this.videoCountText;
        builder.author = this.author;
        builder.viewText = this.viewText;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
