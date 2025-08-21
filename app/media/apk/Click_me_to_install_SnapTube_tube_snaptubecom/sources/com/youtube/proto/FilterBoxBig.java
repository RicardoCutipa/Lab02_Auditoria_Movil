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
public final class FilterBoxBig extends Message<FilterBoxBig, Builder> {
    public static final ProtoAdapter<FilterBoxBig> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.FilterBoxMid#ADAPTER", tag = 188186167)
    public final FilterBoxMid midBox;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<FilterBoxBig, Builder> {
        public FilterBoxMid midBox;

        public Builder midBox(FilterBoxMid filterBoxMid) {
            this.midBox = filterBoxMid;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public FilterBoxBig build() {
            return new FilterBoxBig(this.midBox, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, FilterBoxBig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public FilterBoxBig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 188186167) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.midBox(FilterBoxMid.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, FilterBoxBig filterBoxBig) {
            FilterBoxMid filterBoxMid = filterBoxBig.midBox;
            if (filterBoxMid != null) {
                FilterBoxMid.ADAPTER.encodeWithTag(protoWriter, 188186167, filterBoxMid);
            }
            protoWriter.writeBytes(filterBoxBig.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(FilterBoxBig filterBoxBig) {
            int i;
            FilterBoxMid filterBoxMid = filterBoxBig.midBox;
            if (filterBoxMid != null) {
                i = FilterBoxMid.ADAPTER.encodedSizeWithTag(188186167, filterBoxMid);
            } else {
                i = 0;
            }
            return i + filterBoxBig.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public FilterBoxBig redact(FilterBoxBig filterBoxBig) {
            Builder newBuilder = filterBoxBig.newBuilder();
            FilterBoxMid filterBoxMid = newBuilder.midBox;
            if (filterBoxMid != null) {
                newBuilder.midBox = FilterBoxMid.ADAPTER.redact(filterBoxMid);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public FilterBoxBig(FilterBoxMid filterBoxMid) {
        this(filterBoxMid, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FilterBoxBig)) {
            return false;
        }
        FilterBoxBig filterBoxBig = (FilterBoxBig) obj;
        if (unknownFields().equals(filterBoxBig.unknownFields()) && Internal.equals(this.midBox, filterBoxBig.midBox)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            FilterBoxMid filterBoxMid = this.midBox;
            if (filterBoxMid != null) {
                i = filterBoxMid.hashCode();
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
        if (this.midBox != null) {
            sb.append(", midBox=");
            sb.append(this.midBox);
        }
        StringBuilder replace = sb.replace(0, 2, "FilterBoxBig{");
        replace.append('}');
        return replace.toString();
    }

    public FilterBoxBig(FilterBoxMid filterBoxMid, ByteString byteString) {
        super(ADAPTER, byteString);
        this.midBox = filterBoxMid;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.midBox = this.midBox;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
