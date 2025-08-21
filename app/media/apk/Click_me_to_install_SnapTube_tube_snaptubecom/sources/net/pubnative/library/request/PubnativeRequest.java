package net.pubnative.library.request;

import android.content.Context;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.pubnative.AdvertisingIdClient;
import net.pubnative.library.network.PubnativeHttpRequest;
import net.pubnative.library.request.model.PubnativeAdModel;
import net.pubnative.library.request.model.api.PubnativeAPIV3AdModel;
import net.pubnative.library.request.model.api.PubnativeAPIV3ResponseModel;
import net.pubnative.library.utils.Crypto;
import net.pubnative.library.utils.SystemUtils;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.b03;
/* loaded from: classes5.dex */
public class PubnativeRequest implements PubnativeHttpRequest.Listener, AdvertisingIdClient.Listener {
    protected static final String BASE_URL = "http://api.pubnative.net/api/v3/native";
    private static String TAG = "PubnativeRequest";
    protected Context mContext = null;
    protected Map<String, String> mRequestParameters = new HashMap();
    protected Listener mListener = null;
    protected PubnativeHttpRequest mRequest = null;
    protected boolean mIsRunning = false;

    @Deprecated
    /* loaded from: classes5.dex */
    public enum Endpoint {
        NATIVE
    }

    /* loaded from: classes5.dex */
    public interface Listener {
        void onPubnativeRequestFailed(PubnativeRequest pubnativeRequest, Exception exc);

        void onPubnativeRequestSuccess(PubnativeRequest pubnativeRequest, List<PubnativeAdModel> list);
    }

    /* loaded from: classes5.dex */
    public interface Parameters {
        public static final String AD_COUNT = "adcount";
        public static final String AGE = "age";
        public static final String ANDROID_ADVERTISER_ID = "gid";
        public static final String ANDROID_ADVERTISER_ID_MD5 = "gidmd5";
        public static final String ANDROID_ADVERTISER_ID_SHA1 = "gidsha1";
        public static final String APP_TOKEN = "apptoken";
        public static final String APP_VERSION = "appver";
        public static final String ASSET_FIELDS = "af";
        public static final String DEVICE_MODEL = "devicemodel";
        public static final String GENDER = "gender";
        public static final String KEYWORDS = "keywords";
        public static final String LAT = "lat";
        public static final String LOCALE = "locale";
        public static final String LONG = "long";
        public static final String META_FIELDS = "mf";
        public static final String NO_USER_ID = "dnt";
        public static final String OS = "os";
        public static final String OS_VERSION = "osver";
        public static final String TEST = "test";
        public static final String VIDEO = "video";
        public static final String ZONE_ID = "zoneid";
    }

    public String getRequestURL() {
        ProductionEnv.v(TAG, "getRequestURL");
        Uri.Builder buildUpon = Uri.parse(BASE_URL).buildUpon();
        for (String str : this.mRequestParameters.keySet()) {
            String str2 = this.mRequestParameters.get(str);
            if (str != null && str2 != null) {
                buildUpon.appendQueryParameter(str, str2);
            }
        }
        return buildUpon.build().toString();
    }

