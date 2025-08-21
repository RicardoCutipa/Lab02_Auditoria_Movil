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
public final class FilterBoxSmall extends Message<FilterBoxSmall, Builder> {
    public static final ProtoAdapter<FilterBoxSmall> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.FilterData#ADAPTER", tag = 187333422)
    public final FilterData filterData;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<FilterBoxSmall, Builder> {
        public FilterData filterData;

        public Builder filterData(FilterData filterData) {
            this.filterData = filterData;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public FilterBoxSmall build() {
            return new FilterBoxSmall(this.filterData, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, FilterBoxSmall.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public FilterBoxSmall decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 187333422) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.filterData(FilterData.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, FilterBoxSmall filterBoxSmall) {
            FilterData filterData = filterBoxSmall.filterData;
            if (filterData != null) {
                FilterData.ADAPTER.encodeWithTag(protoWriter, 187333422, filterData);
            }
            protoWriter.writeBytes(filterBoxSmall.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(FilterBoxSmall filterBoxSmall) {
            int i;
            FilterData filterData = filterBoxSmall.filterData;
            if (filterData != null) {
                i = FilterData.ADAPTER.encodedSizeWithTag(187333422, filterData);
            } else {
                i = 0;
            }
            return i + filterBoxSmall.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public FilterBoxSmall redact(FilterBoxSmall filterBoxSmall) {
            Builder newBuilder = filterBoxSmall.newBuilder();
            FilterData filterData = newBuilder.filterData;
            if (filterData != null) {
                newBuilder.filterData = FilterData.ADAPTER.redact(filterData);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public FilterBoxSmall(FilterData filterData) {
        this(filterData, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FilterBoxSmall)) {
            return false;
        }
        FilterBoxSmall filterBoxSmall = (FilterBoxSmall) obj;
        if (unknownFields().equals(filterBoxSmall.unknownFields()) && Internal.equals(this.filterData, filterBoxSmall.filterData)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            FilterData filterData = this.filterData;
            if (filterData != null) {
                i = filterData.hashCode();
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
        if (this.filterData != null) {
            sb.append(", filterData=");
            sb.append(this.filterData);
        }
        StringBuilder replace = sb.replace(0, 2, "FilterBoxSmall{");
        replace.append('}');
        return replace.toString();
    }

    public FilterBoxSmall(FilterData filterData, ByteString byteString) {
        super(ADAPTER, byteString);
        this.filterData = filterData;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.filterData = this.filterData;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
