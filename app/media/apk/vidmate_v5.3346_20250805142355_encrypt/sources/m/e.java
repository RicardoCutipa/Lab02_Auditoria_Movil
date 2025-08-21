package m;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.e;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
/* compiled from: FragmentActivity.java */
/* loaded from: classes.dex */
public final class e extends f.d implements androidx.lifecycle.p {

    /* renamed from: d  reason: collision with root package name */
    public androidx.lifecycle.o f2344d;
    public boolean e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2345f;

    /* renamed from: h  reason: collision with root package name */
    public int f2347h;

    /* renamed from: i  reason: collision with root package name */
    public d.g<String> f2348i;

    /* renamed from: b  reason: collision with root package name */
    public final a f2342b = new a();

    /* renamed from: c  reason: collision with root package name */
    public final a2.b f2343c = new a2.b(0, new b());

    /* renamed from: g  reason: collision with root package name */
    public boolean f2346g = true;

    /* compiled from: FragmentActivity.java */
    /* loaded from: classes.dex */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 2) {
                super.handleMessage(message);
                return;
            }
            g gVar = ((f) e.this.f2343c.f96b).f2355d;
            gVar.f2371p = false;
            gVar.f2372q = false;
            gVar.V(4);
            ((f) e.this.f2343c.f96b).f2355d.Z();
        }
    }

    /* compiled from: FragmentActivity.java */
    /* loaded from: classes.dex */
    public class b extends f<e> {
        public b() {
            super(e.this);
        }

        @Override // a2.a
        public final View l(int i6) {
            return e.this.findViewById(i6);
        }

        @Override // a2.a
        public final boolean m() {
            Window window = e.this.getWindow();
            if (window != null && window.peekDecorView() != null) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: FragmentActivity.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public androidx.lifecycle.o f2350a;

        /* renamed from: b  reason: collision with root package name */
        public h f2351b;
    }

    public static void c(int i6) {
        if ((i6 & (-65536)) == 0) {
            return;
        }
        throw new IllegalArgumentException("Can only use lower 16 bits for requestCode");
    }

    public static boolean d(g gVar) {
        List<d> list;
        boolean z5;
        if (gVar.f2360d.isEmpty()) {
            list = Collections.emptyList();
        } else {
            synchronized (gVar.f2360d) {
                list = (List) gVar.f2360d.clone();
            }
        }
        boolean z6 = false;
        for (d dVar : list) {
            if (dVar != null) {
                if (dVar.M.f179b.compareTo(e.c.STARTED) >= 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    androidx.lifecycle.h hVar = dVar.M;
                    e.c cVar = e.c.CREATED;
                    hVar.a("markState");
                    hVar.a("setCurrentState");
                    hVar.c(cVar);
                    z6 = true;
                }
                g gVar2 = dVar.f2325s;
                if (gVar2 != null) {
                    z6 |= d(gVar2);
                }
            }
        }
        return z6;
    }

    @Override // androidx.lifecycle.g
    public final androidx.lifecycle.e a() {
        return this.f1241a;
    }

    @Override // androidx.lifecycle.p
    public final androidx.lifecycle.o b() {
        if (getApplication() != null) {
            if (this.f2344d == null) {
                c cVar = (c) getLastNonConfigurationInstance();
                if (cVar != null) {
                    this.f2344d = cVar.f2350a;
                }
                if (this.f2344d == null) {
                    this.f2344d = new androidx.lifecycle.o();
                }
            }
            return this.f2344d;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.e);
        printWriter.print(" mResumed=");
        printWriter.print(this.f2345f);
        printWriter.print(" mStopped=");
        printWriter.print(this.f2346g);
        if (getApplication() != null) {
            new o.a(this, b()).w(str2, printWriter);
        }
        ((f) this.f2343c.f96b).f2355d.W(str, fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i6, int i7, Intent intent) {
        this.f2343c.f();
        int i8 = i6 >> 16;
        if (i8 != 0) {
            int i9 = i8 - 1;
            d.g<String> gVar = this.f2348i;
            int j6 = u1.a.j(gVar.f1114b, gVar.f1116d, i9);
            String str = (j6 < 0 || (r4 = gVar.f1115c[j6]) == d.g.e) ? null : null;
            d.g<String> gVar2 = this.f2348i;
            int j7 = u1.a.j(gVar2.f1114b, gVar2.f1116d, i9);
            if (j7 >= 0) {
                Object[] objArr = gVar2.f1115c;
                Object obj = objArr[j7];
                Object obj2 = d.g.e;
                if (obj != obj2) {
                    objArr[j7] = obj2;
                    gVar2.f1113a = true;
                }
            }
            if (str == null) {
                Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
                return;
            } else if (((f) this.f2343c.f96b).f2355d.d0(str) == null) {
                Log.w("FragmentActivity", "Activity result no fragment exists for who: " + str);
                return;
            } else {
                return;
            }
        }
        int i10 = f.a.f1240b;
        super.onActivityResult(i6, i7, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        boolean z5;
        g gVar = ((f) this.f2343c.f96b).f2355d;
        if (!gVar.f2371p && !gVar.f2372q) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5 && Build.VERSION.SDK_INT <= 25) {
            return;
        }
        if (z5 || !gVar.j0()) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f2343c.f();
        g gVar = ((f) this.f2343c.f96b).f2355d;
        for (int i6 = 0; i6 < gVar.f2360d.size(); i6++) {
            d dVar = gVar.f2360d.get(i6);
            if (dVar != null) {
                dVar.r();
            }
        }
    }

    @Override // f.d, android.app.Activity
    public final void onCreate(Bundle bundle) {
        androidx.lifecycle.o oVar;
        f fVar = (f) this.f2343c.f96b;
        g gVar = fVar.f2355d;
        if (gVar.f2367l == null) {
            gVar.f2367l = fVar;
            gVar.f2368m = fVar;
            h hVar = null;
            gVar.f2369n = null;
            super.onCreate(bundle);
            c cVar = (c) getLastNonConfigurationInstance();
            if (cVar != null && (oVar = cVar.f2350a) != null && this.f2344d == null) {
                this.f2344d = oVar;
            }
            if (bundle != null) {
                Parcelable parcelable = bundle.getParcelable("android:support:fragments");
                a2.b bVar = this.f2343c;
                if (cVar != null) {
                    hVar = cVar.f2351b;
                }
                ((f) bVar.f96b).f2355d.o0(parcelable, hVar);
                if (bundle.containsKey("android:support:next_request_index")) {
                    this.f2347h = bundle.getInt("android:support:next_request_index");
                    int[] intArray = bundle.getIntArray("android:support:request_indicies");
                    String[] stringArray = bundle.getStringArray("android:support:request_fragment_who");
                    if (intArray != null && stringArray != null && intArray.length == stringArray.length) {
                        this.f2348i = new d.g<>(intArray.length);
                        for (int i6 = 0; i6 < intArray.length; i6++) {
                            d.g<String> gVar2 = this.f2348i;
                            int i7 = intArray[i6];
                            String str = stringArray[i6];
                            int j6 = u1.a.j(gVar2.f1114b, gVar2.f1116d, i7);
                            if (j6 >= 0) {
                                gVar2.f1115c[j6] = str;
                            } else {
                                int i8 = ~j6;
                                int i9 = gVar2.f1116d;
                                if (i8 < i9) {
                                    Object[] objArr = gVar2.f1115c;
                                    if (objArr[i8] == d.g.e) {
                                        gVar2.f1114b[i8] = i7;
                                        objArr[i8] = str;
                                    }
                                }
                                if (gVar2.f1113a && i9 >= gVar2.f1114b.length) {
                                    gVar2.b();
                                    i8 = ~u1.a.j(gVar2.f1114b, gVar2.f1116d, i7);
                                }
                                int i10 = gVar2.f1116d;
                                if (i10 >= gVar2.f1114b.length) {
                                    int i11 = (i10 + 1) * 4;
                                    int i12 = 4;
                                    while (true) {
                                        if (i12 >= 32) {
                                            break;
                                        }
                                        int i13 = (1 << i12) - 12;
                                        if (i11 <= i13) {
                                            i11 = i13;
                                            break;
                                        }
                                        i12++;
                                    }
                                    int i14 = i11 / 4;
                                    int[] iArr = new int[i14];
                                    Object[] objArr2 = new Object[i14];
                                    int[] iArr2 = gVar2.f1114b;
                                    System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                                    Object[] objArr3 = gVar2.f1115c;
                                    System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
                                    gVar2.f1114b = iArr;
                                    gVar2.f1115c = objArr2;
                                }
                                int i15 = gVar2.f1116d - i8;
                                if (i15 != 0) {
                                    int[] iArr3 = gVar2.f1114b;
                                    int i16 = i8 + 1;
                                    System.arraycopy(iArr3, i8, iArr3, i16, i15);
                                    Object[] objArr4 = gVar2.f1115c;
                                    System.arraycopy(objArr4, i8, objArr4, i16, gVar2.f1116d - i8);
                                }
                                gVar2.f1114b[i8] = i7;
                                gVar2.f1115c[i8] = str;
                                gVar2.f1116d++;
                            }
                        }
                    } else {
                        Log.w("FragmentActivity", "Invalid requestCode mapping in savedInstanceState.");
                    }
                }
            }
            if (this.f2348i == null) {
                this.f2348i = new d.g<>();
                this.f2347h = 0;
            }
            g gVar3 = ((f) this.f2343c.f96b).f2355d;
            gVar3.f2371p = false;
            gVar3.f2372q = false;
            gVar3.V(1);
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i6, Menu menu) {
        if (i6 == 0) {
            boolean onCreatePanelMenu = super.onCreatePanelMenu(i6, menu);
            a2.b bVar = this.f2343c;
            getMenuInflater();
            return onCreatePanelMenu | ((f) bVar.f96b).f2355d.D();
        }
        return super.onCreatePanelMenu(i6, menu);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        ((f) this.f2343c.f96b).f2355d.onCreateView(view, str, context, attributeSet);
        return super.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.f2344d != null && !isChangingConfigurations()) {
            this.f2344d.a();
        }
        ((f) this.f2343c.f96b).f2355d.E();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        g gVar = ((f) this.f2343c.f96b).f2355d;
        for (int i6 = 0; i6 < gVar.f2360d.size(); i6++) {
            d dVar = gVar.f2360d.get(i6);
            if (dVar != null) {
                dVar.t();
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        if (super.onMenuItemSelected(i6, menuItem)) {
            return true;
        }
        if (i6 != 0) {
            if (i6 != 6) {
                return false;
            }
            return ((f) this.f2343c.f96b).f2355d.C();
        }
        return ((f) this.f2343c.f96b).f2355d.S();
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z5) {
        g gVar = ((f) this.f2343c.f96b).f2355d;
        int size = gVar.f2360d.size();
        while (true) {
            size--;
            if (size >= 0) {
                d dVar = gVar.f2360d.get(size);
                if (dVar != null) {
                    dVar.u(z5);
                }
            } else {
                return;
            }
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f2343c.f();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i6, Menu menu) {
        if (i6 == 0) {
            ((f) this.f2343c.f96b).f2355d.T();
        }
        super.onPanelClosed(i6, menu);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f2345f = false;
        if (this.f2342b.hasMessages(2)) {
            this.f2342b.removeMessages(2);
            g gVar = ((f) this.f2343c.f96b).f2355d;
            gVar.f2371p = false;
            gVar.f2372q = false;
            gVar.V(4);
        }
        ((f) this.f2343c.f96b).f2355d.V(3);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z5) {
        g gVar = ((f) this.f2343c.f96b).f2355d;
        int size = gVar.f2360d.size();
        while (true) {
            size--;
            if (size >= 0) {
                d dVar = gVar.f2360d.get(size);
                if (dVar != null) {
                    dVar.x(z5);
                }
            } else {
                return;
            }
        }
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.f2342b.removeMessages(2);
        g gVar = ((f) this.f2343c.f96b).f2355d;
        gVar.f2371p = false;
        gVar.f2372q = false;
        gVar.V(4);
        ((f) this.f2343c.f96b).f2355d.Z();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i6, View view, Menu menu) {
        if (i6 == 0 && menu != null) {
            return super.onPreparePanel(0, view, menu) | ((f) this.f2343c.f96b).f2355d.U();
        }
        return super.onPreparePanel(i6, view, menu);
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        this.f2343c.f();
        int i7 = (i6 >> 16) & 65535;
        if (i7 != 0) {
            int i8 = i7 - 1;
            d.g<String> gVar = this.f2348i;
            int j6 = u1.a.j(gVar.f1114b, gVar.f1116d, i8);
            String str = (j6 < 0 || (r5 = gVar.f1115c[j6]) == d.g.e) ? null : null;
            d.g<String> gVar2 = this.f2348i;
            int j7 = u1.a.j(gVar2.f1114b, gVar2.f1116d, i8);
            if (j7 >= 0) {
                Object[] objArr = gVar2.f1115c;
                Object obj = objArr[j7];
                Object obj2 = d.g.e;
                if (obj != obj2) {
                    objArr[j7] = obj2;
                    gVar2.f1113a = true;
                }
            }
            if (str == null) {
                Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
            } else if (((f) this.f2343c.f96b).f2355d.d0(str) == null) {
                Log.w("FragmentActivity", "Activity result no fragment exists for who: " + str);
            }
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f2342b.sendEmptyMessage(2);
        this.f2345f = true;
        ((f) this.f2343c.f96b).f2355d.Z();
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        g gVar = ((f) this.f2343c.f96b).f2355d;
        g.t0(gVar.f2379x);
        h hVar = gVar.f2379x;
        if (hVar == null && this.f2344d == null) {
            return null;
        }
        c cVar = new c();
        cVar.f2350a = this.f2344d;
        cVar.f2351b = hVar;
        return cVar;
    }

    @Override // f.d, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        do {
        } while (d(((f) this.f2343c.f96b).f2355d));
        i p02 = ((f) this.f2343c.f96b).f2355d.p0();
        if (p02 != null) {
            bundle.putParcelable("android:support:fragments", p02);
        }
        if (this.f2348i.c() > 0) {
            bundle.putInt("android:support:next_request_index", this.f2347h);
            int[] iArr = new int[this.f2348i.c()];
            String[] strArr = new String[this.f2348i.c()];
            for (int i6 = 0; i6 < this.f2348i.c(); i6++) {
                d.g<String> gVar = this.f2348i;
                if (gVar.f1113a) {
                    gVar.b();
                }
                iArr[i6] = gVar.f1114b[i6];
                strArr[i6] = this.f2348i.d(i6);
            }
            bundle.putIntArray("android:support:request_indicies", iArr);
            bundle.putStringArray("android:support:request_fragment_who", strArr);
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        this.f2346g = false;
        if (!this.e) {
            this.e = true;
            g gVar = ((f) this.f2343c.f96b).f2355d;
            gVar.f2371p = false;
            gVar.f2372q = false;
            gVar.V(2);
        }
        this.f2343c.f();
        ((f) this.f2343c.f96b).f2355d.Z();
        g gVar2 = ((f) this.f2343c.f96b).f2355d;
        gVar2.f2371p = false;
        gVar2.f2372q = false;
        gVar2.V(3);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f2343c.f();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.f2346g = true;
        do {
        } while (d(((f) this.f2343c.f96b).f2355d));
        g gVar = ((f) this.f2343c.f96b).f2355d;
        gVar.f2372q = true;
        gVar.V(2);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i6) {
        if (i6 != -1) {
            c(i6);
        }
        super.startActivityForResult(intent, i6);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9) {
        if (i6 != -1) {
            c(i6);
        }
        super.startIntentSenderForResult(intentSender, i6, intent, i7, i8, i9);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i6, Bundle bundle) {
        if (i6 != -1) {
            c(i6);
        }
        super.startActivityForResult(intent, i6, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) {
        if (i6 != -1) {
            c(i6);
        }
        super.startIntentSenderForResult(intentSender, i6, intent, i7, i8, i9, bundle);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        ((f) this.f2343c.f96b).f2355d.onCreateView(null, str, context, attributeSet);
        return super.onCreateView(str, context, attributeSet);
    }
}
