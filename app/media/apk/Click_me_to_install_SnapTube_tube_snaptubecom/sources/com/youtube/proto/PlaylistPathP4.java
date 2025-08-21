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
public final class PlaylistPathP4 extends Message<PlaylistPathP4, Builder> {
    public static final ProtoAdapter<PlaylistPathP4> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.PlaylistPathP3#ADAPTER", tag = 66439850)
    public final PlaylistPathP3 p;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PlaylistPathP4, Builder> {
        public PlaylistPathP3 p;

        public Builder p(PlaylistPathP3 playlistPathP3) {
            this.p = playlistPathP3;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public PlaylistPathP4 build() {
            return new PlaylistPathP4(this.p, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlaylistPathP4.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlaylistPathP4 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 66439850) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.p(PlaylistPathP3.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PlaylistPathP4 playlistPathP4) {
            PlaylistPathP3 playlistPathP3 = playlistPathP4.p;
            if (playlistPathP3 != null) {
                PlaylistPathP3.ADAPTER.encodeWithTag(protoWriter, 66439850, playlistPathP3);
            }
            protoWriter.writeBytes(playlistPathP4.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlaylistPathP4 playlistPathP4) {
            int i;
            PlaylistPathP3 playlistPathP3 = playlistPathP4.p;
            if (playlistPathP3 != null) {
                i = PlaylistPathP3.ADAPTER.encodedSizeWithTag(66439850, playlistPathP3);
            } else {
                i = 0;
            }
            return i + playlistPathP4.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlaylistPathP4 redact(PlaylistPathP4 playlistPathP4) {
            Builder newBuilder = playlistPathP4.newBuilder();
            PlaylistPathP3 playlistPathP3 = newBuilder.p;
            if (playlistPathP3 != null) {
                newBuilder.p = PlaylistPathP3.ADAPTER.redact(playlistPathP3);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlaylistPathP4(PlaylistPathP3 playlistPathP3) {
        this(playlistPathP3, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaylistPathP4)) {
            return false;
        }
        PlaylistPathP4 playlistPathP4 = (PlaylistPathP4) obj;
        if (unknownFields().equals(playlistPathP4.unknownFields()) && Internal.equals(this.p, playlistPathP4.p)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            PlaylistPathP3 playlistPathP3 = this.p;
            if (playlistPathP3 != null) {
                i = playlistPathP3.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "PlaylistPathP4{");
        replace.append('}');
        return replace.toString();
    }

    public PlaylistPathP4(PlaylistPathP3 playlistPathP3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.p = playlistPathP3;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.p = this.p;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
