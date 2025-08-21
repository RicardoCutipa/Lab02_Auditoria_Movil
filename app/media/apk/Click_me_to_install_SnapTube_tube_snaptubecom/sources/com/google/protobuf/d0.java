package com.google.protobuf;

import com.google.protobuf.ByteString;
import com.google.protobuf.WireFormat;
import com.google.protobuf.Writer;
import com.google.protobuf.d;
import com.google.protobuf.s;
import com.google.protobuf.y;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o.br7;
import o.i45;
import o.ir4;
import o.yb6;
import sun.misc.Unsafe;
/* loaded from: classes2.dex */
public final class d0 implements i0 {
    private static final int ENFORCE_UTF8_MASK = 536870912;
    private static final int FIELD_TYPE_MASK = 267386880;
    private static final int INTS_PER_FIELD = 3;
    private static final int NO_PRESENCE_SENTINEL = 1048575;
    private static final int OFFSET_BITS = 20;
    private static final int OFFSET_MASK = 1048575;
    static final int ONEOF_TYPE_OFFSET = 51;
    private static final int REQUIRED_MASK = 268435456;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final b0 defaultInstance;
    private final m extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final w listFieldSchema;
    private final boolean lite;
    private final z mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final i45 newInstanceSchema;
    private final Object[] objects;
    private final boolean proto3;
    private final int repeatedFieldOffsetStart;
    private final l0 unknownFieldSchema;
    private final boolean useCachedSizeField;
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final Unsafe UNSAFE = o0.getUnsafe();

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private d0(int[] iArr, Object[] objArr, int i, int i2, b0 b0Var, boolean z, boolean z2, int[] iArr2, int i3, int i4, i45 i45Var, w wVar, l0 l0Var, m mVar, z zVar) {
        boolean z3;
        this.buffer = iArr;
        this.objects = objArr;
        this.minFieldNumber = i;
        this.maxFieldNumber = i2;
        this.lite = b0Var instanceof GeneratedMessageLite;
        this.proto3 = z;
        if (mVar != null && mVar.hasExtensions(b0Var)) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.hasExtensions = z3;
        this.useCachedSizeField = z2;
        this.intArray = iArr2;
        this.checkInitializedCount = i3;
        this.repeatedFieldOffsetStart = i4;
        this.newInstanceSchema = i45Var;
        this.listFieldSchema = wVar;
        this.unknownFieldSchema = l0Var;
        this.extensionSchema = mVar;
        this.defaultInstance = b0Var;
        this.mapFieldSchema = zVar;
    }

    private boolean arePresentForEquals(Object obj, Object obj2, int i) {
        if (isFieldPresent(obj, i) == isFieldPresent(obj2, i)) {
            return true;
        }
        return false;
    }

    private static <T> boolean booleanAt(T t, long j) {
        return o0.getBoolean(t, j);
    }

