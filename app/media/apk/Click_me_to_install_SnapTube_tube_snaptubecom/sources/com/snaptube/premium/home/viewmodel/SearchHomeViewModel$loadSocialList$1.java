package com.snaptube.premium.home.viewmodel;

import com.snaptube.premium.home.social.SocialConfigHelper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.dr3;
import o.gh7;
import o.hz4;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.home.viewmodel.SearchHomeViewModel$loadSocialList$1", f = "SearchHomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSearchHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchHomeViewModel.kt\ncom/snaptube/premium/home/viewmodel/SearchHomeViewModel$loadSocialList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,230:1\n1855#2,2:231\n*S KotlinDebug\n*F\n+ 1 SearchHomeViewModel.kt\ncom/snaptube/premium/home/viewmodel/SearchHomeViewModel$loadSocialList$1\n*L\n104#1:231,2\n*E\n"})
/* loaded from: classes4.dex */
public final class SearchHomeViewModel$loadSocialList$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ SearchHomeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHomeViewModel$loadSocialList$1(SearchHomeViewModel searchHomeViewModel, Continuation<? super SearchHomeViewModel$loadSocialList$1> continuation) {
        super(2, continuation);
        this.this$0 = searchHomeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SearchHomeViewModel$loadSocialList$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ArrayList<String> socialList;
        hz4 hz4Var;
        gh7 f0;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            SocialConfigHelper.SocialConfig b = SocialConfigHelper.a.b();
            if (b != null) {
                SearchHomeViewModel searchHomeViewModel = this.this$0;
                if (b.getEnable() && (socialList = b.getSocialList()) != null && !socialList.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (String str : b.getSocialList()) {
                        f0 = searchHomeViewModel.f0(str);
                        arrayList.add(f0);
                    }
                    if (!arrayList.isEmpty()) {
                        hz4Var = searchHomeViewModel.n;
                        hz4Var.setValue(arrayList);
                    }
                } else {
                    return dd8.a;
                }
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((SearchHomeViewModel$loadSocialList$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
