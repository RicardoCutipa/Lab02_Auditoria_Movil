package com.snaptube.plugin.extension.chooseformat;

import com.snaptube.premium.R;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import kotlin.Metadata;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/snaptube/plugin/extension/chooseformat/ExternalYoutubeAllFormatActivity;", "Lcom/snaptube/plugin/extension/chooseformat/SingleAllFormatActivity;", "<init>", "()V", "Lo/dd8;", "onBackPressed", "Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "o0", "()Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class ExternalYoutubeAllFormatActivity extends SingleAllFormatActivity {
    @Override // com.snaptube.base.BaseActivity
    public UiDarkConfig o0() {
        return new UiDarkConfig(null, null, new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.ExternalYoutubeAllFormatActivity$getDefaultUiDarkConfig$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(ExternalYoutubeAllFormatActivity.this.getResources().getColor(R.color.bg));
            }
        }, new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.ExternalYoutubeAllFormatActivity$getDefaultUiDarkConfig$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(ExternalYoutubeAllFormatActivity.this.getResources().getColor(R.color.bg));
            }
        }, 3, null);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }
}
