package com.mobiuspace.youtube.ump.proto;

import com.snaptube.extractor.pluginlib.models.Format;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
/* loaded from: classes3.dex */
public final class OnesieInnertubeResponse extends Message<OnesieInnertubeResponse, Builder> {
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 4)
    public final ByteString body;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.HttpHeader#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<HttpHeader> headers;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.ProxyStatus#ADAPTER", tag = 1)
    public final ProxyStatus proxy_status;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer status;
    public static final ProtoAdapter<OnesieInnertubeResponse> ADAPTER = new a();
    public static final ProxyStatus DEFAULT_PROXY_STATUS = ProxyStatus.VAL_0;
    public static final Integer DEFAULT_STATUS = 0;
    public static final ByteString DEFAULT_BODY = ByteString.EMPTY;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<OnesieInnertubeResponse, Builder> {
        public ByteString body;
        public List<HttpHeader> headers = Internal.newMutableList();
        public ProxyStatus proxy_status;
        public Integer status;

        public Builder body(ByteString byteString) {
            this.body = byteString;
            return this;
        }

        public Builder headers(List<HttpHeader> list) {
            Internal.checkElementsNotNull(list);
            this.headers = list;
            return this;
        }

        public Builder proxy_status(ProxyStatus proxyStatus) {
            this.proxy_status = proxyStatus;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public OnesieInnertubeResponse build() {
            return new OnesieInnertubeResponse(this.proxy_status, this.status, this.headers, this.body, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, OnesieInnertubeResponse.class, "type.googleapis.com/video_streaming.OnesieInnertubeResponse", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public OnesieInnertubeResponse decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                if (nextTag != 4) {
                                    protoReader.readUnknownField(nextTag);
                                } else {
                                    builder.body(ProtoAdapter.BYTES.decode(protoReader));
                                }
                            } else {
                                builder.headers.add(HttpHeader.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        try {
                            builder.proxy_status(ProxyStatus.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                            builder.addUnknownField(nextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                        }
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, OnesieInnertubeResponse onesieInnertubeResponse) {
            ProxyStatus.ADAPTER.encodeWithTag(protoWriter, 1, onesieInnertubeResponse.proxy_status);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, onesieInnertubeResponse.status);
            HttpHeader.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, onesieInnertubeResponse.headers);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 4, onesieInnertubeResponse.body);
            protoWriter.writeBytes(onesieInnertubeResponse.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(OnesieInnertubeResponse onesieInnertubeResponse) {
            return ProxyStatus.ADAPTER.encodedSizeWithTag(1, onesieInnertubeResponse.proxy_status) + ProtoAdapter.INT32.encodedSizeWithTag(2, onesieInnertubeResponse.status) + HttpHeader.ADAPTER.asRepeated().encodedSizeWithTag(3, onesieInnertubeResponse.headers) + ProtoAdapter.BYTES.encodedSizeWithTag(4, onesieInnertubeResponse.body) + onesieInnertubeResponse.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public OnesieInnertubeResponse redact(OnesieInnertubeResponse onesieInnertubeResponse) {
            Builder newBuilder = onesieInnertubeResponse.newBuilder();
            Internal.redactElements(newBuilder.headers, HttpHeader.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public OnesieInnertubeResponse(ProxyStatus proxyStatus, Integer num, List<HttpHeader> list, ByteString byteString) {
        this(proxyStatus, num, list, byteString, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OnesieInnertubeResponse)) {
            return false;
        }
        OnesieInnertubeResponse onesieInnertubeResponse = (OnesieInnertubeResponse) obj;
        if (unknownFields().equals(onesieInnertubeResponse.unknownFields()) && Internal.equals(this.proxy_status, onesieInnertubeResponse.proxy_status) && Internal.equals(this.status, onesieInnertubeResponse.status) && this.headers.equals(onesieInnertubeResponse.headers) && Internal.equals(this.body, onesieInnertubeResponse.body)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3 = this.hashCode;
        if (i3 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ProxyStatus proxyStatus = this.proxy_status;
            int i4 = 0;
            if (proxyStatus != null) {
                i = proxyStatus.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            Integer num = this.status;
            if (num != null) {
                i2 = num.hashCode();
            } else {
                i2 = 0;
            }
            int hashCode2 = (((i5 + i2) * 37) + this.headers.hashCode()) * 37;
            ByteString byteString = this.body;
            if (byteString != null) {
                i4 = byteString.hashCode();
            }
            int i6 = hashCode2 + i4;
            this.hashCode = i6;
            return i6;
        }
        return i3;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.proxy_status != null) {
            sb.append(", proxy_status=");
            sb.append(this.proxy_status);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (!this.headers.isEmpty()) {
            sb.append(", headers=");
            sb.append(this.headers);
        }
        if (this.body != null) {
            sb.append(", body=");
            sb.append(this.body);
        }
        StringBuilder replace = sb.replace(0, 2, "OnesieInnertubeResponse{");
        replace.append('}');
        return replace.toString();
    }

    public OnesieInnertubeResponse(ProxyStatus proxyStatus, Integer num, List<HttpHeader> list, ByteString byteString, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.proxy_status = proxyStatus;
        this.status = num;
        this.headers = Internal.immutableCopyOf(Format.Fields.HEADERS, list);
        this.body = byteString;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.proxy_status = this.proxy_status;
        builder.status = this.status;
        builder.headers = Internal.copyOf(this.headers);
        builder.body = this.body;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
