package com.sensorsdata.analytics.android.sdk.visual;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.fragment.app.FragmentTransaction;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.util.AppInfoUtils;
import com.sensorsdata.analytics.android.sdk.visual.model.SnapInfo;
import com.sensorsdata.analytics.android.sdk.visual.snap.EditProtocol;
import com.sensorsdata.analytics.android.sdk.visual.snap.EditState;
import com.sensorsdata.analytics.android.sdk.visual.snap.ResourceReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
/* loaded from: classes3.dex */
public abstract class AbstractViewCrawler implements VTrack {
    private static final int MESSAGE_SEND_STATE_FOR_EDITING = 1;
    private static final String TAG = "SA.AbstractViewCrawler";
    public static final String TYPE_HEAT_MAP = "heat_map";
    public static final String TYPE_VISUAL = "visual";
    private final Activity mActivity;
    private String mAppVersion;
    private final EditState mEditState;
    private String mFeatureCode;
    private final LifecycleCallbacks mLifecycleCallbacks;
    private final Handler mMainThreadHandler;
    private final ViewCrawlerHandler mMessageThreadHandler;
    private String mPostUrl;
    private boolean mServiceRunning = false;
    private String mType;

    @TargetApi(14)
    /* loaded from: classes3.dex */
    public class LifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            AbstractViewCrawler.this.mEditState.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            AbstractViewCrawler.this.mEditState.add(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        private LifecycleCallbacks() {
        }
    }

    /* loaded from: classes3.dex */
    public class ViewCrawlerHandler extends Handler {
        private String mAppId;
        private StringBuilder mLastImageHash;
        private final EditProtocol mProtocol;
        private final String mSDKVersion;
        private ViewSnapshot mSnapshot;
        private boolean mUseGzip;

