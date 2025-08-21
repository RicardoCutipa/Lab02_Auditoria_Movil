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
public final class ChannelHeaderRender extends Message<ChannelHeaderRender, Builder> {
    public static final ProtoAdapter<ChannelHeaderRender> ADAPTER = new a();
    public static final String DEFAULT_CHANNELID = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ThumbnailRender#ADAPTER", tag = 55)
    public final ThumbnailRender avatar;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 25)
    public final Thumbnail banner;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String channelId;
    @WireField(adapter = "com.youtube.proto.EndpointRender#ADAPTER", tag = 7)
    public final EndpointRender endpoint;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 22)
    public final TextContainer subscribeCount;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String title;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelHeaderRender, Builder> {
        public ThumbnailRender avatar;
        public Thumbnail banner;
        public String channelId;
        public EndpointRender endpoint;
        public TextContainer subscribeCount;
        public String title;

        public Builder avatar(ThumbnailRender thumbnailRender) {
            this.avatar = thumbnailRender;
            return this;
        }

        public Builder banner(Thumbnail thumbnail) {
            this.banner = thumbnail;
            return this;
        }

        public Builder channelId(String str) {
            this.channelId = str;
            return this;
        }

        public Builder endpoint(EndpointRender endpointRender) {
            this.endpoint = endpointRender;
            return this;
        }

        public Builder subscribeCount(TextContainer textContainer) {
            this.subscribeCount = textContainer;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelHeaderRender build() {
            return new ChannelHeaderRender(this.channelId, this.title, this.endpoint, this.banner, this.subscribeCount, this.avatar, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelHeaderRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelHeaderRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 5) {
                        if (nextTag != 6) {
                            if (nextTag != 7) {
                                if (nextTag != 22) {
                                    if (nextTag != 25) {
                                        if (nextTag != 55) {
                                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        } else {
                                            builder.avatar(ThumbnailRender.ADAPTER.decode(protoReader));
                                        }
                                    } else {
                                        builder.banner(Thumbnail.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.subscribeCount(TextContainer.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.endpoint(EndpointRender.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.channelId(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ChannelHeaderRender channelHeaderRender) {
            String str = channelHeaderRender.channelId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, str);
            }
            String str2 = channelHeaderRender.title;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, str2);
            }
            EndpointRender endpointRender = channelHeaderRender.endpoint;
            if (endpointRender != null) {
                EndpointRender.ADAPTER.encodeWithTag(protoWriter, 7, endpointRender);
            }
            Thumbnail thumbnail = channelHeaderRender.banner;
            if (thumbnail != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 25, thumbnail);
            }
            TextContainer textContainer = channelHeaderRender.subscribeCount;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 22, textContainer);
            }
            ThumbnailRender thumbnailRender = channelHeaderRender.avatar;
            if (thumbnailRender != null) {
                ThumbnailRender.ADAPTER.encodeWithTag(protoWriter, 55, thumbnailRender);
            }
            protoWriter.writeBytes(channelHeaderRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelHeaderRender channelHeaderRender) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            String str = channelHeaderRender.channelId;
            int i6 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(5, str);
            } else {
                i = 0;
            }
            String str2 = channelHeaderRender.title;
            if (str2 != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(6, str2);
            } else {
                i2 = 0;
            }
            int i7 = i + i2;
            EndpointRender endpointRender = channelHeaderRender.endpoint;
            if (endpointRender != null) {
                i3 = EndpointRender.ADAPTER.encodedSizeWithTag(7, endpointRender);
            } else {
                i3 = 0;
            }
            int i8 = i7 + i3;
            Thumbnail thumbnail = channelHeaderRender.banner;
            if (thumbnail != null) {
                i4 = Thumbnail.ADAPTER.encodedSizeWithTag(25, thumbnail);
            } else {
                i4 = 0;
            }
            int i9 = i8 + i4;
            TextContainer textContainer = channelHeaderRender.subscribeCount;
            if (textContainer != null) {
                i5 = TextContainer.ADAPTER.encodedSizeWithTag(22, textContainer);
            } else {
                i5 = 0;
            }
            int i10 = i9 + i5;
            ThumbnailRender thumbnailRender = channelHeaderRender.avatar;
            if (thumbnailRender != null) {
                i6 = ThumbnailRender.ADAPTER.encodedSizeWithTag(55, thumbnailRender);
            }
            return i10 + i6 + channelHeaderRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelHeaderRender redact(ChannelHeaderRender channelHeaderRender) {
            Builder newBuilder = channelHeaderRender.newBuilder();
            EndpointRender endpointRender = newBuilder.endpoint;
            if (endpointRender != null) {
                newBuilder.endpoint = EndpointRender.ADAPTER.redact(endpointRender);
            }
            Thumbnail thumbnail = newBuilder.banner;
            if (thumbnail != null) {
                newBuilder.banner = Thumbnail.ADAPTER.redact(thumbnail);
            }
            TextContainer textContainer = newBuilder.subscribeCount;
            if (textContainer != null) {
                newBuilder.subscribeCount = TextContainer.ADAPTER.redact(textContainer);
            }
            ThumbnailRender thumbnailRender = newBuilder.avatar;
            if (thumbnailRender != null) {
                newBuilder.avatar = ThumbnailRender.ADAPTER.redact(thumbnailRender);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelHeaderRender(String str, String str2, EndpointRender endpointRender, Thumbnail thumbnail, TextContainer textContainer, ThumbnailRender thumbnailRender) {
        this(str, str2, endpointRender, thumbnail, textContainer, thumbnailRender, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelHeaderRender)) {
            return false;
        }
        ChannelHeaderRender channelHeaderRender = (ChannelHeaderRender) obj;
        if (unknownFields().equals(channelHeaderRender.unknownFields()) && Internal.equals(this.channelId, channelHeaderRender.channelId) && Internal.equals(this.title, channelHeaderRender.title) && Internal.equals(this.endpoint, channelHeaderRender.endpoint) && Internal.equals(this.banner, channelHeaderRender.banner) && Internal.equals(this.subscribeCount, channelHeaderRender.subscribeCount) && Internal.equals(this.avatar, channelHeaderRender.avatar)) {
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
        int i6 = this.hashCode;
        if (i6 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.channelId;
            int i7 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i8 = (hashCode + i) * 37;
            String str2 = this.title;
            if (str2 != null) {
                i2 = str2.hashCode();
            } else {
                i2 = 0;
            }
            int i9 = (i8 + i2) * 37;
            EndpointRender endpointRender = this.endpoint;
            if (endpointRender != null) {
                i3 = endpointRender.hashCode();
            } else {
                i3 = 0;
            }
            int i10 = (i9 + i3) * 37;
            Thumbnail thumbnail = this.banner;
            if (thumbnail != null) {
                i4 = thumbnail.hashCode();
            } else {
                i4 = 0;
            }
            int i11 = (i10 + i4) * 37;
            TextContainer textContainer = this.subscribeCount;
            if (textContainer != null) {
                i5 = textContainer.hashCode();
            } else {
                i5 = 0;
            }
            int i12 = (i11 + i5) * 37;
            ThumbnailRender thumbnailRender = this.avatar;
            if (thumbnailRender != null) {
                i7 = thumbnailRender.hashCode();
            }
            int i13 = i12 + i7;
            this.hashCode = i13;
            return i13;
        }
        return i6;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.channelId != null) {
            sb.append(", channelId=");
            sb.append(this.channelId);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.endpoint != null) {
            sb.append(", endpoint=");
            sb.append(this.endpoint);
        }
        if (this.banner != null) {
            sb.append(", banner=");
            sb.append(this.banner);
        }
        if (this.subscribeCount != null) {
            sb.append(", subscribeCount=");
            sb.append(this.subscribeCount);
        }
        if (this.avatar != null) {
            sb.append(", avatar=");
            sb.append(this.avatar);
        }
        StringBuilder replace = sb.replace(0, 2, "ChannelHeaderRender{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelHeaderRender(String str, String str2, EndpointRender endpointRender, Thumbnail thumbnail, TextContainer textContainer, ThumbnailRender thumbnailRender, ByteString byteString) {
        super(ADAPTER, byteString);
        this.channelId = str;
        this.title = str2;
        this.endpoint = endpointRender;
        this.banner = thumbnail;
        this.subscribeCount = textContainer;
        this.avatar = thumbnailRender;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.channelId = this.channelId;
        builder.title = this.title;
        builder.endpoint = this.endpoint;
        builder.banner = this.banner;
        builder.subscribeCount = this.subscribeCount;
        builder.avatar = this.avatar;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
