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
public final class StationRender extends Message<StationRender, Builder> {
    public static final ProtoAdapter<StationRender> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 2)
    public final TextContainer description;
    @WireField(adapter = "com.youtube.proto.EndpointRender#ADAPTER", tag = 4)
    public final EndpointRender endpoint;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 5)
    public final Thumbnail thumbnail;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 1)
    public final TextContainer title;
    @WireField(adapter = "com.youtube.proto.TextsContainer#ADAPTER", tag = 3)
    public final TextsContainer videoCountText;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<StationRender, Builder> {
        public TextContainer description;
        public EndpointRender endpoint;
        public Thumbnail thumbnail;
        public TextContainer title;
        public TextsContainer videoCountText;

        public Builder description(TextContainer textContainer) {
            this.description = textContainer;
            return this;
        }

        public Builder endpoint(EndpointRender endpointRender) {
            this.endpoint = endpointRender;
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
        public StationRender build() {
            return new StationRender(this.title, this.description, this.videoCountText, this.endpoint, this.thumbnail, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, StationRender.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public StationRender decode(ProtoReader protoReader) {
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
                                        FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.thumbnail(Thumbnail.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.endpoint(EndpointRender.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.videoCountText(TextsContainer.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.description(TextContainer.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, StationRender stationRender) {
            TextContainer textContainer = stationRender.title;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 1, textContainer);
            }
            TextContainer textContainer2 = stationRender.description;
            if (textContainer2 != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 2, textContainer2);
            }
            TextsContainer textsContainer = stationRender.videoCountText;
            if (textsContainer != null) {
                TextsContainer.ADAPTER.encodeWithTag(protoWriter, 3, textsContainer);
            }
            EndpointRender endpointRender = stationRender.endpoint;
            if (endpointRender != null) {
                EndpointRender.ADAPTER.encodeWithTag(protoWriter, 4, endpointRender);
            }
            Thumbnail thumbnail = stationRender.thumbnail;
            if (thumbnail != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 5, thumbnail);
            }
            protoWriter.writeBytes(stationRender.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(StationRender stationRender) {
            int i;
            int i2;
            int i3;
            int i4;
            TextContainer textContainer = stationRender.title;
            int i5 = 0;
            if (textContainer != null) {
                i = TextContainer.ADAPTER.encodedSizeWithTag(1, textContainer);
            } else {
                i = 0;
            }
            TextContainer textContainer2 = stationRender.description;
            if (textContainer2 != null) {
                i2 = TextContainer.ADAPTER.encodedSizeWithTag(2, textContainer2);
            } else {
                i2 = 0;
            }
            int i6 = i + i2;
            TextsContainer textsContainer = stationRender.videoCountText;
            if (textsContainer != null) {
                i3 = TextsContainer.ADAPTER.encodedSizeWithTag(3, textsContainer);
            } else {
                i3 = 0;
            }
            int i7 = i6 + i3;
            EndpointRender endpointRender = stationRender.endpoint;
            if (endpointRender != null) {
                i4 = EndpointRender.ADAPTER.encodedSizeWithTag(4, endpointRender);
            } else {
                i4 = 0;
            }
            int i8 = i7 + i4;
            Thumbnail thumbnail = stationRender.thumbnail;
            if (thumbnail != null) {
                i5 = Thumbnail.ADAPTER.encodedSizeWithTag(5, thumbnail);
            }
            return i8 + i5 + stationRender.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public StationRender redact(StationRender stationRender) {
            Builder newBuilder = stationRender.newBuilder();
            TextContainer textContainer = newBuilder.title;
            if (textContainer != null) {
                newBuilder.title = TextContainer.ADAPTER.redact(textContainer);
            }
            TextContainer textContainer2 = newBuilder.description;
            if (textContainer2 != null) {
                newBuilder.description = TextContainer.ADAPTER.redact(textContainer2);
            }
            TextsContainer textsContainer = newBuilder.videoCountText;
            if (textsContainer != null) {
                newBuilder.videoCountText = TextsContainer.ADAPTER.redact(textsContainer);
            }
            EndpointRender endpointRender = newBuilder.endpoint;
            if (endpointRender != null) {
                newBuilder.endpoint = EndpointRender.ADAPTER.redact(endpointRender);
            }
            Thumbnail thumbnail = newBuilder.thumbnail;
            if (thumbnail != null) {
                newBuilder.thumbnail = Thumbnail.ADAPTER.redact(thumbnail);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public StationRender(TextContainer textContainer, TextContainer textContainer2, TextsContainer textsContainer, EndpointRender endpointRender, Thumbnail thumbnail) {
        this(textContainer, textContainer2, textsContainer, endpointRender, thumbnail, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StationRender)) {
            return false;
        }
        StationRender stationRender = (StationRender) obj;
        if (unknownFields().equals(stationRender.unknownFields()) && Internal.equals(this.title, stationRender.title) && Internal.equals(this.description, stationRender.description) && Internal.equals(this.videoCountText, stationRender.videoCountText) && Internal.equals(this.endpoint, stationRender.endpoint) && Internal.equals(this.thumbnail, stationRender.thumbnail)) {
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
            TextContainer textContainer = this.title;
            int i6 = 0;
            if (textContainer != null) {
                i = textContainer.hashCode();
            } else {
                i = 0;
            }
            int i7 = (hashCode + i) * 37;
            TextContainer textContainer2 = this.description;
            if (textContainer2 != null) {
                i2 = textContainer2.hashCode();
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
            EndpointRender endpointRender = this.endpoint;
            if (endpointRender != null) {
                i4 = endpointRender.hashCode();
            } else {
                i4 = 0;
            }
            int i10 = (i9 + i4) * 37;
            Thumbnail thumbnail = this.thumbnail;
            if (thumbnail != null) {
                i6 = thumbnail.hashCode();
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
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.description != null) {
            sb.append(", description=");
            sb.append(this.description);
        }
        if (this.videoCountText != null) {
            sb.append(", videoCountText=");
            sb.append(this.videoCountText);
        }
        if (this.endpoint != null) {
            sb.append(", endpoint=");
            sb.append(this.endpoint);
        }
        if (this.thumbnail != null) {
            sb.append(", thumbnail=");
            sb.append(this.thumbnail);
        }
        StringBuilder replace = sb.replace(0, 2, "StationRender{");
        replace.append('}');
        return replace.toString();
    }

    public StationRender(TextContainer textContainer, TextContainer textContainer2, TextsContainer textsContainer, EndpointRender endpointRender, Thumbnail thumbnail, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = textContainer;
        this.description = textContainer2;
        this.videoCountText = textsContainer;
        this.endpoint = endpointRender;
        this.thumbnail = thumbnail;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.description = this.description;
        builder.videoCountText = this.videoCountText;
        builder.endpoint = this.endpoint;
        builder.thumbnail = this.thumbnail;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
