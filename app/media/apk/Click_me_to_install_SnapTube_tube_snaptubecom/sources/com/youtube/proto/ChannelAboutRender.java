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
public final class ChannelAboutRender extends Message<ChannelAboutRender, Builder> {
    public static final ProtoAdapter<ChannelAboutRender> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 20)
    public final Thumbnail avatar;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 21)
    public final TextContainer country;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 1)
    public final TextContainer description;
    @WireField(adapter = "com.youtube.proto.TextsContainer#ADAPTER", tag = 6)
    public final TextsContainer joinedDateText;
    @WireField(adapter = "com.youtube.proto.PrimaryLink#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<PrimaryLink> primaryLinks;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 9)
    public final TextContainer title;
    @WireField(adapter = "com.youtube.proto.TextsContainer#ADAPTER", tag = 5)
    public final TextsContainer viewCountText;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<ChannelAboutRender, Builder> {
        public Thumbnail avatar;
        public TextContainer country;
        public TextContainer description;
        public TextsContainer joinedDateText;
        public List<PrimaryLink> primaryLinks = Internal.newMutableList();
        public TextContainer title;
        public TextsContainer viewCountText;

        public Builder avatar(Thumbnail thumbnail) {
            this.avatar = thumbnail;
            return this;
        }

        public Builder country(TextContainer textContainer) {
            this.country = textContainer;
            return this;
        }

        public Builder description(TextContainer textContainer) {
            this.description = textContainer;
            return this;
        }

        public Builder joinedDateText(TextsContainer textsContainer) {
            this.joinedDateText = textsContainer;
            return this;
        }

        public Builder primaryLinks(List<PrimaryLink> list) {
            Internal.checkElementsNotNull(list);
            this.primaryLinks = list;
            return this;
        }

        public Builder title(TextContainer textContainer) {
            this.title = textContainer;
            return this;
        }

        public Builder viewCountText(TextsContainer textsContainer) {
            this.viewCountText = textsContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelAboutRender build() {
            return new ChannelAboutRender(this.description, this.primaryLinks, this.viewCountText, this.joinedDateText, this.title, this.avatar, this.country, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelAboutRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public ChannelAboutRender decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 5) {
                                if (nextTag != 6) {
                                    if (nextTag != 9) {
                                        if (nextTag != 20) {
                                            if (nextTag != 21) {
                                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                            } else {
                                                builder.country(TextContainer.ADAPTER.decode(protoReader));
                                            }
                                        } else {
                                            builder.avatar(Thumbnail.ADAPTER.decode(protoReader));
                                        }
                                    } else {
                                        builder.title(TextContainer.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.joinedDateText(TextsContainer.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.viewCountText(TextsContainer.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.primaryLinks.add(PrimaryLink.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.description(TextContainer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, ChannelAboutRender channelAboutRender) {
            TextContainer textContainer = channelAboutRender.description;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 1, textContainer);
            }
            PrimaryLink.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, channelAboutRender.primaryLinks);
            TextsContainer textsContainer = channelAboutRender.viewCountText;
            if (textsContainer != null) {
                TextsContainer.ADAPTER.encodeWithTag(protoWriter, 5, textsContainer);
            }
            TextsContainer textsContainer2 = channelAboutRender.joinedDateText;
            if (textsContainer2 != null) {
                TextsContainer.ADAPTER.encodeWithTag(protoWriter, 6, textsContainer2);
            }
            TextContainer textContainer2 = channelAboutRender.title;
            if (textContainer2 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 9, textContainer2);
            }
            Thumbnail thumbnail = channelAboutRender.avatar;
            if (thumbnail != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 20, thumbnail);
            }
            TextContainer textContainer3 = channelAboutRender.country;
            if (textContainer3 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 21, textContainer3);
            }
            protoWriter.writeBytes(channelAboutRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(ChannelAboutRender channelAboutRender) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            TextContainer textContainer = channelAboutRender.description;
            int i6 = 0;
            if (textContainer != null) {
                i = TextContainer.ADAPTER.encodedSizeWithTag(1, textContainer);
            } else {
                i = 0;
            }
            int encodedSizeWithTag = i + PrimaryLink.ADAPTER.asRepeated().encodedSizeWithTag(2, channelAboutRender.primaryLinks);
            TextsContainer textsContainer = channelAboutRender.viewCountText;
            if (textsContainer != null) {
                i2 = TextsContainer.ADAPTER.encodedSizeWithTag(5, textsContainer);
            } else {
                i2 = 0;
            }
            int i7 = encodedSizeWithTag + i2;
            TextsContainer textsContainer2 = channelAboutRender.joinedDateText;
            if (textsContainer2 != null) {
                i3 = TextsContainer.ADAPTER.encodedSizeWithTag(6, textsContainer2);
            } else {
                i3 = 0;
            }
            int i8 = i7 + i3;
            TextContainer textContainer2 = channelAboutRender.title;
            if (textContainer2 != null) {
                i4 = TextContainer.ADAPTER.encodedSizeWithTag(9, textContainer2);
            } else {
                i4 = 0;
            }
            int i9 = i8 + i4;
            Thumbnail thumbnail = channelAboutRender.avatar;
            if (thumbnail != null) {
                i5 = Thumbnail.ADAPTER.encodedSizeWithTag(20, thumbnail);
            } else {
                i5 = 0;
            }
            int i10 = i9 + i5;
            TextContainer textContainer3 = channelAboutRender.country;
            if (textContainer3 != null) {
                i6 = TextContainer.ADAPTER.encodedSizeWithTag(21, textContainer3);
            }
            return i10 + i6 + channelAboutRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public ChannelAboutRender redact(ChannelAboutRender channelAboutRender) {
            Builder newBuilder = channelAboutRender.newBuilder();
            TextContainer textContainer = newBuilder.description;
            if (textContainer != null) {
                newBuilder.description = TextContainer.ADAPTER.redact(textContainer);
            }
            Internal.redactElements(newBuilder.primaryLinks, PrimaryLink.ADAPTER);
            TextsContainer textsContainer = newBuilder.viewCountText;
            if (textsContainer != null) {
                newBuilder.viewCountText = TextsContainer.ADAPTER.redact(textsContainer);
            }
            TextsContainer textsContainer2 = newBuilder.joinedDateText;
            if (textsContainer2 != null) {
                newBuilder.joinedDateText = TextsContainer.ADAPTER.redact(textsContainer2);
            }
            TextContainer textContainer2 = newBuilder.title;
            if (textContainer2 != null) {
                newBuilder.title = TextContainer.ADAPTER.redact(textContainer2);
            }
            Thumbnail thumbnail = newBuilder.avatar;
            if (thumbnail != null) {
                newBuilder.avatar = Thumbnail.ADAPTER.redact(thumbnail);
            }
            TextContainer textContainer3 = newBuilder.country;
            if (textContainer3 != null) {
                newBuilder.country = TextContainer.ADAPTER.redact(textContainer3);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public ChannelAboutRender(TextContainer textContainer, List<PrimaryLink> list, TextsContainer textsContainer, TextsContainer textsContainer2, TextContainer textContainer2, Thumbnail thumbnail, TextContainer textContainer3) {
        this(textContainer, list, textsContainer, textsContainer2, textContainer2, thumbnail, textContainer3, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelAboutRender)) {
            return false;
        }
        ChannelAboutRender channelAboutRender = (ChannelAboutRender) obj;
        if (unknownFields().equals(channelAboutRender.unknownFields()) && Internal.equals(this.description, channelAboutRender.description) && this.primaryLinks.equals(channelAboutRender.primaryLinks) && Internal.equals(this.viewCountText, channelAboutRender.viewCountText) && Internal.equals(this.joinedDateText, channelAboutRender.joinedDateText) && Internal.equals(this.title, channelAboutRender.title) && Internal.equals(this.avatar, channelAboutRender.avatar) && Internal.equals(this.country, channelAboutRender.country)) {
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
            TextContainer textContainer = this.description;
            int i7 = 0;
            if (textContainer != null) {
                i = textContainer.hashCode();
            } else {
                i = 0;
            }
            int hashCode2 = (((hashCode + i) * 37) + this.primaryLinks.hashCode()) * 37;
            TextsContainer textsContainer = this.viewCountText;
            if (textsContainer != null) {
                i2 = textsContainer.hashCode();
            } else {
                i2 = 0;
            }
            int i8 = (hashCode2 + i2) * 37;
            TextsContainer textsContainer2 = this.joinedDateText;
            if (textsContainer2 != null) {
                i3 = textsContainer2.hashCode();
            } else {
                i3 = 0;
            }
            int i9 = (i8 + i3) * 37;
            TextContainer textContainer2 = this.title;
            if (textContainer2 != null) {
                i4 = textContainer2.hashCode();
            } else {
                i4 = 0;
            }
            int i10 = (i9 + i4) * 37;
            Thumbnail thumbnail = this.avatar;
            if (thumbnail != null) {
                i5 = thumbnail.hashCode();
            } else {
                i5 = 0;
            }
            int i11 = (i10 + i5) * 37;
            TextContainer textContainer3 = this.country;
            if (textContainer3 != null) {
                i7 = textContainer3.hashCode();
            }
            int i12 = i11 + i7;
            this.hashCode = i12;
            return i12;
        }
        return i6;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.description != null) {
            sb.append(", description=");
            sb.append(this.description);
        }
        if (!this.primaryLinks.isEmpty()) {
            sb.append(", primaryLinks=");
            sb.append(this.primaryLinks);
        }
        if (this.viewCountText != null) {
            sb.append(", viewCountText=");
            sb.append(this.viewCountText);
        }
        if (this.joinedDateText != null) {
            sb.append(", joinedDateText=");
            sb.append(this.joinedDateText);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.avatar != null) {
            sb.append(", avatar=");
            sb.append(this.avatar);
        }
        if (this.country != null) {
            sb.append(", country=");
            sb.append(this.country);
        }
        StringBuilder replace = sb.replace(0, 2, "ChannelAboutRender{");
        replace.append('}');
        return replace.toString();
    }

    public ChannelAboutRender(TextContainer textContainer, List<PrimaryLink> list, TextsContainer textsContainer, TextsContainer textsContainer2, TextContainer textContainer2, Thumbnail thumbnail, TextContainer textContainer3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.description = textContainer;
        this.primaryLinks = Internal.immutableCopyOf("primaryLinks", list);
        this.viewCountText = textsContainer;
        this.joinedDateText = textsContainer2;
        this.title = textContainer2;
        this.avatar = thumbnail;
        this.country = textContainer3;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.description = this.description;
        builder.primaryLinks = Internal.copyOf("primaryLinks", this.primaryLinks);
        builder.viewCountText = this.viewCountText;
        builder.joinedDateText = this.joinedDateText;
        builder.title = this.title;
        builder.avatar = this.avatar;
        builder.country = this.country;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
