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
public final class FilterBoxMid extends Message<FilterBoxMid, Builder> {
    public static final ProtoAdapter<FilterBoxMid> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.FilterBoxSmall#ADAPTER", tag = 1)
    public final FilterBoxSmall smallBox;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<FilterBoxMid, Builder> {
        public FilterBoxSmall smallBox;

        public Builder smallBox(FilterBoxSmall filterBoxSmall) {
            this.smallBox = filterBoxSmall;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public FilterBoxMid build() {
            return new FilterBoxMid(this.smallBox, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, FilterBoxMid.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public FilterBoxMid decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.smallBox(FilterBoxSmall.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, FilterBoxMid filterBoxMid) {
            FilterBoxSmall filterBoxSmall = filterBoxMid.smallBox;
            if (filterBoxSmall != null) {
                FilterBoxSmall.ADAPTER.encodeWithTag(protoWriter, 1, filterBoxSmall);
            }
            protoWriter.writeBytes(filterBoxMid.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(FilterBoxMid filterBoxMid) {
            int i;
            FilterBoxSmall filterBoxSmall = filterBoxMid.smallBox;
            if (filterBoxSmall != null) {
                i = FilterBoxSmall.ADAPTER.encodedSizeWithTag(1, filterBoxSmall);
            } else {
                i = 0;
            }
            return i + filterBoxMid.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public FilterBoxMid redact(FilterBoxMid filterBoxMid) {
            Builder newBuilder = filterBoxMid.newBuilder();
            FilterBoxSmall filterBoxSmall = newBuilder.smallBox;
            if (filterBoxSmall != null) {
                newBuilder.smallBox = FilterBoxSmall.ADAPTER.redact(filterBoxSmall);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public FilterBoxMid(FilterBoxSmall filterBoxSmall) {
        this(filterBoxSmall, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FilterBoxMid)) {
            return false;
        }
        FilterBoxMid filterBoxMid = (FilterBoxMid) obj;
        if (unknownFields().equals(filterBoxMid.unknownFields()) && Internal.equals(this.smallBox, filterBoxMid.smallBox)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            FilterBoxSmall filterBoxSmall = this.smallBox;
            if (filterBoxSmall != null) {
                i = filterBoxSmall.hashCode();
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
        if (this.smallBox != null) {
            sb.append(", smallBox=");
            sb.append(this.smallBox);
        }
        StringBuilder replace = sb.replace(0, 2, "FilterBoxMid{");
        replace.append('}');
        return replace.toString();
    }

    public FilterBoxMid(FilterBoxSmall filterBoxSmall, ByteString byteString) {
        super(ADAPTER, byteString);
        this.smallBox = filterBoxSmall;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.smallBox = this.smallBox;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
