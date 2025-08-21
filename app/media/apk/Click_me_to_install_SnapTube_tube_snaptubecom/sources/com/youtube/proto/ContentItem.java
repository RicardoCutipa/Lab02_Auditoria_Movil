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
public final class ContentItem extends Message<ContentItem, Builder> {
    public static final ProtoAdapter<ContentItem> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ChannelV3#ADAPTER", tag = 50794305)
    public final ChannelV3 channel;
    @WireField(adapter = "com.youtube.proto.HorizontalCardListRenderer#ADAPTER", tag = 88962895)
    public final HorizontalCardListRenderer horizontalListRenderer;
    @WireField(adapter = "com.youtube.proto.Video#ADAPTER", tag = 120168182)
    public final Video shelfItem;
    @WireField(adapter = "com.youtube.proto.Suggestion#ADAPTER", tag = 88967868)
    public final Suggestion suggestion;
    @WireField(adapter = "com.youtube.proto.WatchCardCompatRenderer#ADAPTER", tag = 264467886)
    public final WatchCardCompatRenderer video;
    @WireField(adapter = "com.youtube.proto.ContentItem$WatchCardSectionRenderer#ADAPTER", tag = 153515154)
    public final WatchCardSectionRenderer videoContainer;
    @WireField(adapter = "com.youtube.proto.VideoWithList#ADAPTER", tag = 53170873)
    public final VideoWithList videoWithList;
    @WireField(adapter = "com.youtube.proto.What#ADAPTER", tag = 55504968)
    public final What what;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ContentItem, Builder> {
        public ChannelV3 channel;
        public HorizontalCardListRenderer horizontalListRenderer;
        public Video shelfItem;
        public Suggestion suggestion;
        public WatchCardCompatRenderer video;
        public WatchCardSectionRenderer videoContainer;
        public VideoWithList videoWithList;
        public What what;

        public Builder channel(ChannelV3 channelV3) {
            this.channel = channelV3;
            return this;
        }

        public Builder horizontalListRenderer(HorizontalCardListRenderer horizontalCardListRenderer) {
            this.horizontalListRenderer = horizontalCardListRenderer;
            return this;
        }

        public Builder shelfItem(Video video) {
            this.shelfItem = video;
            return this;
        }

        public Builder suggestion(Suggestion suggestion) {
            this.suggestion = suggestion;
            return this;
        }

        public Builder video(WatchCardCompatRenderer watchCardCompatRenderer) {
            this.video = watchCardCompatRenderer;
            return this;
        }

        public Builder videoContainer(WatchCardSectionRenderer watchCardSectionRenderer) {
            this.videoContainer = watchCardSectionRenderer;
            return this;
        }

        public Builder videoWithList(VideoWithList videoWithList) {
            this.videoWithList = videoWithList;
            return this;
        }

        public Builder what(What what) {
            this.what = what;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ContentItem build() {
            return new ContentItem(this.videoContainer, this.channel, this.videoWithList, this.what, this.horizontalListRenderer, this.video, this.suggestion, this.shelfItem, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class WatchCardSectionRenderer extends Message<WatchCardSectionRenderer, Builder> {
        public static final ProtoAdapter<WatchCardSectionRenderer> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.ContentItem$WatchCardSectionRenderer$WatchCardContainer2#ADAPTER", tag = 172660663)
        public final WatchCardContainer2 container;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<WatchCardSectionRenderer, Builder> {
            public WatchCardContainer2 container;

            public Builder container(WatchCardContainer2 watchCardContainer2) {
                this.container = watchCardContainer2;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public WatchCardSectionRenderer build() {
                return new WatchCardSectionRenderer(this.container, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class WatchCardContainer2 extends Message<WatchCardContainer2, Builder> {
            public static final ProtoAdapter<WatchCardContainer2> ADAPTER = new a();
            private static final long serialVersionUID = 0;
            @WireField(adapter = "com.youtube.proto.ContentItem$WatchCardSectionRenderer$WatchCardContainer2$WatchCardContainer3#ADAPTER", tag = 1)
            public final WatchCardContainer3 container;

            /* loaded from: classes5.dex */
            public static final class Builder extends Message.Builder<WatchCardContainer2, Builder> {
                public WatchCardContainer3 container;

                public Builder container(WatchCardContainer3 watchCardContainer3) {
                    this.container = watchCardContainer3;
                    return this;
                }

                @Override // com.squareup.wire.Message.Builder
                public WatchCardContainer2 build() {
                    return new WatchCardContainer2(this.container, super.buildUnknownFields());
                }
            }

            /* loaded from: classes5.dex */
            public static final class WatchCardContainer3 extends Message<WatchCardContainer3, Builder> {
                public static final ProtoAdapter<WatchCardContainer3> ADAPTER = new a();
                private static final long serialVersionUID = 0;
                @WireField(adapter = "com.youtube.proto.ContentItem$WatchCardSectionRenderer$WatchCardContainer2$WatchCardContainer3$WatchCardContainer4#ADAPTER", tag = 168777401)
                public final WatchCardContainer4 container;

                /* loaded from: classes5.dex */
                public static final class Builder extends Message.Builder<WatchCardContainer3, Builder> {
                    public WatchCardContainer4 container;

                    public Builder container(WatchCardContainer4 watchCardContainer4) {
                        this.container = watchCardContainer4;
                        return this;
                    }

                    @Override // com.squareup.wire.Message.Builder
                    public WatchCardContainer3 build() {
                        return new WatchCardContainer3(this.container, super.buildUnknownFields());
                    }
                }

                /* loaded from: classes5.dex */
                public static final class WatchCardContainer4 extends Message<WatchCardContainer4, Builder> {
                    public static final ProtoAdapter<WatchCardContainer4> ADAPTER = new a();
                    private static final long serialVersionUID = 0;
                    @WireField(adapter = "com.youtube.proto.ContentItem$WatchCardSectionRenderer$WatchCardContainer2$WatchCardContainer3$WatchCardContainer4$WatchCardContainer5#ADAPTER", tag = 5)
                    public final WatchCardContainer5 container;

                    /* loaded from: classes5.dex */
                    public static final class Builder extends Message.Builder<WatchCardContainer4, Builder> {
                        public WatchCardContainer5 container;

                        public Builder container(WatchCardContainer5 watchCardContainer5) {
                            this.container = watchCardContainer5;
                            return this;
                        }

                        @Override // com.squareup.wire.Message.Builder
                        public WatchCardContainer4 build() {
                            return new WatchCardContainer4(this.container, super.buildUnknownFields());
                        }
                    }

                    /* loaded from: classes5.dex */
                    public static final class WatchCardContainer5 extends Message<WatchCardContainer5, Builder> {
                        public static final ProtoAdapter<WatchCardContainer5> ADAPTER = new a();
                        private static final long serialVersionUID = 0;
                        @WireField(adapter = "com.youtube.proto.ChannelContainer#ADAPTER", tag = 463210517)
                        public final ChannelContainer channelContainer;
                        @WireField(adapter = "com.youtube.proto.WatchCardCompatRenderer#ADAPTER", tag = 232954548)
                        public final WatchCardCompatRenderer video;

                        /* loaded from: classes5.dex */
                        public static final class Builder extends Message.Builder<WatchCardContainer5, Builder> {
                            public ChannelContainer channelContainer;
                            public WatchCardCompatRenderer video;

                            public Builder channelContainer(ChannelContainer channelContainer) {
                                this.channelContainer = channelContainer;
                                return this;
                            }

                            public Builder video(WatchCardCompatRenderer watchCardCompatRenderer) {
                                this.video = watchCardCompatRenderer;
                                return this;
                            }

                            @Override // com.squareup.wire.Message.Builder
                            public WatchCardContainer5 build() {
                                return new WatchCardContainer5(this.video, this.channelContainer, super.buildUnknownFields());
                            }
                        }

                        /* loaded from: classes5.dex */
                        public static final class a extends ProtoAdapter {
                            public a() {
                                super(FieldEncoding.LENGTH_DELIMITED, WatchCardContainer5.class);
                            }

                            @Override // com.squareup.wire.ProtoAdapter
                            /* renamed from: a */
                            public WatchCardContainer5 decode(ProtoReader protoReader) {
                                Builder builder = new Builder();
                                long beginMessage = protoReader.beginMessage();
                                while (true) {
                                    int nextTag = protoReader.nextTag();
                                    if (nextTag != -1) {
                                        if (nextTag != 232954548) {
                                            if (nextTag != 463210517) {
                                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                            } else {
                                                builder.channelContainer(ChannelContainer.ADAPTER.decode(protoReader));
                                            }
                                        } else {
                                            builder.video(WatchCardCompatRenderer.ADAPTER.decode(protoReader));
                                        }
                                    } else {
                                        protoReader.endMessage(beginMessage);
                                        return builder.build();
                                    }
                                }
                            }

                            @Override // com.squareup.wire.ProtoAdapter
                            /* renamed from: b */
                            public void encode(ProtoWriter protoWriter, WatchCardContainer5 watchCardContainer5) {
                                WatchCardCompatRenderer watchCardCompatRenderer = watchCardContainer5.video;
                                if (watchCardCompatRenderer != null) {
                                    WatchCardCompatRenderer.ADAPTER.encodeWithTag(protoWriter, 232954548, watchCardCompatRenderer);
                                }
                                ChannelContainer channelContainer = watchCardContainer5.channelContainer;
                                if (channelContainer != null) {
                                    ChannelContainer.ADAPTER.encodeWithTag(protoWriter, 463210517, channelContainer);
                                }
                                protoWriter.writeBytes(watchCardContainer5.unknownFields());
                            }

                            @Override // com.squareup.wire.ProtoAdapter
                            /* renamed from: c */
                            public int encodedSize(WatchCardContainer5 watchCardContainer5) {
                                int i;
                                WatchCardCompatRenderer watchCardCompatRenderer = watchCardContainer5.video;
                                int i2 = 0;
                                if (watchCardCompatRenderer != null) {
                                    i = WatchCardCompatRenderer.ADAPTER.encodedSizeWithTag(232954548, watchCardCompatRenderer);
                                } else {
                                    i = 0;
                                }
                                ChannelContainer channelContainer = watchCardContainer5.channelContainer;
                                if (channelContainer != null) {
                                    i2 = ChannelContainer.ADAPTER.encodedSizeWithTag(463210517, channelContainer);
                                }
                                return i + i2 + watchCardContainer5.unknownFields().size();
                            }

                            @Override // com.squareup.wire.ProtoAdapter
                            /* renamed from: d */
                            public WatchCardContainer5 redact(WatchCardContainer5 watchCardContainer5) {
                                Builder newBuilder = watchCardContainer5.newBuilder();
                                WatchCardCompatRenderer watchCardCompatRenderer = newBuilder.video;
                                if (watchCardCompatRenderer != null) {
                                    newBuilder.video = WatchCardCompatRenderer.ADAPTER.redact(watchCardCompatRenderer);
                                }
                                ChannelContainer channelContainer = newBuilder.channelContainer;
                                if (channelContainer != null) {
                                    newBuilder.channelContainer = ChannelContainer.ADAPTER.redact(channelContainer);
                                }
                                newBuilder.clearUnknownFields();
                                return newBuilder.build();
                            }
                        }

                        public WatchCardContainer5(WatchCardCompatRenderer watchCardCompatRenderer, ChannelContainer channelContainer) {
                            this(watchCardCompatRenderer, channelContainer, ByteString.EMPTY);
                        }

                        public boolean equals(Object obj) {
                            if (obj == this) {
                                return true;
                            }
                            if (!(obj instanceof WatchCardContainer5)) {
                                return false;
                            }
                            WatchCardContainer5 watchCardContainer5 = (WatchCardContainer5) obj;
                            if (unknownFields().equals(watchCardContainer5.unknownFields()) && Internal.equals(this.video, watchCardContainer5.video) && Internal.equals(this.channelContainer, watchCardContainer5.channelContainer)) {
                                return true;
                            }
                            return false;
                        }

                        public int hashCode() {
                            int i;
                            int i2 = this.hashCode;
                            if (i2 == 0) {
                                int hashCode = unknownFields().hashCode() * 37;
                                WatchCardCompatRenderer watchCardCompatRenderer = this.video;
                                int i3 = 0;
                                if (watchCardCompatRenderer != null) {
                                    i = watchCardCompatRenderer.hashCode();
                                } else {
                                    i = 0;
                                }
                                int i4 = (hashCode + i) * 37;
                                ChannelContainer channelContainer = this.channelContainer;
                                if (channelContainer != null) {
                                    i3 = channelContainer.hashCode();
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
                            if (this.video != null) {
                                sb.append(", video=");
                                sb.append(this.video);
                            }
                            if (this.channelContainer != null) {
                                sb.append(", channelContainer=");
                                sb.append(this.channelContainer);
                            }
                            StringBuilder replace = sb.replace(0, 2, "WatchCardContainer5{");
                            replace.append('}');
                            return replace.toString();
                        }

                        public WatchCardContainer5(WatchCardCompatRenderer watchCardCompatRenderer, ChannelContainer channelContainer, ByteString byteString) {
                            super(ADAPTER, byteString);
                            this.video = watchCardCompatRenderer;
                            this.channelContainer = channelContainer;
                        }

                        @Override // com.squareup.wire.Message
                        public Builder newBuilder() {
                            Builder builder = new Builder();
                            builder.video = this.video;
                            builder.channelContainer = this.channelContainer;
                            builder.addUnknownFields(unknownFields());
                            return builder;
                        }
                    }

                    /* loaded from: classes5.dex */
                    public static final class a extends ProtoAdapter {
                        public a() {
                            super(FieldEncoding.LENGTH_DELIMITED, WatchCardContainer4.class);
                        }

                        @Override // com.squareup.wire.ProtoAdapter
                        /* renamed from: a */
                        public WatchCardContainer4 decode(ProtoReader protoReader) {
                            Builder builder = new Builder();
                            long beginMessage = protoReader.beginMessage();
                            while (true) {
                                int nextTag = protoReader.nextTag();
                                if (nextTag != -1) {
                                    if (nextTag != 5) {
                                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.container(WatchCardContainer5.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    protoReader.endMessage(beginMessage);
                                    return builder.build();
                                }
                            }
                        }

                        @Override // com.squareup.wire.ProtoAdapter
                        /* renamed from: b */
                        public void encode(ProtoWriter protoWriter, WatchCardContainer4 watchCardContainer4) {
                            WatchCardContainer5 watchCardContainer5 = watchCardContainer4.container;
                            if (watchCardContainer5 != null) {
                                WatchCardContainer5.ADAPTER.encodeWithTag(protoWriter, 5, watchCardContainer5);
                            }
                            protoWriter.writeBytes(watchCardContainer4.unknownFields());
                        }

                        @Override // com.squareup.wire.ProtoAdapter
                        /* renamed from: c */
                        public int encodedSize(WatchCardContainer4 watchCardContainer4) {
                            int i;
                            WatchCardContainer5 watchCardContainer5 = watchCardContainer4.container;
                            if (watchCardContainer5 != null) {
                                i = WatchCardContainer5.ADAPTER.encodedSizeWithTag(5, watchCardContainer5);
                            } else {
                                i = 0;
                            }
                            return i + watchCardContainer4.unknownFields().size();
                        }

                        @Override // com.squareup.wire.ProtoAdapter
                        /* renamed from: d */
                        public WatchCardContainer4 redact(WatchCardContainer4 watchCardContainer4) {
                            Builder newBuilder = watchCardContainer4.newBuilder();
                            WatchCardContainer5 watchCardContainer5 = newBuilder.container;
                            if (watchCardContainer5 != null) {
                                newBuilder.container = WatchCardContainer5.ADAPTER.redact(watchCardContainer5);
                            }
                            newBuilder.clearUnknownFields();
                            return newBuilder.build();
                        }
                    }

                    public WatchCardContainer4(WatchCardContainer5 watchCardContainer5) {
                        this(watchCardContainer5, ByteString.EMPTY);
                    }

                    public boolean equals(Object obj) {
                        if (obj == this) {
                            return true;
                        }
                        if (!(obj instanceof WatchCardContainer4)) {
                            return false;
                        }
                        WatchCardContainer4 watchCardContainer4 = (WatchCardContainer4) obj;
                        if (unknownFields().equals(watchCardContainer4.unknownFields()) && Internal.equals(this.container, watchCardContainer4.container)) {
                            return true;
                        }
                        return false;
                    }

                    public int hashCode() {
                        int i;
                        int i2 = this.hashCode;
                        if (i2 == 0) {
                            int hashCode = unknownFields().hashCode() * 37;
                            WatchCardContainer5 watchCardContainer5 = this.container;
                            if (watchCardContainer5 != null) {
                                i = watchCardContainer5.hashCode();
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
                        if (this.container != null) {
                            sb.append(", container=");
                            sb.append(this.container);
                        }
                        StringBuilder replace = sb.replace(0, 2, "WatchCardContainer4{");
                        replace.append('}');
                        return replace.toString();
                    }

                    public WatchCardContainer4(WatchCardContainer5 watchCardContainer5, ByteString byteString) {
                        super(ADAPTER, byteString);
                        this.container = watchCardContainer5;
                    }

                    @Override // com.squareup.wire.Message
                    public Builder newBuilder() {
                        Builder builder = new Builder();
                        builder.container = this.container;
                        builder.addUnknownFields(unknownFields());
                        return builder;
                    }
                }

                /* loaded from: classes5.dex */
                public static final class a extends ProtoAdapter {
                    public a() {
                        super(FieldEncoding.LENGTH_DELIMITED, WatchCardContainer3.class);
                    }

                    @Override // com.squareup.wire.ProtoAdapter
                    /* renamed from: a */
                    public WatchCardContainer3 decode(ProtoReader protoReader) {
                        Builder builder = new Builder();
                        long beginMessage = protoReader.beginMessage();
                        while (true) {
                            int nextTag = protoReader.nextTag();
                            if (nextTag != -1) {
                                if (nextTag != 168777401) {
                                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.container(WatchCardContainer4.ADAPTER.decode(protoReader));
                                }
                            } else {
                                protoReader.endMessage(beginMessage);
                                return builder.build();
                            }
                        }
                    }

                    @Override // com.squareup.wire.ProtoAdapter
                    /* renamed from: b */
                    public void encode(ProtoWriter protoWriter, WatchCardContainer3 watchCardContainer3) {
                        WatchCardContainer4 watchCardContainer4 = watchCardContainer3.container;
                        if (watchCardContainer4 != null) {
                            WatchCardContainer4.ADAPTER.encodeWithTag(protoWriter, 168777401, watchCardContainer4);
                        }
                        protoWriter.writeBytes(watchCardContainer3.unknownFields());
                    }

                    @Override // com.squareup.wire.ProtoAdapter
                    /* renamed from: c */
                    public int encodedSize(WatchCardContainer3 watchCardContainer3) {
                        int i;
                        WatchCardContainer4 watchCardContainer4 = watchCardContainer3.container;
                        if (watchCardContainer4 != null) {
                            i = WatchCardContainer4.ADAPTER.encodedSizeWithTag(168777401, watchCardContainer4);
                        } else {
                            i = 0;
                        }
                        return i + watchCardContainer3.unknownFields().size();
                    }

                    @Override // com.squareup.wire.ProtoAdapter
                    /* renamed from: d */
                    public WatchCardContainer3 redact(WatchCardContainer3 watchCardContainer3) {
                        Builder newBuilder = watchCardContainer3.newBuilder();
                        WatchCardContainer4 watchCardContainer4 = newBuilder.container;
                        if (watchCardContainer4 != null) {
                            newBuilder.container = WatchCardContainer4.ADAPTER.redact(watchCardContainer4);
                        }
                        newBuilder.clearUnknownFields();
                        return newBuilder.build();
                    }
                }

                public WatchCardContainer3(WatchCardContainer4 watchCardContainer4) {
                    this(watchCardContainer4, ByteString.EMPTY);
                }

                public boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof WatchCardContainer3)) {
                        return false;
                    }
                    WatchCardContainer3 watchCardContainer3 = (WatchCardContainer3) obj;
                    if (unknownFields().equals(watchCardContainer3.unknownFields()) && Internal.equals(this.container, watchCardContainer3.container)) {
                        return true;
                    }
                    return false;
                }

                public int hashCode() {
                    int i;
                    int i2 = this.hashCode;
                    if (i2 == 0) {
                        int hashCode = unknownFields().hashCode() * 37;
                        WatchCardContainer4 watchCardContainer4 = this.container;
                        if (watchCardContainer4 != null) {
                            i = watchCardContainer4.hashCode();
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
                    if (this.container != null) {
                        sb.append(", container=");
                        sb.append(this.container);
                    }
                    StringBuilder replace = sb.replace(0, 2, "WatchCardContainer3{");
                    replace.append('}');
                    return replace.toString();
                }

                public WatchCardContainer3(WatchCardContainer4 watchCardContainer4, ByteString byteString) {
                    super(ADAPTER, byteString);
                    this.container = watchCardContainer4;
                }

                @Override // com.squareup.wire.Message
                public Builder newBuilder() {
                    Builder builder = new Builder();
                    builder.container = this.container;
                    builder.addUnknownFields(unknownFields());
                    return builder;
                }
            }

            /* loaded from: classes5.dex */
            public static final class a extends ProtoAdapter {
                public a() {
                    super(FieldEncoding.LENGTH_DELIMITED, WatchCardContainer2.class);
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: a */
                public WatchCardContainer2 decode(ProtoReader protoReader) {
                    Builder builder = new Builder();
                    long beginMessage = protoReader.beginMessage();
                    while (true) {
                        int nextTag = protoReader.nextTag();
                        if (nextTag != -1) {
                            if (nextTag != 1) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.container(WatchCardContainer3.ADAPTER.decode(protoReader));
                            }
                        } else {
                            protoReader.endMessage(beginMessage);
                            return builder.build();
                        }
                    }
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: b */
                public void encode(ProtoWriter protoWriter, WatchCardContainer2 watchCardContainer2) {
                    WatchCardContainer3 watchCardContainer3 = watchCardContainer2.container;
                    if (watchCardContainer3 != null) {
                        WatchCardContainer3.ADAPTER.encodeWithTag(protoWriter, 1, watchCardContainer3);
                    }
                    protoWriter.writeBytes(watchCardContainer2.unknownFields());
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: c */
                public int encodedSize(WatchCardContainer2 watchCardContainer2) {
                    int i;
                    WatchCardContainer3 watchCardContainer3 = watchCardContainer2.container;
                    if (watchCardContainer3 != null) {
                        i = WatchCardContainer3.ADAPTER.encodedSizeWithTag(1, watchCardContainer3);
                    } else {
                        i = 0;
                    }
                    return i + watchCardContainer2.unknownFields().size();
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: d */
                public WatchCardContainer2 redact(WatchCardContainer2 watchCardContainer2) {
                    Builder newBuilder = watchCardContainer2.newBuilder();
                    WatchCardContainer3 watchCardContainer3 = newBuilder.container;
                    if (watchCardContainer3 != null) {
                        newBuilder.container = WatchCardContainer3.ADAPTER.redact(watchCardContainer3);
                    }
                    newBuilder.clearUnknownFields();
                    return newBuilder.build();
                }
            }

            public WatchCardContainer2(WatchCardContainer3 watchCardContainer3) {
                this(watchCardContainer3, ByteString.EMPTY);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof WatchCardContainer2)) {
                    return false;
                }
                WatchCardContainer2 watchCardContainer2 = (WatchCardContainer2) obj;
                if (unknownFields().equals(watchCardContainer2.unknownFields()) && Internal.equals(this.container, watchCardContainer2.container)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                int i;
                int i2 = this.hashCode;
                if (i2 == 0) {
                    int hashCode = unknownFields().hashCode() * 37;
                    WatchCardContainer3 watchCardContainer3 = this.container;
                    if (watchCardContainer3 != null) {
                        i = watchCardContainer3.hashCode();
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
                if (this.container != null) {
                    sb.append(", container=");
                    sb.append(this.container);
                }
                StringBuilder replace = sb.replace(0, 2, "WatchCardContainer2{");
                replace.append('}');
                return replace.toString();
            }

            public WatchCardContainer2(WatchCardContainer3 watchCardContainer3, ByteString byteString) {
                super(ADAPTER, byteString);
                this.container = watchCardContainer3;
            }

            @Override // com.squareup.wire.Message
            public Builder newBuilder() {
                Builder builder = new Builder();
                builder.container = this.container;
                builder.addUnknownFields(unknownFields());
                return builder;
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, WatchCardSectionRenderer.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public WatchCardSectionRenderer decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 172660663) {
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.container(WatchCardContainer2.ADAPTER.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, WatchCardSectionRenderer watchCardSectionRenderer) {
                WatchCardContainer2 watchCardContainer2 = watchCardSectionRenderer.container;
                if (watchCardContainer2 != null) {
                    WatchCardContainer2.ADAPTER.encodeWithTag(protoWriter, 172660663, watchCardContainer2);
                }
                protoWriter.writeBytes(watchCardSectionRenderer.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(WatchCardSectionRenderer watchCardSectionRenderer) {
                int i;
                WatchCardContainer2 watchCardContainer2 = watchCardSectionRenderer.container;
                if (watchCardContainer2 != null) {
                    i = WatchCardContainer2.ADAPTER.encodedSizeWithTag(172660663, watchCardContainer2);
                } else {
                    i = 0;
                }
                return i + watchCardSectionRenderer.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public WatchCardSectionRenderer redact(WatchCardSectionRenderer watchCardSectionRenderer) {
                Builder newBuilder = watchCardSectionRenderer.newBuilder();
                WatchCardContainer2 watchCardContainer2 = newBuilder.container;
                if (watchCardContainer2 != null) {
                    newBuilder.container = WatchCardContainer2.ADAPTER.redact(watchCardContainer2);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public WatchCardSectionRenderer(WatchCardContainer2 watchCardContainer2) {
            this(watchCardContainer2, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof WatchCardSectionRenderer)) {
                return false;
            }
            WatchCardSectionRenderer watchCardSectionRenderer = (WatchCardSectionRenderer) obj;
            if (unknownFields().equals(watchCardSectionRenderer.unknownFields()) && Internal.equals(this.container, watchCardSectionRenderer.container)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                WatchCardContainer2 watchCardContainer2 = this.container;
                if (watchCardContainer2 != null) {
                    i = watchCardContainer2.hashCode();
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
            if (this.container != null) {
                sb.append(", container=");
                sb.append(this.container);
            }
            StringBuilder replace = sb.replace(0, 2, "WatchCardSectionRenderer{");
            replace.append('}');
            return replace.toString();
        }

        public WatchCardSectionRenderer(WatchCardContainer2 watchCardContainer2, ByteString byteString) {
            super(ADAPTER, byteString);
            this.container = watchCardContainer2;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.container = this.container;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ContentItem.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ContentItem decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 50794305:
                            builder.channel(ChannelV3.ADAPTER.decode(protoReader));
                            break;
                        case 53170873:
                            builder.videoWithList(VideoWithList.ADAPTER.decode(protoReader));
                            break;
                        case 55504968:
                            builder.what(What.ADAPTER.decode(protoReader));
                            break;
                        case 88962895:
                            builder.horizontalListRenderer(HorizontalCardListRenderer.ADAPTER.decode(protoReader));
                            break;
                        case 88967868:
                            builder.suggestion(Suggestion.ADAPTER.decode(protoReader));
                            break;
                        case 120168182:
                            builder.shelfItem(Video.ADAPTER.decode(protoReader));
                            break;
                        case 153515154:
                            builder.videoContainer(WatchCardSectionRenderer.ADAPTER.decode(protoReader));
                            break;
                        case 264467886:
                            builder.video(WatchCardCompatRenderer.ADAPTER.decode(protoReader));
                            break;
                        default:
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ContentItem contentItem) {
            WatchCardSectionRenderer watchCardSectionRenderer = contentItem.videoContainer;
            if (watchCardSectionRenderer != null) {
                WatchCardSectionRenderer.ADAPTER.encodeWithTag(protoWriter, 153515154, watchCardSectionRenderer);
            }
            ChannelV3 channelV3 = contentItem.channel;
            if (channelV3 != null) {
                ChannelV3.ADAPTER.encodeWithTag(protoWriter, 50794305, channelV3);
            }
            VideoWithList videoWithList = contentItem.videoWithList;
            if (videoWithList != null) {
                VideoWithList.ADAPTER.encodeWithTag(protoWriter, 53170873, videoWithList);
            }
            What what = contentItem.what;
            if (what != null) {
                What.ADAPTER.encodeWithTag(protoWriter, 55504968, what);
            }
            HorizontalCardListRenderer horizontalCardListRenderer = contentItem.horizontalListRenderer;
            if (horizontalCardListRenderer != null) {
                HorizontalCardListRenderer.ADAPTER.encodeWithTag(protoWriter, 88962895, horizontalCardListRenderer);
            }
            WatchCardCompatRenderer watchCardCompatRenderer = contentItem.video;
            if (watchCardCompatRenderer != null) {
                WatchCardCompatRenderer.ADAPTER.encodeWithTag(protoWriter, 264467886, watchCardCompatRenderer);
            }
            Suggestion suggestion = contentItem.suggestion;
            if (suggestion != null) {
                Suggestion.ADAPTER.encodeWithTag(protoWriter, 88967868, suggestion);
            }
            Video video = contentItem.shelfItem;
            if (video != null) {
                Video.ADAPTER.encodeWithTag(protoWriter, 120168182, video);
            }
            protoWriter.writeBytes(contentItem.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ContentItem contentItem) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            WatchCardSectionRenderer watchCardSectionRenderer = contentItem.videoContainer;
            int i8 = 0;
            if (watchCardSectionRenderer != null) {
                i = WatchCardSectionRenderer.ADAPTER.encodedSizeWithTag(153515154, watchCardSectionRenderer);
            } else {
                i = 0;
            }
            ChannelV3 channelV3 = contentItem.channel;
            if (channelV3 != null) {
                i2 = ChannelV3.ADAPTER.encodedSizeWithTag(50794305, channelV3);
            } else {
                i2 = 0;
            }
            int i9 = i + i2;
            VideoWithList videoWithList = contentItem.videoWithList;
            if (videoWithList != null) {
                i3 = VideoWithList.ADAPTER.encodedSizeWithTag(53170873, videoWithList);
            } else {
                i3 = 0;
            }
            int i10 = i9 + i3;
            What what = contentItem.what;
            if (what != null) {
                i4 = What.ADAPTER.encodedSizeWithTag(55504968, what);
            } else {
                i4 = 0;
            }
            int i11 = i10 + i4;
            HorizontalCardListRenderer horizontalCardListRenderer = contentItem.horizontalListRenderer;
            if (horizontalCardListRenderer != null) {
                i5 = HorizontalCardListRenderer.ADAPTER.encodedSizeWithTag(88962895, horizontalCardListRenderer);
            } else {
                i5 = 0;
            }
            int i12 = i11 + i5;
            WatchCardCompatRenderer watchCardCompatRenderer = contentItem.video;
            if (watchCardCompatRenderer != null) {
                i6 = WatchCardCompatRenderer.ADAPTER.encodedSizeWithTag(264467886, watchCardCompatRenderer);
            } else {
                i6 = 0;
            }
            int i13 = i12 + i6;
            Suggestion suggestion = contentItem.suggestion;
            if (suggestion != null) {
                i7 = Suggestion.ADAPTER.encodedSizeWithTag(88967868, suggestion);
            } else {
                i7 = 0;
            }
            int i14 = i13 + i7;
            Video video = contentItem.shelfItem;
            if (video != null) {
                i8 = Video.ADAPTER.encodedSizeWithTag(120168182, video);
            }
            return i14 + i8 + contentItem.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ContentItem redact(ContentItem contentItem) {
            Builder newBuilder = contentItem.newBuilder();
            WatchCardSectionRenderer watchCardSectionRenderer = newBuilder.videoContainer;
            if (watchCardSectionRenderer != null) {
                newBuilder.videoContainer = WatchCardSectionRenderer.ADAPTER.redact(watchCardSectionRenderer);
            }
            ChannelV3 channelV3 = newBuilder.channel;
            if (channelV3 != null) {
                newBuilder.channel = ChannelV3.ADAPTER.redact(channelV3);
            }
            VideoWithList videoWithList = newBuilder.videoWithList;
            if (videoWithList != null) {
                newBuilder.videoWithList = VideoWithList.ADAPTER.redact(videoWithList);
            }
            What what = newBuilder.what;
            if (what != null) {
                newBuilder.what = What.ADAPTER.redact(what);
            }
            HorizontalCardListRenderer horizontalCardListRenderer = newBuilder.horizontalListRenderer;
            if (horizontalCardListRenderer != null) {
                newBuilder.horizontalListRenderer = HorizontalCardListRenderer.ADAPTER.redact(horizontalCardListRenderer);
            }
            WatchCardCompatRenderer watchCardCompatRenderer = newBuilder.video;
            if (watchCardCompatRenderer != null) {
                newBuilder.video = WatchCardCompatRenderer.ADAPTER.redact(watchCardCompatRenderer);
            }
            Suggestion suggestion = newBuilder.suggestion;
            if (suggestion != null) {
                newBuilder.suggestion = Suggestion.ADAPTER.redact(suggestion);
            }
            Video video = newBuilder.shelfItem;
            if (video != null) {
                newBuilder.shelfItem = Video.ADAPTER.redact(video);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ContentItem(WatchCardSectionRenderer watchCardSectionRenderer, ChannelV3 channelV3, VideoWithList videoWithList, What what, HorizontalCardListRenderer horizontalCardListRenderer, WatchCardCompatRenderer watchCardCompatRenderer, Suggestion suggestion, Video video) {
        this(watchCardSectionRenderer, channelV3, videoWithList, what, horizontalCardListRenderer, watchCardCompatRenderer, suggestion, video, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContentItem)) {
            return false;
        }
        ContentItem contentItem = (ContentItem) obj;
        if (unknownFields().equals(contentItem.unknownFields()) && Internal.equals(this.videoContainer, contentItem.videoContainer) && Internal.equals(this.channel, contentItem.channel) && Internal.equals(this.videoWithList, contentItem.videoWithList) && Internal.equals(this.what, contentItem.what) && Internal.equals(this.horizontalListRenderer, contentItem.horizontalListRenderer) && Internal.equals(this.video, contentItem.video) && Internal.equals(this.suggestion, contentItem.suggestion) && Internal.equals(this.shelfItem, contentItem.shelfItem)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = this.hashCode;
        if (i8 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            WatchCardSectionRenderer watchCardSectionRenderer = this.videoContainer;
            int i9 = 0;
            if (watchCardSectionRenderer != null) {
                i = watchCardSectionRenderer.hashCode();
            } else {
                i = 0;
            }
            int i10 = (hashCode + i) * 37;
            ChannelV3 channelV3 = this.channel;
            if (channelV3 != null) {
                i2 = channelV3.hashCode();
            } else {
                i2 = 0;
            }
            int i11 = (i10 + i2) * 37;
            VideoWithList videoWithList = this.videoWithList;
            if (videoWithList != null) {
                i3 = videoWithList.hashCode();
            } else {
                i3 = 0;
            }
            int i12 = (i11 + i3) * 37;
            What what = this.what;
            if (what != null) {
                i4 = what.hashCode();
            } else {
                i4 = 0;
            }
            int i13 = (i12 + i4) * 37;
            HorizontalCardListRenderer horizontalCardListRenderer = this.horizontalListRenderer;
            if (horizontalCardListRenderer != null) {
                i5 = horizontalCardListRenderer.hashCode();
            } else {
                i5 = 0;
            }
            int i14 = (i13 + i5) * 37;
            WatchCardCompatRenderer watchCardCompatRenderer = this.video;
            if (watchCardCompatRenderer != null) {
                i6 = watchCardCompatRenderer.hashCode();
            } else {
                i6 = 0;
            }
            int i15 = (i14 + i6) * 37;
            Suggestion suggestion = this.suggestion;
            if (suggestion != null) {
                i7 = suggestion.hashCode();
            } else {
                i7 = 0;
            }
            int i16 = (i15 + i7) * 37;
            Video video = this.shelfItem;
            if (video != null) {
                i9 = video.hashCode();
            }
            int i17 = i16 + i9;
            this.hashCode = i17;
            return i17;
        }
        return i8;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.videoContainer != null) {
            sb.append(", videoContainer=");
            sb.append(this.videoContainer);
        }
        if (this.channel != null) {
            sb.append(", channel=");
            sb.append(this.channel);
        }
        if (this.videoWithList != null) {
            sb.append(", videoWithList=");
            sb.append(this.videoWithList);
        }
        if (this.what != null) {
            sb.append(", what=");
            sb.append(this.what);
        }
        if (this.horizontalListRenderer != null) {
            sb.append(", horizontalListRenderer=");
            sb.append(this.horizontalListRenderer);
        }
        if (this.video != null) {
            sb.append(", video=");
            sb.append(this.video);
        }
        if (this.suggestion != null) {
            sb.append(", suggestion=");
            sb.append(this.suggestion);
        }
        if (this.shelfItem != null) {
            sb.append(", shelfItem=");
            sb.append(this.shelfItem);
        }
        StringBuilder replace = sb.replace(0, 2, "ContentItem{");
        replace.append('}');
        return replace.toString();
    }

    public ContentItem(WatchCardSectionRenderer watchCardSectionRenderer, ChannelV3 channelV3, VideoWithList videoWithList, What what, HorizontalCardListRenderer horizontalCardListRenderer, WatchCardCompatRenderer watchCardCompatRenderer, Suggestion suggestion, Video video, ByteString byteString) {
        super(ADAPTER, byteString);
        this.videoContainer = watchCardSectionRenderer;
        this.channel = channelV3;
        this.videoWithList = videoWithList;
        this.what = what;
        this.horizontalListRenderer = horizontalCardListRenderer;
        this.video = watchCardCompatRenderer;
        this.suggestion = suggestion;
        this.shelfItem = video;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.videoContainer = this.videoContainer;
        builder.channel = this.channel;
        builder.videoWithList = this.videoWithList;
        builder.what = this.what;
        builder.horizontalListRenderer = this.horizontalListRenderer;
        builder.video = this.video;
        builder.suggestion = this.suggestion;
        builder.shelfItem = this.shelfItem;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
