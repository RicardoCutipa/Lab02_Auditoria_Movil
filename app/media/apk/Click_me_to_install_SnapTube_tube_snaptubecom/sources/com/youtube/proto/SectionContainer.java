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
public final class SectionContainer extends Message<SectionContainer, Builder> {
    public static final ProtoAdapter<SectionContainer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.SelectionContent#ADAPTER", tag = 49399797)
    public final SelectionContent selectionContent;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<SectionContainer, Builder> {
        public SelectionContent selectionContent;

        public Builder selectionContent(SelectionContent selectionContent) {
            this.selectionContent = selectionContent;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public SectionContainer build() {
            return new SectionContainer(this.selectionContent, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, SectionContainer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public SectionContainer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 49399797) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.selectionContent(SelectionContent.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, SectionContainer sectionContainer) {
            SelectionContent selectionContent = sectionContainer.selectionContent;
            if (selectionContent != null) {
                SelectionContent.ADAPTER.encodeWithTag(protoWriter, 49399797, selectionContent);
            }
            protoWriter.writeBytes(sectionContainer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(SectionContainer sectionContainer) {
            int i;
            SelectionContent selectionContent = sectionContainer.selectionContent;
            if (selectionContent != null) {
                i = SelectionContent.ADAPTER.encodedSizeWithTag(49399797, selectionContent);
            } else {
                i = 0;
            }
            return i + sectionContainer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public SectionContainer redact(SectionContainer sectionContainer) {
            Builder newBuilder = sectionContainer.newBuilder();
            SelectionContent selectionContent = newBuilder.selectionContent;
            if (selectionContent != null) {
                newBuilder.selectionContent = SelectionContent.ADAPTER.redact(selectionContent);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public SectionContainer(SelectionContent selectionContent) {
        this(selectionContent, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SectionContainer)) {
            return false;
        }
        SectionContainer sectionContainer = (SectionContainer) obj;
        if (unknownFields().equals(sectionContainer.unknownFields()) && Internal.equals(this.selectionContent, sectionContainer.selectionContent)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            SelectionContent selectionContent = this.selectionContent;
            if (selectionContent != null) {
                i = selectionContent.hashCode();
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
        if (this.selectionContent != null) {
            sb.append(", selectionContent=");
            sb.append(this.selectionContent);
        }
        StringBuilder replace = sb.replace(0, 2, "SectionContainer{");
        replace.append('}');
        return replace.toString();
    }

    public SectionContainer(SelectionContent selectionContent, ByteString byteString) {
        super(ADAPTER, byteString);
        this.selectionContent = selectionContent;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.selectionContent = this.selectionContent;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
