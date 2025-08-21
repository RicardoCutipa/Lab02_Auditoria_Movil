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
public final class SectionHeaderRenderer extends Message<SectionHeaderRenderer, Builder> {
    public static final ProtoAdapter<SectionHeaderRenderer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.SectionHeader#ADAPTER", tag = 120280839)
    public final SectionHeader header;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<SectionHeaderRenderer, Builder> {
        public SectionHeader header;

        public Builder header(SectionHeader sectionHeader) {
            this.header = sectionHeader;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public SectionHeaderRenderer build() {
            return new SectionHeaderRenderer(this.header, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, SectionHeaderRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public SectionHeaderRenderer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 120280839) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.header(SectionHeader.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, SectionHeaderRenderer sectionHeaderRenderer) {
            SectionHeader sectionHeader = sectionHeaderRenderer.header;
            if (sectionHeader != null) {
                SectionHeader.ADAPTER.encodeWithTag(protoWriter, 120280839, sectionHeader);
            }
            protoWriter.writeBytes(sectionHeaderRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(SectionHeaderRenderer sectionHeaderRenderer) {
            int i;
            SectionHeader sectionHeader = sectionHeaderRenderer.header;
            if (sectionHeader != null) {
                i = SectionHeader.ADAPTER.encodedSizeWithTag(120280839, sectionHeader);
            } else {
                i = 0;
            }
            return i + sectionHeaderRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public SectionHeaderRenderer redact(SectionHeaderRenderer sectionHeaderRenderer) {
            Builder newBuilder = sectionHeaderRenderer.newBuilder();
            SectionHeader sectionHeader = newBuilder.header;
            if (sectionHeader != null) {
                newBuilder.header = SectionHeader.ADAPTER.redact(sectionHeader);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public SectionHeaderRenderer(SectionHeader sectionHeader) {
        this(sectionHeader, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SectionHeaderRenderer)) {
            return false;
        }
        SectionHeaderRenderer sectionHeaderRenderer = (SectionHeaderRenderer) obj;
        if (unknownFields().equals(sectionHeaderRenderer.unknownFields()) && Internal.equals(this.header, sectionHeaderRenderer.header)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            SectionHeader sectionHeader = this.header;
            if (sectionHeader != null) {
                i = sectionHeader.hashCode();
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
        if (this.header != null) {
            sb.append(", header=");
            sb.append(this.header);
        }
        StringBuilder replace = sb.replace(0, 2, "SectionHeaderRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public SectionHeaderRenderer(SectionHeader sectionHeader, ByteString byteString) {
        super(ADAPTER, byteString);
        this.header = sectionHeader;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.header = this.header;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
