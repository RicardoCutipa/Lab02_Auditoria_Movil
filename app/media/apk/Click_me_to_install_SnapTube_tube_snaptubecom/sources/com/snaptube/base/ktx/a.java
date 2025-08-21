package com.snaptube.base.ktx;

import o.cr3;
import o.i9;
import o.nf1;
/* loaded from: classes3.dex */
public abstract class a {
    public final AdFrequencyControlType a;

    /* renamed from: com.snaptube.base.ktx.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static final class C0377a extends a {
        public final int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0377a(AdFrequencyControlType adFrequencyControlType, int i) {
            super(adFrequencyControlType, null);
            cr3.f(adFrequencyControlType, "type");
            this.b = i;
        }

        public final int b() {
            return this.b;
        }
    }

    /* loaded from: classes3.dex */
    public static final class b extends a {
        public final i9 b;
        public final int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AdFrequencyControlType adFrequencyControlType, i9 i9Var, int i) {
            super(adFrequencyControlType, null);
            cr3.f(adFrequencyControlType, "type");
            cr3.f(i9Var, "key");
            this.b = i9Var;
            this.c = i;
        }

        public final int b() {
            return this.c;
        }
    }

    /* loaded from: classes3.dex */
    public static final class c extends a {
        public final int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AdFrequencyControlType adFrequencyControlType, int i) {
            super(adFrequencyControlType, null);
            cr3.f(adFrequencyControlType, "type");
            this.b = i;
        }

        public final int b() {
            return this.b;
        }
    }

    public /* synthetic */ a(AdFrequencyControlType adFrequencyControlType, nf1 nf1Var) {
        this(adFrequencyControlType);
    }

    public final AdFrequencyControlType a() {
        return this.a;
    }

    public a(AdFrequencyControlType adFrequencyControlType) {
        this.a = adFrequencyControlType;
    }
}
