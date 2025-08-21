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
public final class SecondaryContent extends Message<SecondaryContent, Builder> {
    public static final ProtoAdapter<SecondaryContent> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ChannelHeaderRender#ADAPTER", tag = 46407682)
    public final ChannelHeaderRender channelHeader;
    @WireField(adapter = "com.youtube.proto.PlaylistInfoRender#ADAPTER", tag = 53272665)
    public final PlaylistInfoRender playlistInfo;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<SecondaryContent, Builder> {
        public ChannelHeaderRender channelHeader;
        public PlaylistInfoRender playlistInfo;

        public Builder channelHeader(ChannelHeaderRender channelHeaderRender) {
            this.channelHeader = channelHeaderRender;
            return this;
        }

        public Builder playlistInfo(PlaylistInfoRender playlistInfoRender) {
            this.playlistInfo = playlistInfoRender;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public SecondaryContent build() {
            return new SecondaryContent(this.playlistInfo, this.channelHeader, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, SecondaryContent.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public SecondaryContent decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 46407682) {
                        if (nextTag != 53272665) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.playlistInfo(PlaylistInfoRender.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.channelHeader(ChannelHeaderRender.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, SecondaryContent secondaryContent) {
            PlaylistInfoRender playlistInfoRender = secondaryContent.playlistInfo;
            if (playlistInfoRender != null) {
                PlaylistInfoRender.ADAPTER.encodeWithTag(protoWriter, 53272665, playlistInfoRender);
            }
            ChannelHeaderRender channelHeaderRender = secondaryContent.channelHeader;
            if (channelHeaderRender != null) {
                ChannelHeaderRender.ADAPTER.encodeWithTag(protoWriter, 46407682, channelHeaderRender);
            }
            protoWriter.writeBytes(secondaryContent.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(SecondaryContent secondaryContent) {
            int i;
            PlaylistInfoRender playlistInfoRender = secondaryContent.playlistInfo;
            int i2 = 0;
            if (playlistInfoRender != null) {
                i = PlaylistInfoRender.ADAPTER.encodedSizeWithTag(53272665, playlistInfoRender);
            } else {
                i = 0;
            }
            ChannelHeaderRender channelHeaderRender = secondaryContent.channelHeader;
            if (channelHeaderRender != null) {
                i2 = ChannelHeaderRender.ADAPTER.encodedSizeWithTag(46407682, channelHeaderRender);
            }
            return i + i2 + secondaryContent.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public SecondaryContent redact(SecondaryContent secondaryContent) {
            Builder newBuilder = secondaryContent.newBuilder();
            PlaylistInfoRender playlistInfoRender = newBuilder.playlistInfo;
            if (playlistInfoRender != null) {
                newBuilder.playlistInfo = PlaylistInfoRender.ADAPTER.redact(playlistInfoRender);
            }
            ChannelHeaderRender channelHeaderRender = newBuilder.channelHeader;
            if (channelHeaderRender != null) {
                newBuilder.channelHeader = ChannelHeaderRender.ADAPTER.redact(channelHeaderRender);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public SecondaryContent(PlaylistInfoRender playlistInfoRender, ChannelHeaderRender channelHeaderRender) {
        this(playlistInfoRender, channelHeaderRender, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SecondaryContent)) {
            return false;
        }
        SecondaryContent secondaryContent = (SecondaryContent) obj;
        if (unknownFields().equals(secondaryContent.unknownFields()) && Internal.equals(this.playlistInfo, secondaryContent.playlistInfo) && Internal.equals(this.channelHeader, secondaryContent.channelHeader)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            PlaylistInfoRender playlistInfoRender = this.playlistInfo;
            int i3 = 0;
            if (playlistInfoRender != null) {
                i = playlistInfoRender.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            ChannelHeaderRender channelHeaderRender = this.channelHeader;
            if (channelHeaderRender != null) {
                i3 = channelHeaderRender.hashCode();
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
        if (this.playlistInfo != null) {
            sb.append(", playlistInfo=");
            sb.append(this.playlistInfo);
        }
        if (this.channelHeader != null) {
            sb.append(", channelHeader=");
            sb.append(this.channelHeader);
        }
        StringBuilder replace = sb.replace(0, 2, "SecondaryContent{");
        replace.append('}');
        return replace.toString();
    }

    public SecondaryContent(PlaylistInfoRender playlistInfoRender, ChannelHeaderRender channelHeaderRender, ByteString byteString) {
        super(ADAPTER, byteString);
        this.playlistInfo = playlistInfoRender;
        this.channelHeader = channelHeaderRender;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.playlistInfo = this.playlistInfo;
        builder.channelHeader = this.channelHeader;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
