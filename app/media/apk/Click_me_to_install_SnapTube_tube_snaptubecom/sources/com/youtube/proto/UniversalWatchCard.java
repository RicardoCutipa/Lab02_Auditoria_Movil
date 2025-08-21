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
public final class UniversalWatchCard extends Message<UniversalWatchCard, Builder> {
    public static final ProtoAdapter<UniversalWatchCard> ADAPTER = new a();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.youtube.proto.HeroVideoContainer#ADAPTER", tag = 2)
    public final HeroVideoContainer heroVideoContainer;
    @WireField(adapter = "com.youtube.proto.RichHeaderContainer#ADAPTER", tag = 1)
    public final RichHeaderContainer richHeaderContainer;

    /* loaded from: classes5.dex */
    public static final class Builder extends Message.Builder<UniversalWatchCard, Builder> {
        public HeroVideoContainer heroVideoContainer;
        public RichHeaderContainer richHeaderContainer;

        public Builder heroVideoContainer(HeroVideoContainer heroVideoContainer) {
            this.heroVideoContainer = heroVideoContainer;
            return this;
        }

        public Builder richHeaderContainer(RichHeaderContainer richHeaderContainer) {
            this.richHeaderContainer = richHeaderContainer;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public UniversalWatchCard build() {
            return new UniversalWatchCard(this.richHeaderContainer, this.heroVideoContainer, super.buildUnknownFields());
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, UniversalWatchCard.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public UniversalWatchCard decode(ProtoReader protoReader) {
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
                            builder.heroVideoContainer(HeroVideoContainer.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.richHeaderContainer(RichHeaderContainer.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, UniversalWatchCard universalWatchCard) {
            RichHeaderContainer richHeaderContainer = universalWatchCard.richHeaderContainer;
            if (richHeaderContainer != null) {
                RichHeaderContainer.ADAPTER.encodeWithTag(protoWriter, 1, richHeaderContainer);
            }
            HeroVideoContainer heroVideoContainer = universalWatchCard.heroVideoContainer;
            if (heroVideoContainer != null) {
                HeroVideoContainer.ADAPTER.encodeWithTag(protoWriter, 2, heroVideoContainer);
            }
            protoWriter.writeBytes(universalWatchCard.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(UniversalWatchCard universalWatchCard) {
            int i;
            RichHeaderContainer richHeaderContainer = universalWatchCard.richHeaderContainer;
            int i2 = 0;
            if (richHeaderContainer != null) {
                i = RichHeaderContainer.ADAPTER.encodedSizeWithTag(1, richHeaderContainer);
            } else {
                i = 0;
            }
            HeroVideoContainer heroVideoContainer = universalWatchCard.heroVideoContainer;
            if (heroVideoContainer != null) {
                i2 = HeroVideoContainer.ADAPTER.encodedSizeWithTag(2, heroVideoContainer);
            }
            return i + i2 + universalWatchCard.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public UniversalWatchCard redact(UniversalWatchCard universalWatchCard) {
            Builder newBuilder = universalWatchCard.newBuilder();
            RichHeaderContainer richHeaderContainer = newBuilder.richHeaderContainer;
            if (richHeaderContainer != null) {
                newBuilder.richHeaderContainer = RichHeaderContainer.ADAPTER.redact(richHeaderContainer);
            }
            HeroVideoContainer heroVideoContainer = newBuilder.heroVideoContainer;
            if (heroVideoContainer != null) {
                newBuilder.heroVideoContainer = HeroVideoContainer.ADAPTER.redact(heroVideoContainer);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public UniversalWatchCard(RichHeaderContainer richHeaderContainer, HeroVideoContainer heroVideoContainer) {
        this(richHeaderContainer, heroVideoContainer, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UniversalWatchCard)) {
            return false;
        }
        UniversalWatchCard universalWatchCard = (UniversalWatchCard) obj;
        if (unknownFields().equals(universalWatchCard.unknownFields()) && Internal.equals(this.richHeaderContainer, universalWatchCard.richHeaderContainer) && Internal.equals(this.heroVideoContainer, universalWatchCard.heroVideoContainer)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 == 0) {
            int hashCode = unknownFields().hashCode() * 37;
            RichHeaderContainer richHeaderContainer = this.richHeaderContainer;
            int i3 = 0;
            if (richHeaderContainer != null) {
                i = richHeaderContainer.hashCode();
            } else {
                i = 0;
            }
            int i4 = (hashCode + i) * 37;
            HeroVideoContainer heroVideoContainer = this.heroVideoContainer;
            if (heroVideoContainer != null) {
                i3 = heroVideoContainer.hashCode();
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
        if (this.richHeaderContainer != null) {
            sb.append(", richHeaderContainer=");
            sb.append(this.richHeaderContainer);
        }
        if (this.heroVideoContainer != null) {
            sb.append(", heroVideoContainer=");
            sb.append(this.heroVideoContainer);
        }
        StringBuilder replace = sb.replace(0, 2, "UniversalWatchCard{");
        replace.append('}');
        return replace.toString();
    }

    public UniversalWatchCard(RichHeaderContainer richHeaderContainer, HeroVideoContainer heroVideoContainer, ByteString byteString) {
        super(ADAPTER, byteString);
        this.richHeaderContainer = richHeaderContainer;
        this.heroVideoContainer = heroVideoContainer;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.richHeaderContainer = this.richHeaderContainer;
        builder.heroVideoContainer = this.heroVideoContainer;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
