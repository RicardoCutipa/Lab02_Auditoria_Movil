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
import org.mozilla.javascript.ES6Iterator;
/* loaded from: classes5.dex */
public final class SectionListRenderer extends Message<SectionListRenderer, Builder> {
    public static final ProtoAdapter<SectionListRenderer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ItemSectionRender#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ItemSectionRender> item;
    @WireField(adapter = "com.youtube.proto.ContinuationRender#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ContinuationRender> next;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<SectionListRenderer, Builder> {
        public List<ItemSectionRender> item = Internal.newMutableList();
        public List<ContinuationRender> next = Internal.newMutableList();

        public Builder item(List<ItemSectionRender> list) {
            Internal.checkElementsNotNull(list);
            this.item = list;
            return this;
        }

        public Builder next(List<ContinuationRender> list) {
            Internal.checkElementsNotNull(list);
            this.next = list;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public SectionListRenderer build() {
            return new SectionListRenderer(this.item, this.next, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, SectionListRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public SectionListRenderer decode(ProtoReader protoReader) {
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
                            builder.next.add(ContinuationRender.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.item.add(ItemSectionRender.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, SectionListRenderer sectionListRenderer) {
            ItemSectionRender.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, sectionListRenderer.item);
            ContinuationRender.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, sectionListRenderer.next);
            protoWriter.writeBytes(sectionListRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(SectionListRenderer sectionListRenderer) {
            return ItemSectionRender.ADAPTER.asRepeated().encodedSizeWithTag(1, sectionListRenderer.item) + ContinuationRender.ADAPTER.asRepeated().encodedSizeWithTag(2, sectionListRenderer.next) + sectionListRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public SectionListRenderer redact(SectionListRenderer sectionListRenderer) {
            Builder newBuilder = sectionListRenderer.newBuilder();
            Internal.redactElements(newBuilder.item, ItemSectionRender.ADAPTER);
            Internal.redactElements(newBuilder.next, ContinuationRender.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public SectionListRenderer(List<ItemSectionRender> list, List<ContinuationRender> list2) {
        this(list, list2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SectionListRenderer)) {
            return false;
        }
        SectionListRenderer sectionListRenderer = (SectionListRenderer) obj;
        if (unknownFields().equals(sectionListRenderer.unknownFields()) && this.item.equals(sectionListRenderer.item) && this.next.equals(sectionListRenderer.next)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int hashCode = (((unknownFields().hashCode() * 37) + this.item.hashCode()) * 37) + this.next.hashCode();
            this.hashCode = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.item.isEmpty()) {
            sb.append(", item=");
            sb.append(this.item);
        }
        if (!this.next.isEmpty()) {
            sb.append(", next=");
            sb.append(this.next);
        }
        StringBuilder replace = sb.replace(0, 2, "SectionListRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public SectionListRenderer(List<ItemSectionRender> list, List<ContinuationRender> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.item = Internal.immutableCopyOf("item", list);
        this.next = Internal.immutableCopyOf(ES6Iterator.NEXT_METHOD, list2);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.item = Internal.copyOf("item", this.item);
        builder.next = Internal.copyOf(ES6Iterator.NEXT_METHOD, this.next);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
