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
public final class SearchEndpointContainer extends Message<SearchEndpointContainer, Builder> {
    public static final ProtoAdapter<SearchEndpointContainer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.SearchEndpointContainer$SearchEndpoint#ADAPTER", tag = 48687709)
    public final SearchEndpoint searchEndpoint;
    @WireField(adapter = "com.youtube.proto.SearchEndpointContainer$WatchPlaylistEndpoint#ADAPTER", tag = 52666186)
    public final WatchPlaylistEndpoint watchPlaylistEndpoint;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<SearchEndpointContainer, Builder> {
        public SearchEndpoint searchEndpoint;
        public WatchPlaylistEndpoint watchPlaylistEndpoint;

        public Builder searchEndpoint(SearchEndpoint searchEndpoint) {
            this.searchEndpoint = searchEndpoint;
            return this;
        }

        public Builder watchPlaylistEndpoint(WatchPlaylistEndpoint watchPlaylistEndpoint) {
            this.watchPlaylistEndpoint = watchPlaylistEndpoint;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public SearchEndpointContainer build() {
            return new SearchEndpointContainer(this.watchPlaylistEndpoint, this.searchEndpoint, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class SearchEndpoint extends Message<SearchEndpoint, Builder> {
        public static final ProtoAdapter<SearchEndpoint> ADAPTER = new a();
        public static final String DEFAULT_PARAMS = "";
        public static final String DEFAULT_QUERY = "";
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final String params;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String query;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<SearchEndpoint, Builder> {
            public String params;
            public String query;

            public Builder params(String str) {
                this.params = str;
                return this;
            }

            public Builder query(String str) {
                this.query = str;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public SearchEndpoint build() {
                return new SearchEndpoint(this.query, this.params, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, SearchEndpoint.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public SearchEndpoint decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            if (nextTag != 2) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.params(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.query(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, SearchEndpoint searchEndpoint) {
                String str = searchEndpoint.query;
                if (str != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
                }
                String str2 = searchEndpoint.params;
                if (str2 != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str2);
                }
                protoWriter.writeBytes(searchEndpoint.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(SearchEndpoint searchEndpoint) {
                int i;
                String str = searchEndpoint.query;
                int i2 = 0;
                if (str != null) {
                    i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
                } else {
                    i = 0;
                }
                String str2 = searchEndpoint.params;
                if (str2 != null) {
                    i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str2);
                }
                return i + i2 + searchEndpoint.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public SearchEndpoint redact(SearchEndpoint searchEndpoint) {
                Builder newBuilder = searchEndpoint.newBuilder();
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public SearchEndpoint(String str, String str2) {
            this(str, str2, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SearchEndpoint)) {
                return false;
            }
            SearchEndpoint searchEndpoint = (SearchEndpoint) obj;
            if (unknownFields().equals(searchEndpoint.unknownFields()) && Internal.equals(this.query, searchEndpoint.query) && Internal.equals(this.params, searchEndpoint.params)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                String str = this.query;
                int i3 = 0;
                if (str != null) {
                    i = str.hashCode();
                } else {
                    i = 0;
                }
                int i4 = (hashCode + i) * 37;
                String str2 = this.params;
                if (str2 != null) {
                    i3 = str2.hashCode();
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
            if (this.query != null) {
                sb.append(", query=");
                sb.append(this.query);
            }
            if (this.params != null) {
                sb.append(", params=");
                sb.append(this.params);
            }
            StringBuilder replace = sb.replace(0, 2, "SearchEndpoint{");
            replace.append('}');
            return replace.toString();
        }

        public SearchEndpoint(String str, String str2, ByteString byteString) {
            super(ADAPTER, byteString);
            this.query = str;
            this.params = str2;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.query = this.query;
            builder.params = this.params;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class WatchPlaylistEndpoint extends Message<WatchPlaylistEndpoint, Builder> {
        public static final ProtoAdapter<WatchPlaylistEndpoint> ADAPTER = new a();
        public static final String DEFAULT_PLAYLISTID = "";
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String playlistId;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<WatchPlaylistEndpoint, Builder> {
            public String playlistId;

            public Builder playlistId(String str) {
                this.playlistId = str;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public WatchPlaylistEndpoint build() {
                return new WatchPlaylistEndpoint(this.playlistId, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, WatchPlaylistEndpoint.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public WatchPlaylistEndpoint decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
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
            public void encode(ProtoWriter protoWriter, WatchPlaylistEndpoint watchPlaylistEndpoint) {
                String str = watchPlaylistEndpoint.playlistId;
                if (str != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
                }
                protoWriter.writeBytes(watchPlaylistEndpoint.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(WatchPlaylistEndpoint watchPlaylistEndpoint) {
                int i;
                String str = watchPlaylistEndpoint.playlistId;
                if (str != null) {
                    i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
                } else {
                    i = 0;
                }
                return i + watchPlaylistEndpoint.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public WatchPlaylistEndpoint redact(WatchPlaylistEndpoint watchPlaylistEndpoint) {
                Builder newBuilder = watchPlaylistEndpoint.newBuilder();
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public WatchPlaylistEndpoint(String str) {
            this(str, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof WatchPlaylistEndpoint)) {
                return false;
            }
            WatchPlaylistEndpoint watchPlaylistEndpoint = (WatchPlaylistEndpoint) obj;
            if (unknownFields().equals(watchPlaylistEndpoint.unknownFields()) && Internal.equals(this.playlistId, watchPlaylistEndpoint.playlistId)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                String str = this.playlistId;
                if (str != null) {
                    i = str.hashCode();
                } else {
                    i = 0;
                }
                int i3 = hashCode + i;
                this.hashCode = i3;
                return i3;
            }
            return i2;
        }

        @Override // com.squareup.wire.Message
        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.playlistId != null) {
                sb.append(", playlistId=");
                sb.append(this.playlistId);
            }
            StringBuilder replace = sb.replace(0, 2, "WatchPlaylistEndpoint{");
            replace.append('}');
            return replace.toString();
        }

        public WatchPlaylistEndpoint(String str, ByteString byteString) {
            super(ADAPTER, byteString);
            this.playlistId = str;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.playlistId = this.playlistId;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, SearchEndpointContainer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public SearchEndpointContainer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 48687709) {
                        if (nextTag != 52666186) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.watchPlaylistEndpoint(WatchPlaylistEndpoint.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.searchEndpoint(SearchEndpoint.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, SearchEndpointContainer searchEndpointContainer) {
            WatchPlaylistEndpoint watchPlaylistEndpoint = searchEndpointContainer.watchPlaylistEndpoint;
            if (watchPlaylistEndpoint != null) {
                WatchPlaylistEndpoint.ADAPTER.encodeWithTag(protoWriter, 52666186, watchPlaylistEndpoint);
            }
            SearchEndpoint searchEndpoint = searchEndpointContainer.searchEndpoint;
            if (searchEndpoint != null) {
                SearchEndpoint.ADAPTER.encodeWithTag(protoWriter, 48687709, searchEndpoint);
            }
            protoWriter.writeBytes(searchEndpointContainer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(SearchEndpointContainer searchEndpointContainer) {
            int i;
            WatchPlaylistEndpoint watchPlaylistEndpoint = searchEndpointContainer.watchPlaylistEndpoint;
            int i2 = 0;
            if (watchPlaylistEndpoint != null) {
                i = WatchPlaylistEndpoint.ADAPTER.encodedSizeWithTag(52666186, watchPlaylistEndpoint);
            } else {
                i = 0;
            }
            SearchEndpoint searchEndpoint = searchEndpointContainer.searchEndpoint;
            if (searchEndpoint != null) {
                i2 = SearchEndpoint.ADAPTER.encodedSizeWithTag(48687709, searchEndpoint);
            }
            return i + i2 + searchEndpointContainer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public SearchEndpointContainer redact(SearchEndpointContainer searchEndpointContainer) {
            Builder newBuilder = searchEndpointContainer.newBuilder();
            WatchPlaylistEndpoint watchPlaylistEndpoint = newBuilder.watchPlaylistEndpoint;
            if (watchPlaylistEndpoint != null) {
                newBuilder.watchPlaylistEndpoint = WatchPlaylistEndpoint.ADAPTER.redact(watchPlaylistEndpoint);
            }
            SearchEndpoint searchEndpoint = newBuilder.searchEndpoint;
            if (searchEndpoint != null) {
                newBuilder.searchEndpoint = SearchEndpoint.ADAPTER.redact(searchEndpoint);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public SearchEndpointContainer(WatchPlaylistEndpoint watchPlaylistEndpoint, SearchEndpoint searchEndpoint) {
        this(watchPlaylistEndpoint, searchEndpoint, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SearchEndpointContainer)) {
            return false;
        }
        SearchEndpointContainer searchEndpointContainer = (SearchEndpointContainer) obj;
        if (unknownFields().equals(searchEndpointContainer.unknownFields()) && Internal.equals(this.watchPlaylistEndpoint, searchEndpointContainer.watchPlaylistEndpoint) && Internal.equals(this.searchEndpoint, searchEndpointContainer.searchEndpoint)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            WatchPlaylistEndpoint watchPlaylistEndpoint = this.watchPlaylistEndpoint;
            int i3 = 0;
            if (watchPlaylistEndpoint != null) {
                i = watchPlaylistEndpoint.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            SearchEndpoint searchEndpoint = this.searchEndpoint;
            if (searchEndpoint != null) {
                i3 = searchEndpoint.hashCode();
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
        if (this.watchPlaylistEndpoint != null) {
            sb.append(", watchPlaylistEndpoint=");
            sb.append(this.watchPlaylistEndpoint);
        }
        if (this.searchEndpoint != null) {
            sb.append(", searchEndpoint=");
            sb.append(this.searchEndpoint);
        }
        StringBuilder replace = sb.replace(0, 2, "SearchEndpointContainer{");
        replace.append('}');
        return replace.toString();
    }

    public SearchEndpointContainer(WatchPlaylistEndpoint watchPlaylistEndpoint, SearchEndpoint searchEndpoint, ByteString byteString) {
        super(ADAPTER, byteString);
        this.watchPlaylistEndpoint = watchPlaylistEndpoint;
        this.searchEndpoint = searchEndpoint;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.watchPlaylistEndpoint = this.watchPlaylistEndpoint;
        builder.searchEndpoint = this.searchEndpoint;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
