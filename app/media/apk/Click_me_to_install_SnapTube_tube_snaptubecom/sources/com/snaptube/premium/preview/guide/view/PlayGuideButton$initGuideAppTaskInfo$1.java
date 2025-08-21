package com.snaptube.premium.preview.guide.view;

import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.datasets.a;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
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
import o.fh4;
import o.jv2;
import o.nn1;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.preview.guide.view.PlayGuideButton$initGuideAppTaskInfo$1", f = "PlayGuideButton.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPlayGuideButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayGuideButton.kt\ncom/snaptube/premium/preview/guide/view/PlayGuideButton$initGuideAppTaskInfo$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n288#2,2:173\n*S KotlinDebug\n*F\n+ 1 PlayGuideButton.kt\ncom/snaptube/premium/preview/guide/view/PlayGuideButton$initGuideAppTaskInfo$1\n*L\n88#1:173,2\n*E\n"})
/* loaded from: classes4.dex */
public final class PlayGuideButton$initGuideAppTaskInfo$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ PlayGuideButton this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayGuideButton$initGuideAppTaskInfo$1(PlayGuideButton playGuideButton, Continuation<? super PlayGuideButton$initGuideAppTaskInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = playGuideButton;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PlayGuideButton$initGuideAppTaskInfo$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        String str;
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
            List u0 = TaskInfoDBUtils.u0();
            cr3.e(u0, "syncQueryAllApkTasks()");
            PlayGuideButton playGuideButton = this.this$0;
            Iterator it2 = u0.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj2 = it2.next();
                    TaskInfo taskInfo = (TaskInfo) obj2;
                    if (taskInfo instanceof a) {
                        String str2 = ((a) taskInfo).r0;
                        str = playGuideButton.e;
                        if (cr3.a(str2, str)) {
                            break;
                        }
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            fh4 c = nn1.c();
            PlayGuideButton$initGuideAppTaskInfo$1$2$1 playGuideButton$initGuideAppTaskInfo$1$2$1 = new PlayGuideButton$initGuideAppTaskInfo$1$2$1(this.this$0, (TaskInfo) obj2, null);
            this.label = 1;
            if (xd0.g(c, playGuideButton$initGuideAppTaskInfo$1$2$1, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PlayGuideButton$initGuideAppTaskInfo$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
