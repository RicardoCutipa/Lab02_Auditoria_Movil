package com.snaptube.premium.playback.window;

import android.content.Intent;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.mixed_list.util.IntentDecoder;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.playback.window.SimilarVideosProviderV2;
import com.snaptube.premium.playback.window.b;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.dd8;
import o.im6;
import o.nf1;
import o.p34;
import o.qr7;
import o.vu2;
import o.w3;
import o.yh;
/* loaded from: classes4.dex */
public final class SimilarVideosProviderV2 implements b {
    public static final a k = new a(null);
    public final VideoDetailInfo a;
    public final String b;
    public p34 c;
    public final String d;
    public int e;
    public final ArrayList f;
    public final ArrayList g;
    public String h;
    public boolean i;
    public qr7 j;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final SimilarVideosProviderV2 a(Intent intent) {
            cr3.f(intent, "intent");
            VideoDetailInfo a = IntentDecoder.a(intent);
            cr3.e(a, "decodeVideo(intent)");
            String uri = im6.a.a(a, intent.getData()).toString();
            cr3.e(uri, "Router.buildFeedVideoSim…, intent.data).toString()");
            return new SimilarVideosProviderV2(a, uri);
        }

        public final SimilarVideosProviderV2 b(VideoDetailInfo videoDetailInfo) {
            cr3.f(videoDetailInfo, "video");
            String uri = im6.a.a(videoDetailInfo, null).toString();
            cr3.e(uri, "Router.buildFeedVideoSim…r(video, null).toString()");
            return new SimilarVideosProviderV2(videoDetailInfo, uri);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public SimilarVideosProviderV2(VideoDetailInfo videoDetailInfo, String str) {
        cr3.f(videoDetailInfo, "mVideo");
        cr3.f(str, "mUrl");
        this.a = videoDetailInfo;
        this.b = str;
        this.d = SimilarVideosProviderV2.class.getSimpleName();
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = new ArrayList();
        this.i = true;
        arrayList.add(videoDetailInfo);
        p34 o2 = PhoenixApplication.B().b().o();
        cr3.e(o2, "getInstance().userComponent.listDataSource()");
        this.c = o2;
    }

    public static final SimilarVideosProviderV2 l(Intent intent) {
        return k.a(intent);
    }

    public static final SimilarVideosProviderV2 m(VideoDetailInfo videoDetailInfo) {
        return k.b(videoDetailInfo);
    }

    public static final void n(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void o(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void p(Throwable th) {
    }

    @Override // com.snaptube.premium.playback.window.b
    public VideoDetailInfo a() {
        return (VideoDetailInfo) CollectionsKt___CollectionsKt.b0(this.f, this.e + 1);
    }

    @Override // com.snaptube.premium.playback.window.b
    public void b() {
        qr7 qr7Var;
        rx.c W;
        qr7 qr7Var2 = this.j;
        if (qr7Var2 != null && !qr7Var2.isUnsubscribed()) {
            return;
        }
        rx.c d = this.c.d(this.b, this.h, 5, false, CacheControl.NORMAL);
        if (d != null && (W = d.W(yh.c())) != null) {
            final SimilarVideosProviderV2$fetch$1 similarVideosProviderV2$fetch$1 = new SimilarVideosProviderV2$fetch$1(this);
            rx.c w = W.w(new w3() { // from class: o.qa7
                @Override // o.w3
                public final void call(Object obj) {
                    SimilarVideosProviderV2.n(vu2.this, obj);
                }
            });
            if (w != null) {
                final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.playback.window.SimilarVideosProviderV2$fetch$2
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((ListPageResponse) obj);
                        return dd8.a;
                    }

                    public final void invoke(ListPageResponse listPageResponse) {
                        ArrayList<b.a> arrayList;
                        arrayList = SimilarVideosProviderV2.this.g;
                        for (b.a aVar : arrayList) {
                            aVar.a();
                        }
                    }
                };
                qr7Var = w.s0(new w3() { // from class: o.ra7
                    @Override // o.w3
                    public final void call(Object obj) {
                        SimilarVideosProviderV2.o(vu2.this, obj);
                    }
                }, new w3() { // from class: o.sa7
                    @Override // o.w3
                    public final void call(Object obj) {
                        SimilarVideosProviderV2.p((Throwable) obj);
                    }
                });
                this.j = qr7Var;
            }
        }
        qr7Var = null;
        this.j = qr7Var;
    }

    @Override // com.snaptube.premium.playback.window.b
    public VideoDetailInfo c() {
        return (VideoDetailInfo) CollectionsKt___CollectionsKt.b0(this.f, this.e - 1);
    }

    @Override // com.snaptube.premium.playback.window.b
    public void d(b.a aVar) {
        cr3.f(aVar, "observer");
        this.g.add(aVar);
    }

    @Override // com.snaptube.premium.playback.window.b
    public boolean e() {
        boolean z;
        if (this.e >= this.f.size() - 1) {
            z = false;
        } else {
            this.e++;
            z = true;
        }
        if (this.e >= this.f.size() - 1) {
            b();
        }
        return z;
    }

    @Override // com.snaptube.premium.playback.window.b
    public boolean f() {
        int i = this.e;
        if (i == 0) {
            return false;
        }
        this.e = i - 1;
        return true;
    }

    @Override // com.snaptube.premium.playback.window.b
    public boolean hasNext() {
        if (a() != null) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.premium.playback.window.b
    public boolean hasPrevious() {
        if (c() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        if (r6 != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(com.wandoujia.em.common.protomodel.ListPageResponse r6) {
        /*
            r5 = this;
            java.lang.String r0 = r6.nextOffset
            r5.h = r0
            if (r0 == 0) goto Ld
            boolean r0 = o.wq7.A(r0)
            r0 = r0 ^ 1
            goto Le
        Ld:
            r0 = 0
        Le:
            r5.i = r0
            java.util.ArrayList r0 = r5.f
            java.util.List<com.wandoujia.em.common.protomodel.Card> r6 = r6.card
            if (r6 == 0) goto L45
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = o.wu0.t(r6, r2)
            r1.<init>(r2)
            java.util.Iterator r6 = r6.iterator()
        L25:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r6.next()
            com.wandoujia.em.common.protomodel.Card r2 = (com.wandoujia.em.common.protomodel.Card) r2
            java.lang.String r3 = "it"
            o.cr3.e(r2, r3)
            com.snaptube.exoplayer.impl.VideoDetailInfo r2 = o.li0.g(r2)
            r1.add(r2)
            goto L25
        L3e:
            java.util.List r6 = kotlin.collections.CollectionsKt___CollectionsKt.U(r1)
            if (r6 == 0) goto L45
            goto L49
        L45:
            java.util.List r6 = o.vu0.j()
        L49:
            r0.addAll(r6)
            java.lang.String r6 = r5.d
            boolean r0 = r5.i
            java.lang.String r1 = r5.h
            java.util.ArrayList r2 = r5.f
            int r2 = r2.size()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Fetched page, hasNextPage: "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = ", nextOffset: "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", card size: "
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = r3.toString()
            com.snaptube.util.ProductionEnv.debugLog(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.playback.window.SimilarVideosProviderV2.q(com.wandoujia.em.common.protomodel.ListPageResponse):void");
    }
}
