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
public final class WatchCardRenderer extends Message<WatchCardRenderer, Builder> {
    public static final ProtoAdapter<WatchCardRenderer> ADAPTER = new a();
    public static final String DEFAULT_MIXWATCHENDPOINTURL = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ChannelThumbnailWithLinkRenderer#ADAPTER", tag = 3)
    public final ChannelThumbnailWithLinkRenderer channelRenderer;
    @WireField(adapter = "com.youtube.proto.WatchCardCoverRenderer#ADAPTER", tag = 1)
    public final WatchCardCoverRenderer coverRenderer;
    @WireField(adapter = "com.youtube.proto.NavigationEndpointContainer#ADAPTER", tag = 4)
    public final NavigationEndpointContainer endpointContainer;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String mixWatchEndPointUrl;
    @WireField(adapter = "com.youtube.proto.WatchCardTitleRenderer#ADAPTER", tag = 2)
    public final WatchCardTitleRenderer titleRenderer;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<WatchCardRenderer, Builder> {
        public ChannelThumbnailWithLinkRenderer channelRenderer;
        public WatchCardCoverRenderer coverRenderer;
        public NavigationEndpointContainer endpointContainer;
        public String mixWatchEndPointUrl;
        public WatchCardTitleRenderer titleRenderer;

        public Builder channelRenderer(ChannelThumbnailWithLinkRenderer channelThumbnailWithLinkRenderer) {
            this.channelRenderer = channelThumbnailWithLinkRenderer;
            return this;
        }

        public Builder coverRenderer(WatchCardCoverRenderer watchCardCoverRenderer) {
            this.coverRenderer = watchCardCoverRenderer;
            return this;
        }

        public Builder endpointContainer(NavigationEndpointContainer navigationEndpointContainer) {
            this.endpointContainer = navigationEndpointContainer;
            return this;
        }

        public Builder mixWatchEndPointUrl(String str) {
            this.mixWatchEndPointUrl = str;
            return this;
        }

        public Builder titleRenderer(WatchCardTitleRenderer watchCardTitleRenderer) {
            this.titleRenderer = watchCardTitleRenderer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public WatchCardRenderer build() {
            return new WatchCardRenderer(this.coverRenderer, this.titleRenderer, this.channelRenderer, this.mixWatchEndPointUrl, this.endpointContainer, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, WatchCardRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public WatchCardRenderer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                if (nextTag != 4) {
                                    if (nextTag != 6) {
                                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.mixWatchEndPointUrl(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.endpointContainer(NavigationEndpointContainer.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.channelRenderer(ChannelThumbnailWithLinkRenderer.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.titleRenderer(WatchCardTitleRenderer.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.coverRenderer(WatchCardCoverRenderer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, WatchCardRenderer watchCardRenderer) {
            WatchCardCoverRenderer watchCardCoverRenderer = watchCardRenderer.coverRenderer;
            if (watchCardCoverRenderer != null) {
                WatchCardCoverRenderer.ADAPTER.encodeWithTag(protoWriter, 1, watchCardCoverRenderer);
            }
            WatchCardTitleRenderer watchCardTitleRenderer = watchCardRenderer.titleRenderer;
            if (watchCardTitleRenderer != null) {
                WatchCardTitleRenderer.ADAPTER.encodeWithTag(protoWriter, 2, watchCardTitleRenderer);
            }
            ChannelThumbnailWithLinkRenderer channelThumbnailWithLinkRenderer = watchCardRenderer.channelRenderer;
            if (channelThumbnailWithLinkRenderer != null) {
                ChannelThumbnailWithLinkRenderer.ADAPTER.encodeWithTag(protoWriter, 3, channelThumbnailWithLinkRenderer);
            }
            String str = watchCardRenderer.mixWatchEndPointUrl;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, str);
            }
            NavigationEndpointContainer navigationEndpointContainer = watchCardRenderer.endpointContainer;
            if (navigationEndpointContainer != null) {
                NavigationEndpointContainer.ADAPTER.encodeWithTag(protoWriter, 4, navigationEndpointContainer);
            }
            protoWriter.writeBytes(watchCardRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(WatchCardRenderer watchCardRenderer) {
            int i;
            int i2;
            int i3;
            int i4;
            WatchCardCoverRenderer watchCardCoverRenderer = watchCardRenderer.coverRenderer;
            int i5 = 0;
            if (watchCardCoverRenderer != null) {
                i = WatchCardCoverRenderer.ADAPTER.encodedSizeWithTag(1, watchCardCoverRenderer);
            } else {
                i = 0;
            }
            WatchCardTitleRenderer watchCardTitleRenderer = watchCardRenderer.titleRenderer;
            if (watchCardTitleRenderer != null) {
                i2 = WatchCardTitleRenderer.ADAPTER.encodedSizeWithTag(2, watchCardTitleRenderer);
            } else {
                i2 = 0;
            }
            int i6 = i + i2;
            ChannelThumbnailWithLinkRenderer channelThumbnailWithLinkRenderer = watchCardRenderer.channelRenderer;
            if (channelThumbnailWithLinkRenderer != null) {
                i3 = ChannelThumbnailWithLinkRenderer.ADAPTER.encodedSizeWithTag(3, channelThumbnailWithLinkRenderer);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            String str = watchCardRenderer.mixWatchEndPointUrl;
            if (str != null) {
                i4 = ProtoAdapter.STRING.encodedSizeWithTag(6, str);
            } else {
                i4 = 0;
            }
            int i8 = i7 + i4;
            NavigationEndpointContainer navigationEndpointContainer = watchCardRenderer.endpointContainer;
            if (navigationEndpointContainer != null) {
                i5 = NavigationEndpointContainer.ADAPTER.encodedSizeWithTag(4, navigationEndpointContainer);
            }
            return i8 + i5 + watchCardRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public WatchCardRenderer redact(WatchCardRenderer watchCardRenderer) {
            Builder newBuilder = watchCardRenderer.newBuilder();
            WatchCardCoverRenderer watchCardCoverRenderer = newBuilder.coverRenderer;
            if (watchCardCoverRenderer != null) {
                newBuilder.coverRenderer = WatchCardCoverRenderer.ADAPTER.redact(watchCardCoverRenderer);
            }
            WatchCardTitleRenderer watchCardTitleRenderer = newBuilder.titleRenderer;
            if (watchCardTitleRenderer != null) {
                newBuilder.titleRenderer = WatchCardTitleRenderer.ADAPTER.redact(watchCardTitleRenderer);
            }
            ChannelThumbnailWithLinkRenderer channelThumbnailWithLinkRenderer = newBuilder.channelRenderer;
            if (channelThumbnailWithLinkRenderer != null) {
                newBuilder.channelRenderer = ChannelThumbnailWithLinkRenderer.ADAPTER.redact(channelThumbnailWithLinkRenderer);
            }
            NavigationEndpointContainer navigationEndpointContainer = newBuilder.endpointContainer;
            if (navigationEndpointContainer != null) {
                newBuilder.endpointContainer = NavigationEndpointContainer.ADAPTER.redact(navigationEndpointContainer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public WatchCardRenderer(WatchCardCoverRenderer watchCardCoverRenderer, WatchCardTitleRenderer watchCardTitleRenderer, ChannelThumbnailWithLinkRenderer channelThumbnailWithLinkRenderer, String str, NavigationEndpointContainer navigationEndpointContainer) {
        this(watchCardCoverRenderer, watchCardTitleRenderer, channelThumbnailWithLinkRenderer, str, navigationEndpointContainer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WatchCardRenderer)) {
            return false;
        }
        WatchCardRenderer watchCardRenderer = (WatchCardRenderer) obj;
        if (unknownFields().equals(watchCardRenderer.unknownFields()) && Internal.equals(this.coverRenderer, watchCardRenderer.coverRenderer) && Internal.equals(this.titleRenderer, watchCardRenderer.titleRenderer) && Internal.equals(this.channelRenderer, watchCardRenderer.channelRenderer) && Internal.equals(this.mixWatchEndPointUrl, watchCardRenderer.mixWatchEndPointUrl) && Internal.equals(this.endpointContainer, watchCardRenderer.endpointContainer)) {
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
            WatchCardCoverRenderer watchCardCoverRenderer = this.coverRenderer;
            int i6 = 0;
            if (watchCardCoverRenderer != null) {
                i = watchCardCoverRenderer.hashCode();
            } else {
                i = 0;
            }
            int i7 = (hashCode + i) * 37;
            WatchCardTitleRenderer watchCardTitleRenderer = this.titleRenderer;
            if (watchCardTitleRenderer != null) {
                i2 = watchCardTitleRenderer.hashCode();
            } else {
                i2 = 0;
            }
            int i8 = (i7 + i2) * 37;
            ChannelThumbnailWithLinkRenderer channelThumbnailWithLinkRenderer = this.channelRenderer;
            if (channelThumbnailWithLinkRenderer != null) {
                i3 = channelThumbnailWithLinkRenderer.hashCode();
            } else {
                i3 = 0;
            }
            int i9 = (i8 + i3) * 37;
            String str = this.mixWatchEndPointUrl;
            if (str != null) {
                i4 = str.hashCode();
            } else {
                i4 = 0;
            }
            int i10 = (i9 + i4) * 37;
            NavigationEndpointContainer navigationEndpointContainer = this.endpointContainer;
            if (navigationEndpointContainer != null) {
                i6 = navigationEndpointContainer.hashCode();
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
        if (this.coverRenderer != null) {
            sb.append(", coverRenderer=");
            sb.append(this.coverRenderer);
        }
        if (this.titleRenderer != null) {
            sb.append(", titleRenderer=");
            sb.append(this.titleRenderer);
        }
        if (this.channelRenderer != null) {
            sb.append(", channelRenderer=");
            sb.append(this.channelRenderer);
        }
        if (this.mixWatchEndPointUrl != null) {
            sb.append(", mixWatchEndPointUrl=");
            sb.append(this.mixWatchEndPointUrl);
        }
        if (this.endpointContainer != null) {
            sb.append(", endpointContainer=");
            sb.append(this.endpointContainer);
        }
        StringBuilder replace = sb.replace(0, 2, "WatchCardRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public WatchCardRenderer(WatchCardCoverRenderer watchCardCoverRenderer, WatchCardTitleRenderer watchCardTitleRenderer, ChannelThumbnailWithLinkRenderer channelThumbnailWithLinkRenderer, String str, NavigationEndpointContainer navigationEndpointContainer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.coverRenderer = watchCardCoverRenderer;
        this.titleRenderer = watchCardTitleRenderer;
        this.channelRenderer = channelThumbnailWithLinkRenderer;
        this.mixWatchEndPointUrl = str;
        this.endpointContainer = navigationEndpointContainer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.coverRenderer = this.coverRenderer;
        builder.titleRenderer = this.titleRenderer;
        builder.channelRenderer = this.channelRenderer;
        builder.mixWatchEndPointUrl = this.mixWatchEndPointUrl;
        builder.endpointContainer = this.endpointContainer;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
