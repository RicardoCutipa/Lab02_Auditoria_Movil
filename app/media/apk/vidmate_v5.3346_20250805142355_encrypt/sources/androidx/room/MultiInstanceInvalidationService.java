package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;
import p.d;
import p.e;
/* loaded from: classes.dex */
public class MultiInstanceInvalidationService extends Service {

    /* renamed from: a  reason: collision with root package name */
    public int f195a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap<Integer, String> f196b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    public final a f197c = new a();

    /* renamed from: d  reason: collision with root package name */
    public final b f198d = new b();

    /* loaded from: classes.dex */
    public class a extends RemoteCallbackList<d> {
        public a() {
        }

        @Override // android.os.RemoteCallbackList
        public final void onCallbackDied(d dVar, Object obj) {
            MultiInstanceInvalidationService.this.f196b.remove(Integer.valueOf(((Integer) obj).intValue()));
        }
    }

    /* loaded from: classes.dex */
    public class b extends e {
        public b() {
        }

        public final void E(String[] strArr, int i6) {
            synchronized (MultiInstanceInvalidationService.this.f197c) {
                String str = MultiInstanceInvalidationService.this.f196b.get(Integer.valueOf(i6));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int beginBroadcast = MultiInstanceInvalidationService.this.f197c.beginBroadcast();
                for (int i7 = 0; i7 < beginBroadcast; i7++) {
                    int intValue = ((Integer) MultiInstanceInvalidationService.this.f197c.getBroadcastCookie(i7)).intValue();
                    String str2 = MultiInstanceInvalidationService.this.f196b.get(Integer.valueOf(intValue));
                    if (i6 != intValue && str.equals(str2)) {
                        try {
                            MultiInstanceInvalidationService.this.f197c.getBroadcastItem(i7).m(strArr);
                        } catch (RemoteException e) {
                            Log.w("ROOM", "Error invoking a remote callback", e);
                        }
                    }
                }
                MultiInstanceInvalidationService.this.f197c.finishBroadcast();
            }
        }

        public final int F(d dVar, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.f197c) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                int i6 = multiInstanceInvalidationService.f195a + 1;
                multiInstanceInvalidationService.f195a = i6;
                if (multiInstanceInvalidationService.f197c.register(dVar, Integer.valueOf(i6))) {
                    MultiInstanceInvalidationService.this.f196b.put(Integer.valueOf(i6), str);
                    return i6;
                }
                MultiInstanceInvalidationService multiInstanceInvalidationService2 = MultiInstanceInvalidationService.this;
                multiInstanceInvalidationService2.f195a--;
                return 0;
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f198d;
    }
}
