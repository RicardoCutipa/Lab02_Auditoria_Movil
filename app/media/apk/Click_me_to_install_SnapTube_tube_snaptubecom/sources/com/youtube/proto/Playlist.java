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
public final class Playlist extends Message<Playlist, Builder> {
    public static final ProtoAdapter<Playlist> ADAPTER = new a();
    public static final String DEFAULT_PLAYLISTID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 4)
    public final TextContainer authorText;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String playlistId;
    @WireField(adapter = "com.youtube.proto.PlaylistPathP4#ADAPTER", tag = 18)
    public final PlaylistPathP4 playlistPath;
    @WireField(adapter = "com.youtube.proto.ImageList#ADAPTER", tag = 2)
    public final ImageList thumbnails;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 3)
    public final TextContainer titleText;
    @WireField(adapter = "com.youtube.proto.TextsContainer#ADAPTER", tag = 5)
    public final TextsContainer videoCountText;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<Playlist, Builder> {
        public TextContainer authorText;
        public String playlistId;
        public PlaylistPathP4 playlistPath;
        public ImageList thumbnails;
        public TextContainer titleText;
        public TextsContainer videoCountText;

        public Builder authorText(TextContainer textContainer) {
            this.authorText = textContainer;
            return this;
        }

        public Builder playlistId(String str) {
            this.playlistId = str;
            return this;
        }

        public Builder playlistPath(PlaylistPathP4 playlistPathP4) {
            this.playlistPath = playlistPathP4;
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

        public Builder videoCountText(TextsContainer textsContainer) {
            this.videoCountText = textsContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public Playlist build() {
            return new Playlist(this.playlistId, this.thumbnails, this.titleText, this.authorText, this.videoCountText, this.playlistPath, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, Playlist.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public Playlist decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                if (nextTag != 4) {
                                    if (nextTag != 5) {
                                        if (nextTag != 18) {
                                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        } else {
                                            builder.playlistPath(PlaylistPathP4.ADAPTER.decode(protoReader));
                                        }
                                    } else {
                                        builder.videoCountText(TextsContainer.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.authorText(TextContainer.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.titleText(TextContainer.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.thumbnails(ImageList.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, Playlist playlist) {
            String str = playlist.playlistId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            ImageList imageList = playlist.thumbnails;
            if (imageList != null) {
                ImageList.ADAPTER.encodeWithTag(protoWriter, 2, imageList);
            }
            TextContainer textContainer = playlist.titleText;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 3, textContainer);
            }
            TextContainer textContainer2 = playlist.authorText;
            if (textContainer2 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 4, textContainer2);
            }
            TextsContainer textsContainer = playlist.videoCountText;
            if (textsContainer != null) {
                TextsContainer.ADAPTER.encodeWithTag(protoWriter, 5, textsContainer);
            }
            PlaylistPathP4 playlistPathP4 = playlist.playlistPath;
            if (playlistPathP4 != null) {
                PlaylistPathP4.ADAPTER.encodeWithTag(protoWriter, 18, playlistPathP4);
            }
            protoWriter.writeBytes(playlist.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(Playlist playlist) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            String str = playlist.playlistId;
            int i6 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            ImageList imageList = playlist.thumbnails;
            if (imageList != null) {
                i2 = ImageList.ADAPTER.encodedSizeWithTag(2, imageList);
            } else {
                i2 = 0;
            }
            int i7 = i + i2;
            TextContainer textContainer = playlist.titleText;
            if (textContainer != null) {
                i3 = TextContainer.ADAPTER.encodedSizeWithTag(3, textContainer);
            } else {
                i3 = 0;
            }
            int i8 = i7 + i3;
            TextContainer textContainer2 = playlist.authorText;
            if (textContainer2 != null) {
                i4 = TextContainer.ADAPTER.encodedSizeWithTag(4, textContainer2);
            } else {
                i4 = 0;
            }
            int i9 = i8 + i4;
            TextsContainer textsContainer = playlist.videoCountText;
            if (textsContainer != null) {
                i5 = TextsContainer.ADAPTER.encodedSizeWithTag(5, textsContainer);
            } else {
                i5 = 0;
            }
            int i10 = i9 + i5;
            PlaylistPathP4 playlistPathP4 = playlist.playlistPath;
            if (playlistPathP4 != null) {
                i6 = PlaylistPathP4.ADAPTER.encodedSizeWithTag(18, playlistPathP4);
            }
            return i10 + i6 + playlist.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public Playlist redact(Playlist playlist) {
            Builder newBuilder = playlist.newBuilder();
            ImageList imageList = newBuilder.thumbnails;
            if (imageList != null) {
                newBuilder.thumbnails = ImageList.ADAPTER.redact(imageList);
            }
            TextContainer textContainer = newBuilder.titleText;
            if (textContainer != null) {
                newBuilder.titleText = TextContainer.ADAPTER.redact(textContainer);
            }
            TextContainer textContainer2 = newBuilder.authorText;
            if (textContainer2 != null) {
                newBuilder.authorText = TextContainer.ADAPTER.redact(textContainer2);
            }
            TextsContainer textsContainer = newBuilder.videoCountText;
            if (textsContainer != null) {
                newBuilder.videoCountText = TextsContainer.ADAPTER.redact(textsContainer);
            }
            PlaylistPathP4 playlistPathP4 = newBuilder.playlistPath;
            if (playlistPathP4 != null) {
                newBuilder.playlistPath = PlaylistPathP4.ADAPTER.redact(playlistPathP4);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public Playlist(String str, ImageList imageList, TextContainer textContainer, TextContainer textContainer2, TextsContainer textsContainer, PlaylistPathP4 playlistPathP4) {
        this(str, imageList, textContainer, textContainer2, textsContainer, playlistPathP4, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Playlist)) {
            return false;
        }
        Playlist playlist = (Playlist) obj;
        if (unknownFields().equals(playlist.unknownFields()) && Internal.equals(this.playlistId, playlist.playlistId) && Internal.equals(this.thumbnails, playlist.thumbnails) && Internal.equals(this.titleText, playlist.titleText) && Internal.equals(this.authorText, playlist.authorText) && Internal.equals(this.videoCountText, playlist.videoCountText) && Internal.equals(this.playlistPath, playlist.playlistPath)) {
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
            TextContainer textContainer2 = this.authorText;
            if (textContainer2 != null) {
                i4 = textContainer2.hashCode();
            } else {
                i4 = 0;
            }
            int i11 = (i10 + i4) * 37;
            TextsContainer textsContainer = this.videoCountText;
            if (textsContainer != null) {
                i5 = textsContainer.hashCode();
            } else {
                i5 = 0;
            }
            int i12 = (i11 + i5) * 37;
            PlaylistPathP4 playlistPathP4 = this.playlistPath;
            if (playlistPathP4 != null) {
                i7 = playlistPathP4.hashCode();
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
        if (this.thumbnails != null) {
            sb.append(", thumbnails=");
            sb.append(this.thumbnails);
        }
        if (this.titleText != null) {
            sb.append(", titleText=");
            sb.append(this.titleText);
        }
        if (this.authorText != null) {
            sb.append(", authorText=");
            sb.append(this.authorText);
        }
        if (this.videoCountText != null) {
            sb.append(", videoCountText=");
            sb.append(this.videoCountText);
        }
        if (this.playlistPath != null) {
            sb.append(", playlistPath=");
            sb.append(this.playlistPath);
        }
        StringBuilder replace = sb.replace(0, 2, "Playlist{");
        replace.append('}');
        return replace.toString();
    }

    public Playlist(String str, ImageList imageList, TextContainer textContainer, TextContainer textContainer2, TextsContainer textsContainer, PlaylistPathP4 playlistPathP4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.playlistId = str;
        this.thumbnails = imageList;
        this.titleText = textContainer;
        this.authorText = textContainer2;
        this.videoCountText = textsContainer;
        this.playlistPath = playlistPathP4;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.playlistId = this.playlistId;
        builder.thumbnails = this.thumbnails;
        builder.titleText = this.titleText;
        builder.authorText = this.authorText;
        builder.videoCountText = this.videoCountText;
        builder.playlistPath = this.playlistPath;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
