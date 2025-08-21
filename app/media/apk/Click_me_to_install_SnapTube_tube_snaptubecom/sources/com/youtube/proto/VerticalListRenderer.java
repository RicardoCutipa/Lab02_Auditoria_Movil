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
public final class VerticalListRenderer extends Message<VerticalListRenderer, Builder> {
    public static final ProtoAdapter<VerticalListRenderer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ContentItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ContentItem> item;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<VerticalListRenderer, Builder> {
        public List<ContentItem> item = Internal.newMutableList();

        public Builder item(List<ContentItem> list) {
            Internal.checkElementsNotNull(list);
            this.item = list;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public VerticalListRenderer build() {
            return new VerticalListRenderer(this.item, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, VerticalListRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public VerticalListRenderer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.item.add(ContentItem.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, VerticalListRenderer verticalListRenderer) {
            ContentItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, verticalListRenderer.item);
            protoWriter.writeBytes(verticalListRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(VerticalListRenderer verticalListRenderer) {
            return ContentItem.ADAPTER.asRepeated().encodedSizeWithTag(1, verticalListRenderer.item) + verticalListRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public VerticalListRenderer redact(VerticalListRenderer verticalListRenderer) {
            Builder newBuilder = verticalListRenderer.newBuilder();
            Internal.redactElements(newBuilder.item, ContentItem.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public VerticalListRenderer(List<ContentItem> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VerticalListRenderer)) {
            return false;
        }
        VerticalListRenderer verticalListRenderer = (VerticalListRenderer) obj;
        if (unknownFields().equals(verticalListRenderer.unknownFields()) && this.item.equals(verticalListRenderer.item)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int hashCode = (unknownFields().hashCode() * 37) + this.item.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "VerticalListRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public VerticalListRenderer(List<ContentItem> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.item = Internal.immutableCopyOf("item", list);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.item = Internal.copyOf("item", this.item);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
