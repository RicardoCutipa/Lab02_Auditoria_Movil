package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o.em5;
import o.mj0;
/* loaded from: classes2.dex */
public final class DefaultTsPayloadReaderFactory implements TsPayloadReader.c {
    public final int a;
    public final List b;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Flags {
    }

    public DefaultTsPayloadReaderFactory() {
        this(0);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader.c
    public TsPayloadReader a(int i, TsPayloadReader.b bVar) {
        if (i != 2) {
            if (i != 3 && i != 4) {
                if (i != 15) {
                    if (i != 17) {
                        if (i != 21) {
                            if (i != 27) {
                                if (i != 36) {
                                    if (i != 89) {
                                        if (i != 138) {
                                            if (i != 172) {
                                                if (i != 129) {
                                                    if (i != 130) {
                                                        if (i != 134) {
                                                            if (i != 135) {
                                                                return null;
                                                            }
                                                        } else if (e(16)) {
                                                            return null;
                                                        } else {
                                                            return new r(new t());
                                                        }
                                                    } else if (!e(64)) {
                                                        return null;
                                                    }
                                                }
                                                return new o(new b(bVar.b));
                                            }
                                            return new o(new d(bVar.b));
                                        }
                                        return new o(new f(bVar.b));
                                    }
                                    return new o(new g(bVar.c));
                                }
                                return new o(new k(b(bVar)));
                            } else if (e(4)) {
                                return null;
                            } else {
                                return new o(new j(b(bVar), e(1), e(8)));
                            }
                        }
                        return new o(new l());
                    } else if (e(2)) {
                        return null;
                    } else {
                        return new o(new m(bVar.b));
                    }
                } else if (e(2)) {
                    return null;
                } else {
                    return new o(new e(false, bVar.b));
                }
            }
            return new o(new n(bVar.b));
        }
        return new o(new i(c(bVar)));
    }

    public final s b(TsPayloadReader.b bVar) {
        return new s(d(bVar));
    }

    public final u c(TsPayloadReader.b bVar) {
        return new u(d(bVar));
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader.c
    public SparseArray createInitialPayloadReaders() {
        return new SparseArray();
    }

    public final List d(TsPayloadReader.b bVar) {
        boolean z;
        String str;
        int i;
        List list;
        if (e(32)) {
            return this.b;
        }
        em5 em5Var = new em5(bVar.d);
        List list2 = this.b;
        while (em5Var.a() > 0) {
            int z2 = em5Var.z();
            int c = em5Var.c() + em5Var.z();
            if (z2 == 134) {
                list2 = new ArrayList();
                int z3 = em5Var.z() & 31;
                for (int i2 = 0; i2 < z3; i2++) {
                    String w = em5Var.w(3);
                    int z4 = em5Var.z();
                    boolean z5 = true;
                    if ((z4 & 128) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = z4 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i = 1;
                    }
                    byte z6 = (byte) em5Var.z();
                    em5Var.N(1);
                    if (z) {
                        if ((z6 & 64) == 0) {
                            z5 = false;
                        }
                        list = mj0.a(z5);
                    } else {
                        list = null;
                    }
                    list2.add(Format.K(null, str, null, -1, 0, w, i, null, Long.MAX_VALUE, list));
                }
            }
            em5Var.M(c);
        }
        return list2;
    }

    public final boolean e(int i) {
        if ((i & this.a) != 0) {
            return true;
        }
        return false;
    }

    public DefaultTsPayloadReaderFactory(int i) {
        this(i, Collections.singletonList(Format.I(null, MimeTypes.APPLICATION_CEA608, 0, null)));
    }

    public DefaultTsPayloadReaderFactory(int i, List list) {
        this.a = i;
        this.b = list;
    }
}
