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
public final class VideoContent2 extends Message<VideoContent2, Builder> {
    public static final ProtoAdapter<VideoContent2> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.VideoContent2$Detail#ADAPTER", tag = 1)
    public final Detail detail;
    @WireField(adapter = "com.youtube.proto.VideoIdContainer#ADAPTER", tag = 3)
    public final VideoIdContainer idContainer;

    /* loaded from: classes5.dex */
    public static final class Author extends Message<Author, Builder> {
        public static final ProtoAdapter<Author> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.VideoContent2$Author$ChannelInfo#ADAPTER", tag = 5)
        public final ChannelInfo ci;
        @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 1)
        public final Thumbnail thumbnail;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<Author, Builder> {
            public ChannelInfo ci;
            public Thumbnail thumbnail;

            public Builder ci(ChannelInfo channelInfo) {
                this.ci = channelInfo;
                return this;
            }

            public Builder thumbnail(Thumbnail thumbnail) {
                this.thumbnail = thumbnail;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public Author build() {
                return new Author(this.thumbnail, this.ci, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class ChannelInfo extends Message<ChannelInfo, Builder> {
            public static final ProtoAdapter<ChannelInfo> ADAPTER = new a();
            private static final long serialVersionUID = 0;
            @WireField(adapter = "com.youtube.proto.ChannelPathContainer#ADAPTER", tag = 169495254)
            public final ChannelPathContainer pathContainer;

            /* loaded from: classes5.dex */
            public static final class Builder extends Message.Builder<ChannelInfo, Builder> {
                public ChannelPathContainer pathContainer;

                public Builder pathContainer(ChannelPathContainer channelPathContainer) {
                    this.pathContainer = channelPathContainer;
                    return this;
                }

                @Override // com.squareup.wire.Message.Builder
                public ChannelInfo build() {
                    return new ChannelInfo(this.pathContainer, super.buildUnknownFields());
                }
            }

            /* loaded from: classes5.dex */
            public static final class a extends ProtoAdapter {
                public a() {
                    super(FieldEncoding.LENGTH_DELIMITED, ChannelInfo.class);
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: a */
                public ChannelInfo decode(ProtoReader protoReader) {
                    Builder builder = new Builder();
                    long beginMessage = protoReader.beginMessage();
                    while (true) {
                        int nextTag = protoReader.nextTag();
                        if (nextTag != -1) {
                            if (nextTag != 169495254) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.pathContainer(ChannelPathContainer.ADAPTER.decode(protoReader));
                            }
                        } else {
                            protoReader.endMessage(beginMessage);
                            return builder.build();
                        }
                    }
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: b */
                public void encode(ProtoWriter protoWriter, ChannelInfo channelInfo) {
                    ChannelPathContainer channelPathContainer = channelInfo.pathContainer;
                    if (channelPathContainer != null) {
                        ChannelPathContainer.ADAPTER.encodeWithTag(protoWriter, 169495254, channelPathContainer);
                    }
                    protoWriter.writeBytes(channelInfo.unknownFields());
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: c */
                public int encodedSize(ChannelInfo channelInfo) {
                    int i;
                    ChannelPathContainer channelPathContainer = channelInfo.pathContainer;
                    if (channelPathContainer != null) {
                        i = ChannelPathContainer.ADAPTER.encodedSizeWithTag(169495254, channelPathContainer);
                    } else {
                        i = 0;
                    }
                    return i + channelInfo.unknownFields().size();
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: d */
                public ChannelInfo redact(ChannelInfo channelInfo) {
                    Builder newBuilder = channelInfo.newBuilder();
                    ChannelPathContainer channelPathContainer = newBuilder.pathContainer;
                    if (channelPathContainer != null) {
                        newBuilder.pathContainer = ChannelPathContainer.ADAPTER.redact(channelPathContainer);
                    }
                    newBuilder.clearUnknownFields();
                    return newBuilder.build();
                }
            }

            public ChannelInfo(ChannelPathContainer channelPathContainer) {
                this(channelPathContainer, ByteString.EMPTY);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ChannelInfo)) {
                    return false;
                }
                ChannelInfo channelInfo = (ChannelInfo) obj;
                if (unknownFields().equals(channelInfo.unknownFields()) && Internal.equals(this.pathContainer, channelInfo.pathContainer)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                int i;
                int i2 = this.hashCode;
                if (i2 == 0) {
                    int hashCode = unknownFields().hashCode() * 37;
                    ChannelPathContainer channelPathContainer = this.pathContainer;
                    if (channelPathContainer != null) {
                        i = channelPathContainer.hashCode();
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
                if (this.pathContainer != null) {
                    sb.append(", pathContainer=");
                    sb.append(this.pathContainer);
                }
                StringBuilder replace = sb.replace(0, 2, "ChannelInfo{");
                replace.append('}');
                return replace.toString();
            }

            public ChannelInfo(ChannelPathContainer channelPathContainer, ByteString byteString) {
                super(ADAPTER, byteString);
                this.pathContainer = channelPathContainer;
            }

            @Override // com.squareup.wire.Message
            public Builder newBuilder() {
                Builder builder = new Builder();
                builder.pathContainer = this.pathContainer;
                builder.addUnknownFields(unknownFields());
                return builder;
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
                                builder.ci(ChannelInfo.ADAPTER.decode(protoReader));
                            }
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
            public void encode(ProtoWriter protoWriter, Author author) {
                Thumbnail thumbnail = author.thumbnail;
                if (thumbnail != null) {
                    Thumbnail.ADAPTER.encodeWithTag(protoWriter, 1, thumbnail);
                }
                ChannelInfo channelInfo = author.ci;
                if (channelInfo != null) {
                    ChannelInfo.ADAPTER.encodeWithTag(protoWriter, 5, channelInfo);
                }
                protoWriter.writeBytes(author.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(Author author) {
                int i;
                Thumbnail thumbnail = author.thumbnail;
                int i2 = 0;
                if (thumbnail != null) {
                    i = Thumbnail.ADAPTER.encodedSizeWithTag(1, thumbnail);
                } else {
                    i = 0;
                }
                ChannelInfo channelInfo = author.ci;
                if (channelInfo != null) {
                    i2 = ChannelInfo.ADAPTER.encodedSizeWithTag(5, channelInfo);
                }
                return i + i2 + author.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public Author redact(Author author) {
                Builder newBuilder = author.newBuilder();
                Thumbnail thumbnail = newBuilder.thumbnail;
                if (thumbnail != null) {
                    newBuilder.thumbnail = Thumbnail.ADAPTER.redact(thumbnail);
                }
                ChannelInfo channelInfo = newBuilder.ci;
                if (channelInfo != null) {
                    newBuilder.ci = ChannelInfo.ADAPTER.redact(channelInfo);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public Author(Thumbnail thumbnail, ChannelInfo channelInfo) {
            this(thumbnail, channelInfo, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Author)) {
                return false;
            }
            Author author = (Author) obj;
            if (unknownFields().equals(author.unknownFields()) && Internal.equals(this.thumbnail, author.thumbnail) && Internal.equals(this.ci, author.ci)) {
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
                int i3 = 0;
                if (thumbnail != null) {
                    i = thumbnail.hashCode();
                } else {
                    i = 0;
                }
                int i4 = (hashCode + i) * 37;
                ChannelInfo channelInfo = this.ci;
                if (channelInfo != null) {
                    i3 = channelInfo.hashCode();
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
            if (this.thumbnail != null) {
                sb.append(", thumbnail=");
                sb.append(this.thumbnail);
            }
            if (this.ci != null) {
                sb.append(", ci=");
                sb.append(this.ci);
            }
            StringBuilder replace = sb.replace(0, 2, "Author{");
            replace.append('}');
            return replace.toString();
        }

        public Author(Thumbnail thumbnail, ChannelInfo channelInfo, ByteString byteString) {
            super(ADAPTER, byteString);
            this.thumbnail = thumbnail;
            this.ci = channelInfo;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.thumbnail = this.thumbnail;
            builder.ci = this.ci;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class BaseInfo extends Message<BaseInfo, Builder> {
        public static final ProtoAdapter<BaseInfo> ADAPTER = new a();
        public static final String DEFAULT_LENGTHTEXT = "";
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final String lengthText;
        @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 1)
        public final Thumbnail thumbnail;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<BaseInfo, Builder> {
            public String lengthText;
            public Thumbnail thumbnail;

            public Builder lengthText(String str) {
                this.lengthText = str;
                return this;
            }

            public Builder thumbnail(Thumbnail thumbnail) {
                this.thumbnail = thumbnail;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public BaseInfo build() {
                return new BaseInfo(this.thumbnail, this.lengthText, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, BaseInfo.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public BaseInfo decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            if (nextTag != 2) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.lengthText(ProtoAdapter.STRING.decode(protoReader));
                            }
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
            public void encode(ProtoWriter protoWriter, BaseInfo baseInfo) {
                Thumbnail thumbnail = baseInfo.thumbnail;
                if (thumbnail != null) {
                    Thumbnail.ADAPTER.encodeWithTag(protoWriter, 1, thumbnail);
                }
                String str = baseInfo.lengthText;
                if (str != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
                }
                protoWriter.writeBytes(baseInfo.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(BaseInfo baseInfo) {
                int i;
                Thumbnail thumbnail = baseInfo.thumbnail;
                int i2 = 0;
                if (thumbnail != null) {
                    i = Thumbnail.ADAPTER.encodedSizeWithTag(1, thumbnail);
                } else {
                    i = 0;
                }
                String str = baseInfo.lengthText;
                if (str != null) {
                    i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
                }
                return i + i2 + baseInfo.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public BaseInfo redact(BaseInfo baseInfo) {
                Builder newBuilder = baseInfo.newBuilder();
                Thumbnail thumbnail = newBuilder.thumbnail;
                if (thumbnail != null) {
                    newBuilder.thumbnail = Thumbnail.ADAPTER.redact(thumbnail);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public BaseInfo(Thumbnail thumbnail, String str) {
            this(thumbnail, str, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BaseInfo)) {
                return false;
            }
            BaseInfo baseInfo = (BaseInfo) obj;
            if (unknownFields().equals(baseInfo.unknownFields()) && Internal.equals(this.thumbnail, baseInfo.thumbnail) && Internal.equals(this.lengthText, baseInfo.lengthText)) {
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
                int i3 = 0;
                if (thumbnail != null) {
                    i = thumbnail.hashCode();
                } else {
                    i = 0;
                }
                int i4 = (hashCode + i) * 37;
                String str = this.lengthText;
                if (str != null) {
                    i3 = str.hashCode();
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
            if (this.thumbnail != null) {
                sb.append(", thumbnail=");
                sb.append(this.thumbnail);
            }
            if (this.lengthText != null) {
                sb.append(", lengthText=");
                sb.append(this.lengthText);
            }
            StringBuilder replace = sb.replace(0, 2, "BaseInfo{");
            replace.append('}');
            return replace.toString();
        }

        public BaseInfo(Thumbnail thumbnail, String str, ByteString byteString) {
            super(ADAPTER, byteString);
            this.thumbnail = thumbnail;
            this.lengthText = str;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.thumbnail = this.thumbnail;
            builder.lengthText = this.lengthText;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<VideoContent2, Builder> {
        public Detail detail;
        public VideoIdContainer idContainer;

        public Builder detail(Detail detail) {
            this.detail = detail;
            return this;
        }

        public Builder idContainer(VideoIdContainer videoIdContainer) {
            this.idContainer = videoIdContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public VideoContent2 build() {
            return new VideoContent2(this.detail, this.idContainer, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class Detail extends Message<Detail, Builder> {
        public static final ProtoAdapter<Detail> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.VideoContent2$Author#ADAPTER", tag = 3)
        public final Author author;
        @WireField(adapter = "com.youtube.proto.VideoContent2$BaseInfo#ADAPTER", tag = 1)
        public final BaseInfo info;
        @WireField(adapter = "com.youtube.proto.VideoContent2$Titles#ADAPTER", tag = 2)
        public final Titles titles;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<Detail, Builder> {
            public Author author;
            public BaseInfo info;
            public Titles titles;

            public Builder author(Author author) {
                this.author = author;
                return this;
            }

            public Builder info(BaseInfo baseInfo) {
                this.info = baseInfo;
                return this;
            }

            public Builder titles(Titles titles) {
                this.titles = titles;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public Detail build() {
                return new Detail(this.info, this.titles, this.author, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, Detail.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public Detail decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            if (nextTag != 2) {
                                if (nextTag != 3) {
                                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.author(Author.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.titles(Titles.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.info(BaseInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, Detail detail) {
                BaseInfo baseInfo = detail.info;
                if (baseInfo != null) {
                    BaseInfo.ADAPTER.encodeWithTag(protoWriter, 1, baseInfo);
                }
                Titles titles = detail.titles;
                if (titles != null) {
                    Titles.ADAPTER.encodeWithTag(protoWriter, 2, titles);
                }
                Author author = detail.author;
                if (author != null) {
                    Author.ADAPTER.encodeWithTag(protoWriter, 3, author);
                }
                protoWriter.writeBytes(detail.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(Detail detail) {
                int i;
                int i2;
                BaseInfo baseInfo = detail.info;
                int i3 = 0;
                if (baseInfo != null) {
                    i = BaseInfo.ADAPTER.encodedSizeWithTag(1, baseInfo);
                } else {
                    i = 0;
                }
                Titles titles = detail.titles;
                if (titles != null) {
                    i2 = Titles.ADAPTER.encodedSizeWithTag(2, titles);
                } else {
                    i2 = 0;
                }
                int i4 = i + i2;
                Author author = detail.author;
                if (author != null) {
                    i3 = Author.ADAPTER.encodedSizeWithTag(3, author);
                }
                return i4 + i3 + detail.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public Detail redact(Detail detail) {
                Builder newBuilder = detail.newBuilder();
                BaseInfo baseInfo = newBuilder.info;
                if (baseInfo != null) {
                    newBuilder.info = BaseInfo.ADAPTER.redact(baseInfo);
                }
                Titles titles = newBuilder.titles;
                if (titles != null) {
                    newBuilder.titles = Titles.ADAPTER.redact(titles);
                }
                Author author = newBuilder.author;
                if (author != null) {
                    newBuilder.author = Author.ADAPTER.redact(author);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public Detail(BaseInfo baseInfo, Titles titles, Author author) {
            this(baseInfo, titles, author, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Detail)) {
                return false;
            }
            Detail detail = (Detail) obj;
            if (unknownFields().equals(detail.unknownFields()) && Internal.equals(this.info, detail.info) && Internal.equals(this.titles, detail.titles) && Internal.equals(this.author, detail.author)) {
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
                BaseInfo baseInfo = this.info;
                int i4 = 0;
                if (baseInfo != null) {
                    i = baseInfo.hashCode();
                } else {
                    i = 0;
                }
                int i5 = (hashCode + i) * 37;
                Titles titles = this.titles;
                if (titles != null) {
                    i2 = titles.hashCode();
                } else {
                    i2 = 0;
                }
                int i6 = (i5 + i2) * 37;
                Author author = this.author;
                if (author != null) {
                    i4 = author.hashCode();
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
            if (this.info != null) {
                sb.append(", info=");
                sb.append(this.info);
            }
            if (this.titles != null) {
                sb.append(", titles=");
                sb.append(this.titles);
            }
            if (this.author != null) {
                sb.append(", author=");
                sb.append(this.author);
            }
            StringBuilder replace = sb.replace(0, 2, "Detail{");
            replace.append('}');
            return replace.toString();
        }

        public Detail(BaseInfo baseInfo, Titles titles, Author author, ByteString byteString) {
            super(ADAPTER, byteString);
            this.info = baseInfo;
            this.titles = titles;
            this.author = author;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.info = this.info;
            builder.titles = this.titles;
            builder.author = this.author;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class Titles extends Message<Titles, Builder> {
        public static final ProtoAdapter<Titles> ADAPTER = new a();
        public static final String DEFAULT_SUBTITLE = "";
        public static final String DEFAULT_TITLE = "";
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
        public final String subTitle;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String title;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<Titles, Builder> {
            public String subTitle;
            public String title;

            public Builder subTitle(String str) {
                this.subTitle = str;
                return this;
            }

            public Builder title(String str) {
                this.title = str;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public Titles build() {
                return new Titles(this.title, this.subTitle, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, Titles.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public Titles decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            if (nextTag != 3) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.subTitle(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, Titles titles) {
                String str = titles.title;
                if (str != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
                }
                String str2 = titles.subTitle;
                if (str2 != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, str2);
                }
                protoWriter.writeBytes(titles.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(Titles titles) {
                int i;
                String str = titles.title;
                int i2 = 0;
                if (str != null) {
                    i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
                } else {
                    i = 0;
                }
                String str2 = titles.subTitle;
                if (str2 != null) {
                    i2 = ProtoAdapter.STRING.encodedSizeWithTag(3, str2);
                }
                return i + i2 + titles.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public Titles redact(Titles titles) {
                Builder newBuilder = titles.newBuilder();
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public Titles(String str, String str2) {
            this(str, str2, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Titles)) {
                return false;
            }
            Titles titles = (Titles) obj;
            if (unknownFields().equals(titles.unknownFields()) && Internal.equals(this.title, titles.title) && Internal.equals(this.subTitle, titles.subTitle)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                String str = this.title;
                int i3 = 0;
                if (str != null) {
                    i = str.hashCode();
                } else {
                    i = 0;
                }
                int i4 = (hashCode + i) * 37;
                String str2 = this.subTitle;
                if (str2 != null) {
                    i3 = str2.hashCode();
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
            if (this.title != null) {
                sb.append(", title=");
                sb.append(this.title);
            }
            if (this.subTitle != null) {
                sb.append(", subTitle=");
                sb.append(this.subTitle);
            }
            StringBuilder replace = sb.replace(0, 2, "Titles{");
            replace.append('}');
            return replace.toString();
        }

        public Titles(String str, String str2, ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.subTitle = str2;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.title = this.title;
            builder.subTitle = this.subTitle;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoContent2.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public VideoContent2 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 3) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.idContainer(VideoIdContainer.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.detail(Detail.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, VideoContent2 videoContent2) {
            Detail detail = videoContent2.detail;
            if (detail != null) {
                Detail.ADAPTER.encodeWithTag(protoWriter, 1, detail);
            }
            VideoIdContainer videoIdContainer = videoContent2.idContainer;
            if (videoIdContainer != null) {
                VideoIdContainer.ADAPTER.encodeWithTag(protoWriter, 3, videoIdContainer);
            }
            protoWriter.writeBytes(videoContent2.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(VideoContent2 videoContent2) {
            int i;
            Detail detail = videoContent2.detail;
            int i2 = 0;
            if (detail != null) {
                i = Detail.ADAPTER.encodedSizeWithTag(1, detail);
            } else {
                i = 0;
            }
            VideoIdContainer videoIdContainer = videoContent2.idContainer;
            if (videoIdContainer != null) {
                i2 = VideoIdContainer.ADAPTER.encodedSizeWithTag(3, videoIdContainer);
            }
            return i + i2 + videoContent2.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public VideoContent2 redact(VideoContent2 videoContent2) {
            Builder newBuilder = videoContent2.newBuilder();
            Detail detail = newBuilder.detail;
            if (detail != null) {
                newBuilder.detail = Detail.ADAPTER.redact(detail);
            }
            VideoIdContainer videoIdContainer = newBuilder.idContainer;
            if (videoIdContainer != null) {
                newBuilder.idContainer = VideoIdContainer.ADAPTER.redact(videoIdContainer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public VideoContent2(Detail detail, VideoIdContainer videoIdContainer) {
        this(detail, videoIdContainer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoContent2)) {
            return false;
        }
        VideoContent2 videoContent2 = (VideoContent2) obj;
        if (unknownFields().equals(videoContent2.unknownFields()) && Internal.equals(this.detail, videoContent2.detail) && Internal.equals(this.idContainer, videoContent2.idContainer)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            Detail detail = this.detail;
            int i3 = 0;
            if (detail != null) {
                i = detail.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            VideoIdContainer videoIdContainer = this.idContainer;
            if (videoIdContainer != null) {
                i3 = videoIdContainer.hashCode();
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
        if (this.detail != null) {
            sb.append(", detail=");
            sb.append(this.detail);
        }
        if (this.idContainer != null) {
            sb.append(", idContainer=");
            sb.append(this.idContainer);
        }
        StringBuilder replace = sb.replace(0, 2, "VideoContent2{");
        replace.append('}');
        return replace.toString();
    }

    public VideoContent2(Detail detail, VideoIdContainer videoIdContainer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.detail = detail;
        this.idContainer = videoIdContainer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.detail = this.detail;
        builder.idContainer = this.idContainer;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
