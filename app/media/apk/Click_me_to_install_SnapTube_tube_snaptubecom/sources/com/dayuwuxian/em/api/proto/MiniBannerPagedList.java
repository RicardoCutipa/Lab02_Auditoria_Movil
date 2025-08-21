package com.dayuwuxian.em.api.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
/* loaded from: classes2.dex */
public final class MiniBannerPagedList extends Message<MiniBannerPagedList, Builder> {
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.dayuwuxian.em.api.proto.MiniBanner#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MiniBanner> data;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer next_offset;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long total_items;
    public static final ProtoAdapter<MiniBannerPagedList> ADAPTER = new a();
    public static final Long DEFAULT_TOTAL_ITEMS = 0L;
    public static final Integer DEFAULT_NEXT_OFFSET = 0;

    /* loaded from: classes2.dex */
    public static final class Builder extends Message.Builder<MiniBannerPagedList, Builder> {
        public List<MiniBanner> data = Internal.newMutableList();
        public Integer next_offset;
        public Long total_items;

        public Builder data(List<MiniBanner> list) {
            Internal.checkElementsNotNull(list);
            this.data = list;
            return this;
        }

        public Builder next_offset(Integer num) {
            this.next_offset = num;
            return this;
        }

        public Builder total_items(Long l) {
            this.total_items = l;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public MiniBannerPagedList build() {
            return new MiniBannerPagedList(this.data, this.total_items, this.next_offset, super.buildUnknownFields());
        }
    }

    /* loaded from: classes2.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, MiniBannerPagedList.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public MiniBannerPagedList decode(ProtoReader protoReader) {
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
                                builder.next_offset(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.total_items(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.data.add(MiniBanner.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, MiniBannerPagedList miniBannerPagedList) {
            MiniBanner.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, miniBannerPagedList.data);
            Long l = miniBannerPagedList.total_items;
            if (l != null) {
                ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, l);
            }
            Integer num = miniBannerPagedList.next_offset;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, num);
            }
            protoWriter.writeBytes(miniBannerPagedList.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(MiniBannerPagedList miniBannerPagedList) {
            int i;
            int encodedSizeWithTag = MiniBanner.ADAPTER.asRepeated().encodedSizeWithTag(1, miniBannerPagedList.data);
            Long l = miniBannerPagedList.total_items;
            int i2 = 0;
            if (l != null) {
                i = ProtoAdapter.INT64.encodedSizeWithTag(2, l);
            } else {
                i = 0;
            }
            int i3 = encodedSizeWithTag + i;
            Integer num = miniBannerPagedList.next_offset;
            if (num != null) {
                i2 = ProtoAdapter.INT32.encodedSizeWithTag(3, num);
            }
            return i3 + i2 + miniBannerPagedList.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public MiniBannerPagedList redact(MiniBannerPagedList miniBannerPagedList) {
            Builder newBuilder = miniBannerPagedList.newBuilder();
            Internal.redactElements(newBuilder.data, MiniBanner.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public MiniBannerPagedList(List<MiniBanner> list, Long l, Integer num) {
        this(list, l, num, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MiniBannerPagedList)) {
            return false;
        }
        MiniBannerPagedList miniBannerPagedList = (MiniBannerPagedList) obj;
        if (unknownFields().equals(miniBannerPagedList.unknownFields()) && this.data.equals(miniBannerPagedList.data) && Internal.equals(this.total_items, miniBannerPagedList.total_items) && Internal.equals(this.next_offset, miniBannerPagedList.next_offset)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = ((unknownFields().hashCode() * 37) + this.data.hashCode()) * 37;
            Long l = this.total_items;
            int i3 = 0;
            if (l != null) {
                i = l.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            Integer num = this.next_offset;
            if (num != null) {
                i3 = num.hashCode();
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
        if (!this.data.isEmpty()) {
            sb.append(", data=");
            sb.append(this.data);
        }
        if (this.total_items != null) {
            sb.append(", total_items=");
            sb.append(this.total_items);
        }
        if (this.next_offset != null) {
            sb.append(", next_offset=");
            sb.append(this.next_offset);
        }
        StringBuilder replace = sb.replace(0, 2, "MiniBannerPagedList{");
        replace.append('}');
        return replace.toString();
    }

    public MiniBannerPagedList(List<MiniBanner> list, Long l, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.data = Internal.immutableCopyOf("data", list);
        this.total_items = l;
        this.next_offset = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.data = Internal.copyOf("data", this.data);
        builder.total_items = this.total_items;
        builder.next_offset = this.next_offset;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
