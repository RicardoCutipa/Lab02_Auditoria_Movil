package com.youtube.proto;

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
public final class ShelfRender extends Message<ShelfRender, Builder> {
    public static final ProtoAdapter<ShelfRender> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ShelfRender$Content#ADAPTER", tag = 5)
    public final Content content;
    @WireField(adapter = "com.youtube.proto.EndpointRender#ADAPTER", tag = 3)
    public final EndpointRender endpoint;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 1)
    public final TextContainer title;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ShelfRender, Builder> {
        public Content content;
        public EndpointRender endpoint;
        public TextContainer title;

        public Builder content(Content content) {
            this.content = content;
            return this;
        }

        public Builder endpoint(EndpointRender endpointRender) {
            this.endpoint = endpointRender;
            return this;
        }

        public Builder title(TextContainer textContainer) {
            this.title = textContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ShelfRender build() {
            return new ShelfRender(this.title, this.endpoint, this.content, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class Content extends Message<Content, Builder> {
        public static final ProtoAdapter<Content> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.ShelfRender$Content$ListRender#ADAPTER", tag = 51431404)
        public final ListRender list;
        @WireField(adapter = "com.youtube.proto.VideoListRender#ADAPTER", tag = 57988071)
        public final VideoListRender videoList;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<Content, Builder> {
            public ListRender list;
            public VideoListRender videoList;

            public Builder list(ListRender listRender) {
                this.list = listRender;
                return this;
            }

            public Builder videoList(VideoListRender videoListRender) {
                this.videoList = videoListRender;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public Content build() {
                return new Content(this.list, this.videoList, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class ListRender extends Message<ListRender, Builder> {
            public static final ProtoAdapter<ListRender> ADAPTER = new a();
            private static final long serialVersionUID = 0;
            @WireField(adapter = "com.youtube.proto.ItemRender#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
            public final List<ItemRender> item;

            /* loaded from: classes5.dex */
            public static final class Builder extends Message.Builder<ListRender, Builder> {
                public List<ItemRender> item = Internal.newMutableList();

                public Builder item(List<ItemRender> list) {
                    Internal.checkElementsNotNull(list);
                    this.item = list;
                    return this;
                }

                @Override // com.squareup.wire.Message.Builder
                public ListRender build() {
                    return new ListRender(this.item, super.buildUnknownFields());
                }
            }

            /* loaded from: classes5.dex */
            public static final class a extends ProtoAdapter {
                public a() {
                    super(FieldEncoding.LENGTH_DELIMITED, ListRender.class);
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: a */
                public ListRender decode(ProtoReader protoReader) {
                    Builder builder = new Builder();
                    long beginMessage = protoReader.beginMessage();
                    while (true) {
                        int nextTag = protoReader.nextTag();
                        if (nextTag != -1) {
                            if (nextTag != 1) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.item.add(ItemRender.ADAPTER.decode(protoReader));
                            }
                        } else {
                            protoReader.endMessage(beginMessage);
                            return builder.build();
                        }
                    }
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: b */
                public void encode(ProtoWriter protoWriter, ListRender listRender) {
                    ItemRender.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, listRender.item);
                    protoWriter.writeBytes(listRender.unknownFields());
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: c */
                public int encodedSize(ListRender listRender) {
                    return ItemRender.ADAPTER.asRepeated().encodedSizeWithTag(1, listRender.item) + listRender.unknownFields().size();
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: d */
                public ListRender redact(ListRender listRender) {
                    Builder newBuilder = listRender.newBuilder();
                    Internal.redactElements(newBuilder.item, ItemRender.ADAPTER);
                    newBuilder.clearUnknownFields();
                    return newBuilder.build();
                }
            }

            public ListRender(List<ItemRender> list) {
                this(list, ByteString.EMPTY);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ListRender)) {
                    return false;
                }
                ListRender listRender = (ListRender) obj;
                if (unknownFields().equals(listRender.unknownFields()) && this.item.equals(listRender.item)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                int i = this.hashCode;
                if (i == 0) {
                    int hashCode = (unknownFields().hashCode() * 37) + this.item.hashCode();
                    this.hashCode = hashCode;
                    return hashCode;
                }
                return i;
            }

            @Override // com.squareup.wire.Message
            public String toString() {
                StringBuilder sb = new StringBuilder();
                if (!this.item.isEmpty()) {
                    sb.append(", item=");
                    sb.append(this.item);
                }
                StringBuilder replace = sb.replace(0, 2, "ListRender{");
                replace.append('}');
                return replace.toString();
            }

            public ListRender(List<ItemRender> list, ByteString byteString) {
                super(ADAPTER, byteString);
                this.item = Internal.immutableCopyOf("item", list);
            }

            @Override // com.squareup.wire.Message
            public Builder newBuilder() {
                Builder builder = new Builder();
                builder.item = Internal.copyOf("item", this.item);
                builder.addUnknownFields(unknownFields());
                return builder;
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
                        if (nextTag != 51431404) {
                            if (nextTag != 57988071) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.videoList(VideoListRender.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.list(ListRender.ADAPTER.decode(protoReader));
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
                ListRender listRender = content.list;
                if (listRender != null) {
                    ListRender.ADAPTER.encodeWithTag(protoWriter, 51431404, listRender);
                }
                VideoListRender videoListRender = content.videoList;
                if (videoListRender != null) {
                    VideoListRender.ADAPTER.encodeWithTag(protoWriter, 57988071, videoListRender);
                }
                protoWriter.writeBytes(content.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(Content content) {
                int i;
                ListRender listRender = content.list;
                int i2 = 0;
                if (listRender != null) {
                    i = ListRender.ADAPTER.encodedSizeWithTag(51431404, listRender);
                } else {
                    i = 0;
                }
                VideoListRender videoListRender = content.videoList;
                if (videoListRender != null) {
                    i2 = VideoListRender.ADAPTER.encodedSizeWithTag(57988071, videoListRender);
                }
                return i + i2 + content.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public Content redact(Content content) {
                Builder newBuilder = content.newBuilder();
                ListRender listRender = newBuilder.list;
                if (listRender != null) {
                    newBuilder.list = ListRender.ADAPTER.redact(listRender);
                }
                VideoListRender videoListRender = newBuilder.videoList;
                if (videoListRender != null) {
                    newBuilder.videoList = VideoListRender.ADAPTER.redact(videoListRender);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public Content(ListRender listRender, VideoListRender videoListRender) {
            this(listRender, videoListRender, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Content)) {
                return false;
            }
            Content content = (Content) obj;
            if (unknownFields().equals(content.unknownFields()) && Internal.equals(this.list, content.list) && Internal.equals(this.videoList, content.videoList)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                ListRender listRender = this.list;
                int i3 = 0;
                if (listRender != null) {
                    i = listRender.hashCode();
                } else {
                    i = 0;
                }
                int i4 = (hashCode + i) * 37;
                VideoListRender videoListRender = this.videoList;
                if (videoListRender != null) {
                    i3 = videoListRender.hashCode();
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
            if (this.list != null) {
                sb.append(", list=");
                sb.append(this.list);
            }
            if (this.videoList != null) {
                sb.append(", videoList=");
                sb.append(this.videoList);
            }
            StringBuilder replace = sb.replace(0, 2, "Content{");
            replace.append('}');
            return replace.toString();
        }

        public Content(ListRender listRender, VideoListRender videoListRender, ByteString byteString) {
            super(ADAPTER, byteString);
            this.list = listRender;
            this.videoList = videoListRender;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.list = this.list;
            builder.videoList = this.videoList;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ShelfRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ShelfRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 3) {
                            if (nextTag != 5) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.content(Content.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.endpoint(EndpointRender.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.title(TextContainer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ShelfRender shelfRender) {
            TextContainer textContainer = shelfRender.title;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 1, textContainer);
            }
            EndpointRender endpointRender = shelfRender.endpoint;
            if (endpointRender != null) {
                EndpointRender.ADAPTER.encodeWithTag(protoWriter, 3, endpointRender);
            }
            Content content = shelfRender.content;
            if (content != null) {
                Content.ADAPTER.encodeWithTag(protoWriter, 5, content);
            }
            protoWriter.writeBytes(shelfRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ShelfRender shelfRender) {
            int i;
            int i2;
            TextContainer textContainer = shelfRender.title;
            int i3 = 0;
            if (textContainer != null) {
                i = TextContainer.ADAPTER.encodedSizeWithTag(1, textContainer);
            } else {
                i = 0;
            }
            EndpointRender endpointRender = shelfRender.endpoint;
            if (endpointRender != null) {
                i2 = EndpointRender.ADAPTER.encodedSizeWithTag(3, endpointRender);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            Content content = shelfRender.content;
            if (content != null) {
                i3 = Content.ADAPTER.encodedSizeWithTag(5, content);
            }
            return i4 + i3 + shelfRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ShelfRender redact(ShelfRender shelfRender) {
            Builder newBuilder = shelfRender.newBuilder();
            TextContainer textContainer = newBuilder.title;
            if (textContainer != null) {
                newBuilder.title = TextContainer.ADAPTER.redact(textContainer);
            }
            EndpointRender endpointRender = newBuilder.endpoint;
            if (endpointRender != null) {
                newBuilder.endpoint = EndpointRender.ADAPTER.redact(endpointRender);
            }
            Content content = newBuilder.content;
            if (content != null) {
                newBuilder.content = Content.ADAPTER.redact(content);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ShelfRender(TextContainer textContainer, EndpointRender endpointRender, Content content) {
        this(textContainer, endpointRender, content, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ShelfRender)) {
            return false;
        }
        ShelfRender shelfRender = (ShelfRender) obj;
        if (unknownFields().equals(shelfRender.unknownFields()) && Internal.equals(this.title, shelfRender.title) && Internal.equals(this.endpoint, shelfRender.endpoint) && Internal.equals(this.content, shelfRender.content)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3 = this.hashCode;
        if (i3 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            TextContainer textContainer = this.title;
            int i4 = 0;
            if (textContainer != null) {
                i = textContainer.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            EndpointRender endpointRender = this.endpoint;
            if (endpointRender != null) {
                i2 = endpointRender.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            Content content = this.content;
            if (content != null) {
                i4 = content.hashCode();
            }
            int i7 = i6 + i4;
            this.hashCode = i7;
            return i7;
        }
        return i3;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.endpoint != null) {
            sb.append(", endpoint=");
            sb.append(this.endpoint);
        }
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        StringBuilder replace = sb.replace(0, 2, "ShelfRender{");
        replace.append('}');
        return replace.toString();
    }

    public ShelfRender(TextContainer textContainer, EndpointRender endpointRender, Content content, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = textContainer;
        this.endpoint = endpointRender;
        this.content = content;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.endpoint = this.endpoint;
        builder.content = this.content;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
