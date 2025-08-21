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
public final class ContinuationContent extends Message<ContinuationContent, Builder> {
    public static final ProtoAdapter<ContinuationContent> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.SectionListRenderer#ADAPTER", tag = 49399797)
    public final SectionListRenderer list;
    @WireField(adapter = "com.youtube.proto.PlaylistVideoListRender#ADAPTER", tag = 54681060)
    public final PlaylistVideoListRender playlist;
    @WireField(adapter = "com.youtube.proto.VideoListRender#ADAPTER", tag = 50195462)
    public final VideoListRender videoList;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ContinuationContent, Builder> {
        public SectionListRenderer list;
        public PlaylistVideoListRender playlist;
        public VideoListRender videoList;

        public Builder list(SectionListRenderer sectionListRenderer) {
            this.list = sectionListRenderer;
            return this;
        }

        public Builder playlist(PlaylistVideoListRender playlistVideoListRender) {
            this.playlist = playlistVideoListRender;
            return this;
        }

        public Builder videoList(VideoListRender videoListRender) {
            this.videoList = videoListRender;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ContinuationContent build() {
            return new ContinuationContent(this.list, this.playlist, this.videoList, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ContinuationContent.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ContinuationContent decode(ProtoReader protoReader) {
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
                                builder.playlist(PlaylistVideoListRender.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.videoList(VideoListRender.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.list(SectionListRenderer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ContinuationContent continuationContent) {
            SectionListRenderer sectionListRenderer = continuationContent.list;
            if (sectionListRenderer != null) {
                SectionListRenderer.ADAPTER.encodeWithTag(protoWriter, 49399797, sectionListRenderer);
            }
            PlaylistVideoListRender playlistVideoListRender = continuationContent.playlist;
            if (playlistVideoListRender != null) {
                PlaylistVideoListRender.ADAPTER.encodeWithTag(protoWriter, 54681060, playlistVideoListRender);
            }
            VideoListRender videoListRender = continuationContent.videoList;
            if (videoListRender != null) {
                VideoListRender.ADAPTER.encodeWithTag(protoWriter, 50195462, videoListRender);
            }
            protoWriter.writeBytes(continuationContent.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ContinuationContent continuationContent) {
            int i;
            int i2;
            SectionListRenderer sectionListRenderer = continuationContent.list;
            int i3 = 0;
            if (sectionListRenderer != null) {
                i = SectionListRenderer.ADAPTER.encodedSizeWithTag(49399797, sectionListRenderer);
            } else {
                i = 0;
            }
            PlaylistVideoListRender playlistVideoListRender = continuationContent.playlist;
            if (playlistVideoListRender != null) {
                i2 = PlaylistVideoListRender.ADAPTER.encodedSizeWithTag(54681060, playlistVideoListRender);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            VideoListRender videoListRender = continuationContent.videoList;
            if (videoListRender != null) {
                i3 = VideoListRender.ADAPTER.encodedSizeWithTag(50195462, videoListRender);
            }
            return i4 + i3 + continuationContent.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ContinuationContent redact(ContinuationContent continuationContent) {
            Builder newBuilder = continuationContent.newBuilder();
            SectionListRenderer sectionListRenderer = newBuilder.list;
            if (sectionListRenderer != null) {
                newBuilder.list = SectionListRenderer.ADAPTER.redact(sectionListRenderer);
            }
            PlaylistVideoListRender playlistVideoListRender = newBuilder.playlist;
            if (playlistVideoListRender != null) {
                newBuilder.playlist = PlaylistVideoListRender.ADAPTER.redact(playlistVideoListRender);
            }
            VideoListRender videoListRender = newBuilder.videoList;
            if (videoListRender != null) {
                newBuilder.videoList = VideoListRender.ADAPTER.redact(videoListRender);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ContinuationContent(SectionListRenderer sectionListRenderer, PlaylistVideoListRender playlistVideoListRender, VideoListRender videoListRender) {
        this(sectionListRenderer, playlistVideoListRender, videoListRender, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContinuationContent)) {
            return false;
        }
        ContinuationContent continuationContent = (ContinuationContent) obj;
        if (unknownFields().equals(continuationContent.unknownFields()) && Internal.equals(this.list, continuationContent.list) && Internal.equals(this.playlist, continuationContent.playlist) && Internal.equals(this.videoList, continuationContent.videoList)) {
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
            SectionListRenderer sectionListRenderer = this.list;
            int i4 = 0;
            if (sectionListRenderer != null) {
                i = sectionListRenderer.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            PlaylistVideoListRender playlistVideoListRender = this.playlist;
            if (playlistVideoListRender != null) {
                i2 = playlistVideoListRender.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            VideoListRender videoListRender = this.videoList;
            if (videoListRender != null) {
                i4 = videoListRender.hashCode();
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
        if (this.list != null) {
            sb.append(", list=");
            sb.append(this.list);
        }
        if (this.playlist != null) {
            sb.append(", playlist=");
            sb.append(this.playlist);
        }
        if (this.videoList != null) {
            sb.append(", videoList=");
            sb.append(this.videoList);
        }
        StringBuilder replace = sb.replace(0, 2, "ContinuationContent{");
        replace.append('}');
        return replace.toString();
    }

    public ContinuationContent(SectionListRenderer sectionListRenderer, PlaylistVideoListRender playlistVideoListRender, VideoListRender videoListRender, ByteString byteString) {
        super(ADAPTER, byteString);
        this.list = sectionListRenderer;
        this.playlist = playlistVideoListRender;
        this.videoList = videoListRender;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.list = this.list;
        builder.playlist = this.playlist;
        builder.videoList = this.videoList;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
