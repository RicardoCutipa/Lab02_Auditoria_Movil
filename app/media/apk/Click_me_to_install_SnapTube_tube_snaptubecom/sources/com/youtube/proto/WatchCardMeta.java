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
public final class WatchCardMeta extends Message<WatchCardMeta, Builder> {
    public static final ProtoAdapter<WatchCardMeta> ADAPTER = new a();
    public static final Integer DEFAULT_TYPE = 0;
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer type;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<WatchCardMeta, Builder> {
        public Integer type;

        public Builder type(Integer num) {
            this.type = num;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public WatchCardMeta build() {
            return new WatchCardMeta(this.type, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, WatchCardMeta.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public WatchCardMeta decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 2) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, WatchCardMeta watchCardMeta) {
            Integer num = watchCardMeta.type;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, num);
            }
            protoWriter.writeBytes(watchCardMeta.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(WatchCardMeta watchCardMeta) {
            int i;
            Integer num = watchCardMeta.type;
            if (num != null) {
                i = ProtoAdapter.INT32.encodedSizeWithTag(2, num);
            } else {
                i = 0;
            }
            return i + watchCardMeta.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public WatchCardMeta redact(WatchCardMeta watchCardMeta) {
            Builder newBuilder = watchCardMeta.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public WatchCardMeta(Integer num) {
        this(num, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WatchCardMeta)) {
            return false;
        }
        WatchCardMeta watchCardMeta = (WatchCardMeta) obj;
        if (unknownFields().equals(watchCardMeta.unknownFields()) && Internal.equals(this.type, watchCardMeta.type)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Integer num = this.type;
            if (num != null) {
                i = num.hashCode();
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
        if (this.type != null) {
            sb.append(", type=");
            sb.append(this.type);
        }
        StringBuilder replace = sb.replace(0, 2, "WatchCardMeta{");
        replace.append('}');
        return replace.toString();
    }

    public WatchCardMeta(Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
