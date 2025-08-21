package o;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public final class h63 {
    public static final h63 g = c63.a();
    public static final h63 h = d63.a();
    public final short[] a = new short[12287];
    public final Map b;
    public final byte[] c;
    public final char[][] d;
    public final int[] e;
    public final int[][] f;

    /* loaded from: classes4.dex */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(char[] cArr, char[] cArr2) {
            return h63.d(cArr, cArr2, 0, cArr2.length);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public final char[] a;
        public final int[] b;

        public /* synthetic */ b(String str, int[] iArr, a aVar) {
            this(str, iArr);
        }

        public b(String str, int[] iArr) {
            this.a = str.toCharArray();
            this.b = iArr;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c {
        public final List a = new ArrayList(200);

        public void b(int i, int i2, String str) {
            this.a.add(new b(str, new int[]{i, i2}, null));
        }

        public void c(int i, String str) {
            this.a.add(new b(str, new int[]{i}, null));
        }
    }

    public h63(c cVar, byte[] bArr) {
        byte[] bArr2 = new byte[129];
        this.c = bArr2;
        int i = 0;
        System.arraycopy(bArr, 0, bArr2, 0, 129);
        ArrayList arrayList = new ArrayList(cVar.a.size() + 5);
        ArrayList arrayList2 = new ArrayList(cVar.a.size() + 5);
        ArrayList arrayList3 = new ArrayList(100);
        HashMap hashMap = new HashMap(20);
        for (b bVar : cVar.a) {
            char[] cArr = bVar.a;
            int[] iArr = bVar.b;
            arrayList.add(cArr);
            if (iArr.length == 1) {
                arrayList2.add(Integer.valueOf(iArr[0]));
            } else if (iArr.length == 2) {
                arrayList3.add(iArr);
                arrayList2.add(Integer.valueOf(arrayList3.size() * (-1)));
            } else {
                throw new RuntimeException("Unsupported codepoints #: " + iArr.length + " for " + new String(cArr));
            }
        }
        Arrays.fill(this.a, (short) 0);
        this.d = new char[arrayList.size()];
        this.e = new int[arrayList2.size()];
        ArrayList arrayList4 = new ArrayList(arrayList);
        Collections.sort(arrayList4, new a());
        for (short s = 0; s < this.d.length; s = (short) (s + 1)) {
            char[] cArr2 = (char[]) arrayList4.get(s);
            this.d[s] = cArr2;
            short s2 = 0;
            while (true) {
                if (s2 >= this.d.length) {
                    break;
                } else if (Arrays.equals(cArr2, (char[]) arrayList.get(s2))) {
                    Integer num = (Integer) arrayList2.get(s2);
                    int intValue = num.intValue();
                    this.e[s] = intValue;
                    if (intValue > 0) {
                        if (intValue < 12287) {
                            short[] sArr = this.a;
                            short s3 = sArr[intValue];
                            if (s3 == 0) {
                                sArr[intValue] = s;
                            } else {
                                if (e(arrayList, cArr2) < e(arrayList, this.d[s3])) {
                                    this.a[intValue] = s;
                                }
                            }
                        } else {
                            hashMap.put(num, Short.valueOf(s));
                        }
                    }
                } else {
                    s2 = (short) (s2 + 1);
                }
            }
        }
        if (hashMap.size() > 0) {
            this.b = hashMap;
        } else {
            this.b = null;
        }
        if (arrayList3.size() > 0) {
            this.f = new int[arrayList3.size()];
            while (true) {
                int[][] iArr2 = this.f;
                if (i < iArr2.length) {
                    iArr2[i] = (int[]) arrayList3.get(i);
                    i++;
                } else {
                    return;
                }
            }
        } else {
            this.f = null;
        }
    }

    public static int b(char[][] cArr, String str, int i, int i2) {
        int length = cArr.length - 1;
        int i3 = 0;
        int i4 = Integer.MIN_VALUE;
        while (i3 <= length) {
            int i5 = (i3 + length) >>> 1;
            int c2 = c(cArr[i5], str, i, i2);
            if (c2 == -1) {
                i3 = i5 + 1;
            } else if (c2 == 1) {
                length = i5 - 1;
            } else if (c2 < -10) {
                i3 = i5 + 1;
                if (i4 == Integer.MIN_VALUE || Integer.MIN_VALUE < c2) {
                    i4 = i5;
                }
            } else {
                return i5;
            }
        }
        if (i4 == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        return (i4 + 10) * (-1);
    }

    public static int c(char[] cArr, String str, int i, int i2) {
        int i3 = i2 - i;
        int min = Math.min(cArr.length, i3);
        int i4 = 1;
        while (i4 < min) {
            char charAt = str.charAt(i + i4);
            char c2 = cArr[i4];
            if (c2 < charAt) {
                if (charAt == ';') {
                    return 1;
                }
                return -1;
            } else if (c2 > charAt) {
                if (c2 != ';') {
                    return 1;
                }
                return -1;
            } else {
                i4++;
            }
        }
        if (cArr.length > i4) {
            if (cArr[i4] != ';') {
                return 1;
            }
            return -1;
        } else if (i3 > i4) {
            if (str.charAt(i + i4) == ';') {
                return 1;
            }
            return -((i3 - i4) + 10);
        } else {
            return 0;
        }
    }

    public static int d(char[] cArr, char[] cArr2, int i, int i2) {
        int i3 = i2 - i;
        int min = Math.min(cArr.length, i3);
        int i4 = 1;
        while (i4 < min) {
            char c2 = cArr2[i + i4];
            char c3 = cArr[i4];
            if (c3 < c2) {
                if (c2 == ';') {
                    return 1;
                }
                return -1;
            } else if (c3 > c2) {
                if (c3 != ';') {
                    return 1;
                }
                return -1;
            } else {
                i4++;
            }
        }
        if (cArr.length > i4) {
            if (cArr[i4] != ';') {
                return 1;
            }
            return -1;
        } else if (i3 > i4) {
            if (cArr2[i + i4] == ';') {
                return 1;
            }
            return -((i3 - i4) + 10);
        } else {
            return 0;
        }
    }

    public static int e(List list, char[] cArr) {
        Iterator it2 = list.iterator();
        int i = 0;
        while (it2.hasNext()) {
            if (Arrays.equals((char[]) it2.next(), cArr)) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
