package com.snaptube.premium.preview.audio;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.snaptube.premium.localplay.DynamicLyricFragment;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nc0;
import o.yi1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.preview.audio.AudioPreviewFragment$handleArgs$1", f = "AudioPreviewFragment.kt", i = {}, l = {564}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class AudioPreviewFragment$handleArgs$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ AudioPreviewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPreviewFragment$handleArgs$1(AudioPreviewFragment audioPreviewFragment, Continuation<? super AudioPreviewFragment$handleArgs$1> continuation) {
        super(2, continuation);
        this.this$0 = audioPreviewFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AudioPreviewFragment$handleArgs$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Integer num;
        String string;
        String j4;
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
            this.label = 1;
            if (yi1.a(500L, this) == f) {
                return f;
            }
        }
        Bundle arguments = this.this$0.getArguments();
        if (arguments != null) {
            num = nc0.c(arguments.getInt("option_action"));
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 2) {
            this.this$0.H4(true);
        } else if (num != null && num.intValue() == 1) {
            this.this$0.E4(true);
        } else if (num != null && num.intValue() == 3) {
            DynamicLyricFragment.a aVar = DynamicLyricFragment.y;
            FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
            cr3.e(childFragmentManager, "childFragmentManager");
            aVar.a(childFragmentManager);
            Bundle arguments2 = this.this$0.getArguments();
            if (arguments2 != null && (string = arguments2.getString("extra_play_id")) != null) {
                AudioPreviewFragment audioPreviewFragment = this.this$0;
                LocalPlaybackViewModel o4 = audioPreviewFragment.o4();
                LocalPlaybackViewModel.From from = LocalPlaybackViewModel.From.AUDIO;
                j4 = audioPreviewFragment.j4();
                LocalPlaybackViewModel.I0(o4, string, "click_notification", from, false, false, 0L, j4, null, 48, null);
            }
        }
        Bundle arguments3 = this.this$0.getArguments();
        if (arguments3 != null) {
            arguments3.putInt("option_action", 0);
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AudioPreviewFragment$handleArgs$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
