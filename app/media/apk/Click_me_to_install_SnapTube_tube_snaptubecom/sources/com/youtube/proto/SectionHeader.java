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
public final class SectionHeader extends Message<SectionHeader, Builder> {
    public static final ProtoAdapter<SectionHeader> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.RunsRichText#ADAPTER", tag = 1)
    public final RunsRichText title;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<SectionHeader, Builder> {
        public RunsRichText title;

        public Builder title(RunsRichText runsRichText) {
            this.title = runsRichText;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public SectionHeader build() {
            return new SectionHeader(this.title, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, SectionHeader.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public SectionHeader decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.title(RunsRichText.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, SectionHeader sectionHeader) {
            RunsRichText runsRichText = sectionHeader.title;
            if (runsRichText != null) {
                RunsRichText.ADAPTER.encodeWithTag(protoWriter, 1, runsRichText);
            }
            protoWriter.writeBytes(sectionHeader.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(SectionHeader sectionHeader) {
            int i;
            RunsRichText runsRichText = sectionHeader.title;
            if (runsRichText != null) {
                i = RunsRichText.ADAPTER.encodedSizeWithTag(1, runsRichText);
            } else {
                i = 0;
            }
            return i + sectionHeader.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public SectionHeader redact(SectionHeader sectionHeader) {
            Builder newBuilder = sectionHeader.newBuilder();
            RunsRichText runsRichText = newBuilder.title;
            if (runsRichText != null) {
                newBuilder.title = RunsRichText.ADAPTER.redact(runsRichText);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public SectionHeader(RunsRichText runsRichText) {
        this(runsRichText, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SectionHeader)) {
            return false;
        }
        SectionHeader sectionHeader = (SectionHeader) obj;
        if (unknownFields().equals(sectionHeader.unknownFields()) && Internal.equals(this.title, sectionHeader.title)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            RunsRichText runsRichText = this.title;
            if (runsRichText != null) {
                i = runsRichText.hashCode();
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
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        StringBuilder replace = sb.replace(0, 2, "SectionHeader{");
        replace.append('}');
        return replace.toString();
    }

    public SectionHeader(RunsRichText runsRichText, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = runsRichText;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
