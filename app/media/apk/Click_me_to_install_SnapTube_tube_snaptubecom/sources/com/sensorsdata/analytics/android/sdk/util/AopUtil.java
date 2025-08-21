package com.sensorsdata.analytics.android.sdk.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.sensorsdata.analytics.android.sdk.AppStateManager;
import com.sensorsdata.analytics.android.sdk.R;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.ScreenAutoTracker;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.SensorsDataFragmentTitle;
import com.sensorsdata.analytics.android.sdk.visual.ViewTreeStatusObservable;
import com.sensorsdata.analytics.android.sdk.visual.model.ViewNode;
import com.sensorsdata.analytics.android.sdk.visual.snap.SnapCache;
import java.lang.reflect.Method;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class AopUtil {
    private static final String TAG = "SA.AopUtil";
    private static List<String> sOSViewPackage = new LinkedList<String>() { // from class: com.sensorsdata.analytics.android.sdk.util.AopUtil.1
        {
            add("android##widget");
            add("android##support##v7##widget");
            add("android##support##design##widget");
            add("android##support##text##emoji##widget");
            add("androidx##appcompat##widget");
            add("androidx##emoji##widget");
            add("androidx##cardview##widget");
            add("com##google##android##material");
        }
    };

    public static ViewNode addViewPathProperties(Activity activity, View view, JSONObject jSONObject) {
        if (view == null || activity == null) {
            return null;
        }
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                SALog.printStackTrace(e);
            }
        }
        if ((SensorsDataAPI.sharedInstance().isHeatMapEnabled() || SensorsDataAPI.sharedInstance().isVisualizedAutoTrackEnabled()) && (SensorsDataAPI.sharedInstance().isHeatMapActivity(activity.getClass()) || SensorsDataAPI.sharedInstance().isVisualizedAutoTrackActivity(activity.getClass()))) {
            String elementSelector = ViewUtil.getElementSelector(view);
            if (!TextUtils.isEmpty(elementSelector)) {
                jSONObject.put(AopConstants.ELEMENT_SELECTOR, elementSelector);
            }
        }
        ViewNode viewNode = ViewTreeStatusObservable.getInstance().getViewNode(view);
        if (viewNode != null) {
            if (!TextUtils.isEmpty(viewNode.getViewPath()) && ((SensorsDataAPI.sharedInstance().isVisualizedAutoTrackEnabled() && SensorsDataAPI.sharedInstance().isVisualizedAutoTrackActivity(activity.getClass())) || (SensorsDataAPI.sharedInstance().isHeatMapEnabled() && SensorsDataAPI.sharedInstance().isHeatMapActivity(activity.getClass())))) {
                jSONObject.put(AopConstants.ELEMENT_PATH, viewNode.getViewPath());
            }
            if (!TextUtils.isEmpty(viewNode.getViewPosition())) {
                jSONObject.put(AopConstants.ELEMENT_POSITION, viewNode.getViewPosition());
            }
            return viewNode;
        }
        return null;
    }

    public static JSONObject buildTitleAndScreenName(Activity activity) {
        JSONObject trackProperties;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AopConstants.SCREEN_NAME, activity.getClass().getCanonicalName());
            String activityTitle = getActivityTitle(activity);
            if (!TextUtils.isEmpty(activityTitle)) {
                jSONObject.put(AopConstants.TITLE, activityTitle);
            }
            if ((activity instanceof ScreenAutoTracker) && (trackProperties = ((ScreenAutoTracker) activity).getTrackProperties()) != null) {
                SensorsDataUtils.mergeJSONObject(trackProperties, jSONObject);
            }
            return jSONObject;
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return new JSONObject();
        }
    }

    public static JSONObject buildTitleNoAutoTrackerProperties(Activity activity) {
        JSONObject trackProperties;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AopConstants.SCREEN_NAME, activity.getClass().getCanonicalName());
            String activityTitle = getActivityTitle(activity);
            if (!TextUtils.isEmpty(activityTitle)) {
                jSONObject.put(AopConstants.TITLE, activityTitle);
            }
            if ((activity instanceof ScreenAutoTracker) && (trackProperties = ((ScreenAutoTracker) activity).getTrackProperties()) != null) {
                if (trackProperties.has(AopConstants.SCREEN_NAME)) {
                    jSONObject.put(AopConstants.SCREEN_NAME, trackProperties.optString(AopConstants.SCREEN_NAME));
                }
                if (trackProperties.has(AopConstants.TITLE)) {
                    jSONObject.put(AopConstants.TITLE, trackProperties.optString(AopConstants.TITLE));
                }
            }
            return jSONObject;
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return new JSONObject();
        }
    }

    private static void exceptionCollect(View view) {
        if (view != null) {
            try {
                SALog.i(TAG, "viewClass:" + view.getClass());
                SALog.i(TAG, "viewId:" + view.getId());
                Activity foregroundActivity = AppStateManager.getInstance().getForegroundActivity();
                if (foregroundActivity != null) {
                    SALog.i(TAG, "currentName:" + foregroundActivity.getClass().getCanonicalName());
                }
                ViewParent parent = view.getParent();
                if (parent != null) {
                    if (parent instanceof View) {
                        SALog.i(TAG, "viewParentClass->ID:" + ((View) parent).getId());
                    }
                } else if ((view instanceof ViewGroup) && ((ViewGroup) view).getChildCount() > 0) {
                    View childAt = ((ViewGroup) view).getChildAt(0);
                    SALog.i(TAG, "childView->ID:" + childAt.getId());
                }
            } catch (Exception unused) {
            }
        }
    }

    public static Activity getActivityFromContext(Context context, View view) {
        Activity activity;
        Object tag;
        Activity activity2 = null;
        if (context == null) {
            return null;
        }
        try {
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                if (context instanceof ContextWrapper) {
                    while (!(context instanceof Activity) && (context instanceof ContextWrapper)) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    }
                }
                if (activity2 != null && view != null && (tag = view.getTag(R.id.sensors_analytics_tag_view_activity)) != null && (tag instanceof Activity)) {
                    return (Activity) tag;
                }
                return activity2;
            }
            activity2 = activity;
            return activity2 != null ? activity2 : activity2;
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return activity2;
        }
    }

    public static Activity getActivityFromFragment(Object obj) {
        try {
            Method method = obj.getClass().getMethod("getActivity", null);
            if (method == null) {
                return null;
            }
            return (Activity) method.invoke(obj, null);
        } catch (Exception unused) {
            return null;
        }
    }

    private static String getActivityTitle(Activity activity) {
        String str;
        PackageManager packageManager;
        if (activity != null) {
            try {
                if (!TextUtils.isEmpty(activity.getTitle())) {
                    str = activity.getTitle().toString();
                } else {
                    str = null;
                }
                String toolbarTitle = SensorsDataUtils.getToolbarTitle(activity);
                if (!TextUtils.isEmpty(toolbarTitle)) {
                    str = toolbarTitle;
                }
                if (TextUtils.isEmpty(str) && (packageManager = activity.getPackageManager()) != null) {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(activity.getComponentName(), 0);
                    if (!TextUtils.isEmpty(activityInfo.loadLabel(packageManager))) {
                        return activityInfo.loadLabel(packageManager).toString();
                    }
                    return str;
                }
                return str;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String getCompoundButtonText(View view) {
        Method method;
        try {
            if (((CompoundButton) view).isChecked()) {
                method = view.getClass().getMethod("getTextOn", null);
            } else {
                method = view.getClass().getMethod("getTextOff", null);
            }
            return (String) method.invoke(view, null);
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    public static Object getFragmentFromView(View view) {
        return getFragmentFromView(view, null);
    }

    public static void getScreenNameAndTitleFromFragment(JSONObject jSONObject, Object obj, Activity activity) {
        String str;
        SensorsDataFragmentTitle sensorsDataFragmentTitle;
        JSONObject trackProperties;
        try {
            String str2 = null;
            if ((obj instanceof ScreenAutoTracker) && (trackProperties = ((ScreenAutoTracker) obj).getTrackProperties()) != null) {
                if (trackProperties.has(AopConstants.SCREEN_NAME)) {
                    str = trackProperties.optString(AopConstants.SCREEN_NAME);
                } else {
                    str = null;
                }
                if (trackProperties.has(AopConstants.TITLE)) {
                    str2 = trackProperties.optString(AopConstants.TITLE);
                }
                SensorsDataUtils.mergeJSONObject(trackProperties, jSONObject);
            } else {
                str = null;
            }
            boolean isEmpty = TextUtils.isEmpty(str2);
            boolean isEmpty2 = TextUtils.isEmpty(str);
            if (isEmpty && obj.getClass().isAnnotationPresent(SensorsDataFragmentTitle.class) && (sensorsDataFragmentTitle = (SensorsDataFragmentTitle) obj.getClass().getAnnotation(SensorsDataFragmentTitle.class)) != null) {
                str2 = sensorsDataFragmentTitle.title();
            }
            boolean isEmpty3 = TextUtils.isEmpty(str2);
            if (isEmpty3 || isEmpty2) {
                if (activity == null) {
                    activity = getActivityFromFragment(obj);
                }
                if (activity != null) {
                    if (isEmpty3) {
                        str2 = SensorsDataUtils.getActivityTitle(activity);
                    }
                    if (isEmpty2) {
                        str = String.format(TimeUtils.SDK_LOCALE, "%s|%s", activity.getClass().getCanonicalName(), obj.getClass().getCanonicalName());
                    }
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put(AopConstants.TITLE, str2);
            }
            if (TextUtils.isEmpty(str)) {
                str = obj.getClass().getCanonicalName();
            }
            jSONObject.put(AopConstants.SCREEN_NAME, str);
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    public static String getViewGroupTypeByReflect(View view) {
        String canonicalName = SnapCache.getInstance().getCanonicalName(view.getClass());
        Class<?> classByName = ReflectUtil.getClassByName("androidx.cardview.widget.CardView");
        if (classByName != null && classByName.isInstance(view)) {
            return getViewType(canonicalName, "CardView");
        }
        Class<?> classByName2 = ReflectUtil.getClassByName("androidx.cardview.widget.CardView");
        if (classByName2 != null && classByName2.isInstance(view)) {
            return getViewType(canonicalName, "CardView");
        }
        Class<?> classByName3 = ReflectUtil.getClassByName("com.google.android.material.navigation.NavigationView");
        if (classByName3 != null && classByName3.isInstance(view)) {
            return getViewType(canonicalName, "NavigationView");
        }
        Class<?> classByName4 = ReflectUtil.getClassByName("com.google.android.material.navigation.NavigationView");
        if (classByName4 != null && classByName4.isInstance(view)) {
            return getViewType(canonicalName, "NavigationView");
        }
        return canonicalName;
    }

    public static String getViewId(View view) {
        String str;
        String str2 = null;
        try {
            str = (String) view.getTag(R.id.sensors_analytics_tag_view_id);
            try {
            } catch (Exception unused) {
                str2 = str;
                if (SALog.isLogEnabled()) {
                    exceptionCollect(view);
                }
                return str2;
            }
        } catch (Exception unused2) {
        }
        if (TextUtils.isEmpty(str) && isValid(view.getId())) {
            str2 = SnapCache.getInstance().getViewId(view);
            if (str2 == null) {
                str2 = view.getContext().getResources().getResourceEntryName(view.getId());
                SnapCache.getInstance().setViewId(view, str2);
            }
            return str2;
        }
        return str;
    }

    public static String getViewText(View view) {
        Class<?> cls;
        CharSequence contentDescription;
        Method method;
        if (view != null && !(view instanceof EditText)) {
            String viewText = SnapCache.getInstance().getViewText(view);
            if (viewText != null) {
                return viewText;
            }
            CharSequence charSequence = null;
            try {
                cls = ReflectUtil.getClassByName("androidx.appcompat.widget.SwitchCompat");
            } catch (Exception unused) {
                cls = null;
            }
            if (cls == null) {
                try {
                    cls = ReflectUtil.getClassByName("androidx.appcompat.widget.SwitchCompat");
                } catch (Exception unused2) {
                }
            }
            try {
                if (view instanceof CheckBox) {
                    contentDescription = ((CheckBox) view).getText();
                } else if (cls != null && cls.isInstance(view)) {
                    if (((CompoundButton) view).isChecked()) {
                        method = view.getClass().getMethod("getTextOn", null);
                    } else {
                        method = view.getClass().getMethod("getTextOff", null);
                    }
                    contentDescription = (String) method.invoke(view, null);
                } else if (view instanceof RadioButton) {
                    contentDescription = ((RadioButton) view).getText();
                } else if (view instanceof ToggleButton) {
                    ToggleButton toggleButton = (ToggleButton) view;
                    if (toggleButton.isChecked()) {
                        contentDescription = toggleButton.getTextOn();
                    } else {
                        contentDescription = toggleButton.getTextOff();
                    }
                } else if (view instanceof Button) {
                    contentDescription = ((Button) view).getText();
                } else if (view instanceof CheckedTextView) {
                    contentDescription = ((CheckedTextView) view).getText();
                } else {
                    if (view instanceof TextView) {
                        TextView textView = (TextView) view;
                        if (ReflectUtil.findField(new String[]{"androidx.appcompat.widget.AppCompatTextView"}, textView, "mPrecomputedTextFuture") == null) {
                            charSequence = textView.getText();
                        }
                    } else if (view instanceof ImageView) {
                        ImageView imageView = (ImageView) view;
                        if (!TextUtils.isEmpty(imageView.getContentDescription())) {
                            charSequence = imageView.getContentDescription().toString();
                        }
                    } else {
                        contentDescription = view.getContentDescription();
                    }
                    contentDescription = charSequence;
                }
                if ((contentDescription == null || contentDescription.equals("")) && (view instanceof TextView)) {
                    contentDescription = ((TextView) view).getHint();
                }
                if (contentDescription != null) {
                    String charSequence2 = contentDescription.toString();
                    SnapCache.getInstance().setViewText(view, charSequence2);
                    return charSequence2;
                }
            } catch (Exception e) {
                SALog.printStackTrace(e);
            }
        }
        return "";
    }

    public static String getViewType(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        if (isOSViewByPackage(str)) {
            return str2;
        }
        return str;
    }

    public static String getViewTypeByReflect(View view) {
        String canonicalName = SnapCache.getInstance().getCanonicalName(view.getClass());
        Class<?> classByName = ReflectUtil.getClassByName("android.widget.Switch");
        if (classByName != null && classByName.isInstance(view)) {
            return getViewType(canonicalName, "Switch");
        }
        Class<?> classByName2 = ReflectUtil.getClassByName("androidx.appcompat.widget.SwitchCompat");
        if (classByName2 != null && classByName2.isInstance(view)) {
            return getViewType(canonicalName, "SwitchCompat");
        }
        Class<?> classByName3 = ReflectUtil.getClassByName("androidx.appcompat.widget.SwitchCompat");
        if (classByName3 != null && classByName3.isInstance(view)) {
            return getViewType(canonicalName, "SwitchCompat");
        }
        return canonicalName;
    }

    public static boolean injectClickInfo(View view, JSONObject jSONObject, boolean z) {
        if (view != null && jSONObject != null) {
            try {
                if (!ViewUtil.isTrackEvent(view, z)) {
                    return false;
                }
                Context context = view.getContext();
                JSONObject jSONObject2 = new JSONObject();
                Activity activityFromContext = getActivityFromContext(context, view);
                String viewId = getViewId(view);
                if (!TextUtils.isEmpty(viewId)) {
                    jSONObject2.put(AopConstants.ELEMENT_ID, viewId);
                }
                ViewNode viewContentAndType = ViewUtil.getViewContentAndType(view);
                String viewContent = viewContentAndType.getViewContent();
                if (!TextUtils.isEmpty(viewContent)) {
                    jSONObject2.put(AopConstants.ELEMENT_CONTENT, viewContent);
                }
                jSONObject2.put(AopConstants.ELEMENT_TYPE, viewContentAndType.getViewType());
                if (activityFromContext != null) {
                    SensorsDataUtils.mergeJSONObject(buildTitleAndScreenName(activityFromContext), jSONObject2);
                }
                Object fragmentFromView = getFragmentFromView(view, activityFromContext);
                if (fragmentFromView != null) {
                    getScreenNameAndTitleFromFragment(jSONObject2, fragmentFromView, activityFromContext);
                }
                JSONObject jSONObject3 = (JSONObject) view.getTag(R.id.sensors_analytics_tag_view_properties);
                if (jSONObject3 != null) {
                    mergeJSONObject(jSONObject3, jSONObject2);
                }
                JSONUtils.mergeDistinctProperty(jSONObject2, jSONObject);
                return true;
            } catch (JSONException e) {
                SALog.printStackTrace(e);
            }
        }
        return false;
    }

    private static boolean isOSViewByPackage(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String replace = str.replace(".", "##");
        for (String str2 : sOSViewPackage) {
            if (replace.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isValid(int i) {
        return (i == -1 || ((-16777216) & i) == 0 || (i & 16711680) == 0) ? false : true;
    }

    public static boolean isViewIgnored(Class cls) {
        if (cls == null) {
            return true;
        }
        try {
            List<Class> ignoredViewTypeList = SensorsDataAPI.sharedInstance().getIgnoredViewTypeList();
            if (ignoredViewTypeList.isEmpty()) {
                return false;
            }
            for (Class cls2 : ignoredViewTypeList) {
                if (cls2.isAssignableFrom(cls)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    public static void mergeJSONObject(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof Date) {
                    jSONObject2.put(next, TimeUtils.formatDate((Date) obj));
                } else {
                    jSONObject2.put(next, obj);
                }
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    private static String traverseParentViewTag(View view) {
        try {
            String str = null;
            for (ViewParent parent = view.getParent(); TextUtils.isEmpty(str) && (parent instanceof View); parent = parent.getParent()) {
                str = (String) ((View) parent).getTag(R.id.sensors_analytics_tag_view_fragment_name);
            }
            return str;
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return "";
        }
    }

    public static String traverseView(StringBuilder sb, ViewGroup viewGroup) {
        if (sb == null) {
            try {
                sb = new StringBuilder();
            } catch (Throwable th) {
                SALog.i(TAG, th.getMessage());
                if (sb != null) {
                    return sb.toString();
                }
                return "";
            }
        }
        if (viewGroup == null) {
            return sb.toString();
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null && childAt.getVisibility() == 0) {
                if (childAt instanceof ViewGroup) {
                    traverseView(sb, (ViewGroup) childAt);
                } else if (!isViewIgnored(childAt)) {
                    String viewText = getViewText(childAt);
                    if (!TextUtils.isEmpty(viewText)) {
                        sb.append(viewText);
                        sb.append("-");
                    }
                }
            }
        }
        return sb.toString();
    }

    public static Object getFragmentFromView(View view, Activity activity) {
        Window window;
        if (view != null) {
            try {
                int i = R.id.sensors_analytics_tag_view_fragment_name;
                String str = (String) view.getTag(i);
                String str2 = (String) view.getTag(R.id.sensors_analytics_tag_view_fragment_name2);
                if (!TextUtils.isEmpty(str2)) {
                    str = str2;
                }
                if (TextUtils.isEmpty(str)) {
                    if (activity == null) {
                        activity = getActivityFromContext(view.getContext(), view);
                    }
                    if (activity != null && (window = activity.getWindow()) != null && window.isActive() && window.getDecorView().getRootView().getTag(i) != null) {
                        str = traverseParentViewTag(view);
                    }
                }
                return FragmentCacheUtil.getFragmentFromCache(str);
            } catch (Exception e) {
                SALog.printStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static boolean isViewIgnored(View view) {
        if (view == null) {
            return true;
        }
        try {
            List<Class> ignoredViewTypeList = SensorsDataAPI.sharedInstance().getIgnoredViewTypeList();
            if (ignoredViewTypeList != null) {
                for (Class cls : ignoredViewTypeList) {
                    if (cls.isAssignableFrom(view.getClass())) {
                        return true;
                    }
                }
            }
            return "1".equals(view.getTag(R.id.sensors_analytics_tag_view_ignored));
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return true;
        }
    }
}
