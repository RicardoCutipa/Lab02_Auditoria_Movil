package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.CallSuper;
import androidx.annotation.DoNotInline;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$style;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.a;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.a;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import o.a14;
import o.a4;
import o.b25;
import o.bt7;
import o.c51;
import o.cn;
import o.dn;
import o.du8;
import o.ea8;
import o.ek6;
import o.ey3;
import o.fv8;
import o.gu8;
import o.hl8;
import o.in;
import o.j24;
import o.j84;
import o.jn;
import o.ln;
import o.m29;
import o.oe1;
import o.rn;
import o.sm;
import o.uc5;
import o.x38;
import o.xa7;
import o.z04;
import o.ze5;
import org.xmlpull.v1.XmlPullParser;
/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class AppCompatDelegateImpl extends AppCompatDelegate implements MenuBuilder.a, LayoutInflater.Factory2 {
    private static final xa7 D0 = new xa7();
    private static final boolean E0 = false;
    private static final int[] F0 = {16842836};
    private static final boolean G0 = !"robolectric".equals(Build.FINGERPRINT);
    private static final boolean H0 = true;
    private boolean A;
    private z04 A0;
    ViewGroup B;
    private OnBackInvokedDispatcher B0;
    private TextView C;
    private OnBackInvokedCallback C0;
    private View D;
    private boolean E;
    private boolean F;
    boolean G;
    boolean H;
    boolean I;
    boolean J;
    boolean K;
    private boolean L;
    private PanelFeatureState[] M;
    private PanelFeatureState N;
    private boolean O;
    private boolean P;
    private boolean Q;
    boolean R;
    private Configuration S;
    private int T;
    private int U;
    private int V;
    private boolean W;
    private q X;
    private q Y;
    boolean Z;
    int f0;
    final Object j;
    final Context k;
    Window l;
    private o m;
    final sm n;

    /* renamed from: o  reason: collision with root package name */
    ActionBar f3o;
    MenuInflater p;
    private CharSequence q;
    private oe1 r;
    private h s;
    private t t;
    androidx.appcompat.view.a u;
    ActionBarContextView v;
    private final Runnable v0;
    PopupWindow w;
    private boolean w0;
    Runnable x;
    private Rect x0;
    du8 y;
    private Rect y0;
    private boolean z;
    private rn z0;

    /* loaded from: classes.dex */
    public class ListMenuDecorView extends ContentFrameLayout {
        public ListMenuDecorView(Context context) {
            super(context);
        }

        private boolean a(int i, int i2) {
            if (i >= -5 && i2 >= -5 && i <= getWidth() + 5 && i2 <= getHeight() + 5) {
                return false;
            }
            return true;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (!AppCompatDelegateImpl.this.j0(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
                return false;
            }
            return true;
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0 && a((int) motionEvent.getX(), (int) motionEvent.getY())) {
                AppCompatDelegateImpl.this.e0(0);
                return true;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(ln.b(getContext(), i));
        }
    }

    /* loaded from: classes.dex */
    public static final class PanelFeatureState {
        int a;
        int b;
        int c;
        int d;
        int e;
        int f;
        ViewGroup g;
        View h;
        View i;
        MenuBuilder j;
        androidx.appcompat.view.menu.b k;
        Context l;
        boolean m;
        boolean n;

        /* renamed from: o  reason: collision with root package name */
        boolean f4o;
        public boolean p;
        boolean q = false;
        boolean r;
        Bundle s;

        @SuppressLint({"BanParcelableUsage"})
        /* loaded from: classes.dex */
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();
            int a;
            boolean b;
            Bundle c;

            /* loaded from: classes.dex */
            public class a implements Parcelable.ClassLoaderCreator<SavedState> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.a(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c */
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }
            }

            public static SavedState a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.a = parcel.readInt();
                boolean z = true;
                if (parcel.readInt() != 1) {
                    z = false;
                }
                savedState.b = z;
                if (z) {
                    savedState.c = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.a);
                parcel.writeInt(this.b ? 1 : 0);
                if (this.b) {
                    parcel.writeBundle(this.c);
                }
            }
        }

        public PanelFeatureState(int i) {
            this.a = i;
        }

        public androidx.appcompat.view.menu.h a(g.a aVar) {
            if (this.j == null) {
                return null;
            }
            if (this.k == null) {
                androidx.appcompat.view.menu.b bVar = new androidx.appcompat.view.menu.b(this.l, R$layout.abc_list_menu_item_layout);
                this.k = bVar;
                bVar.e(aVar);
                this.j.b(this.k);
            }
            return this.k.d(this.g);
        }

        public boolean b() {
            if (this.h == null) {
                return false;
            }
            if (this.i == null && this.k.a().getCount() <= 0) {
                return false;
            }
            return true;
        }

        public void c(MenuBuilder menuBuilder) {
            androidx.appcompat.view.menu.b bVar;
            MenuBuilder menuBuilder2 = this.j;
            if (menuBuilder == menuBuilder2) {
                return;
            }
            if (menuBuilder2 != null) {
                menuBuilder2.Q(this.k);
            }
            this.j = menuBuilder;
            if (menuBuilder != null && (bVar = this.k) != null) {
                menuBuilder.b(bVar);
            }
        }

        public void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                newTheme.applyStyle(i, true);
            }
            newTheme.resolveAttribute(R$attr.panelMenuListTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                newTheme.applyStyle(i2, true);
            } else {
                newTheme.applyStyle(R$style.Theme_AppCompat_CompactMenu, true);
            }
            c51 c51Var = new c51(context, 0);
            c51Var.getTheme().setTo(newTheme);
            this.l = c51Var;
            TypedArray obtainStyledAttributes = c51Var.obtainStyledAttributes(R$styleable.AppCompatTheme);
            this.b = obtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_panelBackground, 0);
            this.f = obtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.f0 & 1) != 0) {
                appCompatDelegateImpl.k0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.f0 & 4096) != 0) {
                appCompatDelegateImpl2.k0(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.Z = false;
            appCompatDelegateImpl3.f0 = 0;
        }
    }

    /* loaded from: classes.dex */
    public class b implements ze5 {
        public b() {
        }

        @Override // o.ze5
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            int m = windowInsetsCompat.m();
            int g1 = AppCompatDelegateImpl.this.g1(windowInsetsCompat, null);
            if (m != g1) {
                windowInsetsCompat = windowInsetsCompat.r(windowInsetsCompat.k(), g1, windowInsetsCompat.l(), windowInsetsCompat.j());
            }
            return ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
        }
    }

    /* loaded from: classes.dex */
    public class c implements ContentFrameLayout.a {
        public c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.i0();
        }
    }

    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* loaded from: classes.dex */
        public class a extends gu8 {
            public a() {
            }

            @Override // o.gu8, o.fu8
            public void b(View view) {
                AppCompatDelegateImpl.this.v.setAlpha(1.0f);
                AppCompatDelegateImpl.this.y.h(null);
                AppCompatDelegateImpl.this.y = null;
            }

            @Override // o.gu8, o.fu8
            public void c(View view) {
                AppCompatDelegateImpl.this.v.setVisibility(0);
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.w.showAtLocation(appCompatDelegateImpl.v, 55, 0, 0);
            AppCompatDelegateImpl.this.l0();
            if (AppCompatDelegateImpl.this.W0()) {
                AppCompatDelegateImpl.this.v.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.y = ViewCompat.animate(appCompatDelegateImpl2.v).b(1.0f);
                AppCompatDelegateImpl.this.y.h(new a());
                return;
            }
            AppCompatDelegateImpl.this.v.setAlpha(1.0f);
            AppCompatDelegateImpl.this.v.setVisibility(0);
        }
    }

    /* loaded from: classes.dex */
    public class e extends gu8 {
        public e() {
        }

        @Override // o.gu8, o.fu8
        public void b(View view) {
            AppCompatDelegateImpl.this.v.setAlpha(1.0f);
            AppCompatDelegateImpl.this.y.h(null);
            AppCompatDelegateImpl.this.y = null;
        }

        @Override // o.gu8, o.fu8
        public void c(View view) {
            AppCompatDelegateImpl.this.v.setVisibility(0);
            if (AppCompatDelegateImpl.this.v.getParent() instanceof View) {
                ViewCompat.requestApplyInsets((View) AppCompatDelegateImpl.this.v.getParent());
            }
        }
    }

    /* loaded from: classes.dex */
    public class f implements a4 {
        public f() {
        }
    }

    /* loaded from: classes.dex */
    public interface g {
        boolean a(int i);

        @Nullable
        View onCreatePanelView(int i);
    }

    /* loaded from: classes.dex */
    public final class h implements g.a {
        public h() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(@NonNull MenuBuilder menuBuilder, boolean z) {
            AppCompatDelegateImpl.this.c0(menuBuilder);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean c(@NonNull MenuBuilder menuBuilder) {
            Window.Callback x0 = AppCompatDelegateImpl.this.x0();
            if (x0 != null) {
                x0.onMenuOpened(108, menuBuilder);
                return true;
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class i implements a.InterfaceC0002a {
        private a.InterfaceC0002a a;

        /* loaded from: classes.dex */
        public class a extends gu8 {
            public a() {
            }

            @Override // o.gu8, o.fu8
            public void b(View view) {
                AppCompatDelegateImpl.this.v.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.v.getParent() instanceof View) {
                    ViewCompat.requestApplyInsets((View) AppCompatDelegateImpl.this.v.getParent());
                }
                AppCompatDelegateImpl.this.v.killMode();
                AppCompatDelegateImpl.this.y.h(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.y = null;
                ViewCompat.requestApplyInsets(appCompatDelegateImpl2.B);
            }
        }

        public i(a.InterfaceC0002a interfaceC0002a) {
            this.a = interfaceC0002a;
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public boolean onActionItemClicked(androidx.appcompat.view.a aVar, MenuItem menuItem) {
            return this.a.onActionItemClicked(aVar, menuItem);
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public boolean onCreateActionMode(androidx.appcompat.view.a aVar, Menu menu) {
            return this.a.onCreateActionMode(aVar, menu);
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public void onDestroyActionMode(androidx.appcompat.view.a aVar) {
            this.a.onDestroyActionMode(aVar);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.w != null) {
                appCompatDelegateImpl.l.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.x);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.v != null) {
                appCompatDelegateImpl2.l0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.y = ViewCompat.animate(appCompatDelegateImpl3.v).b(0.0f);
                AppCompatDelegateImpl.this.y.h(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            sm smVar = appCompatDelegateImpl4.n;
            if (smVar != null) {
                smVar.onSupportActionModeFinished(appCompatDelegateImpl4.u);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.u = null;
            ViewCompat.requestApplyInsets(appCompatDelegateImpl5.B);
            AppCompatDelegateImpl.this.e1();
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public boolean onPrepareActionMode(androidx.appcompat.view.a aVar, Menu menu) {
            ViewCompat.requestApplyInsets(AppCompatDelegateImpl.this.B);
            return this.a.onPrepareActionMode(aVar, menu);
        }
    }

    @RequiresApi(17)
    /* loaded from: classes.dex */
    public static class j {
        public static Context a(@NonNull Context context, @NonNull Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        public static void b(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            int i = configuration.densityDpi;
            int i2 = configuration2.densityDpi;
            if (i != i2) {
                configuration3.densityDpi = i2;
            }
        }

        @DoNotInline
        public static void c(Configuration configuration, Locale locale) {
            configuration.setLayoutDirection(locale);
        }

        @DoNotInline
        public static void d(Configuration configuration, Locale locale) {
            configuration.setLocale(locale);
        }
    }

    @RequiresApi(21)
    /* loaded from: classes.dex */
    public static class k {
        public static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        @DoNotInline
        public static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    @RequiresApi(24)
    /* loaded from: classes.dex */
    public static class l {
        @DoNotInline
        public static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            LocaleList locales;
            LocaleList locales2;
            boolean equals;
            locales = configuration.getLocales();
            locales2 = configuration2.getLocales();
            equals = locales.equals(locales2);
            if (!equals) {
                configuration3.setLocales(locales2);
                configuration3.locale = configuration2.locale;
            }
        }

        @DoNotInline
        public static androidx.core.os.a b(Configuration configuration) {
            LocaleList locales;
            String languageTags;
            locales = configuration.getLocales();
            languageTags = locales.toLanguageTags();
            return androidx.core.os.a.c(languageTags);
        }

        @DoNotInline
        public static void c(androidx.core.os.a aVar) {
            LocaleList forLanguageTags;
            forLanguageTags = LocaleList.forLanguageTags(aVar.h());
            LocaleList.setDefault(forLanguageTags);
        }

        @DoNotInline
        public static void d(Configuration configuration, androidx.core.os.a aVar) {
            LocaleList forLanguageTags;
            forLanguageTags = LocaleList.forLanguageTags(aVar.h());
            configuration.setLocales(forLanguageTags);
        }
    }

    @RequiresApi(26)
    /* loaded from: classes.dex */
    public static class m {
        public static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            i = configuration.colorMode;
            int i9 = i & 3;
            i2 = configuration2.colorMode;
            if (i9 != (i2 & 3)) {
                i7 = configuration3.colorMode;
                i8 = configuration2.colorMode;
                configuration3.colorMode = i7 | (i8 & 3);
            }
            i3 = configuration.colorMode;
            int i10 = i3 & 12;
            i4 = configuration2.colorMode;
            if (i10 != (i4 & 12)) {
                i5 = configuration3.colorMode;
                i6 = configuration2.colorMode;
                configuration3.colorMode = i5 | (i6 & 12);
            }
        }
    }

    @RequiresApi(33)
    /* loaded from: classes.dex */
    public static class n {
        @DoNotInline
        public static OnBackInvokedDispatcher a(Activity activity) {
            OnBackInvokedDispatcher onBackInvokedDispatcher;
            onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            return onBackInvokedDispatcher;
        }

        @DoNotInline
        public static OnBackInvokedCallback b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.a
                public final void onBackInvoked() {
                    AppCompatDelegateImpl.this.F0();
                }
            };
            dn.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        @DoNotInline
        public static void c(Object obj, Object obj2) {
            dn.a(obj).unregisterOnBackInvokedCallback(cn.a(obj2));
        }
    }

    /* loaded from: classes.dex */
    public class p extends q {
        private final PowerManager c;

        public p(@NonNull Context context) {
            super();
            this.c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.q
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.q
        public int c() {
            if (k.a(this.c)) {
                return 2;
            }
            return 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.q
        public void d() {
            AppCompatDelegateImpl.this.d();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    /* loaded from: classes.dex */
    public abstract class q {
        private BroadcastReceiver a;

        /* loaded from: classes.dex */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                q.this.d();
            }
        }

        public q() {
        }

        public void a() {
            BroadcastReceiver broadcastReceiver = this.a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.a = null;
            }
        }

        @Nullable
        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public void e() {
            a();
            IntentFilter b = b();
            if (b != null && b.countActions() != 0) {
                if (this.a == null) {
                    this.a = new a();
                }
                AppCompatDelegateImpl.this.k.registerReceiver(this.a, b);
            }
        }
    }

    /* loaded from: classes.dex */
    public class r extends q {
        private final ea8 c;

        public r(@NonNull ea8 ea8Var) {
            super();
            this.c = ea8Var;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.q
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.q
        public int c() {
            if (this.c.d()) {
                return 2;
            }
            return 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.q
        public void d() {
            AppCompatDelegateImpl.this.d();
        }
    }

    @RequiresApi(17)
    /* loaded from: classes.dex */
    public static class s {
        public static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* loaded from: classes.dex */
    public final class t implements g.a {
        public t() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(@NonNull MenuBuilder menuBuilder, boolean z) {
            boolean z2;
            MenuBuilder F = menuBuilder.F();
            if (F != menuBuilder) {
                z2 = true;
            } else {
                z2 = false;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z2) {
                menuBuilder = F;
            }
            PanelFeatureState o0 = appCompatDelegateImpl.o0(menuBuilder);
            if (o0 != null) {
                if (z2) {
                    AppCompatDelegateImpl.this.b0(o0.a, o0, F);
                    AppCompatDelegateImpl.this.f0(o0, true);
                    return;
                }
                AppCompatDelegateImpl.this.f0(o0, z);
            }
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean c(@NonNull MenuBuilder menuBuilder) {
            Window.Callback x0;
            if (menuBuilder == menuBuilder.F()) {
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                if (appCompatDelegateImpl.G && (x0 = appCompatDelegateImpl.x0()) != null && !AppCompatDelegateImpl.this.R) {
                    x0.onMenuOpened(108, menuBuilder);
                    return true;
                }
                return true;
            }
            return true;
        }
    }

    public AppCompatDelegateImpl(Activity activity, sm smVar) {
        this(activity, null, smVar, activity);
    }

    private boolean A0(PanelFeatureState panelFeatureState) {
        panelFeatureState.d(q0());
        panelFeatureState.g = new ListMenuDecorView(panelFeatureState.l);
        panelFeatureState.c = 81;
        return true;
    }

    private boolean B0(PanelFeatureState panelFeatureState) {
        Resources.Theme theme;
        Context context = this.k;
        int i2 = panelFeatureState.a;
        if ((i2 == 0 || i2 == 108) && this.r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme2 = context.getTheme();
            theme2.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                theme = context.getResources().newTheme();
                theme.setTo(theme2);
                theme.applyStyle(typedValue.resourceId, true);
                theme.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            } else {
                theme2.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
                theme = null;
            }
            if (typedValue.resourceId != 0) {
                if (theme == null) {
                    theme = context.getResources().newTheme();
                    theme.setTo(theme2);
                }
                theme.applyStyle(typedValue.resourceId, true);
            }
            if (theme != null) {
                c51 c51Var = new c51(context, 0);
                c51Var.getTheme().setTo(theme);
                context = c51Var;
            }
        }
        MenuBuilder menuBuilder = new MenuBuilder(context);
        menuBuilder.V(this);
        panelFeatureState.c(menuBuilder);
        return true;
    }

    private void C0(int i2) {
        this.f0 = (1 << i2) | this.f0;
        if (!this.Z) {
            ViewCompat.postOnAnimation(this.l.getDecorView(), this.v0);
            this.Z = true;
        }
    }

    private boolean H0(int i2, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() == 0) {
            PanelFeatureState v0 = v0(i2, true);
            if (!v0.f4o) {
                return R0(v0, keyEvent);
            }
            return false;
        }
        return false;
    }

    private boolean K0(int i2, KeyEvent keyEvent) {
        boolean z;
        oe1 oe1Var;
        if (this.u != null) {
            return false;
        }
        boolean z2 = true;
        PanelFeatureState v0 = v0(i2, true);
        if (i2 == 0 && (oe1Var = this.r) != null && oe1Var.a() && !ViewConfiguration.get(this.k).hasPermanentMenuKey()) {
            if (!this.r.e()) {
                if (!this.R && R0(v0, keyEvent)) {
                    z2 = this.r.d();
                }
                z2 = false;
            } else {
                z2 = this.r.b();
            }
        } else {
            boolean z3 = v0.f4o;
            if (!z3 && !v0.n) {
                if (v0.m) {
                    if (v0.r) {
                        v0.m = false;
                        z = R0(v0, keyEvent);
                    } else {
                        z = true;
                    }
                    if (z) {
                        O0(v0, keyEvent);
                    }
                }
                z2 = false;
            } else {
                f0(v0, true);
                z2 = z3;
            }
        }
        if (z2) {
            AudioManager audioManager = (AudioManager) this.k.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
        }
        return z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void O0(androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState r12, android.view.KeyEvent r13) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.O0(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState, android.view.KeyEvent):void");
    }

    private boolean Q0(PanelFeatureState panelFeatureState, int i2, KeyEvent keyEvent, int i3) {
        MenuBuilder menuBuilder;
        boolean z = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.m || R0(panelFeatureState, keyEvent)) && (menuBuilder = panelFeatureState.j) != null) {
            z = menuBuilder.performShortcut(i2, keyEvent, i3);
        }
        if (z && (i3 & 1) == 0 && this.r == null) {
            f0(panelFeatureState, true);
        }
        return z;
    }

    private boolean R0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        boolean z;
        oe1 oe1Var;
        int i2;
        boolean z2;
        oe1 oe1Var2;
        oe1 oe1Var3;
        if (this.R) {
            return false;
        }
        if (panelFeatureState.m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.N;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            f0(panelFeatureState2, false);
        }
        Window.Callback x0 = x0();
        if (x0 != null) {
            panelFeatureState.i = x0.onCreatePanelView(panelFeatureState.a);
        }
        int i3 = panelFeatureState.a;
        if (i3 != 0 && i3 != 108) {
            z = false;
        } else {
            z = true;
        }
        if (z && (oe1Var3 = this.r) != null) {
            oe1Var3.setMenuPrepared();
        }
        if (panelFeatureState.i == null && (!z || !(P0() instanceof ToolbarActionBar))) {
            MenuBuilder menuBuilder = panelFeatureState.j;
            if (menuBuilder == null || panelFeatureState.r) {
                if (menuBuilder == null && (!B0(panelFeatureState) || panelFeatureState.j == null)) {
                    return false;
                }
                if (z && this.r != null) {
                    if (this.s == null) {
                        this.s = new h();
                    }
                    this.r.setMenu(panelFeatureState.j, this.s);
                }
                panelFeatureState.j.h0();
                if (!x0.onCreatePanelMenu(panelFeatureState.a, panelFeatureState.j)) {
                    panelFeatureState.c(null);
                    if (z && (oe1Var = this.r) != null) {
                        oe1Var.setMenu(null, this.s);
                    }
                    return false;
                }
                panelFeatureState.r = false;
            }
            panelFeatureState.j.h0();
            Bundle bundle = panelFeatureState.s;
            if (bundle != null) {
                panelFeatureState.j.R(bundle);
                panelFeatureState.s = null;
            }
            if (!x0.onPreparePanel(0, panelFeatureState.i, panelFeatureState.j)) {
                if (z && (oe1Var2 = this.r) != null) {
                    oe1Var2.setMenu(null, this.s);
                }
                panelFeatureState.j.g0();
                return false;
            }
            if (keyEvent != null) {
                i2 = keyEvent.getDeviceId();
            } else {
                i2 = -1;
            }
            if (KeyCharacterMap.load(i2).getKeyboardType() != 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            panelFeatureState.p = z2;
            panelFeatureState.j.setQwertyMode(z2);
            panelFeatureState.j.g0();
        }
        panelFeatureState.m = true;
        panelFeatureState.n = false;
        this.N = panelFeatureState;
        return true;
    }

    private void S0(boolean z) {
        oe1 oe1Var = this.r;
        if (oe1Var != null && oe1Var.a() && (!ViewConfiguration.get(this.k).hasPermanentMenuKey() || this.r.f())) {
            Window.Callback x0 = x0();
            if (this.r.e() && z) {
                this.r.b();
                if (!this.R) {
                    x0.onPanelClosed(108, v0(0, true).j);
                    return;
                }
                return;
            } else if (x0 != null && !this.R) {
                if (this.Z && (this.f0 & 1) != 0) {
                    this.l.getDecorView().removeCallbacks(this.v0);
                    this.v0.run();
                }
                PanelFeatureState v0 = v0(0, true);
                MenuBuilder menuBuilder = v0.j;
                if (menuBuilder != null && !v0.r && x0.onPreparePanel(0, v0.i, menuBuilder)) {
                    x0.onMenuOpened(108, v0.j);
                    this.r.d();
                    return;
                }
                return;
            } else {
                return;
            }
        }
        PanelFeatureState v02 = v0(0, true);
        v02.q = true;
        f0(v02, false);
        O0(v02, null);
    }

    private int T0(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        } else if (i2 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            return 109;
        } else {
            return i2;
        }
    }

    private boolean V(boolean z) {
        return W(z, true);
    }

    private boolean W(boolean z, boolean z2) {
        androidx.core.os.a aVar;
        if (this.R) {
            return false;
        }
        int a0 = a0();
        int E02 = E0(this.k, a0);
        if (Build.VERSION.SDK_INT < 33) {
            aVar = Z(this.k);
        } else {
            aVar = null;
        }
        if (!z2 && aVar != null) {
            aVar = u0(this.k.getResources().getConfiguration());
        }
        boolean d1 = d1(E02, aVar, z);
        if (a0 == 0) {
            t0(this.k).e();
        } else {
            q qVar = this.X;
            if (qVar != null) {
                qVar.a();
            }
        }
        if (a0 == 3) {
            s0(this.k).e();
        } else {
            q qVar2 = this.Y;
            if (qVar2 != null) {
                qVar2.a();
            }
        }
        return d1;
    }

    private void X() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.B.findViewById(16908290);
        View decorView = this.l.getDecorView();
        contentFrameLayout.setDecorPadding(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.k.obtainStyledAttributes(R$styleable.AppCompatTheme);
        obtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        int i2 = R$styleable.AppCompatTheme_windowFixedWidthMajor;
        if (obtainStyledAttributes.hasValue(i2)) {
            obtainStyledAttributes.getValue(i2, contentFrameLayout.getFixedWidthMajor());
        }
        int i3 = R$styleable.AppCompatTheme_windowFixedWidthMinor;
        if (obtainStyledAttributes.hasValue(i3)) {
            obtainStyledAttributes.getValue(i3, contentFrameLayout.getFixedWidthMinor());
        }
        int i4 = R$styleable.AppCompatTheme_windowFixedHeightMajor;
        if (obtainStyledAttributes.hasValue(i4)) {
            obtainStyledAttributes.getValue(i4, contentFrameLayout.getFixedHeightMajor());
        }
        int i5 = R$styleable.AppCompatTheme_windowFixedHeightMinor;
        if (obtainStyledAttributes.hasValue(i5)) {
            obtainStyledAttributes.getValue(i5, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private boolean X0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ViewCompat.isAttachedToWindow((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private void Y(@NonNull Window window) {
        if (this.l == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof o)) {
                o oVar = new o(callback);
                this.m = oVar;
                window.setCallback(oVar);
                x38 u = x38.u(this.k, null, F0);
                Drawable h2 = u.h(0);
                if (h2 != null) {
                    window.setBackgroundDrawable(h2);
                }
                u.w();
                this.l = window;
                if (Build.VERSION.SDK_INT >= 33 && this.B0 == null) {
                    P(null);
                    return;
                }
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    private int a0() {
        int i2 = this.T;
        if (i2 == -100) {
            return AppCompatDelegate.n();
        }
        return i2;
    }

    private void a1() {
        if (!this.A) {
            return;
        }
        throw new AndroidRuntimeException("Window feature must be requested before adding content");
    }

    @Nullable
    private AppCompatActivity b1() {
        for (Context context = this.k; context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof AppCompatActivity) {
                return (AppCompatActivity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private void c1(Configuration configuration) {
        Activity activity = (Activity) this.j;
        if (activity instanceof j24) {
            if (((j24) activity).getLifecycle().b().isAtLeast(Lifecycle.State.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else if (this.Q && !this.R) {
            activity.onConfigurationChanged(configuration);
        }
    }

    private void d0() {
        q qVar = this.X;
        if (qVar != null) {
            qVar.a();
        }
        q qVar2 = this.Y;
        if (qVar2 != null) {
            qVar2.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean d1(int r9, @androidx.annotation.Nullable androidx.core.os.a r10, boolean r11) {
        /*
            r8 = this;
            android.content.Context r1 = r8.k
            r4 = 0
            r5 = 0
            r0 = r8
            r2 = r9
            r3 = r10
            android.content.res.Configuration r0 = r0.g0(r1, r2, r3, r4, r5)
            android.content.Context r1 = r8.k
            int r1 = r8.r0(r1)
            android.content.res.Configuration r2 = r8.S
            if (r2 != 0) goto L1f
            android.content.Context r2 = r8.k
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
        L1f:
            int r3 = r2.uiMode
            r3 = r3 & 48
            int r4 = r0.uiMode
            r4 = r4 & 48
            androidx.core.os.a r2 = r8.u0(r2)
            r5 = 0
            if (r10 != 0) goto L30
            r0 = r5
            goto L34
        L30:
            androidx.core.os.a r0 = r8.u0(r0)
        L34:
            r6 = 0
            if (r3 == r4) goto L3a
            r3 = 512(0x200, float:7.175E-43)
            goto L3b
        L3a:
            r3 = 0
        L3b:
            if (r0 == 0) goto L45
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L45
            r3 = r3 | 8196(0x2004, float:1.1485E-41)
        L45:
            int r2 = ~r1
            r2 = r2 & r3
            r7 = 1
            if (r2 == 0) goto L6f
            if (r11 == 0) goto L6f
            boolean r11 = r8.P
            if (r11 == 0) goto L6f
            boolean r11 = androidx.appcompat.app.AppCompatDelegateImpl.G0
            if (r11 != 0) goto L58
            boolean r11 = r8.Q
            if (r11 == 0) goto L6f
        L58:
            java.lang.Object r11 = r8.j
            boolean r2 = r11 instanceof android.app.Activity
            if (r2 == 0) goto L6f
            android.app.Activity r11 = (android.app.Activity) r11
            boolean r11 = r11.isChild()
            if (r11 != 0) goto L6f
            java.lang.Object r11 = r8.j
            android.app.Activity r11 = (android.app.Activity) r11
            androidx.core.app.ActivityCompat.recreate(r11)
            r11 = 1
            goto L70
        L6f:
            r11 = 0
        L70:
            if (r11 != 0) goto L7d
            if (r3 == 0) goto L7d
            r11 = r3 & r1
            if (r11 != r3) goto L79
            r6 = 1
        L79:
            r8.f1(r4, r0, r6, r5)
            goto L7e
        L7d:
            r7 = r11
        L7e:
            if (r7 == 0) goto L9a
            java.lang.Object r11 = r8.j
            boolean r1 = r11 instanceof androidx.appcompat.app.AppCompatActivity
            if (r1 == 0) goto L9a
            r1 = r3 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L8f
            androidx.appcompat.app.AppCompatActivity r11 = (androidx.appcompat.app.AppCompatActivity) r11
            r11.onNightModeChanged(r9)
        L8f:
            r9 = r3 & 4
            if (r9 == 0) goto L9a
            java.lang.Object r9 = r8.j
            androidx.appcompat.app.AppCompatActivity r9 = (androidx.appcompat.app.AppCompatActivity) r9
            r9.onLocalesChanged(r10)
        L9a:
            if (r7 == 0) goto Laf
            if (r0 == 0) goto Laf
            android.content.Context r9 = r8.k
            android.content.res.Resources r9 = r9.getResources()
            android.content.res.Configuration r9 = r9.getConfiguration()
            androidx.core.os.a r9 = r8.u0(r9)
            r8.V0(r9)
        Laf:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.d1(int, androidx.core.os.a, boolean):boolean");
    }

    private void f1(int i2, @Nullable androidx.core.os.a aVar, boolean z, @Nullable Configuration configuration) {
        Resources resources = this.k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i2 | (resources.getConfiguration().uiMode & (-49));
        if (aVar != null) {
            U0(configuration2, aVar);
        }
        resources.updateConfiguration(configuration2, null);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 26) {
            ek6.a(resources);
        }
        int i4 = this.U;
        if (i4 != 0) {
            this.k.setTheme(i4);
            if (i3 >= 23) {
                this.k.getTheme().applyStyle(this.U, true);
            }
        }
        if (z && (this.j instanceof Activity)) {
            c1(configuration2);
        }
    }

    @NonNull
    private Configuration g0(@NonNull Context context, int i2, @Nullable androidx.core.os.a aVar, @Nullable Configuration configuration, boolean z) {
        int i3;
        if (i2 != 1) {
            if (i2 != 2) {
                if (z) {
                    i3 = 0;
                } else {
                    i3 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
                }
            } else {
                i3 = 32;
            }
        } else {
            i3 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        if (aVar != null) {
            U0(configuration2, aVar);
        }
        return configuration2;
    }

    private ViewGroup h0() {
        ViewGroup viewGroup;
        Context context;
        TypedArray obtainStyledAttributes = this.k.obtainStyledAttributes(R$styleable.AppCompatTheme);
        int i2 = R$styleable.AppCompatTheme_windowActionBar;
        if (obtainStyledAttributes.hasValue(i2)) {
            if (obtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowNoTitle, false)) {
                I(1);
            } else if (obtainStyledAttributes.getBoolean(i2, false)) {
                I(108);
            }
            if (obtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionBarOverlay, false)) {
                I(109);
            }
            if (obtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionModeOverlay, false)) {
                I(10);
            }
            this.J = obtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_android_windowIsFloating, false);
            obtainStyledAttributes.recycle();
            n0();
            this.l.getDecorView();
            LayoutInflater from = LayoutInflater.from(this.k);
            if (!this.K) {
                if (this.J) {
                    viewGroup = (ViewGroup) from.inflate(R$layout.abc_dialog_title_material, (ViewGroup) null);
                    this.H = false;
                    this.G = false;
                } else if (this.G) {
                    TypedValue typedValue = new TypedValue();
                    this.k.getTheme().resolveAttribute(R$attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        context = new c51(this.k, typedValue.resourceId);
                    } else {
                        context = this.k;
                    }
                    viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R$layout.abc_screen_toolbar, (ViewGroup) null);
                    oe1 oe1Var = (oe1) viewGroup.findViewById(R$id.decor_content_parent);
                    this.r = oe1Var;
                    oe1Var.setWindowCallback(x0());
                    if (this.H) {
                        this.r.g(109);
                    }
                    if (this.E) {
                        this.r.g(2);
                    }
                    if (this.F) {
                        this.r.g(5);
                    }
                } else {
                    viewGroup = null;
                }
            } else {
                viewGroup = this.I ? (ViewGroup) from.inflate(R$layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(R$layout.abc_screen_simple, (ViewGroup) null);
            }
            if (viewGroup != null) {
                ViewCompat.setOnApplyWindowInsetsListener(viewGroup, new b());
                if (this.r == null) {
                    this.C = (TextView) viewGroup.findViewById(R$id.title);
                }
                fv8.c(viewGroup);
                ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R$id.action_bar_activity_content);
                ViewGroup viewGroup2 = (ViewGroup) this.l.findViewById(16908290);
                if (viewGroup2 != null) {
                    while (viewGroup2.getChildCount() > 0) {
                        View childAt = viewGroup2.getChildAt(0);
                        viewGroup2.removeViewAt(0);
                        contentFrameLayout.addView(childAt);
                    }
                    viewGroup2.setId(-1);
                    contentFrameLayout.setId(16908290);
                    if (viewGroup2 instanceof FrameLayout) {
                        ((FrameLayout) viewGroup2).setForeground(null);
                    }
                }
                this.l.setContentView(viewGroup);
                contentFrameLayout.setAttachListener(new c());
                return viewGroup;
            }
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.G + ", windowActionBarOverlay: " + this.H + ", android:windowIsFloating: " + this.J + ", windowActionModeOverlay: " + this.I + ", windowNoTitle: " + this.K + " }");
        }
        obtainStyledAttributes.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    private void h1(View view) {
        int color;
        if ((ViewCompat.getWindowSystemUiVisibility(view) & FragmentTransaction.TRANSIT_EXIT_MASK) != 0) {
            color = ContextCompat.getColor(this.k, R$color.abc_decor_view_status_guard_light);
        } else {
            color = ContextCompat.getColor(this.k, R$color.abc_decor_view_status_guard);
        }
        view.setBackgroundColor(color);
    }

    private void m0() {
        if (!this.A) {
            this.B = h0();
            CharSequence w0 = w0();
            if (!TextUtils.isEmpty(w0)) {
                oe1 oe1Var = this.r;
                if (oe1Var != null) {
                    oe1Var.setWindowTitle(w0);
                } else if (P0() != null) {
                    P0().setWindowTitle(w0);
                } else {
                    TextView textView = this.C;
                    if (textView != null) {
                        textView.setText(w0);
                    }
                }
            }
            X();
            N0(this.B);
            this.A = true;
            PanelFeatureState v0 = v0(0, false);
            if (!this.R) {
                if (v0 == null || v0.j == null) {
                    C0(108);
                }
            }
        }
    }

    private void n0() {
        if (this.l == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                Y(((Activity) obj).getWindow());
            }
        }
        if (this.l != null) {
            return;
        }
        throw new IllegalStateException("We have not been given a Window");
    }

    @NonNull
    private static Configuration p0(@NonNull Configuration configuration, @Nullable Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f2 = configuration.fontScale;
            float f3 = configuration2.fontScale;
            if (f2 != f3) {
                configuration3.fontScale = f3;
            }
            int i2 = configuration.mcc;
            int i3 = configuration2.mcc;
            if (i2 != i3) {
                configuration3.mcc = i3;
            }
            int i4 = configuration.mnc;
            int i5 = configuration2.mnc;
            if (i4 != i5) {
                configuration3.mnc = i5;
            }
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 24) {
                l.a(configuration, configuration2, configuration3);
            } else if (!uc5.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i7 = configuration.touchscreen;
            int i8 = configuration2.touchscreen;
            if (i7 != i8) {
                configuration3.touchscreen = i8;
            }
            int i9 = configuration.keyboard;
            int i10 = configuration2.keyboard;
            if (i9 != i10) {
                configuration3.keyboard = i10;
            }
            int i11 = configuration.keyboardHidden;
            int i12 = configuration2.keyboardHidden;
            if (i11 != i12) {
                configuration3.keyboardHidden = i12;
            }
            int i13 = configuration.navigation;
            int i14 = configuration2.navigation;
            if (i13 != i14) {
                configuration3.navigation = i14;
            }
            int i15 = configuration.navigationHidden;
            int i16 = configuration2.navigationHidden;
            if (i15 != i16) {
                configuration3.navigationHidden = i16;
            }
            int i17 = configuration.orientation;
            int i18 = configuration2.orientation;
            if (i17 != i18) {
                configuration3.orientation = i18;
            }
            int i19 = configuration.screenLayout & 15;
            int i20 = configuration2.screenLayout;
            if (i19 != (i20 & 15)) {
                configuration3.screenLayout |= i20 & 15;
            }
            int i21 = configuration.screenLayout & PsExtractor.AUDIO_STREAM;
            int i22 = configuration2.screenLayout;
            if (i21 != (i22 & PsExtractor.AUDIO_STREAM)) {
                configuration3.screenLayout |= i22 & PsExtractor.AUDIO_STREAM;
            }
            int i23 = configuration.screenLayout & 48;
            int i24 = configuration2.screenLayout;
            if (i23 != (i24 & 48)) {
                configuration3.screenLayout |= i24 & 48;
            }
            int i25 = configuration.screenLayout & 768;
            int i26 = configuration2.screenLayout;
            if (i25 != (i26 & 768)) {
                configuration3.screenLayout |= i26 & 768;
            }
            if (i6 >= 26) {
                m.a(configuration, configuration2, configuration3);
            }
            int i27 = configuration.uiMode & 15;
            int i28 = configuration2.uiMode;
            if (i27 != (i28 & 15)) {
                configuration3.uiMode |= i28 & 15;
            }
            int i29 = configuration.uiMode & 48;
            int i30 = configuration2.uiMode;
            if (i29 != (i30 & 48)) {
                configuration3.uiMode |= i30 & 48;
            }
            int i31 = configuration.screenWidthDp;
            int i32 = configuration2.screenWidthDp;
            if (i31 != i32) {
                configuration3.screenWidthDp = i32;
            }
            int i33 = configuration.screenHeightDp;
            int i34 = configuration2.screenHeightDp;
            if (i33 != i34) {
                configuration3.screenHeightDp = i34;
            }
            int i35 = configuration.smallestScreenWidthDp;
            int i36 = configuration2.smallestScreenWidthDp;
            if (i35 != i36) {
                configuration3.smallestScreenWidthDp = i36;
            }
            j.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    private int r0(Context context) {
        int i2;
        if (!this.W && (this.j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 29) {
                    i2 = 269221888;
                } else if (i3 >= 24) {
                    i2 = 786432;
                } else {
                    i2 = 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.j.getClass()), i2);
                if (activityInfo != null) {
                    this.V = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e2) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e2);
                this.V = 0;
            }
        }
        this.W = true;
        return this.V;
    }

    private q s0(@NonNull Context context) {
        if (this.Y == null) {
            this.Y = new p(context);
        }
        return this.Y;
    }

    private q t0(@NonNull Context context) {
        if (this.X == null) {
            this.X = new r(ea8.a(context));
        }
        return this.X;
    }

    private void y0() {
        m0();
        if (this.G && this.f3o == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                this.f3o = new WindowDecorActionBar((Activity) this.j, this.H);
            } else if (obj instanceof Dialog) {
                this.f3o = new WindowDecorActionBar((Dialog) this.j);
            }
            ActionBar actionBar = this.f3o;
            if (actionBar != null) {
                actionBar.setDefaultDisplayHomeAsUpEnabled(this.w0);
            }
        }
    }

    private boolean z0(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.i;
        if (view != null) {
            panelFeatureState.h = view;
            return true;
        } else if (panelFeatureState.j == null) {
            return false;
        } else {
            if (this.t == null) {
                this.t = new t();
            }
            View view2 = (View) panelFeatureState.a(this.t);
            panelFeatureState.h = view2;
            if (view2 != null) {
                return true;
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.AppCompatDelegate.G(r3)
        L9:
            boolean r0 = r3.Z
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.l
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.v0
            r0.removeCallbacks(r1)
        L18:
            r0 = 1
            r3.R = r0
            int r0 = r3.T
            r1 = -100
            if (r0 == r1) goto L45
            java.lang.Object r0 = r3.j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L45
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L45
            o.xa7 r0 = androidx.appcompat.app.AppCompatDelegateImpl.D0
            java.lang.Object r1 = r3.j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.T
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L54
        L45:
            o.xa7 r0 = androidx.appcompat.app.AppCompatDelegateImpl.D0
            java.lang.Object r1 = r3.j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L54:
            androidx.appcompat.app.ActionBar r0 = r3.f3o
            if (r0 == 0) goto L5b
            r0.onDestroy()
        L5b:
            r3.d0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.A():void");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void B(Bundle bundle) {
        m0();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void C() {
        ActionBar t2 = t();
        if (t2 != null) {
            t2.setShowHideAnimationEnabled(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void D(Bundle bundle) {
    }

    public boolean D0() {
        return this.z;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void E() {
        W(true, false);
    }

    public int E0(@NonNull Context context, int i2) {
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 != 1 && i2 != 2) {
                    if (i2 == 3) {
                        return s0(context).c();
                    }
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
            } else if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                return -1;
            } else {
                return t0(context).c();
            }
        }
        return i2;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void F() {
        ActionBar t2 = t();
        if (t2 != null) {
            t2.setShowHideAnimationEnabled(false);
        }
    }

    public boolean F0() {
        boolean z = this.O;
        this.O = false;
        PanelFeatureState v0 = v0(0, false);
        if (v0 != null && v0.f4o) {
            if (!z) {
                f0(v0, true);
            }
            return true;
        }
        androidx.appcompat.view.a aVar = this.u;
        if (aVar != null) {
            aVar.finish();
            return true;
        }
        ActionBar t2 = t();
        if (t2 == null || !t2.collapseActionView()) {
            return false;
        }
        return true;
    }

    public boolean G0(int i2, KeyEvent keyEvent) {
        boolean z = true;
        if (i2 != 4) {
            if (i2 == 82) {
                H0(0, keyEvent);
                return true;
            }
        } else {
            if ((keyEvent.getFlags() & 128) == 0) {
                z = false;
            }
            this.O = z;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean I(int i2) {
        int T0 = T0(i2);
        if (this.K && T0 == 108) {
            return false;
        }
        if (this.G && T0 == 1) {
            this.G = false;
        }
        if (T0 != 1) {
            if (T0 != 2) {
                if (T0 != 5) {
                    if (T0 != 10) {
                        if (T0 != 108) {
                            if (T0 != 109) {
                                return this.l.requestFeature(T0);
                            }
                            a1();
                            this.H = true;
                            return true;
                        }
                        a1();
                        this.G = true;
                        return true;
                    }
                    a1();
                    this.I = true;
                    return true;
                }
                a1();
                this.F = true;
                return true;
            }
            a1();
            this.E = true;
            return true;
        }
        a1();
        this.K = true;
        return true;
    }

    public boolean I0(int i2, KeyEvent keyEvent) {
        ActionBar t2 = t();
        if (t2 != null && t2.onKeyShortcut(i2, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.N;
        if (panelFeatureState != null && Q0(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.N;
            if (panelFeatureState2 != null) {
                panelFeatureState2.n = true;
            }
            return true;
        }
        if (this.N == null) {
            PanelFeatureState v0 = v0(0, true);
            R0(v0, keyEvent);
            boolean Q0 = Q0(v0, keyEvent.getKeyCode(), keyEvent, 1);
            v0.m = false;
            if (Q0) {
                return true;
            }
        }
        return false;
    }

    public boolean J0(int i2, KeyEvent keyEvent) {
        if (i2 != 4) {
            if (i2 == 82) {
                K0(0, keyEvent);
                return true;
            }
        } else if (F0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void K(int i2) {
        m0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.k).inflate(i2, viewGroup);
        this.m.c(this.l.getCallback());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void L(View view) {
        m0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.m.c(this.l.getCallback());
    }

    public void L0(int i2) {
        ActionBar t2;
        if (i2 == 108 && (t2 = t()) != null) {
            t2.dispatchMenuVisibilityChanged(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void M(View view, ViewGroup.LayoutParams layoutParams) {
        m0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.m.c(this.l.getCallback());
    }

    public void M0(int i2) {
        if (i2 == 108) {
            ActionBar t2 = t();
            if (t2 != null) {
                t2.dispatchMenuVisibilityChanged(false);
            }
        } else if (i2 == 0) {
            PanelFeatureState v0 = v0(i2, true);
            if (v0.f4o) {
                f0(v0, false);
            }
        }
    }

    public void N0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @RequiresApi(17)
    public void O(int i2) {
        if (this.T != i2) {
            this.T = i2;
            if (this.P) {
                d();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @RequiresApi(33)
    public void P(@Nullable OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.P(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.B0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.C0) != null) {
            n.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.C0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.j;
            if ((obj instanceof Activity) && ((Activity) obj).getWindow() != null) {
                this.B0 = n.a((Activity) this.j);
                e1();
            }
        }
        this.B0 = onBackInvokedDispatcher;
        e1();
    }

    public final ActionBar P0() {
        return this.f3o;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void Q(Toolbar toolbar) {
        if (!(this.j instanceof Activity)) {
            return;
        }
        ActionBar t2 = t();
        if (!(t2 instanceof WindowDecorActionBar)) {
            this.p = null;
            if (t2 != null) {
                t2.onDestroy();
            }
            this.f3o = null;
            if (toolbar != null) {
                ToolbarActionBar toolbarActionBar = new ToolbarActionBar(toolbar, w0(), this.m);
                this.f3o = toolbarActionBar;
                this.m.e(toolbarActionBar.mMenuCallback);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.m.e(null);
            }
            v();
            return;
        }
        throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void R(@StyleRes int i2) {
        this.U = i2;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void S(CharSequence charSequence) {
        this.q = charSequence;
        oe1 oe1Var = this.r;
        if (oe1Var != null) {
            oe1Var.setWindowTitle(charSequence);
        } else if (P0() != null) {
            P0().setWindowTitle(charSequence);
        } else {
            TextView textView = this.C;
            if (textView != null) {
                textView.setText(charSequence);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public androidx.appcompat.view.a T(@NonNull a.InterfaceC0002a interfaceC0002a) {
        sm smVar;
        if (interfaceC0002a != null) {
            androidx.appcompat.view.a aVar = this.u;
            if (aVar != null) {
                aVar.finish();
            }
            i iVar = new i(interfaceC0002a);
            ActionBar t2 = t();
            if (t2 != null) {
                androidx.appcompat.view.a startActionMode = t2.startActionMode(iVar);
                this.u = startActionMode;
                if (startActionMode != null && (smVar = this.n) != null) {
                    smVar.onSupportActionModeStarted(startActionMode);
                }
            }
            if (this.u == null) {
                this.u = Z0(iVar);
            }
            e1();
            return this.u;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    public void U0(Configuration configuration, @NonNull androidx.core.os.a aVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            l.d(configuration, aVar);
            return;
        }
        j.d(configuration, aVar.d(0));
        j.c(configuration, aVar.d(0));
    }

    public void V0(androidx.core.os.a aVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            l.c(aVar);
        } else {
            Locale.setDefault(aVar.d(0));
        }
    }

    public final boolean W0() {
        ViewGroup viewGroup;
        if (this.A && (viewGroup = this.B) != null && ViewCompat.isLaidOut(viewGroup)) {
            return true;
        }
        return false;
    }

    public boolean Y0() {
        if (this.B0 == null) {
            return false;
        }
        PanelFeatureState v0 = v0(0, false);
        if ((v0 == null || !v0.f4o) && this.u == null) {
            return false;
        }
        return true;
    }

    @Nullable
    public androidx.core.os.a Z(@NonNull Context context) {
        androidx.core.os.a s2;
        androidx.core.os.a c2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33 || (s2 = AppCompatDelegate.s()) == null) {
            return null;
        }
        androidx.core.os.a u0 = u0(context.getApplicationContext().getResources().getConfiguration());
        if (i2 >= 24) {
            c2 = j84.b(s2, u0);
        } else if (s2.f()) {
            c2 = androidx.core.os.a.e();
        } else {
            c2 = androidx.core.os.a.c(s2.d(0).toString());
        }
        if (!c2.f()) {
            return c2;
        }
        return u0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.appcompat.view.a Z0(@androidx.annotation.NonNull androidx.appcompat.view.a.InterfaceC0002a r8) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.Z0(androidx.appcompat.view.a$a):androidx.appcompat.view.a");
    }

    public void b0(int i2, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i2 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.M;
                if (i2 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i2];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f4o) && !this.R) {
            this.m.d(this.l.getCallback(), i2, menu);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void c(View view, ViewGroup.LayoutParams layoutParams) {
        m0();
        ((ViewGroup) this.B.findViewById(16908290)).addView(view, layoutParams);
        this.m.c(this.l.getCallback());
    }

    public void c0(@NonNull MenuBuilder menuBuilder) {
        if (this.L) {
            return;
        }
        this.L = true;
        this.r.j();
        Window.Callback x0 = x0();
        if (x0 != null && !this.R) {
            x0.onPanelClosed(108, menuBuilder);
        }
        this.L = false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean d() {
        return V(true);
    }

    public void e0(int i2) {
        f0(v0(i2, true), true);
    }

    public void e1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean Y0 = Y0();
            if (Y0 && this.C0 == null) {
                this.C0 = n.b(this.B0, this);
            } else if (!Y0 && (onBackInvokedCallback = this.C0) != null) {
                n.c(this.B0, onBackInvokedCallback);
            }
        }
    }

    public void f0(PanelFeatureState panelFeatureState, boolean z) {
        ViewGroup viewGroup;
        oe1 oe1Var;
        if (z && panelFeatureState.a == 0 && (oe1Var = this.r) != null && oe1Var.e()) {
            c0(panelFeatureState.j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.k.getSystemService("window");
        if (windowManager != null && panelFeatureState.f4o && (viewGroup = panelFeatureState.g) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                b0(panelFeatureState.a, panelFeatureState, null);
            }
        }
        panelFeatureState.m = false;
        panelFeatureState.n = false;
        panelFeatureState.f4o = false;
        panelFeatureState.h = null;
        panelFeatureState.q = true;
        if (this.N == panelFeatureState) {
            this.N = null;
        }
        if (panelFeatureState.a == 0) {
            e1();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @NonNull
    @CallSuper
    public Context g(@NonNull Context context) {
        Configuration configuration;
        this.P = true;
        int E02 = E0(context, a0());
        if (AppCompatDelegate.w(context)) {
            AppCompatDelegate.U(context);
        }
        androidx.core.os.a Z = Z(context);
        if (H0 && (context instanceof ContextThemeWrapper)) {
            try {
                s.a((ContextThemeWrapper) context, g0(context, E02, Z, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof c51) {
            try {
                ((c51) context).a(g0(context, E02, Z, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!G0) {
            return super.g(context);
        }
        Configuration configuration2 = new Configuration();
        configuration2.uiMode = -1;
        configuration2.fontScale = 0.0f;
        Configuration configuration3 = j.a(context, configuration2).getResources().getConfiguration();
        Configuration configuration4 = context.getResources().getConfiguration();
        configuration3.uiMode = configuration4.uiMode;
        if (!configuration3.equals(configuration4)) {
            configuration = p0(configuration3, configuration4);
        } else {
            configuration = null;
        }
        Configuration g0 = g0(context, E02, Z, configuration, true);
        c51 c51Var = new c51(context, R$style.Theme_AppCompat_Empty);
        c51Var.a(g0);
        try {
            if (context.getTheme() != null) {
                a.f.a(c51Var.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.g(c51Var);
    }

    public final int g1(@Nullable WindowInsetsCompat windowInsetsCompat, @Nullable Rect rect) {
        int i2;
        boolean z;
        int k2;
        int l2;
        boolean z2;
        int i3 = 0;
        if (windowInsetsCompat != null) {
            i2 = windowInsetsCompat.m();
        } else if (rect != null) {
            i2 = rect.top;
        } else {
            i2 = 0;
        }
        ActionBarContextView actionBarContextView = this.v;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.v.getLayoutParams();
            boolean z3 = true;
            if (this.v.isShown()) {
                if (this.x0 == null) {
                    this.x0 = new Rect();
                    this.y0 = new Rect();
                }
                Rect rect2 = this.x0;
                Rect rect3 = this.y0;
                if (windowInsetsCompat == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(windowInsetsCompat.k(), windowInsetsCompat.m(), windowInsetsCompat.l(), windowInsetsCompat.j());
                }
                fv8.a(this.B, rect2, rect3);
                int i4 = rect2.top;
                int i5 = rect2.left;
                int i6 = rect2.right;
                WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(this.B);
                if (rootWindowInsets == null) {
                    k2 = 0;
                } else {
                    k2 = rootWindowInsets.k();
                }
                if (rootWindowInsets == null) {
                    l2 = 0;
                } else {
                    l2 = rootWindowInsets.l();
                }
                if (marginLayoutParams.topMargin == i4 && marginLayoutParams.leftMargin == i5 && marginLayoutParams.rightMargin == i6) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i4;
                    marginLayoutParams.leftMargin = i5;
                    marginLayoutParams.rightMargin = i6;
                    z2 = true;
                }
                if (i4 > 0 && this.D == null) {
                    View view = new View(this.k);
                    this.D = view;
                    view.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = k2;
                    layoutParams.rightMargin = l2;
                    this.B.addView(this.D, -1, layoutParams);
                } else {
                    View view2 = this.D;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i7 = marginLayoutParams2.height;
                        int i8 = marginLayoutParams.topMargin;
                        if (i7 != i8 || marginLayoutParams2.leftMargin != k2 || marginLayoutParams2.rightMargin != l2) {
                            marginLayoutParams2.height = i8;
                            marginLayoutParams2.leftMargin = k2;
                            marginLayoutParams2.rightMargin = l2;
                            this.D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view3 = this.D;
                if (view3 == null) {
                    z3 = false;
                }
                if (z3 && view3.getVisibility() != 0) {
                    h1(this.D);
                }
                if (!this.I && z3) {
                    i2 = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                this.v.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view4 = this.D;
        if (view4 != null) {
            if (!z) {
                i3 = 8;
            }
            view4.setVisibility(i3);
        }
        return i2;
    }

    public void i0() {
        MenuBuilder menuBuilder;
        oe1 oe1Var = this.r;
        if (oe1Var != null) {
            oe1Var.j();
        }
        if (this.w != null) {
            this.l.getDecorView().removeCallbacks(this.x);
            if (this.w.isShowing()) {
                try {
                    this.w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.w = null;
        }
        l0();
        PanelFeatureState v0 = v0(0, false);
        if (v0 != null && (menuBuilder = v0.j) != null) {
            menuBuilder.close();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public View j(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        boolean z;
        if (this.z0 == null) {
            String string = this.k.obtainStyledAttributes(R$styleable.AppCompatTheme).getString(R$styleable.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                this.z0 = new rn();
            } else {
                try {
                    this.z0 = (rn) this.k.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.z0 = new rn();
                }
            }
        }
        boolean z2 = E0;
        boolean z3 = false;
        if (z2) {
            if (this.A0 == null) {
                this.A0 = new z04();
            }
            if (this.A0.a(attributeSet)) {
                z = true;
            } else {
                if (attributeSet instanceof XmlPullParser) {
                    if (((XmlPullParser) attributeSet).getDepth() > 1) {
                        z3 = true;
                    }
                } else {
                    z3 = X0((ViewParent) view);
                }
                z = z3;
            }
        } else {
            z = false;
        }
        return this.z0.r(view, str, context, attributeSet, z, z2, true, hl8.d());
    }

    public boolean j0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.j;
        if (((obj instanceof ey3.a) || (obj instanceof in)) && (decorView = this.l.getDecorView()) != null && ey3.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.m.b(this.l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            return G0(keyCode, keyEvent);
        }
        return J0(keyCode, keyEvent);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    @Nullable
    public <T extends View> T k(@IdRes int i2) {
        m0();
        return (T) this.l.findViewById(i2);
    }

    public void k0(int i2) {
        PanelFeatureState v0;
        PanelFeatureState v02 = v0(i2, true);
        if (v02.j != null) {
            Bundle bundle = new Bundle();
            v02.j.T(bundle);
            if (bundle.size() > 0) {
                v02.s = bundle;
            }
            v02.j.h0();
            v02.j.clear();
        }
        v02.r = true;
        v02.q = true;
        if ((i2 == 108 || i2 == 0) && this.r != null && (v0 = v0(0, false)) != null) {
            v0.m = false;
            R0(v0, null);
        }
    }

    public void l0() {
        du8 du8Var = this.y;
        if (du8Var != null) {
            du8Var.c();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public Context m() {
        return this.k;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final a4 o() {
        return new f();
    }

    public PanelFeatureState o0(Menu menu) {
        int i2;
        PanelFeatureState[] panelFeatureStateArr = this.M;
        if (panelFeatureStateArr != null) {
            i2 = panelFeatureStateArr.length;
        } else {
            i2 = 0;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i3];
            if (panelFeatureState != null && panelFeatureState.j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return j(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.a
    public boolean onMenuItemSelected(@NonNull MenuBuilder menuBuilder, @NonNull MenuItem menuItem) {
        PanelFeatureState o0;
        Window.Callback x0 = x0();
        if (x0 != null && !this.R && (o0 = o0(menuBuilder.F())) != null) {
            return x0.onMenuItemSelected(o0.a, menuItem);
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.a
    public void onMenuModeChange(@NonNull MenuBuilder menuBuilder) {
        S0(true);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public int p() {
        return this.T;
    }

    public final Context q0() {
        Context context;
        ActionBar t2 = t();
        if (t2 != null) {
            context = t2.getThemedContext();
        } else {
            context = null;
        }
        if (context == null) {
            return this.k;
        }
        return context;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public MenuInflater r() {
        Context context;
        if (this.p == null) {
            y0();
            ActionBar actionBar = this.f3o;
            if (actionBar != null) {
                context = actionBar.getThemedContext();
            } else {
                context = this.k;
            }
            this.p = new bt7(context);
        }
        return this.p;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public ActionBar t() {
        y0();
        return this.f3o;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void u() {
        LayoutInflater from = LayoutInflater.from(this.k);
        if (from.getFactory() == null) {
            a14.a(from, this);
        } else if (!(from.getFactory2() instanceof AppCompatDelegateImpl)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    public androidx.core.os.a u0(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return l.b(configuration);
        }
        return androidx.core.os.a.c(k.b(configuration.locale));
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void v() {
        if (P0() != null && !t().invalidateOptionsMenu()) {
            C0(0);
        }
    }

    public PanelFeatureState v0(int i2, boolean z) {
        PanelFeatureState[] panelFeatureStateArr = this.M;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i2) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i2 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.M = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i2];
        if (panelFeatureState == null) {
            PanelFeatureState panelFeatureState2 = new PanelFeatureState(i2);
            panelFeatureStateArr[i2] = panelFeatureState2;
            return panelFeatureState2;
        }
        return panelFeatureState;
    }

    public final CharSequence w0() {
        Object obj = this.j;
        if (obj instanceof Activity) {
            return ((Activity) obj).getTitle();
        }
        return this.q;
    }

    public final Window.Callback x0() {
        return this.l.getCallback();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void y(Configuration configuration) {
        ActionBar t2;
        if (this.G && this.A && (t2 = t()) != null) {
            t2.onConfigurationChanged(configuration);
        }
        jn.b().g(this.k);
        this.S = new Configuration(this.k.getResources().getConfiguration());
        W(false, false);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void z(Bundle bundle) {
        String str;
        this.P = true;
        V(false);
        n0();
        Object obj = this.j;
        if (obj instanceof Activity) {
            try {
                str = b25.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                ActionBar P0 = P0();
                if (P0 == null) {
                    this.w0 = true;
                } else {
                    P0.setDefaultDisplayHomeAsUpEnabled(true);
                }
            }
            AppCompatDelegate.b(this);
        }
        this.S = new Configuration(this.k.getResources().getConfiguration());
        this.Q = true;
    }

    public AppCompatDelegateImpl(Dialog dialog, sm smVar) {
        this(dialog.getContext(), dialog.getWindow(), smVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private AppCompatDelegateImpl(Context context, Window window, sm smVar, Object obj) {
        AppCompatActivity b1;
        this.y = null;
        this.z = true;
        this.T = -100;
        this.v0 = new a();
        this.k = context;
        this.n = smVar;
        this.j = obj;
        if (this.T == -100 && (obj instanceof Dialog) && (b1 = b1()) != null) {
            this.T = b1.getDelegate().p();
        }
        if (this.T == -100) {
            xa7 xa7Var = D0;
            Integer num = (Integer) xa7Var.get(obj.getClass().getName());
            if (num != null) {
                this.T = num.intValue();
                xa7Var.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            Y(window);
        }
        jn.h();
    }

    /* loaded from: classes.dex */
    public class o extends m29 {
        private g b;
        private boolean c;
        private boolean d;
        private boolean e;

        public o(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.d = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.d = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.c = true;
                callback.onContentChanged();
            } finally {
                this.c = false;
            }
        }

        public void d(Window.Callback callback, int i, Menu menu) {
            try {
                this.e = true;
                callback.onPanelClosed(i, menu);
            } finally {
                this.e = false;
            }
        }

        @Override // o.m29, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.d) {
                return a().dispatchKeyEvent(keyEvent);
            }
            if (!AppCompatDelegateImpl.this.j0(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
                return false;
            }
            return true;
        }

        @Override // o.m29, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            if (!super.dispatchKeyShortcutEvent(keyEvent) && !AppCompatDelegateImpl.this.I0(keyEvent.getKeyCode(), keyEvent)) {
                return false;
            }
            return true;
        }

        public void e(@Nullable g gVar) {
            this.b = gVar;
        }

        public final ActionMode f(ActionMode.Callback callback) {
            b.a aVar = new b.a(AppCompatDelegateImpl.this.k, callback);
            androidx.appcompat.view.a T = AppCompatDelegateImpl.this.T(aVar);
            if (T != null) {
                return aVar.a(T);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.c) {
                a().onContentChanged();
            }
        }

        @Override // o.m29, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i == 0 && !(menu instanceof MenuBuilder)) {
                return false;
            }
            return super.onCreatePanelMenu(i, menu);
        }

        @Override // o.m29, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            View onCreatePanelView;
            g gVar = this.b;
            if (gVar != null && (onCreatePanelView = gVar.onCreatePanelView(i)) != null) {
                return onCreatePanelView;
            }
            return super.onCreatePanelView(i);
        }

        @Override // o.m29, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            AppCompatDelegateImpl.this.L0(i);
            return true;
        }

        @Override // o.m29, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            if (this.e) {
                a().onPanelClosed(i, menu);
                return;
            }
            super.onPanelClosed(i, menu);
            AppCompatDelegateImpl.this.M0(i);
        }

        @Override // o.m29, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            MenuBuilder menuBuilder;
            if (menu instanceof MenuBuilder) {
                menuBuilder = (MenuBuilder) menu;
            } else {
                menuBuilder = null;
            }
            if (i == 0 && menuBuilder == null) {
                return false;
            }
            boolean z = true;
            if (menuBuilder != null) {
                menuBuilder.e0(true);
            }
            g gVar = this.b;
            z = (gVar == null || !gVar.a(i)) ? false : false;
            if (!z) {
                z = super.onPreparePanel(i, view, menu);
            }
            if (menuBuilder != null) {
                menuBuilder.e0(false);
            }
            return z;
        }

        @Override // o.m29, android.view.Window.Callback
        @RequiresApi(24)
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            MenuBuilder menuBuilder;
            PanelFeatureState v0 = AppCompatDelegateImpl.this.v0(0, true);
            if (v0 != null && (menuBuilder = v0.j) != null) {
                super.onProvideKeyboardShortcuts(list, menuBuilder, i);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i);
            }
        }

        @Override // o.m29, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            if (AppCompatDelegateImpl.this.D0()) {
                return f(callback);
            }
            return super.onWindowStartingActionMode(callback);
        }

        @Override // o.m29, android.view.Window.Callback
        @RequiresApi(23)
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (AppCompatDelegateImpl.this.D0() && i == 0) {
                return f(callback);
            }
            return super.onWindowStartingActionMode(callback, i);
        }
    }
}
