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
public final class PlaylistPathP1 extends Message<PlaylistPathP1, Builder> {
    public static final ProtoAdapter<PlaylistPathP1> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.PlaylistPathP#ADAPTER", tag = 3)
    public final PlaylistPathP p;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PlaylistPathP1, Builder> {
        public PlaylistPathP p;

        public Builder p(PlaylistPathP playlistPathP) {
            this.p = playlistPathP;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public PlaylistPathP1 build() {
            return new PlaylistPathP1(this.p, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlaylistPathP1.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlaylistPathP1 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 3) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.p(PlaylistPathP.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PlaylistPathP1 playlistPathP1) {
            PlaylistPathP playlistPathP = playlistPathP1.p;
            if (playlistPathP != null) {
                PlaylistPathP.ADAPTER.encodeWithTag(protoWriter, 3, playlistPathP);
            }
            protoWriter.writeBytes(playlistPathP1.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlaylistPathP1 playlistPathP1) {
            int i;
            PlaylistPathP playlistPathP = playlistPathP1.p;
            if (playlistPathP != null) {
                i = PlaylistPathP.ADAPTER.encodedSizeWithTag(3, playlistPathP);
            } else {
                i = 0;
            }
            return i + playlistPathP1.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlaylistPathP1 redact(PlaylistPathP1 playlistPathP1) {
            Builder newBuilder = playlistPathP1.newBuilder();
            PlaylistPathP playlistPathP = newBuilder.p;
            if (playlistPathP != null) {
                newBuilder.p = PlaylistPathP.ADAPTER.redact(playlistPathP);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlaylistPathP1(PlaylistPathP playlistPathP) {
        this(playlistPathP, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaylistPathP1)) {
            return false;
        }
        PlaylistPathP1 playlistPathP1 = (PlaylistPathP1) obj;
        if (unknownFields().equals(playlistPathP1.unknownFields()) && Internal.equals(this.p, playlistPathP1.p)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            PlaylistPathP playlistPathP = this.p;
            if (playlistPathP != null) {
                i = playlistPathP.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "PlaylistPathP1{");
        replace.append('}');
        return replace.toString();
    }

    public PlaylistPathP1(PlaylistPathP playlistPathP, ByteString byteString) {
        super(ADAPTER, byteString);
        this.p = playlistPathP;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.p = this.p;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
