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
public final class BrowseContent extends Message<BrowseContent, Builder> {
    public static final ProtoAdapter<BrowseContent> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ChannelList#ADAPTER", tag = 50195462)
    public final ChannelList channelList;
    @WireField(adapter = "com.youtube.proto.PlayListV1#ADAPTER", tag = 54681060)
    public final PlayListV1 playList;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<BrowseContent, Builder> {
        public ChannelList channelList;
        public PlayListV1 playList;

        public Builder channelList(ChannelList channelList) {
            this.channelList = channelList;
            return this;
        }

        public Builder playList(PlayListV1 playListV1) {
            this.playList = playListV1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BrowseContent build() {
            return new BrowseContent(this.channelList, this.playList, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, BrowseContent.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public BrowseContent decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 50195462) {
                        if (nextTag != 54681060) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.playList(PlayListV1.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.channelList(ChannelList.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, BrowseContent browseContent) {
            ChannelList channelList = browseContent.channelList;
            if (channelList != null) {
                ChannelList.ADAPTER.encodeWithTag(protoWriter, 50195462, channelList);
            }
            PlayListV1 playListV1 = browseContent.playList;
            if (playListV1 != null) {
                PlayListV1.ADAPTER.encodeWithTag(protoWriter, 54681060, playListV1);
            }
            protoWriter.writeBytes(browseContent.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(BrowseContent browseContent) {
            int i;
            ChannelList channelList = browseContent.channelList;
            int i2 = 0;
            if (channelList != null) {
                i = ChannelList.ADAPTER.encodedSizeWithTag(50195462, channelList);
            } else {
                i = 0;
            }
            PlayListV1 playListV1 = browseContent.playList;
            if (playListV1 != null) {
                i2 = PlayListV1.ADAPTER.encodedSizeWithTag(54681060, playListV1);
            }
            return i + i2 + browseContent.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public BrowseContent redact(BrowseContent browseContent) {
            Builder newBuilder = browseContent.newBuilder();
            ChannelList channelList = newBuilder.channelList;
            if (channelList != null) {
                newBuilder.channelList = ChannelList.ADAPTER.redact(channelList);
            }
            PlayListV1 playListV1 = newBuilder.playList;
            if (playListV1 != null) {
                newBuilder.playList = PlayListV1.ADAPTER.redact(playListV1);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public BrowseContent(ChannelList channelList, PlayListV1 playListV1) {
        this(channelList, playListV1, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BrowseContent)) {
            return false;
        }
        BrowseContent browseContent = (BrowseContent) obj;
        if (unknownFields().equals(browseContent.unknownFields()) && Internal.equals(this.channelList, browseContent.channelList) && Internal.equals(this.playList, browseContent.playList)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ChannelList channelList = this.channelList;
            int i3 = 0;
            if (channelList != null) {
                i = channelList.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            PlayListV1 playListV1 = this.playList;
            if (playListV1 != null) {
                i3 = playListV1.hashCode();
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
        if (this.channelList != null) {
            sb.append(", channelList=");
            sb.append(this.channelList);
        }
        if (this.playList != null) {
            sb.append(", playList=");
            sb.append(this.playList);
        }
        StringBuilder replace = sb.replace(0, 2, "BrowseContent{");
        replace.append('}');
        return replace.toString();
    }

    public BrowseContent(ChannelList channelList, PlayListV1 playListV1, ByteString byteString) {
        super(ADAPTER, byteString);
        this.channelList = channelList;
        this.playList = playListV1;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.channelList = this.channelList;
        builder.playList = this.playList;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
