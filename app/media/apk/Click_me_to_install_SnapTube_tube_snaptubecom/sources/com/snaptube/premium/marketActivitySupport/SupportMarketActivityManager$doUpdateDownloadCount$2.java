package com.snaptube.premium.marketActivitySupport;

import androidx.fragment.app.FragmentManager;
import com.snaptube.premium.marketActivitySupport.api.ActivityResponseBean;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.dd8;
import o.vu2;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/snaptube/premium/marketActivitySupport/api/ActivityResponseBean;", "kotlin.jvm.PlatformType", "it", "Lo/dd8;", "invoke", "(Lcom/snaptube/premium/marketActivitySupport/api/ActivityResponseBean;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
final class SupportMarketActivityManager$doUpdateDownloadCount$2 extends Lambda implements vu2 {
    final /* synthetic */ FragmentManager $fragmentManager;
    final /* synthetic */ SupportMarketActivityManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportMarketActivityManager$doUpdateDownloadCount$2(SupportMarketActivityManager supportMarketActivityManager, FragmentManager fragmentManager) {
        super(1);
        this.this$0 = supportMarketActivityManager;
        this.$fragmentManager = fragmentManager;
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ActivityResponseBean) obj);
        return dd8.a;
    }

    public final void invoke(ActivityResponseBean activityResponseBean) {
        if (activityResponseBean != null) {
            this.this$0.e(this.$fragmentManager, activityResponseBean);
        }
        ProductionEnv.debugLog("SupportMarketActivityManager", "data -> " + activityResponseBean);
    }
}
