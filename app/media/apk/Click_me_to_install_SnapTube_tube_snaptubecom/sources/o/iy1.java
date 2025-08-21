package o;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.text.Cue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.mozilla.javascript.Context;
/* loaded from: classes2.dex */
public final class iy1 {
    public static final byte[] h = {0, 7, 8, 15};
    public static final byte[] i = {0, 119, -120, -1};
    public static final byte[] j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public final Paint a;
    public final Paint b;
    public final Canvas c;
    public final b d;
    public final a e;
    public final h f;
    public Bitmap g;

    /* loaded from: classes2.dex */
    public static final class a {
        public final int a;
        public final int[] b;
        public final int[] c;
        public final int[] d;

        public a(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.a = i;
            this.b = iArr;
            this.c = iArr2;
            this.d = iArr3;
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public b(int i, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c {
        public final int a;
        public final boolean b;
        public final byte[] c;
        public final byte[] d;

        public c(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.a = i;
            this.b = z;
            this.c = bArr;
            this.d = bArr2;
        }
    }

    /* loaded from: classes2.dex */
    public static final class d {
        public final int a;
        public final int b;
        public final int c;
        public final SparseArray d;

        public d(int i, int i2, int i3, SparseArray sparseArray) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = sparseArray;
        }
    }

    /* loaded from: classes2.dex */
    public static final class e {
        public final int a;
        public final int b;

        public e(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    /* loaded from: classes2.dex */
    public static final class f {
        public final int a;
        public final boolean b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final SparseArray k;

        public f(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray sparseArray) {
            this.a = i;
            this.b = z;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
            this.h = i7;
            this.i = i8;
            this.j = i9;
            this.k = sparseArray;
        }

        public void a(f fVar) {
            SparseArray sparseArray = fVar.k;
            for (int i = 0; i < sparseArray.size(); i++) {
                this.k.put(sparseArray.keyAt(i), (g) sparseArray.valueAt(i));
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class g {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public g(int i, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
        }
    }

    /* loaded from: classes2.dex */
    public static final class h {
        public final int a;
        public final int b;
        public final SparseArray c = new SparseArray();
        public final SparseArray d = new SparseArray();
        public final SparseArray e = new SparseArray();
        public final SparseArray f = new SparseArray();
        public final SparseArray g = new SparseArray();
        public b h;
        public d i;

        public h(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public void a() {
            this.c.clear();
            this.d.clear();
            this.e.clear();
            this.f.clear();
            this.g.clear();
            this.h = null;
            this.i = null;
        }
    }

    public iy1(int i2, int i3) {
        Paint paint = new Paint();
        this.a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.c = new Canvas();
        this.d = new b(719, 575, 0, 719, 0, 575);
        this.e = new a(0, c(), d(), e());
        this.f = new h(i2, i3);
    }

    public static byte[] a(int i2, int i3, dm5 dm5Var) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) dm5Var.h(i3);
        }
        return bArr;
    }

    public static int[] c() {
        return new int[]{0, -1, ViewCompat.MEASURED_STATE_MASK, -8421505};
    }

    public static int[] d() {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i7 = 1; i7 < 16; i7++) {
            if (i7 < 8) {
                if ((i7 & 1) != 0) {
                    i4 = 255;
                } else {
                    i4 = 0;
                }
                if ((i7 & 2) != 0) {
                    i5 = 255;
                } else {
                    i5 = 0;
                }
                if ((i7 & 4) != 0) {
                    i6 = 255;
                } else {
                    i6 = 0;
                }
                iArr[i7] = f(255, i4, i5, i6);
            } else {
                int i8 = 127;
                if ((i7 & 1) != 0) {
                    i2 = 127;
                } else {
                    i2 = 0;
                }
                if ((i7 & 2) != 0) {
                    i3 = 127;
                } else {
                    i3 = 0;
                }
                if ((i7 & 4) == 0) {
                    i8 = 0;
                }
                iArr[i7] = f(255, i2, i3, i8);
            }
        }
        return iArr;
    }

    public static int[] e() {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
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
        int i19;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i20 = 0; i20 < 256; i20++) {
            int i21 = 255;
            if (i20 < 8) {
                if ((i20 & 1) != 0) {
                    i18 = 255;
                } else {
                    i18 = 0;
                }
                if ((i20 & 2) != 0) {
                    i19 = 255;
                } else {
                    i19 = 0;
                }
                if ((i20 & 4) == 0) {
                    i21 = 0;
                }
                iArr[i20] = f(63, i18, i19, i21);
            } else {
                int i22 = i20 & 136;
                int i23 = Context.VERSION_1_7;
                int i24 = 85;
                if (i22 != 0) {
                    if (i22 != 8) {
                        int i25 = 43;
                        if (i22 != 128) {
                            if (i22 == 136) {
                                if ((i20 & 1) != 0) {
                                    i14 = 43;
                                } else {
                                    i14 = 0;
                                }
                                if ((i20 & 16) != 0) {
                                    i15 = 85;
                                } else {
                                    i15 = 0;
                                }
                                int i26 = i14 + i15;
                                if ((i20 & 2) != 0) {
                                    i16 = 43;
                                } else {
                                    i16 = 0;
                                }
                                if ((i20 & 32) != 0) {
                                    i17 = 85;
                                } else {
                                    i17 = 0;
                                }
                                int i27 = i16 + i17;
                                if ((i20 & 4) == 0) {
                                    i25 = 0;
                                }
                                if ((i20 & 64) == 0) {
                                    i24 = 0;
                                }
                                iArr[i20] = f(255, i26, i27, i25 + i24);
                            }
                        } else {
                            if ((i20 & 1) != 0) {
                                i10 = 43;
                            } else {
                                i10 = 0;
                            }
                            int i28 = i10 + 127;
                            if ((i20 & 16) != 0) {
                                i11 = 85;
                            } else {
                                i11 = 0;
                            }
                            int i29 = i28 + i11;
                            if ((i20 & 2) != 0) {
                                i12 = 43;
                            } else {
                                i12 = 0;
                            }
                            int i30 = i12 + 127;
                            if ((i20 & 32) != 0) {
                                i13 = 85;
                            } else {
                                i13 = 0;
                            }
                            int i31 = i30 + i13;
                            if ((i20 & 4) == 0) {
                                i25 = 0;
                            }
                            int i32 = i25 + 127;
                            if ((i20 & 64) == 0) {
                                i24 = 0;
                            }
                            iArr[i20] = f(255, i29, i31, i32 + i24);
                        }
                    } else {
                        if ((i20 & 1) != 0) {
                            i6 = 85;
                        } else {
                            i6 = 0;
                        }
                        if ((i20 & 16) != 0) {
                            i7 = Context.VERSION_1_7;
                        } else {
                            i7 = 0;
                        }
                        int i33 = i6 + i7;
                        if ((i20 & 2) != 0) {
                            i8 = 85;
                        } else {
                            i8 = 0;
                        }
                        if ((i20 & 32) != 0) {
                            i9 = Context.VERSION_1_7;
                        } else {
                            i9 = 0;
                        }
                        int i34 = i8 + i9;
                        if ((i20 & 4) == 0) {
                            i24 = 0;
                        }
                        if ((i20 & 64) == 0) {
                            i23 = 0;
                        }
                        iArr[i20] = f(127, i33, i34, i24 + i23);
                    }
                } else {
                    if ((i20 & 1) != 0) {
                        i2 = 85;
                    } else {
                        i2 = 0;
                    }
                    if ((i20 & 16) != 0) {
                        i3 = Context.VERSION_1_7;
                    } else {
                        i3 = 0;
                    }
                    int i35 = i2 + i3;
                    if ((i20 & 2) != 0) {
                        i4 = 85;
                    } else {
                        i4 = 0;
                    }
                    if ((i20 & 32) != 0) {
                        i5 = Context.VERSION_1_7;
                    } else {
                        i5 = 0;
                    }
                    int i36 = i4 + i5;
                    if ((i20 & 4) == 0) {
                        i24 = 0;
                    }
                    if ((i20 & 64) == 0) {
                        i23 = 0;
                    }
                    iArr[i20] = f(255, i35, i36, i24 + i23);
                }
            }
        }
        return iArr;
    }

    public static int f(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0083 A[LOOP:0: B:3:0x0009->B:33:0x0083, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int g(o.dm5 r13, int[] r14, byte[] r15, int r16, int r17, android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L9:
            r3 = 2
            int r4 = r13.h(r3)
            r5 = 1
            if (r4 == 0) goto L14
            r11 = r2
        L12:
            r12 = 1
            goto L61
        L14:
            boolean r4 = r13.g()
            r6 = 3
            if (r4 == 0) goto L28
            int r4 = r13.h(r6)
            int r4 = r4 + r6
            int r3 = r13.h(r3)
        L24:
            r11 = r2
            r12 = r4
            r4 = r3
            goto L61
        L28:
            boolean r4 = r13.g()
            if (r4 == 0) goto L31
            r11 = r2
            r4 = 0
            goto L12
        L31:
            int r4 = r13.h(r3)
            if (r4 == 0) goto L5e
            if (r4 == r5) goto L5a
            if (r4 == r3) goto L4e
            if (r4 == r6) goto L41
            r11 = r2
            r4 = 0
        L3f:
            r12 = 0
            goto L61
        L41:
            r4 = 8
            int r4 = r13.h(r4)
            int r4 = r4 + 29
            int r3 = r13.h(r3)
            goto L24
        L4e:
            r4 = 4
            int r4 = r13.h(r4)
            int r4 = r4 + 12
            int r3 = r13.h(r3)
            goto L24
        L5a:
            r11 = r2
            r4 = 0
            r12 = 2
            goto L61
        L5e:
            r4 = 0
            r11 = 1
            goto L3f
        L61:
            if (r12 == 0) goto L7f
            if (r8 == 0) goto L7f
            if (r15 == 0) goto L69
            r4 = r15[r4]
        L69:
            r2 = r14[r4]
            r8.setColor(r2)
            float r3 = (float) r10
            float r4 = (float) r1
            int r2 = r10 + r12
            float r6 = (float) r2
            int r2 = r1 + 1
            float r7 = (float) r2
            r2 = r19
            r5 = r6
            r6 = r7
            r7 = r18
            r2.drawRect(r3, r4, r5, r6, r7)
        L7f:
            int r10 = r10 + r12
            if (r11 == 0) goto L83
            return r10
        L83:
            r2 = r11
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: o.iy1.g(o.dm5, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090 A[LOOP:0: B:3:0x0009->B:36:0x0090, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int h(o.dm5 r13, int[] r14, byte[] r15, int r16, int r17, android.graphics.Paint r18, android.graphics.Canvas r19) {
        /*
            r0 = r13
            r1 = r17
            r8 = r18
            r9 = 0
            r10 = r16
            r2 = 0
        L9:
            r3 = 4
            int r4 = r13.h(r3)
            r5 = 1
            if (r4 == 0) goto L15
            r11 = r2
        L12:
            r12 = 1
            goto L6e
        L15:
            boolean r4 = r13.g()
            r6 = 3
            if (r4 != 0) goto L2c
            int r3 = r13.h(r6)
            if (r3 == 0) goto L28
            int r3 = r3 + 2
            r11 = r2
            r12 = r3
            r4 = 0
            goto L6e
        L28:
            r4 = 0
            r11 = 1
        L2a:
            r12 = 0
            goto L6e
        L2c:
            boolean r4 = r13.g()
            r7 = 2
            if (r4 != 0) goto L40
            int r4 = r13.h(r7)
            int r4 = r4 + r3
            int r3 = r13.h(r3)
        L3c:
            r11 = r2
            r12 = r4
            r4 = r3
            goto L6e
        L40:
            int r4 = r13.h(r7)
            if (r4 == 0) goto L6b
            if (r4 == r5) goto L67
            if (r4 == r7) goto L5c
            if (r4 == r6) goto L4f
            r11 = r2
            r4 = 0
            goto L2a
        L4f:
            r4 = 8
            int r4 = r13.h(r4)
            int r4 = r4 + 25
            int r3 = r13.h(r3)
            goto L3c
        L5c:
            int r4 = r13.h(r3)
            int r4 = r4 + 9
            int r3 = r13.h(r3)
            goto L3c
        L67:
            r11 = r2
            r4 = 0
            r12 = 2
            goto L6e
        L6b:
            r11 = r2
            r4 = 0
            goto L12
        L6e:
            if (r12 == 0) goto L8c
            if (r8 == 0) goto L8c
            if (r15 == 0) goto L76
            r4 = r15[r4]
        L76:
            r2 = r14[r4]
            r8.setColor(r2)
            float r3 = (float) r10
            float r4 = (float) r1
            int r2 = r10 + r12
            float r6 = (float) r2
            int r2 = r1 + 1
            float r7 = (float) r2
            r2 = r19
            r5 = r6
            r6 = r7
            r7 = r18
            r2.drawRect(r3, r4, r5, r6, r7)
        L8c:
            int r10 = r10 + r12
            if (r11 == 0) goto L90
            return r10
        L90:
            r2 = r11
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: o.iy1.h(o.dm5, int[], byte[], int, int, android.graphics.Paint, android.graphics.Canvas):int");
    }

    public static int i(dm5 dm5Var, int[] iArr, byte[] bArr, int i2, int i3, Paint paint, Canvas canvas) {
        boolean z;
        int h2;
        int i4 = i2;
        boolean z2 = false;
        while (true) {
            byte h3 = dm5Var.h(8);
            if (h3 != 0) {
                z = z2;
                h2 = 1;
            } else if (!dm5Var.g()) {
                int h4 = dm5Var.h(7);
                if (h4 != 0) {
                    z = z2;
                    h2 = h4;
                    h3 = 0;
                } else {
                    h3 = 0;
                    z = true;
                    h2 = 0;
                }
            } else {
                z = z2;
                h2 = dm5Var.h(7);
                h3 = dm5Var.h(8);
            }
            if (h2 != 0 && paint != null) {
                if (bArr != null) {
                    h3 = bArr[h3];
                }
                paint.setColor(iArr[h3]);
                canvas.drawRect(i4, i3, i4 + h2, i3 + 1, paint);
            }
            i4 += h2;
            if (z) {
                return i4;
            }
            z2 = z;
        }
    }

    public static void j(byte[] bArr, int[] iArr, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        byte[] bArr5;
        dm5 dm5Var = new dm5(bArr);
        int i5 = i3;
        int i6 = i4;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        byte[] bArr8 = null;
        while (dm5Var.b() != 0) {
            int h2 = dm5Var.h(8);
            if (h2 != 240) {
                switch (h2) {
                    case 16:
                        if (i2 == 3) {
                            if (bArr6 == null) {
                                bArr3 = i;
                            } else {
                                bArr3 = bArr6;
                            }
                        } else if (i2 == 2) {
                            if (bArr8 == null) {
                                bArr3 = h;
                            } else {
                                bArr3 = bArr8;
                            }
                        } else {
                            bArr2 = null;
                            i5 = g(dm5Var, iArr, bArr2, i5, i6, paint, canvas);
                            dm5Var.c();
                            continue;
                        }
                        bArr2 = bArr3;
                        i5 = g(dm5Var, iArr, bArr2, i5, i6, paint, canvas);
                        dm5Var.c();
                        continue;
                    case 17:
                        if (i2 == 3) {
                            if (bArr7 == null) {
                                bArr5 = j;
                            } else {
                                bArr5 = bArr7;
                            }
                            bArr4 = bArr5;
                        } else {
                            bArr4 = null;
                        }
                        i5 = h(dm5Var, iArr, bArr4, i5, i6, paint, canvas);
                        dm5Var.c();
                        continue;
                    case 18:
                        i5 = i(dm5Var, iArr, null, i5, i6, paint, canvas);
                        continue;
                    default:
                        switch (h2) {
                            case 32:
                                bArr8 = a(4, 4, dm5Var);
                                continue;
                            case 33:
                                bArr6 = a(4, 8, dm5Var);
                                continue;
                            case 34:
                                bArr7 = a(16, 8, dm5Var);
                                continue;
                            default:
                                continue;
                        }
                }
            } else {
                i6 += 2;
                i5 = i3;
            }
        }
    }

    public static void k(c cVar, a aVar, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i2 == 3) {
            iArr = aVar.d;
        } else if (i2 == 2) {
            iArr = aVar.c;
        } else {
            iArr = aVar.b;
        }
        int[] iArr2 = iArr;
        j(cVar.c, iArr2, i2, i3, i4, paint, canvas);
        j(cVar.d, iArr2, i2, i3, i4 + 1, paint, canvas);
    }

    public static a l(dm5 dm5Var, int i2) {
        int[] iArr;
        int h2;
        int i3;
        int h3;
        int h4;
        int i4;
        int i5 = 8;
        int h5 = dm5Var.h(8);
        dm5Var.q(8);
        int i6 = 2;
        int i7 = i2 - 2;
        int[] c2 = c();
        int[] d2 = d();
        int[] e2 = e();
        while (i7 > 0) {
            int h6 = dm5Var.h(i5);
            int h7 = dm5Var.h(i5);
            if ((h7 & 128) != 0) {
                iArr = c2;
            } else if ((h7 & 64) != 0) {
                iArr = d2;
            } else {
                iArr = e2;
            }
            if ((h7 & 1) != 0) {
                h4 = dm5Var.h(i5);
                i4 = dm5Var.h(i5);
                h2 = dm5Var.h(i5);
                h3 = dm5Var.h(i5);
                i3 = i7 - 6;
            } else {
                int h8 = dm5Var.h(4) << 4;
                h2 = dm5Var.h(4) << 4;
                i3 = i7 - 4;
                h3 = dm5Var.h(i6) << 6;
                h4 = dm5Var.h(6) << i6;
                i4 = h8;
            }
            if (h4 == 0) {
                i4 = 0;
                h2 = 0;
                h3 = 255;
            }
            double d3 = h4;
            double d4 = i4 - 128;
            double d5 = h2 - 128;
            iArr[h6] = f((byte) (255 - (h3 & 255)), ni8.r((int) (d3 + (1.402d * d4)), 0, 255), ni8.r((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 0, 255), ni8.r((int) (d3 + (d5 * 1.772d)), 0, 255));
            i7 = i3;
            h5 = h5;
            i5 = 8;
            i6 = 2;
        }
        return new a(h5, c2, d2, e2);
    }

    public static b m(dm5 dm5Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        dm5Var.q(4);
        boolean g2 = dm5Var.g();
        dm5Var.q(3);
        int h2 = dm5Var.h(16);
        int h3 = dm5Var.h(16);
        if (g2) {
            int h4 = dm5Var.h(16);
            int h5 = dm5Var.h(16);
            int h6 = dm5Var.h(16);
            i3 = dm5Var.h(16);
            i2 = h5;
            i5 = h6;
            i4 = h4;
        } else {
            i2 = h2;
            i3 = h3;
            i4 = 0;
            i5 = 0;
        }
        return new b(h2, h3, i4, i2, i5, i3);
    }

    public static c n(dm5 dm5Var) {
        byte[] bArr;
        int h2 = dm5Var.h(16);
        dm5Var.q(4);
        int h3 = dm5Var.h(2);
        boolean g2 = dm5Var.g();
        dm5Var.q(1);
        byte[] bArr2 = null;
        if (h3 == 1) {
            dm5Var.q(dm5Var.h(8) * 16);
        } else if (h3 == 0) {
            int h4 = dm5Var.h(16);
            int h5 = dm5Var.h(16);
            if (h4 > 0) {
                bArr2 = new byte[h4];
                dm5Var.k(bArr2, 0, h4);
            }
            if (h5 > 0) {
                bArr = new byte[h5];
                dm5Var.k(bArr, 0, h5);
                return new c(h2, g2, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new c(h2, g2, bArr2, bArr);
    }

    public static d o(dm5 dm5Var, int i2) {
        int h2 = dm5Var.h(8);
        int h3 = dm5Var.h(4);
        int h4 = dm5Var.h(2);
        dm5Var.q(2);
        int i3 = i2 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i3 > 0) {
            int h5 = dm5Var.h(8);
            dm5Var.q(8);
            i3 -= 6;
            sparseArray.put(h5, new e(dm5Var.h(16), dm5Var.h(16)));
        }
        return new d(h2, h3, h4, sparseArray);
    }

    public static f p(dm5 dm5Var, int i2) {
        int i3;
        int i4;
        int h2 = dm5Var.h(8);
        dm5Var.q(4);
        boolean g2 = dm5Var.g();
        dm5Var.q(3);
        int i5 = 16;
        int h3 = dm5Var.h(16);
        int h4 = dm5Var.h(16);
        int h5 = dm5Var.h(3);
        int h6 = dm5Var.h(3);
        int i6 = 2;
        dm5Var.q(2);
        int h7 = dm5Var.h(8);
        int h8 = dm5Var.h(8);
        int h9 = dm5Var.h(4);
        int h10 = dm5Var.h(2);
        dm5Var.q(2);
        int i7 = i2 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i7 > 0) {
            int h11 = dm5Var.h(i5);
            int h12 = dm5Var.h(i6);
            int h13 = dm5Var.h(i6);
            int h14 = dm5Var.h(12);
            int i8 = h10;
            dm5Var.q(4);
            int h15 = dm5Var.h(12);
            int i9 = i7 - 6;
            if (h12 != 1 && h12 != 2) {
                i7 = i9;
                i4 = 0;
                i3 = 0;
                sparseArray.put(h11, new g(h12, h13, h14, h15, i4, i3));
                h10 = i8;
                i6 = 2;
                i5 = 16;
            }
            i7 -= 8;
            i4 = dm5Var.h(8);
            i3 = dm5Var.h(8);
            sparseArray.put(h11, new g(h12, h13, h14, h15, i4, i3));
            h10 = i8;
            i6 = 2;
            i5 = 16;
        }
        return new f(h2, g2, h3, h4, h5, h6, h7, h8, h9, h10, sparseArray);
    }

    public static void q(dm5 dm5Var, h hVar) {
        f fVar;
        int h2 = dm5Var.h(8);
        int h3 = dm5Var.h(16);
        int h4 = dm5Var.h(16);
        int d2 = dm5Var.d() + h4;
        if (h4 * 8 > dm5Var.b()) {
            ga4.i("DvbParser", "Data field length exceeds limit");
            dm5Var.q(dm5Var.b());
            return;
        }
        switch (h2) {
            case 16:
                if (h3 == hVar.a) {
                    d dVar = hVar.i;
                    d o2 = o(dm5Var, h4);
                    if (o2.c != 0) {
                        hVar.i = o2;
                        hVar.c.clear();
                        hVar.d.clear();
                        hVar.e.clear();
                        break;
                    } else if (dVar != null && dVar.b != o2.b) {
                        hVar.i = o2;
                        break;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.i;
                if (h3 == hVar.a && dVar2 != null) {
                    f p = p(dm5Var, h4);
                    if (dVar2.c == 0 && (fVar = (f) hVar.c.get(p.a)) != null) {
                        p.a(fVar);
                    }
                    hVar.c.put(p.a, p);
                    break;
                }
                break;
            case 18:
                if (h3 == hVar.a) {
                    a l = l(dm5Var, h4);
                    hVar.d.put(l.a, l);
                    break;
                } else if (h3 == hVar.b) {
                    a l2 = l(dm5Var, h4);
                    hVar.f.put(l2.a, l2);
                    break;
                }
                break;
            case 19:
                if (h3 == hVar.a) {
                    c n = n(dm5Var);
                    hVar.e.put(n.a, n);
                    break;
                } else if (h3 == hVar.b) {
                    c n2 = n(dm5Var);
                    hVar.g.put(n2.a, n2);
                    break;
                }
                break;
            case 20:
                if (h3 == hVar.a) {
                    hVar.h = m(dm5Var);
                    break;
                }
                break;
        }
        dm5Var.r(d2 - dm5Var.d());
    }

    public List b(byte[] bArr, int i2) {
        int i3;
        c cVar;
        int i4;
        SparseArray sparseArray;
        Paint paint;
        dm5 dm5Var = new dm5(bArr, i2);
        while (dm5Var.b() >= 48 && dm5Var.h(8) == 15) {
            q(dm5Var, this.f);
        }
        h hVar = this.f;
        d dVar = hVar.i;
        if (dVar == null) {
            return Collections.emptyList();
        }
        b bVar = hVar.h;
        if (bVar == null) {
            bVar = this.d;
        }
        Bitmap bitmap = this.g;
        if (bitmap == null || bVar.a + 1 != bitmap.getWidth() || bVar.b + 1 != this.g.getHeight()) {
            Bitmap createBitmap = Bitmap.createBitmap(bVar.a + 1, bVar.b + 1, Bitmap.Config.ARGB_8888);
            this.g = createBitmap;
            this.c.setBitmap(createBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray2 = dVar.d;
        for (int i5 = 0; i5 < sparseArray2.size(); i5++) {
            this.c.save();
            e eVar = (e) sparseArray2.valueAt(i5);
            f fVar = (f) this.f.c.get(sparseArray2.keyAt(i5));
            int i6 = eVar.a + bVar.c;
            int i7 = eVar.b + bVar.e;
            this.c.clipRect(i6, i7, Math.min(fVar.c + i6, bVar.d), Math.min(fVar.d + i7, bVar.f));
            a aVar = (a) this.f.d.get(fVar.g);
            if (aVar == null && (aVar = (a) this.f.f.get(fVar.g)) == null) {
                aVar = this.e;
            }
            SparseArray sparseArray3 = fVar.k;
            int i8 = 0;
            while (i8 < sparseArray3.size()) {
                int keyAt = sparseArray3.keyAt(i8);
                g gVar = (g) sparseArray3.valueAt(i8);
                c cVar2 = (c) this.f.e.get(keyAt);
                if (cVar2 == null) {
                    cVar = (c) this.f.g.get(keyAt);
                } else {
                    cVar = cVar2;
                }
                if (cVar != null) {
                    if (cVar.b) {
                        paint = null;
                    } else {
                        paint = this.a;
                    }
                    i4 = i8;
                    sparseArray = sparseArray3;
                    k(cVar, aVar, fVar.f, gVar.c + i6, i7 + gVar.d, paint, this.c);
                } else {
                    i4 = i8;
                    sparseArray = sparseArray3;
                }
                i8 = i4 + 1;
                sparseArray3 = sparseArray;
            }
            if (fVar.b) {
                int i9 = fVar.f;
                if (i9 == 3) {
                    i3 = aVar.d[fVar.h];
                } else if (i9 == 2) {
                    i3 = aVar.c[fVar.i];
                } else {
                    i3 = aVar.b[fVar.j];
                }
                this.b.setColor(i3);
                this.c.drawRect(i6, i7, fVar.c + i6, fVar.d + i7, this.b);
            }
            Bitmap createBitmap2 = Bitmap.createBitmap(this.g, i6, i7, fVar.c, fVar.d);
            int i10 = bVar.a;
            float f2 = i6 / i10;
            int i11 = bVar.b;
            arrayList.add(new Cue(createBitmap2, f2, 0, i7 / i11, 0, fVar.c / i10, fVar.d / i11));
            this.c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.c.restore();
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void r() {
        this.f.a();
    }
}
