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
public final class ChannelThumbnailWithLinkRenderer extends Message<ChannelThumbnailWithLinkRenderer, Builder> {
    public static final ProtoAdapter<ChannelThumbnailWithLinkRenderer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.NavigationEndpointContainer#ADAPTER", tag = 5)
    public final NavigationEndpointContainer endpointContainer;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 1)
    public final Thumbnail thumbnail;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelThumbnailWithLinkRenderer, Builder> {
        public NavigationEndpointContainer endpointContainer;
        public Thumbnail thumbnail;

        public Builder endpointContainer(NavigationEndpointContainer navigationEndpointContainer) {
            this.endpointContainer = navigationEndpointContainer;
            return this;
        }

        public Builder thumbnail(Thumbnail thumbnail) {
            this.thumbnail = thumbnail;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelThumbnailWithLinkRenderer build() {
            return new ChannelThumbnailWithLinkRenderer(this.thumbnail, this.endpointContainer, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelThumbnailWithLinkRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelThumbnailWithLinkRenderer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 5) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.endpointContainer(NavigationEndpointContainer.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ChannelThumbnailWithLinkRenderer channelThumbnailWithLinkRenderer) {
            Thumbnail thumbnail = channelThumbnailWithLinkRenderer.thumbnail;
            if (thumbnail != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 1, thumbnail);
            }
            NavigationEndpointContainer navigationEndpointContainer = channelThumbnailWithLinkRenderer.endpointContainer;
            if (navigationEndpointContainer != null) {
                NavigationEndpointContainer.ADAPTER.encodeWithTag(protoWriter, 5, navigationEndpointContainer);
            }
            protoWriter.writeBytes(channelThumbnailWithLinkRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelThumbnailWithLinkRenderer channelThumbnailWithLinkRenderer) {
            int i;
            Thumbnail thumbnail = channelThumbnailWithLinkRenderer.thumbnail;
            int i2 = 0;
            if (thumbnail != null) {
                i = Thumbnail.ADAPTER.encodedSizeWithTag(1, thumbnail);
            } else {
                i = 0;
            }
            NavigationEndpointContainer navigationEndpointContainer = channelThumbnailWithLinkRenderer.endpointContainer;
            if (navigationEndpointContainer != null) {
                i2 = NavigationEndpointContainer.ADAPTER.encodedSizeWithTag(5, navigationEndpointContainer);
            }
            return i + i2 + channelThumbnailWithLinkRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelThumbnailWithLinkRenderer redact(ChannelThumbnailWithLinkRenderer channelThumbnailWithLinkRenderer) {
            Builder newBuilder = channelThumbnailWithLinkRenderer.newBuilder();
            Thumbnail thumbnail = newBuilder.thumbnail;
            if (thumbnail != null) {
                newBuilder.thumbnail = Thumbnail.ADAPTER.redact(thumbnail);
            }
            NavigationEndpointContainer navigationEndpointContainer = newBuilder.endpointContainer;
            if (navigationEndpointContainer != null) {
                newBuilder.endpointContainer = NavigationEndpointContainer.ADAPTER.redact(navigationEndpointContainer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelThumbnailWithLinkRenderer(Thumbnail thumbnail, NavigationEndpointContainer navigationEndpointContainer) {
        this(thumbnail, navigationEndpointContainer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelThumbnailWithLinkRenderer)) {
            return false;
        }
        ChannelThumbnailWithLinkRenderer channelThumbnailWithLinkRenderer = (ChannelThumbnailWithLinkRenderer) obj;
        if (unknownFields().equals(channelThumbnailWithLinkRenderer.unknownFields()) && Internal.equals(this.thumbnail, channelThumbnailWithLinkRenderer.thumbnail) && Internal.equals(this.endpointContainer, channelThumbnailWithLinkRenderer.endpointContainer)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Thumbnail thumbnail = this.thumbnail;
            int i3 = 0;
            if (thumbnail != null) {
                i = thumbnail.hashCode();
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
        if (this.thumbnail != null) {
            sb.append(", thumbnail=");
            sb.append(this.thumbnail);
        }
        if (this.endpointContainer != null) {
            sb.append(", endpointContainer=");
            sb.append(this.endpointContainer);
        }
        StringBuilder replace = sb.replace(0, 2, "ChannelThumbnailWithLinkRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelThumbnailWithLinkRenderer(Thumbnail thumbnail, NavigationEndpointContainer navigationEndpointContainer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.thumbnail = thumbnail;
        this.endpointContainer = navigationEndpointContainer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.thumbnail = this.thumbnail;
        builder.endpointContainer = this.endpointContainer;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
