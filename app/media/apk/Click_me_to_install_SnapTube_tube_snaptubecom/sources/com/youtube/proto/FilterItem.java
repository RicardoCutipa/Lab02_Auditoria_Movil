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
public final class FilterItem extends Message<FilterItem, Builder> {
    public static final ProtoAdapter<FilterItem> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.FilterOption#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<FilterOption> filterOption;
    @WireField(adapter = "com.youtube.proto.TextBox#ADAPTER", tag = 3)
    public final TextBox title;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<FilterItem, Builder> {
        public List<FilterOption> filterOption = Internal.newMutableList();
        public TextBox title;

        public Builder filterOption(List<FilterOption> list) {
            Internal.checkElementsNotNull(list);
            this.filterOption = list;
            return this;
        }

        public Builder title(TextBox textBox) {
            this.title = textBox;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public FilterItem build() {
            return new FilterItem(this.filterOption, this.title, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, FilterItem.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public FilterItem decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 3) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.title(TextBox.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.filterOption.add(FilterOption.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, FilterItem filterItem) {
            FilterOption.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, filterItem.filterOption);
            TextBox textBox = filterItem.title;
            if (textBox != null) {
                TextBox.ADAPTER.encodeWithTag(protoWriter, 3, textBox);
            }
            protoWriter.writeBytes(filterItem.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(FilterItem filterItem) {
            int i;
            int encodedSizeWithTag = FilterOption.ADAPTER.asRepeated().encodedSizeWithTag(1, filterItem.filterOption);
            TextBox textBox = filterItem.title;
            if (textBox != null) {
                i = TextBox.ADAPTER.encodedSizeWithTag(3, textBox);
            } else {
                i = 0;
            }
            return encodedSizeWithTag + i + filterItem.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public FilterItem redact(FilterItem filterItem) {
            Builder newBuilder = filterItem.newBuilder();
            Internal.redactElements(newBuilder.filterOption, FilterOption.ADAPTER);
            TextBox textBox = newBuilder.title;
            if (textBox != null) {
                newBuilder.title = TextBox.ADAPTER.redact(textBox);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public FilterItem(List<FilterOption> list, TextBox textBox) {
        this(list, textBox, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FilterItem)) {
            return false;
        }
        FilterItem filterItem = (FilterItem) obj;
        if (unknownFields().equals(filterItem.unknownFields()) && this.filterOption.equals(filterItem.filterOption) && Internal.equals(this.title, filterItem.title)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = ((unknownFields().hashCode() * 37) + this.filterOption.hashCode()) * 37;
            TextBox textBox = this.title;
            if (textBox != null) {
                i = textBox.hashCode();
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
        if (!this.filterOption.isEmpty()) {
            sb.append(", filterOption=");
            sb.append(this.filterOption);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        StringBuilder replace = sb.replace(0, 2, "FilterItem{");
        replace.append('}');
        return replace.toString();
    }

    public FilterItem(List<FilterOption> list, TextBox textBox, ByteString byteString) {
        super(ADAPTER, byteString);
        this.filterOption = Internal.immutableCopyOf("filterOption", list);
        this.title = textBox;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.filterOption = Internal.copyOf("filterOption", this.filterOption);
        builder.title = this.title;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
