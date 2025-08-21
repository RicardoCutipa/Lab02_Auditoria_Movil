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
public final class HeroVideoContainer extends Message<HeroVideoContainer, Builder> {
    public static final ProtoAdapter<HeroVideoContainer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.HeroVideoRenderer#ADAPTER", tag = 122710540)
    public final HeroVideoRenderer heroVideo;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<HeroVideoContainer, Builder> {
        public HeroVideoRenderer heroVideo;

        public Builder heroVideo(HeroVideoRenderer heroVideoRenderer) {
            this.heroVideo = heroVideoRenderer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public HeroVideoContainer build() {
            return new HeroVideoContainer(this.heroVideo, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, HeroVideoContainer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public HeroVideoContainer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 122710540) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.heroVideo(HeroVideoRenderer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, HeroVideoContainer heroVideoContainer) {
            HeroVideoRenderer heroVideoRenderer = heroVideoContainer.heroVideo;
            if (heroVideoRenderer != null) {
                HeroVideoRenderer.ADAPTER.encodeWithTag(protoWriter, 122710540, heroVideoRenderer);
            }
            protoWriter.writeBytes(heroVideoContainer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(HeroVideoContainer heroVideoContainer) {
            int i;
            HeroVideoRenderer heroVideoRenderer = heroVideoContainer.heroVideo;
            if (heroVideoRenderer != null) {
                i = HeroVideoRenderer.ADAPTER.encodedSizeWithTag(122710540, heroVideoRenderer);
            } else {
                i = 0;
            }
            return i + heroVideoContainer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public HeroVideoContainer redact(HeroVideoContainer heroVideoContainer) {
            Builder newBuilder = heroVideoContainer.newBuilder();
            HeroVideoRenderer heroVideoRenderer = newBuilder.heroVideo;
            if (heroVideoRenderer != null) {
                newBuilder.heroVideo = HeroVideoRenderer.ADAPTER.redact(heroVideoRenderer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public HeroVideoContainer(HeroVideoRenderer heroVideoRenderer) {
        this(heroVideoRenderer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeroVideoContainer)) {
            return false;
        }
        HeroVideoContainer heroVideoContainer = (HeroVideoContainer) obj;
        if (unknownFields().equals(heroVideoContainer.unknownFields()) && Internal.equals(this.heroVideo, heroVideoContainer.heroVideo)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            HeroVideoRenderer heroVideoRenderer = this.heroVideo;
            if (heroVideoRenderer != null) {
                i = heroVideoRenderer.hashCode();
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
        if (this.heroVideo != null) {
            sb.append(", heroVideo=");
            sb.append(this.heroVideo);
        }
        StringBuilder replace = sb.replace(0, 2, "HeroVideoContainer{");
        replace.append('}');
        return replace.toString();
    }

    public HeroVideoContainer(HeroVideoRenderer heroVideoRenderer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.heroVideo = heroVideoRenderer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.heroVideo = this.heroVideo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
