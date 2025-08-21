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
public final class ChannelListP2 extends Message<ChannelListP2, Builder> {
    public static final ProtoAdapter<ChannelListP2> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ChannelListP1#ADAPTER", tag = 1)
    public final ChannelListP1 p;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelListP2, Builder> {
        public ChannelListP1 p;

        public Builder p(ChannelListP1 channelListP1) {
            this.p = channelListP1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelListP2 build() {
            return new ChannelListP2(this.p, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelListP2.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelListP2 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.p(ChannelListP1.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ChannelListP2 channelListP2) {
            ChannelListP1 channelListP1 = channelListP2.p;
            if (channelListP1 != null) {
                ChannelListP1.ADAPTER.encodeWithTag(protoWriter, 1, channelListP1);
            }
            protoWriter.writeBytes(channelListP2.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelListP2 channelListP2) {
            int i;
            ChannelListP1 channelListP1 = channelListP2.p;
            if (channelListP1 != null) {
                i = ChannelListP1.ADAPTER.encodedSizeWithTag(1, channelListP1);
            } else {
                i = 0;
            }
            return i + channelListP2.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelListP2 redact(ChannelListP2 channelListP2) {
            Builder newBuilder = channelListP2.newBuilder();
            ChannelListP1 channelListP1 = newBuilder.p;
            if (channelListP1 != null) {
                newBuilder.p = ChannelListP1.ADAPTER.redact(channelListP1);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelListP2(ChannelListP1 channelListP1) {
        this(channelListP1, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelListP2)) {
            return false;
        }
        ChannelListP2 channelListP2 = (ChannelListP2) obj;
        if (unknownFields().equals(channelListP2.unknownFields()) && Internal.equals(this.p, channelListP2.p)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ChannelListP1 channelListP1 = this.p;
            if (channelListP1 != null) {
                i = channelListP1.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "ChannelListP2{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelListP2(ChannelListP1 channelListP1, ByteString byteString) {
        super(ADAPTER, byteString);
        this.p = channelListP1;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.p = this.p;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
