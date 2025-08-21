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
public final class AuthorRender extends Message<AuthorRender, Builder> {
    public static final ProtoAdapter<AuthorRender> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.Author#ADAPTER", tag = 1)
    public final Author item;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<AuthorRender, Builder> {
        public Author item;

        public Builder item(Author author) {
            this.item = author;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public AuthorRender build() {
            return new AuthorRender(this.item, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, AuthorRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public AuthorRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.item(Author.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, AuthorRender authorRender) {
            Author author = authorRender.item;
            if (author != null) {
                Author.ADAPTER.encodeWithTag(protoWriter, 1, author);
            }
            protoWriter.writeBytes(authorRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(AuthorRender authorRender) {
            int i;
            Author author = authorRender.item;
            if (author != null) {
                i = Author.ADAPTER.encodedSizeWithTag(1, author);
            } else {
                i = 0;
            }
            return i + authorRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public AuthorRender redact(AuthorRender authorRender) {
            Builder newBuilder = authorRender.newBuilder();
            Author author = newBuilder.item;
            if (author != null) {
                newBuilder.item = Author.ADAPTER.redact(author);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public AuthorRender(Author author) {
        this(author, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AuthorRender)) {
            return false;
        }
        AuthorRender authorRender = (AuthorRender) obj;
        if (unknownFields().equals(authorRender.unknownFields()) && Internal.equals(this.item, authorRender.item)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Author author = this.item;
            if (author != null) {
                i = author.hashCode();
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
        if (this.item != null) {
            sb.append(", item=");
            sb.append(this.item);
        }
        StringBuilder replace = sb.replace(0, 2, "AuthorRender{");
        replace.append('}');
        return replace.toString();
    }

    public AuthorRender(Author author, ByteString byteString) {
        super(ADAPTER, byteString);
        this.item = author;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.item = this.item;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
