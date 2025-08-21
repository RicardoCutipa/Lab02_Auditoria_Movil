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
public final class SearchRefinementCardRenderer extends Message<SearchRefinementCardRenderer, Builder> {
    public static final ProtoAdapter<SearchRefinementCardRenderer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.SearchEndpointContainer#ADAPTER", tag = 3)
    public final SearchEndpointContainer Endpoint;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 2)
    public final TextContainer query;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 1)
    public final Thumbnail thumbnail;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<SearchRefinementCardRenderer, Builder> {
        public SearchEndpointContainer Endpoint;
        public TextContainer query;
        public Thumbnail thumbnail;

        public Builder Endpoint(SearchEndpointContainer searchEndpointContainer) {
            this.Endpoint = searchEndpointContainer;
            return this;
        }

        public Builder query(TextContainer textContainer) {
            this.query = textContainer;
            return this;
        }

        public Builder thumbnail(Thumbnail thumbnail) {
            this.thumbnail = thumbnail;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public SearchRefinementCardRenderer build() {
            return new SearchRefinementCardRenderer(this.thumbnail, this.query, this.Endpoint, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, SearchRefinementCardRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public SearchRefinementCardRenderer decode(ProtoReader protoReader) {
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
                                builder.Endpoint(SearchEndpointContainer.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.query(TextContainer.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SearchRefinementCardRenderer searchRefinementCardRenderer) {
            Thumbnail thumbnail = searchRefinementCardRenderer.thumbnail;
            if (thumbnail != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 1, thumbnail);
            }
            TextContainer textContainer = searchRefinementCardRenderer.query;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 2, textContainer);
            }
            SearchEndpointContainer searchEndpointContainer = searchRefinementCardRenderer.Endpoint;
            if (searchEndpointContainer != null) {
                SearchEndpointContainer.ADAPTER.encodeWithTag(protoWriter, 3, searchEndpointContainer);
            }
            protoWriter.writeBytes(searchRefinementCardRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(SearchRefinementCardRenderer searchRefinementCardRenderer) {
            int i;
            int i2;
            Thumbnail thumbnail = searchRefinementCardRenderer.thumbnail;
            int i3 = 0;
            if (thumbnail != null) {
                i = Thumbnail.ADAPTER.encodedSizeWithTag(1, thumbnail);
            } else {
                i = 0;
            }
            TextContainer textContainer = searchRefinementCardRenderer.query;
            if (textContainer != null) {
                i2 = TextContainer.ADAPTER.encodedSizeWithTag(2, textContainer);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            SearchEndpointContainer searchEndpointContainer = searchRefinementCardRenderer.Endpoint;
            if (searchEndpointContainer != null) {
                i3 = SearchEndpointContainer.ADAPTER.encodedSizeWithTag(3, searchEndpointContainer);
            }
            return i4 + i3 + searchRefinementCardRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public SearchRefinementCardRenderer redact(SearchRefinementCardRenderer searchRefinementCardRenderer) {
            Builder newBuilder = searchRefinementCardRenderer.newBuilder();
            Thumbnail thumbnail = newBuilder.thumbnail;
            if (thumbnail != null) {
                newBuilder.thumbnail = Thumbnail.ADAPTER.redact(thumbnail);
            }
            TextContainer textContainer = newBuilder.query;
            if (textContainer != null) {
                newBuilder.query = TextContainer.ADAPTER.redact(textContainer);
            }
            SearchEndpointContainer searchEndpointContainer = newBuilder.Endpoint;
            if (searchEndpointContainer != null) {
                newBuilder.Endpoint = SearchEndpointContainer.ADAPTER.redact(searchEndpointContainer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public SearchRefinementCardRenderer(Thumbnail thumbnail, TextContainer textContainer, SearchEndpointContainer searchEndpointContainer) {
        this(thumbnail, textContainer, searchEndpointContainer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SearchRefinementCardRenderer)) {
            return false;
        }
        SearchRefinementCardRenderer searchRefinementCardRenderer = (SearchRefinementCardRenderer) obj;
        if (unknownFields().equals(searchRefinementCardRenderer.unknownFields()) && Internal.equals(this.thumbnail, searchRefinementCardRenderer.thumbnail) && Internal.equals(this.query, searchRefinementCardRenderer.query) && Internal.equals(this.Endpoint, searchRefinementCardRenderer.Endpoint)) {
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
            TextContainer textContainer = this.query;
            if (textContainer != null) {
                i2 = textContainer.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            SearchEndpointContainer searchEndpointContainer = this.Endpoint;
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
        if (this.query != null) {
            sb.append(", query=");
            sb.append(this.query);
        }
        if (this.Endpoint != null) {
            sb.append(", Endpoint=");
            sb.append(this.Endpoint);
        }
        StringBuilder replace = sb.replace(0, 2, "SearchRefinementCardRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public SearchRefinementCardRenderer(Thumbnail thumbnail, TextContainer textContainer, SearchEndpointContainer searchEndpointContainer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.thumbnail = thumbnail;
        this.query = textContainer;
        this.Endpoint = searchEndpointContainer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.thumbnail = this.thumbnail;
        builder.query = this.query;
        builder.Endpoint = this.Endpoint;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
