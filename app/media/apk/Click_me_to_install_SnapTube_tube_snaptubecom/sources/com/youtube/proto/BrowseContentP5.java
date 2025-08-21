package com.youtube.proto;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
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
public final class BrowseContentP5 extends Message<BrowseContentP5, Builder> {
    public static final ProtoAdapter<BrowseContentP5> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.BrowseContentP4#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<BrowseContentP4> p;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<BrowseContentP5, Builder> {
        public List<BrowseContentP4> p = Internal.newMutableList();

        public Builder p(List<BrowseContentP4> list) {
            Internal.checkElementsNotNull(list);
            this.p = list;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BrowseContentP5 build() {
            return new BrowseContentP5(this.p, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, BrowseContentP5.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public BrowseContentP5 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.p.add(BrowseContentP4.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, BrowseContentP5 browseContentP5) {
            BrowseContentP4.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, browseContentP5.p);
            protoWriter.writeBytes(browseContentP5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(BrowseContentP5 browseContentP5) {
            return BrowseContentP4.ADAPTER.asRepeated().encodedSizeWithTag(1, browseContentP5.p) + browseContentP5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public BrowseContentP5 redact(BrowseContentP5 browseContentP5) {
            Builder newBuilder = browseContentP5.newBuilder();
            Internal.redactElements(newBuilder.p, BrowseContentP4.ADAPTER);
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public BrowseContentP5(List<BrowseContentP4> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BrowseContentP5)) {
            return false;
        }
        BrowseContentP5 browseContentP5 = (BrowseContentP5) obj;
        if (unknownFields().equals(browseContentP5.unknownFields()) && this.p.equals(browseContentP5.p)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int hashCode = (unknownFields().hashCode() * 37) + this.p.hashCode();
            this.hashCode = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.p.isEmpty()) {
            sb.append(", p=");
            sb.append(this.p);
        }
        StringBuilder replace = sb.replace(0, 2, "BrowseContentP5{");
        replace.append('}');
        return replace.toString();
    }

    public BrowseContentP5(List<BrowseContentP4> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.p = Internal.immutableCopyOf(TtmlNode.TAG_P, list);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.p = Internal.copyOf(TtmlNode.TAG_P, this.p);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
