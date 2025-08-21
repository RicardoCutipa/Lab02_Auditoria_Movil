package com.dayuwuxian.em.api.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
/* loaded from: classes2.dex */
public final class PresetWordPagedList extends Message<PresetWordPagedList, Builder> {
    public static final ProtoAdapter<PresetWordPagedList> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.dayuwuxian.em.api.proto.PresetWord#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<PresetWord> data;

    /* loaded from: classes2.dex */
    public static final class Builder extends Message.Builder<PresetWordPagedList, Builder> {
        public List<PresetWord> data = Internal.newMutableList();

        public Builder data(List<PresetWord> list) {
            Internal.checkElementsNotNull(list);
            this.data = list;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public PresetWordPagedList build() {
            return new PresetWordPagedList(this.data, super.buildUnknownFields());
        }
    }

    /* loaded from: classes2.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, PresetWordPagedList.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public PresetWordPagedList decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.data.add(PresetWord.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, PresetWordPagedList presetWordPagedList) {
            PresetWord.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, presetWordPagedList.data);
            protoWriter.writeBytes(presetWordPagedList.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(PresetWordPagedList presetWordPagedList) {
            return PresetWord.ADAPTER.asRepeated().encodedSizeWithTag(1, presetWordPagedList.data) + presetWordPagedList.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public PresetWordPagedList redact(PresetWordPagedList presetWordPagedList) {
            Builder newBuilder = presetWordPagedList.newBuilder();
            Internal.redactElements(newBuilder.data, PresetWord.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public PresetWordPagedList(List<PresetWord> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PresetWordPagedList)) {
            return false;
        }
        PresetWordPagedList presetWordPagedList = (PresetWordPagedList) obj;
        if (unknownFields().equals(presetWordPagedList.unknownFields()) && this.data.equals(presetWordPagedList.data)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int hashCode = (unknownFields().hashCode() * 37) + this.data.hashCode();
            this.hashCode = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.data.isEmpty()) {
            sb.append(", data=");
            sb.append(this.data);
        }
        StringBuilder replace = sb.replace(0, 2, "PresetWordPagedList{");
        replace.append('}');
        return replace.toString();
    }

    public PresetWordPagedList(List<PresetWord> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.data = Internal.immutableCopyOf("data", list);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.data = Internal.copyOf("data", this.data);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
