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
public final class SearchSuggestion extends Message<SearchSuggestion, Builder> {
    public static final ProtoAdapter<SearchSuggestion> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ContentItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ContentItem> item;
    @WireField(adapter = "com.youtube.proto.TextWrapper#ADAPTER", tag = 4)
    public final TextWrapper title;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<SearchSuggestion, Builder> {
        public List<ContentItem> item = Internal.newMutableList();
        public TextWrapper title;

        public Builder item(List<ContentItem> list) {
            Internal.checkElementsNotNull(list);
            this.item = list;
            return this;
        }

        public Builder title(TextWrapper textWrapper) {
            this.title = textWrapper;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public SearchSuggestion build() {
            return new SearchSuggestion(this.item, this.title, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, SearchSuggestion.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public SearchSuggestion decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 4) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.title(TextWrapper.ADAPTER.decode(protoReader));
                        }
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
        public void encode(ProtoWriter protoWriter, SearchSuggestion searchSuggestion) {
            ContentItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, searchSuggestion.item);
            TextWrapper textWrapper = searchSuggestion.title;
            if (textWrapper != null) {
                TextWrapper.ADAPTER.encodeWithTag(protoWriter, 4, textWrapper);
            }
            protoWriter.writeBytes(searchSuggestion.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(SearchSuggestion searchSuggestion) {
            int i;
            int encodedSizeWithTag = ContentItem.ADAPTER.asRepeated().encodedSizeWithTag(1, searchSuggestion.item);
            TextWrapper textWrapper = searchSuggestion.title;
            if (textWrapper != null) {
                i = TextWrapper.ADAPTER.encodedSizeWithTag(4, textWrapper);
            } else {
                i = 0;
            }
            return encodedSizeWithTag + i + searchSuggestion.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public SearchSuggestion redact(SearchSuggestion searchSuggestion) {
            Builder newBuilder = searchSuggestion.newBuilder();
            Internal.redactElements(newBuilder.item, ContentItem.ADAPTER);
            TextWrapper textWrapper = newBuilder.title;
            if (textWrapper != null) {
                newBuilder.title = TextWrapper.ADAPTER.redact(textWrapper);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public SearchSuggestion(List<ContentItem> list, TextWrapper textWrapper) {
        this(list, textWrapper, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SearchSuggestion)) {
            return false;
        }
        SearchSuggestion searchSuggestion = (SearchSuggestion) obj;
        if (unknownFields().equals(searchSuggestion.unknownFields()) && this.item.equals(searchSuggestion.item) && Internal.equals(this.title, searchSuggestion.title)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = ((unknownFields().hashCode() * 37) + this.item.hashCode()) * 37;
            TextWrapper textWrapper = this.title;
            if (textWrapper != null) {
                i = textWrapper.hashCode();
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
        if (!this.item.isEmpty()) {
            sb.append(", item=");
            sb.append(this.item);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        StringBuilder replace = sb.replace(0, 2, "SearchSuggestion{");
        replace.append('}');
        return replace.toString();
    }

    public SearchSuggestion(List<ContentItem> list, TextWrapper textWrapper, ByteString byteString) {
        super(ADAPTER, byteString);
        this.item = Internal.immutableCopyOf("item", list);
        this.title = textWrapper;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.item = Internal.copyOf("item", this.item);
        builder.title = this.title;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
