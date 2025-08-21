package com.sensorsdata.analytics.android.sdk.visual;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.sensorsdata.analytics.android.sdk.AppStateManager;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.util.AopUtil;
import com.sensorsdata.analytics.android.sdk.util.Base64Coder;
import com.sensorsdata.analytics.android.sdk.util.DeviceUtils;
import com.sensorsdata.analytics.android.sdk.util.ReflectUtil;
import com.sensorsdata.analytics.android.sdk.util.SADisplayUtil;
import com.sensorsdata.analytics.android.sdk.util.ViewUtil;
import com.sensorsdata.analytics.android.sdk.util.WindowHelper;
import com.sensorsdata.analytics.android.sdk.visual.model.SnapInfo;
import com.sensorsdata.analytics.android.sdk.visual.model.ViewNode;
import com.sensorsdata.analytics.android.sdk.visual.model.WebNode;
import com.sensorsdata.analytics.android.sdk.visual.model.WebNodeInfo;
import com.sensorsdata.analytics.android.sdk.visual.snap.Caller;
import com.sensorsdata.analytics.android.sdk.visual.snap.PropertyDescription;
import com.sensorsdata.analytics.android.sdk.visual.snap.ResourceIds;
import com.sensorsdata.analytics.android.sdk.visual.snap.SnapCache;
import com.sensorsdata.analytics.android.sdk.visual.snap.SoftWareCanvas;
import com.sensorsdata.analytics.android.sdk.visual.util.Dispatcher;
import com.sensorsdata.analytics.android.sdk.visual.util.VisualUtil;
import io.intercom.android.sdk.models.carousel.VerticalAlignment;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class ViewSnapshot {
    private static final int JS_NOT_INTEGRATED_ALERT_TIME_OUT = 5000;
    private static final int MAX_CLASS_NAME_CACHE_SIZE = 255;
    private static final String TAG = "SA.ViewSnapshot";
    private AlertRunnable mAlertRunnable;
    private final Handler mMainThreadHandler;
    private final List<PropertyDescription> mProperties;
    private final ResourceIds mResourceIds;
    private SnapInfo mSnapInfo = new SnapInfo();
    private final RootViewFinder mRootViewFinder = new RootViewFinder();
    private final ClassNameCache mClassnameCache = new ClassNameCache(255);

    /* loaded from: classes3.dex */
    public static class AlertRunnable implements Runnable {
        private String url;

        public AlertRunnable(String str) {
            this.url = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (WebNodesManager.getInstance().getWebNodes(this.url) == null) {
                SALog.i(ViewSnapshot.TAG, "H5 page is not integrated Web JS SDK");
                Context context = SensorsDataAPI.sharedInstance().getContext();
                String stringResource = SADisplayUtil.getStringResource(context, com.sensorsdata.analytics.android.sdk.R.string.sensors_analytics_visual_sa_h5);
                String stringResource2 = SADisplayUtil.getStringResource(context, com.sensorsdata.analytics.android.sdk.R.string.sensors_analytics_visual_sa_h5_error);
                String stringResource3 = SADisplayUtil.getStringResource(context, com.sensorsdata.analytics.android.sdk.R.string.sensors_analytics_visual_sa_h5_error_link);
                WebNodesManager.getInstance().handlerFailure(this.url, "{\"callType\":\"app_alert\",\"data\":[{\"title\":\"" + stringResource + "\",\"message\":\"" + stringResource2 + "\",\"link_text\":\"" + stringResource3 + "\",\"link_url\":\"https://manual.sensorsdata.cn/sa/latest/tech_sdk_client_web_use-7545346.html\"}]}");
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class CachedBitmap {
        private String mImageHash = "";
        private final Paint mPaint = new Paint(2);
        private Bitmap mCached = null;

        private static byte[] concat(byte[] bArr, byte[] bArr2) {
            byte[] bArr3 = new byte[bArr.length + bArr2.length];
            System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
            System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
            return bArr3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getImageHash() {
            return this.mImageHash;
        }

        private String toHex(byte[] bArr) {
            String str = "";
            for (int i = 0; i < bArr.length; i++) {
                str = (str + "0123456789ABCDEF".charAt((bArr[i] >> 4) & 15)) + "0123456789ABCDEF".charAt(bArr[i] & 15);
            }
            return str;
        }

        public synchronized void recreate(int i, int i2, int i3, Bitmap bitmap) {
            byte[] bytes;
            byte[] bytes2;
            Bitmap bitmap2 = this.mCached;
            if (bitmap2 == null || bitmap2.getWidth() != i || this.mCached.getHeight() != i2) {
                this.mCached = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                Bitmap bitmap3 = this.mCached;
                if (bitmap3 != null) {
                    bitmap3.setDensity(i3);
                }
            }
            if (this.mCached != null) {
                new Canvas(this.mCached).drawBitmap(bitmap, 0.0f, 0.0f, this.mPaint);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    this.mCached.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    String lastWebNodeMsg = WebNodesManager.getInstance().getLastWebNodeMsg();
                    if (!TextUtils.isEmpty(lastWebNodeMsg) && (bytes2 = lastWebNodeMsg.getBytes()) != null && bytes2.length > 0) {
                        byteArray = concat(byteArray, bytes2);
                    }
                    String lastDebugInfo = VisualizedAutoTrackService.getInstance().getLastDebugInfo();
                    if (!TextUtils.isEmpty(lastDebugInfo) && (bytes = lastDebugInfo.getBytes()) != null && bytes.length > 0) {
                        byteArray = concat(byteArray, bytes);
                    }
                    this.mImageHash = toHex(MessageDigest.getInstance(SameMD5.TAG).digest(byteArray));
                } catch (Exception e) {
                    SALog.i(ViewSnapshot.TAG, "CachedBitmap.recreate;Create image_hash error=" + e);
                }
            }
        }

        public synchronized void writeBitmapJSON(Bitmap.CompressFormat compressFormat, int i, OutputStream outputStream) throws IOException {
            try {
                Bitmap bitmap = this.mCached;
                if (bitmap != null && bitmap.getWidth() != 0 && this.mCached.getHeight() != 0) {
                    outputStream.write(34);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    this.mCached.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    byteArrayOutputStream.flush();
                    outputStream.write(new String(Base64Coder.encode(byteArrayOutputStream.toByteArray())).getBytes());
                    outputStream.write(34);
                }
                outputStream.write("null".getBytes());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"NewApi"})
    /* loaded from: classes3.dex */
    public static class ClassNameCache extends LruCache<Class<?>, String> {
        public ClassNameCache(int i) {
            super(i);
        }

        @Override // android.util.LruCache
        public String create(Class<?> cls) {
            return cls.getCanonicalName();
        }
    }

    /* loaded from: classes3.dex */
    public static class RootViewFinder implements Callable<List<RootViewInfo>> {
        private final int mClientDensity = 160;
        private final List<RootViewInfo> mRootViews = new ArrayList();
        private final CachedBitmap mCachedBitmap = new CachedBitmap();

        private void scaleBitmap(RootViewInfo rootViewInfo, Bitmap bitmap) {
            float f = 1.0f;
            if (bitmap != null) {
                int density = bitmap.getDensity();
                if (density != 0) {
                    f = 160.0f / density;
                }
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int width2 = (int) ((bitmap.getWidth() * f) + 0.5d);
                int height2 = (int) ((bitmap.getHeight() * f) + 0.5d);
                if (width > 0 && height > 0 && width2 > 0 && height2 > 0) {
                    this.mCachedBitmap.recreate(width2, height2, 160, bitmap);
                }
            }
            rootViewInfo.scale = f;
            rootViewInfo.screenshot = this.mCachedBitmap;
        }

        public Bitmap mergeViewLayers(View[] viewArr, RootViewInfo rootViewInfo) {
            boolean z;
            int width = rootViewInfo.rootView.getWidth();
            int height = rootViewInfo.rootView.getHeight();
            if (width == 0 || height == 0) {
                int[] deviceSize = DeviceUtils.getDeviceSize(SensorsDataAPI.sharedInstance().getContext());
                width = deviceSize[0];
                height = deviceSize[1];
                if (width == 0 || height == 0) {
                    return null;
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            SoftWareCanvas softWareCanvas = new SoftWareCanvas(createBitmap);
            int[] iArr = new int[2];
            if (ViewUtil.getMainWindowCount(viewArr) > 1) {
                z = true;
            } else {
                z = false;
            }
            WindowHelper.init();
            ViewUtil.invalidateLayerTypeView(viewArr);
            boolean z2 = false;
            for (View view : viewArr) {
                if (view.getVisibility() == 0 && view.getWidth() != 0 && view.getHeight() != 0 && ViewUtil.isWindowNeedTraverse(view, WindowHelper.getWindowPrefix(view), z)) {
                    softWareCanvas.save();
                    if (!WindowHelper.isMainWindow(view)) {
                        view.getLocationOnScreen(iArr);
                        softWareCanvas.translate(iArr[0], iArr[1]);
                        if (WindowHelper.isDialogOrPopupWindow(view) && !z2) {
                            Paint paint = new Paint();
                            paint.setColor(-1610612736);
                            softWareCanvas.drawRect(-iArr[0], -iArr[1], softWareCanvas.getWidth(), softWareCanvas.getHeight(), paint);
                            z2 = true;
                        }
                    }
                    view.draw(softWareCanvas);
                    softWareCanvas.restoreToCount(1);
                }
            }
            softWareCanvas.destroy();
            return createBitmap;
        }

        @Override // java.util.concurrent.Callable
        public List<RootViewInfo> call() throws Exception {
            this.mRootViews.clear();
            try {
                Activity foregroundActivity = AppStateManager.getInstance().getForegroundActivity();
                if (foregroundActivity != null) {
                    JSONObject buildTitleAndScreenName = AopUtil.buildTitleAndScreenName(foregroundActivity);
                    VisualUtil.mergeRnScreenNameAndTitle(buildTitleAndScreenName);
                    String optString = buildTitleAndScreenName.optString(AopConstants.SCREEN_NAME);
                    String optString2 = buildTitleAndScreenName.optString(AopConstants.TITLE);
                    Window window = foregroundActivity.getWindow();
                    Bitmap bitmap = null;
                    View rootView = (window == null || !window.isActive()) ? null : window.getDecorView().getRootView();
                    if (rootView == null) {
                        return this.mRootViews;
                    }
                    RootViewInfo rootViewInfo = new RootViewInfo(optString, optString2, rootView);
                    View[] sortedWindowViews = WindowHelper.getSortedWindowViews();
                    if (sortedWindowViews != null && sortedWindowViews.length > 0) {
                        bitmap = mergeViewLayers(sortedWindowViews, rootViewInfo);
                        for (View view : sortedWindowViews) {
                            if (view.getWindowVisibility() == 0 && view.getVisibility() == 0 && view.getWidth() != 0 && view.getHeight() != 0 && !TextUtils.equals(WindowHelper.getWindowPrefix(view), WindowHelper.getMainWindowPrefix()) && !WindowHelper.isCustomWindow(view)) {
                                RootViewInfo rootViewInfo2 = new RootViewInfo(optString, optString2, view.getRootView());
                                scaleBitmap(rootViewInfo2, bitmap);
                                this.mRootViews.add(rootViewInfo2);
                            }
                        }
                    }
                    if (this.mRootViews.size() == 0) {
                        scaleBitmap(rootViewInfo, bitmap);
                        this.mRootViews.add(rootViewInfo);
                    }
                }
            } catch (Throwable th) {
                SALog.d(ViewSnapshot.TAG, "" + th);
            }
            return this.mRootViews;
        }
    }

    /* loaded from: classes3.dex */
    public static class RootViewInfo {
        final String activityTitle;
        final View rootView;
        final String screenName;
        CachedBitmap screenshot = null;
        float scale = 1.0f;

        public RootViewInfo(String str, String str2, View view) {
            this.screenName = str;
            this.activityTitle = str2;
            this.rootView = view;
        }
    }

    public ViewSnapshot(List<PropertyDescription> list, ResourceIds resourceIds, Handler handler) {
        this.mProperties = list;
        this.mResourceIds = resourceIds;
        this.mMainThreadHandler = handler;
    }

    private void addProperties(JSONObject jSONObject, View view) throws Exception {
        Caller caller;
        Object applyMethod;
        jSONObject.put("importantForAccessibility", true);
        Class<?> cls = view.getClass();
        for (PropertyDescription propertyDescription : this.mProperties) {
            if (propertyDescription.targetClass.isAssignableFrom(cls) && (caller = propertyDescription.accessor) != null && (applyMethod = caller.applyMethod(view)) != null) {
                if (applyMethod instanceof Number) {
                    jSONObject.put(propertyDescription.name, (Number) applyMethod);
                } else if (applyMethod instanceof Boolean) {
                    boolean booleanValue = ((Boolean) applyMethod).booleanValue();
                    if ("clickable".equals(propertyDescription.name)) {
                        if (VisualUtil.isSupportClick(view)) {
                            booleanValue = true;
                        } else if (VisualUtil.isForbiddenClick(view)) {
                            booleanValue = false;
                        }
                    }
                    jSONObject.put(propertyDescription.name, booleanValue);
                } else if (applyMethod instanceof ColorStateList) {
                    jSONObject.put(propertyDescription.name, Integer.valueOf(((ColorStateList) applyMethod).getDefaultColor()));
                } else if (applyMethod instanceof Drawable) {
                    Drawable drawable = (Drawable) applyMethod;
                    Rect bounds = drawable.getBounds();
                    JSONObject jSONObject2 = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    for (Class<?> cls2 = drawable.getClass(); cls2 != Object.class && cls2 != null; cls2 = cls2.getSuperclass()) {
                        jSONArray.put(SnapCache.getInstance().getCanonicalName(cls2));
                    }
                    jSONObject2.put("classes", jSONArray);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("left", bounds.left);
                    jSONObject3.put("right", bounds.right);
                    jSONObject3.put(VerticalAlignment.TOP, bounds.top);
                    jSONObject3.put(VerticalAlignment.BOTTOM, bounds.bottom);
                    jSONObject2.put("dimensions", jSONObject3);
                    if (drawable instanceof ColorDrawable) {
                        jSONObject2.put(TtmlNode.ATTR_TTS_COLOR, ((ColorDrawable) drawable).getColor());
                    }
                    jSONObject.put(propertyDescription.name, jSONObject2);
                } else {
                    jSONObject.put(propertyDescription.name, applyMethod.toString());
                }
            }
        }
    }

    private String getResName(View view) {
        int id = view.getId();
        if (-1 == id) {
            return null;
        }
        return this.mResourceIds.nameForId(id);
    }

    private void getVisibleRect(View view, Rect rect, boolean z) {
        if (z) {
            view.getGlobalVisibleRect(rect);
            return;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        SnapCache.getInstance().setLocalVisibleRect(view, Boolean.valueOf(view.getLocalVisibleRect(rect)));
        rect.offset(iArr[0], iArr[1]);
    }

    private boolean isSnapShotUpdated(String str, StringBuilder sb) {
        boolean z;
        boolean z2;
        if (str != null && sb != null) {
            z = str.equals(sb.toString());
        } else {
            z = false;
        }
        if (z && !WebNodesManager.getInstance().hasH5AlertInfo()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (sb != null) {
            sb.delete(0, sb.length()).append(str);
        }
        return z2;
    }

    private void mergeWebViewNodes(JSONArray jSONArray, WebNode webNode, View view, float f) {
        boolean z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("hashCode", webNode.getId() + view.hashCode());
            int i = 0;
            jSONObject.put("index", 0);
            if (!TextUtils.isEmpty(webNode.get$element_selector())) {
                jSONObject.put("element_selector", webNode.get$element_selector());
            }
            if (!TextUtils.isEmpty(webNode.get$element_content())) {
                jSONObject.put("element_content", webNode.get$element_content());
            }
            SnapInfo snapInfo = this.mSnapInfo;
            int i2 = snapInfo.elementLevel + 1;
            snapInfo.elementLevel = i2;
            jSONObject.put("element_level", i2);
            jSONObject.put("h5_title", webNode.get$title());
            if (f == 0.0f) {
                f = webNode.getScale();
            }
            jSONObject.put("left", webNode.getLeft() * f);
            jSONObject.put(VerticalAlignment.TOP, webNode.getTop() * f);
            jSONObject.put("width", (int) (webNode.getWidth() * f));
            jSONObject.put("height", (int) (webNode.getHeight() * f));
            jSONObject.put("scrollX", 0);
            jSONObject.put("scrollY", 0);
            if (webNode.getOriginTop() * f <= view.getHeight() && webNode.getOriginLeft() * f <= view.getWidth()) {
                z = true;
            } else {
                z = false;
            }
            if (!webNode.isVisibility() || !z) {
                i = 8;
            }
            jSONObject.put("visibility", i);
            jSONObject.put("url", webNode.get$url());
            jSONObject.put("clickable", webNode.isEnable_click());
            jSONObject.put("importantForAccessibility", true);
            jSONObject.put("is_h5", true);
            jSONObject.put("is_list_view", webNode.isIs_list_view());
            jSONObject.put("element_path", webNode.get$element_path());
            jSONObject.put("tag_name", webNode.getTagName());
            if (!TextUtils.isEmpty(webNode.get$element_position())) {
                jSONObject.put("element_position", webNode.get$element_position());
            }
            this.mSnapInfo.webLibVersion = webNode.getLib_version();
            jSONObject.put("list_selector", webNode.getList_selector());
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(webNode.getTagName());
            Class<?> cls = view.getClass();
            do {
                jSONArray2.put(SnapCache.getInstance().getCanonicalName(cls));
                cls = cls.getSuperclass();
                if (cls == Object.class) {
                    break;
                }
            } while (cls != null);
            jSONObject.put("classes", jSONArray2);
            List<String> subelements = webNode.getSubelements();
            JSONArray jSONArray3 = new JSONArray();
            if (subelements != null && subelements.size() > 0) {
                Iterator<String> it2 = subelements.iterator();
                while (it2.hasNext()) {
                    jSONArray3.put(it2.next() + view.hashCode());
                }
            }
            jSONObject.put("subviews", jSONArray3);
            jSONArray.put(jSONObject);
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    private void reset() {
        this.mSnapInfo = new SnapInfo();
    }

    private void snapshotView(JSONArray jSONArray, final View view, int i) throws Exception {
        if (ViewUtil.isViewSelfVisible(view)) {
            int i2 = this.mSnapInfo.elementLevel;
            ArrayList<String> arrayList = null;
            if (ViewUtil.instanceOfWebView(view)) {
                this.mSnapInfo.isWebView = true;
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                try {
                    view.post(new Runnable() { // from class: com.sensorsdata.analytics.android.sdk.visual.ViewSnapshot.1
                        @Override // java.lang.Runnable
                        public void run() {
                            String str = (String) ReflectUtil.callMethod(view, "getUrl", new Object[0]);
                            if (!TextUtils.isEmpty(str)) {
                                ViewSnapshot.this.mSnapInfo.webViewUrl = str;
                                Float f = (Float) ReflectUtil.callMethod(view, "getScale", new Object[0]);
                                if (f != null) {
                                    ViewSnapshot.this.mSnapInfo.webViewScale = f.floatValue();
                                }
                                countDownLatch.countDown();
                                SensorsDataAutoTrackHelper.loadUrl(view, "javascript:window.sensorsdata_app_call_js('visualized')");
                                return;
                            }
                            countDownLatch.countDown();
                        }
                    });
                } catch (Exception e) {
                    SALog.printStackTrace(e);
                }
                try {
                    countDownLatch.await(500L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e2) {
                    SALog.printStackTrace(e2);
                }
                SALog.i(TAG, "WebView url: " + this.mSnapInfo.webViewUrl);
                if (!TextUtils.isEmpty(this.mSnapInfo.webViewUrl)) {
                    WebNodeInfo webNodes = WebNodesManager.getInstance().getWebNodes(this.mSnapInfo.webViewUrl);
                    if (webNodes != null) {
                        if (webNodes.getStatus() == WebNodeInfo.Status.SUCCESS) {
                            List<WebNode> webNodes2 = webNodes.getWebNodes();
                            if (webNodes2 != null && webNodes2.size() > 0) {
                                arrayList = new ArrayList();
                                for (WebNode webNode : webNodes2) {
                                    mergeWebViewNodes(jSONArray, webNode, view, this.mSnapInfo.webViewScale);
                                    if (webNode.isRootView()) {
                                        arrayList.add(webNode.getId() + view.hashCode());
                                    }
                                }
                            }
                        } else if (webNodes.getStatus() == WebNodeInfo.Status.FAILURE) {
                            this.mSnapInfo.alertInfos = webNodes.getAlertInfos();
                        }
                    } else {
                        if (this.mAlertRunnable == null) {
                            this.mAlertRunnable = new AlertRunnable(this.mSnapInfo.webViewUrl);
                        }
                        Dispatcher.getInstance().postDelayed(this.mAlertRunnable, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                    }
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("hashCode", view.hashCode());
            jSONObject.put("id", view.getId());
            jSONObject.put("index", VisualUtil.getChildIndex(view.getParent(), view));
            if (ViewUtil.instanceOfWebView(view)) {
                jSONObject.put("element_level", i2);
            } else {
                SnapInfo snapInfo = this.mSnapInfo;
                int i3 = snapInfo.elementLevel + 1;
                snapInfo.elementLevel = i3;
                jSONObject.put("element_level", i3);
            }
            jSONObject.put("element_selector", ViewUtil.getElementSelector(view));
            JSONObject screenNameAndTitle = VisualUtil.getScreenNameAndTitle(view, this.mSnapInfo);
            if (screenNameAndTitle != null) {
                String optString = screenNameAndTitle.optString(AopConstants.SCREEN_NAME);
                String optString2 = screenNameAndTitle.optString(AopConstants.TITLE);
                if (!TextUtils.isEmpty(optString)) {
                    jSONObject.put("screen_name", optString);
                }
                if (!TextUtils.isEmpty(optString2)) {
                    jSONObject.put("title", optString2);
                }
            }
            ViewNode viewNode = ViewUtil.getViewNode(view, i, true);
            if (viewNode != null) {
                if (!TextUtils.isEmpty(viewNode.getViewPath())) {
                    jSONObject.put("element_path", viewNode.getViewPath());
                }
                if (!TextUtils.isEmpty(viewNode.getViewPosition())) {
                    jSONObject.put("element_position", viewNode.getViewPosition());
                }
                if (!TextUtils.isEmpty(viewNode.getViewContent()) && VisualUtil.isSupportElementContent(view)) {
                    jSONObject.put("element_content", viewNode.getViewContent());
                }
                jSONObject.put("is_list_view", viewNode.isListView());
            }
            jSONObject.put("sa_id_name", getResName(view));
            try {
                String str = (String) view.getTag(com.sensorsdata.analytics.android.sdk.R.id.sensors_analytics_tag_view_id);
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("sa_id_name", str);
                }
            } catch (Exception e3) {
                SALog.printStackTrace(e3);
            }
            if (!WindowHelper.isMainWindow(view.getRootView())) {
                if (WindowHelper.isDecorView(view.getClass())) {
                    DisplayMetrics displayMetrics = view.getContext().getResources().getDisplayMetrics();
                    int i4 = displayMetrics.widthPixels;
                    int i5 = displayMetrics.heightPixels;
                    jSONObject.put(VerticalAlignment.TOP, view.getTop());
                    jSONObject.put("left", view.getLeft());
                    jSONObject.put("width", i4);
                    jSONObject.put("height", i5);
                } else {
                    ViewParent parent = view.getParent();
                    if (parent != null && WindowHelper.isDecorView(parent.getClass())) {
                        Rect rect = new Rect();
                        getVisibleRect(view, rect, false);
                        jSONObject.put(VerticalAlignment.TOP, rect.top);
                        jSONObject.put("left", rect.left);
                        jSONObject.put("width", rect.width());
                        jSONObject.put("height", rect.height());
                    } else {
                        jSONObject.put(VerticalAlignment.TOP, view.getTop());
                        jSONObject.put("left", view.getLeft());
                        jSONObject.put("width", view.getWidth());
                        jSONObject.put("height", view.getHeight());
                    }
                }
            } else {
                jSONObject.put(VerticalAlignment.TOP, view.getTop());
                jSONObject.put("left", view.getLeft());
                jSONObject.put("width", view.getWidth());
                jSONObject.put("height", view.getHeight());
            }
            int scrollX = view.getScrollX();
            if ((view instanceof TextView) && ((TextView) view).getMaxLines() == 1) {
                scrollX = 0;
            }
            if (ViewUtil.instanceOfX5WebView(view)) {
                try {
                    jSONObject.put("scrollX", (Integer) ReflectUtil.callMethod(view, "getWebScrollX", new Object[0]));
                    jSONObject.put("scrollY", (Integer) ReflectUtil.callMethod(view, "getWebScrollY", new Object[0]));
                } catch (Exception e4) {
                    SALog.printStackTrace(e4);
                }
            } else {
                jSONObject.put("scrollX", scrollX);
                jSONObject.put("scrollY", view.getScrollY());
            }
            jSONObject.put("visibility", VisualUtil.getVisibility(view));
            float translationX = view.getTranslationX();
            float translationY = view.getTranslationY();
            jSONObject.put("translationX", translationX);
            jSONObject.put("translationY", translationY);
            JSONArray jSONArray2 = new JSONArray();
            Class<?> cls = view.getClass();
            do {
                jSONArray2.put(this.mClassnameCache.get(cls));
                cls = cls.getSuperclass();
                if (cls == Object.class) {
                    break;
                }
            } while (cls != null);
            jSONObject.put("classes", jSONArray2);
            addProperties(jSONObject, view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                int[] rules = ((RelativeLayout.LayoutParams) layoutParams).getRules();
                JSONArray jSONArray3 = new JSONArray();
                for (int i6 : rules) {
                    jSONArray3.put(i6);
                }
                jSONObject.put("layoutRules", jSONArray3);
            }
            JSONArray jSONArray4 = new JSONArray();
            if (arrayList != null && arrayList.size() > 0) {
                for (String str2 : arrayList) {
                    jSONArray4.put(str2);
                }
            } else if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = viewGroup.getChildAt(i7);
                    if (childAt != null) {
                        jSONArray4.put(childAt.hashCode());
                    }
                }
            }
            jSONObject.put("subviews", jSONArray4);
            jSONArray.put(jSONObject);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            int childCount2 = viewGroup2.getChildCount();
            for (int i8 = 0; i8 < childCount2; i8++) {
                View childAt2 = viewGroup2.getChildAt(i8);
                if (childAt2 != null) {
                    snapshotView(jSONArray, childAt2, i8);
                }
            }
        }
    }

    private void snapshotViewHierarchy(JSONArray jSONArray, View view) throws Exception {
        reset();
        snapshotView(jSONArray, view, 0);
        WebNodesManager.getInstance().setHasWebView(this.mSnapInfo.isWebView);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.sensorsdata.analytics.android.sdk.visual.model.SnapInfo snapshots(java.io.OutputStream r18, java.lang.StringBuilder r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.visual.ViewSnapshot.snapshots(java.io.OutputStream, java.lang.StringBuilder):com.sensorsdata.analytics.android.sdk.visual.model.SnapInfo");
    }
}
