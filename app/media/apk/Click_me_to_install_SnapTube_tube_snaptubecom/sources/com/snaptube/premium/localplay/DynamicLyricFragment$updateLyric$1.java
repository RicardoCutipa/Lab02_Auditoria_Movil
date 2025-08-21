package com.snaptube.premium.localplay;

import com.snaptube.premium.lyric.logic.MediaInfoProvider;
import com.snaptube.premium.lyric.model.LyricsInfo;
import com.snaptube.premium.lyric.view.LpLyricsDetailView;
import com.snaptube.ui.scrollview.ObservableScrollView;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.az1;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.localplay.DynamicLyricFragment$updateLyric$1", f = "DynamicLyricFragment.kt", i = {}, l = {194}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nDynamicLyricFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicLyricFragment.kt\ncom/snaptube/premium/localplay/DynamicLyricFragment$updateLyric$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,350:1\n262#2,2:351\n262#2,2:353\n262#2,2:355\n262#2,2:357\n*S KotlinDebug\n*F\n+ 1 DynamicLyricFragment.kt\ncom/snaptube/premium/localplay/DynamicLyricFragment$updateLyric$1\n*L\n199#1:351,2\n200#1:353,2\n208#1:355,2\n209#1:357,2\n*E\n"})
/* loaded from: classes4.dex */
public final class DynamicLyricFragment$updateLyric$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $fileName;
    int label;
    final /* synthetic */ DynamicLyricFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLyricFragment$updateLyric$1(String str, DynamicLyricFragment dynamicLyricFragment, Continuation<? super DynamicLyricFragment$updateLyric$1> continuation) {
        super(2, continuation);
        this.$fileName = str;
        this.this$0 = dynamicLyricFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DynamicLyricFragment$updateLyric$1(this.$fileName, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        az1 l3;
        az1 l32;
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
            MediaInfoProvider a = MediaInfoProvider.c.a();
            String str = this.$fileName;
            this.label = 1;
            obj = a.b(str, this);
            if (obj == f) {
                return f;
            }
        }
        LyricsInfo lyricsInfo = (LyricsInfo) obj;
        if (lyricsInfo != null) {
            DynamicLyricFragment dynamicLyricFragment = this.this$0;
            dynamicLyricFragment.u = lyricsInfo;
            l3 = dynamicLyricFragment.l3();
            l3.N(lyricsInfo.d());
            if (cr3.a(lyricsInfo.f(), "LRC")) {
                LpLyricsDetailView lpLyricsDetailView = dynamicLyricFragment.i3().p;
                cr3.e(lpLyricsDetailView, "binding.viewDynamicLyric");
                lpLyricsDetailView.setVisibility(0);
                ObservableScrollView observableScrollView = dynamicLyricFragment.i3().j;
                cr3.e(observableScrollView, "binding.scrollStaticLyric");
                observableScrollView.setVisibility(8);
                dynamicLyricFragment.i3().p.z(lyricsInfo);
                l32 = dynamicLyricFragment.l3();
                Long s = l32.s(dynamicLyricFragment.j3().j0());
                if (s != null) {
                    dynamicLyricFragment.i3().p.a(s.longValue(), true);
                }
            } else {
                dynamicLyricFragment.i3().p.z(null);
                LpLyricsDetailView lpLyricsDetailView2 = dynamicLyricFragment.i3().p;
                cr3.e(lpLyricsDetailView2, "binding.viewDynamicLyric");
                lpLyricsDetailView2.setVisibility(8);
                ObservableScrollView observableScrollView2 = dynamicLyricFragment.i3().j;
                cr3.e(observableScrollView2, "binding.scrollStaticLyric");
                observableScrollView2.setVisibility(0);
                dynamicLyricFragment.i3().m.setText(lyricsInfo.b());
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((DynamicLyricFragment$updateLyric$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
