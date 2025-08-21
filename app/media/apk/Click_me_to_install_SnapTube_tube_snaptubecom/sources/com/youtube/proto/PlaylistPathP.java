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
public final class PlaylistPathP extends Message<PlaylistPathP, Builder> {
    public static final ProtoAdapter<PlaylistPathP> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.PlaylistPath#ADAPTER", tag = 73844191)
    public final PlaylistPath p;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PlaylistPathP, Builder> {
        public PlaylistPath p;

        public Builder p(PlaylistPath playlistPath) {
            this.p = playlistPath;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public PlaylistPathP build() {
            return new PlaylistPathP(this.p, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlaylistPathP.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlaylistPathP decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 73844191) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.p(PlaylistPath.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PlaylistPathP playlistPathP) {
            PlaylistPath playlistPath = playlistPathP.p;
            if (playlistPath != null) {
                PlaylistPath.ADAPTER.encodeWithTag(protoWriter, 73844191, playlistPath);
            }
            protoWriter.writeBytes(playlistPathP.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlaylistPathP playlistPathP) {
            int i;
            PlaylistPath playlistPath = playlistPathP.p;
            if (playlistPath != null) {
                i = PlaylistPath.ADAPTER.encodedSizeWithTag(73844191, playlistPath);
            } else {
                i = 0;
            }
            return i + playlistPathP.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlaylistPathP redact(PlaylistPathP playlistPathP) {
            Builder newBuilder = playlistPathP.newBuilder();
            PlaylistPath playlistPath = newBuilder.p;
            if (playlistPath != null) {
                newBuilder.p = PlaylistPath.ADAPTER.redact(playlistPath);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlaylistPathP(PlaylistPath playlistPath) {
        this(playlistPath, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaylistPathP)) {
            return false;
        }
        PlaylistPathP playlistPathP = (PlaylistPathP) obj;
        if (unknownFields().equals(playlistPathP.unknownFields()) && Internal.equals(this.p, playlistPathP.p)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            PlaylistPath playlistPath = this.p;
            if (playlistPath != null) {
                i = playlistPath.hashCode();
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
        if (this.p != null) {
            sb.append(", p=");
            sb.append(this.p);
        }
        StringBuilder replace = sb.replace(0, 2, "PlaylistPathP{");
        replace.append('}');
        return replace.toString();
    }

    public PlaylistPathP(PlaylistPath playlistPath, ByteString byteString) {
        super(ADAPTER, byteString);
        this.p = playlistPath;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.p = this.p;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
