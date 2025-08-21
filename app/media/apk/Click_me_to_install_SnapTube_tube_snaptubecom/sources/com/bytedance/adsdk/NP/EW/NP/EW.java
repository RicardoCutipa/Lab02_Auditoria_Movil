package com.bytedance.adsdk.NP.EW.NP;

import android.view.animation.Interpolator;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public abstract class EW<K, A> {
    protected com.bytedance.adsdk.NP.oIF.NP<A> lc;
    private final lc<K> oA;
    final List<InterfaceC0083EW> EW = new ArrayList(1);
    private boolean Zd = false;
    protected float NP = 0.0f;
    private A bTk = null;
    private float oIF = -1.0f;
    private float dZO = -1.0f;

    /* renamed from: com.bytedance.adsdk.NP.EW.NP.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0083EW {
        void EW();
    }

    /* loaded from: classes.dex */
    public static final class NP<T> implements lc<T> {
        private NP() {
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public boolean EW() {
            return true;
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public com.bytedance.adsdk.NP.oIF.EW<T> NP() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public float Zd() {
            return 1.0f;
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public float lc() {
            return 0.0f;
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public boolean EW(float f) {
            return false;
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public boolean NP(float f) {
            throw new IllegalStateException("not implemented");
        }
    }

    /* loaded from: classes.dex */
    public static final class Zd<T> implements lc<T> {
        private final List<? extends com.bytedance.adsdk.NP.oIF.EW<T>> EW;
        private com.bytedance.adsdk.NP.oIF.EW<T> lc = null;
        private float Zd = -1.0f;
        private com.bytedance.adsdk.NP.oIF.EW<T> NP = lc(0.0f);

        public Zd(List<? extends com.bytedance.adsdk.NP.oIF.EW<T>> list) {
            this.EW = list;
        }

        private com.bytedance.adsdk.NP.oIF.EW<T> lc(float f) {
            List<? extends com.bytedance.adsdk.NP.oIF.EW<T>> list;
            com.bytedance.adsdk.NP.oIF.EW<T> ew = this.EW.get(list.size() - 1);
            if (f >= ew.lc()) {
                return ew;
            }
            for (int size = this.EW.size() - 2; size > 0; size--) {
                com.bytedance.adsdk.NP.oIF.EW<T> ew2 = this.EW.get(size);
                if (this.NP != ew2 && ew2.EW(f)) {
                    return ew2;
                }
            }
            return this.EW.get(0);
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public boolean EW() {
            return false;
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public com.bytedance.adsdk.NP.oIF.EW<T> NP() {
            return this.NP;
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public float Zd() {
            List<? extends com.bytedance.adsdk.NP.oIF.EW<T>> list = this.EW;
            return list.get(list.size() - 1).Zd();
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public boolean EW(float f) {
            if (this.NP.EW(f)) {
                return !this.NP.oA();
            }
            this.NP = lc(f);
            return true;
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public boolean NP(float f) {
            com.bytedance.adsdk.NP.oIF.EW<T> ew = this.lc;
            com.bytedance.adsdk.NP.oIF.EW<T> ew2 = this.NP;
            if (ew == ew2 && this.Zd == f) {
                return true;
            }
            this.lc = ew2;
            this.Zd = f;
            return false;
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public float lc() {
            return this.EW.get(0).lc();
        }
    }

    /* loaded from: classes.dex */
    public interface lc<T> {
        boolean EW();

        boolean EW(float f);

        com.bytedance.adsdk.NP.oIF.EW<T> NP();

        boolean NP(float f);

        @FloatRange(from = 0.0d, to = 1.0d)
        float Zd();

        @FloatRange(from = 0.0d, to = 1.0d)
        float lc();
    }

    /* loaded from: classes.dex */
    public static final class oA<T> implements lc<T> {
        private final com.bytedance.adsdk.NP.oIF.EW<T> EW;
        private float NP = -1.0f;

        public oA(List<? extends com.bytedance.adsdk.NP.oIF.EW<T>> list) {
            this.EW = list.get(0);
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public boolean EW() {
            return false;
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public com.bytedance.adsdk.NP.oIF.EW<T> NP() {
            return this.EW;
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public float Zd() {
            return this.EW.Zd();
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public float lc() {
            return this.EW.lc();
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public boolean EW(float f) {
            return !this.EW.oA();
        }

        @Override // com.bytedance.adsdk.NP.EW.NP.EW.lc
        public boolean NP(float f) {
            if (this.NP == f) {
                return true;
            }
            this.NP = f;
            return false;
        }
    }

    public EW(List<? extends com.bytedance.adsdk.NP.oIF.EW<K>> list) {
        this.oA = EW(list);
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    private float seu() {
        if (this.oIF == -1.0f) {
            this.oIF = this.oA.lc();
        }
        return this.oIF;
    }

    public abstract A EW(com.bytedance.adsdk.NP.oIF.EW<K> ew, float f);

    public void EW() {
        this.Zd = true;
    }

    public void NP() {
        for (int i = 0; i < this.EW.size(); i++) {
            this.EW.get(i).EW();
        }
    }

    public float Zd() {
        if (this.Zd) {
            return 0.0f;
        }
        com.bytedance.adsdk.NP.oIF.EW<K> lc2 = lc();
        if (lc2.oA()) {
            return 0.0f;
        }
        return (this.NP - lc2.lc()) / (lc2.Zd() - lc2.lc());
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float bTk() {
        if (this.dZO == -1.0f) {
            this.dZO = this.oA.Zd();
        }
        return this.dZO;
    }

    public float dZO() {
        return this.NP;
    }

    public com.bytedance.adsdk.NP.oIF.EW<K> lc() {
        com.bytedance.adsdk.NP.oA.EW("BaseKeyframeAnimation#getCurrentKeyframe");
        com.bytedance.adsdk.NP.oIF.EW<K> NP2 = this.oA.NP();
        com.bytedance.adsdk.NP.oA.NP("BaseKeyframeAnimation#getCurrentKeyframe");
        return NP2;
    }

    public float oA() {
        com.bytedance.adsdk.NP.oIF.EW<K> lc2 = lc();
        if (lc2 != null && !lc2.oA()) {
            return lc2.lc.getInterpolation(Zd());
        }
        return 0.0f;
    }

    public A oIF() {
        A EW;
        float Zd2 = Zd();
        if (this.lc == null && this.oA.NP(Zd2)) {
            return this.bTk;
        }
        com.bytedance.adsdk.NP.oIF.EW<K> lc2 = lc();
        Interpolator interpolator = lc2.Zd;
        if (interpolator != null && lc2.oA != null) {
            EW = EW(lc2, Zd2, interpolator.getInterpolation(Zd2), lc2.oA.getInterpolation(Zd2));
        } else {
            EW = EW(lc2, oA());
        }
        this.bTk = EW;
        return EW;
    }

    public void EW(InterfaceC0083EW interfaceC0083EW) {
        this.EW.add(interfaceC0083EW);
    }

    public void EW(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (this.oA.EW()) {
            return;
        }
        if (f < seu()) {
            f = seu();
        } else if (f > bTk()) {
            f = bTk();
        }
        if (f == this.NP) {
            return;
        }
        this.NP = f;
        if (this.oA.EW(f)) {
            NP();
        }
    }

    public A EW(com.bytedance.adsdk.NP.oIF.EW<K> ew, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    private static <T> lc<T> EW(List<? extends com.bytedance.adsdk.NP.oIF.EW<T>> list) {
        if (list.isEmpty()) {
            return new NP();
        }
        if (list.size() == 1) {
            return new oA(list);
        }
        return new Zd(list);
    }
}