        private void onSnapFinished(SnapInfo snapInfo) {
            if (snapInfo != null && !WebNodesManager.getInstance().hasWebView()) {
                WebNodesManager.getInstance().clear();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:129:0x01a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:131:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:133:0x01c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:138:0x01b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:140:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:143:0x01bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:145:0x017b A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:95:0x0185 A[Catch: Exception -> 0x0156, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x0156, blocks: (B:70:0x0152, B:95:0x0185), top: B:136:0x0022 }] */
        /* JADX WARN: Removed duplicated region for block: B:97:0x018a  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x019e  */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v25 */
        /* JADX WARN: Type inference failed for: r1v26 */
        /* JADX WARN: Type inference failed for: r1v27 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0157 -> B:135:0x0188). Please submit an issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void postSnapshot(java.io.ByteArrayOutputStream r12) {
            /*
                Method dump skipped, instructions count: 463
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.visual.AbstractViewCrawler.ViewCrawlerHandler.postSnapshot(java.io.ByteArrayOutputStream):void");
        }

        /* JADX WARN: Can't wrap try/catch for region: R(21:9|(2:10|11)|(9:13|14|15|16|17|(1:19)|20|(1:22)|23)|24|(2:275|276)|26|27|(21:218|219|220|221|222|223|224|225|226|227|228|229|230|(1:232)|233|(1:235)|236|238|239|241|242)(6:29|30|31|32|33|34)|(13:35|36|(2:38|39)(1:200)|40|(1:42)|199|44|(1:46)|47|(1:49)|50|(1:52)|53)|(3:142|143|(4:145|(4:147|(1:149)|150|(1:152))|153|(14:157|(5:(1:161)|168|(7:170|171|172|173|(4:175|176|177|178)(1:184)|179|180)(2:188|189)|181|158)|190|191|56|57|(2:79|80)|(2:74|75)|(2:61|62)|66|67|68|69|70)))|55|56|57|(0)|(0)|(0)|66|67|68|69|70) */
        /* JADX WARN: Can't wrap try/catch for region: R(33:9|(2:10|11)|(9:13|14|15|16|17|(1:19)|20|(1:22)|23)|24|(2:275|276)|26|27|(21:218|219|220|221|222|223|224|225|226|227|228|229|230|(1:232)|233|(1:235)|236|238|239|241|242)(6:29|30|31|32|33|34)|35|36|(2:38|39)(1:200)|40|(1:42)|199|44|(1:46)|47|(1:49)|50|(1:52)|53|(3:142|143|(4:145|(4:147|(1:149)|150|(1:152))|153|(14:157|(5:(1:161)|168|(7:170|171|172|173|(4:175|176|177|178)(1:184)|179|180)(2:188|189)|181|158)|190|191|56|57|(2:79|80)|(2:74|75)|(2:61|62)|66|67|68|69|70)))|55|56|57|(0)|(0)|(0)|66|67|68|69|70) */
        /* JADX WARN: Code restructure failed: missing block: B:100:0x0398, code lost:
            if (android.text.TextUtils.isEmpty(r4) == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:176:0x063f, code lost:
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:177:0x0640, code lost:
            com.sensorsdata.analytics.android.sdk.SALog.i(com.sensorsdata.analytics.android.sdk.visual.AbstractViewCrawler.TAG, r17, r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:181:0x065b, code lost:
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:182:0x065c, code lost:
            r10 = r17;
            r8 = r18;
            r2 = r19;
            r4 = r20;
            r1 = r0;
            r14 = r6;
         */
        /* JADX WARN: Removed duplicated region for block: B:105:0x03b7 A[Catch: all -> 0x0298, IOException -> 0x02a5, TRY_ENTER, TRY_LEAVE, TryCatch #39 {IOException -> 0x02a5, all -> 0x0298, blocks: (B:63:0x0265, B:94:0x0364, B:99:0x038c, B:105:0x03b7, B:108:0x03da, B:111:0x0419, B:118:0x044e, B:120:0x0458, B:121:0x0477, B:123:0x0481, B:132:0x04c8), top: B:313:0x0265 }] */
        /* JADX WARN: Removed duplicated region for block: B:108:0x03da A[Catch: all -> 0x0298, IOException -> 0x02a5, TRY_ENTER, TRY_LEAVE, TryCatch #39 {IOException -> 0x02a5, all -> 0x0298, blocks: (B:63:0x0265, B:94:0x0364, B:99:0x038c, B:105:0x03b7, B:108:0x03da, B:111:0x0419, B:118:0x044e, B:120:0x0458, B:121:0x0477, B:123:0x0481, B:132:0x04c8), top: B:313:0x0265 }] */
        /* JADX WARN: Removed duplicated region for block: B:111:0x0419 A[Catch: all -> 0x0298, IOException -> 0x02a5, TRY_ENTER, TRY_LEAVE, TryCatch #39 {IOException -> 0x02a5, all -> 0x0298, blocks: (B:63:0x0265, B:94:0x0364, B:99:0x038c, B:105:0x03b7, B:108:0x03da, B:111:0x0419, B:118:0x044e, B:120:0x0458, B:121:0x0477, B:123:0x0481, B:132:0x04c8), top: B:313:0x0265 }] */
        /* JADX WARN: Removed duplicated region for block: B:251:0x0630 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:257:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:261:0x0718 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:263:0x0616 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:265:0x06d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:268:0x0623 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:272:0x06e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:276:0x06cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:278:0x043a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:289:0x070d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:294:0x0702 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:305:0x01a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0318  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x0364 A[Catch: all -> 0x0298, IOException -> 0x02a5, TRY_ENTER, TRY_LEAVE, TryCatch #39 {IOException -> 0x02a5, all -> 0x0298, blocks: (B:63:0x0265, B:94:0x0364, B:99:0x038c, B:105:0x03b7, B:108:0x03da, B:111:0x0419, B:118:0x044e, B:120:0x0458, B:121:0x0477, B:123:0x0481, B:132:0x04c8), top: B:313:0x0265 }] */
        /* JADX WARN: Removed duplicated region for block: B:96:0x0386  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x038c A[Catch: all -> 0x0298, IOException -> 0x02a5, TRY_ENTER, TRY_LEAVE, TryCatch #39 {IOException -> 0x02a5, all -> 0x0298, blocks: (B:63:0x0265, B:94:0x0364, B:99:0x038c, B:105:0x03b7, B:108:0x03da, B:111:0x0419, B:118:0x044e, B:120:0x0458, B:121:0x0477, B:123:0x0481, B:132:0x04c8), top: B:313:0x0265 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void sendSnapshot() {
            /*
                Method dump skipped, instructions count: 1841
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.visual.AbstractViewCrawler.ViewCrawlerHandler.sendSnapshot():void");
        }

        private byte[] slurp(InputStream inputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[FragmentTransaction.TRANSIT_EXIT_MASK];
            while (true) {
                int read = inputStream.read(bArr, 0, FragmentTransaction.TRANSIT_EXIT_MASK);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                sendSnapshot();
            }
        }

        public void start() {
        }

        private ViewCrawlerHandler(Context context, Looper looper, String str) {
            super(looper);
            this.mSnapshot = null;
            this.mProtocol = new EditProtocol(new ResourceReader.Ids(str, context));
            this.mLastImageHash = new StringBuilder();
            this.mUseGzip = true;
            this.mAppId = AppInfoUtils.getProcessName(context);
            this.mSDKVersion = SensorsDataAPI.sharedInstance().getSDKVersion();
        }
    }

    public AbstractViewCrawler(Activity activity, String str, String str2, String str3, String str4) {
        this.mActivity = activity;
        this.mFeatureCode = str2;
        EditState editState = new EditState();
        this.mEditState = editState;
        this.mType = str4;
        editState.add(activity);
        this.mLifecycleCallbacks = new LifecycleCallbacks();
        try {
            this.mPostUrl = URLDecoder.decode(str3, "UTF-8");
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
        ((Application) this.mActivity.getApplicationContext()).registerActivityLifecycleCallbacks(this.mLifecycleCallbacks);
        try {
            this.mAppVersion = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            this.mAppVersion = "";
        }
        HandlerThread handlerThread = new HandlerThread(VisualizedAutoTrackViewCrawler.class.getCanonicalName(), 10);
        handlerThread.start();
        this.mMessageThreadHandler = new ViewCrawlerHandler(this.mActivity, handlerThread.getLooper(), str);
        this.mMainThreadHandler = new Handler(Looper.getMainLooper());
    }

    @Override // com.sensorsdata.analytics.android.sdk.visual.VTrack
    public boolean isServiceRunning() {
        return this.mServiceRunning;
    }

    @Override // com.sensorsdata.analytics.android.sdk.visual.VTrack
    public void startUpdates() {
        try {
            if (!TextUtils.isEmpty(this.mFeatureCode) && !TextUtils.isEmpty(this.mPostUrl)) {
                ((Application) this.mActivity.getApplicationContext()).registerActivityLifecycleCallbacks(this.mLifecycleCallbacks);
                this.mMessageThreadHandler.start();
                ViewCrawlerHandler viewCrawlerHandler = this.mMessageThreadHandler;
                viewCrawlerHandler.sendMessage(viewCrawlerHandler.obtainMessage(1));
                this.mServiceRunning = true;
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    @Override // com.sensorsdata.analytics.android.sdk.visual.VTrack
    public void stopUpdates(boolean z) {
        if (z) {
            try {
                this.mFeatureCode = null;
                this.mPostUrl = null;
            } catch (Exception e) {
                SALog.printStackTrace(e);
                return;
            }
        }
        this.mMessageThreadHandler.removeMessages(1);
        ((Application) this.mActivity.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.mLifecycleCallbacks);
        this.mServiceRunning = false;
    }
}
