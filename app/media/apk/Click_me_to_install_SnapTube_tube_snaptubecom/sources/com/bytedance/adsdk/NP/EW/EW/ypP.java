package com.bytedance.adsdk.NP.EW.EW;

import android.annotation.TargetApi;
import android.graphics.Path;
import com.bytedance.adsdk.NP.lc.NP.seu;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
@TargetApi(19)
/* loaded from: classes.dex */
public class ypP implements AJB, dms {
    private final String Zd;
    private final com.bytedance.adsdk.NP.lc.NP.seu bTk;
    private final Path EW = new Path();
    private final Path NP = new Path();
    private final Path lc = new Path();
    private final List<dms> oA = new ArrayList();

    /* renamed from: com.bytedance.adsdk.NP.EW.EW.ypP$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] EW;

        static {
            int[] iArr = new int[seu.EW.values().length];
            EW = iArr;
            try {
                iArr[seu.EW.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EW[seu.EW.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                EW[seu.EW.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                EW[seu.EW.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                EW[seu.EW.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public ypP(com.bytedance.adsdk.NP.lc.NP.seu seuVar) {
        this.Zd = seuVar.EW();
        this.bTk = seuVar;
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.AJB
    public void EW(ListIterator<lc> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            lc previous = listIterator.previous();
            if (previous instanceof dms) {
                this.oA.add((dms) previous);
                listIterator.remove();
            }
        }
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.dms
    public Path Zd() {
        this.lc.reset();
        if (this.bTk.lc()) {
            return this.lc;
        }
        int i = AnonymousClass1.EW[this.bTk.NP().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            EW(Path.Op.XOR);
                        }
                    } else {
                        EW(Path.Op.INTERSECT);
                    }
                } else {
                    EW(Path.Op.REVERSE_DIFFERENCE);
                }
            } else {
                EW(Path.Op.UNION);
            }
        } else {
            EW();
        }
        return this.lc;
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.lc
    public void EW(List<lc> list, List<lc> list2) {
        for (int i = 0; i < this.oA.size(); i++) {
            this.oA.get(i).EW(list, list2);
        }
    }

    private void EW() {
        for (int i = 0; i < this.oA.size(); i++) {
            this.lc.addPath(this.oA.get(i).Zd());
        }
    }

    @TargetApi(19)
    private void EW(Path.Op op) {
        this.NP.reset();
        this.EW.reset();
        for (int size = this.oA.size() - 1; size > 0; size--) {
            dms dmsVar = this.oA.get(size);
            if (dmsVar instanceof Zd) {
                Zd zd = (Zd) dmsVar;
                List<dms> NP = zd.NP();
                for (int size2 = NP.size() - 1; size2 >= 0; size2--) {
                    Path Zd = NP.get(size2).Zd();
                    Zd.transform(zd.lc());
                    this.NP.addPath(Zd);
                }
            } else {
                this.NP.addPath(dmsVar.Zd());
            }
        }
        dms dmsVar2 = this.oA.get(0);
        if (dmsVar2 instanceof Zd) {
            Zd zd2 = (Zd) dmsVar2;
            List<dms> NP2 = zd2.NP();
            for (int i = 0; i < NP2.size(); i++) {
                Path Zd2 = NP2.get(i).Zd();
                Zd2.transform(zd2.lc());
                this.EW.addPath(Zd2);
            }
        } else {
            this.EW.set(dmsVar2.Zd());
        }
        this.lc.op(this.EW, this.NP, op);
    }
}
