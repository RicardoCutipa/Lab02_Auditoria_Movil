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
public final class CurrentContent extends Message<CurrentContent, Builder> {
    public static final ProtoAdapter<CurrentContent> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.BrowseContentP5#ADAPTER", tag = 58173949)
    public final BrowseContentP5 contentP5;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<CurrentContent, Builder> {
        public BrowseContentP5 contentP5;

        public Builder contentP5(BrowseContentP5 browseContentP5) {
            this.contentP5 = browseContentP5;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public CurrentContent build() {
            return new CurrentContent(this.contentP5, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, CurrentContent.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public CurrentContent decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 58173949) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.contentP5(BrowseContentP5.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, CurrentContent currentContent) {
            BrowseContentP5 browseContentP5 = currentContent.contentP5;
            if (browseContentP5 != null) {
                BrowseContentP5.ADAPTER.encodeWithTag(protoWriter, 58173949, browseContentP5);
            }
            protoWriter.writeBytes(currentContent.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(CurrentContent currentContent) {
            int i;
            BrowseContentP5 browseContentP5 = currentContent.contentP5;
            if (browseContentP5 != null) {
                i = BrowseContentP5.ADAPTER.encodedSizeWithTag(58173949, browseContentP5);
            } else {
                i = 0;
            }
            return i + currentContent.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public CurrentContent redact(CurrentContent currentContent) {
            Builder newBuilder = currentContent.newBuilder();
            BrowseContentP5 browseContentP5 = newBuilder.contentP5;
            if (browseContentP5 != null) {
                newBuilder.contentP5 = BrowseContentP5.ADAPTER.redact(browseContentP5);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public CurrentContent(BrowseContentP5 browseContentP5) {
        this(browseContentP5, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CurrentContent)) {
            return false;
        }
        CurrentContent currentContent = (CurrentContent) obj;
        if (unknownFields().equals(currentContent.unknownFields()) && Internal.equals(this.contentP5, currentContent.contentP5)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            BrowseContentP5 browseContentP5 = this.contentP5;
            if (browseContentP5 != null) {
                i = browseContentP5.hashCode();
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
        if (this.contentP5 != null) {
            sb.append(", contentP5=");
            sb.append(this.contentP5);
        }
        StringBuilder replace = sb.replace(0, 2, "CurrentContent{");
        replace.append('}');
        return replace.toString();
    }

    public CurrentContent(BrowseContentP5 browseContentP5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.contentP5 = browseContentP5;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.contentP5 = this.contentP5;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
