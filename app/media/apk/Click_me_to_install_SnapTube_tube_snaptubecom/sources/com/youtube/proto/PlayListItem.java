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
public final class PlayListItem extends Message<PlayListItem, Builder> {
    public static final ProtoAdapter<PlayListItem> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.PlayListVideo#ADAPTER", tag = 53330184)
    public final PlayListVideo video;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PlayListItem, Builder> {
        public PlayListVideo video;

        public Builder video(PlayListVideo playListVideo) {
            this.video = playListVideo;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public PlayListItem build() {
            return new PlayListItem(this.video, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlayListItem.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlayListItem decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 53330184) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.video(PlayListVideo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PlayListItem playListItem) {
            PlayListVideo playListVideo = playListItem.video;
            if (playListVideo != null) {
                PlayListVideo.ADAPTER.encodeWithTag(protoWriter, 53330184, playListVideo);
            }
            protoWriter.writeBytes(playListItem.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlayListItem playListItem) {
            int i;
            PlayListVideo playListVideo = playListItem.video;
            if (playListVideo != null) {
                i = PlayListVideo.ADAPTER.encodedSizeWithTag(53330184, playListVideo);
            } else {
                i = 0;
            }
            return i + playListItem.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlayListItem redact(PlayListItem playListItem) {
            Builder newBuilder = playListItem.newBuilder();
            PlayListVideo playListVideo = newBuilder.video;
            if (playListVideo != null) {
                newBuilder.video = PlayListVideo.ADAPTER.redact(playListVideo);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlayListItem(PlayListVideo playListVideo) {
        this(playListVideo, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlayListItem)) {
            return false;
        }
        PlayListItem playListItem = (PlayListItem) obj;
        if (unknownFields().equals(playListItem.unknownFields()) && Internal.equals(this.video, playListItem.video)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            PlayListVideo playListVideo = this.video;
            if (playListVideo != null) {
                i = playListVideo.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "PlayListItem{");
        replace.append('}');
        return replace.toString();
    }

    public PlayListItem(PlayListVideo playListVideo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.video = playListVideo;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.video = this.video;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
