package com.wandoujia.zendesk.main;

import android.support.v4.media.session.PlaybackStateCompat;
import com.wandoujia.zendesk.main.ChoiceFileAdapter;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import o.c61;
import o.cr3;
import o.d37;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nc0;
import o.vu2;
import o.wq7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "", "<anonymous>", "(Lo/c61;)J"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.wandoujia.zendesk.main.ZendeskMainViewModel$getUploadFileSize$2", f = "ZendeskMainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nZendeskMainViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZendeskMainViewModel.kt\ncom/wandoujia/zendesk/main/ZendeskMainViewModel$getUploadFileSize$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,239:1\n1#2:240\n*E\n"})
/* loaded from: classes4.dex */
public final class ZendeskMainViewModel$getUploadFileSize$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ List<ChoiceFileAdapter.ChoiceFile> $fileList;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZendeskMainViewModel$getUploadFileSize$2(List<ChoiceFileAdapter.ChoiceFile> list, Continuation<? super ZendeskMainViewModel$getUploadFileSize$2> continuation) {
        super(2, continuation);
        this.$fileList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ZendeskMainViewModel$getUploadFileSize$2(this.$fileList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        d37 N;
        d37 m;
        d37 x;
        d37<File> m2;
        dr3.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            List<ChoiceFileAdapter.ChoiceFile> list = this.$fileList;
            long j = 0;
            if (list != null && (N = CollectionsKt___CollectionsKt.N(list)) != null && (m = SequencesKt___SequencesKt.m(N, new vu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainViewModel$getUploadFileSize$2.1
                @Override // o.vu2
                @NotNull
                public final Boolean invoke(@NotNull ChoiceFileAdapter.ChoiceFile choiceFile) {
                    cr3.f(choiceFile, "it");
                    return Boolean.valueOf(!wq7.A(choiceFile.getUrl()));
                }
            })) != null && (x = SequencesKt___SequencesKt.x(m, new vu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainViewModel$getUploadFileSize$2.2
                @Override // o.vu2
                @NotNull
                public final File invoke(@NotNull ChoiceFileAdapter.ChoiceFile choiceFile) {
                    cr3.f(choiceFile, "it");
                    return new File(choiceFile.getUrl());
                }
            })) != null && (m2 = SequencesKt___SequencesKt.m(x, new vu2() { // from class: com.wandoujia.zendesk.main.ZendeskMainViewModel$getUploadFileSize$2.3
                @Override // o.vu2
                @NotNull
                public final Boolean invoke(@NotNull File file) {
                    cr3.f(file, "it");
                    return Boolean.valueOf(file.exists());
                }
            })) != null) {
                for (File file : m2) {
                    j += file.length();
                }
                j /= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
            }
            return nc0.d(j);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super Long> continuation) {
        return ((ZendeskMainViewModel$getUploadFileSize$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
