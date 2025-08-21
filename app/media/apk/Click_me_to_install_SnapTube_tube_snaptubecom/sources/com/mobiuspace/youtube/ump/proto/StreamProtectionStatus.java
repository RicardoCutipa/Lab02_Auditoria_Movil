package com.mobiuspace.youtube.ump.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;
/* loaded from: classes3.dex */
public final class StreamProtectionStatus extends Message<StreamProtectionStatus, Builder> {
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer field2;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer status;
    public static final ProtoAdapter<StreamProtectionStatus> ADAPTER = new a();
    public static final Integer DEFAULT_STATUS = 0;
    public static final Integer DEFAULT_FIELD2 = 0;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<StreamProtectionStatus, Builder> {
        public Integer field2;
        public Integer status;

        public Builder field2(Integer num) {
            this.field2 = num;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public StreamProtectionStatus build() {
            return new StreamProtectionStatus(this.status, this.field2, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, StreamProtectionStatus.class, "type.googleapis.com/video_streaming.StreamProtectionStatus", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public StreamProtectionStatus decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            protoReader.readUnknownField(nextTag);
                        } else {
                            builder.field2(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.status(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, StreamProtectionStatus streamProtectionStatus) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, streamProtectionStatus.status);
            protoAdapter.encodeWithTag(protoWriter, 2, streamProtectionStatus.field2);
            protoWriter.writeBytes(streamProtectionStatus.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(StreamProtectionStatus streamProtectionStatus) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, streamProtectionStatus.status) + protoAdapter.encodedSizeWithTag(2, streamProtectionStatus.field2) + streamProtectionStatus.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public StreamProtectionStatus redact(StreamProtectionStatus streamProtectionStatus) {
            Builder newBuilder = streamProtectionStatus.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public StreamProtectionStatus(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StreamProtectionStatus)) {
            return false;
        }
        StreamProtectionStatus streamProtectionStatus = (StreamProtectionStatus) obj;
        if (unknownFields().equals(streamProtectionStatus.unknownFields()) && Internal.equals(this.status, streamProtectionStatus.status) && Internal.equals(this.field2, streamProtectionStatus.field2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Integer num = this.status;
            int i3 = 0;
            if (num != null) {
                i = num.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            Integer num2 = this.field2;
            if (num2 != null) {
                i3 = num2.hashCode();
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
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.field2 != null) {
            sb.append(", field2=");
            sb.append(this.field2);
        }
        StringBuilder replace = sb.replace(0, 2, "StreamProtectionStatus{");
        replace.append('}');
        return replace.toString();
    }

    public StreamProtectionStatus(Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.status = num;
        this.field2 = num2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.status = this.status;
        builder.field2 = this.field2;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
