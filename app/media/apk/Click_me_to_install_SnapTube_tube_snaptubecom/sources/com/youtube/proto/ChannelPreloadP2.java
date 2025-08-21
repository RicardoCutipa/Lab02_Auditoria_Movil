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
public final class ChannelPreloadP2 extends Message<ChannelPreloadP2, Builder> {
    public static final ProtoAdapter<ChannelPreloadP2> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ChannelPreloadP1#ADAPTER", tag = 49399797)
    public final ChannelPreloadP1 p;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelPreloadP2, Builder> {
        public ChannelPreloadP1 p;

        public Builder p(ChannelPreloadP1 channelPreloadP1) {
            this.p = channelPreloadP1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelPreloadP2 build() {
            return new ChannelPreloadP2(this.p, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelPreloadP2.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelPreloadP2 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 49399797) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.p(ChannelPreloadP1.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ChannelPreloadP2 channelPreloadP2) {
            ChannelPreloadP1 channelPreloadP1 = channelPreloadP2.p;
            if (channelPreloadP1 != null) {
                ChannelPreloadP1.ADAPTER.encodeWithTag(protoWriter, 49399797, channelPreloadP1);
            }
            protoWriter.writeBytes(channelPreloadP2.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelPreloadP2 channelPreloadP2) {
            int i;
            ChannelPreloadP1 channelPreloadP1 = channelPreloadP2.p;
            if (channelPreloadP1 != null) {
                i = ChannelPreloadP1.ADAPTER.encodedSizeWithTag(49399797, channelPreloadP1);
            } else {
                i = 0;
            }
            return i + channelPreloadP2.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelPreloadP2 redact(ChannelPreloadP2 channelPreloadP2) {
            Builder newBuilder = channelPreloadP2.newBuilder();
            ChannelPreloadP1 channelPreloadP1 = newBuilder.p;
            if (channelPreloadP1 != null) {
                newBuilder.p = ChannelPreloadP1.ADAPTER.redact(channelPreloadP1);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelPreloadP2(ChannelPreloadP1 channelPreloadP1) {
        this(channelPreloadP1, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelPreloadP2)) {
            return false;
        }
        ChannelPreloadP2 channelPreloadP2 = (ChannelPreloadP2) obj;
        if (unknownFields().equals(channelPreloadP2.unknownFields()) && Internal.equals(this.p, channelPreloadP2.p)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ChannelPreloadP1 channelPreloadP1 = this.p;
            if (channelPreloadP1 != null) {
                i = channelPreloadP1.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "ChannelPreloadP2{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelPreloadP2(ChannelPreloadP1 channelPreloadP1, ByteString byteString) {
        super(ADAPTER, byteString);
        this.p = channelPreloadP1;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.p = this.p;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
