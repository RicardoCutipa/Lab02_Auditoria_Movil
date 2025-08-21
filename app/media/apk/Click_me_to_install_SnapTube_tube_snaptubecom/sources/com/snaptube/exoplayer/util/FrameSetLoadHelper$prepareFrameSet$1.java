package com.snaptube.exoplayer.util;

import com.snaptube.dataadapter.model.FrameSet;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.util.FrameSetLoadHelper;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.util.ProductionEnv;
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
import o.je4;
import o.jv2;
import o.k36;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.exoplayer.util.FrameSetLoadHelper$prepareFrameSet$1", f = "FrameSetLoadHelper.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nFrameSetLoadHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameSetLoadHelper.kt\ncom/snaptube/exoplayer/util/FrameSetLoadHelper$prepareFrameSet$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1603#2,9:213\n1855#2:222\n1856#2:224\n1612#2:225\n1#3:223\n*S KotlinDebug\n*F\n+ 1 FrameSetLoadHelper.kt\ncom/snaptube/exoplayer/util/FrameSetLoadHelper$prepareFrameSet$1\n*L\n35#1:213,9\n35#1:222\n35#1:224\n35#1:225\n35#1:223\n*E\n"})
/* loaded from: classes3.dex */
public final class FrameSetLoadHelper$prepareFrameSet$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $sourceUrl;
    final /* synthetic */ String $videoId;
    final /* synthetic */ VideoInfo $videoInfo;
    int label;
    final /* synthetic */ FrameSetLoadHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameSetLoadHelper$prepareFrameSet$1(VideoInfo videoInfo, FrameSetLoadHelper frameSetLoadHelper, String str, String str2, Continuation<? super FrameSetLoadHelper$prepareFrameSet$1> continuation) {
        super(2, continuation);
        this.$videoInfo = videoInfo;
        this.this$0 = frameSetLoadHelper;
        this.$sourceUrl = str;
        this.$videoId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FrameSetLoadHelper$prepareFrameSet$1(this.$videoInfo, this.this$0, this.$sourceUrl, this.$videoId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List list;
        FrameSet p;
        je4 je4Var;
        FrameSet n;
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
            List<k36> previewFrames = this.$videoInfo.getPreviewFrames();
            if (previewFrames != null) {
                FrameSetLoadHelper frameSetLoadHelper = this.this$0;
                list = new ArrayList();
                for (k36 k36Var : previewFrames) {
                    cr3.e(k36Var, "it");
                    p = frameSetLoadHelper.p(k36Var);
                    if (p != null) {
                        list.add(p);
                    }
                }
            } else {
                list = null;
            }
            if (list != null && !list.isEmpty()) {
                String str = this.$videoId;
                ProductionEnv.d("FrameSetLoadHelper", str + " frame set from extract");
                if (list != null && !list.isEmpty()) {
                    je4Var = this.this$0.c;
                    String str2 = this.$videoId;
                    n = this.this$0.n(list);
                    je4Var.put(str2, new FrameSetLoadHelper.b(n, null, 0, 6, null));
                }
                return dd8.a;
            }
            FrameSetLoadHelper frameSetLoadHelper2 = this.this$0;
            String str3 = this.$sourceUrl;
            String str4 = this.$videoId;
            cr3.e(str4, IntentUtil.KEY_SNAPTUBE_VIDEO_ID);
            this.label = 1;
            obj = frameSetLoadHelper2.g(str3, str4, this);
            if (obj == f) {
                return f;
            }
        }
        list = (List) obj;
        if (list != null) {
            je4Var = this.this$0.c;
            String str22 = this.$videoId;
            n = this.this$0.n(list);
            je4Var.put(str22, new FrameSetLoadHelper.b(n, null, 0, 6, null));
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((FrameSetLoadHelper$prepareFrameSet$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
