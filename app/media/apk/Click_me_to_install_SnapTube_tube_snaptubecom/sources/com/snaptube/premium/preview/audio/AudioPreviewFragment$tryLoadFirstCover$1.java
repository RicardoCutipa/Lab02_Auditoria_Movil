package com.snaptube.premium.preview.audio;

import android.os.Bundle;
import android.widget.ImageView;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.preview.audio.viewmodel.AudioPreviewViewModel;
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
import o.sl4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.preview.audio.AudioPreviewFragment$tryLoadFirstCover$1", f = "AudioPreviewFragment.kt", i = {}, l = {889}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class AudioPreviewFragment$tryLoadFirstCover$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ AudioPreviewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPreviewFragment$tryLoadFirstCover$1(AudioPreviewFragment audioPreviewFragment, Continuation<? super AudioPreviewFragment$tryLoadFirstCover$1> continuation) {
        super(2, continuation);
        this.this$0 = audioPreviewFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AudioPreviewFragment$tryLoadFirstCover$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String string;
        AudioPreviewViewModel r4;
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
            Bundle arguments = this.this$0.getArguments();
            if (arguments != null && (string = arguments.getString("extra_play_id")) != null) {
                r4 = this.this$0.r4();
                this.label = 1;
                obj = r4.s(string, this);
                if (obj == f) {
                    return f;
                }
            } else {
                return dd8.a;
            }
        }
        IMediaFile iMediaFile = (IMediaFile) obj;
        if (iMediaFile == null) {
            return dd8.a;
        }
        if (!FragmentKt.d(this.this$0)) {
            return dd8.a;
        }
        this.this$0.n4().G.setText(iMediaFile.getTitle());
        String z = iMediaFile.z();
        String L = iMediaFile.L();
        AudioPreviewFragment audioPreviewFragment = this.this$0;
        ImageView imageView = audioPreviewFragment.n4().n;
        cr3.e(imageView, "binding.frontCover");
        audioPreviewFragment.T4(z, L, imageView, false, sl4.f());
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AudioPreviewFragment$tryLoadFirstCover$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
