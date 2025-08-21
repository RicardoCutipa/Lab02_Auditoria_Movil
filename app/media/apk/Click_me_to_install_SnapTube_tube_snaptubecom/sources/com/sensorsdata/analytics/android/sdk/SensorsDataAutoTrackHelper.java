package com.sensorsdata.analytics.android.sdk;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.GridView;
import android.widget.HeaderViewListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.util.AopUtil;
import com.sensorsdata.analytics.android.sdk.util.H5Util;
import com.sensorsdata.analytics.android.sdk.util.KeyboardViewUtil;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import com.sensorsdata.analytics.android.sdk.util.ThreadUtils;
import com.sensorsdata.analytics.android.sdk.visual.SAVisual;
import com.sensorsdata.analytics.android.sdk.visual.model.ViewNode;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class SensorsDataAutoTrackHelper {
    private static final String TAG = "SensorsDataAutoTrackHelper";
    private static HashMap<Integer, Long> eventTimestamp = new HashMap<>();

    private static void invokeWebViewLoad(View view, String str, Object[] objArr, Class[] clsArr) {
        if (view == null) {
            SALog.i(TAG, "WebView has not initialized.");
            return;
        }
        try {
            view.getClass().getMethod(str, clsArr).invoke(view, objArr);
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isDeBounceTrack(Object obj) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Long l = eventTimestamp.get(Integer.valueOf(obj.hashCode()));
        if (l != null && elapsedRealtime - l.longValue() < 500) {
            return true;
        }
        eventTimestamp.put(Integer.valueOf(obj.hashCode()), Long.valueOf(elapsedRealtime));
        return false;
    }

    private static boolean isSupportJellyBean() {
        return true;
    }

    public static void loadData(View view, String str, String str2, String str3) {
        loadData2(view, str, str2, str3);
        invokeWebViewLoad(view, "loadData", new Object[]{str, str2, str3}, new Class[]{String.class, String.class, String.class});
    }

    public static void loadData2(View view, String str, String str2, String str3) {
        if (view == null) {
            SALog.i(TAG, "WebView has not initialized.");
        } else {
            setupH5Bridge(view);
        }
    }

    public static void loadDataWithBaseURL(View view, String str, String str2, String str3, String str4, String str5) {
        loadDataWithBaseURL2(view, str, str2, str3, str4, str5);
        invokeWebViewLoad(view, "loadDataWithBaseURL", new Object[]{str, str2, str3, str4, str5}, new Class[]{String.class, String.class, String.class, String.class, String.class});
    }

    public static void loadDataWithBaseURL2(View view, String str, String str2, String str3, String str4, String str5) {
        if (view == null) {
            SALog.i(TAG, "WebView has not initialized.");
        } else {
            setupH5Bridge(view);
        }
    }

    public static void loadUrl(View view, String str) {
        loadUrl2(view, str);
        invokeWebViewLoad(view, "loadUrl", new Object[]{str}, new Class[]{String.class});
    }

    public static void loadUrl2(View view, String str) {
        if (view == null) {
            SALog.i(TAG, "WebView has not initialized.");
        } else {
            setupH5Bridge(view);
        }
    }

    public static void postUrl(View view, String str, byte[] bArr) {
        postUrl2(view, str, bArr);
        invokeWebViewLoad(view, "postUrl", new Object[]{str, bArr}, new Class[]{String.class, byte[].class});
    }

    public static void postUrl2(View view, String str, byte[] bArr) {
        if (view == null) {
            SALog.i(TAG, "WebView has not initialized.");
        } else {
            setupH5Bridge(view);
        }
    }

    private static void setupH5Bridge(View view) {
        if (SensorsDataAPI.sharedInstance() instanceof SensorsDataAPIEmptyImplementation) {
            return;
        }
        if (isSupportJellyBean()) {
            SensorsDataAPI.sharedInstance();
            if (SensorsDataAPI.getConfigOptions() != null) {
                SensorsDataAPI.sharedInstance();
                if (SensorsDataAPI.getConfigOptions().isAutoTrackWebView) {
                    setupWebView(view);
                }
            }
        }
        if (isSupportJellyBean()) {
            SAVisual.addVisualJavascriptInterface(view);
        }
    }

    private static void setupWebView(View view) {
        if (view != null) {
            int i = R.id.sensors_analytics_tag_view_webview;
            if (view.getTag(i) == null) {
                view.setTag(i, new Object());
                H5Util.addJavascriptInterface(view, new AppWebViewInterface(SensorsDataAPI.sharedInstance().getContext(), null, false, view), "SensorsData_APP_New_H5_Bridge");
            }
        }
    }

    public static void track(String str, String str2) {
        JSONObject jSONObject;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (!TextUtils.isEmpty(str2)) {
                try {
                    jSONObject = new JSONObject(str2);
                } catch (Exception e) {
                    SALog.printStackTrace(e);
                }
                SensorsDataAPI.sharedInstance().trackInternal(str, jSONObject);
            }
            jSONObject = null;
            SensorsDataAPI.sharedInstance().trackInternal(str, jSONObject);
        } catch (Exception e2) {
            SALog.printStackTrace(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0124 A[Catch: Exception -> 0x0024, TRY_ENTER, TryCatch #4 {Exception -> 0x0024, blocks: (B:3:0x0004, B:6:0x000f, B:9:0x001c, B:11:0x0021, B:17:0x002b, B:20:0x0032, B:22:0x003c, B:24:0x0042, B:27:0x0051, B:30:0x005a, B:42:0x008d, B:43:0x0094, B:56:0x00b1, B:59:0x00b7, B:61:0x00bf, B:63:0x00c9, B:64:0x00d0, B:101:0x0169, B:65:0x00d6, B:67:0x00dc, B:69:0x00e6, B:71:0x00ea, B:72:0x00ed, B:74:0x00f3, B:75:0x00f9, B:84:0x0124, B:86:0x012e, B:87:0x0135, B:40:0x0088, B:31:0x005f, B:33:0x0065, B:35:0x006b, B:37:0x0081), top: B:114:0x0004, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void trackDialog(android.content.DialogInterface r10, int r11) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper.trackDialog(android.content.DialogInterface, int):void");
    }

    public static void trackDrawerClosed(View view) {
        if (view == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AopConstants.ELEMENT_CONTENT, "Close");
            SensorsDataAPI.sharedInstance().setViewProperties(view, jSONObject);
            trackViewOnClick(view);
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    public static void trackDrawerOpened(View view) {
        if (view == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AopConstants.ELEMENT_CONTENT, "Open");
            SensorsDataAPI.sharedInstance().setViewProperties(view, jSONObject);
            trackViewOnClick(view);
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    public static void trackExpandableListViewOnChildClick(ExpandableListView expandableListView, View view, int i, int i2) {
        Context context;
        String viewText;
        JSONObject sensorsChildItemTrackProperties;
        if (expandableListView != null && view != null) {
            try {
                if (!SensorsDataAPI.sharedInstance().isAutoTrackEnabled() || SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK) || (context = expandableListView.getContext()) == null) {
                    return;
                }
                Activity activityFromContext = AopUtil.getActivityFromContext(context, expandableListView);
                if (activityFromContext != null && SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(activityFromContext.getClass())) {
                    return;
                }
                Object fragmentFromView = AopUtil.getFragmentFromView(expandableListView, activityFromContext);
                if ((fragmentFromView != null && SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(fragmentFromView.getClass())) || AopUtil.isViewIgnored(ExpandableListView.class) || AopUtil.isViewIgnored(expandableListView) || AopUtil.isViewIgnored(view)) {
                    return;
                }
                JSONObject jSONObject = (JSONObject) view.getTag(R.id.sensors_analytics_tag_view_properties);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                ExpandableListAdapter expandableListAdapter = expandableListView.getExpandableListAdapter();
                if (expandableListAdapter != null && (expandableListAdapter instanceof SensorsExpandableListViewItemTrackProperties) && (sensorsChildItemTrackProperties = ((SensorsExpandableListViewItemTrackProperties) expandableListAdapter).getSensorsChildItemTrackProperties(i, i2)) != null) {
                    AopUtil.mergeJSONObject(sensorsChildItemTrackProperties, jSONObject);
                }
                ViewNode addViewPathProperties = AopUtil.addViewPathProperties(activityFromContext, view, jSONObject);
                if (activityFromContext != null) {
                    SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(activityFromContext), jSONObject);
                }
                String viewId = AopUtil.getViewId(expandableListView);
                if (!TextUtils.isEmpty(viewId)) {
                    jSONObject.put(AopConstants.ELEMENT_ID, viewId);
                }
                jSONObject.put(AopConstants.ELEMENT_TYPE, "ExpandableListView");
                if (view instanceof ViewGroup) {
                    viewText = null;
                    try {
                        viewText = AopUtil.traverseView(new StringBuilder(), (ViewGroup) view);
                        if (!TextUtils.isEmpty(viewText)) {
                            viewText = viewText.substring(0, viewText.length() - 1);
                        }
                    } catch (Exception e) {
                        SALog.printStackTrace(e);
                    }
                } else {
                    viewText = AopUtil.getViewText(view);
                }
                if (!TextUtils.isEmpty(viewText)) {
                    jSONObject.put(AopConstants.ELEMENT_CONTENT, viewText);
                }
                if (fragmentFromView != null) {
                    AopUtil.getScreenNameAndTitleFromFragment(jSONObject, fragmentFromView, activityFromContext);
                }
                JSONObject jSONObject2 = (JSONObject) view.getTag(R.id.sensors_analytics_tag_view_properties);
                if (jSONObject2 != null) {
                    AopUtil.mergeJSONObject(jSONObject2, jSONObject);
                }
                SensorsDataAPI.sharedInstance().trackAutoEvent(AopConstants.APP_CLICK_EVENT_NAME, jSONObject, addViewPathProperties);
            } catch (Exception e2) {
                SALog.printStackTrace(e2);
            }
        }
    }

    public static void trackExpandableListViewOnGroupClick(ExpandableListView expandableListView, View view, int i) {
        Context context;
        Activity activity;
        if (expandableListView != null && view != null) {
            try {
                if (!SensorsDataAPI.sharedInstance().isAutoTrackEnabled() || SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK) || (context = expandableListView.getContext()) == null) {
                    return;
                }
                String str = null;
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                if (activity != null && SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(activity.getClass())) {
                    return;
                }
                Object fragmentFromView = AopUtil.getFragmentFromView(expandableListView, activity);
                if ((fragmentFromView != null && SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(fragmentFromView.getClass())) || AopUtil.isViewIgnored(ExpandableListView.class) || AopUtil.isViewIgnored(expandableListView)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                ViewNode addViewPathProperties = AopUtil.addViewPathProperties(activity, view, jSONObject);
                if (activity != null) {
                    SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(activity), jSONObject);
                }
                String viewId = AopUtil.getViewId(expandableListView);
                if (!TextUtils.isEmpty(viewId)) {
                    jSONObject.put(AopConstants.ELEMENT_ID, viewId);
                }
                jSONObject.put(AopConstants.ELEMENT_TYPE, "ExpandableListView");
                if (view instanceof ViewGroup) {
                    try {
                        str = AopUtil.traverseView(new StringBuilder(), (ViewGroup) view);
                        if (!TextUtils.isEmpty(str)) {
                            str = str.substring(0, str.length() - 1);
                        }
                    } catch (Exception e) {
                        SALog.printStackTrace(e);
                    }
                } else {
                    str = AopUtil.getViewText(view);
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put(AopConstants.ELEMENT_CONTENT, str);
                }
                if (fragmentFromView != null) {
                    AopUtil.getScreenNameAndTitleFromFragment(jSONObject, fragmentFromView, activity);
                }
                JSONObject jSONObject2 = (JSONObject) view.getTag(R.id.sensors_analytics_tag_view_properties);
                if (jSONObject2 != null) {
                    AopUtil.mergeJSONObject(jSONObject2, jSONObject);
                }
                ExpandableListAdapter expandableListAdapter = expandableListView.getExpandableListAdapter();
                if (expandableListAdapter != null && (expandableListAdapter instanceof SensorsExpandableListViewItemTrackProperties)) {
                    try {
                        JSONObject sensorsGroupItemTrackProperties = ((SensorsExpandableListViewItemTrackProperties) expandableListAdapter).getSensorsGroupItemTrackProperties(i);
                        if (sensorsGroupItemTrackProperties != null) {
                            AopUtil.mergeJSONObject(sensorsGroupItemTrackProperties, jSONObject);
                        }
                    } catch (JSONException e2) {
                        SALog.printStackTrace(e2);
                    }
                }
                SensorsDataAPI.sharedInstance().trackAutoEvent(AopConstants.APP_CLICK_EVENT_NAME, jSONObject, addViewPathProperties);
            } catch (Exception e3) {
                SALog.printStackTrace(e3);
            }
        }
    }

    public static void trackListView(AdapterView<?> adapterView, View view, int i) {
        Context context;
        String viewText;
        if (view == null) {
            return;
        }
        try {
            if (!SensorsDataAPI.sharedInstance().isAutoTrackEnabled() || SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK) || (context = view.getContext()) == null) {
                return;
            }
            Activity activityFromContext = AopUtil.getActivityFromContext(context, view);
            if (activityFromContext != null && SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(activityFromContext.getClass())) {
                return;
            }
            Object fragmentFromView = AopUtil.getFragmentFromView(adapterView, activityFromContext);
            if ((fragmentFromView != null && SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(fragmentFromView.getClass())) || AopUtil.isViewIgnored(adapterView)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            if (adapterView instanceof ListView) {
                jSONObject.put(AopConstants.ELEMENT_TYPE, "ListView");
                if (AopUtil.isViewIgnored(ListView.class)) {
                    return;
                }
            } else if (adapterView instanceof GridView) {
                jSONObject.put(AopConstants.ELEMENT_TYPE, "GridView");
                if (AopUtil.isViewIgnored(GridView.class)) {
                    return;
                }
            } else if (adapterView instanceof Spinner) {
                jSONObject.put(AopConstants.ELEMENT_TYPE, "Spinner");
                if (AopUtil.isViewIgnored(Spinner.class)) {
                    return;
                }
            }
            if (KeyboardViewUtil.isKeyboardView(view)) {
                return;
            }
            String viewId = AopUtil.getViewId(adapterView);
            if (!TextUtils.isEmpty(viewId)) {
                jSONObject.put(AopConstants.ELEMENT_ID, viewId);
            }
            Object adapter = adapterView.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            if (adapter instanceof SensorsAdapterViewItemTrackProperties) {
                try {
                    JSONObject sensorsItemTrackProperties = ((SensorsAdapterViewItemTrackProperties) adapter).getSensorsItemTrackProperties(i);
                    if (sensorsItemTrackProperties != null) {
                        AopUtil.mergeJSONObject(sensorsItemTrackProperties, jSONObject);
                    }
                } catch (JSONException e) {
                    SALog.printStackTrace(e);
                }
            }
            ViewNode addViewPathProperties = AopUtil.addViewPathProperties(activityFromContext, view, jSONObject);
            if (activityFromContext != null) {
                SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(activityFromContext), jSONObject);
            }
            if (view instanceof ViewGroup) {
                viewText = null;
                try {
                    viewText = AopUtil.traverseView(new StringBuilder(), (ViewGroup) view);
                    if (!TextUtils.isEmpty(viewText)) {
                        viewText = viewText.substring(0, viewText.length() - 1);
                    }
                } catch (Exception e2) {
                    SALog.printStackTrace(e2);
                }
            } else {
                viewText = AopUtil.getViewText(view);
            }
            if (!TextUtils.isEmpty(viewText)) {
                jSONObject.put(AopConstants.ELEMENT_CONTENT, viewText);
            }
            if (fragmentFromView != null) {
                AopUtil.getScreenNameAndTitleFromFragment(jSONObject, fragmentFromView, activityFromContext);
            }
            JSONObject jSONObject2 = (JSONObject) view.getTag(R.id.sensors_analytics_tag_view_properties);
            if (jSONObject2 != null) {
                AopUtil.mergeJSONObject(jSONObject2, jSONObject);
            }
            SensorsDataAPI.sharedInstance().trackAutoEvent(AopConstants.APP_CLICK_EVENT_NAME, jSONObject, addViewPathProperties);
        } catch (Exception e3) {
            SALog.printStackTrace(e3);
        }
    }

    public static void trackMenuItem(MenuItem menuItem) {
        trackMenuItem(null, menuItem);
    }

    public static void trackRN(Object obj, int i, int i2, boolean z) {
    }

    public static void trackRadioGroup(RadioGroup radioGroup, int i) {
        Context context;
        if (radioGroup == null) {
            return;
        }
        try {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById == null || !findViewById.isPressed() || !SensorsDataAPI.sharedInstance().isAutoTrackEnabled() || SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK) || (context = radioGroup.getContext()) == null) {
                return;
            }
            Activity activityFromContext = AopUtil.getActivityFromContext(context, radioGroup);
            if (activityFromContext != null && SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(activityFromContext.getClass())) {
                return;
            }
            Object fragmentFromView = AopUtil.getFragmentFromView(radioGroup, activityFromContext);
            if ((fragmentFromView != null && SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(fragmentFromView.getClass())) || AopUtil.isViewIgnored(radioGroup)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            String viewId = AopUtil.getViewId(radioGroup);
            if (!TextUtils.isEmpty(viewId)) {
                jSONObject.put(AopConstants.ELEMENT_ID, viewId);
            }
            if (activityFromContext != null) {
                SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(activityFromContext), jSONObject);
            }
            jSONObject.put(AopConstants.ELEMENT_TYPE, AopUtil.getViewType(findViewById.getClass().getCanonicalName(), "RadioButton"));
            int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
            ViewNode viewNode = null;
            if (activityFromContext != null) {
                try {
                    RadioButton radioButton = (RadioButton) activityFromContext.findViewById(checkedRadioButtonId);
                    if (radioButton != null) {
                        if (!TextUtils.isEmpty(radioButton.getText())) {
                            String charSequence = radioButton.getText().toString();
                            if (!TextUtils.isEmpty(charSequence)) {
                                jSONObject.put(AopConstants.ELEMENT_CONTENT, charSequence);
                            }
                        }
                        viewNode = AopUtil.addViewPathProperties(activityFromContext, radioButton, jSONObject);
                    }
                } catch (Exception e) {
                    SALog.printStackTrace(e);
                }
            }
            if (fragmentFromView != null) {
                AopUtil.getScreenNameAndTitleFromFragment(jSONObject, fragmentFromView, activityFromContext);
            }
            JSONObject jSONObject2 = (JSONObject) radioGroup.getTag(R.id.sensors_analytics_tag_view_properties);
            if (jSONObject2 != null) {
                AopUtil.mergeJSONObject(jSONObject2, jSONObject);
            }
            SensorsDataAPI.sharedInstance().trackAutoEvent(AopConstants.APP_CLICK_EVENT_NAME, jSONObject, viewNode);
        } catch (Exception e2) {
            SALog.printStackTrace(e2);
        }
    }

    public static void trackTabHost(final String str) {
        try {
            ThreadUtils.getSinglePool().execute(new Runnable() { // from class: com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper.1
                /* JADX WARN: Code restructure failed: missing block: B:25:0x0050, code lost:
                    if (com.sensorsdata.analytics.android.sdk.util.AopUtil.isViewIgnored(r3) == false) goto L31;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
                    return;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() {
                    /*
                        r7 = this;
                        com.sensorsdata.analytics.android.sdk.SensorsDataAPI r0 = com.sensorsdata.analytics.android.sdk.SensorsDataAPI.sharedInstance()     // Catch: java.lang.Exception -> L47
                        boolean r0 = r0.isAutoTrackEnabled()     // Catch: java.lang.Exception -> L47
                        if (r0 != 0) goto Lb
                        return
                    Lb:
                        com.sensorsdata.analytics.android.sdk.SensorsDataAPI r0 = com.sensorsdata.analytics.android.sdk.SensorsDataAPI.sharedInstance()     // Catch: java.lang.Exception -> L47
                        com.sensorsdata.analytics.android.sdk.SensorsDataAPI$AutoTrackEventType r1 = com.sensorsdata.analytics.android.sdk.SensorsDataAPI.AutoTrackEventType.APP_CLICK     // Catch: java.lang.Exception -> L47
                        boolean r0 = r0.isAutoTrackEventTypeIgnored(r1)     // Catch: java.lang.Exception -> L47
                        if (r0 == 0) goto L18
                        return
                    L18:
                        java.lang.Class<android.widget.TabHost> r0 = android.widget.TabHost.class
                        boolean r0 = com.sensorsdata.analytics.android.sdk.util.AopUtil.isViewIgnored(r0)     // Catch: java.lang.Exception -> L47
                        if (r0 == 0) goto L21
                        return
                    L21:
                        org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L47
                        r0.<init>()     // Catch: java.lang.Exception -> L47
                        java.lang.String r1 = r1     // Catch: java.lang.Exception -> L47
                        android.view.View r1 = com.sensorsdata.analytics.android.sdk.util.WindowHelper.getClickView(r1)     // Catch: java.lang.Exception -> L47
                        r2 = 0
                        if (r1 == 0) goto La2
                        r4 = r1
                        r3 = r2
                    L31:
                        if (r3 != 0) goto L4a
                        if (r4 == 0) goto L4a
                        android.view.ViewParent r5 = r4.getParent()     // Catch: java.lang.Exception -> L47
                        if (r5 == 0) goto L4a
                        android.view.ViewParent r4 = r4.getParent()     // Catch: java.lang.Exception -> L47
                        android.view.View r4 = (android.view.View) r4     // Catch: java.lang.Exception -> L47
                        boolean r5 = r4 instanceof android.widget.TabHost     // Catch: java.lang.Exception -> L47
                        if (r5 == 0) goto L31
                        r3 = r4
                        goto L31
                    L47:
                        r0 = move-exception
                        goto Lc1
                    L4a:
                        if (r3 == 0) goto L53
                        boolean r3 = com.sensorsdata.analytics.android.sdk.util.AopUtil.isViewIgnored(r3)     // Catch: java.lang.Exception -> L47
                        if (r3 == 0) goto L53
                        return
                    L53:
                        android.content.Context r3 = r1.getContext()     // Catch: java.lang.Exception -> L47
                        if (r3 != 0) goto L5a
                        return
                    L5a:
                        boolean r4 = r3 instanceof android.app.Activity     // Catch: java.lang.Exception -> L47
                        if (r4 == 0) goto L61
                        android.app.Activity r3 = (android.app.Activity) r3     // Catch: java.lang.Exception -> L47
                        goto L62
                    L61:
                        r3 = r2
                    L62:
                        if (r3 == 0) goto L96
                        com.sensorsdata.analytics.android.sdk.SensorsDataAPI r2 = com.sensorsdata.analytics.android.sdk.SensorsDataAPI.sharedInstance()     // Catch: java.lang.Exception -> L47
                        java.lang.Class r4 = r3.getClass()     // Catch: java.lang.Exception -> L47
                        boolean r2 = r2.isActivityAutoTrackAppClickIgnored(r4)     // Catch: java.lang.Exception -> L47
                        if (r2 == 0) goto L73
                        return
                    L73:
                        org.json.JSONObject r2 = com.sensorsdata.analytics.android.sdk.util.AopUtil.buildTitleAndScreenName(r3)     // Catch: java.lang.Exception -> L47
                        com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils.mergeJSONObject(r2, r0)     // Catch: java.lang.Exception -> L47
                        java.lang.Object r2 = com.sensorsdata.analytics.android.sdk.util.AopUtil.getFragmentFromView(r1, r3)     // Catch: java.lang.Exception -> L47
                        if (r2 == 0) goto L92
                        com.sensorsdata.analytics.android.sdk.SensorsDataAPI r4 = com.sensorsdata.analytics.android.sdk.SensorsDataAPI.sharedInstance()     // Catch: java.lang.Exception -> L47
                        java.lang.Class r5 = r2.getClass()     // Catch: java.lang.Exception -> L47
                        boolean r4 = r4.isActivityAutoTrackAppClickIgnored(r5)     // Catch: java.lang.Exception -> L47
                        if (r4 == 0) goto L8f
                        return
                    L8f:
                        com.sensorsdata.analytics.android.sdk.util.AopUtil.getScreenNameAndTitleFromFragment(r0, r2, r3)     // Catch: java.lang.Exception -> L47
                    L92:
                        com.sensorsdata.analytics.android.sdk.visual.model.ViewNode r2 = com.sensorsdata.analytics.android.sdk.util.AopUtil.addViewPathProperties(r3, r1, r0)     // Catch: java.lang.Exception -> L47
                    L96:
                        com.sensorsdata.analytics.android.sdk.visual.model.ViewNode r1 = com.sensorsdata.analytics.android.sdk.util.ViewUtil.getViewContentAndType(r1)     // Catch: java.lang.Exception -> L47
                        java.lang.String r1 = r1.getViewContent()     // Catch: java.lang.Exception -> L47
                        r6 = r2
                        r2 = r1
                        r1 = r6
                        goto La3
                    La2:
                        r1 = r2
                    La3:
                        boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L47
                        if (r3 == 0) goto Lab
                        java.lang.String r2 = r1     // Catch: java.lang.Exception -> L47
                    Lab:
                        java.lang.String r3 = "$element_content"
                        r0.put(r3, r2)     // Catch: java.lang.Exception -> L47
                        java.lang.String r2 = "$element_type"
                        java.lang.String r3 = "TabHost"
                        r0.put(r2, r3)     // Catch: java.lang.Exception -> L47
                        com.sensorsdata.analytics.android.sdk.SensorsDataAPI r2 = com.sensorsdata.analytics.android.sdk.SensorsDataAPI.sharedInstance()     // Catch: java.lang.Exception -> L47
                        java.lang.String r3 = "$AppClick"
                        r2.trackAutoEvent(r3, r0, r1)     // Catch: java.lang.Exception -> L47
                        goto Lc4
                    Lc1:
                        com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r0)
                    Lc4:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper.AnonymousClass1.run():void");
                }
            });
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x01fc A[Catch: Exception -> 0x0174, TryCatch #5 {Exception -> 0x0174, blocks: (B:109:0x016d, B:117:0x0182, B:134:0x01c2, B:135:0x01cb, B:145:0x01df, B:146:0x01e8, B:151:0x01f3, B:155:0x01fc, B:158:0x0203, B:165:0x021d, B:167:0x0223, B:169:0x0235, B:171:0x023c, B:173:0x0246, B:160:0x0209, B:162:0x020e, B:163:0x0212, B:153:0x01f7, B:142:0x01d9, B:140:0x01d5, B:131:0x01bd, B:113:0x0177, B:119:0x018d, B:121:0x0196, B:123:0x01a3, B:127:0x01b3, B:129:0x01b9, B:126:0x01af), top: B:190:0x016b, outer: #14, inners: #0, #1, #11, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0235 A[Catch: Exception -> 0x0174, TryCatch #5 {Exception -> 0x0174, blocks: (B:109:0x016d, B:117:0x0182, B:134:0x01c2, B:135:0x01cb, B:145:0x01df, B:146:0x01e8, B:151:0x01f3, B:155:0x01fc, B:158:0x0203, B:165:0x021d, B:167:0x0223, B:169:0x0235, B:171:0x023c, B:173:0x0246, B:160:0x0209, B:162:0x020e, B:163:0x0212, B:153:0x01f7, B:142:0x01d9, B:140:0x01d5, B:131:0x01bd, B:113:0x0177, B:119:0x018d, B:121:0x0196, B:123:0x01a3, B:127:0x01b3, B:129:0x01b9, B:126:0x01af), top: B:190:0x016b, outer: #14, inners: #0, #1, #11, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x01df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void trackTabLayoutSelected(java.lang.Object r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper.trackTabLayoutSelected(java.lang.Object, java.lang.Object):void");
    }

    public static void trackViewOnClick(View view) {
        if (view == null) {
            return;
        }
        trackViewOnClick(view, view.isPressed());
    }

    public static void trackMenuItem(final Object obj, final MenuItem menuItem) {
        try {
            ThreadUtils.getSinglePool().execute(new Runnable() { // from class: com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper.2
                /* JADX WARN: Removed duplicated region for block: B:44:0x0083 A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:2:0x0000, B:5:0x0005, B:8:0x0010, B:11:0x001d, B:14:0x0026, B:17:0x002f, B:19:0x0034, B:21:0x0038, B:25:0x003f, B:28:0x0049, B:30:0x004f, B:33:0x0057, B:42:0x007c, B:44:0x0083, B:45:0x008a, B:47:0x0090, B:48:0x0095, B:50:0x00a1, B:53:0x00af, B:55:0x00b5, B:56:0x00bd, B:57:0x00c1, B:40:0x0078, B:37:0x0068), top: B:61:0x0000, inners: #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:47:0x0090 A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:2:0x0000, B:5:0x0005, B:8:0x0010, B:11:0x001d, B:14:0x0026, B:17:0x002f, B:19:0x0034, B:21:0x0038, B:25:0x003f, B:28:0x0049, B:30:0x004f, B:33:0x0057, B:42:0x007c, B:44:0x0083, B:45:0x008a, B:47:0x0090, B:48:0x0095, B:50:0x00a1, B:53:0x00af, B:55:0x00b5, B:56:0x00bd, B:57:0x00c1, B:40:0x0078, B:37:0x0068), top: B:61:0x0000, inners: #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:50:0x00a1 A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:2:0x0000, B:5:0x0005, B:8:0x0010, B:11:0x001d, B:14:0x0026, B:17:0x002f, B:19:0x0034, B:21:0x0038, B:25:0x003f, B:28:0x0049, B:30:0x004f, B:33:0x0057, B:42:0x007c, B:44:0x0083, B:45:0x008a, B:47:0x0090, B:48:0x0095, B:50:0x00a1, B:53:0x00af, B:55:0x00b5, B:56:0x00bd, B:57:0x00c1, B:40:0x0078, B:37:0x0068), top: B:61:0x0000, inners: #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:51:0x00ac  */
                /* JADX WARN: Removed duplicated region for block: B:53:0x00af A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:2:0x0000, B:5:0x0005, B:8:0x0010, B:11:0x001d, B:14:0x0026, B:17:0x002f, B:19:0x0034, B:21:0x0038, B:25:0x003f, B:28:0x0049, B:30:0x004f, B:33:0x0057, B:42:0x007c, B:44:0x0083, B:45:0x008a, B:47:0x0090, B:48:0x0095, B:50:0x00a1, B:53:0x00af, B:55:0x00b5, B:56:0x00bd, B:57:0x00c1, B:40:0x0078, B:37:0x0068), top: B:61:0x0000, inners: #1 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() {
                    /*
                        r6 = this;
                        android.view.MenuItem r0 = r1     // Catch: java.lang.Exception -> L3b
                        if (r0 != 0) goto L5
                        return
                    L5:
                        com.sensorsdata.analytics.android.sdk.SensorsDataAPI r0 = com.sensorsdata.analytics.android.sdk.SensorsDataAPI.sharedInstance()     // Catch: java.lang.Exception -> L3b
                        boolean r0 = r0.isAutoTrackEnabled()     // Catch: java.lang.Exception -> L3b
                        if (r0 != 0) goto L10
                        return
                    L10:
                        com.sensorsdata.analytics.android.sdk.SensorsDataAPI r0 = com.sensorsdata.analytics.android.sdk.SensorsDataAPI.sharedInstance()     // Catch: java.lang.Exception -> L3b
                        com.sensorsdata.analytics.android.sdk.SensorsDataAPI$AutoTrackEventType r1 = com.sensorsdata.analytics.android.sdk.SensorsDataAPI.AutoTrackEventType.APP_CLICK     // Catch: java.lang.Exception -> L3b
                        boolean r0 = r0.isAutoTrackEventTypeIgnored(r1)     // Catch: java.lang.Exception -> L3b
                        if (r0 == 0) goto L1d
                        return
                    L1d:
                        java.lang.Class<android.view.MenuItem> r0 = android.view.MenuItem.class
                        boolean r0 = com.sensorsdata.analytics.android.sdk.util.AopUtil.isViewIgnored(r0)     // Catch: java.lang.Exception -> L3b
                        if (r0 == 0) goto L26
                        return
                    L26:
                        android.view.MenuItem r0 = r1     // Catch: java.lang.Exception -> L3b
                        boolean r0 = com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper.access$000(r0)     // Catch: java.lang.Exception -> L3b
                        if (r0 == 0) goto L2f
                        return
                    L2f:
                        java.lang.Object r0 = r2     // Catch: java.lang.Exception -> L3b
                        r1 = 0
                        if (r0 == 0) goto L3e
                        boolean r2 = r0 instanceof android.content.Context     // Catch: java.lang.Exception -> L3b
                        if (r2 == 0) goto L3e
                        android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Exception -> L3b
                        goto L3f
                    L3b:
                        r0 = move-exception
                        goto Ld7
                    L3e:
                        r0 = r1
                    L3f:
                        android.view.MenuItem r2 = r1     // Catch: java.lang.Exception -> L3b
                        android.view.View r2 = com.sensorsdata.analytics.android.sdk.util.WindowHelper.getClickView(r2)     // Catch: java.lang.Exception -> L3b
                        if (r0 != 0) goto L4d
                        if (r2 == 0) goto L4d
                        android.content.Context r0 = r2.getContext()     // Catch: java.lang.Exception -> L3b
                    L4d:
                        if (r0 == 0) goto L54
                        android.app.Activity r3 = com.sensorsdata.analytics.android.sdk.util.AopUtil.getActivityFromContext(r0, r1)     // Catch: java.lang.Exception -> L3b
                        goto L55
                    L54:
                        r3 = r1
                    L55:
                        if (r3 == 0) goto L66
                        com.sensorsdata.analytics.android.sdk.SensorsDataAPI r4 = com.sensorsdata.analytics.android.sdk.SensorsDataAPI.sharedInstance()     // Catch: java.lang.Exception -> L3b
                        java.lang.Class r5 = r3.getClass()     // Catch: java.lang.Exception -> L3b
                        boolean r4 = r4.isActivityAutoTrackAppClickIgnored(r5)     // Catch: java.lang.Exception -> L3b
                        if (r4 == 0) goto L66
                        return
                    L66:
                        if (r0 == 0) goto L7b
                        android.content.res.Resources r0 = r0.getResources()     // Catch: java.lang.Exception -> L77
                        android.view.MenuItem r4 = r1     // Catch: java.lang.Exception -> L77
                        int r4 = r4.getItemId()     // Catch: java.lang.Exception -> L77
                        java.lang.String r0 = r0.getResourceEntryName(r4)     // Catch: java.lang.Exception -> L77
                        goto L7c
                    L77:
                        r0 = move-exception
                        com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r0)     // Catch: java.lang.Exception -> L3b
                    L7b:
                        r0 = r1
                    L7c:
                        org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L3b
                        r4.<init>()     // Catch: java.lang.Exception -> L3b
                        if (r3 == 0) goto L8a
                        org.json.JSONObject r5 = com.sensorsdata.analytics.android.sdk.util.AopUtil.buildTitleAndScreenName(r3)     // Catch: java.lang.Exception -> L3b
                        com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils.mergeJSONObject(r5, r4)     // Catch: java.lang.Exception -> L3b
                    L8a:
                        boolean r5 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L3b
                        if (r5 != 0) goto L95
                        java.lang.String r5 = "$element_id"
                        r4.put(r5, r0)     // Catch: java.lang.Exception -> L3b
                    L95:
                        android.view.MenuItem r0 = r1     // Catch: java.lang.Exception -> L3b
                        java.lang.CharSequence r0 = r0.getTitle()     // Catch: java.lang.Exception -> L3b
                        boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L3b
                        if (r0 != 0) goto Lac
                        android.view.MenuItem r0 = r1     // Catch: java.lang.Exception -> L3b
                        java.lang.CharSequence r0 = r0.getTitle()     // Catch: java.lang.Exception -> L3b
                        java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L3b
                        goto Lad
                    Lac:
                        r0 = r1
                    Lad:
                        if (r2 == 0) goto Lc1
                        boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L3b
                        if (r1 == 0) goto Lbd
                        com.sensorsdata.analytics.android.sdk.visual.model.ViewNode r0 = com.sensorsdata.analytics.android.sdk.util.ViewUtil.getViewContentAndType(r2)     // Catch: java.lang.Exception -> L3b
                        java.lang.String r0 = r0.getViewContent()     // Catch: java.lang.Exception -> L3b
                    Lbd:
                        com.sensorsdata.analytics.android.sdk.visual.model.ViewNode r1 = com.sensorsdata.analytics.android.sdk.util.AopUtil.addViewPathProperties(r3, r2, r4)     // Catch: java.lang.Exception -> L3b
                    Lc1:
                        java.lang.String r2 = "$element_content"
                        r4.put(r2, r0)     // Catch: java.lang.Exception -> L3b
                        java.lang.String r0 = "$element_type"
                        java.lang.String r2 = "MenuItem"
                        r4.put(r0, r2)     // Catch: java.lang.Exception -> L3b
                        com.sensorsdata.analytics.android.sdk.SensorsDataAPI r0 = com.sensorsdata.analytics.android.sdk.SensorsDataAPI.sharedInstance()     // Catch: java.lang.Exception -> L3b
                        java.lang.String r2 = "$AppClick"
                        r0.trackAutoEvent(r2, r4, r1)     // Catch: java.lang.Exception -> L3b
                        goto Lda
                    Ld7:
                        com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r0)
                    Lda:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper.AnonymousClass2.run():void");
                }
            });
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    public static void trackViewOnClick(View view, boolean z) {
        if (view == null) {
            return;
        }
        try {
            if (SensorsDataAPI.sharedInstance().isAutoTrackEnabled() && !SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK)) {
                Activity activityFromContext = AopUtil.getActivityFromContext(view.getContext(), view);
                if (activityFromContext == null || !SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(activityFromContext.getClass())) {
                    Object fragmentFromView = AopUtil.getFragmentFromView(view, activityFromContext);
                    if ((fragmentFromView != null && SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(fragmentFromView.getClass())) || AopUtil.isViewIgnored(view) || SensorsDataUtils.isDoubleClick(view) || KeyboardViewUtil.isKeyboardView(view)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    if (AopUtil.injectClickInfo(view, jSONObject, z)) {
                        SensorsDataAPI.sharedInstance().trackAutoEvent(AopConstants.APP_CLICK_EVENT_NAME, jSONObject, AopUtil.addViewPathProperties(activityFromContext, view, jSONObject));
                    }
                }
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    public static void loadUrl(View view, String str, Map<String, String> map) {
        loadUrl2(view, str, map);
        invokeWebViewLoad(view, "loadUrl", new Object[]{str, map}, new Class[]{String.class, Map.class});
    }

    public static void loadUrl2(View view, String str, Map<String, String> map) {
        if (view == null) {
            SALog.i(TAG, "WebView has not initialized.");
        } else {
            setupH5Bridge(view);
        }
    }
}