    private static void checkMutable(Object obj) {
        if (isMutable(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.util.Map, java.util.Map<K, V>] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    private <K, V> int decodeMapEntry(byte[] bArr, int i, int i2, y.b bVar, Map<K, V> map, d.b bVar2) throws IOException {
        int i3;
        int decodeVarint32 = d.decodeVarint32(bArr, i, bVar2);
        int i4 = bVar2.int1;
        if (i4 >= 0 && i4 <= i2 - decodeVarint32) {
            int i5 = decodeVarint32 + i4;
            Object obj = bVar.defaultKey;
            Object obj2 = bVar.defaultValue;
            while (decodeVarint32 < i5) {
                int i6 = decodeVarint32 + 1;
                byte b = bArr[decodeVarint32];
                if (b < 0) {
                    i3 = d.decodeVarint32(b, bArr, i6, bVar2);
                    b = bVar2.int1;
                } else {
                    i3 = i6;
                }
                int i7 = b >>> 3;
                int i8 = b & 7;
                if (i7 != 1) {
                    if (i7 == 2 && i8 == bVar.valueType.getWireType()) {
                        decodeVarint32 = decodeMapEntryValue(bArr, i3, i2, bVar.valueType, bVar.defaultValue.getClass(), bVar2);
                        obj2 = bVar2.object1;
                    }
                    decodeVarint32 = d.skipField(b, bArr, i3, i2, bVar2);
                } else if (i8 == bVar.keyType.getWireType()) {
                    decodeVarint32 = decodeMapEntryValue(bArr, i3, i2, bVar.keyType, null, bVar2);
                    obj = bVar2.object1;
                } else {
                    decodeVarint32 = d.skipField(b, bArr, i3, i2, bVar2);
                }
            }
            if (decodeVarint32 == i5) {
                map.put(obj, obj2);
                return i5;
            }
            throw InvalidProtocolBufferException.parseFailure();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    private int decodeMapEntryValue(byte[] bArr, int i, int i2, WireFormat.FieldType fieldType, Class<?> cls, d.b bVar) throws IOException {
        boolean z;
        switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                int decodeVarint64 = d.decodeVarint64(bArr, i, bVar);
                if (bVar.long1 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                bVar.object1 = Boolean.valueOf(z);
                return decodeVarint64;
            case 2:
                return d.decodeBytes(bArr, i, bVar);
            case 3:
                bVar.object1 = Double.valueOf(d.decodeDouble(bArr, i));
                return i + 8;
            case 4:
            case 5:
                bVar.object1 = Integer.valueOf(d.decodeFixed32(bArr, i));
                return i + 4;
            case 6:
            case 7:
                bVar.object1 = Long.valueOf(d.decodeFixed64(bArr, i));
                return i + 8;
            case 8:
                bVar.object1 = Float.valueOf(d.decodeFloat(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int decodeVarint32 = d.decodeVarint32(bArr, i, bVar);
                bVar.object1 = Integer.valueOf(bVar.int1);
                return decodeVarint32;
            case 12:
            case 13:
                int decodeVarint642 = d.decodeVarint64(bArr, i, bVar);
                bVar.object1 = Long.valueOf(bVar.long1);
                return decodeVarint642;
            case 14:
                return d.decodeMessageField(f0.getInstance().schemaFor((Class) cls), bArr, i, i2, bVar);
            case 15:
                int decodeVarint322 = d.decodeVarint32(bArr, i, bVar);
                bVar.object1 = Integer.valueOf(f.decodeZigZag32(bVar.int1));
                return decodeVarint322;
            case 16:
                int decodeVarint643 = d.decodeVarint64(bArr, i, bVar);
                bVar.object1 = Long.valueOf(f.decodeZigZag64(bVar.long1));
                return decodeVarint643;
            case 17:
                return d.decodeStringRequireUtf8(bArr, i, bVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static <T> double doubleAt(T t, long j) {
        return o0.getDouble(t, j);
    }

    private <UT, UB> UB filterMapUnknownEnumValues(Object obj, int i, UB ub, l0 l0Var, Object obj2) {
        int numberAt = numberAt(i);
        Object object = o0.getObject(obj, offset(typeAndOffsetAt(i)));
        if (object == null) {
            return ub;
        }
        s.e enumFieldVerifier = getEnumFieldVerifier(i);
        if (enumFieldVerifier == null) {
            return ub;
        }
        return (UB) filterUnknownEnumMap(i, numberAt, this.mapFieldSchema.forMutableMapData(object), enumFieldVerifier, ub, l0Var, obj2);
    }

    private <K, V, UT, UB> UB filterUnknownEnumMap(int i, int i2, Map<K, V> map, s.e eVar, UB ub, l0 l0Var, Object obj) {
        y.b forMapMetadata = this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i));
        Iterator<Map.Entry<K, V>> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<K, V> next = it2.next();
            if (!eVar.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = (UB) l0Var.getBuilderFromMessage(obj);
                }
                ByteString.g newCodedBuilder = ByteString.newCodedBuilder(y.computeSerializedSize(forMapMetadata, next.getKey(), next.getValue()));
                try {
                    y.writeTo(newCodedBuilder.getCodedOutput(), forMapMetadata, next.getKey(), next.getValue());
                    l0Var.addLengthDelimited(ub, i2, newCodedBuilder.build());
                    it2.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    private static <T> float floatAt(T t, long j) {
        return o0.getFloat(t, j);
    }

    private s.e getEnumFieldVerifier(int i) {
        return (s.e) this.objects[((i / 3) * 2) + 1];
    }

    private Object getMapFieldDefaultEntry(int i) {
        return this.objects[(i / 3) * 2];
    }

    private i0 getMessageFieldSchema(int i) {
        int i2 = (i / 3) * 2;
        i0 i0Var = (i0) this.objects[i2];
        if (i0Var != null) {
            return i0Var;
        }
        i0 schemaFor = f0.getInstance().schemaFor((Class) this.objects[i2 + 1]);
        this.objects[i2] = schemaFor;
        return schemaFor;
    }

    public static m0 getMutableUnknownFields(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        m0 m0Var = generatedMessageLite.unknownFields;
        if (m0Var == m0.getDefaultInstance()) {
            m0 newInstance = m0.newInstance();
            generatedMessageLite.unknownFields = newInstance;
            return newInstance;
        }
        return m0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int getSerializedSizeProto2(Object obj) {
        int i;
        int i2;
        int computeDoubleSize;
        int computeBoolSize;
        int computeSFixed32Size;
        int computeSizeFixed64ListNoTag;
        int computeTagSize;
        int computeUInt32SizeNoTag;
        Unsafe unsafe = UNSAFE;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        int i7 = 0;
        while (i4 < this.buffer.length) {
            int typeAndOffsetAt = typeAndOffsetAt(i4);
            int numberAt = numberAt(i4);
            int type = type(typeAndOffsetAt);
            if (type <= 17) {
                i = this.buffer[i4 + 2];
                int i8 = i & i3;
                i2 = 1 << (i >>> 20);
                if (i8 != i6) {
                    i7 = unsafe.getInt(obj, i8);
                    i6 = i8;
                }
            } else {
                if (this.useCachedSizeField && type >= FieldType.DOUBLE_LIST_PACKED.id() && type <= FieldType.SINT64_LIST_PACKED.id()) {
                    i = this.buffer[i4 + 2] & i3;
                } else {
                    i = 0;
                }
                i2 = 0;
            }
            long offset = offset(typeAndOffsetAt);
            switch (type) {
                case 0:
                    if ((i7 & i2) == 0) {
                        break;
                    } else {
                        computeDoubleSize = CodedOutputStream.computeDoubleSize(numberAt, 0.0d);
                        i5 += computeDoubleSize;
                        break;
                    }
                case 1:
                    if ((i7 & i2) == 0) {
                        break;
                    } else {
                        computeDoubleSize = CodedOutputStream.computeFloatSize(numberAt, 0.0f);
                        i5 += computeDoubleSize;
                        break;
                    }
                case 2:
                    if ((i7 & i2) == 0) {
                        break;
                    } else {
                        computeDoubleSize = CodedOutputStream.computeInt64Size(numberAt, unsafe.getLong(obj, offset));
                        i5 += computeDoubleSize;
                        break;
                    }
                case 3:
                    if ((i7 & i2) == 0) {
                        break;
                    } else {
                        computeDoubleSize = CodedOutputStream.computeUInt64Size(numberAt, unsafe.getLong(obj, offset));
                        i5 += computeDoubleSize;
                        break;
                    }
                case 4:
                    if ((i7 & i2) == 0) {
                        break;
                    } else {
                        computeDoubleSize = CodedOutputStream.computeInt32Size(numberAt, unsafe.getInt(obj, offset));
                        i5 += computeDoubleSize;
                        break;
                    }
                case 5:
                    if ((i7 & i2) == 0) {
                        break;
                    } else {
                        computeDoubleSize = CodedOutputStream.computeFixed64Size(numberAt, 0L);
                        i5 += computeDoubleSize;
                        break;
                    }
                case 6:
                    if ((i7 & i2) != 0) {
                        computeDoubleSize = CodedOutputStream.computeFixed32Size(numberAt, 0);
                        i5 += computeDoubleSize;
                        break;
                    }
                    break;
                case 7:
                    if ((i7 & i2) != 0) {
                        computeBoolSize = CodedOutputStream.computeBoolSize(numberAt, true);
                        i5 += computeBoolSize;
                    }
                    break;
                case 8:
                    if ((i7 & i2) != 0) {
                        Object object = unsafe.getObject(obj, offset);
                        if (object instanceof ByteString) {
                            computeBoolSize = CodedOutputStream.computeBytesSize(numberAt, (ByteString) object);
                        } else {
                            computeBoolSize = CodedOutputStream.computeStringSize(numberAt, (String) object);
                        }
                        i5 += computeBoolSize;
                    }
                    break;
                case 9:
                    if ((i7 & i2) != 0) {
                        computeBoolSize = j0.computeSizeMessage(numberAt, unsafe.getObject(obj, offset), getMessageFieldSchema(i4));
                        i5 += computeBoolSize;
                    }
                    break;
                case 10:
                    if ((i7 & i2) != 0) {
                        computeBoolSize = CodedOutputStream.computeBytesSize(numberAt, (ByteString) unsafe.getObject(obj, offset));
                        i5 += computeBoolSize;
                    }
                    break;
                case 11:
                    if ((i7 & i2) != 0) {
                        computeBoolSize = CodedOutputStream.computeUInt32Size(numberAt, unsafe.getInt(obj, offset));
                        i5 += computeBoolSize;
                    }
                    break;
                case 12:
                    if ((i7 & i2) != 0) {
                        computeBoolSize = CodedOutputStream.computeEnumSize(numberAt, unsafe.getInt(obj, offset));
                        i5 += computeBoolSize;
                    }
                    break;
                case 13:
                    if ((i7 & i2) != 0) {
                        computeSFixed32Size = CodedOutputStream.computeSFixed32Size(numberAt, 0);
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 14:
                    if ((i7 & i2) != 0) {
                        computeBoolSize = CodedOutputStream.computeSFixed64Size(numberAt, 0L);
                        i5 += computeBoolSize;
                    }
                    break;
                case 15:
                    if ((i7 & i2) != 0) {
                        computeBoolSize = CodedOutputStream.computeSInt32Size(numberAt, unsafe.getInt(obj, offset));
                        i5 += computeBoolSize;
                    }
                    break;
                case 16:
                    if ((i7 & i2) != 0) {
                        computeBoolSize = CodedOutputStream.computeSInt64Size(numberAt, unsafe.getLong(obj, offset));
                        i5 += computeBoolSize;
                    }
                    break;
                case 17:
                    if ((i7 & i2) != 0) {
                        computeBoolSize = CodedOutputStream.computeGroupSize(numberAt, (b0) unsafe.getObject(obj, offset), getMessageFieldSchema(i4));
                        i5 += computeBoolSize;
                    }
                    break;
                case 18:
                    computeBoolSize = j0.computeSizeFixed64List(numberAt, (List) unsafe.getObject(obj, offset), false);
                    i5 += computeBoolSize;
                    break;
                case 19:
                    computeBoolSize = j0.computeSizeFixed32List(numberAt, (List) unsafe.getObject(obj, offset), false);
                    i5 += computeBoolSize;
                    break;
                case 20:
                    computeBoolSize = j0.computeSizeInt64List(numberAt, (List) unsafe.getObject(obj, offset), false);
                    i5 += computeBoolSize;
                    break;
                case 21:
                    computeBoolSize = j0.computeSizeUInt64List(numberAt, (List) unsafe.getObject(obj, offset), false);
                    i5 += computeBoolSize;
                    break;
                case 22:
                    computeBoolSize = j0.computeSizeInt32List(numberAt, (List) unsafe.getObject(obj, offset), false);
                    i5 += computeBoolSize;
                    break;
                case 23:
                    computeBoolSize = j0.computeSizeFixed64List(numberAt, (List) unsafe.getObject(obj, offset), false);
                    i5 += computeBoolSize;
                    break;
                case 24:
                    computeBoolSize = j0.computeSizeFixed32List(numberAt, (List) unsafe.getObject(obj, offset), false);
                    i5 += computeBoolSize;
                    break;
                case 25:
                    computeBoolSize = j0.computeSizeBoolList(numberAt, (List) unsafe.getObject(obj, offset), false);
                    i5 += computeBoolSize;
                    break;
                case 26:
                    computeBoolSize = j0.computeSizeStringList(numberAt, (List) unsafe.getObject(obj, offset));
                    i5 += computeBoolSize;
                    break;
                case 27:
                    computeBoolSize = j0.computeSizeMessageList(numberAt, (List) unsafe.getObject(obj, offset), getMessageFieldSchema(i4));
                    i5 += computeBoolSize;
                    break;
                case 28:
                    computeBoolSize = j0.computeSizeByteStringList(numberAt, (List) unsafe.getObject(obj, offset));
                    i5 += computeBoolSize;
                    break;
                case 29:
                    computeBoolSize = j0.computeSizeUInt32List(numberAt, (List) unsafe.getObject(obj, offset), false);
                    i5 += computeBoolSize;
                    break;
                case 30:
                    computeBoolSize = j0.computeSizeEnumList(numberAt, (List) unsafe.getObject(obj, offset), false);
                    i5 += computeBoolSize;
                    break;
                case 31:
                    computeBoolSize = j0.computeSizeFixed32List(numberAt, (List) unsafe.getObject(obj, offset), false);
                    i5 += computeBoolSize;
                    break;
                case 32:
                    computeBoolSize = j0.computeSizeFixed64List(numberAt, (List) unsafe.getObject(obj, offset), false);
                    i5 += computeBoolSize;
                    break;
                case 33:
                    computeBoolSize = j0.computeSizeSInt32List(numberAt, (List) unsafe.getObject(obj, offset), false);
                    i5 += computeBoolSize;
                    break;
                case 34:
                    computeBoolSize = j0.computeSizeSInt64List(numberAt, (List) unsafe.getObject(obj, offset), false);
                    i5 += computeBoolSize;
                    break;
                case 35:
                    computeSizeFixed64ListNoTag = j0.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSFixed32Size = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 36:
                    computeSizeFixed64ListNoTag = j0.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSFixed32Size = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 37:
                    computeSizeFixed64ListNoTag = j0.computeSizeInt64ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSFixed32Size = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 38:
                    computeSizeFixed64ListNoTag = j0.computeSizeUInt64ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSFixed32Size = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 39:
                    computeSizeFixed64ListNoTag = j0.computeSizeInt32ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSFixed32Size = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 40:
                    computeSizeFixed64ListNoTag = j0.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSFixed32Size = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 41:
                    computeSizeFixed64ListNoTag = j0.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSFixed32Size = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 42:
                    computeSizeFixed64ListNoTag = j0.computeSizeBoolListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSFixed32Size = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 43:
                    computeSizeFixed64ListNoTag = j0.computeSizeUInt32ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSFixed32Size = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 44:
                    computeSizeFixed64ListNoTag = j0.computeSizeEnumListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSFixed32Size = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 45:
                    computeSizeFixed64ListNoTag = j0.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSFixed32Size = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 46:
                    computeSizeFixed64ListNoTag = j0.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSFixed32Size = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 47:
                    computeSizeFixed64ListNoTag = j0.computeSizeSInt32ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSFixed32Size = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 48:
                    computeSizeFixed64ListNoTag = j0.computeSizeSInt64ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeSFixed32Size = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 49:
                    computeBoolSize = j0.computeSizeGroupList(numberAt, (List) unsafe.getObject(obj, offset), getMessageFieldSchema(i4));
                    i5 += computeBoolSize;
                    break;
                case 50:
                    computeBoolSize = this.mapFieldSchema.getSerializedSize(numberAt, unsafe.getObject(obj, offset), getMapFieldDefaultEntry(i4));
                    i5 += computeBoolSize;
                    break;
                case 51:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = CodedOutputStream.computeDoubleSize(numberAt, 0.0d);
                        i5 += computeBoolSize;
                    }
                    break;
                case 52:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = CodedOutputStream.computeFloatSize(numberAt, 0.0f);
                        i5 += computeBoolSize;
                    }
                    break;
                case 53:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = CodedOutputStream.computeInt64Size(numberAt, oneofLongAt(obj, offset));
                        i5 += computeBoolSize;
                    }
                    break;
                case 54:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = CodedOutputStream.computeUInt64Size(numberAt, oneofLongAt(obj, offset));
                        i5 += computeBoolSize;
                    }
                    break;
                case 55:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = CodedOutputStream.computeInt32Size(numberAt, oneofIntAt(obj, offset));
                        i5 += computeBoolSize;
                    }
                    break;
                case 56:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = CodedOutputStream.computeFixed64Size(numberAt, 0L);
                        i5 += computeBoolSize;
                    }
                    break;
                case 57:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeSFixed32Size = CodedOutputStream.computeFixed32Size(numberAt, 0);
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 58:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = CodedOutputStream.computeBoolSize(numberAt, true);
                        i5 += computeBoolSize;
                    }
                    break;
                case 59:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        Object object2 = unsafe.getObject(obj, offset);
                        if (object2 instanceof ByteString) {
                            computeBoolSize = CodedOutputStream.computeBytesSize(numberAt, (ByteString) object2);
                        } else {
                            computeBoolSize = CodedOutputStream.computeStringSize(numberAt, (String) object2);
                        }
                        i5 += computeBoolSize;
                    }
                    break;
                case 60:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = j0.computeSizeMessage(numberAt, unsafe.getObject(obj, offset), getMessageFieldSchema(i4));
                        i5 += computeBoolSize;
                    }
                    break;
                case 61:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = CodedOutputStream.computeBytesSize(numberAt, (ByteString) unsafe.getObject(obj, offset));
                        i5 += computeBoolSize;
                    }
                    break;
                case 62:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = CodedOutputStream.computeUInt32Size(numberAt, oneofIntAt(obj, offset));
                        i5 += computeBoolSize;
                    }
                    break;
                case 63:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = CodedOutputStream.computeEnumSize(numberAt, oneofIntAt(obj, offset));
                        i5 += computeBoolSize;
                    }
                    break;
                case 64:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeSFixed32Size = CodedOutputStream.computeSFixed32Size(numberAt, 0);
                        i5 += computeSFixed32Size;
                    }
                    break;
                case 65:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = CodedOutputStream.computeSFixed64Size(numberAt, 0L);
                        i5 += computeBoolSize;
                    }
                    break;
                case 66:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = CodedOutputStream.computeSInt32Size(numberAt, oneofIntAt(obj, offset));
                        i5 += computeBoolSize;
                    }
                    break;
                case 67:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = CodedOutputStream.computeSInt64Size(numberAt, oneofLongAt(obj, offset));
                        i5 += computeBoolSize;
                    }
                    break;
                case 68:
                    if (isOneofPresent(obj, numberAt, i4)) {
                        computeBoolSize = CodedOutputStream.computeGroupSize(numberAt, (b0) unsafe.getObject(obj, offset), getMessageFieldSchema(i4));
                        i5 += computeBoolSize;
                    }
                    break;
            }
            i4 += 3;
            i3 = 1048575;
        }
        int unknownFieldsSerializedSize = i5 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, obj);
        if (this.hasExtensions) {
            return unknownFieldsSerializedSize + this.extensionSchema.getExtensions(obj).getSerializedSize();
        }
        return unknownFieldsSerializedSize;
    }

    private int getSerializedSizeProto3(Object obj) {
        int i;
        int computeDoubleSize;
        int computeSizeFixed64ListNoTag;
        int computeTagSize;
        int computeUInt32SizeNoTag;
        Unsafe unsafe = UNSAFE;
        int i2 = 0;
        for (int i3 = 0; i3 < this.buffer.length; i3 += 3) {
            int typeAndOffsetAt = typeAndOffsetAt(i3);
            int type = type(typeAndOffsetAt);
            int numberAt = numberAt(i3);
            long offset = offset(typeAndOffsetAt);
            if (type >= FieldType.DOUBLE_LIST_PACKED.id() && type <= FieldType.SINT64_LIST_PACKED.id()) {
                i = this.buffer[i3 + 2] & 1048575;
            } else {
                i = 0;
            }
            switch (type) {
                case 0:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeDoubleSize(numberAt, 0.0d);
                        break;
                    } else {
                        continue;
                    }
                case 1:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeFloatSize(numberAt, 0.0f);
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeInt64Size(numberAt, o0.getLong(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeUInt64Size(numberAt, o0.getLong(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeInt32Size(numberAt, o0.getInt(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeFixed64Size(numberAt, 0L);
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeFixed32Size(numberAt, 0);
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeBoolSize(numberAt, true);
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    if (isFieldPresent(obj, i3)) {
                        Object object = o0.getObject(obj, offset);
                        if (object instanceof ByteString) {
                            computeDoubleSize = CodedOutputStream.computeBytesSize(numberAt, (ByteString) object);
                            break;
                        } else {
                            computeDoubleSize = CodedOutputStream.computeStringSize(numberAt, (String) object);
                            break;
                        }
                    } else {
                        continue;
                    }
                case 9:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = j0.computeSizeMessage(numberAt, o0.getObject(obj, offset), getMessageFieldSchema(i3));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeBytesSize(numberAt, (ByteString) o0.getObject(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeUInt32Size(numberAt, o0.getInt(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeEnumSize(numberAt, o0.getInt(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeSFixed32Size(numberAt, 0);
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeSFixed64Size(numberAt, 0L);
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeSInt32Size(numberAt, o0.getInt(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeSInt64Size(numberAt, o0.getLong(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 17:
                    if (isFieldPresent(obj, i3)) {
                        computeDoubleSize = CodedOutputStream.computeGroupSize(numberAt, (b0) o0.getObject(obj, offset), getMessageFieldSchema(i3));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    computeDoubleSize = j0.computeSizeFixed64List(numberAt, listAt(obj, offset), false);
                    break;
                case 19:
                    computeDoubleSize = j0.computeSizeFixed32List(numberAt, listAt(obj, offset), false);
                    break;
                case 20:
                    computeDoubleSize = j0.computeSizeInt64List(numberAt, listAt(obj, offset), false);
                    break;
                case 21:
                    computeDoubleSize = j0.computeSizeUInt64List(numberAt, listAt(obj, offset), false);
                    break;
                case 22:
                    computeDoubleSize = j0.computeSizeInt32List(numberAt, listAt(obj, offset), false);
                    break;
                case 23:
                    computeDoubleSize = j0.computeSizeFixed64List(numberAt, listAt(obj, offset), false);
                    break;
                case 24:
                    computeDoubleSize = j0.computeSizeFixed32List(numberAt, listAt(obj, offset), false);
                    break;
                case 25:
                    computeDoubleSize = j0.computeSizeBoolList(numberAt, listAt(obj, offset), false);
                    break;
                case 26:
                    computeDoubleSize = j0.computeSizeStringList(numberAt, listAt(obj, offset));
                    break;
                case 27:
                    computeDoubleSize = j0.computeSizeMessageList(numberAt, listAt(obj, offset), getMessageFieldSchema(i3));
                    break;
                case 28:
                    computeDoubleSize = j0.computeSizeByteStringList(numberAt, listAt(obj, offset));
                    break;
                case 29:
                    computeDoubleSize = j0.computeSizeUInt32List(numberAt, listAt(obj, offset), false);
                    break;
                case 30:
                    computeDoubleSize = j0.computeSizeEnumList(numberAt, listAt(obj, offset), false);
                    break;
                case 31:
                    computeDoubleSize = j0.computeSizeFixed32List(numberAt, listAt(obj, offset), false);
                    break;
                case 32:
                    computeDoubleSize = j0.computeSizeFixed64List(numberAt, listAt(obj, offset), false);
                    break;
                case 33:
                    computeDoubleSize = j0.computeSizeSInt32List(numberAt, listAt(obj, offset), false);
                    break;
                case 34:
                    computeDoubleSize = j0.computeSizeSInt64List(numberAt, listAt(obj, offset), false);
                    break;
                case 35:
                    computeSizeFixed64ListNoTag = j0.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeDoubleSize = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    } else {
                        continue;
                    }
                case 36:
                    computeSizeFixed64ListNoTag = j0.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeDoubleSize = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    } else {
                        continue;
                    }
                case 37:
                    computeSizeFixed64ListNoTag = j0.computeSizeInt64ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeDoubleSize = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    } else {
                        continue;
                    }
                case 38:
                    computeSizeFixed64ListNoTag = j0.computeSizeUInt64ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeDoubleSize = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    } else {
                        continue;
                    }
                case 39:
                    computeSizeFixed64ListNoTag = j0.computeSizeInt32ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeDoubleSize = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    } else {
                        continue;
                    }
                case 40:
                    computeSizeFixed64ListNoTag = j0.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeDoubleSize = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    } else {
                        continue;
                    }
                case 41:
                    computeSizeFixed64ListNoTag = j0.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeDoubleSize = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    } else {
                        continue;
                    }
                case 42:
                    computeSizeFixed64ListNoTag = j0.computeSizeBoolListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeDoubleSize = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    } else {
                        continue;
                    }
                case 43:
                    computeSizeFixed64ListNoTag = j0.computeSizeUInt32ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeDoubleSize = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    } else {
                        continue;
                    }
                case 44:
                    computeSizeFixed64ListNoTag = j0.computeSizeEnumListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeDoubleSize = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    } else {
                        continue;
                    }
                case 45:
                    computeSizeFixed64ListNoTag = j0.computeSizeFixed32ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeDoubleSize = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    } else {
                        continue;
                    }
                case 46:
                    computeSizeFixed64ListNoTag = j0.computeSizeFixed64ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeDoubleSize = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    } else {
                        continue;
                    }
                case 47:
                    computeSizeFixed64ListNoTag = j0.computeSizeSInt32ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeDoubleSize = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    } else {
                        continue;
                    }
                case 48:
                    computeSizeFixed64ListNoTag = j0.computeSizeSInt64ListNoTag((List) unsafe.getObject(obj, offset));
                    if (computeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(obj, i, computeSizeFixed64ListNoTag);
                        }
                        computeTagSize = CodedOutputStream.computeTagSize(numberAt);
                        computeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag);
                        computeDoubleSize = computeTagSize + computeUInt32SizeNoTag + computeSizeFixed64ListNoTag;
                        break;
                    } else {
                        continue;
                    }
                case 49:
                    computeDoubleSize = j0.computeSizeGroupList(numberAt, listAt(obj, offset), getMessageFieldSchema(i3));
                    break;
                case 50:
                    computeDoubleSize = this.mapFieldSchema.getSerializedSize(numberAt, o0.getObject(obj, offset), getMapFieldDefaultEntry(i3));
                    break;
                case 51:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeDoubleSize(numberAt, 0.0d);
                        break;
                    } else {
                        continue;
                    }
                case 52:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeFloatSize(numberAt, 0.0f);
                        break;
                    } else {
                        continue;
                    }
                case 53:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeInt64Size(numberAt, oneofLongAt(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 54:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeUInt64Size(numberAt, oneofLongAt(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 55:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeInt32Size(numberAt, oneofIntAt(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 56:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeFixed64Size(numberAt, 0L);
                        break;
                    } else {
                        continue;
                    }
                case 57:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeFixed32Size(numberAt, 0);
                        break;
                    } else {
                        continue;
                    }
                case 58:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeBoolSize(numberAt, true);
                        break;
                    } else {
                        continue;
                    }
                case 59:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        Object object2 = o0.getObject(obj, offset);
                        if (object2 instanceof ByteString) {
                            computeDoubleSize = CodedOutputStream.computeBytesSize(numberAt, (ByteString) object2);
                            break;
                        } else {
                            computeDoubleSize = CodedOutputStream.computeStringSize(numberAt, (String) object2);
                            break;
                        }
                    } else {
                        continue;
                    }
                case 60:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = j0.computeSizeMessage(numberAt, o0.getObject(obj, offset), getMessageFieldSchema(i3));
                        break;
                    } else {
                        continue;
                    }
                case 61:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeBytesSize(numberAt, (ByteString) o0.getObject(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 62:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeUInt32Size(numberAt, oneofIntAt(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 63:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeEnumSize(numberAt, oneofIntAt(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 64:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeSFixed32Size(numberAt, 0);
                        break;
                    } else {
                        continue;
                    }
                case 65:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeSFixed64Size(numberAt, 0L);
                        break;
                    } else {
                        continue;
                    }
                case 66:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeSInt32Size(numberAt, oneofIntAt(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 67:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeSInt64Size(numberAt, oneofLongAt(obj, offset));
                        break;
                    } else {
                        continue;
                    }
                case 68:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        computeDoubleSize = CodedOutputStream.computeGroupSize(numberAt, (b0) o0.getObject(obj, offset), getMessageFieldSchema(i3));
                        break;
                    } else {
                        continue;
                    }
                default:
            }
            i2 += computeDoubleSize;
        }
        return i2 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, obj);
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(l0 l0Var, Object obj) {
        return l0Var.getSerializedSize(l0Var.getFromMessage(obj));
    }

    private static <T> int intAt(T t, long j) {
        return o0.getInt(t, j);
    }

    private static boolean isEnforceUtf8(int i) {
        return (i & ENFORCE_UTF8_MASK) != 0;
    }

    private boolean isFieldPresent(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return isFieldPresent(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private <N> boolean isListInitialized(Object obj, int i, int i2) {
        List list = (List) o0.getObject(obj, offset(i));
        if (list.isEmpty()) {
            return true;
        }
        i0 messageFieldSchema = getMessageFieldSchema(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!messageFieldSchema.isInitialized(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    private boolean isMapInitialized(Object obj, int i, int i2) {
        Map<?, ?> forMapData = this.mapFieldSchema.forMapData(o0.getObject(obj, offset(i)));
        if (forMapData.isEmpty()) {
            return true;
        }
        if (this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i2)).valueType.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        i0 i0Var = null;
        for (Object obj2 : forMapData.values()) {
            if (i0Var == null) {
                i0Var = f0.getInstance().schemaFor((Class) obj2.getClass());
            }
            if (!i0Var.isInitialized(obj2)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isMutable(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    private boolean isOneofCaseEqual(Object obj, Object obj2, int i) {
        long presenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i) & 1048575;
        if (o0.getInt(obj, presenceMaskAndOffsetAt) == o0.getInt(obj2, presenceMaskAndOffsetAt)) {
            return true;
        }
        return false;
    }

    private boolean isOneofPresent(Object obj, int i, int i2) {
        if (o0.getInt(obj, presenceMaskAndOffsetAt(i2) & 1048575) == i) {
            return true;
        }
        return false;
    }

    private static boolean isRequired(int i) {
        return (i & REQUIRED_MASK) != 0;
    }

    private static List<?> listAt(Object obj, long j) {
        return (List) o0.getObject(obj, j);
    }

    private static <T> long longAt(T t, long j) {
        return o0.getLong(t, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:244:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0094, code lost:
        r0 = r18.checkInitializedCount;
        r4 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0099, code lost:
        if (r0 >= r18.repeatedFieldOffsetStart) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009b, code lost:
        r4 = filterMapUnknownEnumValues(r21, r18.intArray[r0], r4, r19, r21);
        r0 = r0 + 1;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b1, code lost:
        r10 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b2, code lost:
        if (r4 == null) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b4, code lost:
        r7.setBuilderToMessage(r10, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b7, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x064f A[Catch: all -> 0x0675, TRY_LEAVE, TryCatch #6 {all -> 0x0675, blocks: (B:170:0x0649, B:172:0x064f, B:184:0x0679, B:185:0x067e), top: B:214:0x0649 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x06b5 A[LOOP:4: B:198:0x06b1->B:200:0x06b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x06ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <UT, UB, ET extends com.google.protobuf.p.c> void mergeFromHelper(com.google.protobuf.l0 r19, com.google.protobuf.m r20, java.lang.Object r21, com.google.protobuf.h0 r22, com.google.protobuf.l r23) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d0.mergeFromHelper(com.google.protobuf.l0, com.google.protobuf.m, java.lang.Object, com.google.protobuf.h0, com.google.protobuf.l):void");
    }

    private final <K, V> void mergeMap(Object obj, int i, Object obj2, l lVar, h0 h0Var) throws IOException {
        long offset = offset(typeAndOffsetAt(i));
        Object object = o0.getObject(obj, offset);
        if (object == null) {
            object = this.mapFieldSchema.newMapField(obj2);
            o0.putObject(obj, offset, object);
        } else if (this.mapFieldSchema.isImmutable(object)) {
            Object newMapField = this.mapFieldSchema.newMapField(obj2);
            this.mapFieldSchema.mergeFrom(newMapField, object);
            o0.putObject(obj, offset, newMapField);
            object = newMapField;
        }
        h0Var.readMap(this.mapFieldSchema.forMutableMapData(object), this.mapFieldSchema.forMapMetadata(obj2), lVar);
    }

    private void mergeMessage(Object obj, Object obj2, int i) {
        if (!isFieldPresent(obj2, i)) {
            return;
        }
        long offset = offset(typeAndOffsetAt(i));
        Unsafe unsafe = UNSAFE;
        Object object = unsafe.getObject(obj2, offset);
        if (object != null) {
            i0 messageFieldSchema = getMessageFieldSchema(i);
            if (!isFieldPresent(obj, i)) {
                if (!isMutable(object)) {
                    unsafe.putObject(obj, offset, object);
                } else {
                    Object newInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(newInstance, object);
                    unsafe.putObject(obj, offset, newInstance);
                }
                setFieldPresent(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, offset);
            if (!isMutable(object2)) {
                Object newInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(newInstance2, object2);
                unsafe.putObject(obj, offset, newInstance2);
                object2 = newInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + numberAt(i) + " is present but null: " + obj2);
    }

    private void mergeOneofMessage(Object obj, Object obj2, int i) {
        int numberAt = numberAt(i);
        if (!isOneofPresent(obj2, numberAt, i)) {
            return;
        }
        long offset = offset(typeAndOffsetAt(i));
        Unsafe unsafe = UNSAFE;
        Object object = unsafe.getObject(obj2, offset);
        if (object != null) {
            i0 messageFieldSchema = getMessageFieldSchema(i);
            if (!isOneofPresent(obj, numberAt, i)) {
                if (!isMutable(object)) {
                    unsafe.putObject(obj, offset, object);
                } else {
                    Object newInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(newInstance, object);
                    unsafe.putObject(obj, offset, newInstance);
                }
                setOneofPresent(obj, numberAt, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, offset);
            if (!isMutable(object2)) {
                Object newInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(newInstance2, object2);
                unsafe.putObject(obj, offset, newInstance2);
                object2 = newInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + numberAt(i) + " is present but null: " + obj2);
    }

    private void mergeSingleField(Object obj, Object obj2, int i) {
        int typeAndOffsetAt = typeAndOffsetAt(i);
        long offset = offset(typeAndOffsetAt);
        int numberAt = numberAt(i);
        switch (type(typeAndOffsetAt)) {
            case 0:
                if (isFieldPresent(obj2, i)) {
                    o0.putDouble(obj, offset, o0.getDouble(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 1:
                if (isFieldPresent(obj2, i)) {
                    o0.putFloat(obj, offset, o0.getFloat(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 2:
                if (isFieldPresent(obj2, i)) {
                    o0.putLong(obj, offset, o0.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 3:
                if (isFieldPresent(obj2, i)) {
                    o0.putLong(obj, offset, o0.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 4:
                if (isFieldPresent(obj2, i)) {
                    o0.putInt(obj, offset, o0.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 5:
                if (isFieldPresent(obj2, i)) {
                    o0.putLong(obj, offset, o0.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 6:
                if (isFieldPresent(obj2, i)) {
                    o0.putInt(obj, offset, o0.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 7:
                if (isFieldPresent(obj2, i)) {
                    o0.putBoolean(obj, offset, o0.getBoolean(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 8:
                if (isFieldPresent(obj2, i)) {
                    o0.putObject(obj, offset, o0.getObject(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 9:
                mergeMessage(obj, obj2, i);
                return;
            case 10:
                if (isFieldPresent(obj2, i)) {
                    o0.putObject(obj, offset, o0.getObject(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 11:
                if (isFieldPresent(obj2, i)) {
                    o0.putInt(obj, offset, o0.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 12:
                if (isFieldPresent(obj2, i)) {
                    o0.putInt(obj, offset, o0.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 13:
                if (isFieldPresent(obj2, i)) {
                    o0.putInt(obj, offset, o0.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 14:
                if (isFieldPresent(obj2, i)) {
                    o0.putLong(obj, offset, o0.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 15:
                if (isFieldPresent(obj2, i)) {
                    o0.putInt(obj, offset, o0.getInt(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 16:
                if (isFieldPresent(obj2, i)) {
                    o0.putLong(obj, offset, o0.getLong(obj2, offset));
                    setFieldPresent(obj, i);
                    return;
                }
                return;
            case 17:
                mergeMessage(obj, obj2, i);
                return;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.listFieldSchema.mergeListsAt(obj, obj2, offset);
                return;
            case 50:
                j0.mergeMap(this.mapFieldSchema, obj, obj2, offset);
                return;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (isOneofPresent(obj2, numberAt, i)) {
                    o0.putObject(obj, offset, o0.getObject(obj2, offset));
                    setOneofPresent(obj, numberAt, i);
                    return;
                }
                return;
            case 60:
                mergeOneofMessage(obj, obj2, i);
                return;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (isOneofPresent(obj2, numberAt, i)) {
                    o0.putObject(obj, offset, o0.getObject(obj2, offset));
                    setOneofPresent(obj, numberAt, i);
                    return;
                }
                return;
            case 68:
                mergeOneofMessage(obj, obj2, i);
                return;
            default:
                return;
        }
    }

    private Object mutableMessageFieldForMerge(Object obj, int i) {
        i0 messageFieldSchema = getMessageFieldSchema(i);
        long offset = offset(typeAndOffsetAt(i));
        if (!isFieldPresent(obj, i)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(obj, offset);
        if (isMutable(object)) {
            return object;
        }
        Object newInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    private Object mutableOneofMessageFieldForMerge(Object obj, int i, int i2) {
        i0 messageFieldSchema = getMessageFieldSchema(i2);
        if (!isOneofPresent(obj, i, i2)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(obj, offset(typeAndOffsetAt(i2)));
        if (isMutable(object)) {
            return object;
        }
        Object newInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    public static <T> d0 newSchema(Class<T> cls, ir4 ir4Var, i45 i45Var, w wVar, l0 l0Var, m mVar, z zVar) {
        if (ir4Var instanceof yb6) {
            return newSchemaForRawMessageInfo((yb6) ir4Var, i45Var, wVar, l0Var, mVar, zVar);
        }
        return newSchemaForMessageInfo((br7) ir4Var, i45Var, wVar, l0Var, mVar, zVar);
    }

    public static <T> d0 newSchemaForMessageInfo(br7 br7Var, i45 i45Var, w wVar, l0 l0Var, m mVar, z zVar) {
        boolean z;
        int fieldNumber;
        int fieldNumber2;
        int[] iArr;
        int i;
        if (br7Var.getSyntax() == ProtoSyntax.PROTO3) {
            z = true;
        } else {
            z = false;
        }
        o[] fields = br7Var.getFields();
        if (fields.length == 0) {
            fieldNumber = 0;
            fieldNumber2 = 0;
        } else {
            fieldNumber = fields[0].getFieldNumber();
            fieldNumber2 = fields[fields.length - 1].getFieldNumber();
        }
        int length = fields.length;
        int[] iArr2 = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i2 = 0;
        int i3 = 0;
        for (o oVar : fields) {
            if (oVar.getType() == FieldType.MAP) {
                i2++;
            } else if (oVar.getType().id() >= 18 && oVar.getType().id() <= 49) {
                i3++;
            }
        }
        int[] iArr3 = null;
        if (i2 > 0) {
            iArr = new int[i2];
        } else {
            iArr = null;
        }
        if (i3 > 0) {
            iArr3 = new int[i3];
        }
        int[] checkInitialized = br7Var.getCheckInitialized();
        if (checkInitialized == null) {
            checkInitialized = EMPTY_INT_ARRAY;
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i4 < fields.length) {
            o oVar2 = fields[i4];
            int fieldNumber3 = oVar2.getFieldNumber();
            storeFieldData(oVar2, iArr2, i5, objArr);
            if (i6 < checkInitialized.length && checkInitialized[i6] == fieldNumber3) {
                checkInitialized[i6] = i5;
                i6++;
            }
            if (oVar2.getType() == FieldType.MAP) {
                iArr[i7] = i5;
                i7++;
            } else if (oVar2.getType().id() >= 18 && oVar2.getType().id() <= 49) {
                i = i5;
                iArr3[i8] = (int) o0.objectFieldOffset(oVar2.getField());
                i8++;
                i4++;
                i5 = i + 3;
            }
            i = i5;
            i4++;
            i5 = i + 3;
        }
        if (iArr == null) {
            iArr = EMPTY_INT_ARRAY;
        }
        if (iArr3 == null) {
            iArr3 = EMPTY_INT_ARRAY;
        }
        int[] iArr4 = new int[checkInitialized.length + iArr.length + iArr3.length];
        System.arraycopy(checkInitialized, 0, iArr4, 0, checkInitialized.length);
        System.arraycopy(iArr, 0, iArr4, checkInitialized.length, iArr.length);
        System.arraycopy(iArr3, 0, iArr4, checkInitialized.length + iArr.length, iArr3.length);
        return new d0(iArr2, objArr, fieldNumber, fieldNumber2, br7Var.getDefaultInstance(), z, true, iArr4, checkInitialized.length, checkInitialized.length + iArr.length, i45Var, wVar, l0Var, mVar, zVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x037d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> com.google.protobuf.d0 newSchemaForRawMessageInfo(o.yb6 r33, o.i45 r34, com.google.protobuf.w r35, com.google.protobuf.l0 r36, com.google.protobuf.m r37, com.google.protobuf.z r38) {
        /*
            Method dump skipped, instructions count: 998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d0.newSchemaForRawMessageInfo(o.yb6, o.i45, com.google.protobuf.w, com.google.protobuf.l0, com.google.protobuf.m, com.google.protobuf.z):com.google.protobuf.d0");
    }

    private int numberAt(int i) {
        return this.buffer[i];
    }

    private static long offset(int i) {
        return i & 1048575;
    }

    private static <T> boolean oneofBooleanAt(T t, long j) {
        return ((Boolean) o0.getObject(t, j)).booleanValue();
    }

    private static <T> double oneofDoubleAt(T t, long j) {
        return ((Double) o0.getObject(t, j)).doubleValue();
    }

    private static <T> float oneofFloatAt(T t, long j) {
        return ((Float) o0.getObject(t, j)).floatValue();
    }

    private static <T> int oneofIntAt(T t, long j) {
        return ((Integer) o0.getObject(t, j)).intValue();
    }

    private static <T> long oneofLongAt(T t, long j) {
        return ((Long) o0.getObject(t, j)).longValue();
    }

    private <K, V> int parseMapField(Object obj, byte[] bArr, int i, int i2, int i3, long j, d.b bVar) throws IOException {
        Unsafe unsafe = UNSAFE;
        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i3);
        Object object = unsafe.getObject(obj, j);
        if (this.mapFieldSchema.isImmutable(object)) {
            Object newMapField = this.mapFieldSchema.newMapField(mapFieldDefaultEntry);
            this.mapFieldSchema.mergeFrom(newMapField, object);
            unsafe.putObject(obj, j, newMapField);
            object = newMapField;
        }
        return decodeMapEntry(bArr, i, i2, this.mapFieldSchema.forMapMetadata(mapFieldDefaultEntry), this.mapFieldSchema.forMutableMapData(object), bVar);
    }

    private int parseOneofField(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, d.b bVar) throws IOException {
        boolean z;
        Unsafe unsafe = UNSAFE;
        long j2 = this.buffer[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Double.valueOf(d.decodeDouble(bArr, i)));
                    int i9 = i + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i9;
                }
                break;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(d.decodeFloat(bArr, i)));
                    int i10 = i + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i10;
                }
                break;
            case 53:
            case 54:
                if (i5 == 0) {
                    int decodeVarint64 = d.decodeVarint64(bArr, i, bVar);
                    unsafe.putObject(obj, j, Long.valueOf(bVar.long1));
                    unsafe.putInt(obj, j2, i4);
                    return decodeVarint64;
                }
                break;
            case 55:
            case 62:
                if (i5 == 0) {
                    int decodeVarint32 = d.decodeVarint32(bArr, i, bVar);
                    unsafe.putObject(obj, j, Integer.valueOf(bVar.int1));
                    unsafe.putInt(obj, j2, i4);
                    return decodeVarint32;
                }
                break;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(d.decodeFixed64(bArr, i)));
                    int i11 = i + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                break;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(d.decodeFixed32(bArr, i)));
                    int i12 = i + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i12;
                }
                break;
            case 58:
                if (i5 == 0) {
                    int decodeVarint642 = d.decodeVarint64(bArr, i, bVar);
                    if (bVar.long1 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    unsafe.putObject(obj, j, Boolean.valueOf(z));
                    unsafe.putInt(obj, j2, i4);
                    return decodeVarint642;
                }
                break;
            case 59:
                if (i5 == 2) {
                    int decodeVarint322 = d.decodeVarint32(bArr, i, bVar);
                    int i13 = bVar.int1;
                    if (i13 == 0) {
                        unsafe.putObject(obj, j, "");
                    } else if ((i6 & ENFORCE_UTF8_MASK) != 0 && !Utf8.isValidUtf8(bArr, decodeVarint322, decodeVarint322 + i13)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    } else {
                        unsafe.putObject(obj, j, new String(bArr, decodeVarint322, i13, s.UTF_8));
                        decodeVarint322 += i13;
                    }
                    unsafe.putInt(obj, j2, i4);
                    return decodeVarint322;
                }
                break;
            case 60:
                if (i5 == 2) {
                    Object mutableOneofMessageFieldForMerge = mutableOneofMessageFieldForMerge(obj, i4, i8);
                    int mergeMessageField = d.mergeMessageField(mutableOneofMessageFieldForMerge, getMessageFieldSchema(i8), bArr, i, i2, bVar);
                    storeOneofMessageField(obj, i4, i8, mutableOneofMessageFieldForMerge);
                    return mergeMessageField;
                }
                break;
            case 61:
                if (i5 == 2) {
                    int decodeBytes = d.decodeBytes(bArr, i, bVar);
                    unsafe.putObject(obj, j, bVar.object1);
                    unsafe.putInt(obj, j2, i4);
                    return decodeBytes;
                }
                break;
            case 63:
                if (i5 == 0) {
                    int decodeVarint323 = d.decodeVarint32(bArr, i, bVar);
                    int i14 = bVar.int1;
                    s.e enumFieldVerifier = getEnumFieldVerifier(i8);
                    if (enumFieldVerifier != null && !enumFieldVerifier.isInRange(i14)) {
                        getMutableUnknownFields(obj).storeField(i3, Long.valueOf(i14));
                    } else {
                        unsafe.putObject(obj, j, Integer.valueOf(i14));
                        unsafe.putInt(obj, j2, i4);
                    }
                    return decodeVarint323;
                }
                break;
            case 66:
                if (i5 == 0) {
                    int decodeVarint324 = d.decodeVarint32(bArr, i, bVar);
                    unsafe.putObject(obj, j, Integer.valueOf(f.decodeZigZag32(bVar.int1)));
                    unsafe.putInt(obj, j2, i4);
                    return decodeVarint324;
                }
                break;
            case 67:
                if (i5 == 0) {
                    int decodeVarint643 = d.decodeVarint64(bArr, i, bVar);
                    unsafe.putObject(obj, j, Long.valueOf(f.decodeZigZag64(bVar.long1)));
                    unsafe.putInt(obj, j2, i4);
                    return decodeVarint643;
                }
                break;
            case 68:
                if (i5 == 3) {
                    Object mutableOneofMessageFieldForMerge2 = mutableOneofMessageFieldForMerge(obj, i4, i8);
                    int mergeGroupField = d.mergeGroupField(mutableOneofMessageFieldForMerge2, getMessageFieldSchema(i8), bArr, i, i2, (i3 & (-8)) | 4, bVar);
                    storeOneofMessageField(obj, i4, i8, mutableOneofMessageFieldForMerge2);
                    return mergeGroupField;
                }
                break;
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0298, code lost:
        r15 = r29;
        r14 = r30;
        r12 = r31;
        r13 = r33;
        r11 = r34;
        r1 = r18;
        r7 = r22;
        r6 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02ae, code lost:
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02e4, code lost:
        if (r0 != r15) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0303, code lost:
        if (r0 != r15) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0296, code lost:
        if (r0 != r10) goto L102;
     */
    @com.google.protobuf.CanIgnoreReturnValue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int parseProto3Message(java.lang.Object r30, byte[] r31, int r32, int r33, com.google.protobuf.d.b r34) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 870
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d0.parseProto3Message(java.lang.Object, byte[], int, int, com.google.protobuf.d$b):int");
    }

    private int parseRepeatedField(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, d.b bVar) throws IOException {
        int decodeVarint32List;
        int i8;
        Unsafe unsafe = UNSAFE;
        s.i iVar = (s.i) unsafe.getObject(obj, j2);
        if (!iVar.isModifiable()) {
            int size = iVar.size();
            if (size == 0) {
                i8 = 10;
            } else {
                i8 = size * 2;
            }
            iVar = iVar.mutableCopyWithCapacity(i8);
            unsafe.putObject(obj, j2, iVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    return d.decodePackedDoubleList(bArr, i, iVar, bVar);
                }
                if (i5 == 1) {
                    return d.decodeDoubleList(i3, bArr, i, i2, iVar, bVar);
                }
                break;
            case 19:
            case 36:
                if (i5 == 2) {
                    return d.decodePackedFloatList(bArr, i, iVar, bVar);
                }
                if (i5 == 5) {
                    return d.decodeFloatList(i3, bArr, i, i2, iVar, bVar);
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    return d.decodePackedVarint64List(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return d.decodeVarint64List(i3, bArr, i, i2, iVar, bVar);
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return d.decodePackedVarint32List(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return d.decodeVarint32List(i3, bArr, i, i2, iVar, bVar);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    return d.decodePackedFixed64List(bArr, i, iVar, bVar);
                }
                if (i5 == 1) {
                    return d.decodeFixed64List(i3, bArr, i, i2, iVar, bVar);
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    return d.decodePackedFixed32List(bArr, i, iVar, bVar);
                }
                if (i5 == 5) {
                    return d.decodeFixed32List(i3, bArr, i, i2, iVar, bVar);
                }
                break;
            case 25:
            case 42:
                if (i5 == 2) {
                    return d.decodePackedBoolList(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return d.decodeBoolList(i3, bArr, i, i2, iVar, bVar);
                }
                break;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        return d.decodeStringList(i3, bArr, i, i2, iVar, bVar);
                    }
                    return d.decodeStringListRequireUtf8(i3, bArr, i, i2, iVar, bVar);
                }
                break;
            case 27:
                if (i5 == 2) {
                    return d.decodeMessageList(getMessageFieldSchema(i6), i3, bArr, i, i2, iVar, bVar);
                }
                break;
            case 28:
                if (i5 == 2) {
                    return d.decodeBytesList(i3, bArr, i, i2, iVar, bVar);
                }
                break;
            case 30:
            case 44:
                if (i5 == 2) {
                    decodeVarint32List = d.decodePackedVarint32List(bArr, i, iVar, bVar);
                } else if (i5 == 0) {
                    decodeVarint32List = d.decodeVarint32List(i3, bArr, i, i2, iVar, bVar);
                }
                j0.filterUnknownEnumList(obj, i4, iVar, getEnumFieldVerifier(i6), (Object) null, this.unknownFieldSchema);
                return decodeVarint32List;
            case 33:
            case 47:
                if (i5 == 2) {
                    return d.decodePackedSInt32List(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return d.decodeSInt32List(i3, bArr, i, i2, iVar, bVar);
                }
                break;
            case 34:
            case 48:
                if (i5 == 2) {
                    return d.decodePackedSInt64List(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return d.decodeSInt64List(i3, bArr, i, i2, iVar, bVar);
                }
                break;
            case 49:
                if (i5 == 3) {
                    return d.decodeGroupList(getMessageFieldSchema(i6), i3, bArr, i, i2, iVar, bVar);
                }
                break;
        }
        return i;
    }

    private int positionForFieldNumber(int i) {
        if (i < this.minFieldNumber || i > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i, 0);
    }

    private int presenceMaskAndOffsetAt(int i) {
        return this.buffer[i + 2];
    }

    private <E> void readGroupList(Object obj, long j, h0 h0Var, i0 i0Var, l lVar) throws IOException {
        h0Var.readGroupList(this.listFieldSchema.mutableListAt(obj, j), i0Var, lVar);
    }

    private <E> void readMessageList(Object obj, int i, h0 h0Var, i0 i0Var, l lVar) throws IOException {
        h0Var.readMessageList(this.listFieldSchema.mutableListAt(obj, offset(i)), i0Var, lVar);
    }

    private void readString(Object obj, int i, h0 h0Var) throws IOException {
        if (isEnforceUtf8(i)) {
            o0.putObject(obj, offset(i), h0Var.readStringRequireUtf8());
        } else if (this.lite) {
            o0.putObject(obj, offset(i), h0Var.readString());
        } else {
            o0.putObject(obj, offset(i), h0Var.readBytes());
        }
    }

    private void readStringList(Object obj, int i, h0 h0Var) throws IOException {
        if (isEnforceUtf8(i)) {
            h0Var.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(obj, offset(i)));
        } else {
            h0Var.readStringList(this.listFieldSchema.mutableListAt(obj, offset(i)));
        }
    }

    private static Field reflectField(Class<?> cls, String str) {
        Field[] declaredFields;
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            for (Field field : cls.getDeclaredFields()) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void setFieldPresent(Object obj, int i) {
        int presenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i);
        long j = 1048575 & presenceMaskAndOffsetAt;
        if (j == 1048575) {
            return;
        }
        o0.putInt(obj, j, (1 << (presenceMaskAndOffsetAt >>> 20)) | o0.getInt(obj, j));
    }

    private void setOneofPresent(Object obj, int i, int i2) {
        o0.putInt(obj, presenceMaskAndOffsetAt(i2) & 1048575, i);
    }

    private int slowPositionForFieldNumber(int i, int i2) {
        int length = (this.buffer.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int numberAt = numberAt(i4);
            if (i == numberAt) {
                return i4;
            }
            if (i < numberAt) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void storeFieldData(com.google.protobuf.o r8, int[] r9, int r10, java.lang.Object[] r11) {
        /*
            o.rg5 r0 = r8.getOneof()
            r1 = 0
            if (r0 == 0) goto L25
            com.google.protobuf.FieldType r2 = r8.getType()
            int r2 = r2.id()
            int r2 = r2 + 51
            java.lang.reflect.Field r3 = r0.getValueField()
            long r3 = com.google.protobuf.o0.objectFieldOffset(r3)
            int r4 = (int) r3
            java.lang.reflect.Field r0 = r0.getCaseField()
            long r5 = com.google.protobuf.o0.objectFieldOffset(r0)
        L22:
            int r0 = (int) r5
        L23:
            r3 = 0
            goto L6b
        L25:
            com.google.protobuf.FieldType r0 = r8.getType()
            java.lang.reflect.Field r2 = r8.getField()
            long r2 = com.google.protobuf.o0.objectFieldOffset(r2)
            int r4 = (int) r2
            int r2 = r0.id()
            boolean r3 = r0.isList()
            if (r3 != 0) goto L5a
            boolean r0 = r0.isMap()
            if (r0 != 0) goto L5a
            java.lang.reflect.Field r0 = r8.getPresenceField()
            if (r0 != 0) goto L4c
            r0 = 1048575(0xfffff, float:1.469367E-39)
            goto L51
        L4c:
            long r5 = com.google.protobuf.o0.objectFieldOffset(r0)
            int r0 = (int) r5
        L51:
            int r3 = r8.getPresenceMask()
            int r3 = java.lang.Integer.numberOfTrailingZeros(r3)
            goto L6b
        L5a:
            java.lang.reflect.Field r0 = r8.getCachedSizeField()
            if (r0 != 0) goto L62
            r0 = 0
            goto L23
        L62:
            java.lang.reflect.Field r0 = r8.getCachedSizeField()
            long r5 = com.google.protobuf.o0.objectFieldOffset(r0)
            goto L22
        L6b:
            int r5 = r8.getFieldNumber()
            r9[r10] = r5
            int r5 = r10 + 1
            boolean r6 = r8.isEnforceUtf8()
            if (r6 == 0) goto L7c
            r6 = 536870912(0x20000000, float:1.0842022E-19)
            goto L7d
        L7c:
            r6 = 0
        L7d:
            boolean r7 = r8.isRequired()
            if (r7 == 0) goto L85
            r1 = 268435456(0x10000000, float:2.5243549E-29)
        L85:
            r1 = r1 | r6
            int r2 = r2 << 20
            r1 = r1 | r2
            r1 = r1 | r4
            r9[r5] = r1
            int r1 = r10 + 2
            int r2 = r3 << 20
            r0 = r0 | r2
            r9[r1] = r0
            java.lang.Class r9 = r8.getMessageFieldClass()
            java.lang.Object r0 = r8.getMapDefaultEntry()
            if (r0 == 0) goto Lbd
            int r10 = r10 / 3
            int r10 = r10 * 2
            java.lang.Object r0 = r8.getMapDefaultEntry()
            r11[r10] = r0
            if (r9 == 0) goto Lae
            int r10 = r10 + 1
            r11[r10] = r9
            goto Lda
        Lae:
            com.google.protobuf.s$e r9 = r8.getEnumVerifier()
            if (r9 == 0) goto Lda
            int r10 = r10 + 1
            com.google.protobuf.s$e r8 = r8.getEnumVerifier()
            r11[r10] = r8
            goto Lda
        Lbd:
            if (r9 == 0) goto Lc8
            int r10 = r10 / 3
            int r10 = r10 * 2
            int r10 = r10 + 1
            r11[r10] = r9
            goto Lda
        Lc8:
            com.google.protobuf.s$e r9 = r8.getEnumVerifier()
            if (r9 == 0) goto Lda
            int r10 = r10 / 3
            int r10 = r10 * 2
            int r10 = r10 + 1
            com.google.protobuf.s$e r8 = r8.getEnumVerifier()
            r11[r10] = r8
        Lda:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d0.storeFieldData(com.google.protobuf.o, int[], int, java.lang.Object[]):void");
    }

    private void storeMessageField(Object obj, int i, Object obj2) {
        UNSAFE.putObject(obj, offset(typeAndOffsetAt(i)), obj2);
        setFieldPresent(obj, i);
    }

    private void storeOneofMessageField(Object obj, int i, int i2, Object obj2) {
        UNSAFE.putObject(obj, offset(typeAndOffsetAt(i2)), obj2);
        setOneofPresent(obj, i, i2);
    }

    private static int type(int i) {
        return (i & FIELD_TYPE_MASK) >>> 20;
    }

    private int typeAndOffsetAt(int i) {
        return this.buffer[i + 1];
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0491  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void writeFieldsInAscendingOrderProto2(java.lang.Object r18, com.google.protobuf.Writer r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d0.writeFieldsInAscendingOrderProto2(java.lang.Object, com.google.protobuf.Writer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0588  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void writeFieldsInAscendingOrderProto3(java.lang.Object r13, com.google.protobuf.Writer r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d0.writeFieldsInAscendingOrderProto3(java.lang.Object, com.google.protobuf.Writer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x058e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void writeFieldsInDescendingOrder(java.lang.Object r11, com.google.protobuf.Writer r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d0.writeFieldsInDescendingOrder(java.lang.Object, com.google.protobuf.Writer):void");
    }

    private <K, V> void writeMapHelper(Writer writer, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            writer.writeMap(i, this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i2)), this.mapFieldSchema.forMapData(obj));
        }
    }

    private void writeString(int i, Object obj, Writer writer) throws IOException {
        if (obj instanceof String) {
            writer.writeString(i, (String) obj);
        } else {
            writer.writeBytes(i, (ByteString) obj);
        }
    }

    private <UT, UB> void writeUnknownInMessageTo(l0 l0Var, Object obj, Writer writer) throws IOException {
        l0Var.writeTo(l0Var.getFromMessage(obj), writer);
    }

    @Override // com.google.protobuf.i0
    public boolean equals(Object obj, Object obj2) {
        int length = this.buffer.length;
        for (int i = 0; i < length; i += 3) {
            if (!equals(obj, obj2, i)) {
                return false;
            }
        }
        if (this.unknownFieldSchema.getFromMessage(obj).equals(this.unknownFieldSchema.getFromMessage(obj2))) {
            if (this.hasExtensions) {
                return this.extensionSchema.getExtensions(obj).equals(this.extensionSchema.getExtensions(obj2));
            }
            return true;
        }
        return false;
    }

    public int getSchemaSize() {
        return this.buffer.length * 3;
    }

    @Override // com.google.protobuf.i0
    public int getSerializedSize(Object obj) {
        if (this.proto3) {
            return getSerializedSizeProto3(obj);
        }
        return getSerializedSizeProto2(obj);
    }

    @Override // com.google.protobuf.i0
    public int hashCode(Object obj) {
        int i;
        int hashLong;
        int length = this.buffer.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int typeAndOffsetAt = typeAndOffsetAt(i3);
            int numberAt = numberAt(i3);
            long offset = offset(typeAndOffsetAt);
            int i4 = 37;
            switch (type(typeAndOffsetAt)) {
                case 0:
                    i = i2 * 53;
                    hashLong = s.hashLong(Double.doubleToLongBits(o0.getDouble(obj, offset)));
                    i2 = i + hashLong;
                    break;
                case 1:
                    i = i2 * 53;
                    hashLong = Float.floatToIntBits(o0.getFloat(obj, offset));
                    i2 = i + hashLong;
                    break;
                case 2:
                    i = i2 * 53;
                    hashLong = s.hashLong(o0.getLong(obj, offset));
                    i2 = i + hashLong;
                    break;
                case 3:
                    i = i2 * 53;
                    hashLong = s.hashLong(o0.getLong(obj, offset));
                    i2 = i + hashLong;
                    break;
                case 4:
                    i = i2 * 53;
                    hashLong = o0.getInt(obj, offset);
                    i2 = i + hashLong;
                    break;
                case 5:
                    i = i2 * 53;
                    hashLong = s.hashLong(o0.getLong(obj, offset));
                    i2 = i + hashLong;
                    break;
                case 6:
                    i = i2 * 53;
                    hashLong = o0.getInt(obj, offset);
                    i2 = i + hashLong;
                    break;
                case 7:
                    i = i2 * 53;
                    hashLong = s.hashBoolean(o0.getBoolean(obj, offset));
                    i2 = i + hashLong;
                    break;
                case 8:
                    i = i2 * 53;
                    hashLong = ((String) o0.getObject(obj, offset)).hashCode();
                    i2 = i + hashLong;
                    break;
                case 9:
                    Object object = o0.getObject(obj, offset);
                    if (object != null) {
                        i4 = object.hashCode();
                    }
                    i2 = (i2 * 53) + i4;
                    break;
                case 10:
                    i = i2 * 53;
                    hashLong = o0.getObject(obj, offset).hashCode();
                    i2 = i + hashLong;
                    break;
                case 11:
                    i = i2 * 53;
                    hashLong = o0.getInt(obj, offset);
                    i2 = i + hashLong;
                    break;
                case 12:
                    i = i2 * 53;
                    hashLong = o0.getInt(obj, offset);
                    i2 = i + hashLong;
                    break;
                case 13:
                    i = i2 * 53;
                    hashLong = o0.getInt(obj, offset);
                    i2 = i + hashLong;
                    break;
                case 14:
                    i = i2 * 53;
                    hashLong = s.hashLong(o0.getLong(obj, offset));
                    i2 = i + hashLong;
                    break;
                case 15:
                    i = i2 * 53;
                    hashLong = o0.getInt(obj, offset);
                    i2 = i + hashLong;
                    break;
                case 16:
                    i = i2 * 53;
                    hashLong = s.hashLong(o0.getLong(obj, offset));
                    i2 = i + hashLong;
                    break;
                case 17:
                    Object object2 = o0.getObject(obj, offset);
                    if (object2 != null) {
                        i4 = object2.hashCode();
                    }
                    i2 = (i2 * 53) + i4;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    hashLong = o0.getObject(obj, offset).hashCode();
                    i2 = i + hashLong;
                    break;
                case 50:
                    i = i2 * 53;
                    hashLong = o0.getObject(obj, offset).hashCode();
                    i2 = i + hashLong;
                    break;
                case 51:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = s.hashLong(Double.doubleToLongBits(oneofDoubleAt(obj, offset)));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = Float.floatToIntBits(oneofFloatAt(obj, offset));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = s.hashLong(oneofLongAt(obj, offset));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = s.hashLong(oneofLongAt(obj, offset));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = oneofIntAt(obj, offset);
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = s.hashLong(oneofLongAt(obj, offset));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = oneofIntAt(obj, offset);
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = s.hashBoolean(oneofBooleanAt(obj, offset));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = ((String) o0.getObject(obj, offset)).hashCode();
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = o0.getObject(obj, offset).hashCode();
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = o0.getObject(obj, offset).hashCode();
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = oneofIntAt(obj, offset);
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = oneofIntAt(obj, offset);
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = oneofIntAt(obj, offset);
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = s.hashLong(oneofLongAt(obj, offset));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = oneofIntAt(obj, offset);
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = s.hashLong(oneofLongAt(obj, offset));
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (isOneofPresent(obj, numberAt, i3)) {
                        i = i2 * 53;
                        hashLong = o0.getObject(obj, offset).hashCode();
                        i2 = i + hashLong;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i2 * 53) + this.unknownFieldSchema.getFromMessage(obj).hashCode();
        if (this.hasExtensions) {
            return (hashCode * 53) + this.extensionSchema.getExtensions(obj).hashCode();
        }
        return hashCode;
    }

    @Override // com.google.protobuf.i0
    public final boolean isInitialized(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.checkInitializedCount) {
            int i6 = this.intArray[i5];
            int numberAt = numberAt(i6);
            int typeAndOffsetAt = typeAndOffsetAt(i6);
            int i7 = this.buffer[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i4 = UNSAFE.getInt(obj, i8);
                }
                i2 = i4;
                i = i8;
            } else {
                i = i3;
                i2 = i4;
            }
            if (isRequired(typeAndOffsetAt) && !isFieldPresent(obj, i6, i, i2, i9)) {
                return false;
            }
            int type = type(typeAndOffsetAt);
            if (type != 9 && type != 17) {
                if (type != 27) {
                    if (type == 60 || type == 68) {
                        if (isOneofPresent(obj, numberAt, i6) && !isInitialized(obj, typeAndOffsetAt, getMessageFieldSchema(i6))) {
                            return false;
                        }
                    } else if (type != 49) {
                        if (type == 50 && !isMapInitialized(obj, typeAndOffsetAt, i6)) {
                            return false;
                        }
                    }
                }
                if (!isListInitialized(obj, typeAndOffsetAt, i6)) {
                    return false;
                }
            } else if (isFieldPresent(obj, i6, i, i2, i9) && !isInitialized(obj, typeAndOffsetAt, getMessageFieldSchema(i6))) {
                return false;
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        return !this.hasExtensions || this.extensionSchema.getExtensions(obj).isInitialized();
    }

    @Override // com.google.protobuf.i0
    public void makeImmutable(Object obj) {
        if (!isMutable(obj)) {
            return;
        }
        if (obj instanceof GeneratedMessageLite) {
            GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
            generatedMessageLite.clearMemoizedSerializedSize();
            generatedMessageLite.clearMemoizedHashCode();
            generatedMessageLite.markImmutable();
        }
        int length = this.buffer.length;
        for (int i = 0; i < length; i += 3) {
            int typeAndOffsetAt = typeAndOffsetAt(i);
            long offset = offset(typeAndOffsetAt);
            int type = type(typeAndOffsetAt);
            if (type != 9) {
                switch (type) {
                    case 17:
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        this.listFieldSchema.makeImmutableListAt(obj, offset);
                        continue;
                    case 50:
                        Unsafe unsafe = UNSAFE;
                        Object object = unsafe.getObject(obj, offset);
                        if (object != null) {
                            unsafe.putObject(obj, offset, this.mapFieldSchema.toImmutable(object));
                        } else {
                            continue;
                        }
                    default:
                }
            }
            if (isFieldPresent(obj, i)) {
                getMessageFieldSchema(i).makeImmutable(UNSAFE.getObject(obj, offset));
            }
        }
        this.unknownFieldSchema.makeImmutable(obj);
        if (this.hasExtensions) {
            this.extensionSchema.makeImmutable(obj);
        }
    }

    @Override // com.google.protobuf.i0
    public void mergeFrom(Object obj, Object obj2) {
        checkMutable(obj);
        obj2.getClass();
        for (int i = 0; i < this.buffer.length; i += 3) {
            mergeSingleField(obj, obj2, i);
        }
        j0.mergeUnknownFields(this.unknownFieldSchema, obj, obj2);
        if (this.hasExtensions) {
            j0.mergeExtensions(this.extensionSchema, obj, obj2);
        }
    }

    @Override // com.google.protobuf.i0
    public Object newInstance() {
        return this.newInstanceSchema.newInstance(this.defaultInstance);
    }

    @CanIgnoreReturnValue
    public int parseProto2Message(Object obj, byte[] bArr, int i, int i2, int i3, d.b bVar) throws IOException {
        Unsafe unsafe;
        int i4;
        d0 d0Var;
        int i5;
        int i6;
        int i7;
        int i8;
        Object obj2;
        byte b;
        int positionForFieldNumber;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        byte[] bArr2;
        int decodeVarint64;
        int i19;
        int i20;
        d0 d0Var2 = this;
        Object obj3 = obj;
        byte[] bArr3 = bArr;
        int i21 = i2;
        int i22 = i3;
        d.b bVar2 = bVar;
        checkMutable(obj);
        Unsafe unsafe2 = UNSAFE;
        int i23 = i;
        int i24 = -1;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 1048575;
        while (true) {
            if (i23 < i21) {
                int i29 = i23 + 1;
                byte b2 = bArr3[i23];
                if (b2 < 0) {
                    int decodeVarint32 = d.decodeVarint32(b2, bArr3, i29, bVar2);
                    b = bVar2.int1;
                    i29 = decodeVarint32;
                } else {
                    b = b2;
                }
                int i30 = b >>> 3;
                int i31 = b & 7;
                if (i30 > i24) {
                    positionForFieldNumber = d0Var2.positionForFieldNumber(i30, i25 / 3);
                } else {
                    positionForFieldNumber = d0Var2.positionForFieldNumber(i30);
                }
                int i32 = positionForFieldNumber;
                if (i32 == -1) {
                    i9 = i30;
                    i10 = i29;
                    i6 = b;
                    i11 = i27;
                    i12 = i28;
                    unsafe = unsafe2;
                    i4 = i22;
                    i13 = 0;
                } else {
                    int i33 = d0Var2.buffer[i32 + 1];
                    int type = type(i33);
                    long offset = offset(i33);
                    int i34 = b;
                    if (type <= 17) {
                        int i35 = d0Var2.buffer[i32 + 2];
                        int i36 = 1 << (i35 >>> 20);
                        int i37 = i35 & 1048575;
                        if (i37 != i28) {
                            if (i28 != 1048575) {
                                unsafe2.putInt(obj3, i28, i27);
                            }
                            i15 = i37;
                            i14 = unsafe2.getInt(obj3, i37);
                        } else {
                            i14 = i27;
                            i15 = i28;
                        }
                        switch (type) {
                            case 0:
                                bArr2 = bArr;
                                i9 = i30;
                                i18 = i32;
                                i16 = i15;
                                i17 = i34;
                                if (i31 == 1) {
                                    o0.putDouble(obj3, offset, d.decodeDouble(bArr2, i29));
                                    i23 = i29 + 8;
                                    i27 = i14 | i36;
                                    i22 = i3;
                                    i25 = i18;
                                    i26 = i17;
                                    i24 = i9;
                                    i28 = i16;
                                    bArr3 = bArr2;
                                    break;
                                } else {
                                    i12 = i16;
                                    i4 = i3;
                                    i10 = i29;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i6 = i17;
                                    break;
                                }
                            case 1:
                                bArr2 = bArr;
                                i9 = i30;
                                i18 = i32;
                                i16 = i15;
                                i17 = i34;
                                if (i31 == 5) {
                                    o0.putFloat(obj3, offset, d.decodeFloat(bArr2, i29));
                                    i23 = i29 + 4;
                                    i27 = i14 | i36;
                                    i22 = i3;
                                    i25 = i18;
                                    i26 = i17;
                                    i24 = i9;
                                    i28 = i16;
                                    bArr3 = bArr2;
                                    break;
                                } else {
                                    i12 = i16;
                                    i4 = i3;
                                    i10 = i29;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i6 = i17;
                                    break;
                                }
                            case 2:
                            case 3:
                                bArr2 = bArr;
                                i9 = i30;
                                i18 = i32;
                                i16 = i15;
                                i17 = i34;
                                if (i31 == 0) {
                                    decodeVarint64 = d.decodeVarint64(bArr2, i29, bVar2);
                                    unsafe2.putLong(obj, offset, bVar2.long1);
                                    i27 = i14 | i36;
                                    i22 = i3;
                                    i25 = i18;
                                    i23 = decodeVarint64;
                                    i26 = i17;
                                    i24 = i9;
                                    i28 = i16;
                                    bArr3 = bArr2;
                                    break;
                                } else {
                                    i12 = i16;
                                    i4 = i3;
                                    i10 = i29;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i6 = i17;
                                    break;
                                }
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i9 = i30;
                                i18 = i32;
                                i16 = i15;
                                i17 = i34;
                                if (i31 == 0) {
                                    i23 = d.decodeVarint32(bArr2, i29, bVar2);
                                    unsafe2.putInt(obj3, offset, bVar2.int1);
                                    i27 = i14 | i36;
                                    i22 = i3;
                                    i25 = i18;
                                    i26 = i17;
                                    i24 = i9;
                                    i28 = i16;
                                    bArr3 = bArr2;
                                    break;
                                } else {
                                    i12 = i16;
                                    i4 = i3;
                                    i10 = i29;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i6 = i17;
                                    break;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i9 = i30;
                                i18 = i32;
                                i16 = i15;
                                i17 = i34;
                                if (i31 == 1) {
                                    unsafe2.putLong(obj, offset, d.decodeFixed64(bArr2, i29));
                                    i23 = i29 + 8;
                                    i27 = i14 | i36;
                                    i22 = i3;
                                    i25 = i18;
                                    i26 = i17;
                                    i24 = i9;
                                    i28 = i16;
                                    bArr3 = bArr2;
                                    break;
                                } else {
                                    i12 = i16;
                                    i4 = i3;
                                    i10 = i29;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i6 = i17;
                                    break;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i9 = i30;
                                i18 = i32;
                                i16 = i15;
                                i17 = i34;
                                if (i31 == 5) {
                                    unsafe2.putInt(obj3, offset, d.decodeFixed32(bArr2, i29));
                                    i23 = i29 + 4;
                                    i27 = i14 | i36;
                                    i22 = i3;
                                    i25 = i18;
                                    i26 = i17;
                                    i24 = i9;
                                    i28 = i16;
                                    bArr3 = bArr2;
                                    break;
                                } else {
                                    i12 = i16;
                                    i4 = i3;
                                    i10 = i29;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i6 = i17;
                                    break;
                                }
                            case 7:
                                bArr2 = bArr;
                                i9 = i30;
                                i18 = i32;
                                i16 = i15;
                                i17 = i34;
                                if (i31 == 0) {
                                    i23 = d.decodeVarint64(bArr2, i29, bVar2);
                                    o0.putBoolean(obj3, offset, bVar2.long1 != 0);
                                    i27 = i14 | i36;
                                    i22 = i3;
                                    i25 = i18;
                                    i26 = i17;
                                    i24 = i9;
                                    i28 = i16;
                                    bArr3 = bArr2;
                                    break;
                                } else {
                                    i12 = i16;
                                    i4 = i3;
                                    i10 = i29;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i6 = i17;
                                    break;
                                }
                            case 8:
                                bArr2 = bArr;
                                i9 = i30;
                                i18 = i32;
                                i16 = i15;
                                i17 = i34;
                                if (i31 == 2) {
                                    if ((ENFORCE_UTF8_MASK & i33) == 0) {
                                        i23 = d.decodeString(bArr2, i29, bVar2);
                                    } else {
                                        i23 = d.decodeStringRequireUtf8(bArr2, i29, bVar2);
                                    }
                                    unsafe2.putObject(obj3, offset, bVar2.object1);
                                    i27 = i14 | i36;
                                    i22 = i3;
                                    i25 = i18;
                                    i26 = i17;
                                    i24 = i9;
                                    i28 = i16;
                                    bArr3 = bArr2;
                                    break;
                                } else {
                                    i12 = i16;
                                    i4 = i3;
                                    i10 = i29;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i6 = i17;
                                    break;
                                }
                            case 9:
                                bArr2 = bArr;
                                i9 = i30;
                                i18 = i32;
                                i16 = i15;
                                i17 = i34;
                                if (i31 == 2) {
                                    Object mutableMessageFieldForMerge = d0Var2.mutableMessageFieldForMerge(obj3, i18);
                                    i23 = d.mergeMessageField(mutableMessageFieldForMerge, d0Var2.getMessageFieldSchema(i18), bArr, i29, i2, bVar);
                                    d0Var2.storeMessageField(obj3, i18, mutableMessageFieldForMerge);
                                    i27 = i14 | i36;
                                    i22 = i3;
                                    i25 = i18;
                                    i26 = i17;
                                    i24 = i9;
                                    i28 = i16;
                                    bArr3 = bArr2;
                                    break;
                                } else {
                                    i12 = i16;
                                    i4 = i3;
                                    i10 = i29;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i6 = i17;
                                    break;
                                }
                            case 10:
                                bArr2 = bArr;
                                i9 = i30;
                                i18 = i32;
                                i16 = i15;
                                i17 = i34;
                                if (i31 == 2) {
                                    i23 = d.decodeBytes(bArr2, i29, bVar2);
                                    unsafe2.putObject(obj3, offset, bVar2.object1);
                                    i27 = i14 | i36;
                                    i22 = i3;
                                    i25 = i18;
                                    i26 = i17;
                                    i24 = i9;
                                    i28 = i16;
                                    bArr3 = bArr2;
                                    break;
                                } else {
                                    i12 = i16;
                                    i4 = i3;
                                    i10 = i29;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i6 = i17;
                                    break;
                                }
                            case 12:
                                bArr2 = bArr;
                                i9 = i30;
                                i18 = i32;
                                i16 = i15;
                                i17 = i34;
                                if (i31 == 0) {
                                    i23 = d.decodeVarint32(bArr2, i29, bVar2);
                                    int i38 = bVar2.int1;
                                    s.e enumFieldVerifier = d0Var2.getEnumFieldVerifier(i18);
                                    if (enumFieldVerifier != null && !enumFieldVerifier.isInRange(i38)) {
                                        getMutableUnknownFields(obj).storeField(i17, Long.valueOf(i38));
                                        i25 = i18;
                                        i27 = i14;
                                        i26 = i17;
                                        i24 = i9;
                                        i28 = i16;
                                        i22 = i3;
                                        bArr3 = bArr2;
                                    } else {
                                        unsafe2.putInt(obj3, offset, i38);
                                        i27 = i14 | i36;
                                        i22 = i3;
                                        i25 = i18;
                                        i26 = i17;
                                        i24 = i9;
                                        i28 = i16;
                                        bArr3 = bArr2;
                                        break;
                                    }
                                } else {
                                    i12 = i16;
                                    i4 = i3;
                                    i10 = i29;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i6 = i17;
                                    break;
                                }
                                break;
                            case 15:
                                bArr2 = bArr;
                                i9 = i30;
                                i18 = i32;
                                i16 = i15;
                                i17 = i34;
                                if (i31 == 0) {
                                    i23 = d.decodeVarint32(bArr2, i29, bVar2);
                                    unsafe2.putInt(obj3, offset, f.decodeZigZag32(bVar2.int1));
                                    i27 = i14 | i36;
                                    i22 = i3;
                                    i25 = i18;
                                    i26 = i17;
                                    i24 = i9;
                                    i28 = i16;
                                    bArr3 = bArr2;
                                    break;
                                } else {
                                    i12 = i16;
                                    i4 = i3;
                                    i10 = i29;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i6 = i17;
                                    break;
                                }
                            case 16:
                                i9 = i30;
                                i18 = i32;
                                i16 = i15;
                                i17 = i34;
                                bArr2 = bArr;
                                if (i31 == 0) {
                                    decodeVarint64 = d.decodeVarint64(bArr2, i29, bVar2);
                                    unsafe2.putLong(obj, offset, f.decodeZigZag64(bVar2.long1));
                                    i27 = i14 | i36;
                                    i22 = i3;
                                    i25 = i18;
                                    i23 = decodeVarint64;
                                    i26 = i17;
                                    i24 = i9;
                                    i28 = i16;
                                    bArr3 = bArr2;
                                    break;
                                } else {
                                    i12 = i16;
                                    i4 = i3;
                                    i10 = i29;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i6 = i17;
                                    break;
                                }
                            case 17:
                                if (i31 == 3) {
                                    Object mutableMessageFieldForMerge2 = d0Var2.mutableMessageFieldForMerge(obj3, i32);
                                    i23 = d.mergeGroupField(mutableMessageFieldForMerge2, d0Var2.getMessageFieldSchema(i32), bArr, i29, i2, (i30 << 3) | 4, bVar);
                                    d0Var2.storeMessageField(obj3, i32, mutableMessageFieldForMerge2);
                                    i27 = i14 | i36;
                                    i28 = i15;
                                    i22 = i3;
                                    i25 = i32;
                                    i26 = i34;
                                    i24 = i30;
                                    bArr3 = bArr;
                                    break;
                                } else {
                                    i9 = i30;
                                    i16 = i15;
                                    i17 = i34;
                                    i18 = i32;
                                    i12 = i16;
                                    i4 = i3;
                                    i10 = i29;
                                    i13 = i18;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i6 = i17;
                                    break;
                                }
                            default:
                                i9 = i30;
                                i18 = i32;
                                i16 = i15;
                                i17 = i34;
                                i12 = i16;
                                i4 = i3;
                                i10 = i29;
                                i13 = i18;
                                unsafe = unsafe2;
                                i11 = i14;
                                i6 = i17;
                                break;
                        }
                    } else {
                        i9 = i30;
                        i12 = i28;
                        i11 = i27;
                        if (type == 27) {
                            if (i31 == 2) {
                                s.i iVar = (s.i) unsafe2.getObject(obj3, offset);
                                if (!iVar.isModifiable()) {
                                    int size = iVar.size();
                                    iVar = iVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
                                    unsafe2.putObject(obj3, offset, iVar);
                                }
                                i23 = d.decodeMessageList(d0Var2.getMessageFieldSchema(i32), i34, bArr, i29, i2, iVar, bVar);
                                i25 = i32;
                                i26 = i34;
                                i28 = i12;
                                i27 = i11;
                                i24 = i9;
                                bArr3 = bArr;
                                i22 = i3;
                            } else {
                                i19 = i29;
                                unsafe = unsafe2;
                                i13 = i32;
                                i20 = i34;
                                i4 = i3;
                                i10 = i19;
                            }
                        } else if (type <= 49) {
                            int i39 = i29;
                            unsafe = unsafe2;
                            i13 = i32;
                            i20 = i34;
                            i23 = parseRepeatedField(obj, bArr, i29, i2, i34, i9, i31, i32, i33, type, offset, bVar);
                            if (i23 != i39) {
                                d0Var2 = this;
                                obj3 = obj;
                                bArr3 = bArr;
                                i21 = i2;
                                i22 = i3;
                                bVar2 = bVar;
                                i28 = i12;
                                i27 = i11;
                                i25 = i13;
                                i26 = i20;
                                i24 = i9;
                                unsafe2 = unsafe;
                            } else {
                                i4 = i3;
                                i10 = i23;
                            }
                        } else {
                            i19 = i29;
                            unsafe = unsafe2;
                            i13 = i32;
                            i20 = i34;
                            if (type != 50) {
                                i23 = parseOneofField(obj, bArr, i19, i2, i20, i9, i31, i33, type, offset, i13, bVar);
                                if (i23 != i19) {
                                    d0Var2 = this;
                                    obj3 = obj;
                                    bArr3 = bArr;
                                    i21 = i2;
                                    i22 = i3;
                                    bVar2 = bVar;
                                    i28 = i12;
                                    i27 = i11;
                                    i25 = i13;
                                    i26 = i20;
                                    i24 = i9;
                                    unsafe2 = unsafe;
                                } else {
                                    i4 = i3;
                                    i10 = i23;
                                }
                            } else if (i31 == 2) {
                                i23 = parseMapField(obj, bArr, i19, i2, i13, offset, bVar);
                                if (i23 != i19) {
                                    d0Var2 = this;
                                    obj3 = obj;
                                    bArr3 = bArr;
                                    i21 = i2;
                                    i22 = i3;
                                    bVar2 = bVar;
                                    i28 = i12;
                                    i27 = i11;
                                    i25 = i13;
                                    i26 = i20;
                                    i24 = i9;
                                    unsafe2 = unsafe;
                                } else {
                                    i4 = i3;
                                    i10 = i23;
                                }
                            } else {
                                i4 = i3;
                                i10 = i19;
                            }
                        }
                        i6 = i20;
                    }
                }
                if (i6 != i4 || i4 == 0) {
                    if (this.hasExtensions && bVar.extensionRegistry != l.getEmptyRegistry()) {
                        i23 = d.decodeExtensionOrUnknownField(i6, bArr, i10, i2, obj, this.defaultInstance, this.unknownFieldSchema, bVar);
                    } else {
                        i23 = d.decodeUnknownField(i6, bArr, i10, i2, getMutableUnknownFields(obj), bVar);
                    }
                    obj3 = obj;
                    bArr3 = bArr;
                    i21 = i2;
                    i26 = i6;
                    d0Var2 = this;
                    bVar2 = bVar;
                    i28 = i12;
                    i27 = i11;
                    i25 = i13;
                    i24 = i9;
                    unsafe2 = unsafe;
                    i22 = i4;
                } else {
                    i8 = 1048575;
                    d0Var = this;
                    i5 = i10;
                    i7 = i12;
                    i27 = i11;
                }
            } else {
                int i40 = i28;
                unsafe = unsafe2;
                i4 = i22;
                d0Var = d0Var2;
                i5 = i23;
                i6 = i26;
                i7 = i40;
                i8 = 1048575;
            }
        }
        if (i7 != i8) {
            obj2 = obj;
            unsafe.putInt(obj2, i7, i27);
        } else {
            obj2 = obj;
        }
        m0 m0Var = null;
        for (int i41 = d0Var.checkInitializedCount; i41 < d0Var.repeatedFieldOffsetStart; i41++) {
            m0Var = (m0) filterMapUnknownEnumValues(obj, d0Var.intArray[i41], m0Var, d0Var.unknownFieldSchema, obj);
        }
        if (m0Var != null) {
            d0Var.unknownFieldSchema.setBuilderToMessage(obj2, m0Var);
        }
        if (i4 == 0) {
            if (i5 != i2) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } else if (i5 > i2 || i6 != i4) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i5;
    }

    @Override // com.google.protobuf.i0
    public void writeTo(Object obj, Writer writer) throws IOException {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(obj, writer);
        } else if (this.proto3) {
            writeFieldsInAscendingOrderProto3(obj, writer);
        } else {
            writeFieldsInAscendingOrderProto2(obj, writer);
        }
    }

    private boolean isFieldPresent(Object obj, int i) {
        int presenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i);
        long j = 1048575 & presenceMaskAndOffsetAt;
        if (j != 1048575) {
            return (o0.getInt(obj, j) & (1 << (presenceMaskAndOffsetAt >>> 20))) != 0;
        }
        int typeAndOffsetAt = typeAndOffsetAt(i);
        long offset = offset(typeAndOffsetAt);
        switch (type(typeAndOffsetAt)) {
            case 0:
                return Double.doubleToRawLongBits(o0.getDouble(obj, offset)) != 0;
            case 1:
                return Float.floatToRawIntBits(o0.getFloat(obj, offset)) != 0;
            case 2:
                return o0.getLong(obj, offset) != 0;
            case 3:
                return o0.getLong(obj, offset) != 0;
            case 4:
                return o0.getInt(obj, offset) != 0;
            case 5:
                return o0.getLong(obj, offset) != 0;
            case 6:
                return o0.getInt(obj, offset) != 0;
            case 7:
                return o0.getBoolean(obj, offset);
            case 8:
                Object object = o0.getObject(obj, offset);
                if (object instanceof String) {
                    return !((String) object).isEmpty();
                }
                if (object instanceof ByteString) {
                    return !ByteString.EMPTY.equals(object);
                }
                throw new IllegalArgumentException();
            case 9:
                return o0.getObject(obj, offset) != null;
            case 10:
                return !ByteString.EMPTY.equals(o0.getObject(obj, offset));
            case 11:
                return o0.getInt(obj, offset) != 0;
            case 12:
                return o0.getInt(obj, offset) != 0;
            case 13:
                return o0.getInt(obj, offset) != 0;
            case 14:
                return o0.getLong(obj, offset) != 0;
            case 15:
                return o0.getInt(obj, offset) != 0;
            case 16:
                return o0.getLong(obj, offset) != 0;
            case 17:
                return o0.getObject(obj, offset) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private int positionForFieldNumber(int i, int i2) {
        if (i < this.minFieldNumber || i > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i, i2);
    }

    @Override // com.google.protobuf.i0
    public void mergeFrom(Object obj, h0 h0Var, l lVar) throws IOException {
        lVar.getClass();
        checkMutable(obj);
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, obj, h0Var, lVar);
    }

    private boolean equals(Object obj, Object obj2, int i) {
        int typeAndOffsetAt = typeAndOffsetAt(i);
        long offset = offset(typeAndOffsetAt);
        switch (type(typeAndOffsetAt)) {
            case 0:
                return arePresentForEquals(obj, obj2, i) && Double.doubleToLongBits(o0.getDouble(obj, offset)) == Double.doubleToLongBits(o0.getDouble(obj2, offset));
            case 1:
                return arePresentForEquals(obj, obj2, i) && Float.floatToIntBits(o0.getFloat(obj, offset)) == Float.floatToIntBits(o0.getFloat(obj2, offset));
            case 2:
                return arePresentForEquals(obj, obj2, i) && o0.getLong(obj, offset) == o0.getLong(obj2, offset);
            case 3:
                return arePresentForEquals(obj, obj2, i) && o0.getLong(obj, offset) == o0.getLong(obj2, offset);
            case 4:
                return arePresentForEquals(obj, obj2, i) && o0.getInt(obj, offset) == o0.getInt(obj2, offset);
            case 5:
                return arePresentForEquals(obj, obj2, i) && o0.getLong(obj, offset) == o0.getLong(obj2, offset);
            case 6:
                return arePresentForEquals(obj, obj2, i) && o0.getInt(obj, offset) == o0.getInt(obj2, offset);
            case 7:
                return arePresentForEquals(obj, obj2, i) && o0.getBoolean(obj, offset) == o0.getBoolean(obj2, offset);
            case 8:
                return arePresentForEquals(obj, obj2, i) && j0.safeEquals(o0.getObject(obj, offset), o0.getObject(obj2, offset));
            case 9:
                return arePresentForEquals(obj, obj2, i) && j0.safeEquals(o0.getObject(obj, offset), o0.getObject(obj2, offset));
            case 10:
                return arePresentForEquals(obj, obj2, i) && j0.safeEquals(o0.getObject(obj, offset), o0.getObject(obj2, offset));
            case 11:
                return arePresentForEquals(obj, obj2, i) && o0.getInt(obj, offset) == o0.getInt(obj2, offset);
            case 12:
                return arePresentForEquals(obj, obj2, i) && o0.getInt(obj, offset) == o0.getInt(obj2, offset);
            case 13:
                return arePresentForEquals(obj, obj2, i) && o0.getInt(obj, offset) == o0.getInt(obj2, offset);
            case 14:
                return arePresentForEquals(obj, obj2, i) && o0.getLong(obj, offset) == o0.getLong(obj2, offset);
            case 15:
                return arePresentForEquals(obj, obj2, i) && o0.getInt(obj, offset) == o0.getInt(obj2, offset);
            case 16:
                return arePresentForEquals(obj, obj2, i) && o0.getLong(obj, offset) == o0.getLong(obj2, offset);
            case 17:
                return arePresentForEquals(obj, obj2, i) && j0.safeEquals(o0.getObject(obj, offset), o0.getObject(obj2, offset));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return j0.safeEquals(o0.getObject(obj, offset), o0.getObject(obj2, offset));
            case 50:
                return j0.safeEquals(o0.getObject(obj, offset), o0.getObject(obj2, offset));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return isOneofCaseEqual(obj, obj2, i) && j0.safeEquals(o0.getObject(obj, offset), o0.getObject(obj2, offset));
            default:
                return true;
        }
    }

    @Override // com.google.protobuf.i0
    public void mergeFrom(Object obj, byte[] bArr, int i, int i2, d.b bVar) throws IOException {
        if (this.proto3) {
            parseProto3Message(obj, bArr, i, i2, bVar);
        } else {
            parseProto2Message(obj, bArr, i, i2, 0, bVar);
        }
    }

    private static boolean isInitialized(Object obj, int i, i0 i0Var) {
        return i0Var.isInitialized(o0.getObject(obj, offset(i)));
    }
}
