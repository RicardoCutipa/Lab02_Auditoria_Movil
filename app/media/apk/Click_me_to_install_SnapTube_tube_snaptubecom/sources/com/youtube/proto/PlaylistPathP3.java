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
public final class PlaylistPathP3 extends Message<PlaylistPathP3, Builder> {
    public static final ProtoAdapter<PlaylistPathP3> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.PlaylistPathP2#ADAPTER", tag = 1)
    public final PlaylistPathP2 p;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PlaylistPathP3, Builder> {
        public PlaylistPathP2 p;

        public Builder p(PlaylistPathP2 playlistPathP2) {
            this.p = playlistPathP2;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public PlaylistPathP3 build() {
            return new PlaylistPathP3(this.p, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlaylistPathP3.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlaylistPathP3 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.p(PlaylistPathP2.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PlaylistPathP3 playlistPathP3) {
            PlaylistPathP2 playlistPathP2 = playlistPathP3.p;
            if (playlistPathP2 != null) {
                PlaylistPathP2.ADAPTER.encodeWithTag(protoWriter, 1, playlistPathP2);
            }
            protoWriter.writeBytes(playlistPathP3.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlaylistPathP3 playlistPathP3) {
            int i;
            PlaylistPathP2 playlistPathP2 = playlistPathP3.p;
            if (playlistPathP2 != null) {
                i = PlaylistPathP2.ADAPTER.encodedSizeWithTag(1, playlistPathP2);
            } else {
                i = 0;
            }
            return i + playlistPathP3.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlaylistPathP3 redact(PlaylistPathP3 playlistPathP3) {
            Builder newBuilder = playlistPathP3.newBuilder();
            PlaylistPathP2 playlistPathP2 = newBuilder.p;
            if (playlistPathP2 != null) {
                newBuilder.p = PlaylistPathP2.ADAPTER.redact(playlistPathP2);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlaylistPathP3(PlaylistPathP2 playlistPathP2) {
        this(playlistPathP2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaylistPathP3)) {
            return false;
        }
        PlaylistPathP3 playlistPathP3 = (PlaylistPathP3) obj;
        if (unknownFields().equals(playlistPathP3.unknownFields()) && Internal.equals(this.p, playlistPathP3.p)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            PlaylistPathP2 playlistPathP2 = this.p;
            if (playlistPathP2 != null) {
                i = playlistPathP2.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "PlaylistPathP3{");
        replace.append('}');
        return replace.toString();
    }

    public PlaylistPathP3(PlaylistPathP2 playlistPathP2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.p = playlistPathP2;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.p = this.p;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
