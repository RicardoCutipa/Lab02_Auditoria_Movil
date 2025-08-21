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
public final class Author extends Message<Author, Builder> {
    public static final ProtoAdapter<Author> ADAPTER = new a();
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.EndpointRender#ADAPTER", tag = 5)
    public final EndpointRender endpoint;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String name;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<Author, Builder> {
        public EndpointRender endpoint;
        public String name;

        public Builder endpoint(EndpointRender endpointRender) {
            this.endpoint = endpointRender;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public Author build() {
            return new Author(this.name, this.endpoint, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, Author.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public Author decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 5) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.endpoint(EndpointRender.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.name(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, Author author) {
            String str = author.name;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            EndpointRender endpointRender = author.endpoint;
            if (endpointRender != null) {
                EndpointRender.ADAPTER.encodeWithTag(protoWriter, 5, endpointRender);
            }
            protoWriter.writeBytes(author.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(Author author) {
            int i;
            String str = author.name;
            int i2 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            EndpointRender endpointRender = author.endpoint;
            if (endpointRender != null) {
                i2 = EndpointRender.ADAPTER.encodedSizeWithTag(5, endpointRender);
            }
            return i + i2 + author.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public Author redact(Author author) {
            Builder newBuilder = author.newBuilder();
            EndpointRender endpointRender = newBuilder.endpoint;
            if (endpointRender != null) {
                newBuilder.endpoint = EndpointRender.ADAPTER.redact(endpointRender);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public Author(String str, EndpointRender endpointRender) {
        this(str, endpointRender, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Author)) {
            return false;
        }
        Author author = (Author) obj;
        if (unknownFields().equals(author.unknownFields()) && Internal.equals(this.name, author.name) && Internal.equals(this.endpoint, author.endpoint)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.name;
            int i3 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            EndpointRender endpointRender = this.endpoint;
            if (endpointRender != null) {
                i3 = endpointRender.hashCode();
            }
            int i5 = i4 + i3;
            this.hashCode = i5;
            return i5;
        }
        return i2;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.endpoint != null) {
            sb.append(", endpoint=");
            sb.append(this.endpoint);
        }
        StringBuilder replace = sb.replace(0, 2, "Author{");
        replace.append('}');
        return replace.toString();
    }

    public Author(String str, EndpointRender endpointRender, ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.endpoint = endpointRender;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.name = this.name;
        builder.endpoint = this.endpoint;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
