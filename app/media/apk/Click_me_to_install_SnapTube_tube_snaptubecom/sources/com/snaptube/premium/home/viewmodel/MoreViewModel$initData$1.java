package com.snaptube.premium.home.viewmodel;

import com.snaptube.premium.R;
import com.snaptube.premium.home.viewmodel.MoreViewModel;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.cz4;
import o.dd8;
import o.dr3;
import o.fx0;
import o.jv2;
import o.vu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.home.viewmodel.MoreViewModel$initData$1", f = "MoreViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nMoreViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreViewModel.kt\ncom/snaptube/premium/home/viewmodel/MoreViewModel$initData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n1054#2:183\n*S KotlinDebug\n*F\n+ 1 MoreViewModel.kt\ncom/snaptube/premium/home/viewmodel/MoreViewModel$initData$1\n*L\n139#1:183\n*E\n"})
/* loaded from: classes4.dex */
public final class MoreViewModel$initData$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ MoreViewModel this$0;

    /* loaded from: classes4.dex */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return fx0.a(Boolean.valueOf(((MoreViewModel.c) obj2).f()), Boolean.valueOf(((MoreViewModel.c) obj).f()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreViewModel$initData$1(MoreViewModel moreViewModel, Continuation<? super MoreViewModel$initData$1> continuation) {
        super(2, continuation);
        this.this$0 = moreViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MoreViewModel$initData$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String S;
        MoreViewModel.a C;
        String S2;
        MoreViewModel.a C2;
        String S3;
        MoreViewModel.a C3;
        String S4;
        MoreViewModel.a C4;
        String S5;
        MoreViewModel.a C5;
        String S6;
        MoreViewModel.a C6;
        String S7;
        MoreViewModel.a C7;
        String S8;
        MoreViewModel.a C8;
        String S9;
        MoreViewModel.a C9;
        String S10;
        MoreViewModel.a C10;
        String S11;
        MoreViewModel.a C11;
        String S12;
        MoreViewModel.a C12;
        String S13;
        MoreViewModel.a C13;
        String S14;
        MoreViewModel.a C14;
        cz4 cz4Var;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            S = this.this$0.S(R.string.youtube);
            C = this.this$0.C();
            MoreViewModel.c cVar = new MoreViewModel.c(4, S, R.drawable.icon_bg_youtube, C, "youtube", false, 32, null);
            S2 = this.this$0.S(R.string.whatsapp_status);
            C2 = this.this$0.C();
            MoreViewModel.c cVar2 = new MoreViewModel.c(3, S2, R.drawable.icon_bg_whatsapp, C2, "whatsapp", false, 32, null);
            S3 = this.this$0.S(R.string.tiktok);
            C3 = this.this$0.C();
            MoreViewModel.c cVar3 = new MoreViewModel.c(0, S3, R.drawable.icon_bg_tiktok, C3, "tiktok", false, 32, null);
            S4 = this.this$0.S(R.string.instagram);
            C4 = this.this$0.C();
            MoreViewModel.c cVar4 = new MoreViewModel.c(1, S4, R.drawable.icon_bg_instagram, C4, "instagram", false, 32, null);
            S5 = this.this$0.S(R.string.facebook);
            C5 = this.this$0.C();
            MoreViewModel.c cVar5 = new MoreViewModel.c(2, S5, R.drawable.icon_bg_facebook, C5, "facebook", false, 32, null);
            S6 = this.this$0.S(R.string.pinterest);
            C6 = this.this$0.C();
            MoreViewModel.c cVar6 = new MoreViewModel.c(5, S6, R.drawable.icon_bg_pinterest, C6, "pinterest", false, 32, null);
            S7 = this.this$0.S(R.string.twitter);
            C7 = this.this$0.C();
            MoreViewModel.c cVar7 = new MoreViewModel.c(5, S7, R.drawable.icon_bg_x, C7, "twitter", false, 32, null);
            S8 = this.this$0.S(R.string.kwai);
            C8 = this.this$0.C();
            MoreViewModel.c cVar8 = new MoreViewModel.c(5, S8, R.drawable.icon_bg_kwai, C8, "kwai", false, 32, null);
            S9 = this.this$0.S(R.string.threads);
            C9 = this.this$0.C();
            MoreViewModel.c cVar9 = new MoreViewModel.c(5, S9, R.drawable.icon_bg_threads, C9, "threads", false, 32, null);
            S10 = this.this$0.S(R.string.snapchat);
            C10 = this.this$0.C();
            MoreViewModel.c cVar10 = new MoreViewModel.c(5, S10, R.drawable.icon_bg_snapchat, C10, "snapchat", false, 32, null);
            S11 = this.this$0.S(R.string.dailymotion);
            C11 = this.this$0.C();
            MoreViewModel.c cVar11 = new MoreViewModel.c(5, S11, R.drawable.icon_bg_dailymotion, C11, "dailymotion", false, 32, null);
            S12 = this.this$0.S(R.string.soundcloud);
            C12 = this.this$0.C();
            MoreViewModel.c cVar12 = new MoreViewModel.c(5, S12, R.drawable.icon_bg_soundcloud, C12, "soundcloud", false, 32, null);
            S13 = this.this$0.S(R.string.blue_sky);
            C13 = this.this$0.C();
            MoreViewModel.c cVar13 = new MoreViewModel.c(5, S13, R.drawable.icon_bg_bluesky, C13, "bluesky", false, 32, null);
            S14 = this.this$0.S(R.string.ok_ru);
            C14 = this.this$0.C();
            List z0 = CollectionsKt___CollectionsKt.z0(vu0.o(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12, cVar13, new MoreViewModel.c(5, S14, R.drawable.icon_bg_okru, C14, "okru", false, 32, null)), new a());
            cz4Var = this.this$0.b;
            cz4Var.m(z0);
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((MoreViewModel$initData$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
