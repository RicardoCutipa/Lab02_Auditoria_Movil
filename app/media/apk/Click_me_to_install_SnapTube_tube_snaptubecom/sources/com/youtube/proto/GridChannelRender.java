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
public final class GridChannelRender extends Message<GridChannelRender, Builder> {
    public static final ProtoAdapter<GridChannelRender> ADAPTER = new a();
    public static final String DEFAULT_CHANNELID = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String channelId;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 5)
    public final TextContainer subscriberCountText;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 2)
    public final Thumbnail thumbnail;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 9)
    public final TextContainer title;
    @WireField(adapter = "com.youtube.proto.TextsContainer#ADAPTER", tag = 4)
    public final TextsContainer videoCountText;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<GridChannelRender, Builder> {
        public String channelId;
        public TextContainer subscriberCountText;
        public Thumbnail thumbnail;
        public TextContainer title;
        public TextsContainer videoCountText;

        public Builder channelId(String str) {
            this.channelId = str;
            return this;
        }

        public Builder subscriberCountText(TextContainer textContainer) {
            this.subscriberCountText = textContainer;
            return this;
        }

        public Builder thumbnail(Thumbnail thumbnail) {
            this.thumbnail = thumbnail;
            return this;
        }

        public Builder title(TextContainer textContainer) {
            this.title = textContainer;
            return this;
        }

        public Builder videoCountText(TextsContainer textsContainer) {
            this.videoCountText = textsContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public GridChannelRender build() {
            return new GridChannelRender(this.channelId, this.thumbnail, this.videoCountText, this.subscriberCountText, this.title, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, GridChannelRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public GridChannelRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 4) {
                                if (nextTag != 5) {
                                    if (nextTag != 9) {
                                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.title(TextContainer.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.subscriberCountText(TextContainer.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.videoCountText(TextsContainer.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.thumbnail(Thumbnail.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GridChannelRender gridChannelRender) {
            String str = gridChannelRender.channelId;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            Thumbnail thumbnail = gridChannelRender.thumbnail;
            if (thumbnail != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 2, thumbnail);
            }
            TextsContainer textsContainer = gridChannelRender.videoCountText;
            if (textsContainer != null) {
                TextsContainer.ADAPTER.encodeWithTag(protoWriter, 4, textsContainer);
            }
            TextContainer textContainer = gridChannelRender.subscriberCountText;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 5, textContainer);
            }
            TextContainer textContainer2 = gridChannelRender.title;
            if (textContainer2 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 9, textContainer2);
            }
            protoWriter.writeBytes(gridChannelRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(GridChannelRender gridChannelRender) {
            int i;
            int i2;
            int i3;
            int i4;
            String str = gridChannelRender.channelId;
            int i5 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(1, str);
            } else {
                i = 0;
            }
            Thumbnail thumbnail = gridChannelRender.thumbnail;
            if (thumbnail != null) {
                i2 = Thumbnail.ADAPTER.encodedSizeWithTag(2, thumbnail);
            } else {
                i2 = 0;
            }
            int i6 = i + i2;
            TextsContainer textsContainer = gridChannelRender.videoCountText;
            if (textsContainer != null) {
                i3 = TextsContainer.ADAPTER.encodedSizeWithTag(4, textsContainer);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            TextContainer textContainer = gridChannelRender.subscriberCountText;
            if (textContainer != null) {
                i4 = TextContainer.ADAPTER.encodedSizeWithTag(5, textContainer);
            } else {
                i4 = 0;
            }
            int i8 = i7 + i4;
            TextContainer textContainer2 = gridChannelRender.title;
            if (textContainer2 != null) {
                i5 = TextContainer.ADAPTER.encodedSizeWithTag(9, textContainer2);
            }
            return i8 + i5 + gridChannelRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public GridChannelRender redact(GridChannelRender gridChannelRender) {
            Builder newBuilder = gridChannelRender.newBuilder();
            Thumbnail thumbnail = newBuilder.thumbnail;
            if (thumbnail != null) {
                newBuilder.thumbnail = Thumbnail.ADAPTER.redact(thumbnail);
            }
            TextsContainer textsContainer = newBuilder.videoCountText;
            if (textsContainer != null) {
                newBuilder.videoCountText = TextsContainer.ADAPTER.redact(textsContainer);
            }
            TextContainer textContainer = newBuilder.subscriberCountText;
            if (textContainer != null) {
                newBuilder.subscriberCountText = TextContainer.ADAPTER.redact(textContainer);
            }
            TextContainer textContainer2 = newBuilder.title;
            if (textContainer2 != null) {
                newBuilder.title = TextContainer.ADAPTER.redact(textContainer2);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public GridChannelRender(String str, Thumbnail thumbnail, TextsContainer textsContainer, TextContainer textContainer, TextContainer textContainer2) {
        this(str, thumbnail, textsContainer, textContainer, textContainer2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GridChannelRender)) {
            return false;
        }
        GridChannelRender gridChannelRender = (GridChannelRender) obj;
        if (unknownFields().equals(gridChannelRender.unknownFields()) && Internal.equals(this.channelId, gridChannelRender.channelId) && Internal.equals(this.thumbnail, gridChannelRender.thumbnail) && Internal.equals(this.videoCountText, gridChannelRender.videoCountText) && Internal.equals(this.subscriberCountText, gridChannelRender.subscriberCountText) && Internal.equals(this.title, gridChannelRender.title)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.hashCode;
        if (i5 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            String str = this.channelId;
            int i6 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i7 = (hashCode + i) * 37;
            Thumbnail thumbnail = this.thumbnail;
            if (thumbnail != null) {
                i2 = thumbnail.hashCode();
            } else {
                i2 = 0;
            }
            int i8 = (i7 + i2) * 37;
            TextsContainer textsContainer = this.videoCountText;
            if (textsContainer != null) {
                i3 = textsContainer.hashCode();
            } else {
                i3 = 0;
            }
            int i9 = (i8 + i3) * 37;
            TextContainer textContainer = this.subscriberCountText;
            if (textContainer != null) {
                i4 = textContainer.hashCode();
            } else {
                i4 = 0;
            }
            int i10 = (i9 + i4) * 37;
            TextContainer textContainer2 = this.title;
            if (textContainer2 != null) {
                i6 = textContainer2.hashCode();
            }
            int i11 = i10 + i6;
            this.hashCode = i11;
            return i11;
        }
        return i5;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.channelId != null) {
            sb.append(", channelId=");
            sb.append(this.channelId);
        }
        if (this.thumbnail != null) {
            sb.append(", thumbnail=");
            sb.append(this.thumbnail);
        }
        if (this.videoCountText != null) {
            sb.append(", videoCountText=");
            sb.append(this.videoCountText);
        }
        if (this.subscriberCountText != null) {
            sb.append(", subscriberCountText=");
            sb.append(this.subscriberCountText);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        StringBuilder replace = sb.replace(0, 2, "GridChannelRender{");
        replace.append('}');
        return replace.toString();
    }

    public GridChannelRender(String str, Thumbnail thumbnail, TextsContainer textsContainer, TextContainer textContainer, TextContainer textContainer2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.channelId = str;
        this.thumbnail = thumbnail;
        this.videoCountText = textsContainer;
        this.subscriberCountText = textContainer;
        this.title = textContainer2;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.channelId = this.channelId;
        builder.thumbnail = this.thumbnail;
        builder.videoCountText = this.videoCountText;
        builder.subscriberCountText = this.subscriberCountText;
        builder.title = this.title;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
