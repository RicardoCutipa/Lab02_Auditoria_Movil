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
public final class AlbumV3 extends Message<AlbumV3, Builder> {
    public static final ProtoAdapter<AlbumV3> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.SearchEndpointContainer#ADAPTER", tag = 4)
    public final SearchEndpointContainer searchEndpoint;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 1)
    public final Thumbnail thumbnail;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 2)
    public final TextContainer title;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<AlbumV3, Builder> {
        public SearchEndpointContainer searchEndpoint;
        public Thumbnail thumbnail;
        public TextContainer title;

        public Builder searchEndpoint(SearchEndpointContainer searchEndpointContainer) {
            this.searchEndpoint = searchEndpointContainer;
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

        @Override // com.squareup.wire.Message.Builder
        public AlbumV3 build() {
            return new AlbumV3(this.thumbnail, this.title, this.searchEndpoint, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, AlbumV3.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public AlbumV3 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 4) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.searchEndpoint(SearchEndpointContainer.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.title(TextContainer.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.thumbnail(Thumbnail.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, AlbumV3 albumV3) {
            Thumbnail thumbnail = albumV3.thumbnail;
            if (thumbnail != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 1, thumbnail);
            }
            TextContainer textContainer = albumV3.title;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 2, textContainer);
            }
            SearchEndpointContainer searchEndpointContainer = albumV3.searchEndpoint;
            if (searchEndpointContainer != null) {
                SearchEndpointContainer.ADAPTER.encodeWithTag(protoWriter, 4, searchEndpointContainer);
            }
            protoWriter.writeBytes(albumV3.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(AlbumV3 albumV3) {
            int i;
            int i2;
            Thumbnail thumbnail = albumV3.thumbnail;
            int i3 = 0;
            if (thumbnail != null) {
                i = Thumbnail.ADAPTER.encodedSizeWithTag(1, thumbnail);
            } else {
                i = 0;
            }
            TextContainer textContainer = albumV3.title;
            if (textContainer != null) {
                i2 = TextContainer.ADAPTER.encodedSizeWithTag(2, textContainer);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            SearchEndpointContainer searchEndpointContainer = albumV3.searchEndpoint;
            if (searchEndpointContainer != null) {
                i3 = SearchEndpointContainer.ADAPTER.encodedSizeWithTag(4, searchEndpointContainer);
            }
            return i4 + i3 + albumV3.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public AlbumV3 redact(AlbumV3 albumV3) {
            Builder newBuilder = albumV3.newBuilder();
            Thumbnail thumbnail = newBuilder.thumbnail;
            if (thumbnail != null) {
                newBuilder.thumbnail = Thumbnail.ADAPTER.redact(thumbnail);
            }
            TextContainer textContainer = newBuilder.title;
            if (textContainer != null) {
                newBuilder.title = TextContainer.ADAPTER.redact(textContainer);
            }
            SearchEndpointContainer searchEndpointContainer = newBuilder.searchEndpoint;
            if (searchEndpointContainer != null) {
                newBuilder.searchEndpoint = SearchEndpointContainer.ADAPTER.redact(searchEndpointContainer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public AlbumV3(Thumbnail thumbnail, TextContainer textContainer, SearchEndpointContainer searchEndpointContainer) {
        this(thumbnail, textContainer, searchEndpointContainer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AlbumV3)) {
            return false;
        }
        AlbumV3 albumV3 = (AlbumV3) obj;
        if (unknownFields().equals(albumV3.unknownFields()) && Internal.equals(this.thumbnail, albumV3.thumbnail) && Internal.equals(this.title, albumV3.title) && Internal.equals(this.searchEndpoint, albumV3.searchEndpoint)) {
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
            Thumbnail thumbnail = this.thumbnail;
            int i4 = 0;
            if (thumbnail != null) {
                i = thumbnail.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            TextContainer textContainer = this.title;
            if (textContainer != null) {
                i2 = textContainer.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            SearchEndpointContainer searchEndpointContainer = this.searchEndpoint;
            if (searchEndpointContainer != null) {
                i4 = searchEndpointContainer.hashCode();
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
        if (this.thumbnail != null) {
            sb.append(", thumbnail=");
            sb.append(this.thumbnail);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.searchEndpoint != null) {
            sb.append(", searchEndpoint=");
            sb.append(this.searchEndpoint);
        }
        StringBuilder replace = sb.replace(0, 2, "AlbumV3{");
        replace.append('}');
        return replace.toString();
    }

    public AlbumV3(Thumbnail thumbnail, TextContainer textContainer, SearchEndpointContainer searchEndpointContainer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.thumbnail = thumbnail;
        this.title = textContainer;
        this.searchEndpoint = searchEndpointContainer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.thumbnail = this.thumbnail;
        builder.title = this.title;
        builder.searchEndpoint = this.searchEndpoint;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
