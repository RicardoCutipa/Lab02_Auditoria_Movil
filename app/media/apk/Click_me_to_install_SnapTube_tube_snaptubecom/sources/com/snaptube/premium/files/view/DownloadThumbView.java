package com.snaptube.premium.files.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.wandoujia.base.R$dimen;
import com.wandoujia.base.R$drawable;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ax7;
import o.c61;
import o.cr3;
import o.d61;
import o.d88;
import o.gk3;
import o.hi6;
import o.i14;
import o.kb0;
import o.mp3;
import o.nf1;
import o.nn1;
import o.pn2;
import o.po0;
import o.rj0;
import o.si6;
import o.tu2;
import o.vv7;
import o.x04;
import o.xd0;
import o.y91;
import o.ys7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 a2\u00020\u0001:\u0002bcB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017JA\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u001a0\u001a0\u001c*\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000e\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b \u0010!J#\u0010#\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\"\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\"\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b%\u0010$J\u0019\u0010'\u001a\u00020\u00122\b\u0010&\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b'\u0010(J#\u0010*\u001a\u00020\u00122\b\u0010&\u001a\u0004\u0018\u00010\u000f2\b\u0010)\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b*\u0010+J%\u0010.\u001a\u0004\u0018\u00010\u001a2\b\b\u0001\u0010,\u001a\u00020\u00062\b\b\u0001\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00122\u0006\u00100\u001a\u00020\nH\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0012H\u0002¢\u0006\u0004\b3\u00104R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010@\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010C\u001a\u00020;8\u0006¢\u0006\f\n\u0004\bA\u0010=\u001a\u0004\bB\u0010?R\u001b\u0010G\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00107\u001a\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010=R\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010O\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010.R\u001d\u0010S\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u00107\u001a\u0004\bQ\u0010RR\u001d\u0010V\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u00107\u001a\u0004\bU\u0010RR\u001d\u0010Y\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u00107\u001a\u0004\bX\u0010RR\u001d\u0010\\\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u00107\u001a\u0004\b[\u0010RR\u0015\u0010`\u001a\u00020]*\u00020J8F¢\u0006\u0006\u001a\u0004\b^\u0010_\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006d"}, d2 = {"Lcom/snaptube/premium/files/view/DownloadThumbView;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "d0", "()Z", "Lcom/snaptube/premium/files/view/DownloadThumbView$Type;", "type", "", "cover", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "Lo/dd8;", "X", "(Lcom/snaptube/premium/files/view/DownloadThumbView$Type;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/graphics/Bitmap;", "getCoverBitmap", "()Landroid/graphics/Bitmap;", "Lo/ti6;", "url", "Landroid/graphics/drawable/Drawable;", "drawable", "Lo/hi6;", "kotlin.jvm.PlatformType", "j0", "(Lo/ti6;Ljava/lang/String;Landroid/graphics/drawable/Drawable;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCoverTag", "()Ljava/lang/String;", "fallbackCover", "f0", "(Ljava/lang/String;Ljava/lang/String;)V", "k0", "fileCover", "e0", "(Ljava/lang/String;)V", "placeholder", "i0", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "bg", "icon", "Z", "(II)Landroid/graphics/drawable/Drawable;", "bool", "setMusicCoverVisible", "(Z)V", "l0", "()V", "Lo/x04;", "j", "Lo/i14;", "getBinding", "()Lo/x04;", "binding", "Landroid/widget/ImageView;", CampaignEx.JSON_KEY_AD_K, "Landroid/widget/ImageView;", "getIvCover", "()Landroid/widget/ImageView;", "ivCover", "l", "getIvMusicCover", "ivMusicCover", "m", "getCoverSize", "()I", "coverSize", "n", "ivMusicCD", "Landroid/view/View;", o.a, "Landroid/view/View;", "vShadowCover", TtmlNode.TAG_P, "loadCoverSuccess", "q", "getDefaultMusicDrawable", "()Landroid/graphics/drawable/Drawable;", "defaultMusicDrawable", CampaignEx.JSON_KEY_AD_R, "getDefaultVideoDrawable", "defaultVideoDrawable", "s", "getDefaultImageDrawable", "defaultImageDrawable", "t", "getDefaultOtherDrawable", "defaultOtherDrawable", "Lo/c61;", "b0", "(Landroid/view/View;)Lo/c61;", "viewScope", "u", "a", "Type", "base_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDownloadThumbView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadThumbView.kt\ncom/snaptube/premium/files/view/DownloadThumbView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,374:1\n262#2,2:375\n262#2,2:377\n262#2,2:379\n262#2,2:381\n262#2,2:383\n262#2,2:385\n*S KotlinDebug\n*F\n+ 1 DownloadThumbView.kt\ncom/snaptube/premium/files/view/DownloadThumbView\n*L\n327#1:375,2\n328#1:377,2\n329#1:379,2\n333#1:381,2\n334#1:383,2\n335#1:385,2\n*E\n"})
/* loaded from: classes4.dex */
public final class DownloadThumbView extends CardView {
    public static final a u = new a(null);
    public static final String[] v = {"mp3", "m4a", "spf"};
    public final i14 j;
    public final ImageView k;
    public final ImageView l;
    public final i14 m;
    public final ImageView n;

