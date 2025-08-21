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
public final class ContentFilter extends Message<ContentFilter, Builder> {
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer duration;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer type;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer uploadTime;
    public static final ProtoAdapter<ContentFilter> ADAPTER = new a();
    public static final Integer DEFAULT_UPLOADTIME = 0;
    public static final Integer DEFAULT_TYPE = 0;
    public static final Integer DEFAULT_DURATION = 0;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ContentFilter, Builder> {
        public Integer duration;
        public Integer type;
        public Integer uploadTime;

        public Builder duration(Integer num) {
            this.duration = num;
            return this;
        }

        public Builder type(Integer num) {
            this.type = num;
            return this;
        }

        public Builder uploadTime(Integer num) {
            this.uploadTime = num;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ContentFilter build() {
            return new ContentFilter(this.uploadTime, this.type, this.duration, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ContentFilter.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ContentFilter decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.duration(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.uploadTime(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ContentFilter contentFilter) {
            Integer num = contentFilter.uploadTime;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, num);
            }
            Integer num2 = contentFilter.type;
            if (num2 != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, num2);
            }
            Integer num3 = contentFilter.duration;
            if (num3 != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, num3);
            }
            protoWriter.writeBytes(contentFilter.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ContentFilter contentFilter) {
            int i;
            int i2;
            Integer num = contentFilter.uploadTime;
            int i3 = 0;
            if (num != null) {
                i = ProtoAdapter.INT32.encodedSizeWithTag(1, num);
            } else {
                i = 0;
            }
            Integer num2 = contentFilter.type;
            if (num2 != null) {
                i2 = ProtoAdapter.INT32.encodedSizeWithTag(2, num2);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            Integer num3 = contentFilter.duration;
            if (num3 != null) {
                i3 = ProtoAdapter.INT32.encodedSizeWithTag(3, num3);
            }
            return i4 + i3 + contentFilter.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ContentFilter redact(ContentFilter contentFilter) {
            Builder newBuilder = contentFilter.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ContentFilter(Integer num, Integer num2, Integer num3) {
        this(num, num2, num3, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContentFilter)) {
            return false;
        }
        ContentFilter contentFilter = (ContentFilter) obj;
        if (unknownFields().equals(contentFilter.unknownFields()) && Internal.equals(this.uploadTime, contentFilter.uploadTime) && Internal.equals(this.type, contentFilter.type) && Internal.equals(this.duration, contentFilter.duration)) {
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
            Integer num = this.uploadTime;
            int i4 = 0;
            if (num != null) {
                i = num.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            Integer num2 = this.type;
            if (num2 != null) {
                i2 = num2.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            Integer num3 = this.duration;
            if (num3 != null) {
                i4 = num3.hashCode();
            }
            int i7 = i6 + i4;
            this.hashCode = i7;
            return i7;
        }
        return i3;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.uploadTime != null) {
            sb.append(", uploadTime=");
            sb.append(this.uploadTime);
        }
        if (this.type != null) {
            sb.append(", type=");
            sb.append(this.type);
        }
        if (this.duration != null) {
            sb.append(", duration=");
            sb.append(this.duration);
        }
        StringBuilder replace = sb.replace(0, 2, "ContentFilter{");
        replace.append('}');
        return replace.toString();
    }

    public ContentFilter(Integer num, Integer num2, Integer num3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.uploadTime = num;
        this.type = num2;
        this.duration = num3;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uploadTime = this.uploadTime;
        builder.type = this.type;
        builder.duration = this.duration;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
