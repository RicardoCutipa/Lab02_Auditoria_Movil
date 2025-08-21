package net.pubnative;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.LinkedBlockingQueue;
/* loaded from: classes5.dex */
public class AdvertisingIdClient {
    private static final String TAG = "AdvertisingIdClient";
    protected Handler mHandler;
    protected Listener mListener;

    /* loaded from: classes5.dex */
    public class AdInfo {
        private final String mAdvertisingId;
        private final boolean mLimitAdTrackingEnabled;

        public AdInfo(String str, boolean z) {
            this.mAdvertisingId = str;
            this.mLimitAdTrackingEnabled = z;
        }

        public String getId() {
            return this.mAdvertisingId;
        }

        public boolean isLimitAdTrackingEnabled() {
            return this.mLimitAdTrackingEnabled;
        }
    }

    /* loaded from: classes5.dex */
    public class AdvertisingConnection implements ServiceConnection {
        boolean retrieved = false;
        private final LinkedBlockingQueue<IBinder> queue = new LinkedBlockingQueue<>(1);

        public AdvertisingConnection() {
        }

        public IBinder getBinder() throws InterruptedException {
            if (!this.retrieved) {
                this.retrieved = true;
                return this.queue.take();
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.queue.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* loaded from: classes5.dex */
    public class AdvertisingInterface implements IInterface {
        private IBinder binder;

        public AdvertisingInterface(IBinder iBinder) {
            this.binder = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.binder;
        }

        public String getId() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.binder.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        public boolean isLimitAdTrackingEnabled(boolean z) throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                boolean z2 = true;
                obtain.writeInt(z ? 1 : 0);
                this.binder.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                if (obtain2.readInt() == 0) {
                    z2 = false;
                }
                return z2;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    /* loaded from: classes5.dex */
    public interface Listener {
        void onAdvertisingIdClientFail(Exception exc);

        void onAdvertisingIdClientFinish(AdInfo adInfo);
    }

    /* loaded from: classes5.dex */
    public class a implements Runnable {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdvertisingIdClient.this.getAdvertisingIdInfo(this.a);
        }
    }

    /* loaded from: classes5.dex */
    public class b implements Runnable {
        public final /* synthetic */ AdInfo a;

        public b(AdInfo adInfo) {
            this.a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            Listener listener = AdvertisingIdClient.this.mListener;
            if (listener != null) {
                listener.onAdvertisingIdClientFinish(this.a);
            }
        }
    }

    /* loaded from: classes5.dex */
    public class c implements Runnable {
        public final /* synthetic */ Exception a;

        public c(Exception exc) {
            this.a = exc;
        }

        @Override // java.lang.Runnable
        public void run() {
            Listener listener = AdvertisingIdClient.this.mListener;
            if (listener != null) {
                listener.onAdvertisingIdClientFail(this.a);
            }
        }
    }

    public static synchronized void getAdvertisingId(Context context, Listener listener) {
        synchronized (AdvertisingIdClient.class) {
            new AdvertisingIdClient().start(context, listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getAdvertisingIdInfo(Context context) {
        Log.v(TAG, "getAdvertisingIdInfo");
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            AdvertisingConnection advertisingConnection = new AdvertisingConnection();
            try {
                if (context.bindService(intent, advertisingConnection, 1)) {
                    AdvertisingInterface advertisingInterface = new AdvertisingInterface(advertisingConnection.getBinder());
                    invokeFinish(new AdInfo(advertisingInterface.getId(), advertisingInterface.isLimitAdTrackingEnabled(true)));
                }
            } catch (Exception e) {
                String str = TAG;
                Log.e(str, "getAdvertisingIdInfo - Error: " + e);
                invokeFail(e);
            }
            context.unbindService(advertisingConnection);
        } catch (Exception e2) {
            String str2 = TAG;
            Log.e(str2, "getAdvertisingIdInfo - Error: " + e2);
            invokeFail(e2);
        }
    }

    public void invokeFail(Exception exc) {
        String str = TAG;
        Log.v(str, "invokeFail: " + exc);
        this.mHandler.post(new c(exc));
    }

    public void invokeFinish(AdInfo adInfo) {
        Log.v(TAG, "invokeFinish");
        this.mHandler.post(new b(adInfo));
    }

    public void start(Context context, Listener listener) {
        if (listener == null) {
            Log.e(TAG, "getAdvertisingId - Error: null listener, dropping call");
            return;
        }
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mListener = listener;
        if (context == null) {
            invokeFail(new Exception(TAG + " - Error: context null"));
            return;
        }
        new Thread(new a(context)).start();
    }
}
