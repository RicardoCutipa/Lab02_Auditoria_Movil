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
public final class NextContent extends Message<NextContent, Builder> {
    public static final ProtoAdapter<NextContent> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ChannelList#ADAPTER", tag = 50195462)
    public final ChannelList channelList1;
    @WireField(adapter = "com.youtube.proto.ChannelListP2#ADAPTER", tag = 49399797)
    public final ChannelListP2 channelListP2;
    @WireField(adapter = "com.youtube.proto.PlayListV1#ADAPTER", tag = 54681060)
    public final PlayListV1 playList;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<NextContent, Builder> {
        public ChannelList channelList1;
        public ChannelListP2 channelListP2;
        public PlayListV1 playList;

        public Builder channelList1(ChannelList channelList) {
            this.channelList1 = channelList;
            return this;
        }

        public Builder channelListP2(ChannelListP2 channelListP2) {
            this.channelListP2 = channelListP2;
            return this;
        }

        public Builder playList(PlayListV1 playListV1) {
            this.playList = playListV1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public NextContent build() {
            return new NextContent(this.channelList1, this.channelListP2, this.playList, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, NextContent.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public NextContent decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 49399797) {
                        if (nextTag != 50195462) {
                            if (nextTag != 54681060) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.playList(PlayListV1.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.channelList1(ChannelList.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.channelListP2(ChannelListP2.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, NextContent nextContent) {
            ChannelList channelList = nextContent.channelList1;
            if (channelList != null) {
                ChannelList.ADAPTER.encodeWithTag(protoWriter, 50195462, channelList);
            }
            ChannelListP2 channelListP2 = nextContent.channelListP2;
            if (channelListP2 != null) {
                ChannelListP2.ADAPTER.encodeWithTag(protoWriter, 49399797, channelListP2);
            }
            PlayListV1 playListV1 = nextContent.playList;
            if (playListV1 != null) {
                PlayListV1.ADAPTER.encodeWithTag(protoWriter, 54681060, playListV1);
            }
            protoWriter.writeBytes(nextContent.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(NextContent nextContent) {
            int i;
            int i2;
            ChannelList channelList = nextContent.channelList1;
            int i3 = 0;
            if (channelList != null) {
                i = ChannelList.ADAPTER.encodedSizeWithTag(50195462, channelList);
            } else {
                i = 0;
            }
            ChannelListP2 channelListP2 = nextContent.channelListP2;
            if (channelListP2 != null) {
                i2 = ChannelListP2.ADAPTER.encodedSizeWithTag(49399797, channelListP2);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            PlayListV1 playListV1 = nextContent.playList;
            if (playListV1 != null) {
                i3 = PlayListV1.ADAPTER.encodedSizeWithTag(54681060, playListV1);
            }
            return i4 + i3 + nextContent.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public NextContent redact(NextContent nextContent) {
            Builder newBuilder = nextContent.newBuilder();
            ChannelList channelList = newBuilder.channelList1;
            if (channelList != null) {
                newBuilder.channelList1 = ChannelList.ADAPTER.redact(channelList);
            }
            ChannelListP2 channelListP2 = newBuilder.channelListP2;
            if (channelListP2 != null) {
                newBuilder.channelListP2 = ChannelListP2.ADAPTER.redact(channelListP2);
            }
            PlayListV1 playListV1 = newBuilder.playList;
            if (playListV1 != null) {
                newBuilder.playList = PlayListV1.ADAPTER.redact(playListV1);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public NextContent(ChannelList channelList, ChannelListP2 channelListP2, PlayListV1 playListV1) {
        this(channelList, channelListP2, playListV1, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NextContent)) {
            return false;
        }
        NextContent nextContent = (NextContent) obj;
        if (unknownFields().equals(nextContent.unknownFields()) && Internal.equals(this.channelList1, nextContent.channelList1) && Internal.equals(this.channelListP2, nextContent.channelListP2) && Internal.equals(this.playList, nextContent.playList)) {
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
            ChannelList channelList = this.channelList1;
            int i4 = 0;
            if (channelList != null) {
                i = channelList.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            ChannelListP2 channelListP2 = this.channelListP2;
            if (channelListP2 != null) {
                i2 = channelListP2.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            PlayListV1 playListV1 = this.playList;
            if (playListV1 != null) {
                i4 = playListV1.hashCode();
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
        if (this.channelList1 != null) {
            sb.append(", channelList1=");
            sb.append(this.channelList1);
        }
        if (this.channelListP2 != null) {
            sb.append(", channelListP2=");
            sb.append(this.channelListP2);
        }
        if (this.playList != null) {
            sb.append(", playList=");
            sb.append(this.playList);
        }
        StringBuilder replace = sb.replace(0, 2, "NextContent{");
        replace.append('}');
        return replace.toString();
    }

    public NextContent(ChannelList channelList, ChannelListP2 channelListP2, PlayListV1 playListV1, ByteString byteString) {
        super(ADAPTER, byteString);
        this.channelList1 = channelList;
        this.channelListP2 = channelListP2;
        this.playList = playListV1;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.channelList1 = this.channelList1;
        builder.channelListP2 = this.channelListP2;
        builder.playList = this.playList;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
