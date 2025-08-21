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
public final class FilterArgument extends Message<FilterArgument, Builder> {
    public static final ProtoAdapter<FilterArgument> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> option;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<FilterArgument, Builder> {
        public List<String> option = Internal.newMutableList();

        public Builder option(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.option = list;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public FilterArgument build() {
            return new FilterArgument(this.option, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, FilterArgument.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public FilterArgument decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.option.add(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, FilterArgument filterArgument) {
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 1, filterArgument.option);
            protoWriter.writeBytes(filterArgument.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(FilterArgument filterArgument) {
            return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(1, filterArgument.option) + filterArgument.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public FilterArgument redact(FilterArgument filterArgument) {
            Builder newBuilder = filterArgument.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public FilterArgument(List<String> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FilterArgument)) {
            return false;
        }
        FilterArgument filterArgument = (FilterArgument) obj;
        if (unknownFields().equals(filterArgument.unknownFields()) && this.option.equals(filterArgument.option)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int hashCode = (unknownFields().hashCode() * 37) + this.option.hashCode();
            this.hashCode = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.option.isEmpty()) {
            sb.append(", option=");
            sb.append(this.option);
        }
        StringBuilder replace = sb.replace(0, 2, "FilterArgument{");
        replace.append('}');
        return replace.toString();
    }

    public FilterArgument(List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.option = Internal.immutableCopyOf("option", list);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.option = Internal.copyOf("option", this.option);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
