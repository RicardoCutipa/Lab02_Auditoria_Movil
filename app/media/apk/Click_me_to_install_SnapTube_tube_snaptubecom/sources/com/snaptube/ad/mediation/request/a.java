package com.snaptube.ad.mediation.request;

import com.snaptube.ad.guardian.GuardianManager;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.nf1;
/* loaded from: classes3.dex */
public final class a {
    public static final b b = new b(null);
    public final Object a;

    /* renamed from: com.snaptube.ad.mediation.request.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static final class C0365a {
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public b() {
        }

        public final a a() {
            return new a(new C0365a(), null);
        }

        public final a b(PubnativeAdModel pubnativeAdModel) {
            cr3.f(pubnativeAdModel, GuardianManager.MODEL);
            return new a(pubnativeAdModel, null);
        }

        public final a c() {
            return new a(new c(), null);
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class c {
    }

    public /* synthetic */ a(Object obj, nf1 nf1Var) {
        this(obj);
    }

    public final Object a() {
        return this.a;
    }

    public a(Object obj) {
        this.a = obj;
    }
}
