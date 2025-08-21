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
public final class OnesiePlayerRequest extends Message<OnesiePlayerRequest, Builder> {
    public static final ProtoAdapter<OnesiePlayerRequest> ADAPTER = new a();
    public static final String DEFAULT_BODY = "";
    public static final Boolean DEFAULT_PROXIED_BY_TRUSTED_BANDAID;
    public static final Boolean DEFAULT_SKIP_RESPONSE_ENCRYPTION;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String body;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.HttpHeader#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<HttpHeader> headers;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean proxied_by_trusted_bandaid;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean skip_response_encryption;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String url;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<OnesiePlayerRequest, Builder> {
        public String body;
        public List<HttpHeader> headers = Internal.newMutableList();
        public Boolean proxied_by_trusted_bandaid;
        public Boolean skip_response_encryption;
        public String url;

        public Builder body(String str) {
            this.body = str;
            return this;
        }

        public Builder headers(List<HttpHeader> list) {
            Internal.checkElementsNotNull(list);
            this.headers = list;
            return this;
        }

        public Builder proxied_by_trusted_bandaid(Boolean bool) {
            this.proxied_by_trusted_bandaid = bool;
            return this;
        }

        public Builder skip_response_encryption(Boolean bool) {
            this.skip_response_encryption = bool;
            return this;
        }

        public Builder url(String str) {
            this.url = str;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public OnesiePlayerRequest build() {
            return new OnesiePlayerRequest(this.url, this.headers, this.body, this.proxied_by_trusted_bandaid, this.skip_response_encryption, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, OnesiePlayerRequest.class, "type.googleapis.com/video_streaming.OnesiePlayerRequest", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public OnesiePlayerRequest decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                if (nextTag != 4) {
                                    if (nextTag != 6) {
                                        protoReader.readUnknownField(nextTag);
                                    } else {
                                        builder.skip_response_encryption(ProtoAdapter.BOOL.decode(protoReader));
                                    }
                                } else {
                                    builder.proxied_by_trusted_bandaid(ProtoAdapter.BOOL.decode(protoReader));
                                }
                            } else {
                                builder.body(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.headers.add(HttpHeader.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.url(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, OnesiePlayerRequest onesiePlayerRequest) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, onesiePlayerRequest.url);
            HttpHeader.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, onesiePlayerRequest.headers);
            protoAdapter.encodeWithTag(protoWriter, 3, onesiePlayerRequest.body);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            protoAdapter2.encodeWithTag(protoWriter, 4, onesiePlayerRequest.proxied_by_trusted_bandaid);
            protoAdapter2.encodeWithTag(protoWriter, 6, onesiePlayerRequest.skip_response_encryption);
            protoWriter.writeBytes(onesiePlayerRequest.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(OnesiePlayerRequest onesiePlayerRequest) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int encodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, onesiePlayerRequest.url) + HttpHeader.ADAPTER.asRepeated().encodedSizeWithTag(2, onesiePlayerRequest.headers) + protoAdapter.encodedSizeWithTag(3, onesiePlayerRequest.body);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            return encodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, onesiePlayerRequest.proxied_by_trusted_bandaid) + protoAdapter2.encodedSizeWithTag(6, onesiePlayerRequest.skip_response_encryption) + onesiePlayerRequest.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public OnesiePlayerRequest redact(OnesiePlayerRequest onesiePlayerRequest) {
            Builder newBuilder = onesiePlayerRequest.newBuilder();
            Internal.redactElements(newBuilder.headers, HttpHeader.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        DEFAULT_PROXIED_BY_TRUSTED_BANDAID = bool;
        DEFAULT_SKIP_RESPONSE_ENCRYPTION = bool;
    }

    public OnesiePlayerRequest(String str, List<HttpHeader> list, String str2, Boolean bool, Boolean bool2) {
        this(str, list, str2, bool, bool2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OnesiePlayerRequest)) {
            return false;
        }
        OnesiePlayerRequest onesiePlayerRequest = (OnesiePlayerRequest) obj;
        if (unknownFields().equals(onesiePlayerRequest.unknownFields()) && Internal.equals(this.url, onesiePlayerRequest.url) && this.headers.equals(onesiePlayerRequest.headers) && Internal.equals(this.body, onesiePlayerRequest.body) && Internal.equals(this.proxied_by_trusted_bandaid, onesiePlayerRequest.proxied_by_trusted_bandaid) && Internal.equals(this.skip_response_encryption, onesiePlayerRequest.skip_response_encryption)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = this.hashCode;
        if (i4 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.url;
            int i5 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int hashCode2 = (((hashCode + i) * 37) + this.headers.hashCode()) * 37;
            String str2 = this.body;
            if (str2 != null) {
                i2 = str2.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (hashCode2 + i2) * 37;
            Boolean bool = this.proxied_by_trusted_bandaid;
            if (bool != null) {
                i3 = bool.hashCode();
            } else {
                i3 = 0;
            }
            int i7 = (i6 + i3) * 37;
            Boolean bool2 = this.skip_response_encryption;
            if (bool2 != null) {
                i5 = bool2.hashCode();
            }
            int i8 = i7 + i5;
            this.hashCode = i8;
            return i8;
        }
        return i4;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.url != null) {
            sb.append(", url=");
            sb.append(Internal.sanitize(this.url));
        }
        if (!this.headers.isEmpty()) {
            sb.append(", headers=");
            sb.append(this.headers);
        }
        if (this.body != null) {
            sb.append(", body=");
            sb.append(Internal.sanitize(this.body));
        }
        if (this.proxied_by_trusted_bandaid != null) {
            sb.append(", proxied_by_trusted_bandaid=");
            sb.append(this.proxied_by_trusted_bandaid);
        }
        if (this.skip_response_encryption != null) {
            sb.append(", skip_response_encryption=");
            sb.append(this.skip_response_encryption);
        }
        StringBuilder replace = sb.replace(0, 2, "OnesiePlayerRequest{");
        replace.append('}');
        return replace.toString();
    }

    public OnesiePlayerRequest(String str, List<HttpHeader> list, String str2, Boolean bool, Boolean bool2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.url = str;
        this.headers = Internal.immutableCopyOf(Format.Fields.HEADERS, list);
        this.body = str2;
        this.proxied_by_trusted_bandaid = bool;
        this.skip_response_encryption = bool2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.url = this.url;
        builder.headers = Internal.copyOf(this.headers);
        builder.body = this.body;
        builder.proxied_by_trusted_bandaid = this.proxied_by_trusted_bandaid;
        builder.skip_response_encryption = this.skip_response_encryption;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
