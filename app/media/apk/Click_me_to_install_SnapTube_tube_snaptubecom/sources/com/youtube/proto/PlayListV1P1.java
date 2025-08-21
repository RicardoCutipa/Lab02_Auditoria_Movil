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
public final class PlayListV1P1 extends Message<PlayListV1P1, Builder> {
    public static final ProtoAdapter<PlayListV1P1> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.PlayListV1#ADAPTER", tag = 54681060)
    public final PlayListV1 p;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<PlayListV1P1, Builder> {
        public PlayListV1 p;

        public Builder p(PlayListV1 playListV1) {
            this.p = playListV1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public PlayListV1P1 build() {
            return new PlayListV1P1(this.p, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PlayListV1P1.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PlayListV1P1 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 54681060) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.p(PlayListV1.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PlayListV1P1 playListV1P1) {
            PlayListV1 playListV1 = playListV1P1.p;
            if (playListV1 != null) {
                PlayListV1.ADAPTER.encodeWithTag(protoWriter, 54681060, playListV1);
            }
            protoWriter.writeBytes(playListV1P1.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PlayListV1P1 playListV1P1) {
            int i;
            PlayListV1 playListV1 = playListV1P1.p;
            if (playListV1 != null) {
                i = PlayListV1.ADAPTER.encodedSizeWithTag(54681060, playListV1);
            } else {
                i = 0;
            }
            return i + playListV1P1.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PlayListV1P1 redact(PlayListV1P1 playListV1P1) {
            Builder newBuilder = playListV1P1.newBuilder();
            PlayListV1 playListV1 = newBuilder.p;
            if (playListV1 != null) {
                newBuilder.p = PlayListV1.ADAPTER.redact(playListV1);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PlayListV1P1(PlayListV1 playListV1) {
        this(playListV1, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlayListV1P1)) {
            return false;
        }
        PlayListV1P1 playListV1P1 = (PlayListV1P1) obj;
        if (unknownFields().equals(playListV1P1.unknownFields()) && Internal.equals(this.p, playListV1P1.p)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            PlayListV1 playListV1 = this.p;
            if (playListV1 != null) {
                i = playListV1.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "PlayListV1P1{");
        replace.append('}');
        return replace.toString();
    }

    public PlayListV1P1(PlayListV1 playListV1, ByteString byteString) {
        super(ADAPTER, byteString);
        this.p = playListV1;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.p = this.p;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
