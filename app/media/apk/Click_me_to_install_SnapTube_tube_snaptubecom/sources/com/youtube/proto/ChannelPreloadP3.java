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
public final class ChannelPreloadP3 extends Message<ChannelPreloadP3, Builder> {
    public static final ProtoAdapter<ChannelPreloadP3> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ChannelPreloadP2#ADAPTER", tag = 4)
    public final ChannelPreloadP2 p;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelPreloadP3, Builder> {
        public ChannelPreloadP2 p;

        public Builder p(ChannelPreloadP2 channelPreloadP2) {
            this.p = channelPreloadP2;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelPreloadP3 build() {
            return new ChannelPreloadP3(this.p, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelPreloadP3.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelPreloadP3 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 4) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.p(ChannelPreloadP2.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ChannelPreloadP3 channelPreloadP3) {
            ChannelPreloadP2 channelPreloadP2 = channelPreloadP3.p;
            if (channelPreloadP2 != null) {
                ChannelPreloadP2.ADAPTER.encodeWithTag(protoWriter, 4, channelPreloadP2);
            }
            protoWriter.writeBytes(channelPreloadP3.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelPreloadP3 channelPreloadP3) {
            int i;
            ChannelPreloadP2 channelPreloadP2 = channelPreloadP3.p;
            if (channelPreloadP2 != null) {
                i = ChannelPreloadP2.ADAPTER.encodedSizeWithTag(4, channelPreloadP2);
            } else {
                i = 0;
            }
            return i + channelPreloadP3.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelPreloadP3 redact(ChannelPreloadP3 channelPreloadP3) {
            Builder newBuilder = channelPreloadP3.newBuilder();
            ChannelPreloadP2 channelPreloadP2 = newBuilder.p;
            if (channelPreloadP2 != null) {
                newBuilder.p = ChannelPreloadP2.ADAPTER.redact(channelPreloadP2);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelPreloadP3(ChannelPreloadP2 channelPreloadP2) {
        this(channelPreloadP2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelPreloadP3)) {
            return false;
        }
        ChannelPreloadP3 channelPreloadP3 = (ChannelPreloadP3) obj;
        if (unknownFields().equals(channelPreloadP3.unknownFields()) && Internal.equals(this.p, channelPreloadP3.p)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ChannelPreloadP2 channelPreloadP2 = this.p;
            if (channelPreloadP2 != null) {
                i = channelPreloadP2.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "ChannelPreloadP3{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelPreloadP3(ChannelPreloadP2 channelPreloadP2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.p = channelPreloadP2;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.p = this.p;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
