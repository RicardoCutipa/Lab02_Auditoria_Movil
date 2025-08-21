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
public final class HorizontalCardRenderer extends Message<HorizontalCardRenderer, Builder> {
    public static final ProtoAdapter<HorizontalCardRenderer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.AlbumV3#ADAPTER", tag = 120405067)
    public final AlbumV3 album;
    @WireField(adapter = "com.youtube.proto.SearchRefinementCardRenderer#ADAPTER", tag = 88967868)
    public final SearchRefinementCardRenderer searchRefinementRenderer;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<HorizontalCardRenderer, Builder> {
        public AlbumV3 album;
        public SearchRefinementCardRenderer searchRefinementRenderer;

        public Builder album(AlbumV3 albumV3) {
            this.album = albumV3;
            return this;
        }

        public Builder searchRefinementRenderer(SearchRefinementCardRenderer searchRefinementCardRenderer) {
            this.searchRefinementRenderer = searchRefinementCardRenderer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public HorizontalCardRenderer build() {
            return new HorizontalCardRenderer(this.album, this.searchRefinementRenderer, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, HorizontalCardRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public HorizontalCardRenderer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 88967868) {
                        if (nextTag != 120405067) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.album(AlbumV3.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.searchRefinementRenderer(SearchRefinementCardRenderer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, HorizontalCardRenderer horizontalCardRenderer) {
            AlbumV3 albumV3 = horizontalCardRenderer.album;
            if (albumV3 != null) {
                AlbumV3.ADAPTER.encodeWithTag(protoWriter, 120405067, albumV3);
            }
            SearchRefinementCardRenderer searchRefinementCardRenderer = horizontalCardRenderer.searchRefinementRenderer;
            if (searchRefinementCardRenderer != null) {
                SearchRefinementCardRenderer.ADAPTER.encodeWithTag(protoWriter, 88967868, searchRefinementCardRenderer);
            }
            protoWriter.writeBytes(horizontalCardRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(HorizontalCardRenderer horizontalCardRenderer) {
            int i;
            AlbumV3 albumV3 = horizontalCardRenderer.album;
            int i2 = 0;
            if (albumV3 != null) {
                i = AlbumV3.ADAPTER.encodedSizeWithTag(120405067, albumV3);
            } else {
                i = 0;
            }
            SearchRefinementCardRenderer searchRefinementCardRenderer = horizontalCardRenderer.searchRefinementRenderer;
            if (searchRefinementCardRenderer != null) {
                i2 = SearchRefinementCardRenderer.ADAPTER.encodedSizeWithTag(88967868, searchRefinementCardRenderer);
            }
            return i + i2 + horizontalCardRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public HorizontalCardRenderer redact(HorizontalCardRenderer horizontalCardRenderer) {
            Builder newBuilder = horizontalCardRenderer.newBuilder();
            AlbumV3 albumV3 = newBuilder.album;
            if (albumV3 != null) {
                newBuilder.album = AlbumV3.ADAPTER.redact(albumV3);
            }
            SearchRefinementCardRenderer searchRefinementCardRenderer = newBuilder.searchRefinementRenderer;
            if (searchRefinementCardRenderer != null) {
                newBuilder.searchRefinementRenderer = SearchRefinementCardRenderer.ADAPTER.redact(searchRefinementCardRenderer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public HorizontalCardRenderer(AlbumV3 albumV3, SearchRefinementCardRenderer searchRefinementCardRenderer) {
        this(albumV3, searchRefinementCardRenderer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HorizontalCardRenderer)) {
            return false;
        }
        HorizontalCardRenderer horizontalCardRenderer = (HorizontalCardRenderer) obj;
        if (unknownFields().equals(horizontalCardRenderer.unknownFields()) && Internal.equals(this.album, horizontalCardRenderer.album) && Internal.equals(this.searchRefinementRenderer, horizontalCardRenderer.searchRefinementRenderer)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            AlbumV3 albumV3 = this.album;
            int i3 = 0;
            if (albumV3 != null) {
                i = albumV3.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            SearchRefinementCardRenderer searchRefinementCardRenderer = this.searchRefinementRenderer;
            if (searchRefinementCardRenderer != null) {
                i3 = searchRefinementCardRenderer.hashCode();
            }
            int i5 = i4 + i3;
            this.hashCode = i5;
            return i5;
        }
        return i2;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.album != null) {
            sb.append(", album=");
            sb.append(this.album);
        }
        if (this.searchRefinementRenderer != null) {
            sb.append(", searchRefinementRenderer=");
            sb.append(this.searchRefinementRenderer);
        }
        StringBuilder replace = sb.replace(0, 2, "HorizontalCardRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public HorizontalCardRenderer(AlbumV3 albumV3, SearchRefinementCardRenderer searchRefinementCardRenderer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.album = albumV3;
        this.searchRefinementRenderer = searchRefinementCardRenderer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.album = this.album;
        builder.searchRefinementRenderer = this.searchRefinementRenderer;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
