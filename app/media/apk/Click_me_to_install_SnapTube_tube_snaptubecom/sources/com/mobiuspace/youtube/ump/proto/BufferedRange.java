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
public final class BufferedRange extends Message<BufferedRange, Builder> {
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long duration_ms;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 5)
    public final Integer end_segment_index;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.YPa#ADAPTER", tag = 11)
    public final YPa field11;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.YPa#ADAPTER", tag = 12)
    public final YPa field12;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.Kob#ADAPTER", tag = 9)
    public final Kob field9;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.FormatId#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final FormatId format_id;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 4)
    public final Integer start_segment_index;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long start_time_ms;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.TimeRange#ADAPTER", tag = 6)
    public final TimeRange time_range;
    public static final ProtoAdapter<BufferedRange> ADAPTER = new a();
    public static final Long DEFAULT_START_TIME_MS = 0L;
    public static final Long DEFAULT_DURATION_MS = 0L;
    public static final Integer DEFAULT_START_SEGMENT_INDEX = 0;
    public static final Integer DEFAULT_END_SEGMENT_INDEX = 0;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<BufferedRange, Builder> {
        public Long duration_ms;
        public Integer end_segment_index;
        public YPa field11;
        public YPa field12;
        public Kob field9;
        public FormatId format_id;
        public Integer start_segment_index;
        public Long start_time_ms;
        public TimeRange time_range;

        public Builder duration_ms(Long l) {
            this.duration_ms = l;
            return this;
        }

        public Builder end_segment_index(Integer num) {
            this.end_segment_index = num;
            return this;
        }

        public Builder field11(YPa yPa) {
            this.field11 = yPa;
            return this;
        }

        public Builder field12(YPa yPa) {
            this.field12 = yPa;
            return this;
        }

        public Builder field9(Kob kob) {
            this.field9 = kob;
            return this;
        }

        public Builder format_id(FormatId formatId) {
            this.format_id = formatId;
            return this;
        }

        public Builder start_segment_index(Integer num) {
            this.start_segment_index = num;
            return this;
        }

        public Builder start_time_ms(Long l) {
            this.start_time_ms = l;
            return this;
        }

        public Builder time_range(TimeRange timeRange) {
            this.time_range = timeRange;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public BufferedRange build() {
            FormatId formatId = this.format_id;
            if (formatId == null || this.start_time_ms == null || this.duration_ms == null || this.start_segment_index == null || this.end_segment_index == null) {
                throw Internal.missingRequiredFields(formatId, "format_id", this.start_time_ms, "start_time_ms", this.duration_ms, "duration_ms", this.start_segment_index, "start_segment_index", this.end_segment_index, "end_segment_index");
            }
            return new BufferedRange(this.format_id, this.start_time_ms, this.duration_ms, this.start_segment_index, this.end_segment_index, this.time_range, this.field9, this.field11, this.field12, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, BufferedRange.class, "type.googleapis.com/video_streaming.BufferedRange", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public BufferedRange decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 1:
                            builder.format_id(FormatId.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.start_time_ms(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.duration_ms(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.start_segment_index(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.end_segment_index(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.time_range(TimeRange.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                        case 8:
                        case 10:
                        default:
                            protoReader.readUnknownField(nextTag);
                            break;
                        case 9:
                            builder.field9(Kob.ADAPTER.decode(protoReader));
                            break;
                        case 11:
                            builder.field11(YPa.ADAPTER.decode(protoReader));
                            break;
                        case 12:
                            builder.field12(YPa.ADAPTER.decode(protoReader));
                            break;
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, BufferedRange bufferedRange) {
            FormatId.ADAPTER.encodeWithTag(protoWriter, 1, bufferedRange.format_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, bufferedRange.start_time_ms);
            protoAdapter.encodeWithTag(protoWriter, 3, bufferedRange.duration_ms);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 4, bufferedRange.start_segment_index);
            protoAdapter2.encodeWithTag(protoWriter, 5, bufferedRange.end_segment_index);
            TimeRange.ADAPTER.encodeWithTag(protoWriter, 6, bufferedRange.time_range);
            Kob.ADAPTER.encodeWithTag(protoWriter, 9, bufferedRange.field9);
            ProtoAdapter<YPa> protoAdapter3 = YPa.ADAPTER;
            protoAdapter3.encodeWithTag(protoWriter, 11, bufferedRange.field11);
            protoAdapter3.encodeWithTag(protoWriter, 12, bufferedRange.field12);
            protoWriter.writeBytes(bufferedRange.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(BufferedRange bufferedRange) {
            int encodedSizeWithTag = FormatId.ADAPTER.encodedSizeWithTag(1, bufferedRange.format_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int encodedSizeWithTag2 = encodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, bufferedRange.start_time_ms) + protoAdapter.encodedSizeWithTag(3, bufferedRange.duration_ms);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int encodedSizeWithTag3 = encodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(4, bufferedRange.start_segment_index) + protoAdapter2.encodedSizeWithTag(5, bufferedRange.end_segment_index) + TimeRange.ADAPTER.encodedSizeWithTag(6, bufferedRange.time_range) + Kob.ADAPTER.encodedSizeWithTag(9, bufferedRange.field9);
            ProtoAdapter<YPa> protoAdapter3 = YPa.ADAPTER;
            return encodedSizeWithTag3 + protoAdapter3.encodedSizeWithTag(11, bufferedRange.field11) + protoAdapter3.encodedSizeWithTag(12, bufferedRange.field12) + bufferedRange.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public BufferedRange redact(BufferedRange bufferedRange) {
            Builder newBuilder = bufferedRange.newBuilder();
            newBuilder.format_id = FormatId.ADAPTER.redact(newBuilder.format_id);
            TimeRange timeRange = newBuilder.time_range;
            if (timeRange != null) {
                newBuilder.time_range = TimeRange.ADAPTER.redact(timeRange);
            }
            Kob kob = newBuilder.field9;
            if (kob != null) {
                newBuilder.field9 = Kob.ADAPTER.redact(kob);
            }
            YPa yPa = newBuilder.field11;
            if (yPa != null) {
                newBuilder.field11 = YPa.ADAPTER.redact(yPa);
            }
            YPa yPa2 = newBuilder.field12;
            if (yPa2 != null) {
                newBuilder.field12 = YPa.ADAPTER.redact(yPa2);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public BufferedRange(FormatId formatId, Long l, Long l2, Integer num, Integer num2, TimeRange timeRange, Kob kob, YPa yPa, YPa yPa2) {
        this(formatId, l, l2, num, num2, timeRange, kob, yPa, yPa2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BufferedRange)) {
            return false;
        }
        BufferedRange bufferedRange = (BufferedRange) obj;
        if (unknownFields().equals(bufferedRange.unknownFields()) && this.format_id.equals(bufferedRange.format_id) && this.start_time_ms.equals(bufferedRange.start_time_ms) && this.duration_ms.equals(bufferedRange.duration_ms) && this.start_segment_index.equals(bufferedRange.start_segment_index) && this.end_segment_index.equals(bufferedRange.end_segment_index) && Internal.equals(this.time_range, bufferedRange.time_range) && Internal.equals(this.field9, bufferedRange.field9) && Internal.equals(this.field11, bufferedRange.field11) && Internal.equals(this.field12, bufferedRange.field12)) {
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
            int hashCode = ((((((((((unknownFields().hashCode() * 37) + this.format_id.hashCode()) * 37) + this.start_time_ms.hashCode()) * 37) + this.duration_ms.hashCode()) * 37) + this.start_segment_index.hashCode()) * 37) + this.end_segment_index.hashCode()) * 37;
            TimeRange timeRange = this.time_range;
            int i5 = 0;
            if (timeRange != null) {
                i = timeRange.hashCode();
            } else {
                i = 0;
            }
            int i6 = (hashCode + i) * 37;
            Kob kob = this.field9;
            if (kob != null) {
                i2 = kob.hashCode();
            } else {
                i2 = 0;
            }
            int i7 = (i6 + i2) * 37;
            YPa yPa = this.field11;
            if (yPa != null) {
                i3 = yPa.hashCode();
            } else {
                i3 = 0;
            }
            int i8 = (i7 + i3) * 37;
            YPa yPa2 = this.field12;
            if (yPa2 != null) {
                i5 = yPa2.hashCode();
            }
            int i9 = i8 + i5;
            this.hashCode = i9;
            return i9;
        }
        return i4;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", format_id=");
        sb.append(this.format_id);
        sb.append(", start_time_ms=");
        sb.append(this.start_time_ms);
        sb.append(", duration_ms=");
        sb.append(this.duration_ms);
        sb.append(", start_segment_index=");
        sb.append(this.start_segment_index);
        sb.append(", end_segment_index=");
        sb.append(this.end_segment_index);
        if (this.time_range != null) {
            sb.append(", time_range=");
            sb.append(this.time_range);
        }
        if (this.field9 != null) {
            sb.append(", field9=");
            sb.append(this.field9);
        }
        if (this.field11 != null) {
            sb.append(", field11=");
            sb.append(this.field11);
        }
        if (this.field12 != null) {
            sb.append(", field12=");
            sb.append(this.field12);
        }
        StringBuilder replace = sb.replace(0, 2, "BufferedRange{");
        replace.append('}');
        return replace.toString();
    }

    public BufferedRange(FormatId formatId, Long l, Long l2, Integer num, Integer num2, TimeRange timeRange, Kob kob, YPa yPa, YPa yPa2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.format_id = formatId;
        this.start_time_ms = l;
        this.duration_ms = l2;
        this.start_segment_index = num;
        this.end_segment_index = num2;
        this.time_range = timeRange;
        this.field9 = kob;
        this.field11 = yPa;
        this.field12 = yPa2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.format_id = this.format_id;
        builder.start_time_ms = this.start_time_ms;
        builder.duration_ms = this.duration_ms;
        builder.start_segment_index = this.start_segment_index;
        builder.end_segment_index = this.end_segment_index;
        builder.time_range = this.time_range;
        builder.field9 = this.field9;
        builder.field11 = this.field11;
        builder.field12 = this.field12;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
