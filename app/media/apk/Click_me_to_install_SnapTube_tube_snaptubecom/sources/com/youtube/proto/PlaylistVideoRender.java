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
public final class PlaylistVideoRender extends Message<PlaylistVideoRender, Builder> {
    public static final ProtoAdapter<PlaylistVideoRender> ADAPTER = new a();
    public static final String DEFAULT_VIDEOID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.AuthorRender#ADAPTER", tag = 5)
    public final AuthorRender author;
    @WireField(adapter = "com.youtube.proto.EndpointRender#ADAPTER", tag = 7)
    public final EndpointRender endpoint;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 6)
    public final TextContainer lengthText;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 2)
    public final Thumbnail thumbnail;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 3)
    public final TextContainer title;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String videoId;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PlaylistVideoRender, Builder> {
        public AuthorRender author;
        public EndpointRender endpoint;
        public TextContainer lengthText;
        public Thumbnail thumbnail;
        public TextContainer title;
        public String videoId;

        public Builder author(AuthorRender authorRender) {
            this.author = authorRender;
            return this;
        }

        public Builder endpoint(EndpointRender endpointRender) {
            this.endpoint = endpointRender;
            return this;
        }

        public Builder lengthText(TextContainer textContainer) {
            this.lengthText = textContainer;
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

        @Override // com.squareup.wire.Message.Builder
        public PlaylistVideoRender build() {
            return new PlaylistVideoRender(this.videoId, this.thumbnail, this.title, this.author, this.lengthText, this.endpoint, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlaylistVideoRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlaylistVideoRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                if (nextTag != 5) {
                                    if (nextTag != 6) {
                                        if (nextTag != 7) {
                                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        } else {
                                            builder.endpoint(EndpointRender.ADAPTER.decode(protoReader));
                                        }
                                    } else {
                                        builder.lengthText(TextContainer.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.author(AuthorRender.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.title(TextContainer.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.thumbnail(Thumbnail.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.videoId(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PlaylistVideoRender playlistVideoRender) {
            String str = playlistVideoRender.videoId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            Thumbnail thumbnail = playlistVideoRender.thumbnail;
            if (thumbnail != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 2, thumbnail);
            }
            TextContainer textContainer = playlistVideoRender.title;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 3, textContainer);
            }
            AuthorRender authorRender = playlistVideoRender.author;
            if (authorRender != null) {
                AuthorRender.ADAPTER.encodeWithTag(protoWriter, 5, authorRender);
            }
            TextContainer textContainer2 = playlistVideoRender.lengthText;
            if (textContainer2 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 6, textContainer2);
            }
            EndpointRender endpointRender = playlistVideoRender.endpoint;
            if (endpointRender != null) {
                EndpointRender.ADAPTER.encodeWithTag(protoWriter, 7, endpointRender);
            }
            protoWriter.writeBytes(playlistVideoRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlaylistVideoRender playlistVideoRender) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            String str = playlistVideoRender.videoId;
            int i6 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            Thumbnail thumbnail = playlistVideoRender.thumbnail;
            if (thumbnail != null) {
                i2 = Thumbnail.ADAPTER.encodedSizeWithTag(2, thumbnail);
            } else {
                i2 = 0;
            }
            int i7 = i + i2;
            TextContainer textContainer = playlistVideoRender.title;
            if (textContainer != null) {
                i3 = TextContainer.ADAPTER.encodedSizeWithTag(3, textContainer);
            } else {
                i3 = 0;
            }
            int i8 = i7 + i3;
            AuthorRender authorRender = playlistVideoRender.author;
            if (authorRender != null) {
                i4 = AuthorRender.ADAPTER.encodedSizeWithTag(5, authorRender);
            } else {
                i4 = 0;
            }
            int i9 = i8 + i4;
            TextContainer textContainer2 = playlistVideoRender.lengthText;
            if (textContainer2 != null) {
                i5 = TextContainer.ADAPTER.encodedSizeWithTag(6, textContainer2);
            } else {
                i5 = 0;
            }
            int i10 = i9 + i5;
            EndpointRender endpointRender = playlistVideoRender.endpoint;
            if (endpointRender != null) {
                i6 = EndpointRender.ADAPTER.encodedSizeWithTag(7, endpointRender);
            }
            return i10 + i6 + playlistVideoRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlaylistVideoRender redact(PlaylistVideoRender playlistVideoRender) {
            Builder newBuilder = playlistVideoRender.newBuilder();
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
            TextContainer textContainer2 = newBuilder.lengthText;
            if (textContainer2 != null) {
                newBuilder.lengthText = TextContainer.ADAPTER.redact(textContainer2);
            }
            EndpointRender endpointRender = newBuilder.endpoint;
            if (endpointRender != null) {
                newBuilder.endpoint = EndpointRender.ADAPTER.redact(endpointRender);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlaylistVideoRender(String str, Thumbnail thumbnail, TextContainer textContainer, AuthorRender authorRender, TextContainer textContainer2, EndpointRender endpointRender) {
        this(str, thumbnail, textContainer, authorRender, textContainer2, endpointRender, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaylistVideoRender)) {
            return false;
        }
        PlaylistVideoRender playlistVideoRender = (PlaylistVideoRender) obj;
        if (unknownFields().equals(playlistVideoRender.unknownFields()) && Internal.equals(this.videoId, playlistVideoRender.videoId) && Internal.equals(this.thumbnail, playlistVideoRender.thumbnail) && Internal.equals(this.title, playlistVideoRender.title) && Internal.equals(this.author, playlistVideoRender.author) && Internal.equals(this.lengthText, playlistVideoRender.lengthText) && Internal.equals(this.endpoint, playlistVideoRender.endpoint)) {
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
            Thumbnail thumbnail = this.thumbnail;
            if (thumbnail != null) {
                i2 = thumbnail.hashCode();
            } else {
                i2 = 0;
            }
            int i9 = (i8 + i2) * 37;
            TextContainer textContainer = this.title;
            if (textContainer != null) {
                i3 = textContainer.hashCode();
            } else {
                i3 = 0;
            }
            int i10 = (i9 + i3) * 37;
            AuthorRender authorRender = this.author;
            if (authorRender != null) {
                i4 = authorRender.hashCode();
            } else {
                i4 = 0;
            }
            int i11 = (i10 + i4) * 37;
            TextContainer textContainer2 = this.lengthText;
            if (textContainer2 != null) {
                i5 = textContainer2.hashCode();
            } else {
                i5 = 0;
            }
            int i12 = (i11 + i5) * 37;
            EndpointRender endpointRender = this.endpoint;
            if (endpointRender != null) {
                i7 = endpointRender.hashCode();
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
        if (this.lengthText != null) {
            sb.append(", lengthText=");
            sb.append(this.lengthText);
        }
        if (this.endpoint != null) {
            sb.append(", endpoint=");
            sb.append(this.endpoint);
        }
        StringBuilder replace = sb.replace(0, 2, "PlaylistVideoRender{");
        replace.append('}');
        return replace.toString();
    }

    public PlaylistVideoRender(String str, Thumbnail thumbnail, TextContainer textContainer, AuthorRender authorRender, TextContainer textContainer2, EndpointRender endpointRender, ByteString byteString) {
        super(ADAPTER, byteString);
        this.videoId = str;
        this.thumbnail = thumbnail;
        this.title = textContainer;
        this.author = authorRender;
        this.lengthText = textContainer2;
        this.endpoint = endpointRender;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.videoId = this.videoId;
        builder.thumbnail = this.thumbnail;
        builder.title = this.title;
        builder.author = this.author;
        builder.lengthText = this.lengthText;
        builder.endpoint = this.endpoint;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
