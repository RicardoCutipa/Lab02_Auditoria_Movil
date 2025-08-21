package com.snaptube.ad.test.suit;

import com.snaptube.ad.test.suit.MediationTestSuitActivity;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.config.model.PubnativeConfigModel;
import net.pubnative.mediation.config.model.PubnativePlacementModel;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.test.suit.MediationTestSuitActivity$onStart$1", f = "MediationTestSuitActivity.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nMediationTestSuitActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediationTestSuitActivity.kt\ncom/snaptube/ad/test/suit/MediationTestSuitActivity$onStart$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,92:1\n125#2:93\n152#2,3:94\n*S KotlinDebug\n*F\n+ 1 MediationTestSuitActivity.kt\ncom/snaptube/ad/test/suit/MediationTestSuitActivity$onStart$1\n*L\n41#1:93\n41#1:94,3\n*E\n"})
/* loaded from: classes3.dex */
public final class MediationTestSuitActivity$onStart$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ MediationTestSuitActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediationTestSuitActivity$onStart$1(MediationTestSuitActivity mediationTestSuitActivity, Continuation<? super MediationTestSuitActivity$onStart$1> continuation) {
        super(2, continuation);
        this.this$0 = mediationTestSuitActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MediationTestSuitActivity$onStart$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            MediationTestSuitActivity mediationTestSuitActivity = this.this$0;
            this.label = 1;
            obj = mediationTestSuitActivity.G0(this);
            if (obj == f) {
                return f;
            }
        }
        PubnativeConfigModel pubnativeConfigModel = (PubnativeConfigModel) obj;
        if (pubnativeConfigModel != null) {
            MediationTestSuitActivity mediationTestSuitActivity2 = this.this$0;
            Map<String, PubnativePlacementModel> map = pubnativeConfigModel.placements;
            cr3.e(map, "it.placements");
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, PubnativePlacementModel> entry : map.entrySet()) {
                String key = entry.getKey();
                cr3.e(key, "it.key");
                PubnativePlacementModel value = entry.getValue();
                cr3.e(value, "it.value");
                arrayList.add(new MediationTestSuitActivity.b(key, value));
            }
            mediationTestSuitActivity2.P0(arrayList);
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((MediationTestSuitActivity$onStart$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
