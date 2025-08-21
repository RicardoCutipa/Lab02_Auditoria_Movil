package o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.api.AnnotationEntry;
import com.snaptube.mixed_list.widget.FixedAspectRatioFrameLayout;
import com.snaptube.premium.views.viewanimator.DestinationType;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewLifecycleGlide;
import com.trello.rxlifecycle.components.RxFragment;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import o.bw0;
import org.mozilla.javascript.Token;
/* loaded from: classes3.dex */
public class bw0 extends wu4 implements uh3, View.OnClickListener, View.OnLongClickListener, pf3 {
    public static final List w;
    public static long x = SystemClock.elapsedRealtime();
    public List m;
    public List n;

    /* renamed from: o  reason: collision with root package name */
    public final Map f537o;
    public final Map p;
    public final SparseArray q;
    public Card r;
    public int s;
    public long t;
    public boolean u;
    public qr7 v;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Object tag = view.getTag();
            if (tag != null && (tag instanceof h4)) {
                String str = ((h4) tag).a;
                bw0 bw0Var = bw0.this;
                Context context = view.getContext();
                bw0 bw0Var2 = bw0.this;
                bw0Var.S(context, bw0Var2, bw0Var2.r, str);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Object tag = view.getTag();
            if (tag != null && (tag instanceof AnnotationEntry)) {
                String str = ((AnnotationEntry) tag).a;
                bw0 bw0Var = bw0.this;
                Context context = view.getContext();
                bw0 bw0Var2 = bw0.this;
                bw0Var.S(context, bw0Var2, bw0Var2.r, str);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c extends rb7 {

        /* loaded from: classes3.dex */
        public class a implements tu2 {
            public final /* synthetic */ f70 a;

            public a(f70 f70Var) {
                this.a = f70Var;
            }

            @Override // o.tu2
            /* renamed from: a */
            public dd8 invoke() {
                bw0.this.o0(this.a);
                return null;
            }
        }

        public c() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(RxBus.d dVar) {
            Object obj = dVar.d;
            if (obj instanceof f70) {
                f70 f70Var = (f70) obj;
                if (TextUtils.equals(bw0.this.Z(), f70Var.e())) {
                    FragmentKt.a((Fragment) bw0.this.d.get(), new a(f70Var));
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class d implements si6 {
        public final WeakReference a;
        public final AnnotationEntry b;
        public final String c;
        public final WeakReference d;
        public final int e;

        public d(bw0 bw0Var, AnnotationEntry annotationEntry, String str, ImageView imageView, int i) {
            this.a = new WeakReference(bw0Var);
            this.b = annotationEntry;
            this.c = str;
            this.d = new WeakReference(imageView);
            this.e = i;
        }

        public final /* synthetic */ void b() {
            if (this.a.get() != null && this.d.get() != null) {
                ((bw0) this.a.get()).n0(this.b, this.c, (ImageView) this.d.get(), this.e);
            }
        }

        @Override // o.si6
        public boolean c(GlideException glideException, Object obj, ax7 ax7Var, boolean z) {
            new Handler().post(new Runnable() { // from class: o.cw0
                @Override // java.lang.Runnable
                public final void run() {
                    bw0.d.this.b();
                }
            });
            return false;
        }

        @Override // o.si6
        /* renamed from: e */
        public boolean d(Drawable drawable, Object obj, ax7 ax7Var, DataSource dataSource, boolean z) {
            return false;
        }
    }

    static {
        LinkedList linkedList = new LinkedList();
        w = linkedList;
        int i = R$id.hot_tag;
        AnnotationEntry.AnnotationValueType annotationValueType = AnnotationEntry.AnnotationValueType.STRING;
        linkedList.add(new AnnotationEntry(i, 20084, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.title, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.cover, 20002, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.iv_banner, 20116, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.author_banner, 20060, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.name, 20005, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.icon, 20006, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.iv_avatar, 20117, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.iv_avatar1, 20119, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.round_icon, 20026, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.duration, 20004, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.description, 20003, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.sub_title, 20008, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.head_portrait, 20007, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.text, 20016, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.plaintext1, 20037, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.plaintext2, 20038, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.plaintext3, 20039, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.source_icon, 20023, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.source_name, 20024, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.count_string, 20036, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.tv_hypertext, 20106, AnnotationEntry.AnnotationValueType.HYPERTEXT));
        linkedList.add(new AnnotationEntry(R$id.tv_timescale, 20107, annotationValueType));
        linkedList.add(new AnnotationEntry(R$id.translation, 20129, annotationValueType));
        int i2 = R$id.count;
        AnnotationEntry.AnnotationValueType annotationValueType2 = AnnotationEntry.AnnotationValueType.LONG;
        linkedList.add(new AnnotationEntry(i2, Sdk.SDKError.Reason.AD_NO_FILL_VALUE, annotationValueType2));
        linkedList.add(new AnnotationEntry(R$id.time, 11, annotationValueType2));
        linkedList.add(new AnnotationEntry(R$id.favorite_count, 10008, annotationValueType2));
        linkedList.add(new AnnotationEntry(R$id.comment_count, 20092, annotationValueType2));
        linkedList.add(new AnnotationEntry(R$id.share_count, 20093, annotationValueType2));
        linkedList.add(new AnnotationEntry(R$id.download_count, 20094, annotationValueType2));
        int i3 = R$id.indicator;
        AnnotationEntry.AnnotationValueType annotationValueType3 = AnnotationEntry.AnnotationValueType.INT;
        linkedList.add(new AnnotationEntry(i3, 2, annotationValueType3));
        linkedList.add(new AnnotationEntry(R$id.local_icon, 10, annotationValueType3));
    }

    public bw0(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.f537o = new HashMap();
        this.p = new HashMap();
        this.q = new SparseArray();
        this.u = false;
        LinkedList linkedList = new LinkedList();
        this.n = linkedList;
        linkedList.add(new h4(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE, R$id.download_image, null));
        this.n.add(new h4(30006, R$id.download_all_button, null, 8));
        this.n.add(new h4(30008, R$id.share_button, null, 8));
        LinkedList linkedList2 = new LinkedList();
        this.m = linkedList2;
        int i = R$id.hyperlink;
        AnnotationEntry.AnnotationValueType annotationValueType = AnnotationEntry.AnnotationValueType.STRING;
        linkedList2.add(new AnnotationEntry(i, 20030, annotationValueType));
        this.m.add(new AnnotationEntry(R$id.action_text1, 20009, annotationValueType));
        w.add(new AnnotationEntry(R$id.action_text2, 20010, annotationValueType));
        this.m.add(new AnnotationEntry(R$id.local_action_text1, 20012, AnnotationEntry.AnnotationValueType.INT));
        this.m.add(new AnnotationEntry(R$id.img_arrow_end, 20012, AnnotationEntry.AnnotationValueType.DOUBLE));
    }

    public final boolean A0(AnnotationEntry annotationEntry) {
        int i = annotationEntry.c;
        if (i != 2 && i != 20025) {
            return false;
        }
        return true;
    }

    public boolean B0() {
        Card card = this.r;
        if (card == null) {
            return false;
        }
        return card.isExposed;
    }

    @Override // o.pf3
    public String C() {
        if (this.d.get() instanceof pf3) {
            return ((pf3) this.d.get()).C();
        }
        return null;
    }

    public boolean C0(ImageView imageView, AnnotationEntry annotationEntry, String str) {
        return true;
    }

    public boolean D() {
        if (B0()) {
            return false;
        }
        L0(true);
        int x0 = x0();
        Card card = this.r;
        mi0.k(card, this.h, x0, Y(card), C());
        Card card2 = this.r;
        if (card2 != null && !mi0.e(card2.cardId.intValue())) {
            this.i.a((Fragment) this.d.get(), this.r);
        }
        I0();
        return true;
    }

    public boolean D0(int i) {
        if (i != 20026 && i != 20023 && i != 20117 && i != 20119) {
            return false;
        }
        return true;
    }

    public boolean E0() {
        return false;
    }

    public final boolean F0(AnnotationEntry annotationEntry, Object obj) {
        if (obj == null) {
            return false;
        }
        int i = annotationEntry.c;
        if ((i == 20092 || i == 20093) && ((Long) obj).longValue() <= 0) {
            return false;
        }
        return true;
    }

    public final /* synthetic */ void G0(Activity activity, View view, f70 f70Var) {
        Bitmap bitmap;
        String n = ri0.n(this.r);
        ca3 ca3Var = (ca3) this;
        ImageView v = ca3Var.v();
        if (v != null && n != null) {
            if (v.getDrawable() instanceof BitmapDrawable) {
                bitmap = ta0.a(((BitmapDrawable) v.getDrawable()).getBitmap());
            } else {
                bitmap = null;
            }
            ca3Var.o(activity, v, view, n, bitmap, f70Var);
        }
    }

    @Override // o.wu4, o.xc3
    public void H(Card card, List list) {
        super.H(card, list);
        this.r = card;
        M0();
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            return;
        }
        j58.a(it2.next());
        throw null;
    }

    public final void H0(ImageView imageView, AnnotationEntry annotationEntry, String str, int i, si6 si6Var) {
        RxFragment W = W();
        if (W != null && FragmentKt.d(W)) {
            hi6 v0 = ViewLifecycleGlide.b(W).y(str).v0(si6Var);
            if (D0(annotationEntry.c)) {
                v0.a(((xi6) new xi6().f0(ContextCompat.getDrawable(V(), i))).f());
            } else if (annotationEntry.c != 20120) {
                v0.a(new xi6().e0(i));
            }
            if (z0() && !D0(annotationEntry.c)) {
                v0.e();
            }
            if (C0(imageView, annotationEntry, str)) {
                v0.Y0(yw1.j());
            }
            if (E0()) {
                v0.o0(true);
            }
            if (imageView.getParent() instanceof FixedAspectRatioFrameLayout) {
                v0.E0(new qw1(imageView));
            } else {
                v0.H0(imageView);
            }
        }
    }

    public void J0(int i) {
        mi0.i(this.r, this.h, u0(), i, false, Y(this.r), C());
    }

    public final void K0() {
        qr7 qr7Var = this.v;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.v.unsubscribe();
        }
    }

    public void L0(boolean z) {
        Card card = this.r;
        if (card != null) {
            card.isExposed = z;
        }
    }

    public final void M0() {
        List<CardAnnotation> list;
        this.q.clear();
        Card card = this.r;
        if (card != null && (list = card.annotation) != null && !list.isEmpty()) {
            for (CardAnnotation cardAnnotation : list) {
                this.q.append(cardAnnotation.annotationId.intValue(), cardAnnotation);
            }
        }
    }

    public void O0(int i, View view) {
        FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout = (FixedAspectRatioFrameLayout) view.findViewById(R$id.cover_layout);
        if (fixedAspectRatioFrameLayout != null) {
            int i2 = 80;
            int i3 = Token.ARROW;
            if (i != 1005) {
                if (i != 1021) {
                    if (i != 1101) {
                        if (i != 1159 && i != 1174 && i != 1202) {
                            if (i != 1503) {
                                if (i != 10000 && i != 10002) {
                                    switch (i) {
                                        case 1001:
                                        case 1003:
                                            break;
                                        case 1002:
                                            break;
                                        default:
                                            i2 = 1;
                                            i3 = 1;
                                            break;
                                    }
                                }
                            } else {
                                i2 = 1920;
                                i3 = 1080;
                            }
                        }
                        i2 = 1080;
                        i3 = 1920;
                    } else {
                        i2 = 200;
                    }
                } else {
                    i2 = 150;
                }
                i3 = 360;
            }
            fixedAspectRatioFrameLayout.c(i3, i2);
        }
    }

    @Override // o.wu4, o.ln6
    public void P() {
        super.P();
        q0();
    }

    @Override // o.wu4, o.ln6
    public void Q() {
        p0();
        super.Q();
        w();
        e();
    }

    public void Q0(ImageView imageView, AnnotationEntry annotationEntry, Integer num) {
        imageView.setImageResource(num.intValue());
    }

    public void R0(ImageView imageView, AnnotationEntry annotationEntry, Object obj, boolean z) {
        if (!F0(annotationEntry, obj)) {
            imageView.setVisibility(annotationEntry.e);
        } else if (obj instanceof String) {
            T0(imageView, annotationEntry, (String) obj, z);
        } else if (obj instanceof Integer) {
            Q0(imageView, annotationEntry, (Integer) obj);
        }
    }

    public void T0(ImageView imageView, AnnotationEntry annotationEntry, String str, boolean z) {
        int k;
        if (D0(annotationEntry.c)) {
            k = ri0.w(getLayoutPosition());
        } else {
            k = ri0.k(getLayoutPosition());
        }
        if (TextUtils.isEmpty(str)) {
            if (imageView.getId() == R$id.round_icon) {
                imageView.setVisibility(8);
            }
            imageView.setImageResource(k);
            return;
        }
        imageView.setVisibility(0);
        H0(imageView, annotationEntry, str, k, new d(this, annotationEntry, str, imageView, k));
    }

    public final void W0() {
        Integer num;
        CardAnnotation s0 = s0(40001);
        if (s0 != null && (num = s0.intValue) != null && num.intValue() != 0) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (!ViewGroup.MarginLayoutParams.class.isInstance(layoutParams)) {
                return;
            }
            int[] b2 = hi4.b(V(), s0.intValue.intValue());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(b2[0], b2[1], b2[2], b2[3]);
            marginLayoutParams.setMarginStart(b2[0]);
            marginLayoutParams.setMarginEnd(b2[2]);
        }
    }

    public void X0(TextView textView, AnnotationEntry annotationEntry, Object obj, boolean z) {
        CharSequence b2;
        if (obj == null) {
            textView.setText((CharSequence) null);
            textView.setVisibility(annotationEntry.e);
            return;
        }
        if (!(obj instanceof Long) && !(obj instanceof Integer)) {
            if (obj instanceof Spannable) {
                b2 = (CharSequence) obj;
            } else {
                b2 = z73.a.b((String) obj);
            }
        } else {
            int i = annotationEntry.c;
            if (i != 11) {
                if (i != 20016) {
                    if (i != 20012 && i != 20013) {
                        b2 = e08.k(((Long) obj).longValue());
                    } else {
                        b2 = textView.getContext().getString(((Integer) obj).intValue());
                    }
                } else {
                    b2 = e08.j(((Long) obj).longValue());
                }
            } else {
                b2 = rd1.b(W().getContext(), ((Long) obj).longValue());
            }
        }
        textView.setVisibility(0);
        textView.setText(b2);
    }

    public final void Y0(View view, AnnotationEntry annotationEntry, Object obj, boolean z) {
        int i;
        if (A0(annotationEntry) && obj != null) {
            if (((Integer) obj).intValue() > 0) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        } else if (view instanceof TextView) {
            X0((TextView) view, annotationEntry, obj, z);
        } else if (view instanceof ImageView) {
            R0((ImageView) view, annotationEntry, obj, z);
        }
    }

    @Override // o.wu4
    public void b0() {
        super.b0();
        Card card = this.r;
        if (card != null) {
            card.isExposed = false;
        }
    }

    @Override // o.wu4
    public void c0(Intent intent) {
        if ((this instanceof ca3) && "snaptube.intent.action.DOWNLOAD_ALL".equals(intent.getAction())) {
            intent.putExtra("from", Z());
        }
    }

    @Override // o.la3
    public void k() {
        if (v0() != -1 && this.t == 0) {
            this.t = System.currentTimeMillis();
        }
    }

    public final qr7 l0() {
        return RxBus.d().c(1134).W(yh.c()).v0(new c());
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        int i;
        int i2;
        super.m(card);
        if (card != null && this.r != card) {
            this.u = false;
            this.s = 0;
            w();
            this.r = card;
            M0();
            O0(card.cardId.intValue(), this.itemView);
            W0();
            for (View view : this.f537o.keySet()) {
                AnnotationEntry annotationEntry = (AnnotationEntry) this.f537o.get(view);
                CardAnnotation s0 = s0(annotationEntry.c);
                if (s0 == null) {
                    view.setVisibility(annotationEntry.e);
                } else {
                    try {
                        Y0(view, annotationEntry, annotationEntry.d.getAnnotationValue(s0), false);
                    } catch (Throwable th) {
                        ProductionEnv.throwExceptForDebugging(new RuntimeException("Error occurs when update fields, entry = " + annotationEntry.toString() + ", throwable = " + th.getMessage()));
                    }
                }
            }
            for (h4 h4Var : this.n) {
                CardAnnotation s02 = s0(h4Var.c);
                if (s02 != null) {
                    h4Var.a = s02.action;
                    View findViewById = this.itemView.findViewById(h4Var.b);
                    if (findViewById != null && !this.f537o.containsKey(findViewById)) {
                        if (TextUtils.isEmpty(h4Var.a)) {
                            i2 = h4Var.d;
                        } else {
                            i2 = 0;
                        }
                        findViewById.setVisibility(i2);
                    }
                }
            }
            for (View view2 : this.p.keySet()) {
                AnnotationEntry annotationEntry2 = (AnnotationEntry) this.p.get(view2);
                CardAnnotation s03 = s0(annotationEntry2.c);
                if (s03 == null) {
                    view2.setVisibility(annotationEntry2.e);
                } else {
                    try {
                        Y0(view2, annotationEntry2, annotationEntry2.d.getAnnotationValue(s03), false);
                    } catch (Throwable th2) {
                        ProductionEnv.throwExceptForDebugging(new RuntimeException("Error occurs when update fields, entry = " + annotationEntry2.toString() + ", throwable = " + th2.getMessage()));
                    }
                    String str = s03.action;
                    annotationEntry2.a = str;
                    if (TextUtils.isEmpty(str)) {
                        i = annotationEntry2.e;
                    } else {
                        i = 0;
                    }
                    view2.setVisibility(i);
                }
            }
        }
    }

    public final void m0() {
        if (v0() == -1) {
            return;
        }
        this.t = 0L;
        mi0.f(v0());
    }

    public final void n0(AnnotationEntry annotationEntry, String str, ImageView imageView, int i) {
        String str2;
        CardAnnotation s0 = s0(20135);
        if (s0 != null && (str2 = (String) annotationEntry.d.getAnnotationValue(s0)) != null && str2.startsWith(str)) {
            H0(imageView, annotationEntry, str2, i, null);
        }
    }

    public final void o0(final f70 f70Var) {
        final View e1;
        final Activity i = vv7.i(V());
        if ((i instanceof uo2) && (e1 = ((uo2) i).e1(DestinationType.DOWNLOAD)) != null) {
            e1.post(new Runnable() { // from class: o.aw0
                @Override // java.lang.Runnable
                public final void run() {
                    bw0.this.G0(i, e1, f70Var);
                }
            });
        }
    }

    public void onClick(View view) {
        Intent intent;
        Card card = this.r;
        if (card != null && !TextUtils.isEmpty(card.action)) {
            if (r0()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - x <= 1000) {
                    x = elapsedRealtime;
                    return;
                }
                x = elapsedRealtime;
            }
            int x0 = x0();
            try {
                intent = ri0.K(this.r);
            } catch (URISyntaxException e) {
                ProductionEnv.throwExceptForDebugging(new RuntimeException("Convert intent failed, card : " + this.r.toString(), e));
                intent = null;
            }
            if (intent == null) {
                return;
            }
            Intent y0 = y0(intent);
            if (x0 != -1) {
                ri0.a(y0, x0);
            }
            R(view.getContext(), this, this.r, y0);
            J0(x0);
            m0();
        }
    }

    public boolean onLongClick(View view) {
        return false;
    }

    public final void p0() {
        if (this instanceof ca3) {
            K0();
            f70.i(Z());
        }
    }

    public final void q0() {
        if (this instanceof ca3) {
            f70.b(Z());
            this.v = l0();
        }
    }

    public boolean r0() {
        return true;
    }

    public void s(int i, View view) {
        for (AnnotationEntry annotationEntry : w) {
            View findViewById = view.findViewById(annotationEntry.b);
            if (findViewById != null) {
                this.f537o.put(findViewById, annotationEntry);
            }
        }
        for (h4 h4Var : this.n) {
            View findViewById2 = view.findViewById(h4Var.b);
            if (findViewById2 != null) {
                findViewById2.setTag(h4Var);
                findViewById2.setOnClickListener(new a());
            }
        }
        for (AnnotationEntry annotationEntry2 : this.m) {
            View findViewById3 = view.findViewById(annotationEntry2.b);
            if (findViewById3 != null) {
                this.p.put(findViewById3, annotationEntry2);
                findViewById3.setTag(annotationEntry2);
                findViewById3.setOnClickListener(new b());
            }
        }
        view.setOnClickListener(this);
        view.setOnLongClickListener(this);
    }

    public CardAnnotation s0(int i) {
        return (CardAnnotation) this.q.get(i);
    }

    public Card t0() {
        return this.r;
    }

    public long u0() {
        long j = 0;
        if (v0() == -1) {
            return 0L;
        }
        if (this.t != 0) {
            j = System.currentTimeMillis() - this.t;
        }
        return j + mi0.r(v0());
    }

    public final int v0() {
        int i = this.s;
        if (i != 0) {
            return i;
        }
        String E = ri0.E(this.r);
        if (TextUtils.isEmpty(E)) {
            this.s = -1;
            return -1;
        }
        int hashCode = E.hashCode();
        this.s = hashCode;
        return hashCode;
    }

    @Override // o.la3
    public void w() {
        int v0;
        if (this.r == null || this.t == 0 || (v0 = v0()) == -1) {
            return;
        }
        mi0.o(v0, System.currentTimeMillis() - this.t);
        this.t = 0L;
    }

    public int x0() {
        return mi0.s(W(), t0(), getAdapterPosition());
    }

    public Intent y0(Intent intent) {
        intent.putExtra("", x0());
        return intent;
    }

    public boolean z0() {
        return false;
    }

    public void B() {
    }

    public void I() {
    }

    public void I0() {
    }

    public void K() {
    }

    @Override // o.uh3
    public void e() {
    }

    public void i() {
    }
}
