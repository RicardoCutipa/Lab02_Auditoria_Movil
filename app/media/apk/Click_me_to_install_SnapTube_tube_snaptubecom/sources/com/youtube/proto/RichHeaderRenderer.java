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
public final class RichHeaderRenderer extends Message<RichHeaderRenderer, Builder> {
    public static final ProtoAdapter<RichHeaderRenderer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.Thumbnail#ADAPTER", tag = 5)
    public final Thumbnail avatar;
    @WireField(adapter = "com.youtube.proto.NavigationEndpoint#ADAPTER", tag = 2)
    public final NavigationEndpoint navigationEndpoint;
    @WireField(adapter = "com.youtube.proto.TextContainer#ADAPTER", tag = 1)
    public final TextContainer title;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<RichHeaderRenderer, Builder> {
        public Thumbnail avatar;
        public NavigationEndpoint navigationEndpoint;
        public TextContainer title;

        public Builder avatar(Thumbnail thumbnail) {
            this.avatar = thumbnail;
            return this;
        }

        public Builder navigationEndpoint(NavigationEndpoint navigationEndpoint) {
            this.navigationEndpoint = navigationEndpoint;
            return this;
        }

        public Builder title(TextContainer textContainer) {
            this.title = textContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public RichHeaderRenderer build() {
            return new RichHeaderRenderer(this.title, this.navigationEndpoint, this.avatar, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, RichHeaderRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public RichHeaderRenderer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 5) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.avatar(Thumbnail.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.navigationEndpoint(NavigationEndpoint.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, RichHeaderRenderer richHeaderRenderer) {
            TextContainer textContainer = richHeaderRenderer.title;
            if (textContainer != null) {
                TextContainer.ADAPTER.encodeWithTag(protoWriter, 1, textContainer);
            }
            NavigationEndpoint navigationEndpoint = richHeaderRenderer.navigationEndpoint;
            if (navigationEndpoint != null) {
                NavigationEndpoint.ADAPTER.encodeWithTag(protoWriter, 2, navigationEndpoint);
            }
            Thumbnail thumbnail = richHeaderRenderer.avatar;
            if (thumbnail != null) {
                Thumbnail.ADAPTER.encodeWithTag(protoWriter, 5, thumbnail);
            }
            protoWriter.writeBytes(richHeaderRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(RichHeaderRenderer richHeaderRenderer) {
            int i;
            int i2;
            TextContainer textContainer = richHeaderRenderer.title;
            int i3 = 0;
            if (textContainer != null) {
                i = TextContainer.ADAPTER.encodedSizeWithTag(1, textContainer);
            } else {
                i = 0;
            }
            NavigationEndpoint navigationEndpoint = richHeaderRenderer.navigationEndpoint;
            if (navigationEndpoint != null) {
                i2 = NavigationEndpoint.ADAPTER.encodedSizeWithTag(2, navigationEndpoint);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            Thumbnail thumbnail = richHeaderRenderer.avatar;
            if (thumbnail != null) {
                i3 = Thumbnail.ADAPTER.encodedSizeWithTag(5, thumbnail);
            }
            return i4 + i3 + richHeaderRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public RichHeaderRenderer redact(RichHeaderRenderer richHeaderRenderer) {
            Builder newBuilder = richHeaderRenderer.newBuilder();
            TextContainer textContainer = newBuilder.title;
            if (textContainer != null) {
                newBuilder.title = TextContainer.ADAPTER.redact(textContainer);
            }
            NavigationEndpoint navigationEndpoint = newBuilder.navigationEndpoint;
            if (navigationEndpoint != null) {
                newBuilder.navigationEndpoint = NavigationEndpoint.ADAPTER.redact(navigationEndpoint);
            }
            Thumbnail thumbnail = newBuilder.avatar;
            if (thumbnail != null) {
                newBuilder.avatar = Thumbnail.ADAPTER.redact(thumbnail);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public RichHeaderRenderer(TextContainer textContainer, NavigationEndpoint navigationEndpoint, Thumbnail thumbnail) {
        this(textContainer, navigationEndpoint, thumbnail, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RichHeaderRenderer)) {
            return false;
        }
        RichHeaderRenderer richHeaderRenderer = (RichHeaderRenderer) obj;
        if (unknownFields().equals(richHeaderRenderer.unknownFields()) && Internal.equals(this.title, richHeaderRenderer.title) && Internal.equals(this.navigationEndpoint, richHeaderRenderer.navigationEndpoint) && Internal.equals(this.avatar, richHeaderRenderer.avatar)) {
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
            NavigationEndpoint navigationEndpoint = this.navigationEndpoint;
            if (navigationEndpoint != null) {
                i2 = navigationEndpoint.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            Thumbnail thumbnail = this.avatar;
            if (thumbnail != null) {
                i4 = thumbnail.hashCode();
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
        if (this.navigationEndpoint != null) {
            sb.append(", navigationEndpoint=");
            sb.append(this.navigationEndpoint);
        }
        if (this.avatar != null) {
            sb.append(", avatar=");
            sb.append(this.avatar);
        }
        StringBuilder replace = sb.replace(0, 2, "RichHeaderRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public RichHeaderRenderer(TextContainer textContainer, NavigationEndpoint navigationEndpoint, Thumbnail thumbnail, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = textContainer;
        this.navigationEndpoint = navigationEndpoint;
        this.avatar = thumbnail;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.navigationEndpoint = this.navigationEndpoint;
        builder.avatar = this.avatar;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
