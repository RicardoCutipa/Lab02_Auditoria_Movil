package com.wandoujia.em.common.protomodel;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import okio.ByteString;
/* loaded from: classes4.dex */
public final class CardAnnotation extends Message<CardAnnotation, Builder> {
    public static final String DEFAULT_ACTION = "";
    public static final String DEFAULT_STRINGVALUE = "";
    private static final long serialVersionUID = 0;
    public final String action;
    public final Integer annotationId;
    public final Double doubleValue;
    public final CharSequence hypertextValue;
    public final Integer intValue;
    public final Long longValue;
    public final String stringValue;
    public static final ProtoAdapter<CardAnnotation> ADAPTER = new a();
    public static final Integer DEFAULT_ANNOTATIONID = 0;
    public static final Integer DEFAULT_INTVALUE = 0;
    public static final Long DEFAULT_LONGVALUE = 0L;
    public static final Double DEFAULT_DOUBLEVALUE = Double.valueOf(0.0d);

    /* loaded from: classes4.dex */
    public static final class Builder extends Message.Builder<CardAnnotation, Builder> {
        public String action;
        public Integer annotationId;
        public Double doubleValue;
        public CharSequence hypertextValue;
        public Integer intValue;
        public Long longValue;
        public String stringValue;

        public Builder action(String str) {
            this.action = str;
            return this;
        }

        public Builder annotationId(Integer num) {
            this.annotationId = num;
            return this;
        }

        public Builder doubleValue(Double d) {
            this.doubleValue = d;
            return this;
        }

        public Builder hypertextValue(CharSequence charSequence) {
            this.hypertextValue = charSequence;
            return this;
        }

        public Builder intValue(Integer num) {
            this.intValue = num;
            return this;
        }

        public Builder longValue(Long l) {
            this.longValue = l;
            return this;
        }

