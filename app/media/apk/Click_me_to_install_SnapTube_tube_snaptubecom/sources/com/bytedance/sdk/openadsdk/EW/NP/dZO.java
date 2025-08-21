package com.bytedance.sdk.openadsdk.EW.NP;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGViewBinder;
import com.bytedance.sdk.openadsdk.core.Mw;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.lc.Zd;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.rHn.EW.oA;
import com.bytedance.sdk.openadsdk.utils.MsH;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.rHn;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class dZO extends PAGNativeAd {
    protected Mw EW;
    protected final UtC NP;
    protected EW Zd;
    protected int bTk;
    private boolean dZO;
    protected final Context lc;
    protected int oA;
    protected String oIF;
    private boolean seu;

    public dZO(@NonNull Context context, @NonNull UtC utC, int i, boolean z) {
        if (utC == null) {
            ypP.NP("materialMeta can't been null");
        }
        this.NP = utC;
        this.lc = context;
        this.oA = i;
        this.bTk = utC.KO();
        String lc = WDI.lc(i);
        this.oIF = lc;
        if (z) {
            this.Zd = new EW(context, utC, lc);
            this.EW = new Mw(context, this, utC, EW(i), this.Zd);
        }
    }

    private List<View> EW(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                linkedList.add(list.get(i));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                linkedList.add(list2.get(i2));
            }
        }
        return linkedList;
    }

    public EW dZO() {
        return this.Zd;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        UtC utC = this.NP;
        if (utC != null && utC.Fs() != null) {
            try {
                return this.NP.Fs().get(str);
            } catch (Throwable th) {
                ypP.EW("TTNativeAdImpl", th.getMessage());
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        UtC utC = this.NP;
        if (utC != null) {
            return utC.Fs();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public PAGNativeAdData getNativeAdData() {
        return new Zd(dZO());
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (!this.seu) {
            MsH.EW(this.NP, d, str, str2);
            this.seu = true;
        }
    }

    public boolean oIF() {
        UtC utC = this.NP;
        if (utC == null || utC.ktR() == 5 || PS.Zd().lc(this.bTk) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        if (viewGroup == null) {
            ypP.NP("container can't been null");
        } else if (list == null) {
            ypP.NP("clickView can't been null");
        } else if (list.size() <= 0) {
            ypP.NP("clickViews size must been more than 1");
        } else {
            EW(viewGroup, null, list, list2, view, new oIF(pAGNativeAdInteractionListener));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void unregisterView() {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (!this.dZO) {
            MsH.EW(this.NP, d);
            this.dZO = true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull PAGViewBinder pAGViewBinder, @NonNull List<View> list, PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        registerViewForInteraction(pAGViewBinder.containerViewGroup, list, list, pAGViewBinder.dislikeView, pAGNativeAdInteractionCallback);
    }

    private String EW(int i) {
        if (i != 1) {
            if (i != 2) {
                return "embeded_ad";
            }
            return "interaction";
        }
        return "banner_ad";
    }

    public void EW(String str) {
        this.oIF = str;
    }

    public void EW(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @NonNull List<View> list2, @Nullable List<View> list3, @Nullable View view, final bTk btk) {
        if (viewGroup == null) {
            ypP.NP("container can't been null");
        } else if (list2 == null) {
            ypP.NP("clickView can't been null");
        } else if (list2.size() <= 0) {
            ypP.NP("clickViews size must been more than 1");
        } else {
            if (oIF()) {
                list3 = EW(list2, list3);
            }
            List<View> list4 = list3;
            if (view != null && btk != null && btk.NP()) {
                view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.EW.NP.dZO.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        final String EW = rHn.EW();
                        TTDelegateActivity.EW(dZO.this.NP, EW, new Zd.EW() { // from class: com.bytedance.sdk.openadsdk.EW.NP.dZO.1.1
                            @Override // com.bytedance.sdk.openadsdk.core.lc.Zd.EW
                            public void EW() {
                                btk.EW();
                                seu.NP().bTk(EW);
                                PAGMediaView EW2 = dZO.this.dZO().EW();
                                if (EW2 != null) {
                                    EW2.close();
                                }
                            }
                        });
                    }
                });
            }
            this.EW.EW(viewGroup, list, list2, list4, view, btk);
            UtC utC = this.NP;
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(viewGroup, this.NP, (utC == null || utC.Ps() != 2) ? null : new oA.EW(this.NP.rkJ()));
        }
    }
}
