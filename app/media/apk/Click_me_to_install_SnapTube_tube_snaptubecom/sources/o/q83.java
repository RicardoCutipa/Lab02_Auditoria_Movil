package o;

import android.view.View;
import android.view.ViewGroup;
import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public interface q83 {
    void asInterstitial();

    void bind(ViewGroup viewGroup, PubnativeAdModel pubnativeAdModel);

    void destroy();

    View getView();

    void unbind();
}
