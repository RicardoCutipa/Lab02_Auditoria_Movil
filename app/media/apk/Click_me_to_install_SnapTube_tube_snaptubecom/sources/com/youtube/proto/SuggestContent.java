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
public final class SuggestContent extends Message<SuggestContent, Builder> {
    public static final ProtoAdapter<SuggestContent> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ContentList#ADAPTER", tag = 57988071)
    public final ContentList contentList;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<SuggestContent, Builder> {
        public ContentList contentList;

        public Builder contentList(ContentList contentList) {
            this.contentList = contentList;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public SuggestContent build() {
            return new SuggestContent(this.contentList, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, SuggestContent.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public SuggestContent decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 57988071) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.contentList(ContentList.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, SuggestContent suggestContent) {
            ContentList contentList = suggestContent.contentList;
            if (contentList != null) {
                ContentList.ADAPTER.encodeWithTag(protoWriter, 57988071, contentList);
            }
            protoWriter.writeBytes(suggestContent.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(SuggestContent suggestContent) {
            int i;
            ContentList contentList = suggestContent.contentList;
            if (contentList != null) {
                i = ContentList.ADAPTER.encodedSizeWithTag(57988071, contentList);
            } else {
                i = 0;
            }
            return i + suggestContent.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public SuggestContent redact(SuggestContent suggestContent) {
            Builder newBuilder = suggestContent.newBuilder();
            ContentList contentList = newBuilder.contentList;
            if (contentList != null) {
                newBuilder.contentList = ContentList.ADAPTER.redact(contentList);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public SuggestContent(ContentList contentList) {
        this(contentList, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SuggestContent)) {
            return false;
        }
        SuggestContent suggestContent = (SuggestContent) obj;
        if (unknownFields().equals(suggestContent.unknownFields()) && Internal.equals(this.contentList, suggestContent.contentList)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ContentList contentList = this.contentList;
            if (contentList != null) {
                i = contentList.hashCode();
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
        if (this.contentList != null) {
            sb.append(", contentList=");
            sb.append(this.contentList);
        }
        StringBuilder replace = sb.replace(0, 2, "SuggestContent{");
        replace.append('}');
        return replace.toString();
    }

    public SuggestContent(ContentList contentList, ByteString byteString) {
        super(ADAPTER, byteString);
        this.contentList = contentList;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.contentList = this.contentList;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
