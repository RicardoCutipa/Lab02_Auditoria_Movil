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
public final class ChannelListP3 extends Message<ChannelListP3, Builder> {
    public static final ProtoAdapter<ChannelListP3> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ChannelListP2#ADAPTER", tag = 49399797)
    public final ChannelListP2 p;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelListP3, Builder> {
        public ChannelListP2 p;

        public Builder p(ChannelListP2 channelListP2) {
            this.p = channelListP2;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelListP3 build() {
            return new ChannelListP3(this.p, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelListP3.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelListP3 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 49399797) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.p(ChannelListP2.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ChannelListP3 channelListP3) {
            ChannelListP2 channelListP2 = channelListP3.p;
            if (channelListP2 != null) {
                ChannelListP2.ADAPTER.encodeWithTag(protoWriter, 49399797, channelListP2);
            }
            protoWriter.writeBytes(channelListP3.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelListP3 channelListP3) {
            int i;
            ChannelListP2 channelListP2 = channelListP3.p;
            if (channelListP2 != null) {
                i = ChannelListP2.ADAPTER.encodedSizeWithTag(49399797, channelListP2);
            } else {
                i = 0;
            }
            return i + channelListP3.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelListP3 redact(ChannelListP3 channelListP3) {
            Builder newBuilder = channelListP3.newBuilder();
            ChannelListP2 channelListP2 = newBuilder.p;
            if (channelListP2 != null) {
                newBuilder.p = ChannelListP2.ADAPTER.redact(channelListP2);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelListP3(ChannelListP2 channelListP2) {
        this(channelListP2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelListP3)) {
            return false;
        }
        ChannelListP3 channelListP3 = (ChannelListP3) obj;
        if (unknownFields().equals(channelListP3.unknownFields()) && Internal.equals(this.p, channelListP3.p)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ChannelListP2 channelListP2 = this.p;
            if (channelListP2 != null) {
                i = channelListP2.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "ChannelListP3{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelListP3(ChannelListP2 channelListP2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.p = channelListP2;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.p = this.p;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
