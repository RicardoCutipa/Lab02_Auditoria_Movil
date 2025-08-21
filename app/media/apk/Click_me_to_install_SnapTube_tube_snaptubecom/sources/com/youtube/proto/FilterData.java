package com.youtube.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class FilterData extends Message<FilterData, Builder> {
    public static final ProtoAdapter<FilterData> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.FilterItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<FilterItem> filter;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<FilterData, Builder> {
        public List<FilterItem> filter = Internal.newMutableList();

        public Builder filter(List<FilterItem> list) {
            Internal.checkElementsNotNull(list);
            this.filter = list;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public FilterData build() {
            return new FilterData(this.filter, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, FilterData.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public FilterData decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.filter.add(FilterItem.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, FilterData filterData) {
            FilterItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, filterData.filter);
            protoWriter.writeBytes(filterData.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(FilterData filterData) {
            return FilterItem.ADAPTER.asRepeated().encodedSizeWithTag(1, filterData.filter) + filterData.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public FilterData redact(FilterData filterData) {
            Builder newBuilder = filterData.newBuilder();
            Internal.redactElements(newBuilder.filter, FilterItem.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public FilterData(List<FilterItem> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FilterData)) {
            return false;
        }
        FilterData filterData = (FilterData) obj;
        if (unknownFields().equals(filterData.unknownFields()) && this.filter.equals(filterData.filter)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int hashCode = (unknownFields().hashCode() * 37) + this.filter.hashCode();
            this.hashCode = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.filter.isEmpty()) {
            sb.append(", filter=");
            sb.append(this.filter);
        }
        StringBuilder replace = sb.replace(0, 2, "FilterData{");
        replace.append('}');
        return replace.toString();
    }

    public FilterData(List<FilterItem> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.filter = Internal.immutableCopyOf("filter", list);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.filter = Internal.copyOf("filter", this.filter);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
