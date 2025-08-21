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
public final class EndpointRender extends Message<EndpointRender, Builder> {
    public static final ProtoAdapter<EndpointRender> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.EndpointRender$BrowseEndpoint#ADAPTER", tag = 48687626)
    public final BrowseEndpoint browse;
    @WireField(adapter = "com.youtube.proto.EndpointRender$Metadata#ADAPTER", tag = 2)
    public final Metadata meta;
    @WireField(adapter = "com.youtube.proto.EndpointRender$UrlEndpoint#ADAPTER", tag = 49679253)
    public final UrlEndpoint url;
    @WireField(adapter = "com.youtube.proto.EndpointRender$WatchEndpoint#ADAPTER", tag = 48687757)
    public final WatchEndpoint watch;

    /* loaded from: classes5.dex */
    public static final class BrowseEndpoint extends Message<BrowseEndpoint, Builder> {
        public static final ProtoAdapter<BrowseEndpoint> ADAPTER = new a();
        public static final String DEFAULT_BROWSEID = "";
        public static final String DEFAULT_CANONICALBASEURL = "";
        public static final String DEFAULT_PARAMS = "";
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final String browseId;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
        public final String canonicalBaseUrl;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
        public final String params;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<BrowseEndpoint, Builder> {
            public String browseId;
            public String canonicalBaseUrl;
            public String params;

            public Builder browseId(String str) {
                this.browseId = str;
                return this;
            }

            public Builder canonicalBaseUrl(String str) {
                this.canonicalBaseUrl = str;
                return this;
            }

            public Builder params(String str) {
                this.params = str;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public BrowseEndpoint build() {
                return new BrowseEndpoint(this.browseId, this.params, this.canonicalBaseUrl, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, BrowseEndpoint.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public BrowseEndpoint decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                if (nextTag != 4) {
                                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.canonicalBaseUrl(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.params(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.browseId(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, BrowseEndpoint browseEndpoint) {
                String str = browseEndpoint.browseId;
                if (str != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
                }
                String str2 = browseEndpoint.params;
                if (str2 != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, str2);
                }
                String str3 = browseEndpoint.canonicalBaseUrl;
                if (str3 != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, str3);
                }
                protoWriter.writeBytes(browseEndpoint.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(BrowseEndpoint browseEndpoint) {
                int i;
                int i2;
                String str = browseEndpoint.browseId;
                int i3 = 0;
                if (str != null) {
                    i = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
                } else {
                    i = 0;
                }
                String str2 = browseEndpoint.params;
                if (str2 != null) {
                    i2 = ProtoAdapter.STRING.encodedSizeWithTag(3, str2);
                } else {
                    i2 = 0;
                }
                int i4 = i + i2;
                String str3 = browseEndpoint.canonicalBaseUrl;
                if (str3 != null) {
                    i3 = ProtoAdapter.STRING.encodedSizeWithTag(4, str3);
                }
                return i4 + i3 + browseEndpoint.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public BrowseEndpoint redact(BrowseEndpoint browseEndpoint) {
                Builder newBuilder = browseEndpoint.newBuilder();
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public BrowseEndpoint(String str, String str2, String str3) {
            this(str, str2, str3, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BrowseEndpoint)) {
                return false;
            }
            BrowseEndpoint browseEndpoint = (BrowseEndpoint) obj;
            if (unknownFields().equals(browseEndpoint.unknownFields()) && Internal.equals(this.browseId, browseEndpoint.browseId) && Internal.equals(this.params, browseEndpoint.params) && Internal.equals(this.canonicalBaseUrl, browseEndpoint.canonicalBaseUrl)) {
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
                String str = this.browseId;
                int i4 = 0;
                if (str != null) {
                    i = str.hashCode();
                } else {
                    i = 0;
                }
                int i5 = (hashCode + i) * 37;
                String str2 = this.params;
                if (str2 != null) {
                    i2 = str2.hashCode();
                } else {
                    i2 = 0;
                }
                int i6 = (i5 + i2) * 37;
                String str3 = this.canonicalBaseUrl;
                if (str3 != null) {
                    i4 = str3.hashCode();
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
            if (this.browseId != null) {
                sb.append(", browseId=");
                sb.append(this.browseId);
            }
            if (this.params != null) {
                sb.append(", params=");
                sb.append(this.params);
            }
            if (this.canonicalBaseUrl != null) {
                sb.append(", canonicalBaseUrl=");
                sb.append(this.canonicalBaseUrl);
            }
            StringBuilder replace = sb.replace(0, 2, "BrowseEndpoint{");
            replace.append('}');
            return replace.toString();
        }

        public BrowseEndpoint(String str, String str2, String str3, ByteString byteString) {
            super(ADAPTER, byteString);
            this.browseId = str;
            this.params = str2;
            this.canonicalBaseUrl = str3;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.browseId = this.browseId;
            builder.params = this.params;
            builder.canonicalBaseUrl = this.canonicalBaseUrl;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<EndpointRender, Builder> {
        public BrowseEndpoint browse;
        public Metadata meta;
        public UrlEndpoint url;
        public WatchEndpoint watch;

        public Builder browse(BrowseEndpoint browseEndpoint) {
            this.browse = browseEndpoint;
            return this;
        }

        public Builder meta(Metadata metadata) {
            this.meta = metadata;
            return this;
        }

        public Builder url(UrlEndpoint urlEndpoint) {
            this.url = urlEndpoint;
            return this;
        }

        public Builder watch(WatchEndpoint watchEndpoint) {
            this.watch = watchEndpoint;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public EndpointRender build() {
            return new EndpointRender(this.meta, this.browse, this.watch, this.url, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class Metadata extends Message<Metadata, Builder> {
        public static final ProtoAdapter<Metadata> ADAPTER = new a();
        public static final Integer DEFAULT_ID = 0;
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
        public final Integer id;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<Metadata, Builder> {
            public Integer id;

            public Builder id(Integer num) {
                this.id = num;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public Metadata build() {
                return new Metadata(this.id, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, Metadata.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public Metadata decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.id(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, Metadata metadata) {
                Integer num = metadata.id;
                if (num != null) {
                    ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, num);
                }
                protoWriter.writeBytes(metadata.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(Metadata metadata) {
                int i;
                Integer num = metadata.id;
                if (num != null) {
                    i = ProtoAdapter.INT32.encodedSizeWithTag(1, num);
                } else {
                    i = 0;
                }
                return i + metadata.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public Metadata redact(Metadata metadata) {
                Builder newBuilder = metadata.newBuilder();
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public Metadata(Integer num) {
            this(num, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Metadata)) {
                return false;
            }
            Metadata metadata = (Metadata) obj;
            if (unknownFields().equals(metadata.unknownFields()) && Internal.equals(this.id, metadata.id)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                Integer num = this.id;
                if (num != null) {
                    i = num.hashCode();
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
            if (this.id != null) {
                sb.append(", id=");
                sb.append(this.id);
            }
            StringBuilder replace = sb.replace(0, 2, "Metadata{");
            replace.append('}');
            return replace.toString();
        }

        public Metadata(Integer num, ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = num;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.id = this.id;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class UrlEndpoint extends Message<UrlEndpoint, Builder> {
        public static final ProtoAdapter<UrlEndpoint> ADAPTER = new a();
        public static final String DEFAULT_URL = "";
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String url;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<UrlEndpoint, Builder> {
            public String url;

            public Builder url(String str) {
                this.url = str;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public UrlEndpoint build() {
                return new UrlEndpoint(this.url, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, UrlEndpoint.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public UrlEndpoint decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.url(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, UrlEndpoint urlEndpoint) {
                String str = urlEndpoint.url;
                if (str != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
                }
                protoWriter.writeBytes(urlEndpoint.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(UrlEndpoint urlEndpoint) {
                int i;
                String str = urlEndpoint.url;
                if (str != null) {
                    i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
                } else {
                    i = 0;
                }
                return i + urlEndpoint.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public UrlEndpoint redact(UrlEndpoint urlEndpoint) {
                Builder newBuilder = urlEndpoint.newBuilder();
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public UrlEndpoint(String str) {
            this(str, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UrlEndpoint)) {
                return false;
            }
            UrlEndpoint urlEndpoint = (UrlEndpoint) obj;
            if (unknownFields().equals(urlEndpoint.unknownFields()) && Internal.equals(this.url, urlEndpoint.url)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                String str = this.url;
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
            if (this.url != null) {
                sb.append(", url=");
                sb.append(this.url);
            }
            StringBuilder replace = sb.replace(0, 2, "UrlEndpoint{");
            replace.append('}');
            return replace.toString();
        }

        public UrlEndpoint(String str, ByteString byteString) {
            super(ADAPTER, byteString);
            this.url = str;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.url = this.url;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class WatchEndpoint extends Message<WatchEndpoint, Builder> {
        public static final ProtoAdapter<WatchEndpoint> ADAPTER = new a();
        public static final String DEFAULT_PARAMS = "";
        public static final String DEFAULT_PLAYLISTID = "";
        public static final String DEFAULT_VIDEOID = "";
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
        public final String params;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final String playlistId;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String videoId;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<WatchEndpoint, Builder> {
            public String params;
            public String playlistId;
            public String videoId;

            public Builder params(String str) {
                this.params = str;
                return this;
            }

            public Builder playlistId(String str) {
                this.playlistId = str;
                return this;
            }

            public Builder videoId(String str) {
                this.videoId = str;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public WatchEndpoint build() {
                return new WatchEndpoint(this.videoId, this.playlistId, this.params, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, WatchEndpoint.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public WatchEndpoint decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            if (nextTag != 2) {
                                if (nextTag != 5) {
                                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.params(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.playlistId(ProtoAdapter.STRING.decode(protoReader));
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
            public void encode(ProtoWriter protoWriter, WatchEndpoint watchEndpoint) {
                String str = watchEndpoint.videoId;
                if (str != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
                }
                String str2 = watchEndpoint.playlistId;
                if (str2 != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str2);
                }
                String str3 = watchEndpoint.params;
                if (str3 != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, str3);
                }
                protoWriter.writeBytes(watchEndpoint.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(WatchEndpoint watchEndpoint) {
                int i;
                int i2;
                String str = watchEndpoint.videoId;
                int i3 = 0;
                if (str != null) {
                    i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
                } else {
                    i = 0;
                }
                String str2 = watchEndpoint.playlistId;
                if (str2 != null) {
                    i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str2);
                } else {
                    i2 = 0;
                }
                int i4 = i + i2;
                String str3 = watchEndpoint.params;
                if (str3 != null) {
                    i3 = ProtoAdapter.STRING.encodedSizeWithTag(5, str3);
                }
                return i4 + i3 + watchEndpoint.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public WatchEndpoint redact(WatchEndpoint watchEndpoint) {
                Builder newBuilder = watchEndpoint.newBuilder();
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public WatchEndpoint(String str, String str2, String str3) {
            this(str, str2, str3, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof WatchEndpoint)) {
                return false;
            }
            WatchEndpoint watchEndpoint = (WatchEndpoint) obj;
            if (unknownFields().equals(watchEndpoint.unknownFields()) && Internal.equals(this.videoId, watchEndpoint.videoId) && Internal.equals(this.playlistId, watchEndpoint.playlistId) && Internal.equals(this.params, watchEndpoint.params)) {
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
                String str = this.videoId;
                int i4 = 0;
                if (str != null) {
                    i = str.hashCode();
                } else {
                    i = 0;
                }
                int i5 = (hashCode + i) * 37;
                String str2 = this.playlistId;
                if (str2 != null) {
                    i2 = str2.hashCode();
                } else {
                    i2 = 0;
                }
                int i6 = (i5 + i2) * 37;
                String str3 = this.params;
                if (str3 != null) {
                    i4 = str3.hashCode();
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
            if (this.videoId != null) {
                sb.append(", videoId=");
                sb.append(this.videoId);
            }
            if (this.playlistId != null) {
                sb.append(", playlistId=");
                sb.append(this.playlistId);
            }
            if (this.params != null) {
                sb.append(", params=");
                sb.append(this.params);
            }
            StringBuilder replace = sb.replace(0, 2, "WatchEndpoint{");
            replace.append('}');
            return replace.toString();
        }

        public WatchEndpoint(String str, String str2, String str3, ByteString byteString) {
            super(ADAPTER, byteString);
            this.videoId = str;
            this.playlistId = str2;
            this.params = str3;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.videoId = this.videoId;
            builder.playlistId = this.playlistId;
            builder.params = this.params;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, EndpointRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public EndpointRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 2) {
                        if (nextTag != 48687626) {
                            if (nextTag != 48687757) {
                                if (nextTag != 49679253) {
                                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.url(UrlEndpoint.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.watch(WatchEndpoint.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.browse(BrowseEndpoint.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.meta(Metadata.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, EndpointRender endpointRender) {
            Metadata metadata = endpointRender.meta;
            if (metadata != null) {
                Metadata.ADAPTER.encodeWithTag(protoWriter, 2, metadata);
            }
            BrowseEndpoint browseEndpoint = endpointRender.browse;
            if (browseEndpoint != null) {
                BrowseEndpoint.ADAPTER.encodeWithTag(protoWriter, 48687626, browseEndpoint);
            }
            WatchEndpoint watchEndpoint = endpointRender.watch;
            if (watchEndpoint != null) {
                WatchEndpoint.ADAPTER.encodeWithTag(protoWriter, 48687757, watchEndpoint);
            }
            UrlEndpoint urlEndpoint = endpointRender.url;
            if (urlEndpoint != null) {
                UrlEndpoint.ADAPTER.encodeWithTag(protoWriter, 49679253, urlEndpoint);
            }
            protoWriter.writeBytes(endpointRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(EndpointRender endpointRender) {
            int i;
            int i2;
            int i3;
            Metadata metadata = endpointRender.meta;
            int i4 = 0;
            if (metadata != null) {
                i = Metadata.ADAPTER.encodedSizeWithTag(2, metadata);
            } else {
                i = 0;
            }
            BrowseEndpoint browseEndpoint = endpointRender.browse;
            if (browseEndpoint != null) {
                i2 = BrowseEndpoint.ADAPTER.encodedSizeWithTag(48687626, browseEndpoint);
            } else {
                i2 = 0;
            }
            int i5 = i + i2;
            WatchEndpoint watchEndpoint = endpointRender.watch;
            if (watchEndpoint != null) {
                i3 = WatchEndpoint.ADAPTER.encodedSizeWithTag(48687757, watchEndpoint);
            } else {
                i3 = 0;
            }
            int i6 = i5 + i3;
            UrlEndpoint urlEndpoint = endpointRender.url;
            if (urlEndpoint != null) {
                i4 = UrlEndpoint.ADAPTER.encodedSizeWithTag(49679253, urlEndpoint);
            }
            return i6 + i4 + endpointRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public EndpointRender redact(EndpointRender endpointRender) {
            Builder newBuilder = endpointRender.newBuilder();
            Metadata metadata = newBuilder.meta;
            if (metadata != null) {
                newBuilder.meta = Metadata.ADAPTER.redact(metadata);
            }
            BrowseEndpoint browseEndpoint = newBuilder.browse;
            if (browseEndpoint != null) {
                newBuilder.browse = BrowseEndpoint.ADAPTER.redact(browseEndpoint);
            }
            WatchEndpoint watchEndpoint = newBuilder.watch;
            if (watchEndpoint != null) {
                newBuilder.watch = WatchEndpoint.ADAPTER.redact(watchEndpoint);
            }
            UrlEndpoint urlEndpoint = newBuilder.url;
            if (urlEndpoint != null) {
                newBuilder.url = UrlEndpoint.ADAPTER.redact(urlEndpoint);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public EndpointRender(Metadata metadata, BrowseEndpoint browseEndpoint, WatchEndpoint watchEndpoint, UrlEndpoint urlEndpoint) {
        this(metadata, browseEndpoint, watchEndpoint, urlEndpoint, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EndpointRender)) {
            return false;
        }
        EndpointRender endpointRender = (EndpointRender) obj;
        if (unknownFields().equals(endpointRender.unknownFields()) && Internal.equals(this.meta, endpointRender.meta) && Internal.equals(this.browse, endpointRender.browse) && Internal.equals(this.watch, endpointRender.watch) && Internal.equals(this.url, endpointRender.url)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = this.hashCode;
        if (i4 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Metadata metadata = this.meta;
            int i5 = 0;
            if (metadata != null) {
                i = metadata.hashCode();
            } else {
                i = 0;
            }
            int i6 = (hashCode + i) * 37;
            BrowseEndpoint browseEndpoint = this.browse;
            if (browseEndpoint != null) {
                i2 = browseEndpoint.hashCode();
            } else {
                i2 = 0;
            }
            int i7 = (i6 + i2) * 37;
            WatchEndpoint watchEndpoint = this.watch;
            if (watchEndpoint != null) {
                i3 = watchEndpoint.hashCode();
            } else {
                i3 = 0;
            }
            int i8 = (i7 + i3) * 37;
            UrlEndpoint urlEndpoint = this.url;
            if (urlEndpoint != null) {
                i5 = urlEndpoint.hashCode();
            }
            int i9 = i8 + i5;
            this.hashCode = i9;
            return i9;
        }
        return i4;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.meta != null) {
            sb.append(", meta=");
            sb.append(this.meta);
        }
        if (this.browse != null) {
            sb.append(", browse=");
            sb.append(this.browse);
        }
        if (this.watch != null) {
            sb.append(", watch=");
            sb.append(this.watch);
        }
        if (this.url != null) {
            sb.append(", url=");
            sb.append(this.url);
        }
        StringBuilder replace = sb.replace(0, 2, "EndpointRender{");
        replace.append('}');
        return replace.toString();
    }

    public EndpointRender(Metadata metadata, BrowseEndpoint browseEndpoint, WatchEndpoint watchEndpoint, UrlEndpoint urlEndpoint, ByteString byteString) {
        super(ADAPTER, byteString);
        this.meta = metadata;
        this.browse = browseEndpoint;
        this.watch = watchEndpoint;
        this.url = urlEndpoint;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.meta = this.meta;
        builder.browse = this.browse;
        builder.watch = this.watch;
        builder.url = this.url;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
