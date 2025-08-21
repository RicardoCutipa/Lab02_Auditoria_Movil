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
public final class ChannelVideoRender extends Message<ChannelVideoRender, Builder> {
    public static final ProtoAdapter<ChannelVideoRender> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.VideoContent2#ADAPTER", tag = 25)
    public final VideoContent2 content;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelVideoRender, Builder> {
        public VideoContent2 content;

        public Builder content(VideoContent2 videoContent2) {
            this.content = videoContent2;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelVideoRender build() {
            return new ChannelVideoRender(this.content, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelVideoRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelVideoRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 25) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.content(VideoContent2.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ChannelVideoRender channelVideoRender) {
            VideoContent2 videoContent2 = channelVideoRender.content;
            if (videoContent2 != null) {
                VideoContent2.ADAPTER.encodeWithTag(protoWriter, 25, videoContent2);
            }
            protoWriter.writeBytes(channelVideoRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelVideoRender channelVideoRender) {
            int i;
            VideoContent2 videoContent2 = channelVideoRender.content;
            if (videoContent2 != null) {
                i = VideoContent2.ADAPTER.encodedSizeWithTag(25, videoContent2);
            } else {
                i = 0;
            }
            return i + channelVideoRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelVideoRender redact(ChannelVideoRender channelVideoRender) {
            Builder newBuilder = channelVideoRender.newBuilder();
            VideoContent2 videoContent2 = newBuilder.content;
            if (videoContent2 != null) {
                newBuilder.content = VideoContent2.ADAPTER.redact(videoContent2);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelVideoRender(VideoContent2 videoContent2) {
        this(videoContent2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelVideoRender)) {
            return false;
        }
        ChannelVideoRender channelVideoRender = (ChannelVideoRender) obj;
        if (unknownFields().equals(channelVideoRender.unknownFields()) && Internal.equals(this.content, channelVideoRender.content)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            VideoContent2 videoContent2 = this.content;
            if (videoContent2 != null) {
                i = videoContent2.hashCode();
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
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        StringBuilder replace = sb.replace(0, 2, "ChannelVideoRender{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelVideoRender(VideoContent2 videoContent2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = videoContent2;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.content = this.content;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
