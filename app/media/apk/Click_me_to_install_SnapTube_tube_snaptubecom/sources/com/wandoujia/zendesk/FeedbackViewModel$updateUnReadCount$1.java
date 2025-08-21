package com.wandoujia.zendesk;

import com.snaptube.util.ProductionEnv;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.ex3;
import o.jv2;
import o.li0;
import o.nc0;
import o.ve6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.wandoujia.zendesk.FeedbackViewModel$updateUnReadCount$1", f = "FeedbackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nFeedbackViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeedbackViewModel.kt\ncom/wandoujia/zendesk/FeedbackViewModel$updateUnReadCount$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Card.kt\ncom/snaptube/mixed_list/ktx/CardKt\n*L\n1#1,278:1\n766#2:279\n857#2:280\n858#2:294\n68#3,13:281\n*S KotlinDebug\n*F\n+ 1 FeedbackViewModel.kt\ncom/wandoujia/zendesk/FeedbackViewModel$updateUnReadCount$1\n*L\n78#1:279\n78#1:280\n78#1:294\n78#1:281,13\n*E\n"})
/* loaded from: classes4.dex */
public final class FeedbackViewModel$updateUnReadCount$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ List<Card> $cards;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackViewModel$updateUnReadCount$1(List<Card> list, Continuation<? super FeedbackViewModel$updateUnReadCount$1> continuation) {
        super(2, continuation);
        this.$cards = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FeedbackViewModel$updateUnReadCount$1(this.$cards, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean z;
        boolean z2;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            List<Card> list = this.$cards;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                CardAnnotation a = li0.a((Card) obj2, 20108);
                Boolean bool = null;
                Object obj3 = null;
                if (a != null) {
                    ex3 b = ve6.b(Boolean.class);
                    if (cr3.a(b, ve6.b(Boolean.TYPE))) {
                        Integer num = a.intValue;
                        if (num != null && num.intValue() == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        obj3 = nc0.a(z2);
                    } else if (cr3.a(b, ve6.b(Integer.class))) {
                        obj3 = a.intValue;
                    } else if (cr3.a(b, ve6.b(String.class))) {
                        obj3 = a.stringValue;
                    } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                        obj3 = a.doubleValue;
                    } else if (cr3.a(b, ve6.b(Long.TYPE))) {
                        obj3 = a.longValue;
                    } else {
                        ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + Boolean.class));
                    }
                    bool = (Boolean) obj3;
                }
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = true;
                }
                if (!z) {
                    arrayList.add(obj2);
                }
            }
            FeedbackUnReadHelper.a.f().m(nc0.c(arrayList.size()));
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((FeedbackViewModel$updateUnReadCount$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
