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
public final class RunsRichText extends Message<RunsRichText, Builder> {
    public static final ProtoAdapter<RunsRichText> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.SimpleText#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<SimpleText> text;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<RunsRichText, Builder> {
        public List<SimpleText> text = Internal.newMutableList();

        public Builder text(List<SimpleText> list) {
            Internal.checkElementsNotNull(list);
            this.text = list;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public RunsRichText build() {
            return new RunsRichText(this.text, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, RunsRichText.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public RunsRichText decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.text.add(SimpleText.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, RunsRichText runsRichText) {
            SimpleText.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, runsRichText.text);
            protoWriter.writeBytes(runsRichText.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(RunsRichText runsRichText) {
            return SimpleText.ADAPTER.asRepeated().encodedSizeWithTag(1, runsRichText.text) + runsRichText.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public RunsRichText redact(RunsRichText runsRichText) {
            Builder newBuilder = runsRichText.newBuilder();
            Internal.redactElements(newBuilder.text, SimpleText.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public RunsRichText(List<SimpleText> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RunsRichText)) {
            return false;
        }
        RunsRichText runsRichText = (RunsRichText) obj;
        if (unknownFields().equals(runsRichText.unknownFields()) && this.text.equals(runsRichText.text)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int hashCode = (unknownFields().hashCode() * 37) + this.text.hashCode();
            this.hashCode = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.text.isEmpty()) {
            sb.append(", text=");
            sb.append(this.text);
        }
        StringBuilder replace = sb.replace(0, 2, "RunsRichText{");
        replace.append('}');
        return replace.toString();
    }

    public RunsRichText(List<SimpleText> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = Internal.immutableCopyOf("text", list);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = Internal.copyOf("text", this.text);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