        public Builder stringValue(String str) {
            this.stringValue = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public CardAnnotation build() {
            Integer num = this.annotationId;
            if (num != null) {
                return new CardAnnotation(this.annotationId, this.stringValue, this.intValue, this.longValue, this.doubleValue, this.hypertextValue, this.action, super.buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "annotationId");
        }
    }

    /* loaded from: classes4.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, CardAnnotation.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public CardAnnotation decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 1:
                            builder.annotationId(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.stringValue(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.intValue(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.longValue(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.doubleValue(ProtoAdapter.DOUBLE.decode(protoReader));
                            break;
                        case 6:
                            builder.action(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, CardAnnotation cardAnnotation) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, cardAnnotation.annotationId);
            String str = cardAnnotation.stringValue;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
            }
            Integer num = cardAnnotation.intValue;
            if (num != null) {
                protoAdapter.encodeWithTag(protoWriter, 3, num);
            }
            Long l = cardAnnotation.longValue;
            if (l != null) {
                ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, l);
            }
            Double d = cardAnnotation.doubleValue;
            if (d != null) {
                ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 5, d);
            }
            String str2 = cardAnnotation.action;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, str2);
            }
            protoWriter.writeBytes(cardAnnotation.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(CardAnnotation cardAnnotation) {
            int i;
            int i2;
            int i3;
            int i4;
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int encodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, cardAnnotation.annotationId);
            String str = cardAnnotation.stringValue;
            int i5 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
            } else {
                i = 0;
            }
            int i6 = encodedSizeWithTag + i;
            Integer num = cardAnnotation.intValue;
            if (num != null) {
                i2 = protoAdapter.encodedSizeWithTag(3, num);
            } else {
                i2 = 0;
            }
            int i7 = i6 + i2;
            Long l = cardAnnotation.longValue;
            if (l != null) {
                i3 = ProtoAdapter.INT64.encodedSizeWithTag(4, l);
            } else {
                i3 = 0;
            }
            int i8 = i7 + i3;
            Double d = cardAnnotation.doubleValue;
            if (d != null) {
                i4 = ProtoAdapter.DOUBLE.encodedSizeWithTag(5, d);
            } else {
                i4 = 0;
            }
            int i9 = i8 + i4;
            String str2 = cardAnnotation.action;
            if (str2 != null) {
                i5 = ProtoAdapter.STRING.encodedSizeWithTag(6, str2);
            }
            return i9 + i5 + cardAnnotation.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public CardAnnotation redact(CardAnnotation cardAnnotation) {
            Builder newBuilder = cardAnnotation.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public CardAnnotation(Integer num, String str) {
        this(num, str, null, null, null, null);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CardAnnotation)) {
            return false;
        }
        CardAnnotation cardAnnotation = (CardAnnotation) obj;
        if (unknownFields().equals(cardAnnotation.unknownFields()) && this.annotationId.equals(cardAnnotation.annotationId) && Internal.equals(this.stringValue, cardAnnotation.stringValue) && Internal.equals(this.intValue, cardAnnotation.intValue) && Internal.equals(this.longValue, cardAnnotation.longValue) && Internal.equals(this.doubleValue, cardAnnotation.doubleValue) && Internal.equals(this.hypertextValue, cardAnnotation.hypertextValue) && Internal.equals(this.action, cardAnnotation.action)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.hashCode;
        if (i6 == 0) {
            int hashCode = ((unknownFields().hashCode() * 37) + this.annotationId.hashCode()) * 37;
            String str = this.stringValue;
            int i7 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i8 = (hashCode + i) * 37;
            Integer num = this.intValue;
            if (num != null) {
                i2 = num.hashCode();
            } else {
                i2 = 0;
            }
            int i9 = (i8 + i2) * 37;
            Long l = this.longValue;
            if (l != null) {
                i3 = l.hashCode();
            } else {
                i3 = 0;
            }
            int i10 = (i9 + i3) * 37;
            Double d = this.doubleValue;
            if (d != null) {
                i4 = d.hashCode();
            } else {
                i4 = 0;
            }
            int i11 = (i10 + i4) * 37;
            CharSequence charSequence = this.hypertextValue;
            if (charSequence != null) {
                i5 = charSequence.hashCode();
            } else {
                i5 = 0;
            }
            int i12 = (i11 + i5) * 37;
            String str2 = this.action;
            if (str2 != null) {
                i7 = str2.hashCode();
            }
            int i13 = i12 + i7;
            this.hashCode = i13;
            return i13;
        }
        return i6;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", annotationId=");
        sb.append(this.annotationId);
        if (this.stringValue != null) {
            sb.append(", stringValue=");
            sb.append(this.stringValue);
        }
        if (this.intValue != null) {
            sb.append(", intValue=");
            sb.append(this.intValue);
        }
        if (this.longValue != null) {
            sb.append(", longValue=");
            sb.append(this.longValue);
        }
        if (this.doubleValue != null) {
            sb.append(", doubleValue=");
            sb.append(this.doubleValue);
        }
        if (this.hypertextValue != null) {
            sb.append(", hypertextValue=");
            sb.append(this.hypertextValue);
        }
        if (this.action != null) {
            sb.append(", action=");
            sb.append(this.action);
        }
        StringBuilder replace = sb.replace(0, 2, "CardAnnotation{");
        replace.append('}');
        return replace.toString();
    }

    public CardAnnotation(Integer num, String str, Integer num2, Long l, Double d, String str2) {
        this(num, str, num2, l, d, null, str2, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.annotationId = this.annotationId;
        builder.stringValue = this.stringValue;
        builder.intValue = this.intValue;
        builder.longValue = this.longValue;
        builder.doubleValue = this.doubleValue;
        builder.hypertextValue = this.hypertextValue;
        builder.action = this.action;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public CardAnnotation(Integer num, String str, Integer num2, Long l, Double d, CharSequence charSequence, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.annotationId = num;
        this.stringValue = str;
        this.intValue = num2;
        this.longValue = l;
        this.doubleValue = d;
        this.hypertextValue = charSequence;
        this.action = str2;
    }
}
