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
public final class WatchCardCompatRenderer extends Message<WatchCardCompatRenderer, Builder> {
    public static final ProtoAdapter<WatchCardCompatRenderer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.WatchCardCompatRenderer$WatchCardDetail#ADAPTER", tag = 18)
    public final WatchCardDetail container;
    @WireField(adapter = "com.youtube.proto.WatchCardMeta#ADAPTER", tag = 3)
    public final WatchCardMeta meta;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<WatchCardCompatRenderer, Builder> {
        public WatchCardDetail container;
        public WatchCardMeta meta;

        public Builder container(WatchCardDetail watchCardDetail) {
            this.container = watchCardDetail;
            return this;
        }

        public Builder meta(WatchCardMeta watchCardMeta) {
            this.meta = watchCardMeta;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public WatchCardCompatRenderer build() {
            return new WatchCardCompatRenderer(this.container, this.meta, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class WatchCardDetail extends Message<WatchCardDetail, Builder> {
        public static final ProtoAdapter<WatchCardDetail> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.NavigationEndpointContainer#ADAPTER", tag = 4)
        public final NavigationEndpointContainer endpointContainer;
        @WireField(adapter = "com.youtube.proto.WatchCardRenderer#ADAPTER", tag = 1)
        public final WatchCardRenderer renderer;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<WatchCardDetail, Builder> {
            public NavigationEndpointContainer endpointContainer;
            public WatchCardRenderer renderer;

            public Builder endpointContainer(NavigationEndpointContainer navigationEndpointContainer) {
                this.endpointContainer = navigationEndpointContainer;
                return this;
            }

            public Builder renderer(WatchCardRenderer watchCardRenderer) {
                this.renderer = watchCardRenderer;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public WatchCardDetail build() {
                return new WatchCardDetail(this.renderer, this.endpointContainer, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, WatchCardDetail.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public WatchCardDetail decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            if (nextTag != 4) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.endpointContainer(NavigationEndpointContainer.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.renderer(WatchCardRenderer.ADAPTER.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, WatchCardDetail watchCardDetail) {
                WatchCardRenderer watchCardRenderer = watchCardDetail.renderer;
                if (watchCardRenderer != null) {
                    WatchCardRenderer.ADAPTER.encodeWithTag(protoWriter, 1, watchCardRenderer);
                }
                NavigationEndpointContainer navigationEndpointContainer = watchCardDetail.endpointContainer;
                if (navigationEndpointContainer != null) {
                    NavigationEndpointContainer.ADAPTER.encodeWithTag(protoWriter, 4, navigationEndpointContainer);
                }
                protoWriter.writeBytes(watchCardDetail.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(WatchCardDetail watchCardDetail) {
                int i;
                WatchCardRenderer watchCardRenderer = watchCardDetail.renderer;
                int i2 = 0;
                if (watchCardRenderer != null) {
                    i = WatchCardRenderer.ADAPTER.encodedSizeWithTag(1, watchCardRenderer);
                } else {
                    i = 0;
                }
                NavigationEndpointContainer navigationEndpointContainer = watchCardDetail.endpointContainer;
                if (navigationEndpointContainer != null) {
                    i2 = NavigationEndpointContainer.ADAPTER.encodedSizeWithTag(4, navigationEndpointContainer);
                }
                return i + i2 + watchCardDetail.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public WatchCardDetail redact(WatchCardDetail watchCardDetail) {
                Builder newBuilder = watchCardDetail.newBuilder();
                WatchCardRenderer watchCardRenderer = newBuilder.renderer;
                if (watchCardRenderer != null) {
                    newBuilder.renderer = WatchCardRenderer.ADAPTER.redact(watchCardRenderer);
                }
                NavigationEndpointContainer navigationEndpointContainer = newBuilder.endpointContainer;
                if (navigationEndpointContainer != null) {
                    newBuilder.endpointContainer = NavigationEndpointContainer.ADAPTER.redact(navigationEndpointContainer);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public WatchCardDetail(WatchCardRenderer watchCardRenderer, NavigationEndpointContainer navigationEndpointContainer) {
            this(watchCardRenderer, navigationEndpointContainer, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof WatchCardDetail)) {
                return false;
            }
            WatchCardDetail watchCardDetail = (WatchCardDetail) obj;
            if (unknownFields().equals(watchCardDetail.unknownFields()) && Internal.equals(this.renderer, watchCardDetail.renderer) && Internal.equals(this.endpointContainer, watchCardDetail.endpointContainer)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                WatchCardRenderer watchCardRenderer = this.renderer;
                int i3 = 0;
                if (watchCardRenderer != null) {
                    i = watchCardRenderer.hashCode();
                } else {
                    i = 0;
                }
                int i4 = (hashCode + i) * 37;
                NavigationEndpointContainer navigationEndpointContainer = this.endpointContainer;
                if (navigationEndpointContainer != null) {
                    i3 = navigationEndpointContainer.hashCode();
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
            if (this.renderer != null) {
                sb.append(", renderer=");
                sb.append(this.renderer);
            }
            if (this.endpointContainer != null) {
                sb.append(", endpointContainer=");
                sb.append(this.endpointContainer);
            }
            StringBuilder replace = sb.replace(0, 2, "WatchCardDetail{");
            replace.append('}');
            return replace.toString();
        }

        public WatchCardDetail(WatchCardRenderer watchCardRenderer, NavigationEndpointContainer navigationEndpointContainer, ByteString byteString) {
            super(ADAPTER, byteString);
            this.renderer = watchCardRenderer;
            this.endpointContainer = navigationEndpointContainer;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.renderer = this.renderer;
            builder.endpointContainer = this.endpointContainer;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, WatchCardCompatRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public WatchCardCompatRenderer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 3) {
                        if (nextTag != 18) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.container(WatchCardDetail.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.meta(WatchCardMeta.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, WatchCardCompatRenderer watchCardCompatRenderer) {
            WatchCardDetail watchCardDetail = watchCardCompatRenderer.container;
            if (watchCardDetail != null) {
                WatchCardDetail.ADAPTER.encodeWithTag(protoWriter, 18, watchCardDetail);
            }
            WatchCardMeta watchCardMeta = watchCardCompatRenderer.meta;
            if (watchCardMeta != null) {
                WatchCardMeta.ADAPTER.encodeWithTag(protoWriter, 3, watchCardMeta);
            }
            protoWriter.writeBytes(watchCardCompatRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(WatchCardCompatRenderer watchCardCompatRenderer) {
            int i;
            WatchCardDetail watchCardDetail = watchCardCompatRenderer.container;
            int i2 = 0;
            if (watchCardDetail != null) {
                i = WatchCardDetail.ADAPTER.encodedSizeWithTag(18, watchCardDetail);
            } else {
                i = 0;
            }
            WatchCardMeta watchCardMeta = watchCardCompatRenderer.meta;
            if (watchCardMeta != null) {
                i2 = WatchCardMeta.ADAPTER.encodedSizeWithTag(3, watchCardMeta);
            }
            return i + i2 + watchCardCompatRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public WatchCardCompatRenderer redact(WatchCardCompatRenderer watchCardCompatRenderer) {
            Builder newBuilder = watchCardCompatRenderer.newBuilder();
            WatchCardDetail watchCardDetail = newBuilder.container;
            if (watchCardDetail != null) {
                newBuilder.container = WatchCardDetail.ADAPTER.redact(watchCardDetail);
            }
            WatchCardMeta watchCardMeta = newBuilder.meta;
            if (watchCardMeta != null) {
                newBuilder.meta = WatchCardMeta.ADAPTER.redact(watchCardMeta);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public WatchCardCompatRenderer(WatchCardDetail watchCardDetail, WatchCardMeta watchCardMeta) {
        this(watchCardDetail, watchCardMeta, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WatchCardCompatRenderer)) {
            return false;
        }
        WatchCardCompatRenderer watchCardCompatRenderer = (WatchCardCompatRenderer) obj;
        if (unknownFields().equals(watchCardCompatRenderer.unknownFields()) && Internal.equals(this.container, watchCardCompatRenderer.container) && Internal.equals(this.meta, watchCardCompatRenderer.meta)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            WatchCardDetail watchCardDetail = this.container;
            int i3 = 0;
            if (watchCardDetail != null) {
                i = watchCardDetail.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            WatchCardMeta watchCardMeta = this.meta;
            if (watchCardMeta != null) {
                i3 = watchCardMeta.hashCode();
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
        if (this.container != null) {
            sb.append(", container=");
            sb.append(this.container);
        }
        if (this.meta != null) {
            sb.append(", meta=");
            sb.append(this.meta);
        }
        StringBuilder replace = sb.replace(0, 2, "WatchCardCompatRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public WatchCardCompatRenderer(WatchCardDetail watchCardDetail, WatchCardMeta watchCardMeta, ByteString byteString) {
        super(ADAPTER, byteString);
        this.container = watchCardDetail;
        this.meta = watchCardMeta;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.container = this.container;
        builder.meta = this.meta;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
