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
public final class ChannelListP1 extends Message<ChannelListP1, Builder> {
    public static final ProtoAdapter<ChannelListP1> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ChannelList#ADAPTER", tag = 50195462)
    public final ChannelList p;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelListP1, Builder> {
        public ChannelList p;

        public Builder p(ChannelList channelList) {
            this.p = channelList;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelListP1 build() {
            return new ChannelListP1(this.p, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelListP1.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelListP1 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 50195462) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.p(ChannelList.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ChannelListP1 channelListP1) {
            ChannelList channelList = channelListP1.p;
            if (channelList != null) {
                ChannelList.ADAPTER.encodeWithTag(protoWriter, 50195462, channelList);
            }
            protoWriter.writeBytes(channelListP1.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelListP1 channelListP1) {
            int i;
            ChannelList channelList = channelListP1.p;
            if (channelList != null) {
                i = ChannelList.ADAPTER.encodedSizeWithTag(50195462, channelList);
            } else {
                i = 0;
            }
            return i + channelListP1.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelListP1 redact(ChannelListP1 channelListP1) {
            Builder newBuilder = channelListP1.newBuilder();
            ChannelList channelList = newBuilder.p;
            if (channelList != null) {
                newBuilder.p = ChannelList.ADAPTER.redact(channelList);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelListP1(ChannelList channelList) {
        this(channelList, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelListP1)) {
            return false;
        }
        ChannelListP1 channelListP1 = (ChannelListP1) obj;
        if (unknownFields().equals(channelListP1.unknownFields()) && Internal.equals(this.p, channelListP1.p)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ChannelList channelList = this.p;
            if (channelList != null) {
                i = channelList.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "ChannelListP1{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelListP1(ChannelList channelList, ByteString byteString) {
        super(ADAPTER, byteString);
        this.p = channelList;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.p = this.p;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
