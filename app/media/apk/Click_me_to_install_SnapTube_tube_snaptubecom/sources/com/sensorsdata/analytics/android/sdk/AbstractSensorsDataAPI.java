package com.sensorsdata.analytics.android.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.aop.push.PushLifecycleCallbacks;
import com.sensorsdata.analytics.android.sdk.autotrack.ActivityLifecycleCallbacks;
import com.sensorsdata.analytics.android.sdk.autotrack.ActivityPageLeaveCallbacks;
import com.sensorsdata.analytics.android.sdk.autotrack.FragmentPageLeaveCallbacks;
import com.sensorsdata.analytics.android.sdk.autotrack.FragmentViewScreenCallbacks;
import com.sensorsdata.analytics.android.sdk.autotrack.aop.FragmentTrackHelper;
import com.sensorsdata.analytics.android.sdk.core.SAModuleManager;
import com.sensorsdata.analytics.android.sdk.core.mediator.ModuleConstants;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbAdapter;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFirstDay;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFirstStart;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentLoader;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentSuperProperties;
import com.sensorsdata.analytics.android.sdk.encrypt.SensorsDataEncrypt;
import com.sensorsdata.analytics.android.sdk.exceptions.InvalidDataException;
import com.sensorsdata.analytics.android.sdk.internal.api.FragmentAPI;
import com.sensorsdata.analytics.android.sdk.internal.api.IFragmentAPI;
import com.sensorsdata.analytics.android.sdk.internal.beans.EventTimer;
import com.sensorsdata.analytics.android.sdk.internal.beans.EventType;
import com.sensorsdata.analytics.android.sdk.internal.rpc.SensorsDataContentObserver;
import com.sensorsdata.analytics.android.sdk.listener.SAEventListener;
import com.sensorsdata.analytics.android.sdk.listener.SAFunctionListener;
import com.sensorsdata.analytics.android.sdk.listener.SAJSListener;
import com.sensorsdata.analytics.android.sdk.monitor.SensorsDataLifecycleMonitorManager;
import com.sensorsdata.analytics.android.sdk.monitor.TrackMonitor;
import com.sensorsdata.analytics.android.sdk.plugin.encrypt.SAStoreManager;
import com.sensorsdata.analytics.android.sdk.plugin.property.SAPresetPropertyPlugin;
import com.sensorsdata.analytics.android.sdk.plugin.property.SensorsDataPropertyPluginManager;
import com.sensorsdata.analytics.android.sdk.remote.BaseSensorsDataSDKRemoteManager;
import com.sensorsdata.analytics.android.sdk.remote.SensorsDataRemoteManager;
import com.sensorsdata.analytics.android.sdk.useridentity.UserIdentityAPI;
import com.sensorsdata.analytics.android.sdk.util.AppInfoUtils;
import com.sensorsdata.analytics.android.sdk.util.JSONUtils;
import com.sensorsdata.analytics.android.sdk.util.NetworkUtils;
import com.sensorsdata.analytics.android.sdk.util.SAContextManager;
import com.sensorsdata.analytics.android.sdk.util.SADataHelper;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import com.sensorsdata.analytics.android.sdk.util.TimeUtils;
import com.sensorsdata.analytics.android.sdk.visual.SAVisual;
import com.sensorsdata.analytics.android.sdk.visual.model.ViewNode;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class AbstractSensorsDataAPI implements ISensorsDataAPI {
    protected static final String TAG = "SA.SensorsDataAPI";
    static final String VERSION = "6.4.2";
    protected static SensorsDataGPSLocation mGPSLocation;
    protected static SAConfigOptions mSAConfigOptions;
    private boolean isTrackEventWithPluginVersion;
    protected ActivityLifecycleCallbacks mActivityLifecycleCallbacks;
    protected boolean mAutoTrack;
    protected List<Integer> mAutoTrackIgnoredActivities;
    protected boolean mClearReferrerWhenAppEnd;
    protected final Context mContext;
    protected String mCookie;
    protected String mCurrentScreenTitle;
    protected SensorsDataAPI.DebugMode mDebugMode;
    protected boolean mDisableDefaultRemoteConfig;
    protected boolean mDisableTrackDeviceId;
    protected SensorsDataDynamicSuperProperties mDynamicSuperPropertiesCallBack;
    protected boolean mEnableNetworkRequest;
    protected final PersistentFirstDay mFirstDay;
    protected final PersistentFirstStart mFirstStart;
    protected IFragmentAPI mFragmentAPI;
    protected List<Integer> mHeatMapActivities;
    protected List<Class> mIgnoredViewTypeList;
    protected JSONObject mLastScreenTrackProperties;
    protected String mLastScreenUrl;
    protected final Object mLoginIdLock;
    protected AnalyticsMessages mMessages;
    protected SensorsDataScreenOrientationDetector mOrientationDetector;
    protected String mOriginServerUrl;
    protected String mReferrerScreenTitle;
    BaseSensorsDataSDKRemoteManager mRemoteManager;
    protected SAContextManager mSAContextManager;
    private CopyOnWriteArrayList<SAJSListener> mSAJSListeners;
    protected boolean mSDKConfigInit;
    SensorsDataEncrypt mSensorsDataEncrypt;
    protected String mServerUrl;
    protected int mSessionTime;
    protected SAStoreManager mStoreManager;
    protected final PersistentSuperProperties mSuperProperties;
    protected SensorsDataTrackEventCallBack mTrackEventCallBack;
    protected TrackTaskManager mTrackTaskManager;
    protected TrackTaskManagerThread mTrackTaskManagerThread;
    protected final Map<String, EventTimer> mTrackTimer;
    protected UserIdentityAPI mUserIdentityAPI;
    protected List<Integer> mVisualizedAutoTrackActivities;
    protected static final Map<Context, SensorsDataAPI> sInstanceMap = new HashMap();
    static boolean mIsMainProcess = false;
    static boolean SHOW_DEBUG_INFO_VIEW = true;

    public AbstractSensorsDataAPI(Context context, SAConfigOptions sAConfigOptions, SensorsDataAPI.DebugMode debugMode) {
        this.mLoginIdLock = new Object();
        this.mIgnoredViewTypeList = new ArrayList();
        this.mDebugMode = SensorsDataAPI.DebugMode.DEBUG_OFF;
        this.mEnableNetworkRequest = true;
        this.mClearReferrerWhenAppEnd = false;
        this.mDisableDefaultRemoteConfig = false;
        this.mDisableTrackDeviceId = false;
        this.mSessionTime = 30000;
        this.isTrackEventWithPluginVersion = false;
        this.mContext = context;
        setDebugMode(debugMode);
        String packageName = context.getApplicationContext().getPackageName();
        this.mAutoTrackIgnoredActivities = new ArrayList();
        this.mHeatMapActivities = new ArrayList();
        this.mVisualizedAutoTrackActivities = new ArrayList();
        PersistentLoader.initLoader(context);
        this.mSuperProperties = (PersistentSuperProperties) PersistentLoader.loadPersistent(DbParams.PersistentName.SUPER_PROPERTIES);
        this.mFirstStart = (PersistentFirstStart) PersistentLoader.loadPersistent(DbParams.PersistentName.FIRST_START);
        PersistentFirstDay persistentFirstDay = (PersistentFirstDay) PersistentLoader.loadPersistent(DbParams.PersistentName.FIRST_DAY);
        this.mFirstDay = persistentFirstDay;
        this.mTrackTimer = new HashMap();
        this.mFragmentAPI = new FragmentAPI();
        mSAConfigOptions = sAConfigOptions.m51clone();
        SAStoreManager sAStoreManager = SAStoreManager.getInstance();
        this.mStoreManager = sAStoreManager;
        sAStoreManager.registerPlugins(mSAConfigOptions.getStorePlugins(), context);
        this.mStoreManager.upgrade();
        this.mTrackTaskManager = TrackTaskManager.getInstance();
        this.mTrackTaskManagerThread = new TrackTaskManagerThread();
        new Thread(this.mTrackTaskManagerThread, ThreadNameConstants.THREAD_TASK_QUEUE).start();
        SensorsDataExceptionHandler.init();
        initSAConfig(mSAConfigOptions.mServerUrl, packageName);
        this.mSAContextManager = new SAContextManager(context);
        SAModuleManager.getInstance().installService(context, mSAConfigOptions);
        SensorsDataAPI sensorsDataAPI = (SensorsDataAPI) this;
        this.mMessages = AnalyticsMessages.getInstance(context, sensorsDataAPI);
        SensorsDataRemoteManager sensorsDataRemoteManager = new SensorsDataRemoteManager(sensorsDataAPI);
        this.mRemoteManager = sensorsDataRemoteManager;
        sensorsDataRemoteManager.applySDKConfigFromCache();
        this.mUserIdentityAPI = new UserIdentityAPI(this.mSAContextManager);
        registerLifecycleCallbacks();
        registerObserver();
        if (!mSAConfigOptions.isDisableSDK()) {
            delayInitTask();
        }
        if (SALog.isLogEnabled()) {
            SALog.i(TAG, String.format(TimeUtils.SDK_LOCALE, "Initialized the instance of Sensors Analytics SDK with server url '%s', flush interval %d ms, debugMode: %s", this.mServerUrl, Integer.valueOf(mSAConfigOptions.mFlushInterval), debugMode));
        }
        SensorsDataUtils.initUniAppStatus();
        if (mIsMainProcess && SAModuleManager.getInstance().hasModuleByName(ModuleConstants.ModuleName.ADVERT_NAME) && persistentFirstDay != null && !TextUtils.isEmpty(persistentFirstDay.get())) {
            SAModuleManager.getInstance().getAdvertModuleService().commitRequestDeferredDeeplink(false);
        }
        registerDefaultPropertiesPlugin();
    }

    private void getCarrier(JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(jSONObject.optString("$carrier"))) {
                String carrier = SensorsDataUtils.getCarrier(this.mContext);
                if (!TextUtils.isEmpty(carrier)) {
                    jSONObject.put("$carrier", carrier);
                }
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    public static SAConfigOptions getConfigOptions() {
        return mSAConfigOptions;
    }

    private JSONArray getPluginVersion() {
        try {
            if (!TextUtils.isEmpty(SensorsDataAPI.ANDROID_PLUGIN_VERSION)) {
                SALog.i(TAG, "android plugin version: " + SensorsDataAPI.ANDROID_PLUGIN_VERSION);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put("android:" + SensorsDataAPI.ANDROID_PLUGIN_VERSION);
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return null;
        }
    }

    private boolean isEnterDb(String str, JSONObject jSONObject) {
        boolean z = true;
        if (this.mTrackEventCallBack != null) {
            SALog.i(TAG, "SDK have set trackEvent callBack");
            try {
                z = this.mTrackEventCallBack.onTrackEvent(str, jSONObject);
            } catch (Exception e) {
                SALog.printStackTrace(e);
            }
            if (z) {
                try {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        Object opt = jSONObject.opt(next);
                        if (opt instanceof Date) {
                            jSONObject.put(next, TimeUtils.formatDate((Date) opt, TimeUtils.SDK_LOCALE));
                        } else {
                            jSONObject.put(next, opt);
                        }
                    }
                } catch (Exception e2) {
                    SALog.printStackTrace(e2);
                }
            }
        }
        return z;
    }

    private static boolean isSDKDisableByLocal() {
        SAConfigOptions sAConfigOptions = mSAConfigOptions;
        if (sAConfigOptions == null) {
            SALog.i(TAG, "SAConfigOptions is null");
            return true;
        }
        return sAConfigOptions.isDisableSDK;
    }

    public static boolean isSDKDisabled() {
        if (!isSDKDisableByLocal() && !isSDKDisabledByRemote()) {
            return false;
        }
        return true;
    }

    private static boolean isSDKDisabledByRemote() {
        boolean isSDKDisabledByRemote = BaseSensorsDataSDKRemoteManager.isSDKDisabledByRemote();
        if (isSDKDisabledByRemote) {
            SALog.i(TAG, "remote config: SDK is disabled");
        }
        return isSDKDisabledByRemote;
    }

    private void mergerDynamicAndSuperProperties(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject superProperties = getSuperProperties();
        if (jSONObject2 == null) {
            jSONObject2 = getDynamicProperty();
        }
        SensorsDataUtils.mergeJSONObject(SensorsDataUtils.mergeSuperJSONObject(jSONObject2, superProperties), jSONObject);
    }

    private void registerDefaultPropertiesPlugin() {
        SensorsDataPropertyPluginManager.getInstance().registerPropertyPlugin(new SAPresetPropertyPlugin(this.mContext, this.mDisableTrackDeviceId, mSAConfigOptions.isDisableDeviceId()));
    }

    private void registerLifecycleCallbacks() {
        try {
            Application application = (Application) this.mContext.getApplicationContext();
            application.registerActivityLifecycleCallbacks(AppStateManager.getInstance());
            this.mActivityLifecycleCallbacks = new ActivityLifecycleCallbacks((SensorsDataAPI) this, this.mFirstStart, this.mFirstDay, this.mContext);
            SensorsDataLifecycleMonitorManager.getInstance().addActivityLifeCallback(this.mActivityLifecycleCallbacks);
            SensorsDataExceptionHandler.addExceptionListener(this.mActivityLifecycleCallbacks);
            FragmentTrackHelper.addFragmentCallbacks(new FragmentViewScreenCallbacks());
            if (mSAConfigOptions.isTrackPageLeave()) {
                ActivityPageLeaveCallbacks activityPageLeaveCallbacks = new ActivityPageLeaveCallbacks(mSAConfigOptions.mIgnorePageLeave);
                SensorsDataLifecycleMonitorManager.getInstance().addActivityLifeCallback(activityPageLeaveCallbacks);
                SensorsDataExceptionHandler.addExceptionListener(activityPageLeaveCallbacks);
                if (mSAConfigOptions.isTrackFragmentPageLeave()) {
                    FragmentPageLeaveCallbacks fragmentPageLeaveCallbacks = new FragmentPageLeaveCallbacks(mSAConfigOptions.mIgnorePageLeave);
                    FragmentTrackHelper.addFragmentCallbacks(fragmentPageLeaveCallbacks);
                    SensorsDataExceptionHandler.addExceptionListener(fragmentPageLeaveCallbacks);
                }
            }
            if (mSAConfigOptions.isEnableTrackPush()) {
                SensorsDataLifecycleMonitorManager.getInstance().addActivityLifeCallback(new PushLifecycleCallbacks());
            }
            application.registerActivityLifecycleCallbacks(SensorsDataLifecycleMonitorManager.getInstance().getCallback());
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    private void registerObserver() {
        SensorsDataContentObserver sensorsDataContentObserver = new SensorsDataContentObserver(this.mUserIdentityAPI);
        ContentResolver contentResolver = this.mContext.getContentResolver();
        contentResolver.registerContentObserver(DbParams.getInstance().getSessionTimeUri(), false, sensorsDataContentObserver);
        contentResolver.registerContentObserver(DbParams.getInstance().getLoginIdUri(), false, sensorsDataContentObserver);
        contentResolver.registerContentObserver(DbParams.getInstance().getDisableSDKUri(), false, sensorsDataContentObserver);
        contentResolver.registerContentObserver(DbParams.getInstance().getEnableSDKUri(), false, sensorsDataContentObserver);
        contentResolver.registerContentObserver(DbParams.getInstance().getUserIdentities(), false, sensorsDataContentObserver);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(43:1|(11:179|180|(3:182|184|185)(1:225)|186|187|188|189|(7:191|(1:193)|194|(1:196)(1:209)|197|(1:199)|200)(2:210|(3:212|(1:214)|215))|201|(2:203|(1:205)(1:207))(1:208)|206)(3:3|(1:5)|6)|(4:166|167|168|(41:170|171|172|9|(1:11)(1:165)|12|(1:16)|17|18|19|20|21|22|(1:24)|25|(1:27)|28|(4:151|152|(1:156)|158)|30|(6:32|(1:34)|35|(3:37|38|39)(1:149)|40|(1:42)(1:143))(1:150)|43|(1:45)(1:142)|46|(1:48)|49|(1:141)(2:55|(1:57))|58|(2:70|(2:72|(1:74)))|75|(2:77|(1:79))|80|(6:82|(3:84|(1:86)|87)(3:136|(1:138)|139)|88|89|90|(2:92|93)(2:95|(2:99|(1:101)(3:102|103|104))))(1:140)|108|109|110|(2:114|(2:117|115))|119|120|(1:122)|124|(2:126|127)(1:128)))|8|9|(0)(0)|12|(2:14|16)|17|18|19|20|21|22|(0)|25|(0)|28|(0)|30|(0)(0)|43|(0)(0)|46|(0)|49|(1:51)|141|58|(7:60|62|64|66|68|70|(0))|75|(0)|80|(0)(0)|108|109|110|(3:112|114|(1:115))|119|120|(0)|124|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x038b, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x038c, code lost:
        com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x039d, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x039e, code lost:
        com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0174, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0175, code lost:
        r9 = r35;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b A[Catch: Exception -> 0x0085, TRY_ENTER, TryCatch #8 {Exception -> 0x0085, blocks: (B:18:0x005b, B:21:0x0067, B:25:0x007b, B:27:0x0081, B:30:0x0087, B:24:0x0078, B:31:0x008b, B:33:0x0093, B:36:0x009f), top: B:227:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x036b A[Catch: Exception -> 0x038b, TryCatch #2 {Exception -> 0x038b, blocks: (B:189:0x0363, B:191:0x036b, B:193:0x0371, B:194:0x037b, B:196:0x0381), top: B:215:0x0363 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0381 A[Catch: Exception -> 0x038b, LOOP:0: B:194:0x037b->B:196:0x0381, LOOP_END, TRY_LEAVE, TryCatch #2 {Exception -> 0x038b, blocks: (B:189:0x0363, B:191:0x036b, B:193:0x0371, B:194:0x037b, B:196:0x0381), top: B:215:0x0363 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0395 A[Catch: Exception -> 0x039d, TRY_LEAVE, TryCatch #7 {Exception -> 0x039d, blocks: (B:200:0x038f, B:202:0x0395), top: B:225:0x038f }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0191 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b A[Catch: Exception -> 0x0085, TryCatch #8 {Exception -> 0x0085, blocks: (B:18:0x005b, B:21:0x0067, B:25:0x007b, B:27:0x0081, B:30:0x0087, B:24:0x0078, B:31:0x008b, B:33:0x0093, B:36:0x009f), top: B:227:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0167 A[Catch: Exception -> 0x0174, TryCatch #6 {Exception -> 0x0174, blocks: (B:78:0x0161, B:80:0x0167, B:83:0x0179, B:85:0x017f, B:86:0x018b, B:96:0x01b0, B:97:0x01b3, B:99:0x01bb, B:101:0x01c1, B:102:0x01c8, B:104:0x01d0, B:95:0x01ad, B:88:0x0191, B:90:0x0199, B:92:0x01a2), top: B:223:0x0161, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017f A[Catch: Exception -> 0x0174, TryCatch #6 {Exception -> 0x0174, blocks: (B:78:0x0161, B:80:0x0167, B:83:0x0179, B:85:0x017f, B:86:0x018b, B:96:0x01b0, B:97:0x01b3, B:99:0x01bb, B:101:0x01c1, B:102:0x01c8, B:104:0x01d0, B:95:0x01ad, B:88:0x0191, B:90:0x0199, B:92:0x01a2), top: B:223:0x0161, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01bb A[Catch: Exception -> 0x0174, TryCatch #6 {Exception -> 0x0174, blocks: (B:78:0x0161, B:80:0x0167, B:83:0x0179, B:85:0x017f, B:86:0x018b, B:96:0x01b0, B:97:0x01b3, B:99:0x01bb, B:101:0x01c1, B:102:0x01c8, B:104:0x01d0, B:95:0x01ad, B:88:0x0191, B:90:0x0199, B:92:0x01a2), top: B:223:0x0161, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void trackEventInternal(com.sensorsdata.analytics.android.sdk.internal.beans.EventType r29, java.lang.String r30, org.json.JSONObject r31, org.json.JSONObject r32, org.json.JSONObject r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, com.sensorsdata.analytics.android.sdk.internal.beans.EventTimer r37) throws org.json.JSONException, com.sensorsdata.analytics.android.sdk.exceptions.InvalidDataException {
        /*
            Method dump skipped, instructions count: 973
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.AbstractSensorsDataAPI.trackEventInternal(com.sensorsdata.analytics.android.sdk.internal.beans.EventType, java.lang.String, org.json.JSONObject, org.json.JSONObject, org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String, com.sensorsdata.analytics.android.sdk.internal.beans.EventTimer):void");
    }

    public boolean _trackEventFromH5(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            String optString = new JSONObject(str).optString("server_url");
            if (TextUtils.isEmpty(optString) || !new ServerUrl(optString).check(new ServerUrl(this.mServerUrl))) {
                return false;
            }
            trackEventFromH5(str);
            return true;
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
        return false;
    }

    public void addEventListener(SAEventListener sAEventListener) {
        this.mSAContextManager.addEventListener(sAEventListener);
    }

    public void addFunctionListener(final SAFunctionListener sAFunctionListener) {
        this.mTrackTaskManager.addTrackEventTask(new Runnable() { // from class: com.sensorsdata.analytics.android.sdk.AbstractSensorsDataAPI.1
            @Override // java.lang.Runnable
            public void run() {
                TrackMonitor.getInstance().addFunctionListener(sAFunctionListener);
            }
        });
    }

    public void addSAJSListener(SAJSListener sAJSListener) {
        try {
            if (this.mSAJSListeners == null) {
                this.mSAJSListeners = new CopyOnWriteArrayList<>();
            }
            if (!this.mSAJSListeners.contains(sAJSListener)) {
                this.mSAJSListeners.add(sAJSListener);
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    public void appBecomeActive() {
        EventTimer value;
        synchronized (this.mTrackTimer) {
            try {
                for (Map.Entry<String, EventTimer> entry : this.mTrackTimer.entrySet()) {
                    if (entry != null && (value = entry.getValue()) != null) {
                        value.setStartTime(SystemClock.elapsedRealtime());
                    }
                }
            } catch (Exception e) {
                SALog.i(TAG, "appBecomeActive error:" + e.getMessage());
            }
        }
    }

    public void appEnterBackground() {
        EventTimer value;
        synchronized (this.mTrackTimer) {
            try {
                for (Map.Entry<String, EventTimer> entry : this.mTrackTimer.entrySet()) {
                    if (entry != null && !"$AppEnd".equals(entry.getKey()) && (value = entry.getValue()) != null && !value.isPaused()) {
                        value.setEventAccumulatedDuration(((value.getEventAccumulatedDuration() + SystemClock.elapsedRealtime()) - value.getStartTime()) - getSessionIntervalTime());
                        value.setStartTime(SystemClock.elapsedRealtime());
                    }
                }
            } catch (Exception e) {
                SALog.i(TAG, "appEnterBackground error:" + e.getMessage());
            }
        }
    }

    public void applySAConfigOptions() {
        if (mSAConfigOptions.mEnableTrackAppCrash) {
            SensorsDataExceptionHandler.enableAppCrash();
        }
        SAConfigOptions sAConfigOptions = mSAConfigOptions;
        if (sAConfigOptions.mAutoTrackEventType != 0) {
            this.mAutoTrack = true;
        }
        if (sAConfigOptions.mInvokeLog) {
            enableLog(sAConfigOptions.mLogEnabled);
        }
        enableTrackScreenOrientation(mSAConfigOptions.mTrackScreenOrientationEnabled);
        SAConfigOptions sAConfigOptions2 = mSAConfigOptions;
        if (!sAConfigOptions2.mVisualizedEnabled && sAConfigOptions2.mVisualizedPropertiesEnabled) {
            SALog.i(TAG, "The VisualizedProperties is enabled, and visualizedEnable is false");
            mSAConfigOptions.enableVisualizedAutoTrack(true);
        }
    }

    public void delayExecution(Activity activity) {
        if (this.mActivityLifecycleCallbacks != null) {
            SensorsDataLifecycleMonitorManager.getInstance().getCallback().onActivityCreated(activity, null);
            SensorsDataLifecycleMonitorManager.getInstance().getCallback().onActivityStarted(activity);
        }
        if (SALog.isLogEnabled()) {
            SALog.i(TAG, "SDK init success by：" + activity.getClass().getName());
        }
    }

    public void delayInitTask() {
        this.mTrackTaskManager.addTrackEventTask(new Runnable() { // from class: com.sensorsdata.analytics.android.sdk.AbstractSensorsDataAPI.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractSensorsDataAPI.this.registerNetworkListener();
                } catch (Exception e) {
                    SALog.printStackTrace(e);
                }
            }
        });
    }

    public void enableAutoTrack(int i) {
        if (i > 0 && i <= 15) {
            try {
                this.mAutoTrack = true;
                SAConfigOptions sAConfigOptions = mSAConfigOptions;
                sAConfigOptions.setAutoTrackEventType(i | sAConfigOptions.mAutoTrackEventType);
            } catch (Exception e) {
                SALog.printStackTrace(e);
            }
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public SensorsDataAPI.DebugMode getDebugMode() {
        return this.mDebugMode;
    }

    public JSONObject getDynamicProperty() {
        JSONObject jSONObject = null;
        try {
            SensorsDataDynamicSuperProperties sensorsDataDynamicSuperProperties = this.mDynamicSuperPropertiesCallBack;
            if (sensorsDataDynamicSuperProperties == null) {
                return null;
            }
            jSONObject = sensorsDataDynamicSuperProperties.getDynamicSuperProperties();
            SADataHelper.assertPropertyTypes(jSONObject);
            return jSONObject;
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return jSONObject;
        }
    }

    public BaseSensorsDataSDKRemoteManager getRemoteManager() {
        return this.mRemoteManager;
    }

    public SAContextManager getSAContextManager() {
        return this.mSAContextManager;
    }

    public SensorsDataEncrypt getSensorsDataEncrypt() {
        return this.mSensorsDataEncrypt;
    }

    public void handleJsMessage(WeakReference<View> weakReference, String str) {
        CopyOnWriteArrayList<SAJSListener> copyOnWriteArrayList = this.mSAJSListeners;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            Iterator<SAJSListener> it2 = this.mSAJSListeners.iterator();
            while (it2.hasNext()) {
                SAJSListener next = it2.next();
                if (next != null) {
                    try {
                        next.onReceiveJSMessage(weakReference, str);
                    } catch (Exception e) {
                        SALog.printStackTrace(e);
                    }
                }
            }
        }
    }

    public void initSAConfig(String str, String str2) {
        boolean z;
        Bundle appInfoBundle = AppInfoUtils.getAppInfoBundle(this.mContext);
        if (mSAConfigOptions == null) {
            this.mSDKConfigInit = false;
            mSAConfigOptions = new SAConfigOptions(str);
        } else {
            this.mSDKConfigInit = true;
        }
        SAConfigOptions sAConfigOptions = mSAConfigOptions;
        if (sAConfigOptions.mEnableEncrypt) {
            this.mSensorsDataEncrypt = new SensorsDataEncrypt(this.mContext, sAConfigOptions.mPersistentSecretKey, sAConfigOptions.getEncryptors());
        }
        DbAdapter.getInstance(this.mContext, str2, this.mSensorsDataEncrypt);
        SAConfigOptions sAConfigOptions2 = mSAConfigOptions;
        if (sAConfigOptions2.mInvokeLog) {
            enableLog(sAConfigOptions2.mLogEnabled);
        } else {
            if (this.mDebugMode != SensorsDataAPI.DebugMode.DEBUG_OFF) {
                z = true;
            } else {
                z = false;
            }
            enableLog(appInfoBundle.getBoolean("com.sensorsdata.analytics.android.EnableLogging", z));
        }
        SALog.setDisableSDK(mSAConfigOptions.isDisableSDK);
        setServerUrl(str);
        if (mSAConfigOptions.mEnableTrackAppCrash) {
            SensorsDataExceptionHandler.enableAppCrash();
        }
        SAConfigOptions sAConfigOptions3 = mSAConfigOptions;
        if (sAConfigOptions3.mFlushInterval == 0) {
            sAConfigOptions3.setFlushInterval(appInfoBundle.getInt("com.sensorsdata.analytics.android.FlushInterval", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS));
        }
        SAConfigOptions sAConfigOptions4 = mSAConfigOptions;
        if (sAConfigOptions4.mFlushBulkSize == 0) {
            sAConfigOptions4.setFlushBulkSize(appInfoBundle.getInt("com.sensorsdata.analytics.android.FlushBulkSize", 100));
        }
        SAConfigOptions sAConfigOptions5 = mSAConfigOptions;
        if (sAConfigOptions5.mMaxCacheSize == 0) {
            sAConfigOptions5.setMaxCacheSize(33554432L);
        }
        this.mAutoTrack = appInfoBundle.getBoolean("com.sensorsdata.analytics.android.AutoTrack", false);
        int i = mSAConfigOptions.mAutoTrackEventType;
        if (i != 0) {
            enableAutoTrack(i);
            this.mAutoTrack = true;
        }
        SAConfigOptions sAConfigOptions6 = mSAConfigOptions;
        if (!sAConfigOptions6.mInvokeHeatMapEnabled) {
            sAConfigOptions6.mHeatMapEnabled = appInfoBundle.getBoolean("com.sensorsdata.analytics.android.HeatMap", false);
        }
        SAConfigOptions sAConfigOptions7 = mSAConfigOptions;
        if (!sAConfigOptions7.mInvokeVisualizedEnabled) {
            sAConfigOptions7.mVisualizedEnabled = appInfoBundle.getBoolean("com.sensorsdata.analytics.android.VisualizedAutoTrack", false);
        }
        enableTrackScreenOrientation(mSAConfigOptions.mTrackScreenOrientationEnabled);
        SHOW_DEBUG_INFO_VIEW = appInfoBundle.getBoolean("com.sensorsdata.analytics.android.ShowDebugInfoView", true);
        this.mDisableDefaultRemoteConfig = appInfoBundle.getBoolean("com.sensorsdata.analytics.android.DisableDefaultRemoteConfig", false);
        mIsMainProcess = AppInfoUtils.isMainProcess(this.mContext, appInfoBundle);
        this.mDisableTrackDeviceId = appInfoBundle.getBoolean("com.sensorsdata.analytics.android.DisableTrackDeviceId", false);
    }

    public boolean isDisableDefaultRemoteConfig() {
        return this.mDisableDefaultRemoteConfig;
    }

    public boolean isFirstDay(long j) {
        String str = this.mFirstDay.get();
        if (str == null) {
            return true;
        }
        try {
            return str.equals(TimeUtils.formatTime(j, TimeUtils.YYYY_MM_DD));
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return true;
        }
    }

    public void registerNetworkListener() {
        this.mTrackTaskManager.addTrackEventTask(new Runnable() { // from class: com.sensorsdata.analytics.android.sdk.AbstractSensorsDataAPI.4
            @Override // java.lang.Runnable
            public void run() {
                NetworkUtils.registerNetworkListener(AbstractSensorsDataAPI.this.mContext);
            }
        });
    }

    public void removeEventListener(SAEventListener sAEventListener) {
        this.mSAContextManager.removeEventListener(sAEventListener);
    }

    public void removeFunctionListener(final SAFunctionListener sAFunctionListener) {
        try {
            this.mTrackTaskManager.addTrackEventTask(new Runnable() { // from class: com.sensorsdata.analytics.android.sdk.AbstractSensorsDataAPI.2
                @Override // java.lang.Runnable
                public void run() {
                    TrackMonitor.getInstance().removeFunctionListener(sAFunctionListener);
                }
            });
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    public void removeSAJSListener(SAJSListener sAJSListener) {
        try {
            CopyOnWriteArrayList<SAJSListener> copyOnWriteArrayList = this.mSAJSListeners;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.contains(sAJSListener)) {
                this.mSAJSListeners.remove(sAJSListener);
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    public void setDebugMode(SensorsDataAPI.DebugMode debugMode) {
        this.mDebugMode = debugMode;
        if (debugMode == SensorsDataAPI.DebugMode.DEBUG_OFF) {
            enableLog(false);
            SALog.setDebug(false);
            this.mServerUrl = this.mOriginServerUrl;
            return;
        }
        enableLog(true);
        SALog.setDebug(true);
        setServerUrl(this.mOriginServerUrl);
    }

    public void setRemoteManager(BaseSensorsDataSDKRemoteManager baseSensorsDataSDKRemoteManager) {
        this.mRemoteManager = baseSensorsDataSDKRemoteManager;
    }

    public void trackAutoEvent(String str, JSONObject jSONObject) {
        trackAutoEvent(str, jSONObject, null);
    }

    public void trackEvent(EventType eventType, String str, JSONObject jSONObject, String str2) {
        trackEvent(eventType, str, jSONObject, null, getDistinctId(), getLoginId(), str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x021b A[Catch: Exception -> 0x0034, TryCatch #6 {Exception -> 0x0034, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x002a, B:14:0x0050, B:16:0x0070, B:18:0x007b, B:19:0x0080, B:21:0x0088, B:23:0x0099, B:25:0x00a1, B:26:0x00ac, B:28:0x00bd, B:29:0x00c1, B:31:0x00c7, B:33:0x00d3, B:35:0x00db, B:38:0x00e4, B:39:0x00ec, B:41:0x00f2, B:43:0x0118, B:44:0x0121, B:46:0x012d, B:47:0x013c, B:49:0x0144, B:50:0x0149, B:52:0x0151, B:53:0x0156, B:55:0x015e, B:56:0x0163, B:58:0x016b, B:59:0x017b, B:61:0x0183, B:62:0x0193, B:74:0x01b7, B:72:0x01b3, B:75:0x01bc, B:77:0x01c2, B:82:0x01d1, B:84:0x01d7, B:86:0x01ee, B:88:0x01f2, B:90:0x01fa, B:92:0x0200, B:97:0x020c, B:81:0x01ce, B:98:0x020f, B:100:0x021b, B:101:0x021d, B:113:0x0256, B:115:0x0260, B:116:0x0269, B:118:0x0271, B:120:0x027c, B:10:0x0037, B:12:0x0041, B:13:0x0049, B:102:0x021e, B:104:0x0226, B:106:0x0231, B:109:0x0252, B:78:0x01c5, B:94:0x0203), top: B:135:0x0000, inners: #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0256 A[Catch: Exception -> 0x0034, TryCatch #6 {Exception -> 0x0034, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x002a, B:14:0x0050, B:16:0x0070, B:18:0x007b, B:19:0x0080, B:21:0x0088, B:23:0x0099, B:25:0x00a1, B:26:0x00ac, B:28:0x00bd, B:29:0x00c1, B:31:0x00c7, B:33:0x00d3, B:35:0x00db, B:38:0x00e4, B:39:0x00ec, B:41:0x00f2, B:43:0x0118, B:44:0x0121, B:46:0x012d, B:47:0x013c, B:49:0x0144, B:50:0x0149, B:52:0x0151, B:53:0x0156, B:55:0x015e, B:56:0x0163, B:58:0x016b, B:59:0x017b, B:61:0x0183, B:62:0x0193, B:74:0x01b7, B:72:0x01b3, B:75:0x01bc, B:77:0x01c2, B:82:0x01d1, B:84:0x01d7, B:86:0x01ee, B:88:0x01f2, B:90:0x01fa, B:92:0x0200, B:97:0x020c, B:81:0x01ce, B:98:0x020f, B:100:0x021b, B:101:0x021d, B:113:0x0256, B:115:0x0260, B:116:0x0269, B:118:0x0271, B:120:0x027c, B:10:0x0037, B:12:0x0041, B:13:0x0049, B:102:0x021e, B:104:0x0226, B:106:0x0231, B:109:0x0252, B:78:0x01c5, B:94:0x0203), top: B:135:0x0000, inners: #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c2 A[Catch: Exception -> 0x0034, TRY_LEAVE, TryCatch #6 {Exception -> 0x0034, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x002a, B:14:0x0050, B:16:0x0070, B:18:0x007b, B:19:0x0080, B:21:0x0088, B:23:0x0099, B:25:0x00a1, B:26:0x00ac, B:28:0x00bd, B:29:0x00c1, B:31:0x00c7, B:33:0x00d3, B:35:0x00db, B:38:0x00e4, B:39:0x00ec, B:41:0x00f2, B:43:0x0118, B:44:0x0121, B:46:0x012d, B:47:0x013c, B:49:0x0144, B:50:0x0149, B:52:0x0151, B:53:0x0156, B:55:0x015e, B:56:0x0163, B:58:0x016b, B:59:0x017b, B:61:0x0183, B:62:0x0193, B:74:0x01b7, B:72:0x01b3, B:75:0x01bc, B:77:0x01c2, B:82:0x01d1, B:84:0x01d7, B:86:0x01ee, B:88:0x01f2, B:90:0x01fa, B:92:0x0200, B:97:0x020c, B:81:0x01ce, B:98:0x020f, B:100:0x021b, B:101:0x021d, B:113:0x0256, B:115:0x0260, B:116:0x0269, B:118:0x0271, B:120:0x027c, B:10:0x0037, B:12:0x0041, B:13:0x0049, B:102:0x021e, B:104:0x0226, B:106:0x0231, B:109:0x0252, B:78:0x01c5, B:94:0x0203), top: B:135:0x0000, inners: #3, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void trackEventH5(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.AbstractSensorsDataAPI.trackEventH5(java.lang.String):void");
    }

    public void trackInternal(String str, JSONObject jSONObject) {
        trackInternal(str, jSONObject, null);
    }

    public void trackItemEvent(String str, String str2, String str3, long j, JSONObject jSONObject) {
        String str4;
        try {
            boolean assertPropertyKey = SADataHelper.assertPropertyKey(str);
            SADataHelper.assertPropertyTypes(jSONObject);
            SADataHelper.assertItemId(str2);
            if (jSONObject != null && jSONObject.has("$project")) {
                str4 = (String) jSONObject.get("$project");
                jSONObject.remove("$project");
            } else {
                str4 = null;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("$lib", "Android");
            jSONObject2.put("$lib_version", "6.4.2");
            jSONObject2.put("$lib_method", "code");
            this.mSAContextManager.addKeyIfExist(jSONObject2, "$app_version");
            JSONObject jSONObject3 = this.mSuperProperties.get();
            if (jSONObject3 != null && jSONObject3.has("$app_version")) {
                jSONObject2.put("$app_version", jSONObject3.get("$app_version"));
            }
            StackTraceElement[] stackTrace = new Exception().getStackTrace();
            if (stackTrace.length > 1) {
                StackTraceElement stackTraceElement = stackTrace[0];
                String format = String.format("%s##%s##%s##%s", stackTraceElement.getClassName(), stackTraceElement.getMethodName(), stackTraceElement.getFileName(), Integer.valueOf(stackTraceElement.getLineNumber()));
                if (!TextUtils.isEmpty(format)) {
                    jSONObject2.put("$lib_detail", format);
                }
            }
            JSONObject jSONObject4 = new JSONObject();
            if (assertPropertyKey) {
                jSONObject4.put("item_type", str);
            }
            jSONObject4.put("item_id", str2);
            jSONObject4.put("type", str3);
            jSONObject4.put(SiteExtractLog.INFO_TIME, j);
            jSONObject4.put("properties", TimeUtils.formatDate(jSONObject));
            jSONObject4.put("lib", jSONObject2);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject4.put("project", str4);
            }
            this.mMessages.enqueueEventMessage(str3, jSONObject4);
            SALog.i(TAG, "track event:\n" + JSONUtils.formatJson(jSONObject4.toString()));
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    public void trackTimerState(final String str, final boolean z) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        this.mTrackTaskManager.addTrackEventTask(new Runnable() { // from class: com.sensorsdata.analytics.android.sdk.AbstractSensorsDataAPI.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SADataHelper.assertEventName(str);
                    synchronized (AbstractSensorsDataAPI.this.mTrackTimer) {
                        EventTimer eventTimer = AbstractSensorsDataAPI.this.mTrackTimer.get(str);
                        if (eventTimer != null) {
                            boolean isPaused = eventTimer.isPaused();
                            boolean z2 = z;
                            if (isPaused != z2) {
                                eventTimer.setTimerState(z2, elapsedRealtime);
                            }
                        }
                    }
                } catch (Exception e) {
                    SALog.printStackTrace(e);
                }
            }
        });
    }

    public void unregisterNetworkListener() {
        this.mTrackTaskManager.addTrackEventTask(new Runnable() { // from class: com.sensorsdata.analytics.android.sdk.AbstractSensorsDataAPI.5
            @Override // java.lang.Runnable
            public void run() {
                NetworkUtils.unregisterNetworkListener(AbstractSensorsDataAPI.this.mContext);
            }
        });
    }

    public void trackAutoEvent(String str, JSONObject jSONObject, ViewNode viewNode) {
        trackInternal(str, SADataHelper.appendLibMethodAutoTrack(jSONObject), viewNode);
    }

    public void trackEvent(EventType eventType, String str, JSONObject jSONObject, JSONObject jSONObject2, String str2, String str3, String str4) {
        String str5;
        EventTimer eventTimer;
        BaseSensorsDataSDKRemoteManager baseSensorsDataSDKRemoteManager;
        EventTimer eventTimer2;
        String str6 = str;
        try {
            if (TextUtils.isEmpty(str)) {
                str5 = str6;
                eventTimer = null;
            } else {
                synchronized (this.mTrackTimer) {
                    eventTimer2 = this.mTrackTimer.get(str);
                    this.mTrackTimer.remove(str);
                }
                if (str.endsWith("_SATimer") && str.length() > 45) {
                    str6 = str.substring(0, str.length() - 45);
                }
                eventTimer = eventTimer2;
                str5 = str6;
            }
            if (eventType.isTrack()) {
                SADataHelper.assertEventName(str5);
                if (!TextUtils.isEmpty(str5) && (baseSensorsDataSDKRemoteManager = this.mRemoteManager) != null && baseSensorsDataSDKRemoteManager.ignoreEvent(str5)) {
                    return;
                }
            }
            try {
                JSONObject jSONObject3 = new JSONObject();
                if (eventType.isTrack()) {
                    getCarrier(jSONObject3);
                    if (SAModuleManager.getInstance().hasModuleByName(ModuleConstants.ModuleName.ADVERT_NAME) && !"$AppEnd".equals(str5) && !"$AppDeeplinkLaunch".equals(str5)) {
                        try {
                            SensorsDataUtils.mergeJSONObject(SAModuleManager.getInstance().getAdvertModuleService().getLatestUtmProperties(), jSONObject3);
                        } catch (Exception unused) {
                        }
                    }
                }
                JSONObject mergeSuperJSONObject = SensorsDataUtils.mergeSuperJSONObject(SensorsDataPropertyPluginManager.getInstance().properties(str5, eventType, jSONObject), jSONObject3);
                if (eventType.isTrack()) {
                    mergerDynamicAndSuperProperties(mergeSuperJSONObject, jSONObject2);
                    Object obj = this.mReferrerScreenTitle;
                    if (obj != null) {
                        mergeSuperJSONObject.put("$referrer_title", obj);
                    }
                    Object networkType = NetworkUtils.networkType(this.mContext);
                    mergeSuperJSONObject.put("$wifi", "WIFI".equals(networkType));
                    mergeSuperJSONObject.put("$network_type", networkType);
                    try {
                        SensorsDataGPSLocation sensorsDataGPSLocation = mGPSLocation;
                        if (sensorsDataGPSLocation != null) {
                            sensorsDataGPSLocation.toJSON(mergeSuperJSONObject);
                        }
                    } catch (Exception e) {
                        SALog.printStackTrace(e);
                    }
                    try {
                        String screenOrientation = getScreenOrientation();
                        if (!TextUtils.isEmpty(screenOrientation)) {
                            mergeSuperJSONObject.put("$screen_orientation", screenOrientation);
                        }
                    } catch (Exception e2) {
                        SALog.printStackTrace(e2);
                    }
                } else if (!eventType.isProfile()) {
                    return;
                }
                trackEventInternal(eventType, str5, jSONObject, mergeSuperJSONObject, this.mUserIdentityAPI.getIdentities(eventType), str2, str3, str4, eventTimer);
            } catch (JSONException unused2) {
                throw new InvalidDataException("Unexpected property");
            }
        } catch (Exception e3) {
            SALog.printStackTrace(e3);
        }
    }

    public void trackInternal(final String str, final JSONObject jSONObject, final ViewNode viewNode) {
        this.mTrackTaskManager.addTrackEventTask(new Runnable() { // from class: com.sensorsdata.analytics.android.sdk.AbstractSensorsDataAPI.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SAVisual.mergeVisualProperties(jSONObject, viewNode);
                    AbstractSensorsDataAPI.this.trackEvent(EventType.TRACK, str, jSONObject, null);
                } catch (Exception e) {
                    SALog.printStackTrace(e);
                }
            }
        });
    }

    public AbstractSensorsDataAPI() {
        this.mLoginIdLock = new Object();
        this.mIgnoredViewTypeList = new ArrayList();
        this.mDebugMode = SensorsDataAPI.DebugMode.DEBUG_OFF;
        this.mEnableNetworkRequest = true;
        this.mClearReferrerWhenAppEnd = false;
        this.mDisableDefaultRemoteConfig = false;
        this.mDisableTrackDeviceId = false;
        this.mSessionTime = 30000;
        this.isTrackEventWithPluginVersion = false;
        this.mContext = null;
        this.mMessages = null;
        this.mSuperProperties = null;
        this.mFirstStart = null;
        this.mFirstDay = null;
        this.mTrackTimer = null;
        this.mSensorsDataEncrypt = null;
    }
}
