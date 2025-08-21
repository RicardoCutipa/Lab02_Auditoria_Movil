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
public final class HeroVideoRenderer extends Message<HeroVideoRenderer, Builder> {
    public static final ProtoAdapter<HeroVideoRenderer> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.ActionButtonRenderer#ADAPTER", tag = 10)
    public final ActionButtonRenderer actionTextContainer;
    @WireField(adapter = "com.youtube.proto.HeroVideoRenderer$HeroImageContainer#ADAPTER", tag = 11)
    public final HeroImageContainer heroImageContainer;
    @WireField(adapter = "com.youtube.proto.NavigationEndpoint#ADAPTER", tag = 2)
    public final NavigationEndpoint navigationEndpoint;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<HeroVideoRenderer, Builder> {
        public ActionButtonRenderer actionTextContainer;
        public HeroImageContainer heroImageContainer;
        public NavigationEndpoint navigationEndpoint;

        public Builder actionTextContainer(ActionButtonRenderer actionButtonRenderer) {
            this.actionTextContainer = actionButtonRenderer;
            return this;
        }

        public Builder heroImageContainer(HeroImageContainer heroImageContainer) {
            this.heroImageContainer = heroImageContainer;
            return this;
        }

        public Builder navigationEndpoint(NavigationEndpoint navigationEndpoint) {
            this.navigationEndpoint = navigationEndpoint;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public HeroVideoRenderer build() {
            return new HeroVideoRenderer(this.navigationEndpoint, this.actionTextContainer, this.heroImageContainer, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class HeroImageContainer extends Message<HeroImageContainer, Builder> {
        public static final ProtoAdapter<HeroImageContainer> ADAPTER = new a();
        private static final long serialVersionUID = 0;
        @WireField(adapter = "com.youtube.proto.CollageHeroImage#ADAPTER", tag = 155492686)
        public final CollageHeroImage collageHeroImage;
        @WireField(adapter = "com.youtube.proto.SingleHeroImage#ADAPTER", tag = 155483823)
        public final SingleHeroImage singleHeroImage;

        /* loaded from: classes5.dex */
        public static final class Builder extends Message.Builder<HeroImageContainer, Builder> {
            public CollageHeroImage collageHeroImage;
            public SingleHeroImage singleHeroImage;

            public Builder collageHeroImage(CollageHeroImage collageHeroImage) {
                this.collageHeroImage = collageHeroImage;
                return this;
            }

            public Builder singleHeroImage(SingleHeroImage singleHeroImage) {
                this.singleHeroImage = singleHeroImage;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public HeroImageContainer build() {
                return new HeroImageContainer(this.collageHeroImage, this.singleHeroImage, super.buildUnknownFields());
            }
        }

        /* loaded from: classes5.dex */
        public static final class a extends ProtoAdapter {
            public a() {
                super(FieldEncoding.LENGTH_DELIMITED, HeroImageContainer.class);
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: a */
            public HeroImageContainer decode(ProtoReader protoReader) {
                Builder builder = new Builder();
                long beginMessage = protoReader.beginMessage();
                while (true) {
                    int nextTag = protoReader.nextTag();
                    if (nextTag != -1) {
                        if (nextTag != 155483823) {
                            if (nextTag != 155492686) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.collageHeroImage(CollageHeroImage.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.singleHeroImage(SingleHeroImage.ADAPTER.decode(protoReader));
                        }
                    } else {
                        protoReader.endMessage(beginMessage);
                        return builder.build();
                    }
                }
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: b */
            public void encode(ProtoWriter protoWriter, HeroImageContainer heroImageContainer) {
                CollageHeroImage collageHeroImage = heroImageContainer.collageHeroImage;
                if (collageHeroImage != null) {
                    CollageHeroImage.ADAPTER.encodeWithTag(protoWriter, 155492686, collageHeroImage);
                }
                SingleHeroImage singleHeroImage = heroImageContainer.singleHeroImage;
                if (singleHeroImage != null) {
                    SingleHeroImage.ADAPTER.encodeWithTag(protoWriter, 155483823, singleHeroImage);
                }
                protoWriter.writeBytes(heroImageContainer.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: c */
            public int encodedSize(HeroImageContainer heroImageContainer) {
                int i;
                CollageHeroImage collageHeroImage = heroImageContainer.collageHeroImage;
                int i2 = 0;
                if (collageHeroImage != null) {
                    i = CollageHeroImage.ADAPTER.encodedSizeWithTag(155492686, collageHeroImage);
                } else {
                    i = 0;
                }
                SingleHeroImage singleHeroImage = heroImageContainer.singleHeroImage;
                if (singleHeroImage != null) {
                    i2 = SingleHeroImage.ADAPTER.encodedSizeWithTag(155483823, singleHeroImage);
                }
                return i + i2 + heroImageContainer.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            /* renamed from: d */
            public HeroImageContainer redact(HeroImageContainer heroImageContainer) {
                Builder newBuilder = heroImageContainer.newBuilder();
                CollageHeroImage collageHeroImage = newBuilder.collageHeroImage;
                if (collageHeroImage != null) {
                    newBuilder.collageHeroImage = CollageHeroImage.ADAPTER.redact(collageHeroImage);
                }
                SingleHeroImage singleHeroImage = newBuilder.singleHeroImage;
                if (singleHeroImage != null) {
                    newBuilder.singleHeroImage = SingleHeroImage.ADAPTER.redact(singleHeroImage);
                }
                newBuilder.clearUnknownFields();
                return newBuilder.build();
            }
        }

        public HeroImageContainer(CollageHeroImage collageHeroImage, SingleHeroImage singleHeroImage) {
            this(collageHeroImage, singleHeroImage, ByteString.EMPTY);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof HeroImageContainer)) {
                return false;
            }
            HeroImageContainer heroImageContainer = (HeroImageContainer) obj;
            if (unknownFields().equals(heroImageContainer.unknownFields()) && Internal.equals(this.collageHeroImage, heroImageContainer.collageHeroImage) && Internal.equals(this.singleHeroImage, heroImageContainer.singleHeroImage)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = this.hashCode;
            if (i2 == 0) {
                int hashCode = unknownFields().hashCode() * 37;
                CollageHeroImage collageHeroImage = this.collageHeroImage;
                int i3 = 0;
                if (collageHeroImage != null) {
                    i = collageHeroImage.hashCode();
                } else {
                    i = 0;
                }
                int i4 = (hashCode + i) * 37;
                SingleHeroImage singleHeroImage = this.singleHeroImage;
                if (singleHeroImage != null) {
                    i3 = singleHeroImage.hashCode();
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
            if (this.collageHeroImage != null) {
                sb.append(", collageHeroImage=");
                sb.append(this.collageHeroImage);
            }
            if (this.singleHeroImage != null) {
                sb.append(", singleHeroImage=");
                sb.append(this.singleHeroImage);
            }
            StringBuilder replace = sb.replace(0, 2, "HeroImageContainer{");
            replace.append('}');
            return replace.toString();
        }

        public HeroImageContainer(CollageHeroImage collageHeroImage, SingleHeroImage singleHeroImage, ByteString byteString) {
            super(ADAPTER, byteString);
            this.collageHeroImage = collageHeroImage;
            this.singleHeroImage = singleHeroImage;
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.collageHeroImage = this.collageHeroImage;
            builder.singleHeroImage = this.singleHeroImage;
            builder.addUnknownFields(unknownFields());
            return builder;
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, HeroVideoRenderer.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public HeroVideoRenderer decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 2) {
                        if (nextTag != 10) {
                            if (nextTag != 11) {
                                FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.heroImageContainer(HeroImageContainer.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.actionTextContainer(ActionButtonRenderer.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.navigationEndpoint(NavigationEndpoint.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, HeroVideoRenderer heroVideoRenderer) {
            NavigationEndpoint navigationEndpoint = heroVideoRenderer.navigationEndpoint;
            if (navigationEndpoint != null) {
                NavigationEndpoint.ADAPTER.encodeWithTag(protoWriter, 2, navigationEndpoint);
            }
            ActionButtonRenderer actionButtonRenderer = heroVideoRenderer.actionTextContainer;
            if (actionButtonRenderer != null) {
                ActionButtonRenderer.ADAPTER.encodeWithTag(protoWriter, 10, actionButtonRenderer);
            }
            HeroImageContainer heroImageContainer = heroVideoRenderer.heroImageContainer;
            if (heroImageContainer != null) {
                HeroImageContainer.ADAPTER.encodeWithTag(protoWriter, 11, heroImageContainer);
            }
            protoWriter.writeBytes(heroVideoRenderer.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(HeroVideoRenderer heroVideoRenderer) {
            int i;
            int i2;
            NavigationEndpoint navigationEndpoint = heroVideoRenderer.navigationEndpoint;
            int i3 = 0;
            if (navigationEndpoint != null) {
                i = NavigationEndpoint.ADAPTER.encodedSizeWithTag(2, navigationEndpoint);
            } else {
                i = 0;
            }
            ActionButtonRenderer actionButtonRenderer = heroVideoRenderer.actionTextContainer;
            if (actionButtonRenderer != null) {
                i2 = ActionButtonRenderer.ADAPTER.encodedSizeWithTag(10, actionButtonRenderer);
            } else {
                i2 = 0;
            }
            int i4 = i + i2;
            HeroImageContainer heroImageContainer = heroVideoRenderer.heroImageContainer;
            if (heroImageContainer != null) {
                i3 = HeroImageContainer.ADAPTER.encodedSizeWithTag(11, heroImageContainer);
            }
            return i4 + i3 + heroVideoRenderer.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public HeroVideoRenderer redact(HeroVideoRenderer heroVideoRenderer) {
            Builder newBuilder = heroVideoRenderer.newBuilder();
            NavigationEndpoint navigationEndpoint = newBuilder.navigationEndpoint;
            if (navigationEndpoint != null) {
                newBuilder.navigationEndpoint = NavigationEndpoint.ADAPTER.redact(navigationEndpoint);
            }
            ActionButtonRenderer actionButtonRenderer = newBuilder.actionTextContainer;
            if (actionButtonRenderer != null) {
                newBuilder.actionTextContainer = ActionButtonRenderer.ADAPTER.redact(actionButtonRenderer);
            }
            HeroImageContainer heroImageContainer = newBuilder.heroImageContainer;
            if (heroImageContainer != null) {
                newBuilder.heroImageContainer = HeroImageContainer.ADAPTER.redact(heroImageContainer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public HeroVideoRenderer(NavigationEndpoint navigationEndpoint, ActionButtonRenderer actionButtonRenderer, HeroImageContainer heroImageContainer) {
        this(navigationEndpoint, actionButtonRenderer, heroImageContainer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeroVideoRenderer)) {
            return false;
        }
        HeroVideoRenderer heroVideoRenderer = (HeroVideoRenderer) obj;
        if (unknownFields().equals(heroVideoRenderer.unknownFields()) && Internal.equals(this.navigationEndpoint, heroVideoRenderer.navigationEndpoint) && Internal.equals(this.actionTextContainer, heroVideoRenderer.actionTextContainer) && Internal.equals(this.heroImageContainer, heroVideoRenderer.heroImageContainer)) {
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
            NavigationEndpoint navigationEndpoint = this.navigationEndpoint;
            int i4 = 0;
            if (navigationEndpoint != null) {
                i = navigationEndpoint.hashCode();
            } else {
                i = 0;
            }
            int i5 = (hashCode + i) * 37;
            ActionButtonRenderer actionButtonRenderer = this.actionTextContainer;
            if (actionButtonRenderer != null) {
                i2 = actionButtonRenderer.hashCode();
            } else {
                i2 = 0;
            }
            int i6 = (i5 + i2) * 37;
            HeroImageContainer heroImageContainer = this.heroImageContainer;
            if (heroImageContainer != null) {
                i4 = heroImageContainer.hashCode();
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
        if (this.navigationEndpoint != null) {
            sb.append(", navigationEndpoint=");
            sb.append(this.navigationEndpoint);
        }
        if (this.actionTextContainer != null) {
            sb.append(", actionTextContainer=");
            sb.append(this.actionTextContainer);
        }
        if (this.heroImageContainer != null) {
            sb.append(", heroImageContainer=");
            sb.append(this.heroImageContainer);
        }
        StringBuilder replace = sb.replace(0, 2, "HeroVideoRenderer{");
        replace.append('}');
        return replace.toString();
    }

    public HeroVideoRenderer(NavigationEndpoint navigationEndpoint, ActionButtonRenderer actionButtonRenderer, HeroImageContainer heroImageContainer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.navigationEndpoint = navigationEndpoint;
        this.actionTextContainer = actionButtonRenderer;
        this.heroImageContainer = heroImageContainer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.navigationEndpoint = this.navigationEndpoint;
        builder.actionTextContainer = this.actionTextContainer;
        builder.heroImageContainer = this.heroImageContainer;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
