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
public final class ItemRender extends Message<ItemRender, Builder> {
    public static final ProtoAdapter<ItemRender> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.GridChannelRender#ADAPTER", tag = 50794305)
    public final GridChannelRender channel;
    @WireField(adapter = "com.youtube.proto.ChannelAboutRender#ADAPTER", tag = 52191200)
    public final ChannelAboutRender channelAbout;
    @WireField(adapter = "com.youtube.proto.GridChannelRender#ADAPTER", tag = 60373547)
    public final GridChannelRender gridChannel;
    @WireField(adapter = "com.youtube.proto.GridPlaylistRender#ADAPTER", tag = 60373571)
    public final GridPlaylistRender gridPlaylist;
    @WireField(adapter = "com.youtube.proto.GridVideoRender#ADAPTER", tag = 60373625)
    public final GridVideoRender gridVideo;
    @WireField(adapter = "com.youtube.proto.PlaylistVideoRender#ADAPTER", tag = 53330184)
    public final PlaylistVideoRender playlistVideo;
    @WireField(adapter = "com.youtube.proto.StationRender#ADAPTER", tag = 181505635)
    public final StationRender station;
    @WireField(adapter = "com.youtube.proto.CompatItemWrapper#ADAPTER", tag = 153515154)
    public final CompatItemWrapper wrapper;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ItemRender, Builder> {
        public GridChannelRender channel;
        public ChannelAboutRender channelAbout;
        public GridChannelRender gridChannel;
        public GridPlaylistRender gridPlaylist;
        public GridVideoRender gridVideo;
        public PlaylistVideoRender playlistVideo;
        public StationRender station;
        public CompatItemWrapper wrapper;

        public Builder channel(GridChannelRender gridChannelRender) {
            this.channel = gridChannelRender;
            return this;
        }

        public Builder channelAbout(ChannelAboutRender channelAboutRender) {
            this.channelAbout = channelAboutRender;
            return this;
        }

        public Builder gridChannel(GridChannelRender gridChannelRender) {
            this.gridChannel = gridChannelRender;
            return this;
        }

        public Builder gridPlaylist(GridPlaylistRender gridPlaylistRender) {
            this.gridPlaylist = gridPlaylistRender;
            return this;
        }

        public Builder gridVideo(GridVideoRender gridVideoRender) {
            this.gridVideo = gridVideoRender;
            return this;
        }

        public Builder playlistVideo(PlaylistVideoRender playlistVideoRender) {
            this.playlistVideo = playlistVideoRender;
            return this;
        }

        public Builder station(StationRender stationRender) {
            this.station = stationRender;
            return this;
        }

        public Builder wrapper(CompatItemWrapper compatItemWrapper) {
            this.wrapper = compatItemWrapper;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemRender build() {
            return new ItemRender(this.wrapper, this.station, this.playlistVideo, this.gridVideo, this.gridChannel, this.gridPlaylist, this.channelAbout, this.channel, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ItemRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ItemRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 50794305:
                            builder.channel(GridChannelRender.ADAPTER.decode(protoReader));
                            break;
                        case 52191200:
                            builder.channelAbout(ChannelAboutRender.ADAPTER.decode(protoReader));
                            break;
                        case 53330184:
                            builder.playlistVideo(PlaylistVideoRender.ADAPTER.decode(protoReader));
                            break;
                        case 60373547:
                            builder.gridChannel(GridChannelRender.ADAPTER.decode(protoReader));
                            break;
                        case 60373571:
                            builder.gridPlaylist(GridPlaylistRender.ADAPTER.decode(protoReader));
                            break;
                        case 60373625:
                            builder.gridVideo(GridVideoRender.ADAPTER.decode(protoReader));
                            break;
                        case 153515154:
                            builder.wrapper(CompatItemWrapper.ADAPTER.decode(protoReader));
                            break;
                        case 181505635:
                            builder.station(StationRender.ADAPTER.decode(protoReader));
                            break;
                        default:
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ItemRender itemRender) {
            CompatItemWrapper compatItemWrapper = itemRender.wrapper;
            if (compatItemWrapper != null) {
                CompatItemWrapper.ADAPTER.encodeWithTag(protoWriter, 153515154, compatItemWrapper);
            }
            StationRender stationRender = itemRender.station;
            if (stationRender != null) {
                StationRender.ADAPTER.encodeWithTag(protoWriter, 181505635, stationRender);
            }
            PlaylistVideoRender playlistVideoRender = itemRender.playlistVideo;
            if (playlistVideoRender != null) {
                PlaylistVideoRender.ADAPTER.encodeWithTag(protoWriter, 53330184, playlistVideoRender);
            }
            GridVideoRender gridVideoRender = itemRender.gridVideo;
            if (gridVideoRender != null) {
                GridVideoRender.ADAPTER.encodeWithTag(protoWriter, 60373625, gridVideoRender);
            }
            GridChannelRender gridChannelRender = itemRender.gridChannel;
            if (gridChannelRender != null) {
                GridChannelRender.ADAPTER.encodeWithTag(protoWriter, 60373547, gridChannelRender);
            }
            GridPlaylistRender gridPlaylistRender = itemRender.gridPlaylist;
            if (gridPlaylistRender != null) {
                GridPlaylistRender.ADAPTER.encodeWithTag(protoWriter, 60373571, gridPlaylistRender);
            }
            ChannelAboutRender channelAboutRender = itemRender.channelAbout;
            if (channelAboutRender != null) {
                ChannelAboutRender.ADAPTER.encodeWithTag(protoWriter, 52191200, channelAboutRender);
            }
            GridChannelRender gridChannelRender2 = itemRender.channel;
            if (gridChannelRender2 != null) {
                GridChannelRender.ADAPTER.encodeWithTag(protoWriter, 50794305, gridChannelRender2);
            }
            protoWriter.writeBytes(itemRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ItemRender itemRender) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            CompatItemWrapper compatItemWrapper = itemRender.wrapper;
            int i8 = 0;
            if (compatItemWrapper != null) {
                i = CompatItemWrapper.ADAPTER.encodedSizeWithTag(153515154, compatItemWrapper);
            } else {
                i = 0;
            }
            StationRender stationRender = itemRender.station;
            if (stationRender != null) {
                i2 = StationRender.ADAPTER.encodedSizeWithTag(181505635, stationRender);
            } else {
                i2 = 0;
            }
            int i9 = i + i2;
            PlaylistVideoRender playlistVideoRender = itemRender.playlistVideo;
            if (playlistVideoRender != null) {
                i3 = PlaylistVideoRender.ADAPTER.encodedSizeWithTag(53330184, playlistVideoRender);
            } else {
                i3 = 0;
            }
            int i10 = i9 + i3;
            GridVideoRender gridVideoRender = itemRender.gridVideo;
            if (gridVideoRender != null) {
                i4 = GridVideoRender.ADAPTER.encodedSizeWithTag(60373625, gridVideoRender);
            } else {
                i4 = 0;
            }
            int i11 = i10 + i4;
            GridChannelRender gridChannelRender = itemRender.gridChannel;
            if (gridChannelRender != null) {
                i5 = GridChannelRender.ADAPTER.encodedSizeWithTag(60373547, gridChannelRender);
            } else {
                i5 = 0;
            }
            int i12 = i11 + i5;
            GridPlaylistRender gridPlaylistRender = itemRender.gridPlaylist;
            if (gridPlaylistRender != null) {
                i6 = GridPlaylistRender.ADAPTER.encodedSizeWithTag(60373571, gridPlaylistRender);
            } else {
                i6 = 0;
            }
            int i13 = i12 + i6;
            ChannelAboutRender channelAboutRender = itemRender.channelAbout;
            if (channelAboutRender != null) {
                i7 = ChannelAboutRender.ADAPTER.encodedSizeWithTag(52191200, channelAboutRender);
            } else {
                i7 = 0;
            }
            int i14 = i13 + i7;
            GridChannelRender gridChannelRender2 = itemRender.channel;
            if (gridChannelRender2 != null) {
                i8 = GridChannelRender.ADAPTER.encodedSizeWithTag(50794305, gridChannelRender2);
            }
            return i14 + i8 + itemRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ItemRender redact(ItemRender itemRender) {
            Builder newBuilder = itemRender.newBuilder();
            CompatItemWrapper compatItemWrapper = newBuilder.wrapper;
            if (compatItemWrapper != null) {
                newBuilder.wrapper = CompatItemWrapper.ADAPTER.redact(compatItemWrapper);
            }
            StationRender stationRender = newBuilder.station;
            if (stationRender != null) {
                newBuilder.station = StationRender.ADAPTER.redact(stationRender);
            }
            PlaylistVideoRender playlistVideoRender = newBuilder.playlistVideo;
            if (playlistVideoRender != null) {
                newBuilder.playlistVideo = PlaylistVideoRender.ADAPTER.redact(playlistVideoRender);
            }
            GridVideoRender gridVideoRender = newBuilder.gridVideo;
            if (gridVideoRender != null) {
                newBuilder.gridVideo = GridVideoRender.ADAPTER.redact(gridVideoRender);
            }
            GridChannelRender gridChannelRender = newBuilder.gridChannel;
            if (gridChannelRender != null) {
                newBuilder.gridChannel = GridChannelRender.ADAPTER.redact(gridChannelRender);
            }
            GridPlaylistRender gridPlaylistRender = newBuilder.gridPlaylist;
            if (gridPlaylistRender != null) {
                newBuilder.gridPlaylist = GridPlaylistRender.ADAPTER.redact(gridPlaylistRender);
            }
            ChannelAboutRender channelAboutRender = newBuilder.channelAbout;
            if (channelAboutRender != null) {
                newBuilder.channelAbout = ChannelAboutRender.ADAPTER.redact(channelAboutRender);
            }
            GridChannelRender gridChannelRender2 = newBuilder.channel;
            if (gridChannelRender2 != null) {
                newBuilder.channel = GridChannelRender.ADAPTER.redact(gridChannelRender2);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ItemRender(CompatItemWrapper compatItemWrapper, StationRender stationRender, PlaylistVideoRender playlistVideoRender, GridVideoRender gridVideoRender, GridChannelRender gridChannelRender, GridPlaylistRender gridPlaylistRender, ChannelAboutRender channelAboutRender, GridChannelRender gridChannelRender2) {
        this(compatItemWrapper, stationRender, playlistVideoRender, gridVideoRender, gridChannelRender, gridPlaylistRender, channelAboutRender, gridChannelRender2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemRender)) {
            return false;
        }
        ItemRender itemRender = (ItemRender) obj;
        if (unknownFields().equals(itemRender.unknownFields()) && Internal.equals(this.wrapper, itemRender.wrapper) && Internal.equals(this.station, itemRender.station) && Internal.equals(this.playlistVideo, itemRender.playlistVideo) && Internal.equals(this.gridVideo, itemRender.gridVideo) && Internal.equals(this.gridChannel, itemRender.gridChannel) && Internal.equals(this.gridPlaylist, itemRender.gridPlaylist) && Internal.equals(this.channelAbout, itemRender.channelAbout) && Internal.equals(this.channel, itemRender.channel)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = this.hashCode;
        if (i8 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            CompatItemWrapper compatItemWrapper = this.wrapper;
            int i9 = 0;
            if (compatItemWrapper != null) {
                i = compatItemWrapper.hashCode();
            } else {
                i = 0;
            }
            int i10 = (hashCode + i) * 37;
            StationRender stationRender = this.station;
            if (stationRender != null) {
                i2 = stationRender.hashCode();
            } else {
                i2 = 0;
            }
            int i11 = (i10 + i2) * 37;
            PlaylistVideoRender playlistVideoRender = this.playlistVideo;
            if (playlistVideoRender != null) {
                i3 = playlistVideoRender.hashCode();
            } else {
                i3 = 0;
            }
            int i12 = (i11 + i3) * 37;
            GridVideoRender gridVideoRender = this.gridVideo;
            if (gridVideoRender != null) {
                i4 = gridVideoRender.hashCode();
            } else {
                i4 = 0;
            }
            int i13 = (i12 + i4) * 37;
            GridChannelRender gridChannelRender = this.gridChannel;
            if (gridChannelRender != null) {
                i5 = gridChannelRender.hashCode();
            } else {
                i5 = 0;
            }
            int i14 = (i13 + i5) * 37;
            GridPlaylistRender gridPlaylistRender = this.gridPlaylist;
            if (gridPlaylistRender != null) {
                i6 = gridPlaylistRender.hashCode();
            } else {
                i6 = 0;
            }
            int i15 = (i14 + i6) * 37;
            ChannelAboutRender channelAboutRender = this.channelAbout;
            if (channelAboutRender != null) {
                i7 = channelAboutRender.hashCode();
            } else {
                i7 = 0;
            }
            int i16 = (i15 + i7) * 37;
            GridChannelRender gridChannelRender2 = this.channel;
            if (gridChannelRender2 != null) {
                i9 = gridChannelRender2.hashCode();
            }
            int i17 = i16 + i9;
            this.hashCode = i17;
            return i17;
        }
        return i8;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.wrapper != null) {
            sb.append(", wrapper=");
            sb.append(this.wrapper);
        }
        if (this.station != null) {
            sb.append(", station=");
            sb.append(this.station);
        }
        if (this.playlistVideo != null) {
            sb.append(", playlistVideo=");
            sb.append(this.playlistVideo);
        }
        if (this.gridVideo != null) {
            sb.append(", gridVideo=");
            sb.append(this.gridVideo);
        }
        if (this.gridChannel != null) {
            sb.append(", gridChannel=");
            sb.append(this.gridChannel);
        }
        if (this.gridPlaylist != null) {
            sb.append(", gridPlaylist=");
            sb.append(this.gridPlaylist);
        }
        if (this.channelAbout != null) {
            sb.append(", channelAbout=");
            sb.append(this.channelAbout);
        }
        if (this.channel != null) {
            sb.append(", channel=");
            sb.append(this.channel);
        }
        StringBuilder replace = sb.replace(0, 2, "ItemRender{");
        replace.append('}');
        return replace.toString();
    }

    public ItemRender(CompatItemWrapper compatItemWrapper, StationRender stationRender, PlaylistVideoRender playlistVideoRender, GridVideoRender gridVideoRender, GridChannelRender gridChannelRender, GridPlaylistRender gridPlaylistRender, ChannelAboutRender channelAboutRender, GridChannelRender gridChannelRender2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.wrapper = compatItemWrapper;
        this.station = stationRender;
        this.playlistVideo = playlistVideoRender;
        this.gridVideo = gridVideoRender;
        this.gridChannel = gridChannelRender;
        this.gridPlaylist = gridPlaylistRender;
        this.channelAbout = channelAboutRender;
        this.channel = gridChannelRender2;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.wrapper = this.wrapper;
        builder.station = this.station;
        builder.playlistVideo = this.playlistVideo;
        builder.gridVideo = this.gridVideo;
        builder.gridChannel = this.gridChannel;
        builder.gridPlaylist = this.gridPlaylist;
        builder.channelAbout = this.channelAbout;
        builder.channel = this.channel;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
