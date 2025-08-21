package com.snaptube.premium.fragment.moweb;

import android.os.Bundle;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.moweb.BaseMoWebFragment;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/snaptube/premium/fragment/moweb/YtbVideoDetailsWebFragment;", "Lcom/snaptube/premium/fragment/moweb/BaseMoWebFragment;", "<init>", "()V", "Landroid/os/Bundle;", "arg", "", "D3", "(Landroid/os/Bundle;)Ljava/lang/String;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class YtbVideoDetailsWebFragment extends BaseMoWebFragment {
    @Override // com.snaptube.premium.fragment.VideoWebViewFragment
    public String D3(Bundle bundle) {
        String str;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("url", "");
        } else {
            str = null;
        }
        BaseMoWebFragment.a aVar = BaseMoWebFragment.c1;
        String D2 = Config.D2();
        return aVar.b(D2, "url=" + str);
    }
}
