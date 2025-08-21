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
public final class RichHeaderChannel extends Message<RichHeaderChannel, Builder> {
    public static final ProtoAdapter<RichHeaderChannel> ADAPTER = new a();
    public static final String DEFAULT_CHANNELID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String channelId;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<RichHeaderChannel, Builder> {
        public String channelId;

        public Builder channelId(String str) {
            this.channelId = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public RichHeaderChannel build() {
            return new RichHeaderChannel(this.channelId, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, RichHeaderChannel.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public RichHeaderChannel decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 2) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.channelId(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, RichHeaderChannel richHeaderChannel) {
            String str = richHeaderChannel.channelId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
            }
            protoWriter.writeBytes(richHeaderChannel.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(RichHeaderChannel richHeaderChannel) {
            int i;
            String str = richHeaderChannel.channelId;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
            } else {
                i = 0;
            }
            return i + richHeaderChannel.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public RichHeaderChannel redact(RichHeaderChannel richHeaderChannel) {
            Builder newBuilder = richHeaderChannel.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public RichHeaderChannel(String str) {
        this(str, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RichHeaderChannel)) {
            return false;
        }
        RichHeaderChannel richHeaderChannel = (RichHeaderChannel) obj;
        if (unknownFields().equals(richHeaderChannel.unknownFields()) && Internal.equals(this.channelId, richHeaderChannel.channelId)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.channelId;
            if (str != null) {
                i = str.hashCode();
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
        if (this.channelId != null) {
            sb.append(", channelId=");
            sb.append(this.channelId);
        }
        StringBuilder replace = sb.replace(0, 2, "RichHeaderChannel{");
        replace.append('}');
        return replace.toString();
    }

    public RichHeaderChannel(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.channelId = str;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.channelId = this.channelId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
