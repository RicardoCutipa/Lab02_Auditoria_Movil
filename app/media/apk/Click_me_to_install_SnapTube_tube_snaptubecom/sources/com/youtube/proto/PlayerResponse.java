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
public final class PlayerResponse extends Message<PlayerResponse, Builder> {
    public static final ProtoAdapter<PlayerResponse> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.MediaContainer#ADAPTER", tag = 4)
    public final MediaContainer media;
    @WireField(adapter = "com.youtube.proto.MetaInfo#ADAPTER", tag = 11)
    public final MetaInfo metaInfo;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PlayerResponse, Builder> {
        public MediaContainer media;
        public MetaInfo metaInfo;

        public Builder media(MediaContainer mediaContainer) {
            this.media = mediaContainer;
            return this;
        }

        public Builder metaInfo(MetaInfo metaInfo) {
            this.metaInfo = metaInfo;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public PlayerResponse build() {
            return new PlayerResponse(this.media, this.metaInfo, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlayerResponse.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlayerResponse decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 4) {
                        if (nextTag != 11) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.metaInfo(MetaInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.media(MediaContainer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PlayerResponse playerResponse) {
            MediaContainer mediaContainer = playerResponse.media;
            if (mediaContainer != null) {
                MediaContainer.ADAPTER.encodeWithTag(protoWriter, 4, mediaContainer);
            }
            MetaInfo metaInfo = playerResponse.metaInfo;
            if (metaInfo != null) {
                MetaInfo.ADAPTER.encodeWithTag(protoWriter, 11, metaInfo);
            }
            protoWriter.writeBytes(playerResponse.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlayerResponse playerResponse) {
            int i;
            MediaContainer mediaContainer = playerResponse.media;
            int i2 = 0;
            if (mediaContainer != null) {
                i = MediaContainer.ADAPTER.encodedSizeWithTag(4, mediaContainer);
            } else {
                i = 0;
            }
            MetaInfo metaInfo = playerResponse.metaInfo;
            if (metaInfo != null) {
                i2 = MetaInfo.ADAPTER.encodedSizeWithTag(11, metaInfo);
            }
            return i + i2 + playerResponse.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlayerResponse redact(PlayerResponse playerResponse) {
            Builder newBuilder = playerResponse.newBuilder();
            MediaContainer mediaContainer = newBuilder.media;
            if (mediaContainer != null) {
                newBuilder.media = MediaContainer.ADAPTER.redact(mediaContainer);
            }
            MetaInfo metaInfo = newBuilder.metaInfo;
            if (metaInfo != null) {
                newBuilder.metaInfo = MetaInfo.ADAPTER.redact(metaInfo);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlayerResponse(MediaContainer mediaContainer, MetaInfo metaInfo) {
        this(mediaContainer, metaInfo, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlayerResponse)) {
            return false;
        }
        PlayerResponse playerResponse = (PlayerResponse) obj;
        if (unknownFields().equals(playerResponse.unknownFields()) && Internal.equals(this.media, playerResponse.media) && Internal.equals(this.metaInfo, playerResponse.metaInfo)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            MediaContainer mediaContainer = this.media;
            int i3 = 0;
            if (mediaContainer != null) {
                i = mediaContainer.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            MetaInfo metaInfo = this.metaInfo;
            if (metaInfo != null) {
                i3 = metaInfo.hashCode();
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
        if (this.media != null) {
            sb.append(", media=");
            sb.append(this.media);
        }
        if (this.metaInfo != null) {
            sb.append(", metaInfo=");
            sb.append(this.metaInfo);
        }
        StringBuilder replace = sb.replace(0, 2, "PlayerResponse{");
        replace.append('}');
        return replace.toString();
    }

    public PlayerResponse(MediaContainer mediaContainer, MetaInfo metaInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.media = mediaContainer;
        this.metaInfo = metaInfo;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.media = this.media;
        builder.metaInfo = this.metaInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
