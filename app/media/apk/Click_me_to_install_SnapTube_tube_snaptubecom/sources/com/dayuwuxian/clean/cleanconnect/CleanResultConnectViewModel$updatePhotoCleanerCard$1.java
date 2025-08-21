package com.dayuwuxian.clean.cleanconnect;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.dayuwuxian.clean.bean.PhotoSizeInfo;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.photo.dao.SCCleanDatabase;
import com.wandoujia.base.config.GlobalConfig;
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
import o.io2;
import o.j24;
import o.jv2;
import o.k24;
import o.mo2;
import o.nn1;
import o.vu0;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.GarbageType;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$updatePhotoCleanerCard$1", f = "CleanResultConnectViewModel.kt", i = {}, l = {461}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCleanResultConnectViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CleanResultConnectViewModel.kt\ncom/dayuwuxian/clean/cleanconnect/CleanResultConnectViewModel$updatePhotoCleanerCard$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,894:1\n766#2:895\n857#2,2:896\n*S KotlinDebug\n*F\n+ 1 CleanResultConnectViewModel.kt\ncom/dayuwuxian/clean/cleanconnect/CleanResultConnectViewModel$updatePhotoCleanerCard$1\n*L\n461#1:895\n461#1:896,2\n*E\n"})
/* loaded from: classes2.dex */
public final class CleanResultConnectViewModel$updatePhotoCleanerCard$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ CleanResultConnectViewModel this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$updatePhotoCleanerCard$1$1", f = "CleanResultConnectViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$updatePhotoCleanerCard$1$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ List<PhotoSizeInfo> $existsPhoto;
        int label;
        final /* synthetic */ CleanResultConnectViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CleanResultConnectViewModel cleanResultConnectViewModel, List<PhotoSizeInfo> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = cleanResultConnectViewModel;
            this.$existsPhoto = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$existsPhoto, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                CleanResultConnectViewModel cleanResultConnectViewModel = this.this$0;
                List<PhotoSizeInfo> list = this.$existsPhoto;
                if (list == null) {
                    list = vu0.j();
                }
                cleanResultConnectViewModel.k1(list);
                return dd8.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanResultConnectViewModel$updatePhotoCleanerCard$1(CleanResultConnectViewModel cleanResultConnectViewModel, Continuation<? super CleanResultConnectViewModel$updatePhotoCleanerCard$1> continuation) {
        super(2, continuation);
        this.this$0 = cleanResultConnectViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CleanResultConnectViewModel$updatePhotoCleanerCard$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ArrayList arrayList;
        Fragment fragment;
        j24 viewLifecycleOwner;
        LifecycleCoroutineScope a;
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
            SCCleanDatabase.a aVar = SCCleanDatabase.a;
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            io2 p = new PhotoInfoRepository(aVar.b(appContext).k()).p();
            this.label = 1;
            obj = mo2.x(p, this);
            if (obj == f) {
                return f;
            }
        }
        List list = (List) obj;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                PhotoSizeInfo photoSizeInfo = (PhotoSizeInfo) obj2;
                if (photoSizeInfo.getPhotoType() != GarbageType.TYPE_PHOTO && photoSizeInfo.canShowInHome()) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = null;
        }
        fragment = this.this$0.f89o;
        if (fragment != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null && (a = k24.a(viewLifecycleOwner)) != null) {
            zd0.d(a, nn1.c(), null, new AnonymousClass1(this.this$0, arrayList, null), 2, null);
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((CleanResultConnectViewModel$updatePhotoCleanerCard$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
