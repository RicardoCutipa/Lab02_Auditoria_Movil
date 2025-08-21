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
public final class BigVideo extends Message<BigVideo, Builder> {
    public static final ProtoAdapter<BigVideo> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.VideoContent#ADAPTER", tag = 18)
    public final VideoContent content;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<BigVideo, Builder> {
        public VideoContent content;

        public Builder content(VideoContent videoContent) {
            this.content = videoContent;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BigVideo build() {
            return new BigVideo(this.content, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, BigVideo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public BigVideo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 18) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.content(VideoContent.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, BigVideo bigVideo) {
            VideoContent videoContent = bigVideo.content;
            if (videoContent != null) {
                VideoContent.ADAPTER.encodeWithTag(protoWriter, 18, videoContent);
            }
            protoWriter.writeBytes(bigVideo.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(BigVideo bigVideo) {
            int i;
            VideoContent videoContent = bigVideo.content;
            if (videoContent != null) {
                i = VideoContent.ADAPTER.encodedSizeWithTag(18, videoContent);
            } else {
                i = 0;
            }
            return i + bigVideo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public BigVideo redact(BigVideo bigVideo) {
            Builder newBuilder = bigVideo.newBuilder();
            VideoContent videoContent = newBuilder.content;
            if (videoContent != null) {
                newBuilder.content = VideoContent.ADAPTER.redact(videoContent);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public BigVideo(VideoContent videoContent) {
        this(videoContent, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BigVideo)) {
            return false;
        }
        BigVideo bigVideo = (BigVideo) obj;
        if (unknownFields().equals(bigVideo.unknownFields()) && Internal.equals(this.content, bigVideo.content)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            VideoContent videoContent = this.content;
            if (videoContent != null) {
                i = videoContent.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "BigVideo{");
        replace.append('}');
        return replace.toString();
    }

    public BigVideo(VideoContent videoContent, ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = videoContent;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.content = this.content;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
