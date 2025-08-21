package com.snaptube.premium.settings.clean;

import android.content.Context;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.photo.dao.SCCleanDatabase;
import com.wandoujia.base.config.GlobalConfig;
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
import o.io2;
import o.jv2;
import o.mo2;
import o.vu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V", "com/snaptube/premium/settings/clean/HomeSettingsCleanViewModel$backgroundLaunch$1"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$forceUpdatePhotoInfo$$inlined$backgroundLaunch$1", f = "HomeSettingsCleanViewModel.kt", i = {}, l = {591, 591}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nHomeSettingsCleanViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeSettingsCleanViewModel.kt\ncom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel$backgroundLaunch$1\n+ 2 HomeSettingsCleanViewModel.kt\ncom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel\n*L\n1#1,587:1\n406#2,5:588\n*E\n"})
/* loaded from: classes4.dex */
public final class HomeSettingsCleanViewModel$forceUpdatePhotoInfo$$inlined$backgroundLaunch$1 extends SuspendLambda implements jv2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeSettingsCleanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSettingsCleanViewModel$forceUpdatePhotoInfo$$inlined$backgroundLaunch$1(Continuation continuation, HomeSettingsCleanViewModel homeSettingsCleanViewModel) {
        super(2, continuation);
        this.this$0 = homeSettingsCleanViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        HomeSettingsCleanViewModel$forceUpdatePhotoInfo$$inlined$backgroundLaunch$1 homeSettingsCleanViewModel$forceUpdatePhotoInfo$$inlined$backgroundLaunch$1 = new HomeSettingsCleanViewModel$forceUpdatePhotoInfo$$inlined$backgroundLaunch$1(continuation, this.this$0);
        homeSettingsCleanViewModel$forceUpdatePhotoInfo$$inlined$backgroundLaunch$1.L$0 = obj;
        return homeSettingsCleanViewModel$forceUpdatePhotoInfo$$inlined$backgroundLaunch$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        HomeSettingsCleanViewModel homeSettingsCleanViewModel;
        Object Q0;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    c.b(obj);
                    return dd8.a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            homeSettingsCleanViewModel = (HomeSettingsCleanViewModel) this.L$0;
            c.b(obj);
        } else {
            c.b(obj);
            c61 c61Var = (c61) this.L$0;
            SCCleanDatabase.a aVar = SCCleanDatabase.a;
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            PhotoInfoRepository photoInfoRepository = new PhotoInfoRepository(aVar.b(appContext).k());
            homeSettingsCleanViewModel = this.this$0;
            io2 p = photoInfoRepository.p();
            this.L$0 = homeSettingsCleanViewModel;
            this.label = 1;
            obj = mo2.x(p, this);
            if (obj == f) {
                return f;
            }
        }
        List list = (List) obj;
        if (list == null) {
            list = vu0.j();
        }
        this.L$0 = null;
        this.label = 2;
        Q0 = homeSettingsCleanViewModel.Q0(list, this);
        if (Q0 == f) {
            return f;
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((HomeSettingsCleanViewModel$forceUpdatePhotoInfo$$inlined$backgroundLaunch$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
