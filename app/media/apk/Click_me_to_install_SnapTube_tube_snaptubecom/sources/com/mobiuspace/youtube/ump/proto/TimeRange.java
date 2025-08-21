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
public final class TimeRange extends Message<TimeRange, Builder> {
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long duration;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long start;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer timescale;
    public static final ProtoAdapter<TimeRange> ADAPTER = new a();
    public static final Long DEFAULT_START = 0L;
    public static final Long DEFAULT_DURATION = 0L;
    public static final Integer DEFAULT_TIMESCALE = 0;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<TimeRange, Builder> {
        public Long duration;
        public Long start;
        public Integer timescale;

        public Builder duration(Long l) {
            this.duration = l;
            return this;
        }

        public Builder start(Long l) {
            this.start = l;
            return this;
        }

        public Builder timescale(Integer num) {
            this.timescale = num;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public TimeRange build() {
            return new TimeRange(this.start, this.duration, this.timescale, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, TimeRange.class, "type.googleapis.com/video_streaming.TimeRange", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public TimeRange decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                protoReader.readUnknownField(nextTag);
                            } else {
                                builder.timescale(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.duration(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.start(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, TimeRange timeRange) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, timeRange.start);
            protoAdapter.encodeWithTag(protoWriter, 2, timeRange.duration);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, timeRange.timescale);
            protoWriter.writeBytes(timeRange.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(TimeRange timeRange) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, timeRange.start) + protoAdapter.encodedSizeWithTag(2, timeRange.duration) + ProtoAdapter.INT32.encodedSizeWithTag(3, timeRange.timescale) + timeRange.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public TimeRange redact(TimeRange timeRange) {
            Builder newBuilder = timeRange.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public TimeRange(Long l, Long l2, Integer num) {
        this(l, l2, num, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TimeRange)) {
            return false;
        }
        TimeRange timeRange = (TimeRange) obj;
        if (unknownFields().equals(timeRange.unknownFields()) && Internal.equals(this.start, timeRange.start) && Internal.equals(this.duration, timeRange.duration) && Internal.equals(this.timescale, timeRange.timescale)) {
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
            Long l = this.start;
            int i4 = 0;
            if (l != null) {
                i = l.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            Long l2 = this.duration;
            if (l2 != null) {
                i2 = l2.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            Integer num = this.timescale;
            if (num != null) {
                i4 = num.hashCode();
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
        if (this.start != null) {
            sb.append(", start=");
            sb.append(this.start);
        }
        if (this.duration != null) {
            sb.append(", duration=");
            sb.append(this.duration);
        }
        if (this.timescale != null) {
            sb.append(", timescale=");
            sb.append(this.timescale);
        }
        StringBuilder replace = sb.replace(0, 2, "TimeRange{");
        replace.append('}');
        return replace.toString();
    }

    public TimeRange(Long l, Long l2, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.start = l;
        this.duration = l2;
        this.timescale = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.start = this.start;
        builder.duration = this.duration;
        builder.timescale = this.timescale;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
