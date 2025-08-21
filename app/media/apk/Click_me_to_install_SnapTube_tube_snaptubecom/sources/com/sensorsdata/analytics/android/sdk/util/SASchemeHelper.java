package com.sensorsdata.analytics.android.sdk.util;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.sensorsdata.analytics.android.sdk.R;
import com.sensorsdata.analytics.android.sdk.SAConfigOptions;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPIEmptyImplementation;
import com.sensorsdata.analytics.android.sdk.core.SAModuleManager;
import com.sensorsdata.analytics.android.sdk.dialog.SensorsDataDialogUtils;
import com.sensorsdata.analytics.android.sdk.remote.BaseSensorsDataSDKRemoteManager;
import com.sensorsdata.analytics.android.sdk.remote.SensorsDataRemoteManagerDebug;
import com.sensorsdata.analytics.android.sdk.visual.SAVisual;
/* loaded from: classes3.dex */
public class SASchemeHelper {
    private static final String TAG = "SA.SASchemeUtil";

    private static boolean checkProjectIsValid(String str) {
        String str2;
        Uri parse;
        Uri parse2;
        String serverUrl = SensorsDataAPI.sharedInstance().getServerUrl();
        String str3 = null;
        if (!TextUtils.isEmpty(str) && (parse2 = Uri.parse(str)) != null) {
            str2 = parse2.getQueryParameter("project");
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(serverUrl) && (parse = Uri.parse(serverUrl)) != null) {
            str3 = parse.getQueryParameter("project");
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && TextUtils.equals(str2, str3)) {
            return true;
        }
        return false;
    }

    public static void handleSchemeUrl(Activity activity, Intent intent) {
        Uri uri;
        String stringResource;
        if (SensorsDataAPI.isSDKDisabled()) {
            SALog.i(TAG, "SDK is disabled,scan code function has been turned off");
        } else if (SensorsDataAPI.sharedInstance() instanceof SensorsDataAPIEmptyImplementation) {
            SALog.i(TAG, "SDK is not init");
        } else {
            if (activity != null && intent != null) {
                try {
                    uri = intent.getData();
                } catch (Exception e) {
                    SALog.printStackTrace(e);
                    return;
                }
            } else {
                uri = null;
            }
            if (uri != null) {
                SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
                String host = uri.getHost();
                if (SAModuleManager.getInstance().handlerScanUri(activity, uri)) {
                    intent.setData(null);
                } else if ("heatmap".equals(host)) {
                    String queryParameter = uri.getQueryParameter("feature_code");
                    String queryParameter2 = uri.getQueryParameter("url");
                    if (checkProjectIsValid(queryParameter2)) {
                        SAVisual.showOpenHeatMapDialog(activity, queryParameter, queryParameter2);
                    } else {
                        SensorsDataDialogUtils.showDialog(activity, SADisplayUtil.getStringResource(activity, R.string.sensors_analytics_visual_dialog_error));
                    }
                    intent.setData(null);
                } else if ("debugmode".equals(host)) {
                    SensorsDataDialogUtils.showDebugModeSelectDialog(activity, uri.getQueryParameter("info_id"), uri.getQueryParameter("sf_push_distinct_id"), uri.getQueryParameter("project"));
                    intent.setData(null);
                } else if ("visualized".equals(host)) {
                    String queryParameter3 = uri.getQueryParameter("feature_code");
                    String queryParameter4 = uri.getQueryParameter("url");
                    if (checkProjectIsValid(queryParameter4)) {
                        SAVisual.showOpenVisualizedAutoTrackDialog(activity, queryParameter3, queryParameter4);
                    } else {
                        SensorsDataDialogUtils.showDialog(activity, SADisplayUtil.getStringResource(activity, R.string.sensors_analytics_visual_dialog_error));
                    }
                    intent.setData(null);
                } else if ("popupwindow".equals(host)) {
                    SensorsDataDialogUtils.showPopupWindowDialog(activity, uri);
                    intent.setData(null);
                } else if ("encrypt".equals(host)) {
                    String queryParameter5 = uri.getQueryParameter("v");
                    String decode = Uri.decode(uri.getQueryParameter("key"));
                    String decode2 = Uri.decode(uri.getQueryParameter("symmetricEncryptType"));
                    String decode3 = Uri.decode(uri.getQueryParameter("asymmetricEncryptType"));
                    SALog.i(TAG, "Encrypt, version = " + queryParameter5 + ", key = " + decode + ", symmetricEncryptType = " + decode2 + ", asymmetricEncryptType = " + decode3);
                    if (!TextUtils.isEmpty(queryParameter5) && !TextUtils.isEmpty(decode)) {
                        if (sharedInstance.getSensorsDataEncrypt() != null) {
                            stringResource = sharedInstance.getSensorsDataEncrypt().checkPublicSecretKey(activity, queryParameter5, decode, decode2, decode3);
                        } else {
                            stringResource = SADisplayUtil.getStringResource(activity, R.string.sensors_analytics_encrypt_disable);
                        }
                        ToastUtil.showLong(activity, stringResource);
                        SensorsDataDialogUtils.startLaunchActivity(activity);
                        intent.setData(null);
                    }
                    stringResource = SADisplayUtil.getStringResource(activity, R.string.sensors_analytics_encrypt_fail);
                    ToastUtil.showLong(activity, stringResource);
                    SensorsDataDialogUtils.startLaunchActivity(activity);
                    intent.setData(null);
                } else if ("abtest".equals(host)) {
                    try {
                        ReflectUtil.callStaticMethod(Class.forName("com.sensorsdata.abtest.core.SensorsABTestSchemeHandler"), "handleSchemeUrl", uri.toString());
                    } catch (Exception e2) {
                        SALog.printStackTrace(e2);
                    }
                    SensorsDataDialogUtils.startLaunchActivity(activity);
                    intent.setData(null);
                } else if ("sensorsdataremoteconfig".equals(host)) {
                    SensorsDataAPI.sharedInstance().enableLog(true);
                    BaseSensorsDataSDKRemoteManager remoteManager = sharedInstance.getRemoteManager();
                    if (remoteManager != null) {
                        remoteManager.resetPullSDKConfigTimer();
                    }
                    SensorsDataRemoteManagerDebug sensorsDataRemoteManagerDebug = new SensorsDataRemoteManagerDebug(sharedInstance);
                    sharedInstance.setRemoteManager(sensorsDataRemoteManagerDebug);
                    SALog.i(TAG, "Start debugging remote config");
                    sensorsDataRemoteManagerDebug.checkRemoteConfig(uri, activity);
                    intent.setData(null);
                } else if ("assistant".equals(host)) {
                    SAConfigOptions configOptions = SensorsDataAPI.getConfigOptions();
                    if ((configOptions == null || !configOptions.mDisableDebugAssistant) && "pairingCode".equals(uri.getQueryParameter(NotificationCompat.CATEGORY_SERVICE))) {
                        SAVisual.showPairingCodeInputDialog(activity);
                    }
                } else {
                    SensorsDataDialogUtils.startLaunchActivity(activity);
                }
            }
        }
    }
}
