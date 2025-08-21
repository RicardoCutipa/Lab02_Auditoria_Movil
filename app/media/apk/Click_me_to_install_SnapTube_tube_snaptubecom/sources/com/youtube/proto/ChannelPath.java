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
public final class ChannelPath extends Message<ChannelPath, Builder> {
    public static final ProtoAdapter<ChannelPath> ADAPTER = new a();
    public static final String DEFAULT_CHANNELID = "";
    public static final String DEFAULT_CHANNELPATH = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String channelId;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String channelPath;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelPath, Builder> {
        public String channelId;
        public String channelPath;

        public Builder channelId(String str) {
            this.channelId = str;
            return this;
        }

        public Builder channelPath(String str) {
            this.channelPath = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelPath build() {
            return new ChannelPath(this.channelId, this.channelPath, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelPath.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelPath decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 2) {
                        if (nextTag != 4) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.channelPath(ProtoAdapter.STRING.decode(protoReader));
                        }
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
        public void encode(ProtoWriter protoWriter, ChannelPath channelPath) {
            String str = channelPath.channelId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
            }
            String str2 = channelPath.channelPath;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, str2);
            }
            protoWriter.writeBytes(channelPath.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelPath channelPath) {
            int i;
            String str = channelPath.channelId;
            int i2 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
            } else {
                i = 0;
            }
            String str2 = channelPath.channelPath;
            if (str2 != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(4, str2);
            }
            return i + i2 + channelPath.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelPath redact(ChannelPath channelPath) {
            Builder newBuilder = channelPath.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelPath(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelPath)) {
            return false;
        }
        ChannelPath channelPath = (ChannelPath) obj;
        if (unknownFields().equals(channelPath.unknownFields()) && Internal.equals(this.channelId, channelPath.channelId) && Internal.equals(this.channelPath, channelPath.channelPath)) {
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
            int i3 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            String str2 = this.channelPath;
            if (str2 != null) {
                i3 = str2.hashCode();
            }
            int i5 = i4 + i3;
            this.hashCode = i5;
            return i5;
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
        if (this.channelPath != null) {
            sb.append(", channelPath=");
            sb.append(this.channelPath);
        }
        StringBuilder replace = sb.replace(0, 2, "ChannelPath{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelPath(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.channelId = str;
        this.channelPath = str2;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.channelId = this.channelId;
        builder.channelPath = this.channelPath;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
