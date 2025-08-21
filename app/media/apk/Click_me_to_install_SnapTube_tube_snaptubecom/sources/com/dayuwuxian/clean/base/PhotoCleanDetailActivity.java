package com.dayuwuxian.clean.base;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.n;
import com.dayuwuxian.clean.viewmodel.PhotoScanViewModel;
import com.snaptube.player_guide.f;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.i14;
import o.mt8;
import o.tu2;
import o.ve6;
import o.x71;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003R\u001b\u0010\u000f\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/dayuwuxian/clean/base/PhotoCleanDetailActivity;", "Lcom/dayuwuxian/clean/base/CleanDetailActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "q0", "Lcom/dayuwuxian/clean/viewmodel/PhotoScanViewModel;", f.c, "Lo/i14;", "getViewModel", "()Lcom/dayuwuxian/clean/viewmodel/PhotoScanViewModel;", "viewModel", "clean_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPhotoCleanDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCleanDetailActivity.kt\ncom/dayuwuxian/clean/base/PhotoCleanDetailActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,22:1\n75#2,13:23\n*S KotlinDebug\n*F\n+ 1 PhotoCleanDetailActivity.kt\ncom/dayuwuxian/clean/base/PhotoCleanDetailActivity\n*L\n9#1:23,13\n*E\n"})
/* loaded from: classes2.dex */
public final class PhotoCleanDetailActivity extends CleanDetailActivity {
    public final i14 f = new ViewModelLazy(ve6.b(PhotoScanViewModel.class), new tu2() { // from class: com.dayuwuxian.clean.base.PhotoCleanDetailActivity$special$$inlined$viewModels$default$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final mt8 invoke() {
            return ComponentActivity.this.getViewModelStore();
        }
    }, new tu2() { // from class: com.dayuwuxian.clean.base.PhotoCleanDetailActivity$special$$inlined$viewModels$default$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final n.b invoke() {
            return ComponentActivity.this.getDefaultViewModelProviderFactory();
        }
    }, new tu2() { // from class: com.dayuwuxian.clean.base.PhotoCleanDetailActivity$special$$inlined$viewModels$default$3
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final x71 invoke() {
            x71 x71Var;
            tu2 tu2Var = tu2.this;
            return (tu2Var == null || (x71Var = (x71) tu2Var.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : x71Var;
        }
    });

    @Override // com.dayuwuxian.clean.base.CleanDetailActivity, com.snaptube.base.BaseCleanActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        q0();
    }

    public final void q0() {
        String str;
        Intent intent = getIntent();
        if (intent != null) {
            str = intent.getStringExtra("clean_from");
        } else {
            str = null;
        }
        cr3.a("toolsbar", str);
    }
}
