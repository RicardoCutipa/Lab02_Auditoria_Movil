package net.pubnative.library.tracking;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
import net.pubnative.library.network.PubnativeHttpRequest;
import net.pubnative.library.tracking.model.PubnativeTrackingURLModel;
import o.b03;
/* loaded from: classes5.dex */
public class PubnativeTrackingManager {
    private static final long ITEM_VALIDITY_TIME = 1800000;
    protected static final String SHARED_FAILED_LIST = "failed";
    protected static final String SHARED_PENDING_LIST = "pending";
    private static final String SHARED_PREFERENCES = "net.pubnative.library.tracking.PubnativeTrackingManager";
    private static final String TAG = "PubnativeTrackingManager";
    private static boolean sIsTracking = false;

    /* loaded from: classes5.dex */
    public class a implements PubnativeHttpRequest.Listener {
        public final /* synthetic */ Context a;
        public final /* synthetic */ PubnativeTrackingURLModel b;

        public a(Context context, PubnativeTrackingURLModel pubnativeTrackingURLModel) {
            this.a = context;
            this.b = pubnativeTrackingURLModel;
        }

        @Override // net.pubnative.library.network.PubnativeHttpRequest.Listener
        public void onPubnativeHttpRequestFail(PubnativeHttpRequest pubnativeHttpRequest, Exception exc) {
            String str = PubnativeTrackingManager.TAG;
            ProductionEnv.errorLog(str, "onPubnativeHttpRequestFail: " + exc);
            PubnativeTrackingManager.enqueueItem(this.a, "failed", this.b);
            boolean unused = PubnativeTrackingManager.sIsTracking = false;
            PubnativeTrackingManager.trackNextItem(this.a);
        }

        @Override // net.pubnative.library.network.PubnativeHttpRequest.Listener
        public void onPubnativeHttpRequestFinish(PubnativeHttpRequest pubnativeHttpRequest, String str) {
            String str2 = PubnativeTrackingManager.TAG;
            ProductionEnv.v(str2, "onPubnativeHttpRequestFinish" + str);
            boolean unused = PubnativeTrackingManager.sIsTracking = false;
            PubnativeTrackingManager.trackNextItem(this.a);
        }

        @Override // net.pubnative.library.network.PubnativeHttpRequest.Listener
        public void onPubnativeHttpRequestStart(PubnativeHttpRequest pubnativeHttpRequest) {
            ProductionEnv.v(PubnativeTrackingManager.TAG, "onPubnativeHttpRequestStart");
        }
    }

    public static PubnativeTrackingURLModel dequeueItem(Context context, String str) {
        String str2 = TAG;
        ProductionEnv.v(str2, "dequeueItem: " + str);
        List<PubnativeTrackingURLModel> list = getList(context, str);
        if (list.size() > 0) {
            PubnativeTrackingURLModel pubnativeTrackingURLModel = list.get(0);
            list.remove(0);
            setList(context, str, list);
            return pubnativeTrackingURLModel;
        }
        return null;
    }

    public static void enqueueFailedList(Context context) {
        ProductionEnv.v(TAG, "enqueueFailedList");
        List<PubnativeTrackingURLModel> list = getList(context, "failed");
        List<PubnativeTrackingURLModel> list2 = getList(context, "pending");
        list2.addAll(list);
        setList(context, "pending", list2);
        list.clear();
        setList(context, "failed", list);
    }

    public static void enqueueItem(Context context, String str, PubnativeTrackingURLModel pubnativeTrackingURLModel) {
        String str2 = TAG;
        ProductionEnv.v(str2, "enqueueItem: " + str);
        List<PubnativeTrackingURLModel> list = getList(context, str);
        list.add(pubnativeTrackingURLModel);
        setList(context, str, list);
    }

    public static List<PubnativeTrackingURLModel> getList(Context context, String str) {
        String str2 = TAG;
        ProductionEnv.v(str2, "getList: " + str);
        String string = getSharedPreferences(context).getString(str, null);
        if (string == null) {
            return new ArrayList();
        }
        return (List) new b03().l(string, new TypeToken<List<PubnativeTrackingURLModel>>() { // from class: net.pubnative.library.tracking.PubnativeTrackingManager.2
        }.getType());
    }

    public static SharedPreferences getSharedPreferences(Context context) {
        ProductionEnv.v(TAG, "getSharedPreferences");
        return context.getSharedPreferences(SHARED_PREFERENCES, 0);
    }

    public static void setList(Context context, String str, List<PubnativeTrackingURLModel> list) {
        String str2 = TAG;
        ProductionEnv.v(str2, "setList: " + str);
        SharedPreferences.Editor edit = getSharedPreferences(context).edit();
        if (list == null) {
            edit.remove(str);
        } else {
            edit.putString(str, new b03().x(list));
        }
        edit.apply();
    }

    public static synchronized void track(Context context, String str) {
        synchronized (PubnativeTrackingManager.class) {
            try {
                String str2 = TAG;
                ProductionEnv.v(str2, "track");
                if (context == null) {
                    ProductionEnv.errorLog(str2, "track - ERROR: Context parameter is null");
                } else if (TextUtils.isEmpty(str)) {
                    ProductionEnv.errorLog(str2, "track - ERROR: url parameter is null");
                } else {
                    enqueueFailedList(context);
                    PubnativeTrackingURLModel pubnativeTrackingURLModel = new PubnativeTrackingURLModel();
                    pubnativeTrackingURLModel.url = str;
                    pubnativeTrackingURLModel.startTimestamp = System.currentTimeMillis();
                    enqueueItem(context, "pending", pubnativeTrackingURLModel);
                    trackNextItem(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized void trackNextItem(Context context) {
        synchronized (PubnativeTrackingManager.class) {
            try {
                String str = TAG;
                ProductionEnv.v(str, "trackNextItem");
                if (sIsTracking) {
                    ProductionEnv.w(str, "trackNextItem - Currently tracking, dropping the call, will be resumed soon");
                } else {
                    sIsTracking = true;
                    PubnativeTrackingURLModel dequeueItem = dequeueItem(context, "pending");
                    if (dequeueItem == null) {
                        ProductionEnv.v(str, "trackNextItem - tracking finished, no more items to track");
                        sIsTracking = false;
                    } else if (dequeueItem.startTimestamp + ITEM_VALIDITY_TIME < System.currentTimeMillis()) {
                        ProductionEnv.v(str, "trackNextItem - discarding item");
                        sIsTracking = false;
                        trackNextItem(context);
                    } else {
                        new PubnativeHttpRequest().start(context, dequeueItem.url, new a(context, dequeueItem));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
