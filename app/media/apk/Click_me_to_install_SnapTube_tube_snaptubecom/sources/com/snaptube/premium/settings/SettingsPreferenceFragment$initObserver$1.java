package com.snaptube.premium.settings;

import com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.hz4;
import o.jo2;
import o.jv2;
import o.nc0;
import o.w57;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.settings.SettingsPreferenceFragment$initObserver$1", f = "SettingsPreferenceFragment.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class SettingsPreferenceFragment$initObserver$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ SettingsPreferenceFragment this$0;

    /* loaded from: classes4.dex */
    public static final class a implements jo2 {
        public final /* synthetic */ SettingsPreferenceFragment a;

        public a(SettingsPreferenceFragment settingsPreferenceFragment) {
            this.a = settingsPreferenceFragment;
        }

        @Override // o.jo2
        /* renamed from: a */
        public final Object emit(List list, Continuation continuation) {
            SettingsPreferenceFragment settingsPreferenceFragment = this.a;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                w57 w57Var = (w57) it2.next();
                settingsPreferenceFragment.l3(w57Var.b(), new Pair(w57Var.f(), nc0.c(w57Var.e())));
            }
            return dd8.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsPreferenceFragment$initObserver$1(SettingsPreferenceFragment settingsPreferenceFragment, Continuation<? super SettingsPreferenceFragment$initObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = settingsPreferenceFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SettingsPreferenceFragment$initObserver$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        HomeSettingsCleanViewModel Y2;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c.b(obj);
        } else {
            c.b(obj);
            Y2 = this.this$0.Y2();
            hz4 u0 = Y2.u0();
            a aVar = new a(this.this$0);
            this.label = 1;
            if (u0.collect(aVar, this) == f) {
                return f;
            }
        }
        throw new KotlinNothingValueException();
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((SettingsPreferenceFragment$initObserver$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
