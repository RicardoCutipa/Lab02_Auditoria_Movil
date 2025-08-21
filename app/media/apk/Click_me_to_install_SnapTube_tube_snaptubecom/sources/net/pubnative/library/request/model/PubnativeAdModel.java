package net.pubnative.library.request.model;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.util.ProductionEnv;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.pubnative.URLDriller;
import net.pubnative.library.request.PubnativeAsset;
import net.pubnative.library.request.model.api.PubnativeAPIV3AdModel;
import net.pubnative.library.request.model.api.PubnativeAPIV3DataModel;
import net.pubnative.library.tracking.PubnativeImpressionTracker;
import net.pubnative.library.tracking.PubnativeTrackingManager;
import net.pubnative.library.utils.SystemUtils;
import net.pubnative.library.widget.PubnativeWebView;
import o.aa6;
/* loaded from: classes5.dex */
public class PubnativeAdModel implements PubnativeImpressionTracker.Listener, URLDriller.Listener, Serializable {
    private static String TAG = "PubnativeAdModel";
    protected transient Listener mListener = null;
    protected boolean mUseClickLoader = true;
    protected boolean mUseBackgroundClick = true;
    protected PubnativeAPIV3AdModel mData = null;
    protected List<String> mUsedAssets = null;
    private transient PubnativeImpressionTracker mPubnativeAdTracker = null;
    private transient boolean mIsImpressionConfirmed = false;
    private transient View mClickableView = null;
    private transient View mAdView = null;
    private transient RelativeLayout loadingView = null;

    /* loaded from: classes5.dex */
    public interface Listener {
        void onPubnativeAdModelClick(PubnativeAdModel pubnativeAdModel, View view);

        void onPubnativeAdModelImpression(PubnativeAdModel pubnativeAdModel, View view);

        void onPubnativeAdModelOpenOffer(PubnativeAdModel pubnativeAdModel);
    }

