package com.wandoujia.em.common.proto;

import io.protostuff.UninitializedMessageException;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Arrays;
import java.util.HashMap;
import o.dr4;
import o.nz2;
import o.pm3;
import o.vu6;
import o.xj5;
/* loaded from: classes4.dex */
public final class CardAnnotation implements Externalizable, dr4, vu6 {
    static final CardAnnotation DEFAULT_INSTANCE = new CardAnnotation();
    private static final HashMap<String, Integer> __fieldMap;
    private String action;
    private Integer annotationId;
    private Double doubleValue;
    private Integer intValue;
    private Long longValue;
    private String stringValue;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("annotationId", 1);
        hashMap.put("stringValue", 2);
        hashMap.put("intValue", 3);
        hashMap.put("longValue", 4);
        hashMap.put("doubleValue", 5);
        hashMap.put("action", 6);
    }

    public CardAnnotation() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static CardAnnotation getDefaultInstance() {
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
        if (obj == null || CardAnnotation.class != obj.getClass()) {
            return false;
        }
        CardAnnotation cardAnnotation = (CardAnnotation) obj;
        if (a(this.annotationId, cardAnnotation.annotationId) && a(this.stringValue, cardAnnotation.stringValue) && a(this.intValue, cardAnnotation.intValue) && a(this.longValue, cardAnnotation.longValue) && a(this.doubleValue, cardAnnotation.doubleValue) && a(this.action, cardAnnotation.action)) {
            return true;
        }
        return false;
    }

    public String getAction() {
        return this.action;
    }

    public Integer getAnnotationId() {
        return this.annotationId;
    }

    public Double getDoubleValue() {
        return this.doubleValue;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "annotationId";
            case 2:
                return "stringValue";
            case 3:
                return "intValue";
            case 4:
                return "longValue";
            case 5:
                return "doubleValue";
            case 6:
                return "action";
            default:
                return null;
        }
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public Integer getIntValue() {
        return this.intValue;
    }

    public Long getLongValue() {
        return this.longValue;
    }

    public String getStringValue() {
        return this.stringValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.annotationId, this.stringValue, this.intValue, this.longValue, this.doubleValue, this.action});
    }

    public String messageFullName() {
        return CardAnnotation.class.getName();
    }

    public String messageName() {
        return CardAnnotation.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setAnnotationId(Integer num) {
        this.annotationId = num;
    }

    public void setDoubleValue(Double d) {
        this.doubleValue = d;
    }

    public void setIntValue(Integer num) {
        this.intValue = num;
    }

    public void setLongValue(Long l) {
        this.longValue = l;
    }

    public void setStringValue(String str) {
        this.stringValue = str;
    }

    public String toString() {
        return "CardAnnotation{annotationId=" + this.annotationId + ", stringValue=" + this.stringValue + ", intValue=" + this.intValue + ", longValue=" + this.longValue + ", doubleValue=" + this.doubleValue + ", action=" + this.action + '}';
    }

    public Class<CardAnnotation> typeClass() {
        return CardAnnotation.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public CardAnnotation(Integer num) {
        this.annotationId = num;
    }

    @Override // o.vu6
    public boolean isInitialized(CardAnnotation cardAnnotation) {
        return cardAnnotation.annotationId != null;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, CardAnnotation cardAnnotation) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    cardAnnotation.annotationId = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 2:
                    cardAnnotation.stringValue = pm3Var.readString();
                    break;
                case 3:
                    cardAnnotation.intValue = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 4:
                    cardAnnotation.longValue = Long.valueOf(pm3Var.readInt64());
                    break;
                case 5:
                    cardAnnotation.doubleValue = Double.valueOf(pm3Var.readDouble());
                    break;
                case 6:
                    cardAnnotation.action = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public CardAnnotation newMessage() {
        return new CardAnnotation();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, CardAnnotation cardAnnotation) throws IOException {
        Integer num = cardAnnotation.annotationId;
        if (num != null) {
            xj5Var.f(1, num.intValue(), false);
            String str = cardAnnotation.stringValue;
            if (str != null) {
                xj5Var.h(2, str, false);
            }
            Integer num2 = cardAnnotation.intValue;
            if (num2 != null) {
                xj5Var.f(3, num2.intValue(), false);
            }
            Long l = cardAnnotation.longValue;
            if (l != null) {
                xj5Var.b(4, l.longValue(), false);
            }
            Double d = cardAnnotation.doubleValue;
            if (d != null) {
                xj5Var.g(5, d.doubleValue(), false);
            }
            String str2 = cardAnnotation.action;
            if (str2 != null) {
                xj5Var.h(6, str2, false);
                return;
            }
            return;
        }
        throw new UninitializedMessageException(cardAnnotation);
    }
}
