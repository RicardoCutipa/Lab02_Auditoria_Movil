package o;

import java.util.List;
import java.util.RandomAccess;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class qj5 extends kotlin.collections.b implements RandomAccess {
    public static final a c = new a(null);
    public final ByteString[] a;
    public final int[] b;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ void b(a aVar, long j, qd0 qd0Var, int i, List list, int i2, int i3, List list2, int i4, Object obj) {
            long j2;
            int i5;
            int i6;
            int i7;
            if ((i4 & 1) != 0) {
                j2 = 0;
            } else {
                j2 = j;
            }
            if ((i4 & 4) != 0) {
                i5 = 0;
            } else {
                i5 = i;
            }
            if ((i4 & 16) != 0) {
                i6 = 0;
            } else {
                i6 = i2;
            }
            if ((i4 & 32) != 0) {
                i7 = list.size();
            } else {
                i7 = i3;
            }
            aVar.a(j2, qd0Var, i5, list, i6, i7, list2);
        }

        public final void a(long j, qd0 qd0Var, int i, List list, int i2, int i3, List list2) {
            boolean z;
            int i4;
            int i5;
            int i6;
            boolean z2;
            int i7;
            int i8;
            qd0 qd0Var2;
            boolean z3;
            int i9 = i;
            if (i2 < i3) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (i2 < i3) {
                    int i10 = i2;
                    while (true) {
                        int i11 = i10 + 1;
                        if (((ByteString) list.get(i10)).size() >= i9) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            if (i11 >= i3) {
                                break;
                            }
                            i10 = i11;
                        } else {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                    }
                }
                ByteString byteString = (ByteString) list.get(i2);
                ByteString byteString2 = (ByteString) list.get(i3 - 1);
                if (i9 == byteString.size()) {
                    int i12 = i2 + 1;
                    i4 = i12;
                    i5 = ((Number) list2.get(i2)).intValue();
                    byteString = (ByteString) list.get(i12);
                } else {
                    i4 = i2;
                    i5 = -1;
                }
                if (byteString.getByte(i9) != byteString2.getByte(i9)) {
                    int i13 = i4 + 1;
                    int i14 = 1;
                    if (i13 < i3) {
                        while (true) {
                            int i15 = i13 + 1;
                            if (((ByteString) list.get(i13 - 1)).getByte(i9) != ((ByteString) list.get(i13)).getByte(i9)) {
                                i14++;
                            }
                            if (i15 >= i3) {
                                break;
                            }
                            i13 = i15;
                        }
                    }
                    long c = j + c(qd0Var) + 2 + (i14 * 2);
                    qd0Var.writeInt(i14);
                    qd0Var.writeInt(i5);
                    if (i4 < i3) {
                        int i16 = i4;
                        while (true) {
                            int i17 = i16 + 1;
                            byte b = ((ByteString) list.get(i16)).getByte(i9);
                            if (i16 == i4 || b != ((ByteString) list.get(i16 - 1)).getByte(i9)) {
                                qd0Var.writeInt(b & 255);
                            }
                            if (i17 >= i3) {
                                break;
                            }
                            i16 = i17;
                        }
                    }
                    qd0 qd0Var3 = new qd0();
                    while (i4 < i3) {
                        byte b2 = ((ByteString) list.get(i4)).getByte(i9);
                        int i18 = i4 + 1;
                        if (i18 < i3) {
                            int i19 = i18;
                            while (true) {
                                int i20 = i19 + 1;
                                if (b2 != ((ByteString) list.get(i19)).getByte(i9)) {
                                    i7 = i19;
                                    break;
                                } else if (i20 >= i3) {
                                    break;
                                } else {
                                    i19 = i20;
                                }
                            }
                        }
                        i7 = i3;
                        if (i18 == i7 && i9 + 1 == ((ByteString) list.get(i4)).size()) {
                            qd0Var.writeInt(((Number) list2.get(i4)).intValue());
                            i8 = i7;
                            qd0Var2 = qd0Var3;
                        } else {
                            qd0Var.writeInt(((int) (c + c(qd0Var3))) * (-1));
                            i8 = i7;
                            qd0Var2 = qd0Var3;
                            a(c, qd0Var3, i9 + 1, list, i4, i7, list2);
                        }
                        qd0Var3 = qd0Var2;
                        i4 = i8;
                    }
                    qd0Var.O(qd0Var3);
                    return;
                }
                int min = Math.min(byteString.size(), byteString2.size());
                if (i9 < min) {
                    int i21 = i9;
                    i6 = 0;
                    while (true) {
                        int i22 = i21 + 1;
                        if (byteString.getByte(i21) != byteString2.getByte(i21)) {
                            break;
                        }
                        i6++;
                        if (i22 >= min) {
                            break;
                        }
                        i21 = i22;
                    }
                } else {
                    i6 = 0;
                }
                long c2 = j + c(qd0Var) + 2 + i6 + 1;
                qd0Var.writeInt(-i6);
                qd0Var.writeInt(i5);
                int i23 = i9 + i6;
                if (i9 < i23) {
                    while (true) {
                        int i24 = i9 + 1;
                        qd0Var.writeInt(byteString.getByte(i9) & 255);
                        if (i24 >= i23) {
                            break;
                        }
                        i9 = i24;
                    }
                }
                if (i4 + 1 == i3) {
                    if (i23 == ((ByteString) list.get(i4)).size()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        qd0Var.writeInt(((Number) list2.get(i4)).intValue());
                        return;
                    }
                    throw new IllegalStateException("Check failed.".toString());
                }
                qd0 qd0Var4 = new qd0();
                qd0Var.writeInt(((int) (c(qd0Var4) + c2)) * (-1));
                a(c2, qd0Var4, i23, list, i4, i3, list2);
                qd0Var.O(qd0Var4);
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        public final long c(qd0 qd0Var) {
            return qd0Var.x() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:55:0x00da, code lost:
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final o.qj5 d(okio.ByteString... r17) {
            /*
                Method dump skipped, instructions count: 307
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: o.qj5.a.d(okio.ByteString[]):o.qj5");
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ qj5(ByteString[] byteStringArr, int[] iArr, nf1 nf1Var) {
        this(byteStringArr, iArr);
    }

    public static final qj5 h(ByteString... byteStringArr) {
        return c.d(byteStringArr);
    }

    public /* bridge */ boolean a(ByteString byteString) {
        return super.contains(byteString);
    }

    @Override // kotlin.collections.b, java.util.List
    /* renamed from: b */
    public ByteString get(int i) {
        return this.a[i];
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof ByteString)) {
            return false;
        }
        return a((ByteString) obj);
    }

    public final ByteString[] d() {
        return this.a;
    }

    public final int[] e() {
        return this.b;
    }

    public /* bridge */ int f(ByteString byteString) {
        return super.indexOf(byteString);
    }

    public /* bridge */ int g(ByteString byteString) {
        return super.lastIndexOf(byteString);
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
        return this.a.length;
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof ByteString)) {
            return -1;
        }
        return f((ByteString) obj);
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof ByteString)) {
            return -1;
        }
        return g((ByteString) obj);
    }

    public qj5(ByteString[] byteStringArr, int[] iArr) {
        this.a = byteStringArr;
        this.b = iArr;
    }
}