    /* loaded from: classes5.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ProductionEnv.v(PubnativeAdModel.TAG, "onClick detected");
            PubnativeAdModel.this.invokeOnClick(view);
            PubnativeAdModel.this.confirmClickBeacons(view);
            PubnativeAdModel pubnativeAdModel = PubnativeAdModel.this;
            if (pubnativeAdModel.mUseBackgroundClick) {
                if (pubnativeAdModel.mUseClickLoader) {
                    pubnativeAdModel.showLoadingView();
                }
                URLDriller uRLDriller = new URLDriller();
                uRLDriller.setUserAgent(SystemUtils.getWebViewUserAgent(view.getContext()));
                uRLDriller.setListener(PubnativeAdModel.this);
                uRLDriller.drill(PubnativeAdModel.this.getClickUrl());
                return;
            }
            pubnativeAdModel.openURL(pubnativeAdModel.getClickUrl());
        }
    }

    public static PubnativeAdModel create(PubnativeAPIV3AdModel pubnativeAPIV3AdModel) {
        PubnativeAdModel pubnativeAdModel = new PubnativeAdModel();
        pubnativeAdModel.mData = pubnativeAPIV3AdModel;
        return pubnativeAdModel;
    }

    private static ComponentName resolveBrowserComponent(Context context, Intent intent) {
        ResolveInfo resolveInfo;
        try {
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            Iterator<ResolveInfo> it2 = queryIntentActivities.iterator();
            while (true) {
                if (it2.hasNext()) {
                    resolveInfo = it2.next();
                    if (resolveInfo.activityInfo.packageName.equals("com.android.chrome")) {
                        break;
                    }
                } else {
                    resolveInfo = null;
                    break;
                }
            }
            if (resolveInfo == null) {
                if (queryIntentActivities.isEmpty()) {
                    resolveInfo = null;
                } else {
                    resolveInfo = queryIntentActivities.get(0);
                }
            }
            if (resolveInfo != null && !TextUtils.isEmpty(resolveInfo.activityInfo.packageName) && !TextUtils.isEmpty(resolveInfo.activityInfo.name)) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                return new ComponentName(activityInfo.packageName, activityInfo.name);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    public void confirmBeacons(String str, View view) {
        String str2 = TAG;
        ProductionEnv.v(str2, "confirmBeacons: " + str);
        PubnativeAPIV3AdModel pubnativeAPIV3AdModel = this.mData;
        if (pubnativeAPIV3AdModel == null) {
            ProductionEnv.w(TAG, "confirmBeacons - Error: ad data not present");
            return;
        }
        List<PubnativeAPIV3DataModel> beacons = pubnativeAPIV3AdModel.getBeacons(str);
        if (beacons != null) {
            for (PubnativeAPIV3DataModel pubnativeAPIV3DataModel : beacons) {
                String url = pubnativeAPIV3DataModel.getURL();
                if (TextUtils.isEmpty(url)) {
                    String stringField = pubnativeAPIV3DataModel.getStringField("js");
                    if (!TextUtils.isEmpty(stringField)) {
                        try {
                            new PubnativeWebView(view.getContext()).loadBeacon(stringField);
                        } catch (Exception e) {
                            String str3 = TAG;
                            ProductionEnv.errorLog(str3, "confirmImpressionBeacons - JS Error: " + e);
                        }
                    }
                } else {
                    PubnativeTrackingManager.track(view.getContext(), url);
                }
            }
        }
    }

    public void confirmClickBeacons(View view) {
        ProductionEnv.v(TAG, "confirmClickBeacons");
        confirmBeacons("click", view);
    }

    public void confirmImpressionBeacons(View view) {
        ProductionEnv.v(TAG, "confirmImpressionBeacons");
        List<String> list = this.mUsedAssets;
        if (list != null) {
            for (String str : list) {
                PubnativeTrackingManager.track(view.getContext(), str);
            }
        }
        confirmBeacons("impression", view);
    }

    public List<aa6> createBeacons(String str) {
        PubnativeAPIV3AdModel pubnativeAPIV3AdModel = this.mData;
        if (pubnativeAPIV3AdModel == null) {
            ProductionEnv.w(TAG, "getBeacons - Error: ad data not present");
        } else {
            List<PubnativeAPIV3DataModel> beacons = pubnativeAPIV3AdModel.getBeacons(str);
            if (beacons != null && beacons.size() > 0) {
                ArrayList arrayList = new ArrayList();
                for (PubnativeAPIV3DataModel pubnativeAPIV3DataModel : beacons) {
                    aa6 aa6Var = new aa6();
                    aa6Var.c = pubnativeAPIV3DataModel.getStringField("js");
                    aa6Var.a = str;
                    aa6Var.b = pubnativeAPIV3DataModel.getURL();
                }
                return arrayList;
            }
        }
        return null;
    }

    public PubnativeAPIV3DataModel getAsset(String str) {
        return getAsset(str, Boolean.TRUE);
    }

    public String getBannerUrl() {
        ProductionEnv.v(TAG, "getBannerUrl");
        PubnativeAPIV3DataModel asset = getAsset("banner");
        if (asset != null) {
            return asset.getURL();
        }
        return null;
    }

    @Deprecated
    public String getBeacon(String str) {
        ProductionEnv.v(TAG, "getBeacon");
        if (TextUtils.isEmpty(str)) {
            ProductionEnv.errorLog(TAG, "getBeacon - Error: beacon type is null or empty");
        } else {
            for (aa6 aa6Var : getBeacons()) {
                if (str.equalsIgnoreCase(aa6Var.a)) {
                    return aa6Var.b;
                }
            }
        }
        return null;
    }

    @Deprecated
    public List<aa6> getBeacons() {
        ProductionEnv.v(TAG, "getBeacons");
        ArrayList arrayList = new ArrayList();
        if (this.mData == null) {
            ProductionEnv.w(TAG, "getBeacons - Error: ad data not present");
        } else {
            arrayList.addAll(createBeacons("impression"));
            arrayList.addAll(createBeacons("click"));
        }
        return arrayList;
    }

    public String getClickUrl() {
        ProductionEnv.v(TAG, "getClickUrl");
        PubnativeAPIV3AdModel pubnativeAPIV3AdModel = this.mData;
        if (pubnativeAPIV3AdModel == null) {
            ProductionEnv.w(TAG, "getClickUrl - Error: ad data not present");
            return null;
        }
        return pubnativeAPIV3AdModel.link;
    }

    public String getCtaText() {
        ProductionEnv.v(TAG, "getCtaText");
        PubnativeAPIV3DataModel asset = getAsset(PubnativeAsset.CALL_TO_ACTION);
        if (asset != null) {
            return asset.getText();
        }
        return null;
    }

    public String getDescription() {
        ProductionEnv.v(TAG, "getDescription");
        PubnativeAPIV3DataModel asset = getAsset(PubnativeAsset.DESCRIPTION);
        if (asset != null) {
            return asset.getText();
        }
        return null;
    }

    public String getIconUrl() {
        ProductionEnv.v(TAG, "getIconUrl");
        PubnativeAPIV3DataModel asset = getAsset("icon");
        if (asset != null) {
            return asset.getURL();
        }
        return null;
    }

    public RelativeLayout getLoadingView() {
        ProductionEnv.v(TAG, "getLoadingView");
        if (this.loadingView == null) {
            RelativeLayout relativeLayout = new RelativeLayout(this.mAdView.getContext());
            this.loadingView = relativeLayout;
            relativeLayout.setGravity(17);
            this.loadingView.setBackgroundColor(Color.argb(77, 0, 0, 0));
            this.loadingView.setClickable(true);
            this.loadingView.addView(new ProgressBar(this.mAdView.getContext()));
        }
        return this.loadingView;
    }

    public PubnativeAPIV3DataModel getMeta(String str) {
        ProductionEnv.v(TAG, "getMeta");
        PubnativeAPIV3AdModel pubnativeAPIV3AdModel = this.mData;
        if (pubnativeAPIV3AdModel == null) {
            ProductionEnv.w(TAG, "getMeta - Error: ad data not present");
            return null;
        }
        return pubnativeAPIV3AdModel.getMeta(str);
    }

    @Deprecated
    public String getPortraitBannerUrl() {
        ProductionEnv.v(TAG, "getPortraitBannerUrl");
        return null;
    }

    public int getRating() {
        Double number;
        ProductionEnv.v(TAG, "getRating");
        PubnativeAPIV3DataModel asset = getAsset("rating");
        if (asset != null && (number = asset.getNumber()) != null) {
            return number.intValue();
        }
        return 0;
    }

    public ViewGroup getRootView() {
        ProductionEnv.v(TAG, "getRootView");
        View view = this.mAdView;
        if (view == null) {
            ProductionEnv.w(TAG, "getRootView - Error: not assigned ad view, cannot retrieve root view");
            return null;
        }
        return (ViewGroup) view.getRootView();
    }

    public String getTitle() {
        ProductionEnv.v(TAG, "getTitle");
        PubnativeAPIV3DataModel asset = getAsset("title");
        if (asset != null) {
            return asset.getText();
        }
        return null;
    }

    @Deprecated
    public String getType() {
        ProductionEnv.v(TAG, "getType");
        if (getAsset(PubnativeAsset.VAST, Boolean.FALSE) != null) {
            return "video";
        }
        return "native";
    }

    public String getVast() {
        ProductionEnv.v(TAG, "getVast");
        PubnativeAPIV3DataModel asset = getAsset(PubnativeAsset.VAST);
        if (asset != null) {
            return asset.getStringField(Format.Fields.TAG);
        }
        return null;
    }

    public void hideLoadingView() {
        ProductionEnv.v(TAG, "hideLoadingView");
        if (getRootView() == null) {
            ProductionEnv.w(TAG, "hideLoadingView - Error: impossible to retrieve root view");
        }
        if (getLoadingView().getParent() != null) {
            ((ViewGroup) getLoadingView().getParent()).removeView(getLoadingView());
        }
    }

    public void invokeOnClick(View view) {
        ProductionEnv.v(TAG, "invokeOnClick");
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onPubnativeAdModelClick(this, view);
        }
    }

    public void invokeOnImpression(View view) {
        ProductionEnv.v(TAG, "invokeOnImpression");
        this.mIsImpressionConfirmed = true;
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onPubnativeAdModelImpression(this, view);
        }
    }

    public void invokeOnOpenOffer() {
        ProductionEnv.v(TAG, "invokeOnOpenOffer");
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onPubnativeAdModelOpenOffer(this);
        }
    }

    @Override // net.pubnative.library.tracking.PubnativeImpressionTracker.Listener
    public void onImpressionDetected(View view) {
        ProductionEnv.v(TAG, "onImpressionDetected");
        confirmImpressionBeacons(view);
        invokeOnImpression(view);
    }

    @Override // net.pubnative.URLDriller.Listener
    public void onURLDrillerFail(String str, Exception exc) {
        String str2 = TAG;
        ProductionEnv.v(str2, "onURLDrillerFail: " + exc);
        openURL(str);
        hideLoadingView();
    }

    @Override // net.pubnative.URLDriller.Listener
    public void onURLDrillerFinish(String str) {
        String str2 = TAG;
        ProductionEnv.v(str2, "onURLDrillerFinish: " + str);
        openURL(str);
        hideLoadingView();
    }

    @Override // net.pubnative.URLDriller.Listener
    public void onURLDrillerRedirect(String str) {
        String str2 = TAG;
        ProductionEnv.v(str2, "onURLDrillerRedirect: " + str);
    }

    @Override // net.pubnative.URLDriller.Listener
    public void onURLDrillerStart(String str) {
        String str2 = TAG;
        ProductionEnv.v(str2, "onURLDrillerStart: " + str);
    }

    public void openURL(String str) {
        String str2 = TAG;
        ProductionEnv.v(str2, "openURL: " + str);
        if (TextUtils.isEmpty(str)) {
            String str3 = TAG;
            ProductionEnv.w(str3, "Error: ending URL cannot be opened - " + str);
        } else if (this.mClickableView == null) {
            ProductionEnv.w(TAG, "Error: clickable view not set");
        } else {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                ComponentName resolveBrowserComponent = resolveBrowserComponent(this.mClickableView.getContext(), intent);
                if (resolveBrowserComponent != null) {
                    intent.setComponent(resolveBrowserComponent);
                }
                this.mClickableView.getContext().startActivity(intent);
                invokeOnOpenOffer();
            } catch (Exception e) {
                String str4 = TAG;
                ProductionEnv.w(str4, "openURL: Error - " + e.getMessage());
            }
        }
    }

    public void prepareStartTracking() {
        ProductionEnv.v(TAG, "prepareStartTracking");
        PubnativeImpressionTracker pubnativeImpressionTracker = this.mPubnativeAdTracker;
        if (pubnativeImpressionTracker != null) {
            pubnativeImpressionTracker.prepareStartTracking();
        }
        View view = this.mClickableView;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public void recordAsset(String str) {
        ProductionEnv.v(TAG, "recordAsset");
        if (!TextUtils.isEmpty(str)) {
            if (this.mUsedAssets == null) {
                this.mUsedAssets = new ArrayList();
            }
            if (!this.mUsedAssets.contains(str)) {
                this.mUsedAssets.add(str);
            }
        }
    }

    public void setUseBackgroundClick(boolean z) {
        ProductionEnv.v(TAG, "setUseBackgroundClick");
        this.mUseBackgroundClick = z;
    }

    public void setUseClickLoader(boolean z) {
        ProductionEnv.v(TAG, "setUseClickLoader");
        this.mUseClickLoader = z;
    }

    public void showLoadingView() {
        ProductionEnv.v(TAG, "showLoadingView");
        if (getRootView() == null) {
            ProductionEnv.w(TAG, "showLoadingView - Error: impossible to retrieve root view");
            return;
        }
        hideLoadingView();
        getRootView().addView(getLoadingView(), new ViewGroup.LayoutParams(-1, -1));
    }

    public void startTracking(View view, Listener listener) {
        ProductionEnv.v(TAG, "startTracking: both ad view & clickable view are same");
        startTracking(view, view, listener);
    }

    public void stopTracking() {
        ProductionEnv.v(TAG, "stopTracking");
        PubnativeImpressionTracker pubnativeImpressionTracker = this.mPubnativeAdTracker;
        if (pubnativeImpressionTracker != null) {
            pubnativeImpressionTracker.stopTracking();
        }
        View view = this.mClickableView;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public PubnativeAPIV3DataModel getAsset(String str, Boolean bool) {
        ProductionEnv.v(TAG, "getAsset");
        PubnativeAPIV3AdModel pubnativeAPIV3AdModel = this.mData;
        if (pubnativeAPIV3AdModel == null) {
            ProductionEnv.w(TAG, "getAsset - Error: ad data not present");
            return null;
        }
        PubnativeAPIV3DataModel asset = pubnativeAPIV3AdModel.getAsset(str);
        if (asset != null) {
            recordAsset(asset.getTracking());
            return asset;
        }
        return asset;
    }

    public void startTracking(View view, View view2, Listener listener) {
        prepareStartTracking();
        ProductionEnv.v(TAG, "startTracking");
        this.mListener = listener;
        this.mAdView = view;
        this.mClickableView = view2;
        if (view == null) {
            ProductionEnv.w(TAG, "startTracking - ad view is null, cannot start tracking");
        } else if (this.mIsImpressionConfirmed) {
            ProductionEnv.v(TAG, "startTracking - impression is already confirmed, dropping impression tracking");
        } else {
            if (this.mPubnativeAdTracker == null) {
                this.mPubnativeAdTracker = new PubnativeImpressionTracker();
            }
            this.mPubnativeAdTracker.startTracking(this.mAdView, this);
        }
        if (TextUtils.isEmpty(getClickUrl())) {
            ProductionEnv.w(TAG, "startTracking - Error: click url is empty, clicks won't be tracked");
            return;
        }
        View view3 = this.mClickableView;
        if (view3 == null) {
            ProductionEnv.w(TAG, "startTracking - Error: click view is null, clicks won't be tracked");
        } else {
            view3.setOnClickListener(new a());
        }
    }
}
