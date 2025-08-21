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
public final class OnesiePlayerResponse extends Message<OnesiePlayerResponse, Builder> {
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 4)
    public final ByteString body;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.HttpHeader#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<HttpHeader> headers;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer http_status;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer onesie_proxy_status;
    public static final ProtoAdapter<OnesiePlayerResponse> ADAPTER = new a();
    public static final Integer DEFAULT_ONESIE_PROXY_STATUS = 0;
    public static final Integer DEFAULT_HTTP_STATUS = 0;
    public static final ByteString DEFAULT_BODY = ByteString.EMPTY;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<OnesiePlayerResponse, Builder> {
        public ByteString body;
        public List<HttpHeader> headers = Internal.newMutableList();
        public Integer http_status;
        public Integer onesie_proxy_status;

        public Builder body(ByteString byteString) {
            this.body = byteString;
            return this;
        }

        public Builder headers(List<HttpHeader> list) {
            Internal.checkElementsNotNull(list);
            this.headers = list;
            return this;
        }

        public Builder http_status(Integer num) {
            this.http_status = num;
            return this;
        }

        public Builder onesie_proxy_status(Integer num) {
            this.onesie_proxy_status = num;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public OnesiePlayerResponse build() {
            return new OnesiePlayerResponse(this.onesie_proxy_status, this.http_status, this.headers, this.body, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, OnesiePlayerResponse.class, "type.googleapis.com/video_streaming.OnesiePlayerResponse", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public OnesiePlayerResponse decode(ProtoReader protoReader) {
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
                            builder.http_status(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.onesie_proxy_status(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, OnesiePlayerResponse onesiePlayerResponse) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, onesiePlayerResponse.onesie_proxy_status);
            protoAdapter.encodeWithTag(protoWriter, 2, onesiePlayerResponse.http_status);
            HttpHeader.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, onesiePlayerResponse.headers);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 4, onesiePlayerResponse.body);
            protoWriter.writeBytes(onesiePlayerResponse.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(OnesiePlayerResponse onesiePlayerResponse) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, onesiePlayerResponse.onesie_proxy_status) + protoAdapter.encodedSizeWithTag(2, onesiePlayerResponse.http_status) + HttpHeader.ADAPTER.asRepeated().encodedSizeWithTag(3, onesiePlayerResponse.headers) + ProtoAdapter.BYTES.encodedSizeWithTag(4, onesiePlayerResponse.body) + onesiePlayerResponse.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public OnesiePlayerResponse redact(OnesiePlayerResponse onesiePlayerResponse) {
            Builder newBuilder = onesiePlayerResponse.newBuilder();
            Internal.redactElements(newBuilder.headers, HttpHeader.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public OnesiePlayerResponse(Integer num, Integer num2, List<HttpHeader> list, ByteString byteString) {
        this(num, num2, list, byteString, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OnesiePlayerResponse)) {
            return false;
        }
        OnesiePlayerResponse onesiePlayerResponse = (OnesiePlayerResponse) obj;
        if (unknownFields().equals(onesiePlayerResponse.unknownFields()) && Internal.equals(this.onesie_proxy_status, onesiePlayerResponse.onesie_proxy_status) && Internal.equals(this.http_status, onesiePlayerResponse.http_status) && this.headers.equals(onesiePlayerResponse.headers) && Internal.equals(this.body, onesiePlayerResponse.body)) {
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
            Integer num = this.onesie_proxy_status;
            int i4 = 0;
            if (num != null) {
                i = num.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            Integer num2 = this.http_status;
            if (num2 != null) {
                i2 = num2.hashCode();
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
        if (this.onesie_proxy_status != null) {
            sb.append(", onesie_proxy_status=");
            sb.append(this.onesie_proxy_status);
        }
        if (this.http_status != null) {
            sb.append(", http_status=");
            sb.append(this.http_status);
        }
        if (!this.headers.isEmpty()) {
            sb.append(", headers=");
            sb.append(this.headers);
        }
        if (this.body != null) {
            sb.append(", body=");
            sb.append(this.body);
        }
        StringBuilder replace = sb.replace(0, 2, "OnesiePlayerResponse{");
        replace.append('}');
        return replace.toString();
    }

    public OnesiePlayerResponse(Integer num, Integer num2, List<HttpHeader> list, ByteString byteString, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.onesie_proxy_status = num;
        this.http_status = num2;
        this.headers = Internal.immutableCopyOf(Format.Fields.HEADERS, list);
        this.body = byteString;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.onesie_proxy_status = this.onesie_proxy_status;
        builder.http_status = this.http_status;
        builder.headers = Internal.copyOf(this.headers);
        builder.body = this.body;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
