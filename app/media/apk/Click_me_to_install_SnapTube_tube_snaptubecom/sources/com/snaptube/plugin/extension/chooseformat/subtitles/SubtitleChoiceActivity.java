package com.snaptube.plugin.extension.chooseformat.subtitles;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.mbridge.msdk.c.h;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.BaseSwipeBackActivity;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.nf1;
import o.tu2;
import o.ws2;
import o.y6;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/snaptube/plugin/extension/chooseformat/subtitles/SubtitleChoiceActivity;", "Lcom/snaptube/premium/activity/BaseSwipeBackActivity;", "<init>", "()V", "Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "o0", "()Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "E0", "Lo/y6;", h.a, "Lo/y6;", "binding", "i", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSubtitleChoiceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubtitleChoiceActivity.kt\ncom/snaptube/plugin/extension/chooseformat/subtitles/SubtitleChoiceActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
/* loaded from: classes3.dex */
public final class SubtitleChoiceActivity extends BaseSwipeBackActivity {
    public static final a i = new a(null);
    public y6 h;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final void a(Context context, VideoInfo videoInfo, boolean z) {
            Intent intent = new Intent(context, SubtitleChoiceActivity.class);
            intent.putExtra("videoInfo", videoInfo);
            intent.putExtra("isMovie", z);
            NavigationManager.q1(context, intent);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final void E0() {
        Bundle bundle;
        SubtitleChoiceFragment subtitleChoiceFragment = new SubtitleChoiceFragment();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            bundle = new Bundle(extras);
        } else {
            bundle = null;
        }
        subtitleChoiceFragment.setArguments(bundle);
        ws2.a(this, R.id.fragment_container, subtitleChoiceFragment);
    }

    @Override // com.snaptube.base.BaseActivity
    public UiDarkConfig o0() {
        return new UiDarkConfig(null, null, new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.subtitles.SubtitleChoiceActivity$getDefaultUiDarkConfig$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(SubtitleChoiceActivity.this.getResources().getColor(R.color.bg));
            }
        }, new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.subtitles.SubtitleChoiceActivity$getDefaultUiDarkConfig$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(SubtitleChoiceActivity.this.getResources().getColor(R.color.bg));
            }
        }, 3, null);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        y6 b = y6.b(getLayoutInflater());
        cr3.e(b, "inflate(layoutInflater)");
        this.h = b;
        if (b == null) {
            cr3.w("binding");
            b = null;
        }
        setContentView(b.c);
        E0();
    }
}
