package com.snaptube.plugin.extension.chooseformat;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.n;
import com.mbridge.msdk.c.h;
import com.snaptube.plugin.extension.chooseformat.SingleAllFormatActivity;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.BaseSwipeBackActivity;
import com.snaptube.premium.user.viewmodel.YtbUserAccountViewModel;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.i14;
import o.mt8;
import o.nf1;
import o.tu2;
import o.u3;
import o.ve6;
import o.ws2;
import o.x71;
import o.z06;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0003R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/snaptube/plugin/extension/chooseformat/SingleAllFormatActivity;", "Lcom/snaptube/premium/activity/BaseSwipeBackActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "", "login", "Landroid/content/Intent;", "actionAfterLogin", "M", "(ZLandroid/content/Intent;)V", "onDestroy", "Lcom/snaptube/premium/user/viewmodel/YtbUserAccountViewModel;", h.a, "Lo/i14;", "H0", "()Lcom/snaptube/premium/user/viewmodel/YtbUserAccountViewModel;", "accountViewModel", "i", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSingleAllFormatActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleAllFormatActivity.kt\ncom/snaptube/plugin/extension/chooseformat/SingleAllFormatActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,87:1\n75#2,13:88\n*S KotlinDebug\n*F\n+ 1 SingleAllFormatActivity.kt\ncom/snaptube/plugin/extension/chooseformat/SingleAllFormatActivity\n*L\n26#1:88,13\n*E\n"})
/* loaded from: classes3.dex */
public class SingleAllFormatActivity extends BaseSwipeBackActivity {
    public static final a i = new a(null);
    public static WeakReference j;
    public final i14 h = new ViewModelLazy(ve6.b(YtbUserAccountViewModel.class), new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.SingleAllFormatActivity$special$$inlined$viewModels$default$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final mt8 invoke() {
            return ComponentActivity.this.getViewModelStore();
        }
    }, new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.SingleAllFormatActivity$special$$inlined$viewModels$default$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final n.b invoke() {
            return ComponentActivity.this.getDefaultViewModelProviderFactory();
        }
    }, new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.SingleAllFormatActivity$special$$inlined$viewModels$default$3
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

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final Intent a(Context context, String str) {
            cr3.f(context, "context");
            if (z06.a(str)) {
                Intent intent = new Intent(context, ExternalYoutubeAllFormatActivity.class);
                intent.addFlags(268435456);
                return intent;
            }
            return new Intent(context, SingleAllFormatActivity.class);
        }

        public final void b(u3 u3Var) {
            if (u3Var != null) {
                a aVar = SingleAllFormatActivity.i;
                SingleAllFormatActivity.j = new WeakReference(u3Var);
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void L0(SingleAllFormatActivity singleAllFormatActivity, View view) {
        cr3.f(singleAllFormatActivity, "this$0");
        singleAllFormatActivity.finish();
    }

    public final YtbUserAccountViewModel H0() {
        return (YtbUserAccountViewModel) this.h.getValue();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, o.xe5
    public void M(boolean z, Intent intent) {
        super.M(z, intent);
        H0().W();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SingleAllFormatFragment singleAllFormatFragment;
        super.onCreate(bundle);
        setContentView(R.layout.activity_single_all_format);
        getWindow().setBackgroundDrawableResource(R.drawable.shape_transparent);
        View findViewById = findViewById(R.id.toolbar);
        cr3.e(findViewById, "findViewById(R.id.toolbar)");
        ((Toolbar) findViewById).setNavigationOnClickListener(new View.OnClickListener() { // from class: o.ac7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SingleAllFormatActivity.L0(SingleAllFormatActivity.this, view);
            }
        });
        Bundle extras = getIntent().getExtras();
        if (TextUtils.equals((extras == null || (r3 = extras.getString("key.host_type")) == null) ? "host_type_youtube" : "host_type_youtube", "host_type_youtube")) {
            YoutubeAllFormatFragment youtubeAllFormatFragment = new YoutubeAllFormatFragment();
            youtubeAllFormatFragment.setArguments(new Bundle(getIntent().getExtras()));
            youtubeAllFormatFragment.s3(j);
            singleAllFormatFragment = youtubeAllFormatFragment;
        } else {
            SingleAllFormatFragment singleAllFormatFragment2 = new SingleAllFormatFragment();
            singleAllFormatFragment2.setArguments(new Bundle(getIntent().getExtras()));
            singleAllFormatFragment2.H3(j);
            singleAllFormatFragment = singleAllFormatFragment2;
        }
        ws2.a(this, R.id.fragment_container, singleAllFormatFragment);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
