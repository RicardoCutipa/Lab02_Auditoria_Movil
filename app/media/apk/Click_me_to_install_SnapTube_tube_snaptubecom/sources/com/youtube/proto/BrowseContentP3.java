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
public final class BrowseContentP3 extends Message<BrowseContentP3, Builder> {
    public static final ProtoAdapter<BrowseContentP3> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.BrowseContentP2#ADAPTER", tag = 4)
    public final BrowseContentP2 p;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<BrowseContentP3, Builder> {
        public BrowseContentP2 p;

        public Builder p(BrowseContentP2 browseContentP2) {
            this.p = browseContentP2;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public BrowseContentP3 build() {
            return new BrowseContentP3(this.p, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, BrowseContentP3.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public BrowseContentP3 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 4) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.p(BrowseContentP2.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, BrowseContentP3 browseContentP3) {
            BrowseContentP2 browseContentP2 = browseContentP3.p;
            if (browseContentP2 != null) {
                BrowseContentP2.ADAPTER.encodeWithTag(protoWriter, 4, browseContentP2);
            }
            protoWriter.writeBytes(browseContentP3.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(BrowseContentP3 browseContentP3) {
            int i;
            BrowseContentP2 browseContentP2 = browseContentP3.p;
            if (browseContentP2 != null) {
                i = BrowseContentP2.ADAPTER.encodedSizeWithTag(4, browseContentP2);
            } else {
                i = 0;
            }
            return i + browseContentP3.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public BrowseContentP3 redact(BrowseContentP3 browseContentP3) {
            Builder newBuilder = browseContentP3.newBuilder();
            BrowseContentP2 browseContentP2 = newBuilder.p;
            if (browseContentP2 != null) {
                newBuilder.p = BrowseContentP2.ADAPTER.redact(browseContentP2);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public BrowseContentP3(BrowseContentP2 browseContentP2) {
        this(browseContentP2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BrowseContentP3)) {
            return false;
        }
        BrowseContentP3 browseContentP3 = (BrowseContentP3) obj;
        if (unknownFields().equals(browseContentP3.unknownFields()) && Internal.equals(this.p, browseContentP3.p)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            BrowseContentP2 browseContentP2 = this.p;
            if (browseContentP2 != null) {
                i = browseContentP2.hashCode();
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
        StringBuilder replace = sb.replace(0, 2, "BrowseContentP3{");
        replace.append('}');
        return replace.toString();
    }

    public BrowseContentP3(BrowseContentP2 browseContentP2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.p = browseContentP2;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.p = this.p;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
