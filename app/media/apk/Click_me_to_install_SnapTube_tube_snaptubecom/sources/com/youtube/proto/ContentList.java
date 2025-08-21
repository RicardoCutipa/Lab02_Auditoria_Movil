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
public final class ContentList extends Message<ContentList, Builder> {
    public static final ProtoAdapter<ContentList> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ContentItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ContentItem> contentItems;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ContentList, Builder> {
        public List<ContentItem> contentItems = Internal.newMutableList();

        public Builder contentItems(List<ContentItem> list) {
            Internal.checkElementsNotNull(list);
            this.contentItems = list;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ContentList build() {
            return new ContentList(this.contentItems, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ContentList.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ContentList decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.contentItems.add(ContentItem.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ContentList contentList) {
            ContentItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, contentList.contentItems);
            protoWriter.writeBytes(contentList.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ContentList contentList) {
            return ContentItem.ADAPTER.asRepeated().encodedSizeWithTag(1, contentList.contentItems) + contentList.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ContentList redact(ContentList contentList) {
            Builder newBuilder = contentList.newBuilder();
            Internal.redactElements(newBuilder.contentItems, ContentItem.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ContentList(List<ContentItem> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContentList)) {
            return false;
        }
        ContentList contentList = (ContentList) obj;
        if (unknownFields().equals(contentList.unknownFields()) && this.contentItems.equals(contentList.contentItems)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int hashCode = (unknownFields().hashCode() * 37) + this.contentItems.hashCode();
            this.hashCode = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.contentItems.isEmpty()) {
            sb.append(", contentItems=");
            sb.append(this.contentItems);
        }
        StringBuilder replace = sb.replace(0, 2, "ContentList{");
        replace.append('}');
        return replace.toString();
    }

    public ContentList(List<ContentItem> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.contentItems = Internal.immutableCopyOf("contentItems", list);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.contentItems = Internal.copyOf("contentItems", this.contentItems);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
