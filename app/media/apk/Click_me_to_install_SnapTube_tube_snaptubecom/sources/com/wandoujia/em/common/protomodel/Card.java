package com.wandoujia.em.common.protomodel;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import okio.ByteString;
/* loaded from: classes4.dex */
public final class Card extends Message<Card, Builder> {
    public static final String DEFAULT_ACTION = "";
    public static final String DEFAULT_CARDTYPE = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String action;
    @WireField(adapter = "com.wandoujia.em.common.proto.CardAnnotation#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<CardAnnotation> annotation;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public final Integer cardId;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String cardType;
    public CardData data;
    @WireField(adapter = "com.wandoujia.em.common.proto.ExtensionMeta#ADAPTER", tag = 7)
    public final ExtensionMeta extension;
    public boolean isExposed;
    public boolean isFixed;
    public boolean isIndependentContainer;
    public Long listId;
    @WireField(adapter = "com.wandoujia.em.common.proto.Card#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<Card> subcard;
    public static final ProtoAdapter<Card> ADAPTER = new a();
    private static final AtomicLong sListIdGenerator = new AtomicLong();
    public static final Integer DEFAULT_CARDID = 0;

    /* loaded from: classes4.dex */
    public static final class Builder extends Message.Builder<Card, Builder> {
        public String action;
        public Integer cardId;
        public String cardType;
        public CardData data;
        public ExtensionMeta extension;
        public boolean isFixed;
        public boolean isIndependentContainer;
        public Long listId;
        public List<CardAnnotation> annotation = Internal.newMutableList();
        public List<Card> subcard = Internal.newMutableList();
        public boolean isExposed = false;

        public Builder action(String str) {
            this.action = str;
            return this;
        }

        public Builder annotation(List<CardAnnotation> list) {
            Internal.checkElementsNotNull(list);
            this.annotation = list;
            return this;
        }

        public Builder cardId(Integer num) {
            this.cardId = num;
            return this;
        }

        public Builder cardType(String str) {
            this.cardType = str;
            return this;
        }

        public Builder extension(ExtensionMeta extensionMeta) {
            this.extension = extensionMeta;
            return this;
        }

        public Builder setCardData(CardData cardData) {
            this.data = cardData;
            return this;
        }

        public Builder setExposed(boolean z) {
            this.isExposed = z;
            return this;
        }

        public Builder setFixed(boolean z) {
            this.isFixed = z;
            return this;
        }

        public Builder setIndependentContainer(boolean z) {
            this.isIndependentContainer = z;
            return this;
        }

        public Builder setListId(Long l) {
            this.listId = l;
            return this;
        }

        public Builder subcard(List<Card> list) {
            Internal.checkElementsNotNull(list);
            this.subcard = list;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public Card build() {
            Integer num = this.cardId;
            if (num != null) {
                return new Card(this.cardId, this.annotation, this.subcard, this.action, this.cardType, this.extension, super.buildUnknownFields(), this.isExposed, this.isFixed, this.listId, this.data, this.isIndependentContainer);
            }
            throw Internal.missingRequiredFields(num, "cardId");
        }
    }

    /* loaded from: classes4.dex */
    public static final class a extends ProtoAdapter {
        public a() {
            super(FieldEncoding.LENGTH_DELIMITED, Card.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: a */
        public Card decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    if (nextTag != 1) {
                        if (nextTag != 2) {
                            if (nextTag != 3) {
                                if (nextTag != 5) {
                                    if (nextTag != 6) {
                                        if (nextTag != 7) {
                                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        } else {
                                            builder.extension(ExtensionMeta.ADAPTER.decode(protoReader));
                                        }
                                    } else {
                                        builder.cardType(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.action(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.subcard.add(Card.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.annotation.add(CardAnnotation.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.cardId(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: b */
        public void encode(ProtoWriter protoWriter, Card card) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, card.cardId);
            CardAnnotation.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, card.annotation);
            Card.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, card.subcard);
            String str = card.action;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, str);
            }
            String str2 = card.cardType;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, str2);
            }
            ExtensionMeta extensionMeta = card.extension;
            if (extensionMeta != null) {
                ExtensionMeta.ADAPTER.encodeWithTag(protoWriter, 7, extensionMeta);
            }
            protoWriter.writeBytes(card.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: c */
        public int encodedSize(Card card) {
            int i;
            int i2;
            int encodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, card.cardId) + CardAnnotation.ADAPTER.asRepeated().encodedSizeWithTag(2, card.annotation) + Card.ADAPTER.asRepeated().encodedSizeWithTag(3, card.subcard);
            String str = card.action;
            int i3 = 0;
            if (str != null) {
                i = ProtoAdapter.STRING.encodedSizeWithTag(5, str);
            } else {
                i = 0;
            }
            int i4 = encodedSizeWithTag + i;
            String str2 = card.cardType;
            if (str2 != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(6, str2);
            } else {
                i2 = 0;
            }
            int i5 = i4 + i2;
            ExtensionMeta extensionMeta = card.extension;
            if (extensionMeta != null) {
                i3 = ExtensionMeta.ADAPTER.encodedSizeWithTag(7, extensionMeta);
            }
            return i5 + i3 + card.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: d */
        public Card redact(Card card) {
            Builder newBuilder = card.newBuilder();
            Internal.redactElements(newBuilder.annotation, CardAnnotation.ADAPTER);
            Internal.redactElements(newBuilder.subcard, Card.ADAPTER);
            ExtensionMeta extensionMeta = newBuilder.extension;
            if (extensionMeta != null) {
                newBuilder.extension = ExtensionMeta.ADAPTER.redact(extensionMeta);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public Card(Integer num, List<CardAnnotation> list, List<Card> list2, String str, String str2, ExtensionMeta extensionMeta) {
        this(num, list, list2, str, str2, extensionMeta, ByteString.EMPTY, false, false, null, new CardData(), false);
    }

    public static long generateListId() {
        return sListIdGenerator.getAndIncrement();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Card)) {
            return false;
        }
        Card card = (Card) obj;
        if (unknownFields().equals(card.unknownFields()) && this.cardId.equals(card.cardId) && this.annotation.equals(card.annotation) && this.subcard.equals(card.subcard) && Internal.equals(this.action, card.action) && Internal.equals(this.cardType, card.cardType) && Internal.equals(this.extension, card.extension) && this.isExposed == card.isExposed && this.isFixed == card.isFixed) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = this.hashCode;
        if (i4 == 0) {
            int hashCode = ((((((unknownFields().hashCode() * 37) + this.cardId.hashCode()) * 37) + this.annotation.hashCode()) * 37) + this.subcard.hashCode()) * 37;
            String str = this.action;
            int i5 = 0;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            int i6 = (hashCode + i) * 37;
            String str2 = this.cardType;
            if (str2 != null) {
                i2 = str2.hashCode();
            } else {
                i2 = 0;
            }
            int i7 = (i6 + i2) * 37;
            ExtensionMeta extensionMeta = this.extension;
            if (extensionMeta != null) {
                i3 = extensionMeta.hashCode();
            } else {
                i3 = 0;
            }
            int i8 = (((((i7 + i3) * 37) + (this.isExposed ? 1 : 0)) * 37) + (this.isFixed ? 1 : 0)) * 37;
            CardData cardData = this.data;
            if (cardData != null) {
                i5 = cardData.hashCode();
            }
            int i9 = i8 + i5;
            this.hashCode = i9;
            return i9;
        }
        return i4;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", cardId=");
        sb.append(this.cardId);
        if (!this.annotation.isEmpty()) {
            sb.append(", annotation=");
            sb.append(this.annotation);
        }
        if (!this.subcard.isEmpty()) {
            sb.append(", subcard=");
            sb.append(this.subcard);
        }
        if (this.action != null) {
            sb.append(", action=");
            sb.append(this.action);
        }
        if (this.cardType != null) {
            sb.append(", cardType=");
            sb.append(this.cardType);
        }
        if (this.extension != null) {
            sb.append(", extension=");
            sb.append(this.extension);
        }
        if (this.data != null) {
            sb.append(", cardData=");
            sb.append(this.data);
        }
        sb.append(", isExposed=");
        sb.append(this.isExposed);
        sb.append(", isFixed=");
        sb.append(this.isFixed);
        sb.append(", isIndependentContainer=");
        sb.append(this.isIndependentContainer);
        StringBuilder replace = sb.replace(0, 2, "Card{");
        replace.append('}');
        return replace.toString();
    }

    public Card(Integer num, List<CardAnnotation> list, List<Card> list2, String str, String str2, ExtensionMeta extensionMeta, ByteString byteString, boolean z, boolean z2, Long l, CardData cardData, boolean z3) {
        super(ADAPTER, byteString);
        this.cardId = num;
        this.annotation = Internal.immutableCopyOf("annotation", list);
        this.subcard = Internal.immutableCopyOf("subcard", list2);
        this.action = str;
        this.cardType = str2;
        this.extension = extensionMeta;
        this.isExposed = z;
        this.isFixed = z2;
        this.listId = l;
        this.data = cardData;
        this.isIndependentContainer = z3;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cardId = this.cardId;
        builder.annotation = Internal.copyOf("annotation", this.annotation);
        builder.subcard = Internal.copyOf("subcard", this.subcard);
        builder.action = this.action;
        builder.cardType = this.cardType;
        builder.extension = this.extension;
        builder.isExposed = this.isExposed;
        builder.isFixed = this.isFixed;
        builder.listId = this.listId;
        builder.data = this.data;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
