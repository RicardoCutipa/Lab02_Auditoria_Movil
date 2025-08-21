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
public final class NextEndpoint extends Message<NextEndpoint, Builder> {
    public static final ProtoAdapter<NextEndpoint> ADAPTER = new a();
    public static final String DEFAULT_CLICKTRACKINGPARAMS = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String clickTrackingParams;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<NextEndpoint, Builder> {
        public String clickTrackingParams;

        public Builder clickTrackingParams(String str) {
            this.clickTrackingParams = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public NextEndpoint build() {
            return new NextEndpoint(this.clickTrackingParams, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, NextEndpoint.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public NextEndpoint decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.clickTrackingParams(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, NextEndpoint nextEndpoint) {
            String str = nextEndpoint.clickTrackingParams;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            protoWriter.writeBytes(nextEndpoint.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(NextEndpoint nextEndpoint) {
            int i;
            String str = nextEndpoint.clickTrackingParams;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            return i + nextEndpoint.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public NextEndpoint redact(NextEndpoint nextEndpoint) {
            Builder newBuilder = nextEndpoint.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public NextEndpoint(String str) {
        this(str, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NextEndpoint)) {
            return false;
        }
        NextEndpoint nextEndpoint = (NextEndpoint) obj;
        if (unknownFields().equals(nextEndpoint.unknownFields()) && Internal.equals(this.clickTrackingParams, nextEndpoint.clickTrackingParams)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.clickTrackingParams;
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
        if (this.clickTrackingParams != null) {
            sb.append(", clickTrackingParams=");
            sb.append(this.clickTrackingParams);
        }
        StringBuilder replace = sb.replace(0, 2, "NextEndpoint{");
        replace.append('}');
        return replace.toString();
    }

    public NextEndpoint(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.clickTrackingParams = str;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.clickTrackingParams = this.clickTrackingParams;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
