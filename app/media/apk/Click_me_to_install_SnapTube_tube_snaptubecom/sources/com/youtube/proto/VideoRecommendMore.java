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
public final class VideoRecommendMore extends Message<VideoRecommendMore, Builder> {
    public static final ProtoAdapter<VideoRecommendMore> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.SectionListRenderer#ADAPTER", tag = 49399797)
    public final SectionListRenderer list;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<VideoRecommendMore, Builder> {
        public SectionListRenderer list;

        public Builder list(SectionListRenderer sectionListRenderer) {
            this.list = sectionListRenderer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public VideoRecommendMore build() {
            return new VideoRecommendMore(this.list, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoRecommendMore.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public VideoRecommendMore decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 49399797) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, VideoRecommendMore videoRecommendMore) {
            SectionListRenderer sectionListRenderer = videoRecommendMore.list;
            if (sectionListRenderer != null) {
                SectionListRenderer.ADAPTER.encodeWithTag(protoWriter, 49399797, sectionListRenderer);
            }
            protoWriter.writeBytes(videoRecommendMore.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(VideoRecommendMore videoRecommendMore) {
            int i;
            SectionListRenderer sectionListRenderer = videoRecommendMore.list;
            if (sectionListRenderer != null) {
                i = SectionListRenderer.ADAPTER.encodedSizeWithTag(49399797, sectionListRenderer);
            } else {
                i = 0;
            }
            return i + videoRecommendMore.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public VideoRecommendMore redact(VideoRecommendMore videoRecommendMore) {
            Builder newBuilder = videoRecommendMore.newBuilder();
            SectionListRenderer sectionListRenderer = newBuilder.list;
            if (sectionListRenderer != null) {
                newBuilder.list = SectionListRenderer.ADAPTER.redact(sectionListRenderer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public VideoRecommendMore(SectionListRenderer sectionListRenderer) {
        this(sectionListRenderer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoRecommendMore)) {
            return false;
        }
        VideoRecommendMore videoRecommendMore = (VideoRecommendMore) obj;
        if (unknownFields().equals(videoRecommendMore.unknownFields()) && Internal.equals(this.list, videoRecommendMore.list)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            SectionListRenderer sectionListRenderer = this.list;
            if (sectionListRenderer != null) {
                i = sectionListRenderer.hashCode();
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
        if (this.list != null) {
            sb.append(", list=");
            sb.append(this.list);
        }
        StringBuilder replace = sb.replace(0, 2, "VideoRecommendMore{");
        replace.append('}');
        return replace.toString();
    }

    public VideoRecommendMore(SectionListRenderer sectionListRenderer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.list = sectionListRenderer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.list = this.list;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
