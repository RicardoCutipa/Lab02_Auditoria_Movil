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
public final class ChannelPathContainer extends Message<ChannelPathContainer, Builder> {
    public static final ProtoAdapter<ChannelPathContainer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ChannelPath#ADAPTER", tag = 48687626)
    public final ChannelPath path;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelPathContainer, Builder> {
        public ChannelPath path;

        public Builder path(ChannelPath channelPath) {
            this.path = channelPath;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelPathContainer build() {
            return new ChannelPathContainer(this.path, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelPathContainer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelPathContainer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 48687626) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.path(ChannelPath.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ChannelPathContainer channelPathContainer) {
            ChannelPath channelPath = channelPathContainer.path;
            if (channelPath != null) {
                ChannelPath.ADAPTER.encodeWithTag(protoWriter, 48687626, channelPath);
            }
            protoWriter.writeBytes(channelPathContainer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelPathContainer channelPathContainer) {
            int i;
            ChannelPath channelPath = channelPathContainer.path;
            if (channelPath != null) {
                i = ChannelPath.ADAPTER.encodedSizeWithTag(48687626, channelPath);
            } else {
                i = 0;
            }
            return i + channelPathContainer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelPathContainer redact(ChannelPathContainer channelPathContainer) {
            Builder newBuilder = channelPathContainer.newBuilder();
            ChannelPath channelPath = newBuilder.path;
            if (channelPath != null) {
                newBuilder.path = ChannelPath.ADAPTER.redact(channelPath);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelPathContainer(ChannelPath channelPath) {
        this(channelPath, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelPathContainer)) {
            return false;
        }
        ChannelPathContainer channelPathContainer = (ChannelPathContainer) obj;
        if (unknownFields().equals(channelPathContainer.unknownFields()) && Internal.equals(this.path, channelPathContainer.path)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ChannelPath channelPath = this.path;
            if (channelPath != null) {
                i = channelPath.hashCode();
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
        if (this.path != null) {
            sb.append(", path=");
            sb.append(this.path);
        }
        StringBuilder replace = sb.replace(0, 2, "ChannelPathContainer{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelPathContainer(ChannelPath channelPath, ByteString byteString) {
        super(ADAPTER, byteString);
        this.path = channelPath;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.path = this.path;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
