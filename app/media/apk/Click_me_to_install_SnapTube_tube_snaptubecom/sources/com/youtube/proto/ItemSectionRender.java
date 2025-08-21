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
public final class ItemSectionRender extends Message<ItemSectionRender, Builder> {
    public static final ProtoAdapter<ItemSectionRender> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.WatchVideoInfo#ADAPTER", tag = 216561405)
    public final WatchVideoInfo info;
    @WireField(adapter = "com.youtube.proto.PlaylistVideoListRender#ADAPTER", tag = 54681060)
    public final PlaylistVideoListRender playlist;
    @WireField(adapter = "com.youtube.proto.ShelfRender#ADAPTER", tag = 51845067)
    public final ShelfRender shelf;
    @WireField(adapter = "com.youtube.proto.VideoListRender#ADAPTER", tag = 50195462)
    public final VideoListRender videoList;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ItemSectionRender, Builder> {
        public WatchVideoInfo info;
        public PlaylistVideoListRender playlist;
        public ShelfRender shelf;
        public VideoListRender videoList;

        public Builder info(WatchVideoInfo watchVideoInfo) {
            this.info = watchVideoInfo;
            return this;
        }

        public Builder playlist(PlaylistVideoListRender playlistVideoListRender) {
            this.playlist = playlistVideoListRender;
            return this;
        }

        public Builder shelf(ShelfRender shelfRender) {
            this.shelf = shelfRender;
            return this;
        }

        public Builder videoList(VideoListRender videoListRender) {
            this.videoList = videoListRender;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemSectionRender build() {
            return new ItemSectionRender(this.videoList, this.shelf, this.info, this.playlist, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ItemSectionRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ItemSectionRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 50195462:
                            builder.videoList(VideoListRender.ADAPTER.decode(protoReader));
                            break;
                        case 51845067:
                            builder.shelf(ShelfRender.ADAPTER.decode(protoReader));
                            break;
                        case 54681060:
                            builder.playlist(PlaylistVideoListRender.ADAPTER.decode(protoReader));
                            break;
                        case 216561405:
                            builder.info(WatchVideoInfo.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ItemSectionRender itemSectionRender) {
            VideoListRender videoListRender = itemSectionRender.videoList;
            if (videoListRender != null) {
                VideoListRender.ADAPTER.encodeWithTag(protoWriter, 50195462, videoListRender);
            }
            ShelfRender shelfRender = itemSectionRender.shelf;
            if (shelfRender != null) {
                ShelfRender.ADAPTER.encodeWithTag(protoWriter, 51845067, shelfRender);
            }
            WatchVideoInfo watchVideoInfo = itemSectionRender.info;
            if (watchVideoInfo != null) {
                WatchVideoInfo.ADAPTER.encodeWithTag(protoWriter, 216561405, watchVideoInfo);
            }
            PlaylistVideoListRender playlistVideoListRender = itemSectionRender.playlist;
            if (playlistVideoListRender != null) {
                PlaylistVideoListRender.ADAPTER.encodeWithTag(protoWriter, 54681060, playlistVideoListRender);
            }
            protoWriter.writeBytes(itemSectionRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ItemSectionRender itemSectionRender) {
            int i;
            int i2;
            int i3;
            VideoListRender videoListRender = itemSectionRender.videoList;
            int i4 = 0;
            if (videoListRender != null) {
                i = VideoListRender.ADAPTER.encodedSizeWithTag(50195462, videoListRender);
            } else {
                i = 0;
            }
            ShelfRender shelfRender = itemSectionRender.shelf;
            if (shelfRender != null) {
                i2 = ShelfRender.ADAPTER.encodedSizeWithTag(51845067, shelfRender);
            } else {
                i2 = 0;
            }
            int i5 = i + i2;
            WatchVideoInfo watchVideoInfo = itemSectionRender.info;
            if (watchVideoInfo != null) {
                i3 = WatchVideoInfo.ADAPTER.encodedSizeWithTag(216561405, watchVideoInfo);
            } else {
                i3 = 0;
            }
            int i6 = i5 + i3;
            PlaylistVideoListRender playlistVideoListRender = itemSectionRender.playlist;
            if (playlistVideoListRender != null) {
                i4 = PlaylistVideoListRender.ADAPTER.encodedSizeWithTag(54681060, playlistVideoListRender);
            }
            return i6 + i4 + itemSectionRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ItemSectionRender redact(ItemSectionRender itemSectionRender) {
            Builder newBuilder = itemSectionRender.newBuilder();
            VideoListRender videoListRender = newBuilder.videoList;
            if (videoListRender != null) {
                newBuilder.videoList = VideoListRender.ADAPTER.redact(videoListRender);
            }
            ShelfRender shelfRender = newBuilder.shelf;
            if (shelfRender != null) {
                newBuilder.shelf = ShelfRender.ADAPTER.redact(shelfRender);
            }
            WatchVideoInfo watchVideoInfo = newBuilder.info;
            if (watchVideoInfo != null) {
                newBuilder.info = WatchVideoInfo.ADAPTER.redact(watchVideoInfo);
            }
            PlaylistVideoListRender playlistVideoListRender = newBuilder.playlist;
            if (playlistVideoListRender != null) {
                newBuilder.playlist = PlaylistVideoListRender.ADAPTER.redact(playlistVideoListRender);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ItemSectionRender(VideoListRender videoListRender, ShelfRender shelfRender, WatchVideoInfo watchVideoInfo, PlaylistVideoListRender playlistVideoListRender) {
        this(videoListRender, shelfRender, watchVideoInfo, playlistVideoListRender, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemSectionRender)) {
            return false;
        }
        ItemSectionRender itemSectionRender = (ItemSectionRender) obj;
        if (unknownFields().equals(itemSectionRender.unknownFields()) && Internal.equals(this.videoList, itemSectionRender.videoList) && Internal.equals(this.shelf, itemSectionRender.shelf) && Internal.equals(this.info, itemSectionRender.info) && Internal.equals(this.playlist, itemSectionRender.playlist)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = this.hashCode;
        if (i4 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            VideoListRender videoListRender = this.videoList;
            int i5 = 0;
            if (videoListRender != null) {
                i = videoListRender.hashCode();
            } else {
                i = 0;
            }
            int i6 = (hashCode + i) * 37;
            ShelfRender shelfRender = this.shelf;
            if (shelfRender != null) {
                i2 = shelfRender.hashCode();
            } else {
                i2 = 0;
            }
            int i7 = (i6 + i2) * 37;
            WatchVideoInfo watchVideoInfo = this.info;
            if (watchVideoInfo != null) {
                i3 = watchVideoInfo.hashCode();
            } else {
                i3 = 0;
            }
            int i8 = (i7 + i3) * 37;
            PlaylistVideoListRender playlistVideoListRender = this.playlist;
            if (playlistVideoListRender != null) {
                i5 = playlistVideoListRender.hashCode();
            }
            int i9 = i8 + i5;
            this.hashCode = i9;
            return i9;
        }
        return i4;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.videoList != null) {
            sb.append(", videoList=");
            sb.append(this.videoList);
        }
        if (this.shelf != null) {
            sb.append(", shelf=");
            sb.append(this.shelf);
        }
        if (this.info != null) {
            sb.append(", info=");
            sb.append(this.info);
        }
        if (this.playlist != null) {
            sb.append(", playlist=");
            sb.append(this.playlist);
        }
        StringBuilder replace = sb.replace(0, 2, "ItemSectionRender{");
        replace.append('}');
        return replace.toString();
    }

    public ItemSectionRender(VideoListRender videoListRender, ShelfRender shelfRender, WatchVideoInfo watchVideoInfo, PlaylistVideoListRender playlistVideoListRender, ByteString byteString) {
        super(ADAPTER, byteString);
        this.videoList = videoListRender;
        this.shelf = shelfRender;
        this.info = watchVideoInfo;
        this.playlist = playlistVideoListRender;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.videoList = this.videoList;
        builder.shelf = this.shelf;
        builder.info = this.info;
        builder.playlist = this.playlist;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
