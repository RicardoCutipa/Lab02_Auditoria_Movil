package com.snaptube.ktx;

import android.view.LayoutInflater;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.es8;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/es8;", "T", "invoke", "()Lo/es8;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nViewBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt$viewBinding$1\n*L\n1#1,29:1\n*E\n"})
/* loaded from: classes3.dex */
public final class ViewBindingKt$viewBinding$1 extends Lambda implements tu2 {
    final /* synthetic */ FragmentActivity $this_viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewBindingKt$viewBinding$1(FragmentActivity fragmentActivity) {
        super(0);
        this.$this_viewBinding = fragmentActivity;
    }

    @Override // o.tu2
    @NotNull
    public final es8 invoke() {
        cr3.l(4, "T");
        Object invoke = es8.class.getDeclaredMethod("inflate", LayoutInflater.class).invoke(null, this.$this_viewBinding.getLayoutInflater());
        cr3.l(1, "T");
        return (es8) invoke;
    }
}
