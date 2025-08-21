package androidx.work;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import x.h;
/* compiled from: Data.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: b  reason: collision with root package name */
    public static final b f222b;

    /* renamed from: a  reason: collision with root package name */
    public HashMap f223a;

    /* compiled from: Data.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public HashMap f224a = new HashMap();

        public final void a(HashMap hashMap) {
            for (Map.Entry entry : hashMap.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    this.f224a.put(str, null);
                } else {
                    Class<?> cls = value.getClass();
                    if (cls != Boolean.class && cls != Byte.class && cls != Integer.class && cls != Long.class && cls != Float.class && cls != Double.class && cls != String.class && cls != Boolean[].class && cls != Byte[].class && cls != Integer[].class && cls != Long[].class && cls != Float[].class && cls != Double[].class && cls != String[].class) {
                        int i6 = 0;
                        if (cls == boolean[].class) {
                            HashMap hashMap2 = this.f224a;
                            boolean[] zArr = (boolean[]) value;
                            b bVar = b.f222b;
                            Boolean[] boolArr = new Boolean[zArr.length];
                            while (i6 < zArr.length) {
                                boolArr[i6] = Boolean.valueOf(zArr[i6]);
                                i6++;
                            }
                            hashMap2.put(str, boolArr);
                        } else if (cls == byte[].class) {
                            HashMap hashMap3 = this.f224a;
                            byte[] bArr = (byte[]) value;
                            b bVar2 = b.f222b;
                            Byte[] bArr2 = new Byte[bArr.length];
                            while (i6 < bArr.length) {
                                bArr2[i6] = Byte.valueOf(bArr[i6]);
                                i6++;
                            }
                            hashMap3.put(str, bArr2);
                        } else if (cls == int[].class) {
                            HashMap hashMap4 = this.f224a;
                            int[] iArr = (int[]) value;
                            b bVar3 = b.f222b;
                            Integer[] numArr = new Integer[iArr.length];
                            while (i6 < iArr.length) {
                                numArr[i6] = Integer.valueOf(iArr[i6]);
                                i6++;
                            }
                            hashMap4.put(str, numArr);
                        } else if (cls == long[].class) {
                            HashMap hashMap5 = this.f224a;
                            long[] jArr = (long[]) value;
                            b bVar4 = b.f222b;
                            Long[] lArr = new Long[jArr.length];
                            while (i6 < jArr.length) {
                                lArr[i6] = Long.valueOf(jArr[i6]);
                                i6++;
                            }
                            hashMap5.put(str, lArr);
                        } else if (cls == float[].class) {
                            HashMap hashMap6 = this.f224a;
                            float[] fArr = (float[]) value;
                            b bVar5 = b.f222b;
                            Float[] fArr2 = new Float[fArr.length];
                            while (i6 < fArr.length) {
                                fArr2[i6] = Float.valueOf(fArr[i6]);
                                i6++;
                            }
                            hashMap6.put(str, fArr2);
                        } else if (cls == double[].class) {
                            HashMap hashMap7 = this.f224a;
                            double[] dArr = (double[]) value;
                            b bVar6 = b.f222b;
                            Double[] dArr2 = new Double[dArr.length];
                            while (i6 < dArr.length) {
                                dArr2[i6] = Double.valueOf(dArr[i6]);
                                i6++;
                            }
                            hashMap7.put(str, dArr2);
                        } else {
                            throw new IllegalArgumentException(String.format("Key %s has invalid type %s", str, cls));
                        }
                    } else {
                        this.f224a.put(str, value);
                    }
                }
            }
        }
    }

    static {
        h.b("Data");
        b bVar = new b(new HashMap());
        b(bVar);
        f222b = bVar;
    }

    public b() {
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0044 -> B:34:0x0044). Please submit an issue!!! */
    public static b a(byte[] bArr) {
        ObjectInputStream objectInputStream;
        if (bArr.length <= 10240) {
            HashMap hashMap = new HashMap();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ObjectInputStream objectInputStream2 = null;
            try {
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                } catch (IOException unused) {
                }
                try {
                    for (int readInt = objectInputStream.readInt(); readInt > 0; readInt--) {
                        hashMap.put(objectInputStream.readUTF(), objectInputStream.readObject());
                    }
                    objectInputStream.close();
                } catch (IOException | ClassNotFoundException unused2) {
                    objectInputStream2 = objectInputStream;
                    if (objectInputStream2 != null) {
                        objectInputStream2.close();
                    }
                    byteArrayInputStream.close();
                    return new b(hashMap);
                } catch (Throwable th) {
                    th = th;
                    objectInputStream2 = objectInputStream;
                    if (objectInputStream2 != null) {
                        try {
                            objectInputStream2.close();
                        } catch (IOException unused3) {
                        }
                    }
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException unused4) {
                    }
                    throw th;
                }
            } catch (IOException | ClassNotFoundException unused5) {
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                byteArrayInputStream.close();
            } catch (IOException unused6) {
            }
            return new b(hashMap);
        }
        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
    }

    public static byte[] b(b bVar) {
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            } catch (Throwable th) {
                th = th;
                objectOutputStream = null;
            }
        } catch (IOException unused) {
        }
        try {
            objectOutputStream.writeInt(bVar.f223a.size());
            for (Map.Entry entry : bVar.f223a.entrySet()) {
                objectOutputStream.writeUTF((String) entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            try {
                objectOutputStream.close();
            } catch (IOException unused2) {
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused3) {
            }
            if (byteArrayOutputStream.size() <= 10240) {
                return byteArrayOutputStream.toByteArray();
            }
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        } catch (IOException unused4) {
            objectOutputStream2 = objectOutputStream;
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException unused5) {
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused6) {
            }
            return byteArray;
        } catch (Throwable th2) {
            th = th2;
            if (objectOutputStream != null) {
                try {
                    objectOutputStream.close();
                } catch (IOException unused7) {
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused8) {
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        boolean z5;
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        Set<String> keySet = this.f223a.keySet();
        if (!keySet.equals(bVar.f223a.keySet())) {
            return false;
        }
        for (String str : keySet) {
            Object obj2 = this.f223a.get(str);
            Object obj3 = bVar.f223a.get(str);
            if (obj2 != null && obj3 != null) {
                if ((obj2 instanceof Object[]) && (obj3 instanceof Object[])) {
                    z5 = Arrays.deepEquals((Object[]) obj2, (Object[]) obj3);
                    continue;
                } else {
                    z5 = obj2.equals(obj3);
                    continue;
                }
            } else if (obj2 == obj3) {
                z5 = true;
                continue;
            } else {
                z5 = false;
                continue;
            }
            if (!z5) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f223a.hashCode() * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Data {");
        if (!this.f223a.isEmpty()) {
            for (String str : this.f223a.keySet()) {
                sb.append(str);
                sb.append(" : ");
                Object obj = this.f223a.get(str);
                if (obj instanceof Object[]) {
                    sb.append(Arrays.toString((Object[]) obj));
                } else {
                    sb.append(obj);
                }
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    public b(b bVar) {
        this.f223a = new HashMap(bVar.f223a);
    }

    public b(HashMap hashMap) {
        this.f223a = new HashMap(hashMap);
    }
}
