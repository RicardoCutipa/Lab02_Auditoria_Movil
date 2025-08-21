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
public final class RunsText extends Message<RunsText, Builder> {
    public static final ProtoAdapter<RunsText> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> text;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<RunsText, Builder> {
        public List<String> text = Internal.newMutableList();

        public Builder text(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.text = list;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public RunsText build() {
            return new RunsText(this.text, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, RunsText.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public RunsText decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.text.add(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, RunsText runsText) {
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 1, runsText.text);
            protoWriter.writeBytes(runsText.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(RunsText runsText) {
            return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(1, runsText.text) + runsText.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public RunsText redact(RunsText runsText) {
            Builder newBuilder = runsText.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public RunsText(List<String> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RunsText)) {
            return false;
        }
        RunsText runsText = (RunsText) obj;
        if (unknownFields().equals(runsText.unknownFields()) && this.text.equals(runsText.text)) {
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
        StringBuilder replace = sb.replace(0, 2, "RunsText{");
        replace.append('}');
        return replace.toString();
    }

    public RunsText(List<String> list, ByteString byteString) {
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
