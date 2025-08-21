package com.wandoujia.em.common.proto;

import io.protostuff.UninitializedMessageException;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import o.dr4;
import o.nz2;
import o.pm3;
import o.vu6;
import o.xj5;
/* loaded from: classes4.dex */
public final class Card implements Externalizable, dr4, vu6 {
    static final Card DEFAULT_INSTANCE = new Card();
    private static final HashMap<String, Integer> __fieldMap;
    private String action;
    private List<CardAnnotation> annotation;
    private Integer cardId;
    private String cardType;
    private ExtensionMeta extension;
    private List<Card> subcard;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("cardId", 1);
        hashMap.put("annotation", 2);
        hashMap.put("subcard", 3);
        hashMap.put("action", 5);
        hashMap.put("cardType", 6);
        hashMap.put("extension", 7);
    }

    public Card() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static Card getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static vu6 getSchema() {
        return DEFAULT_INSTANCE;
    }

    @Override // o.dr4
    public vu6 cachedSchema() {
        return DEFAULT_INSTANCE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Card.class != obj.getClass()) {
            return false;
        }
        Card card = (Card) obj;
        if (a(this.cardId, card.cardId) && a(this.annotation, card.annotation) && a(this.subcard, card.subcard) && a(this.action, card.action) && a(this.cardType, card.cardType) && a(this.extension, card.extension)) {
            return true;
        }
        return false;
    }

    public String getAction() {
        return this.action;
    }

    public List<CardAnnotation> getAnnotationList() {
        return this.annotation;
    }

    public Integer getCardId() {
        return this.cardId;
    }

    public String getCardType() {
        return this.cardType;
    }

    public ExtensionMeta getExtension() {
        return this.extension;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        if (i != 6) {
                            if (i != 7) {
                                return null;
                            }
                            return "extension";
                        }
                        return "cardType";
                    }
                    return "action";
                }
                return "subcard";
            }
            return "annotation";
        }
        return "cardId";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public List<Card> getSubcardList() {
        return this.subcard;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.cardId, this.annotation, this.subcard, this.action, this.cardType, this.extension});
    }

    public String messageFullName() {
        return Card.class.getName();
    }

    public String messageName() {
        return Card.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setAnnotationList(List<CardAnnotation> list) {
        this.annotation = list;
    }

    public void setCardId(Integer num) {
        this.cardId = num;
    }

    public void setCardType(String str) {
        this.cardType = str;
    }

    public void setExtension(ExtensionMeta extensionMeta) {
        this.extension = extensionMeta;
    }

    public void setSubcardList(List<Card> list) {
        this.subcard = list;
    }

    public String toString() {
        return "Card{cardId=" + this.cardId + ", annotation=" + this.annotation + ", subcard=" + this.subcard + ", action=" + this.action + ", cardType=" + this.cardType + ", extension=" + this.extension + '}';
    }

    public Class<Card> typeClass() {
        return Card.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public Card(Integer num) {
        this.cardId = num;
    }

    @Override // o.vu6
    public boolean isInitialized(Card card) {
        return card.cardId != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, Card card) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                card.cardId = Integer.valueOf(pm3Var.readInt32());
            } else if (b == 2) {
                if (card.annotation == null) {
                    card.annotation = new ArrayList();
                }
                card.annotation.add(pm3Var.c(null, CardAnnotation.getSchema()));
            } else if (b == 3) {
                if (card.subcard == null) {
                    card.subcard = new ArrayList();
                }
                card.subcard.add(pm3Var.c(null, getSchema()));
            } else if (b == 5) {
                card.action = pm3Var.readString();
            } else if (b == 6) {
                card.cardType = pm3Var.readString();
            } else if (b != 7) {
                pm3Var.a(b, this);
            } else {
                card.extension = (ExtensionMeta) pm3Var.c(card.extension, ExtensionMeta.getSchema());
            }
        }
    }

    @Override // o.vu6
    public Card newMessage() {
        return new Card();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, Card card) throws IOException {
        Integer num = card.cardId;
        if (num != null) {
            xj5Var.f(1, num.intValue(), false);
            List<CardAnnotation> list = card.annotation;
            if (list != null) {
                for (CardAnnotation cardAnnotation : list) {
                    if (cardAnnotation != null) {
                        xj5Var.d(2, cardAnnotation, CardAnnotation.getSchema(), true);
                    }
                }
            }
            List<Card> list2 = card.subcard;
            if (list2 != null) {
                for (Card card2 : list2) {
                    if (card2 != null) {
                        xj5Var.d(3, card2, getSchema(), true);
                    }
                }
            }
            String str = card.action;
            if (str != null) {
                xj5Var.h(5, str, false);
            }
            String str2 = card.cardType;
            if (str2 != null) {
                xj5Var.h(6, str2, false);
            }
            ExtensionMeta extensionMeta = card.extension;
            if (extensionMeta != null) {
                xj5Var.d(7, extensionMeta, ExtensionMeta.getSchema(), false);
                return;
            }
            return;
        }
        throw new UninitializedMessageException(card);
    }
}
