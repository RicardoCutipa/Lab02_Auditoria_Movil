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
public final class ChannelListItem extends Message<ChannelListItem, Builder> {
    public static final ProtoAdapter<ChannelListItem> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.Video#ADAPTER", tag = 50630979)
    public final Video video;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelListItem, Builder> {
        public Video video;

        public Builder video(Video video) {
            this.video = video;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelListItem build() {
            return new ChannelListItem(this.video, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelListItem.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelListItem decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 50630979) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.video(Video.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ChannelListItem channelListItem) {
            Video video = channelListItem.video;
            if (video != null) {
                Video.ADAPTER.encodeWithTag(protoWriter, 50630979, video);
            }
            protoWriter.writeBytes(channelListItem.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelListItem channelListItem) {
            int i;
            Video video = channelListItem.video;
            if (video != null) {
                i = Video.ADAPTER.encodedSizeWithTag(50630979, video);
            } else {
                i = 0;
            }
            return i + channelListItem.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelListItem redact(ChannelListItem channelListItem) {
            Builder newBuilder = channelListItem.newBuilder();
            Video video = newBuilder.video;
            if (video != null) {
                newBuilder.video = Video.ADAPTER.redact(video);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelListItem(Video video) {
        this(video, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelListItem)) {
            return false;
        }
        ChannelListItem channelListItem = (ChannelListItem) obj;
        if (unknownFields().equals(channelListItem.unknownFields()) && Internal.equals(this.video, channelListItem.video)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Video video = this.video;
            if (video != null) {
                i = video.hashCode();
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
        if (this.video != null) {
            sb.append(", video=");
            sb.append(this.video);
        }
        StringBuilder replace = sb.replace(0, 2, "ChannelListItem{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelListItem(Video video, ByteString byteString) {
        super(ADAPTER, byteString);
        this.video = video;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.video = this.video;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