    public void invokeOnFail(Exception exc) {
        String str = TAG;
        ProductionEnv.v(str, "invokeOnFail: " + exc);
        this.mIsRunning = false;
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onPubnativeRequestFailed(this, exc);
        }
    }

    public void invokeOnSuccess(List<PubnativeAdModel> list) {
        ProductionEnv.v(TAG, "invokeOnSuccess");
        this.mIsRunning = false;
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onPubnativeRequestSuccess(this, list);
        }
    }

    @Override // net.pubnative.AdvertisingIdClient.Listener
    public void onAdvertisingIdClientFail(Exception exc) {
        ProductionEnv.v(TAG, "onAdvertisingIdClientFail");
        this.mRequestParameters.put(Parameters.NO_USER_ID, "1");
        sendNetworkRequest();
    }

    @Override // net.pubnative.AdvertisingIdClient.Listener
    public void onAdvertisingIdClientFinish(AdvertisingIdClient.AdInfo adInfo) {
        ProductionEnv.v(TAG, "onAdvertisingIdClientFinish");
        if (adInfo != null && !adInfo.isLimitAdTrackingEnabled()) {
            String id = adInfo.getId();
            this.mRequestParameters.put(Parameters.ANDROID_ADVERTISER_ID, id);
            this.mRequestParameters.put(Parameters.ANDROID_ADVERTISER_ID_SHA1, Crypto.sha1(id));
            this.mRequestParameters.put(Parameters.ANDROID_ADVERTISER_ID_MD5, Crypto.md5(id));
        } else {
            this.mRequestParameters.put(Parameters.NO_USER_ID, "1");
        }
        sendNetworkRequest();
    }

    @Override // net.pubnative.library.network.PubnativeHttpRequest.Listener
    public void onPubnativeHttpRequestFail(PubnativeHttpRequest pubnativeHttpRequest, Exception exc) {
        String str = TAG;
        ProductionEnv.v(str, "onPubnativeHttpRequestFail: " + exc);
        invokeOnFail(exc);
    }

    @Override // net.pubnative.library.network.PubnativeHttpRequest.Listener
    public void onPubnativeHttpRequestFinish(PubnativeHttpRequest pubnativeHttpRequest, String str) {
        ProductionEnv.v(TAG, "onPubnativeHttpRequestFinish");
        try {
            PubnativeAPIV3ResponseModel pubnativeAPIV3ResponseModel = (PubnativeAPIV3ResponseModel) new b03().k(str, PubnativeAPIV3ResponseModel.class);
            if (pubnativeAPIV3ResponseModel == null) {
                invokeOnFail(new Exception("PubnativeRequest - Error: Response JSON error"));
            } else if ("ok".equals(pubnativeAPIV3ResponseModel.status)) {
                List<PubnativeAPIV3AdModel> list = pubnativeAPIV3ResponseModel.ads;
                ArrayList arrayList = null;
                if (list != null) {
                    for (PubnativeAPIV3AdModel pubnativeAPIV3AdModel : list) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(PubnativeAdModel.create(pubnativeAPIV3AdModel));
                    }
                }
                invokeOnSuccess(arrayList);
            } else {
                invokeOnFail(new Exception("PubnativeRequest - Error: Server error: " + pubnativeAPIV3ResponseModel.error_message));
            }
        } catch (Exception e) {
            invokeOnFail(e);
        }
    }

    @Override // net.pubnative.library.network.PubnativeHttpRequest.Listener
    public void onPubnativeHttpRequestStart(PubnativeHttpRequest pubnativeHttpRequest) {
        ProductionEnv.v(TAG, "onPubnativeHttpRequestStart");
    }

    public void sendNetworkRequest() {
        ProductionEnv.v(TAG, "sendNetworkRequest");
        String requestURL = getRequestURL();
        if (requestURL == null) {
            invokeOnFail(new Exception("PubnativeRequest - Error: invalid request URL"));
            return;
        }
        PubnativeHttpRequest pubnativeHttpRequest = new PubnativeHttpRequest();
        this.mRequest = pubnativeHttpRequest;
        pubnativeHttpRequest.start(this.mContext, requestURL, this);
    }

    public void setDefaultParameters() {
        Location lastLocation;
        ProductionEnv.v(TAG, "setDefaultParameters");
        if (!this.mRequestParameters.containsKey("os")) {
            this.mRequestParameters.put("os", "android");
        }
        if (!this.mRequestParameters.containsKey("devicemodel")) {
            this.mRequestParameters.put("devicemodel", Build.MODEL);
        }
        if (!this.mRequestParameters.containsKey("osver")) {
            this.mRequestParameters.put("osver", Build.VERSION.RELEASE);
        }
        if (!this.mRequestParameters.containsKey("locale")) {
            this.mRequestParameters.put("locale", Locale.getDefault().getLanguage());
        }
        if (!this.mRequestParameters.containsKey(Parameters.LAT) && !this.mRequestParameters.containsKey(Parameters.LONG) && (lastLocation = SystemUtils.getLastLocation(this.mContext)) != null) {
            this.mRequestParameters.put(Parameters.LAT, String.valueOf(lastLocation.getLatitude()));
            this.mRequestParameters.put(Parameters.LONG, String.valueOf(lastLocation.getLongitude()));
        }
        if (!this.mRequestParameters.containsKey(Parameters.ASSET_FIELDS)) {
            setParameterArray(Parameters.ASSET_FIELDS, new String[]{"title", PubnativeAsset.DESCRIPTION, "icon", "banner", PubnativeAsset.CALL_TO_ACTION, "rating"});
        }
    }

    public void setParameter(String str, String str2) {
        String str3 = TAG;
        ProductionEnv.v(str3, "setParameter: " + str + " : " + str2);
        if (TextUtils.isEmpty(str)) {
            ProductionEnv.errorLog(TAG, "Invalid key passed for parameter");
        } else if (TextUtils.isEmpty(str2)) {
            this.mRequestParameters.remove(str);
        } else {
            this.mRequestParameters.put(str, str2);
        }
    }

    public void setParameterArray(String str, String[] strArr) {
        String str2 = TAG;
        ProductionEnv.v(str2, "setParameter: " + str + " : " + strArr);
        if (TextUtils.isEmpty(str)) {
            ProductionEnv.errorLog(TAG, "Invalid key passed for parameter");
        } else if (strArr == null) {
            this.mRequestParameters.remove(str);
        } else {
            this.mRequestParameters.put(str, TextUtils.join(RequestTimeModel.DELIMITER, strArr));
        }
    }

    public void setTestMode(boolean z) {
        String str;
        ProductionEnv.v(TAG, "setTestMode");
        if (z) {
            str = "1";
        } else {
            str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        setParameter(Parameters.TEST, str);
    }

    public void setTimeout(int i) {
        ProductionEnv.v(TAG, "setTimeout");
        PubnativeHttpRequest.setConnectionTimeout(i);
    }

    @Deprecated
    public void start(Context context, Endpoint endpoint, Listener listener) {
        ProductionEnv.v(TAG, "start");
        start(context, listener);
    }

    public void start(Context context, Listener listener) {
        ProductionEnv.v(TAG, "start");
        if (listener == null) {
            ProductionEnv.errorLog(TAG, "start - Request started without listener, dropping call");
            return;
        }
        this.mListener = listener;
        if (context == null) {
            invokeOnFail(new IllegalArgumentException("PubnativeRequest - Error: context is null"));
        } else if (this.mIsRunning) {
            ProductionEnv.w(TAG, "PubnativeRequest - this request is already running, dropping the call");
        } else {
            this.mIsRunning = true;
            this.mContext = context;
            setDefaultParameters();
            if (!this.mRequestParameters.containsKey(Parameters.ANDROID_ADVERTISER_ID)) {
                AdvertisingIdClient.getAdvertisingId(this.mContext, this);
            } else {
                sendNetworkRequest();
            }
        }
    }
}
