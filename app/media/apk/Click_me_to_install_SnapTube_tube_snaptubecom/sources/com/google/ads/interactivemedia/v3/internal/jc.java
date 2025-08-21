package com.google.ads.interactivemedia.v3.internal;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public class jc {
    private final int a;
    private final List<bs> b;

    public jc() {
        this(0);
    }

    private je b(jb jbVar) {
        return new je(c(jbVar));
    }

    private List<bs> c(jb jbVar) {
        boolean z;
        String str;
        int i;
        List<byte[]> list;
        if (a(32)) {
            return this.b;
        }
        ut utVar = new ut(jbVar.d);
        List<bs> list2 = this.b;
        while (utVar.b() > 0) {
            int e = utVar.e();
            int d = utVar.d() + utVar.e();
            if (e == 134) {
                list2 = new ArrayList<>();
                int e2 = utVar.e() & 31;
                for (int i2 = 0; i2 < e2; i2++) {
                    String e3 = utVar.e(3);
                    int e4 = utVar.e();
                    boolean z2 = true;
                    if ((e4 & 128) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = e4 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i = 1;
                    }
                    byte e5 = (byte) utVar.e();
                    utVar.d(1);
                    if (z) {
                        if ((e5 & 64) == 0) {
                            z2 = false;
                        }
                        list = qi.a(z2);
                    } else {
                        list = null;
                    }
                    list2.add(bs.a((String) null, str, (String) null, -1, 0, e3, i, (fa) null, Long.MAX_VALUE, list));
                }
            }
            utVar.c(d);
        }
        return list2;
    }

    public SparseArray<iz> a() {
        return new SparseArray<>();
    }

    public jc(int i) {
        this(i, Collections.singletonList(bs.a(null, MimeTypes.APPLICATION_CEA608, 0, null)));
    }

    public iz a(int i, jb jbVar) {
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new io(new im(jbVar.b));
            }
            if (i == 15) {
                if (a(2)) {
                    return null;
                }
                return new io(new hz(false, jbVar.b));
            } else if (i == 17) {
                if (a(2)) {
                    return null;
                }
                return new io(new il(jbVar.b));
            } else if (i != 21) {
                if (i == 27) {
                    if (a(4)) {
                        return null;
                    }
                    return new io(new Cif(a(jbVar), a(1), a(8)));
                } else if (i != 36) {
                    if (i != 89) {
                        if (i != 138) {
                            if (i != 129) {
                                if (i != 130) {
                                    if (i == 134) {
                                        if (a(16)) {
                                            return null;
                                        }
                                        return new iq(new is());
                                    } else if (i != 135) {
                                        return null;
                                    }
                                } else if (a(64)) {
                                    return null;
                                }
                            }
                            return new io(new hx(jbVar.b));
                        }
                        return new io(new ia(jbVar.b));
                    }
                    return new io(new ib(jbVar.c));
                } else {
                    return new io(new ii(a(jbVar)));
                }
            } else {
                return new io(new ik());
            }
        }
        return new io(new id(b(jbVar)));
    }

    public jc(int i, List<bs> list) {
        this.a = i;
        this.b = list;
    }

    private ir a(jb jbVar) {
        return new ir(c(jbVar));
    }

    private boolean a(int i) {
        return (i & this.a) != 0;
    }
}
