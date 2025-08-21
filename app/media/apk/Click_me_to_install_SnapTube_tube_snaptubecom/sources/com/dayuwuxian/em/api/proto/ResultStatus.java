package com.dayuwuxian.em.api.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;
/* loaded from: classes2.dex */
public final class ResultStatus extends Message<ResultStatus, Builder> {
    public static final ProtoAdapter<ResultStatus> ADAPTER = new a();
    public static final Integer DEFAULT_STATUSCODE = 0;
    public static final String DEFAULT_STATUSDESCRIPTION = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer statusCode;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String statusDescription;

    /* loaded from: classes2.dex */
    public static final class Builder extends Message.Builder<ResultStatus, Builder> {
        public Integer statusCode;
        public String statusDescription;

        public Builder statusCode(Integer num) {
            this.statusCode = num;
            return this;
        }

        public Builder statusDescription(String str) {
            this.statusDescription = str;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public ResultStatus build() {
            return new ResultStatus(this.statusCode, this.statusDescription, super.buildUnknownFields());
        }
    }

    /* loaded from: classes2.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ResultStatus.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ResultStatus decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.statusDescription(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.statusCode(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ResultStatus resultStatus) {
            Integer num = resultStatus.statusCode;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, num);
            }
            String str = resultStatus.statusDescription;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
            }
            protoWriter.writeBytes(resultStatus.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ResultStatus resultStatus) {
            int i;
            Integer num = resultStatus.statusCode;
            int i2 = 0;
            if (num != null) {
                i = ProtoAdapter.INT32.encodedSizeWithTag(1, num);
            } else {
                i = 0;
            }
            String str = resultStatus.statusDescription;
            if (str != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
            }
            return i + i2 + resultStatus.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ResultStatus redact(ResultStatus resultStatus) {
            Builder newBuilder = resultStatus.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ResultStatus(Integer num, String str) {
        this(num, str, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ResultStatus)) {
            return false;
        }
        ResultStatus resultStatus = (ResultStatus) obj;
        if (unknownFields().equals(resultStatus.unknownFields()) && Internal.equals(this.statusCode, resultStatus.statusCode) && Internal.equals(this.statusDescription, resultStatus.statusDescription)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Integer num = this.statusCode;
            int i3 = 0;
            if (num != null) {
                i = num.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            String str = this.statusDescription;
            if (str != null) {
                i3 = str.hashCode();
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
        if (this.statusCode != null) {
            sb.append(", statusCode=");
            sb.append(this.statusCode);
        }
        if (this.statusDescription != null) {
            sb.append(", statusDescription=");
            sb.append(this.statusDescription);
        }
        StringBuilder replace = sb.replace(0, 2, "ResultStatus{");
        replace.append('}');
        return replace.toString();
    }

    public ResultStatus(Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.statusCode = num;
        this.statusDescription = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.statusCode = this.statusCode;
        builder.statusDescription = this.statusDescription;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
