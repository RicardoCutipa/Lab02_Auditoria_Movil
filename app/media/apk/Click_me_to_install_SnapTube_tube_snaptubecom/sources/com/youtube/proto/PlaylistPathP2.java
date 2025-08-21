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
public final class PlaylistPathP2 extends Message<PlaylistPathP2, Builder> {
    public static final ProtoAdapter<PlaylistPathP2> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.PlaylistPathP1#ADAPTER", tag = 66441108)
    public final PlaylistPathP1 p;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PlaylistPathP2, Builder> {
        public PlaylistPathP1 p;

        public Builder p(PlaylistPathP1 playlistPathP1) {
            this.p = playlistPathP1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public PlaylistPathP2 build() {
            return new PlaylistPathP2(this.p, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlaylistPathP2.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlaylistPathP2 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 66441108) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.p(PlaylistPathP1.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PlaylistPathP2 playlistPathP2) {
            PlaylistPathP1 playlistPathP1 = playlistPathP2.p;
            if (playlistPathP1 != null) {
                PlaylistPathP1.ADAPTER.encodeWithTag(protoWriter, 66441108, playlistPathP1);
            }
            protoWriter.writeBytes(playlistPathP2.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlaylistPathP2 playlistPathP2) {
            int i;
            PlaylistPathP1 playlistPathP1 = playlistPathP2.p;
            if (playlistPathP1 != null) {
                i = PlaylistPathP1.ADAPTER.encodedSizeWithTag(66441108, playlistPathP1);
            } else {
                i = 0;
            }
            return i + playlistPathP2.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlaylistPathP2 redact(PlaylistPathP2 playlistPathP2) {
            Builder newBuilder = playlistPathP2.newBuilder();
            PlaylistPathP1 playlistPathP1 = newBuilder.p;
            if (playlistPathP1 != null) {
                newBuilder.p = PlaylistPathP1.ADAPTER.redact(playlistPathP1);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlaylistPathP2(PlaylistPathP1 playlistPathP1) {
        this(playlistPathP1, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaylistPathP2)) {
            return false;
        }
        PlaylistPathP2 playlistPathP2 = (PlaylistPathP2) obj;
        if (unknownFields().equals(playlistPathP2.unknownFields()) && Internal.equals(this.p, playlistPathP2.p)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            PlaylistPathP1 playlistPathP1 = this.p;
            if (playlistPathP1 != null) {
                i = playlistPathP1.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "PlaylistPathP2{");
        replace.append('}');
        return replace.toString();
    }

    public PlaylistPathP2(PlaylistPathP1 playlistPathP1, ByteString byteString) {
        super(ADAPTER, byteString);
        this.p = playlistPathP1;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.p = this.p;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
