package com.google.protobuf;

import com.google.protobuf.s;
import java.lang.reflect.Field;
import o.rg5;
/* loaded from: classes2.dex */
public final class o implements Comparable {
    private final Field cachedSizeField;
    private final boolean enforceUtf8;
    private final s.e enumVerifier;
    private final Field field;
    private final int fieldNumber;
    private final Object mapDefaultEntry;
    private final Class<?> messageClass;
    private final rg5 oneof;
    private final Class<?> oneofStoredType;
    private final Field presenceField;
    private final int presenceMask;
    private final boolean required;
    private final FieldType type;

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$FieldType;

        static {
            int[] iArr = new int[FieldType.values().length];
            $SwitchMap$com$google$protobuf$FieldType = iArr;
            try {
                iArr[FieldType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType[FieldType.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType[FieldType.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType[FieldType.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        private Field cachedSizeField;
        private boolean enforceUtf8;
        private s.e enumVerifier;
        private Field field;
        private int fieldNumber;
        private Object mapDefaultEntry;
        private rg5 oneof;
        private Class<?> oneofStoredType;
        private Field presenceField;
        private int presenceMask;
        private boolean required;
        private FieldType type;

        private b() {
        }

        public o build() {
            rg5 rg5Var = this.oneof;
            if (rg5Var != null) {
                return o.forOneofMemberField(this.fieldNumber, this.type, rg5Var, this.oneofStoredType, this.enforceUtf8, this.enumVerifier);
            }
            Object obj = this.mapDefaultEntry;
            if (obj != null) {
                return o.forMapField(this.field, this.fieldNumber, obj, this.enumVerifier);
            }
            Field field = this.presenceField;
            if (field != null) {
                if (this.required) {
                    return o.forProto2RequiredField(this.field, this.fieldNumber, this.type, field, this.presenceMask, this.enforceUtf8, this.enumVerifier);
                }
                return o.forProto2OptionalField(this.field, this.fieldNumber, this.type, field, this.presenceMask, this.enforceUtf8, this.enumVerifier);
            }
            s.e eVar = this.enumVerifier;
            if (eVar != null) {
                Field field2 = this.cachedSizeField;
                if (field2 == null) {
                    return o.forFieldWithEnumVerifier(this.field, this.fieldNumber, this.type, eVar);
                }
                return o.forPackedFieldWithEnumVerifier(this.field, this.fieldNumber, this.type, eVar, field2);
            }
            Field field3 = this.cachedSizeField;
            if (field3 == null) {
                return o.forField(this.field, this.fieldNumber, this.type, this.enforceUtf8);
            }
            return o.forPackedField(this.field, this.fieldNumber, this.type, field3);
        }

        public b withCachedSizeField(Field field) {
            this.cachedSizeField = field;
            return this;
        }

        public b withEnforceUtf8(boolean z) {
            this.enforceUtf8 = z;
            return this;
        }

        public b withEnumVerifier(s.e eVar) {
            this.enumVerifier = eVar;
            return this;
        }

        public b withField(Field field) {
            if (this.oneof == null) {
                this.field = field;
                return this;
            }
            throw new IllegalStateException("Cannot set field when building a oneof.");
        }

        public b withFieldNumber(int i) {
            this.fieldNumber = i;
            return this;
        }

        public b withMapDefaultEntry(Object obj) {
            this.mapDefaultEntry = obj;
            return this;
        }

        public b withOneof(rg5 rg5Var, Class<?> cls) {
            if (this.field == null && this.presenceField == null) {
                this.oneof = rg5Var;
                this.oneofStoredType = cls;
                return this;
            }
            throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
        }

        public b withPresence(Field field, int i) {
            this.presenceField = (Field) s.checkNotNull(field, "presenceField");
            this.presenceMask = i;
            return this;
        }

        public b withRequired(boolean z) {
            this.required = z;
            return this;
        }

        public b withType(FieldType fieldType) {
            this.type = fieldType;
            return this;
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    private o(Field field, int i, FieldType fieldType, Class<?> cls, Field field2, int i2, boolean z, boolean z2, rg5 rg5Var, Class<?> cls2, Object obj, s.e eVar, Field field3) {
        this.field = field;
        this.type = fieldType;
        this.messageClass = cls;
        this.fieldNumber = i;
        this.presenceField = field2;
        this.presenceMask = i2;
        this.required = z;
        this.enforceUtf8 = z2;
        this.oneof = rg5Var;
        this.oneofStoredType = cls2;
        this.mapDefaultEntry = obj;
        this.enumVerifier = eVar;
        this.cachedSizeField = field3;
    }

    private static void checkFieldNumber(int i) {
        if (i > 0) {
            return;
        }
        throw new IllegalArgumentException("fieldNumber must be positive: " + i);
    }

    public static o forField(Field field, int i, FieldType fieldType, boolean z) {
        checkFieldNumber(i);
        s.checkNotNull(field, "field");
        s.checkNotNull(fieldType, "fieldType");
        if (fieldType != FieldType.MESSAGE_LIST && fieldType != FieldType.GROUP_LIST) {
            return new o(field, i, fieldType, null, null, 0, false, z, null, null, null, null, null);
        }
        throw new IllegalStateException("Shouldn't be called for repeated message fields.");
    }

    public static o forFieldWithEnumVerifier(Field field, int i, FieldType fieldType, s.e eVar) {
        checkFieldNumber(i);
        s.checkNotNull(field, "field");
        return new o(field, i, fieldType, null, null, 0, false, false, null, null, null, eVar, null);
    }

    public static o forMapField(Field field, int i, Object obj, s.e eVar) {
        s.checkNotNull(obj, "mapDefaultEntry");
        checkFieldNumber(i);
        s.checkNotNull(field, "field");
        return new o(field, i, FieldType.MAP, null, null, 0, false, true, null, null, obj, eVar, null);
    }

    public static o forOneofMemberField(int i, FieldType fieldType, rg5 rg5Var, Class<?> cls, boolean z, s.e eVar) {
        checkFieldNumber(i);
        s.checkNotNull(fieldType, "fieldType");
        s.checkNotNull(rg5Var, "oneof");
        s.checkNotNull(cls, "oneofStoredType");
        if (fieldType.isScalar()) {
            return new o(null, i, fieldType, null, null, 0, false, z, rg5Var, cls, null, eVar, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + i + " is of type " + fieldType);
    }

    public static o forPackedField(Field field, int i, FieldType fieldType, Field field2) {
        checkFieldNumber(i);
        s.checkNotNull(field, "field");
        s.checkNotNull(fieldType, "fieldType");
        if (fieldType != FieldType.MESSAGE_LIST && fieldType != FieldType.GROUP_LIST) {
            return new o(field, i, fieldType, null, null, 0, false, false, null, null, null, null, field2);
        }
        throw new IllegalStateException("Shouldn't be called for repeated message fields.");
    }

    public static o forPackedFieldWithEnumVerifier(Field field, int i, FieldType fieldType, s.e eVar, Field field2) {
        checkFieldNumber(i);
        s.checkNotNull(field, "field");
        return new o(field, i, fieldType, null, null, 0, false, false, null, null, null, eVar, field2);
    }

    public static o forProto2OptionalField(Field field, int i, FieldType fieldType, Field field2, int i2, boolean z, s.e eVar) {
        checkFieldNumber(i);
        s.checkNotNull(field, "field");
        s.checkNotNull(fieldType, "fieldType");
        s.checkNotNull(field2, "presenceField");
        if (field2 != null && !isExactlyOneBitSet(i2)) {
            throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i2);
        }
        return new o(field, i, fieldType, null, field2, i2, false, z, null, null, null, eVar, null);
    }

    public static o forProto2RequiredField(Field field, int i, FieldType fieldType, Field field2, int i2, boolean z, s.e eVar) {
        checkFieldNumber(i);
        s.checkNotNull(field, "field");
        s.checkNotNull(fieldType, "fieldType");
        s.checkNotNull(field2, "presenceField");
        if (field2 != null && !isExactlyOneBitSet(i2)) {
            throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i2);
        }
        return new o(field, i, fieldType, null, field2, i2, true, z, null, null, null, eVar, null);
    }

    public static o forRepeatedMessageField(Field field, int i, FieldType fieldType, Class<?> cls) {
        checkFieldNumber(i);
        s.checkNotNull(field, "field");
        s.checkNotNull(fieldType, "fieldType");
        s.checkNotNull(cls, "messageClass");
        return new o(field, i, fieldType, cls, null, 0, false, false, null, null, null, null, null);
    }

    private static boolean isExactlyOneBitSet(int i) {
        return i != 0 && (i & (i + (-1))) == 0;
    }

    public static b newBuilder() {
        return new b(null);
    }

    public Field getCachedSizeField() {
        return this.cachedSizeField;
    }

    public s.e getEnumVerifier() {
        return this.enumVerifier;
    }

    public Field getField() {
        return this.field;
    }

    public int getFieldNumber() {
        return this.fieldNumber;
    }

    public Class<?> getListElementType() {
        return this.messageClass;
    }

    public Object getMapDefaultEntry() {
        return this.mapDefaultEntry;
    }

    public Class<?> getMessageFieldClass() {
        int i = a.$SwitchMap$com$google$protobuf$FieldType[this.type.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                return null;
            }
            return this.messageClass;
        }
        Field field = this.field;
        if (field != null) {
            return field.getType();
        }
        return this.oneofStoredType;
    }

    public rg5 getOneof() {
        return this.oneof;
    }

    public Class<?> getOneofStoredType() {
        return this.oneofStoredType;
    }

    public Field getPresenceField() {
        return this.presenceField;
    }

    public int getPresenceMask() {
        return this.presenceMask;
    }

    public FieldType getType() {
        return this.type;
    }

    public boolean isEnforceUtf8() {
        return this.enforceUtf8;
    }

    public boolean isRequired() {
        return this.required;
    }

    @Override // java.lang.Comparable
    public int compareTo(o oVar) {
        return this.fieldNumber - oVar.fieldNumber;
    }
}
