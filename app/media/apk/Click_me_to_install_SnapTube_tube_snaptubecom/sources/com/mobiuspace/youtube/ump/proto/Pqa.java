package com.mobiuspace.youtube.ump.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
/* loaded from: classes3.dex */
public final class Pqa extends Message<Pqa, Builder> {
    public static final ProtoAdapter<Pqa> ADAPTER = new a();
    public static final String DEFAULT_CLIP_ID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String clip_id;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.FormatId#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<FormatId> format_ids;
    @WireField(adapter = "com.mobiuspace.youtube.ump.proto.Zpa#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Zpa> ud;

    /* loaded from: classes3.dex */
    public static final class Builder extends Message.Builder<Pqa, Builder> {
        public String clip_id;
        public List<FormatId> format_ids = Internal.newMutableList();
        public List<Zpa> ud = Internal.newMutableList();

        public Builder clip_id(String str) {
            this.clip_id = str;
            return this;
        }

        public Builder format_ids(List<FormatId> list) {
            Internal.checkElementsNotNull(list);
            this.format_ids = list;
            return this;
        }

        public Builder ud(List<Zpa> list) {
            Internal.checkElementsNotNull(list);
            this.ud = list;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.Message.Builder
        public Pqa build() {
            return new Pqa(this.format_ids, this.ud, this.clip_id, super.buildUnknownFields());
        }
    }

    /* loaded from: classes3.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, Pqa.class, "type.googleapis.com/video_streaming.Pqa", Syntax.PROTO_2, (Object) null);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public Pqa decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                protoReader.readUnknownField(nextTag);
                            } else {
                                builder.clip_id(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.ud.add(Zpa.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.format_ids.add(FormatId.ADAPTER.decode(protoReader));
                    }
                } else {
                    builder.addUnknownFields(protoReader.endMessageAndGetUnknownFields(beginMessage));
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, Pqa pqa) {
            FormatId.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, pqa.format_ids);
            Zpa.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, pqa.ud);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, pqa.clip_id);
            protoWriter.writeBytes(pqa.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(Pqa pqa) {
            return FormatId.ADAPTER.asRepeated().encodedSizeWithTag(1, pqa.format_ids) + Zpa.ADAPTER.asRepeated().encodedSizeWithTag(2, pqa.ud) + ProtoAdapter.STRING.encodedSizeWithTag(3, pqa.clip_id) + pqa.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public Pqa redact(Pqa pqa) {
            Builder newBuilder = pqa.newBuilder();
            Internal.redactElements(newBuilder.format_ids, FormatId.ADAPTER);
            Internal.redactElements(newBuilder.ud, Zpa.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public Pqa(List<FormatId> list, List<Zpa> list2, String str) {
        this(list, list2, str, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Pqa)) {
            return false;
        }
        Pqa pqa = (Pqa) obj;
        if (unknownFields().equals(pqa.unknownFields()) && this.format_ids.equals(pqa.format_ids) && this.ud.equals(pqa.ud) && Internal.equals(this.clip_id, pqa.clip_id)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = ((((unknownFields().hashCode() * 37) + this.format_ids.hashCode()) * 37) + this.ud.hashCode()) * 37;
            String str = this.clip_id;
            if (str != null) {
                i = str.hashCode();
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
        if (!this.format_ids.isEmpty()) {
            sb.append(", format_ids=");
            sb.append(this.format_ids);
        }
        if (!this.ud.isEmpty()) {
            sb.append(", ud=");
            sb.append(this.ud);
        }
        if (this.clip_id != null) {
            sb.append(", clip_id=");
            sb.append(Internal.sanitize(this.clip_id));
        }
        StringBuilder replace = sb.replace(0, 2, "Pqa{");
        replace.append('}');
        return replace.toString();
    }

    public Pqa(List<FormatId> list, List<Zpa> list2, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.format_ids = Internal.immutableCopyOf("format_ids", list);
        this.ud = Internal.immutableCopyOf("ud", list2);
        this.clip_id = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.format_ids = Internal.copyOf(this.format_ids);
        builder.ud = Internal.copyOf(this.ud);
        builder.clip_id = this.clip_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
