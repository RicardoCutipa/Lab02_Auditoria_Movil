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
public final class BrowseContentP4 extends Message<BrowseContentP4, Builder> {
    public static final ProtoAdapter<BrowseContentP4> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.BrowseContentP3#ADAPTER", tag = 58174010)
    public final BrowseContentP3 p;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<BrowseContentP4, Builder> {
        public BrowseContentP3 p;

        public Builder p(BrowseContentP3 browseContentP3) {
            this.p = browseContentP3;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BrowseContentP4 build() {
            return new BrowseContentP4(this.p, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, BrowseContentP4.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public BrowseContentP4 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 58174010) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.p(BrowseContentP3.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, BrowseContentP4 browseContentP4) {
            BrowseContentP3 browseContentP3 = browseContentP4.p;
            if (browseContentP3 != null) {
                BrowseContentP3.ADAPTER.encodeWithTag(protoWriter, 58174010, browseContentP3);
            }
            protoWriter.writeBytes(browseContentP4.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(BrowseContentP4 browseContentP4) {
            int i;
            BrowseContentP3 browseContentP3 = browseContentP4.p;
            if (browseContentP3 != null) {
                i = BrowseContentP3.ADAPTER.encodedSizeWithTag(58174010, browseContentP3);
            } else {
                i = 0;
            }
            return i + browseContentP4.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public BrowseContentP4 redact(BrowseContentP4 browseContentP4) {
            Builder newBuilder = browseContentP4.newBuilder();
            BrowseContentP3 browseContentP3 = newBuilder.p;
            if (browseContentP3 != null) {
                newBuilder.p = BrowseContentP3.ADAPTER.redact(browseContentP3);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public BrowseContentP4(BrowseContentP3 browseContentP3) {
        this(browseContentP3, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BrowseContentP4)) {
            return false;
        }
        BrowseContentP4 browseContentP4 = (BrowseContentP4) obj;
        if (unknownFields().equals(browseContentP4.unknownFields()) && Internal.equals(this.p, browseContentP4.p)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            BrowseContentP3 browseContentP3 = this.p;
            if (browseContentP3 != null) {
                i = browseContentP3.hashCode();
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
        if (this.p != null) {
            sb.append(", p=");
            sb.append(this.p);
        }
        StringBuilder replace = sb.replace(0, 2, "BrowseContentP4{");
        replace.append('}');
        return replace.toString();
    }

    public BrowseContentP4(BrowseContentP3 browseContentP3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.p = browseContentP3;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.p = this.p;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
