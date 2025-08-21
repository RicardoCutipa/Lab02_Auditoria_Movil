package com.snaptube.premium.choosepath;

import android.text.TextUtils;
import com.snaptube.premium.choosepath.ChooseDownloadPathViewModel;
import java.io.File;
import java.text.Collator;
import java.util.Arrays;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cz4;
import o.dd8;
import o.dr3;
import o.jv2;
import o.qm0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.choosepath.ChooseDownloadPathViewModel$refreshDirectory$1", f = "ChooseDownloadPathViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class ChooseDownloadPathViewModel$refreshDirectory$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $currentDirectory;
    int label;
    final /* synthetic */ ChooseDownloadPathViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseDownloadPathViewModel$refreshDirectory$1(String str, ChooseDownloadPathViewModel chooseDownloadPathViewModel, Continuation<? super ChooseDownloadPathViewModel$refreshDirectory$1> continuation) {
        super(2, continuation);
        this.$currentDirectory = str;
        this.this$0 = chooseDownloadPathViewModel;
    }

    public static final int h(jv2 jv2Var, Object obj, Object obj2) {
        return ((Number) jv2Var.invoke(obj, obj2)).intValue();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ChooseDownloadPathViewModel$refreshDirectory$1(this.$currentDirectory, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
        cz4 cz4Var;
        cz4 cz4Var2;
        cz4 cz4Var3;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            String str2 = this.$currentDirectory;
            str = qm0.a;
            if (TextUtils.equals(str2, str)) {
                cz4Var3 = this.this$0.b;
                cz4Var3.m(this.this$0.m0());
            } else {
                File file = new File(this.$currentDirectory);
                if (!file.exists()) {
                    cz4Var2 = this.this$0.d;
                    cz4Var2.m(ChooseDownloadPathViewModel.Action.FILE_DISMISS);
                    return dd8.a;
                } else if (file.isDirectory()) {
                    File[] listFiles = file.listFiles();
                    if (listFiles == null) {
                        cz4Var = this.this$0.d;
                        cz4Var.m(ChooseDownloadPathViewModel.Action.FILE_DISMISS);
                        return dd8.a;
                    }
                    final AnonymousClass1 anonymousClass1 = new jv2() { // from class: com.snaptube.premium.choosepath.ChooseDownloadPathViewModel$refreshDirectory$1.1
                        @Override // o.jv2
                        @NotNull
                        public final Integer invoke(File file2, File file3) {
                            return Integer.valueOf(Collator.getInstance().compare(file2 != null ? file2.getName() : null, file3 != null ? file3.getName() : null));
                        }
                    };
                    Arrays.sort(listFiles, new Comparator() { // from class: com.snaptube.premium.choosepath.a
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            int h;
                            h = ChooseDownloadPathViewModel$refreshDirectory$1.h(jv2.this, obj2, obj3);
                            return h;
                        }
                    });
                    this.this$0.v0(listFiles, this.$currentDirectory);
                }
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((ChooseDownloadPathViewModel$refreshDirectory$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