    /* renamed from: o  reason: collision with root package name */
    public final View f435o;
    public boolean p;
    public final i14 q;
    public final i14 r;
    public final i14 s;
    public final i14 t;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/snaptube/premium/files/view/DownloadThumbView$Type;", "", "(Ljava/lang/String;I)V", "AUDIO", "VIDEO", "IMAGE", "OTHER", "APK", "AUDIO_CONVERTING", "base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum Type {
        AUDIO,
        VIDEO,
        IMAGE,
        OTHER,
        APK,
        AUDIO_CONVERTING
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Type.values().length];
            try {
                iArr[Type.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Type.AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Type.AUDIO_CONVERTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Type.VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Type.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Type.APK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends y91 {
        public final /* synthetic */ String d;
        public final /* synthetic */ DownloadThumbView e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, DownloadThumbView downloadThumbView, int i, int i2) {
            super(i, i2);
            this.d = str;
            this.e = downloadThumbView;
        }

        @Override // o.ax7
        /* renamed from: a */
        public void i(Drawable drawable, d88 d88Var) {
            cr3.f(drawable, "resource");
            if (TextUtils.equals(this.d, this.e.getCoverTag())) {
                this.e.l0();
                ((hi6) ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.w(this.e.getIvCover()).t(drawable).f0(this.e.getDefaultImageDrawable())).n(this.e.getDefaultImageDrawable())).r0(new kb0(1, 240))).o0(true)).H0(this.e.getIvCover());
                ((hi6) ((hi6) com.bumptech.glide.a.w(this.e.getIvMusicCover()).t(drawable).t0(new rj0(), new po0())).o0(true)).H0(this.e.getIvMusicCover());
                this.e.p = true;
            }
        }

        @Override // o.ax7
        public void p(Drawable drawable) {
        }

        @Override // o.y91, o.ax7
        public void s(Drawable drawable) {
            if (TextUtils.equals(this.d, this.e.getCoverTag())) {
                this.e.p = false;
                this.e.l0();
                this.e.getIvCover().setImageDrawable(drawable);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements si6 {
        public final /* synthetic */ String a;
        public final /* synthetic */ DownloadThumbView b;

        public d(String str, DownloadThumbView downloadThumbView) {
            this.a = str;
            this.b = downloadThumbView;
        }

        @Override // o.si6
        /* renamed from: a */
        public boolean d(Drawable drawable, Object obj, ax7 ax7Var, DataSource dataSource, boolean z) {
            if (TextUtils.equals(this.a, this.b.getCoverTag())) {
                this.b.p = true;
                return false;
            }
            return false;
        }

        @Override // o.si6
        public boolean c(GlideException glideException, Object obj, ax7 ax7Var, boolean z) {
            if (TextUtils.equals(this.a, this.b.getCoverTag())) {
                this.b.p = false;
                return false;
            }
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public static final class e implements View.OnAttachStateChangeListener {
        public final /* synthetic */ Ref$ObjectRef a;
        public final /* synthetic */ View b;
        public final /* synthetic */ int c;

        public e(Ref$ObjectRef ref$ObjectRef, View view, int i) {
            this.a = ref$ObjectRef;
            this.b = view;
            this.c = i;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            cr3.f(view, "v");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            cr3.f(view, "v");
            d61.d((c61) this.a.element, null, 1, null);
            this.b.setTag(this.c, null);
            this.b.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadThumbView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    public static final void g0(String str, String str2, DownloadThumbView downloadThumbView, Drawable drawable) {
        if (str == null) {
            str = str2;
        }
        if (!TextUtils.equals(str, downloadThumbView.getCoverTag())) {
            return;
        }
        downloadThumbView.p = false;
        downloadThumbView.setMusicCoverVisible(false);
        downloadThumbView.k.setImageDrawable(drawable);
    }

    private final x04 getBinding() {
        return (x04) this.j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCoverSize() {
        return ((Number) this.m.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getCoverTag() {
        Object tag = this.k.getTag();
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Drawable getDefaultImageDrawable() {
        return (Drawable) this.s.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Drawable getDefaultMusicDrawable() {
        return (Drawable) this.q.getValue();
    }

    private final Drawable getDefaultOtherDrawable() {
        return (Drawable) this.t.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Drawable getDefaultVideoDrawable() {
        return (Drawable) this.r.getValue();
    }

    public static final void h0(String str, String str2, DownloadThumbView downloadThumbView, Drawable drawable) {
        if (str == null) {
            str = str2;
        }
        if (!TextUtils.equals(str, downloadThumbView.getCoverTag())) {
            return;
        }
        downloadThumbView.setMusicCoverVisible(true);
        ((hi6) ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.w(downloadThumbView.k).t(drawable).f0(downloadThumbView.getDefaultMusicDrawable())).n(downloadThumbView.getDefaultMusicDrawable())).r0(new kb0(pn2.a(1.0f), 40))).o0(true)).H0(downloadThumbView.k);
        ((hi6) ((hi6) com.bumptech.glide.a.w(downloadThumbView.l).t(drawable).t0(new rj0(), new po0())).o0(true)).H0(downloadThumbView.l);
        downloadThumbView.p = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMusicCoverVisible(boolean z) {
        int i;
        int i2;
        ImageView imageView = this.l;
        int i3 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = this.n;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        View view = this.f435o;
        if (z) {
            i3 = 0;
        }
        view.setVisibility(i3);
    }

    public final void X(Type type, String str, String str2) {
        cr3.f(type, "type");
        this.p = false;
        if (!vv7.U(this.k.getContext())) {
            return;
        }
        switch (b.a[type.ordinal()]) {
            case 1:
                i0(str, getDefaultImageDrawable());
                return;
            case 2:
                f0(str2, str);
                return;
            case 3:
                f0(str, str2);
                return;
            case 4:
                k0(str, str2);
                return;
            case 5:
                i0(str, getDefaultOtherDrawable());
                return;
            case 6:
                e0(str);
                return;
            default:
                return;
        }
    }

    public final Drawable Z(int i, int i2) {
        return gk3.i(getContext(), i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, java.lang.Object, o.c61] */
    public final c61 b0(View view) {
        T t;
        cr3.f(view, "<this>");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Object tag = view.getTag(1112494209);
        if (tag instanceof c61) {
            t = (c61) tag;
        } else {
            t = 0;
        }
        ref$ObjectRef.element = t;
        if (t == 0) {
            ?? a2 = d61.a(ys7.b(null, 1, null).plus(nn1.c()));
            ref$ObjectRef.element = a2;
            view.setTag(1112494209, a2);
            view.addOnAttachStateChangeListener(new e(ref$ObjectRef, view, 1112494209));
        }
        return (c61) ref$ObjectRef.element;
    }

    public final boolean d0() {
        return this.p;
    }

    public final void e0(String str) {
        this.k.setTag(str);
        ((hi6) ((hi6) com.bumptech.glide.a.w(this.l).y(str).f0(getDefaultImageDrawable())).n(getDefaultImageDrawable())).E0(new c(str, this, getCoverSize(), getCoverSize()));
    }

    public final void f0(String str, String str2) {
        String str3;
        ImageView imageView = this.k;
        if (str == null) {
            str3 = str2;
        } else {
            str3 = str;
        }
        imageView.setTag(str3);
        xd0.d(b0(this.k), null, null, new DownloadThumbView$loadAudioCover$1(str, str2, this, null), 3, null);
        xd0.d(b0(this.l), null, null, new DownloadThumbView$loadAudioCover$2(this, str, str2, null), 3, null);
    }

    @NotNull
    public final Bitmap getCoverBitmap() {
        Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.RGB_565);
        cr3.e(createBitmap, "createBitmap(width, height, Bitmap.Config.RGB_565)");
        draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @NotNull
    public final ImageView getIvCover() {
        return this.k;
    }

    @NotNull
    public final ImageView getIvMusicCover() {
        return this.l;
    }

    public final void i0(String str, Drawable drawable) {
        if (this.k.getTag() == null) {
            this.k.setImageDrawable(drawable);
        }
        this.k.setTag(str);
        setMusicCoverVisible(false);
        ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.w(this.k).y(str).f0(drawable)).n(drawable)).J0(new d(str, this)).c0(getCoverSize())).H0(this.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j0(o.ti6 r11, java.lang.String r12, android.graphics.drawable.Drawable r13, int r14, kotlin.coroutines.Continuation r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof com.snaptube.premium.files.view.DownloadThumbView$loadUrl$1
            if (r0 == 0) goto L13
            r0 = r15
            com.snaptube.premium.files.view.DownloadThumbView$loadUrl$1 r0 = (com.snaptube.premium.files.view.DownloadThumbView$loadUrl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.snaptube.premium.files.view.DownloadThumbView$loadUrl$1 r0 = new com.snaptube.premium.files.view.DownloadThumbView$loadUrl$1
            r0.<init>(r10, r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.c.b(r15)
            goto L4c
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            kotlin.c.b(r15)
            kotlinx.coroutines.CoroutineDispatcher r15 = o.nn1.b()
            com.snaptube.premium.files.view.DownloadThumbView$loadUrl$2 r2 = new com.snaptube.premium.files.view.DownloadThumbView$loadUrl$2
            r9 = 0
            r4 = r2
            r5 = r12
            r6 = r11
            r7 = r14
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r0.label = r3
            java.lang.Object r15 = o.xd0.g(r15, r2, r0)
            if (r15 != r1) goto L4c
            return r1
        L4c:
            java.lang.String r11 = "RequestManager.loadUrl(u…able).error(drawable)\n  }"
            o.cr3.e(r15, r11)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.files.view.DownloadThumbView.j0(o.ti6, java.lang.String, android.graphics.drawable.Drawable, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void k0(String str, String str2) {
        String str3;
        if (this.k.getTag() == null) {
            this.k.setImageDrawable(getDefaultVideoDrawable());
        }
        ImageView imageView = this.k;
        if (str == null) {
            str3 = str2;
        } else {
            str3 = str;
        }
        imageView.setTag(str3);
        setMusicCoverVisible(false);
        xd0.d(b0(this.k), null, null, new DownloadThumbView$loadVideoCover$1(this, str, str2, null), 3, null);
    }

    public final void l0() {
        this.l.setVisibility(0);
        this.n.setVisibility(8);
        this.f435o.setVisibility(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadThumbView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ DownloadThumbView(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadThumbView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.j = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.files.view.DownloadThumbView$binding$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final x04 invoke() {
                return x04.b(LayoutInflater.from(context), this);
            }
        });
        ImageView imageView = getBinding().b;
        cr3.e(imageView, "binding.ivCover");
        this.k = imageView;
        ImageView imageView2 = getBinding().d;
        cr3.e(imageView2, "binding.ivMusicCover");
        this.l = imageView2;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.m = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.premium.files.view.DownloadThumbView$coverSize$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.media_cover_size_middle));
            }
        });
        ImageView imageView3 = getBinding().c;
        cr3.e(imageView3, "binding.ivMusicCd");
        this.n = imageView3;
        View view = getBinding().e;
        cr3.e(view, "binding.vShadowCover");
        this.f435o = view;
        this.q = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.premium.files.view.DownloadThumbView$defaultMusicDrawable$2
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final Drawable invoke() {
                Drawable Z;
                Z = DownloadThumbView.this.Z(R$drawable.bg_files_default_music_cover, com.snaptube.ui.library.R$drawable.ic_music);
                return Z;
            }
        });
        this.r = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.premium.files.view.DownloadThumbView$defaultVideoDrawable$2
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final Drawable invoke() {
                Drawable Z;
                Z = DownloadThumbView.this.Z(R$drawable.bg_files_default_video_cover, com.snaptube.ui.library.R$drawable.ic_youtube);
                return Z;
            }
        });
        this.s = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.premium.files.view.DownloadThumbView$defaultImageDrawable$2
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final Drawable invoke() {
                Drawable Z;
                Z = DownloadThumbView.this.Z(R$drawable.bg_files_default_image_cover, com.snaptube.ui.library.R$drawable.ic_image);
                return Z;
            }
        });
        this.t = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.premium.files.view.DownloadThumbView$defaultOtherDrawable$2
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final Drawable invoke() {
                Drawable Z;
                Z = DownloadThumbView.this.Z(R$drawable.bg_files_default_other_cover, com.snaptube.ui.library.R$drawable.ic_more_horizontal);
                return Z;
            }
        });
        setRadius(mp3.a(4));
    }
}
