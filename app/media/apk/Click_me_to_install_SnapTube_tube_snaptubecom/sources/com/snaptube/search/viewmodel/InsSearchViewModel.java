package com.snaptube.search.viewmodel;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.app.a;
import com.snaptube.search.api.ins.model.HashTag;
import com.snaptube.search.api.ins.model.HashTagWrap;
import com.snaptube.search.api.ins.model.InsSearchResult;
import com.snaptube.search.api.ins.model.InsUser;
import com.snaptube.search.api.ins.model.InsUserWrap;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.bi;
import o.cn3;
import o.cr3;
import o.dd8;
import o.dr3;
import o.fb1;
import o.io2;
import o.jo2;
import o.mo2;
import o.yp3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class InsSearchViewModel extends bi {
    @Inject
    public cn3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsSearchViewModel(@NotNull Application application) {
        super(application);
        cr3.f(application, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        ((a) fb1.a(application)).g0(this);
    }

    public final Card C(InsUser insUser) {
        String fullName;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(insUser.getUsername()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20026).stringValue(insUser.getProfilePicUrl()).build());
        CardAnnotation.Builder annotationId = new CardAnnotation.Builder().annotationId(20036);
        String socialContext = insUser.getSocialContext();
        if (socialContext != null && socialContext.length() != 0) {
            fullName = insUser.getFullName() + " | " + insUser.getSocialContext();
        } else {
            fullName = insUser.getFullName();
        }
        arrayList.add(annotationId.stringValue(fullName).build());
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("https://www.instagram.com").buildUpon().path("/" + insUser.getUsername()).build());
        intent.putExtra(IntentUtil.POS, "search_instagram");
        Card build = new Card.Builder().cardId(2045).annotation(arrayList).action(yp3.a(intent)).build();
        cr3.e(build, "Builder()\n        .cardI…toUri())\n        .build()");
        return build;
    }

    public final cn3 N() {
        cn3 cn3Var = this.b;
        if (cn3Var != null) {
            return cn3Var;
        }
        cr3.w("dataSource");
        return null;
    }

    public final io2 S(String str) {
        cr3.f(str, "query");
        final io2 E = mo2.E(new InsSearchViewModel$search$1(this, str, null));
        return new io2() { // from class: com.snaptube.search.viewmodel.InsSearchViewModel$search$$inlined$map$1

            /* renamed from: com.snaptube.search.viewmodel.InsSearchViewModel$search$$inlined$map$1$2  reason: invalid class name */
            /* loaded from: classes4.dex */
            public static final class AnonymousClass2 implements jo2 {
                public final /* synthetic */ jo2 a;
                public final /* synthetic */ InsSearchViewModel b;

                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "com.snaptube.search.viewmodel.InsSearchViewModel$search$$inlined$map$1$2", f = "InsSearchViewModel.kt", i = {}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                /* renamed from: com.snaptube.search.viewmodel.InsSearchViewModel$search$$inlined$map$1$2$1  reason: invalid class name */
                /* loaded from: classes4.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(jo2 jo2Var, InsSearchViewModel insSearchViewModel) {
                    this.a = jo2Var;
                    this.b = insSearchViewModel;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
                @Override // o.jo2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.snaptube.search.viewmodel.InsSearchViewModel$search$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.snaptube.search.viewmodel.InsSearchViewModel$search$$inlined$map$1$2$1 r0 = (com.snaptube.search.viewmodel.InsSearchViewModel$search$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.snaptube.search.viewmodel.InsSearchViewModel$search$$inlined$map$1$2$1 r0 = new com.snaptube.search.viewmodel.InsSearchViewModel$search$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = o.dr3.f()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.c.b(r6)
                        goto L47
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.c.b(r6)
                        o.jo2 r6 = r4.a
                        com.snaptube.search.api.ins.model.InsSearchResult r5 = (com.snaptube.search.api.ins.model.InsSearchResult) r5
                        com.snaptube.search.viewmodel.InsSearchViewModel r2 = r4.b
                        com.wandoujia.em.common.protomodel.ListPageResponse r5 = com.snaptube.search.viewmodel.InsSearchViewModel.s(r2, r5)
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L47
                        return r1
                    L47:
                        o.dd8 r5 = o.dd8.a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.search.viewmodel.InsSearchViewModel$search$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // o.io2
            public Object collect(jo2 jo2Var, Continuation continuation) {
                Object collect = io2.this.collect(new AnonymousClass2(jo2Var, this), continuation);
                if (collect == dr3.f()) {
                    return collect;
                }
                return dd8.a;
            }
        };
    }

    public final Card t(HashTag hashTag) {
        ArrayList arrayList = new ArrayList();
        CardAnnotation.Builder annotationId = new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE));
        String name = hashTag.getName();
        arrayList.add(annotationId.stringValue("#" + name).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20036).stringValue(hashTag.getSubtitle()).build());
        Intent intent = new Intent("android.intent.action.VIEW");
        Uri.Builder buildUpon = Uri.parse("https://www.instagram.com").buildUpon();
        String name2 = hashTag.getName();
        intent.setData(buildUpon.path("/explore/tags/" + name2).build());
        intent.putExtra(IntentUtil.POS, "search_instagram");
        Card build = new Card.Builder().cardId(2046).annotation(arrayList).action(yp3.a(intent)).build();
        cr3.e(build, "Builder()\n        .cardI…toUri())\n        .build()");
        return build;
    }

    public final ListPageResponse y(InsSearchResult insSearchResult) {
        ArrayList arrayList = new ArrayList();
        for (InsUserWrap insUserWrap : insSearchResult.getUsers()) {
            arrayList.add(C(insUserWrap.getUser()));
        }
        for (HashTagWrap hashTagWrap : insSearchResult.getHashtags()) {
            arrayList.add(t(hashTagWrap.getHashtag()));
        }
        ListPageResponse build = new ListPageResponse.Builder().card(arrayList).clear(Boolean.TRUE).build();
        cr3.e(build, "Builder()\n        .card(…ar(true)\n        .build()");
        return build;
    }
}
