package com.snaptube.premium.settings.clean;

import java.util.Iterator;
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
import o.hz4;
import o.it8;
import o.jv2;
import o.mo2;
import o.nn1;
import o.w57;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V", "com/snaptube/premium/settings/clean/HomeSettingsCleanViewModel$backgroundLaunch$1"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$onCleanTrackEvent$$inlined$backgroundLaunch$1", f = "HomeSettingsCleanViewModel.kt", i = {}, l = {588}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nHomeSettingsCleanViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeSettingsCleanViewModel.kt\ncom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel$backgroundLaunch$1\n+ 2 HomeSettingsCleanViewModel.kt\ncom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,587:1\n531#2,2:588\n533#2,2:591\n505#2,4:593\n543#2,2:597\n1#3:590\n*S KotlinDebug\n*F\n+ 1 HomeSettingsCleanViewModel.kt\ncom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel\n*L\n534#1:593,4\n*E\n"})
/* loaded from: classes4.dex */
public final class HomeSettingsCleanViewModel$onCleanTrackEvent$$inlined$backgroundLaunch$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $key$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeSettingsCleanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSettingsCleanViewModel$onCleanTrackEvent$$inlined$backgroundLaunch$1(Continuation continuation, HomeSettingsCleanViewModel homeSettingsCleanViewModel, String str) {
        super(2, continuation);
        this.this$0 = homeSettingsCleanViewModel;
        this.$key$inlined = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        HomeSettingsCleanViewModel$onCleanTrackEvent$$inlined$backgroundLaunch$1 homeSettingsCleanViewModel$onCleanTrackEvent$$inlined$backgroundLaunch$1 = new HomeSettingsCleanViewModel$onCleanTrackEvent$$inlined$backgroundLaunch$1(continuation, this.this$0, this.$key$inlined);
        homeSettingsCleanViewModel$onCleanTrackEvent$$inlined$backgroundLaunch$1.L$0 = obj;
        return homeSettingsCleanViewModel$onCleanTrackEvent$$inlined$backgroundLaunch$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        w57 w57Var;
        Object obj2;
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
            c61 c61Var = (c61) this.L$0;
            hz4 u0 = this.this$0.u0();
            this.label = 1;
            obj = mo2.x(u0, this);
            if (obj == f) {
                return f;
            }
        }
        List list = (List) obj;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj2 = it2.next();
                    if (cr3.a(((w57) obj2).b(), this.$key$inlined)) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            w57Var = (w57) obj2;
        } else {
            w57Var = null;
        }
        if (w57Var != null) {
            zd0.d(it8.a(this.this$0), nn1.c(), null, new HomeSettingsCleanViewModel$onCleanTrackEvent$lambda$30$lambda$29$$inlined$mainThreadLaunch$1(null, this.this$0, w57Var, this.$key$inlined), 2, null);
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((HomeSettingsCleanViewModel$onCleanTrackEvent$$inlined$backgroundLaunch$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
