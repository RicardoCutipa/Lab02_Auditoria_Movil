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
public final class ThumbnailRender extends Message<ThumbnailRender, Builder> {
    public static final ProtoAdapter<ThumbnailRender> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ThumbnailRender$Content#ADAPTER", tag = 232603920)
    public final Content content;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ThumbnailRender, Builder> {
        public Content content;

        public Builder content(Content content) {
            this.content = content;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ThumbnailRender build() {
            return new ThumbnailRender(this.content, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class Content extends Message<Content, Builder> {
        public static final ProtoAdapter<Content> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 1)
        public final Thumbnail thumbnail;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<Content, Builder> {
            public Thumbnail thumbnail;

            public Builder thumbnail(Thumbnail thumbnail) {
                this.thumbnail = thumbnail;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public Content build() {
                return new Content(this.thumbnail, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, Content.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public Content decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.thumbnail(Thumbnail.ADAPTER.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, Content content) {
                Thumbnail thumbnail = content.thumbnail;
                if (thumbnail != null) {
                    Thumbnail.ADAPTER.encodeWithTag(protoWriter, 1, thumbnail);
                }
                protoWriter.writeBytes(content.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(Content content) {
                int i;
                Thumbnail thumbnail = content.thumbnail;
                if (thumbnail != null) {
                    i = Thumbnail.ADAPTER.encodedSizeWithTag(1, thumbnail);
                } else {
                    i = 0;
                }
                return i + content.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public Content redact(Content content) {
                Builder newBuilder = content.newBuilder();
                Thumbnail thumbnail = newBuilder.thumbnail;
                if (thumbnail != null) {
                    newBuilder.thumbnail = Thumbnail.ADAPTER.redact(thumbnail);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public Content(Thumbnail thumbnail) {
            this(thumbnail, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Content)) {
                return false;
            }
            Content content = (Content) obj;
            if (unknownFields().equals(content.unknownFields()) && Internal.equals(this.thumbnail, content.thumbnail)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                Thumbnail thumbnail = this.thumbnail;
                if (thumbnail != null) {
                    i = thumbnail.hashCode();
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
            if (this.thumbnail != null) {
                sb.append(", thumbnail=");
                sb.append(this.thumbnail);
            }
            StringBuilder replace = sb.replace(0, 2, "Content{");
            replace.append('}');
            return replace.toString();
        }

        public Content(Thumbnail thumbnail, ByteString byteString) {
            super(ADAPTER, byteString);
            this.thumbnail = thumbnail;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.thumbnail = this.thumbnail;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ThumbnailRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ThumbnailRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 232603920) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.content(Content.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ThumbnailRender thumbnailRender) {
            Content content = thumbnailRender.content;
            if (content != null) {
                Content.ADAPTER.encodeWithTag(protoWriter, 232603920, content);
            }
            protoWriter.writeBytes(thumbnailRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ThumbnailRender thumbnailRender) {
            int i;
            Content content = thumbnailRender.content;
            if (content != null) {
                i = Content.ADAPTER.encodedSizeWithTag(232603920, content);
            } else {
                i = 0;
            }
            return i + thumbnailRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ThumbnailRender redact(ThumbnailRender thumbnailRender) {
            Builder newBuilder = thumbnailRender.newBuilder();
            Content content = newBuilder.content;
            if (content != null) {
                newBuilder.content = Content.ADAPTER.redact(content);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ThumbnailRender(Content content) {
        this(content, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ThumbnailRender)) {
            return false;
        }
        ThumbnailRender thumbnailRender = (ThumbnailRender) obj;
        if (unknownFields().equals(thumbnailRender.unknownFields()) && Internal.equals(this.content, thumbnailRender.content)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Content content = this.content;
            if (content != null) {
                i = content.hashCode();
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
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        StringBuilder replace = sb.replace(0, 2, "ThumbnailRender{");
        replace.append('}');
        return replace.toString();
    }

    public ThumbnailRender(Content content, ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = content;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.content = this.content;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
