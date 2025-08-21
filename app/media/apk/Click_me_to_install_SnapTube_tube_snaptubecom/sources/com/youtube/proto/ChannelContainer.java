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
public final class ChannelContainer extends Message<ChannelContainer, Builder> {
    public static final ProtoAdapter<ChannelContainer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ChannelContainer$ChannelV4#ADAPTER", tag = 1)
    public final ChannelV4 channel;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelContainer, Builder> {
        public ChannelV4 channel;

        public Builder channel(ChannelV4 channelV4) {
            this.channel = channelV4;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelContainer build() {
            return new ChannelContainer(this.channel, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class ChannelV4 extends Message<ChannelV4, Builder> {
        public static final ProtoAdapter<ChannelV4> ADAPTER = new a();
        public static final String DEFAULT_BYLINE = "";
        public static final String DEFAULT_NAME = "";
        public static final String DEFAULT_SUBSCRIBERS = "";
        public static final String DEFAULT_VIDEOSCOUNT = "";
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
        public final String byline;
        @WireField(adapter = "com.youtube.proto.NavigationEndpointContainer#ADAPTER", tag = 5)
        public final NavigationEndpointContainer endpointContainer;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final String name;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
        public final String subscribers;
        @WireField(adapter = "com.youtube.proto.ChannelContainer$ChannelV4$subscriptionContainer#ADAPTER", tag = 7)
        public final subscriptionContainer subscription;
        @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 1)
        public final Thumbnail thumbnail;
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
        public final String videosCount;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<ChannelV4, Builder> {
            public String byline;
            public NavigationEndpointContainer endpointContainer;
            public String name;
            public String subscribers;
            public subscriptionContainer subscription;
            public Thumbnail thumbnail;
            public String videosCount;

            public Builder byline(String str) {
                this.byline = str;
                return this;
            }

            public Builder endpointContainer(NavigationEndpointContainer navigationEndpointContainer) {
                this.endpointContainer = navigationEndpointContainer;
                return this;
            }

            public Builder name(String str) {
                this.name = str;
                return this;
            }

            public Builder subscribers(String str) {
                this.subscribers = str;
                return this;
            }

            public Builder subscription(subscriptionContainer subscriptioncontainer) {
                this.subscription = subscriptioncontainer;
                return this;
            }

            public Builder thumbnail(Thumbnail thumbnail) {
                this.thumbnail = thumbnail;
                return this;
            }

            public Builder videosCount(String str) {
                this.videosCount = str;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public ChannelV4 build() {
                return new ChannelV4(this.thumbnail, this.name, this.subscribers, this.videosCount, this.endpointContainer, this.subscription, this.byline, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, ChannelV4.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public ChannelV4 decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 1) {
                            if (nextTag != 2) {
                                if (nextTag != 3) {
                                    if (nextTag != 4) {
                                        if (nextTag != 5) {
                                            if (nextTag != 7) {
                                                if (nextTag != 10) {
                                                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                                } else {
                                                    builder.byline(ProtoAdapter.STRING.decode(protoReader));
                                                }
                                            } else {
                                                builder.subscription(subscriptionContainer.ADAPTER.decode(protoReader));
                                            }
                                        } else {
                                            builder.endpointContainer(NavigationEndpointContainer.ADAPTER.decode(protoReader));
                                        }
                                    } else {
                                        builder.videosCount(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.subscribers(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.name(ProtoAdapter.STRING.decode(protoReader));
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
            public void encode(ProtoWriter protoWriter, ChannelV4 channelV4) {
                Thumbnail thumbnail = channelV4.thumbnail;
                if (thumbnail != null) {
                    Thumbnail.ADAPTER.encodeWithTag(protoWriter, 1, thumbnail);
                }
                String str = channelV4.name;
                if (str != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
                }
                String str2 = channelV4.subscribers;
                if (str2 != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, str2);
                }
                String str3 = channelV4.videosCount;
                if (str3 != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, str3);
                }
                NavigationEndpointContainer navigationEndpointContainer = channelV4.endpointContainer;
                if (navigationEndpointContainer != null) {
                    NavigationEndpointContainer.ADAPTER.encodeWithTag(protoWriter, 5, navigationEndpointContainer);
                }
                subscriptionContainer subscriptioncontainer = channelV4.subscription;
                if (subscriptioncontainer != null) {
                    subscriptionContainer.ADAPTER.encodeWithTag(protoWriter, 7, subscriptioncontainer);
                }
                String str4 = channelV4.byline;
                if (str4 != null) {
                    ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, str4);
                }
                protoWriter.writeBytes(channelV4.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(ChannelV4 channelV4) {
                int i;
                int i2;
                int i3;
                int i4;
                int i5;
                int i6;
                Thumbnail thumbnail = channelV4.thumbnail;
                int i7 = 0;
                if (thumbnail != null) {
                    i = Thumbnail.ADAPTER.encodedSizeWithTag(1, thumbnail);
                } else {
                    i = 0;
                }
                String str = channelV4.name;
                if (str != null) {
                    i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
                } else {
                    i2 = 0;
                }
                int i8 = i + i2;
                String str2 = channelV4.subscribers;
                if (str2 != null) {
                    i3 = ProtoAdapter.STRING.encodedSizeWithTag(3, str2);
                } else {
                    i3 = 0;
                }
                int i9 = i8 + i3;
                String str3 = channelV4.videosCount;
                if (str3 != null) {
                    i4 = ProtoAdapter.STRING.encodedSizeWithTag(4, str3);
                } else {
                    i4 = 0;
                }
                int i10 = i9 + i4;
                NavigationEndpointContainer navigationEndpointContainer = channelV4.endpointContainer;
                if (navigationEndpointContainer != null) {
                    i5 = NavigationEndpointContainer.ADAPTER.encodedSizeWithTag(5, navigationEndpointContainer);
                } else {
                    i5 = 0;
                }
                int i11 = i10 + i5;
                subscriptionContainer subscriptioncontainer = channelV4.subscription;
                if (subscriptioncontainer != null) {
                    i6 = subscriptionContainer.ADAPTER.encodedSizeWithTag(7, subscriptioncontainer);
                } else {
                    i6 = 0;
                }
                int i12 = i11 + i6;
                String str4 = channelV4.byline;
                if (str4 != null) {
                    i7 = ProtoAdapter.STRING.encodedSizeWithTag(10, str4);
                }
                return i12 + i7 + channelV4.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public ChannelV4 redact(ChannelV4 channelV4) {
                Builder newBuilder = channelV4.newBuilder();
                Thumbnail thumbnail = newBuilder.thumbnail;
                if (thumbnail != null) {
                    newBuilder.thumbnail = Thumbnail.ADAPTER.redact(thumbnail);
                }
                NavigationEndpointContainer navigationEndpointContainer = newBuilder.endpointContainer;
                if (navigationEndpointContainer != null) {
                    newBuilder.endpointContainer = NavigationEndpointContainer.ADAPTER.redact(navigationEndpointContainer);
                }
                subscriptionContainer subscriptioncontainer = newBuilder.subscription;
                if (subscriptioncontainer != null) {
                    newBuilder.subscription = subscriptionContainer.ADAPTER.redact(subscriptioncontainer);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        /* loaded from: classes5.dex */
        public static final class subscriptionContainer extends Message<subscriptionContainer, Builder> {
            public static final ProtoAdapter<subscriptionContainer> ADAPTER = new a();
            public static final String DEFAULT_TRACKPARAMS = "";
            private static final long serialVersionUID = 0;
            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
            public final String trackParams;

            /* loaded from: classes5.dex */
            public static final class Builder extends Message.Builder<subscriptionContainer, Builder> {
                public String trackParams;

                public Builder trackParams(String str) {
                    this.trackParams = str;
                    return this;
                }

                @Override // com.squareup.wire.Message.Builder
                public subscriptionContainer build() {
                    return new subscriptionContainer(this.trackParams, super.buildUnknownFields());
                }
            }

            /* loaded from: classes5.dex */
            public static final class a extends ProtoAdapter {
                public a() {
                    super(FieldEncoding.LENGTH_DELIMITED, subscriptionContainer.class);
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: a */
                public subscriptionContainer decode(ProtoReader protoReader) {
                    Builder builder = new Builder();
                    long beginMessage = protoReader.beginMessage();
                    while (true) {
                        int nextTag = protoReader.nextTag();
                        if (nextTag != -1) {
                            if (nextTag != 3) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.trackParams(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            protoReader.endMessage(beginMessage);
                            return builder.build();
                        }
                    }
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: b */
                public void encode(ProtoWriter protoWriter, subscriptionContainer subscriptioncontainer) {
                    String str = subscriptioncontainer.trackParams;
                    if (str != null) {
                        ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, str);
                    }
                    protoWriter.writeBytes(subscriptioncontainer.unknownFields());
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: c */
                public int encodedSize(subscriptionContainer subscriptioncontainer) {
                    int i;
                    String str = subscriptioncontainer.trackParams;
                    if (str != null) {
                        i = ProtoAdapter.STRING.encodedSizeWithTag(3, str);
                    } else {
                        i = 0;
                    }
                    return i + subscriptioncontainer.unknownFields().size();
                }

                @Override // com.squareup.wire.ProtoAdapter
                /* renamed from: d */
                public subscriptionContainer redact(subscriptionContainer subscriptioncontainer) {
                    Builder newBuilder = subscriptioncontainer.newBuilder();
                    newBuilder.clearUnknownFields();
                    return newBuilder.build();
                }
            }

            public subscriptionContainer(String str) {
                this(str, ByteString.EMPTY);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof subscriptionContainer)) {
                    return false;
                }
                subscriptionContainer subscriptioncontainer = (subscriptionContainer) obj;
                if (unknownFields().equals(subscriptioncontainer.unknownFields()) && Internal.equals(this.trackParams, subscriptioncontainer.trackParams)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                int i;
                int i2 = this.hashCode;
                if (i2 == 0) {
                    int hashCode = unknownFields().hashCode() * 37;
                    String str = this.trackParams;
                    if (str != null) {
                        i = str.hashCode();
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
                if (this.trackParams != null) {
                    sb.append(", trackParams=");
                    sb.append(this.trackParams);
                }
                StringBuilder replace = sb.replace(0, 2, "subscriptionContainer{");
                replace.append('}');
                return replace.toString();
            }

            public subscriptionContainer(String str, ByteString byteString) {
                super(ADAPTER, byteString);
                this.trackParams = str;
            }

            @Override // com.squareup.wire.Message
            public Builder newBuilder() {
                Builder builder = new Builder();
                builder.trackParams = this.trackParams;
                builder.addUnknownFields(unknownFields());
                return builder;
            }
        }

        public ChannelV4(Thumbnail thumbnail, String str, String str2, String str3, NavigationEndpointContainer navigationEndpointContainer, subscriptionContainer subscriptioncontainer, String str4) {
            this(thumbnail, str, str2, str3, navigationEndpointContainer, subscriptioncontainer, str4, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ChannelV4)) {
                return false;
            }
            ChannelV4 channelV4 = (ChannelV4) obj;
            if (unknownFields().equals(channelV4.unknownFields()) && Internal.equals(this.thumbnail, channelV4.thumbnail) && Internal.equals(this.name, channelV4.name) && Internal.equals(this.subscribers, channelV4.subscribers) && Internal.equals(this.videosCount, channelV4.videosCount) && Internal.equals(this.endpointContainer, channelV4.endpointContainer) && Internal.equals(this.subscription, channelV4.subscription) && Internal.equals(this.byline, channelV4.byline)) {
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
            int i7 = this.hashCode;
            if (i7 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                Thumbnail thumbnail = this.thumbnail;
                int i8 = 0;
                if (thumbnail != null) {
                    i = thumbnail.hashCode();
                } else {
                    i = 0;
                }
                int i9 = (hashCode + i) * 37;
                String str = this.name;
                if (str != null) {
                    i2 = str.hashCode();
                } else {
                    i2 = 0;
                }
                int i10 = (i9 + i2) * 37;
                String str2 = this.subscribers;
                if (str2 != null) {
                    i3 = str2.hashCode();
                } else {
                    i3 = 0;
                }
                int i11 = (i10 + i3) * 37;
                String str3 = this.videosCount;
                if (str3 != null) {
                    i4 = str3.hashCode();
                } else {
                    i4 = 0;
                }
                int i12 = (i11 + i4) * 37;
                NavigationEndpointContainer navigationEndpointContainer = this.endpointContainer;
                if (navigationEndpointContainer != null) {
                    i5 = navigationEndpointContainer.hashCode();
                } else {
                    i5 = 0;
                }
                int i13 = (i12 + i5) * 37;
                subscriptionContainer subscriptioncontainer = this.subscription;
                if (subscriptioncontainer != null) {
                    i6 = subscriptioncontainer.hashCode();
                } else {
                    i6 = 0;
                }
                int i14 = (i13 + i6) * 37;
                String str4 = this.byline;
                if (str4 != null) {
                    i8 = str4.hashCode();
                }
                int i15 = i14 + i8;
                this.hashCode = i15;
                return i15;
            }
            return i7;
        }

        @Override // com.squareup.wire.Message
        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.thumbnail != null) {
                sb.append(", thumbnail=");
                sb.append(this.thumbnail);
            }
            if (this.name != null) {
                sb.append(", name=");
                sb.append(this.name);
            }
            if (this.subscribers != null) {
                sb.append(", subscribers=");
                sb.append(this.subscribers);
            }
            if (this.videosCount != null) {
                sb.append(", videosCount=");
                sb.append(this.videosCount);
            }
            if (this.endpointContainer != null) {
                sb.append(", endpointContainer=");
                sb.append(this.endpointContainer);
            }
            if (this.subscription != null) {
                sb.append(", subscription=");
                sb.append(this.subscription);
            }
            if (this.byline != null) {
                sb.append(", byline=");
                sb.append(this.byline);
            }
            StringBuilder replace = sb.replace(0, 2, "ChannelV4{");
            replace.append('}');
            return replace.toString();
        }

        public ChannelV4(Thumbnail thumbnail, String str, String str2, String str3, NavigationEndpointContainer navigationEndpointContainer, subscriptionContainer subscriptioncontainer, String str4, ByteString byteString) {
            super(ADAPTER, byteString);
            this.thumbnail = thumbnail;
            this.name = str;
            this.subscribers = str2;
            this.videosCount = str3;
            this.endpointContainer = navigationEndpointContainer;
            this.subscription = subscriptioncontainer;
            this.byline = str4;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.thumbnail = this.thumbnail;
            builder.name = this.name;
            builder.subscribers = this.subscribers;
            builder.videosCount = this.videosCount;
            builder.endpointContainer = this.endpointContainer;
            builder.subscription = this.subscription;
            builder.byline = this.byline;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelContainer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelContainer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.channel(ChannelV4.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ChannelContainer channelContainer) {
            ChannelV4 channelV4 = channelContainer.channel;
            if (channelV4 != null) {
                ChannelV4.ADAPTER.encodeWithTag(protoWriter, 1, channelV4);
            }
            protoWriter.writeBytes(channelContainer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelContainer channelContainer) {
            int i;
            ChannelV4 channelV4 = channelContainer.channel;
            if (channelV4 != null) {
                i = ChannelV4.ADAPTER.encodedSizeWithTag(1, channelV4);
            } else {
                i = 0;
            }
            return i + channelContainer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelContainer redact(ChannelContainer channelContainer) {
            Builder newBuilder = channelContainer.newBuilder();
            ChannelV4 channelV4 = newBuilder.channel;
            if (channelV4 != null) {
                newBuilder.channel = ChannelV4.ADAPTER.redact(channelV4);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelContainer(ChannelV4 channelV4) {
        this(channelV4, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelContainer)) {
            return false;
        }
        ChannelContainer channelContainer = (ChannelContainer) obj;
        if (unknownFields().equals(channelContainer.unknownFields()) && Internal.equals(this.channel, channelContainer.channel)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            ChannelV4 channelV4 = this.channel;
            if (channelV4 != null) {
                i = channelV4.hashCode();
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
        if (this.channel != null) {
            sb.append(", channel=");
            sb.append(this.channel);
        }
        StringBuilder replace = sb.replace(0, 2, "ChannelContainer{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelContainer(ChannelV4 channelV4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.channel = channelV4;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.channel = this.channel;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
