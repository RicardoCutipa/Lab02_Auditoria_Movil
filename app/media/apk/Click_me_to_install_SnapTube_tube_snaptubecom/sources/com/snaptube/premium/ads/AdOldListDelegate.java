package com.snaptube.premium.ads;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.BaseViewHolder;
import com.snaptube.ads.AdFlavor;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.nativead.AdView;
import com.snaptube.premium.R;
import com.snaptube.premium.ads.b;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import o.kn3;
import o.ln3;
import o.v7;
/* loaded from: classes3.dex */
public class AdOldListDelegate {
    public ListType a;
    public String b;
    public int c;
    public List e;
    public SparseArray f;
    public SparseArray g;
    public Set h;
    public boolean i;
    public boolean d = true;
    public boolean j = true;

    /* loaded from: classes3.dex */
    public class AdViewHolder extends BaseViewHolder {
        public AdViewHolder(View view) {
            super(view);
        }

        public void O(kn3 kn3Var) {
            int i;
            View view = this.itemView;
            if (!(view instanceof AdView)) {
                return;
            }
            AdView adView = (AdView) view;
            AdFlavor findByFlavor = AdFlavor.findByFlavor(kn3Var.d());
            if (findByFlavor != null) {
                i = findByFlavor.resId;
            } else {
                i = AdFlavor.MEDIUM_SMALL_COVER_OLD.resId;
            }
            adView.setLayoutId(i);
            ProductionEnv.debugLog("AdOldListDelegate", "adFlavor = " + findByFlavor + ", insertAdPosInfo adPos = " + kn3Var.a());
            adView.setAdMargins(16, 8, 16, 8);
            adView.setPlacementAlias(kn3Var.a());
            adView.o0();
        }
    }

    /* loaded from: classes3.dex */
    public enum ListType {
        DOWNLOAD,
        MUSIC,
        VIDEO,
        PLAYLIST
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ListType.values().length];
            a = iArr;
            try {
                iArr[ListType.DOWNLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public AdOldListDelegate(ListType listType, boolean z) {
        this.a = listType;
        g();
        this.i = z;
    }

    public AdViewHolder a(Context context) {
        AdView adView = new AdView(context);
        adView.setBackgroundResource(R.color.background_block_normal_color);
        adView.setShowCtaAction(this.j);
        adView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new AdViewHolder(adView);
    }

    public final AdsPos b(ListType listType) {
        if (a.a[listType.ordinal()] != 1) {
            return null;
        }
        return AdsPos.NATIVE_MYFILE_ALL_PLAY_LIST;
    }

    public List c() {
        return this.e;
    }

    public String d() {
        return this.b;
    }

    public SparseArray e() {
        return this.f;
    }

    public void f(int i) {
        this.c = i;
        g();
    }

    public void g() {
        AdsPos b;
        int indexOf;
        if (this.f == null) {
            this.f = new SparseArray();
        }
        if (this.e == null) {
            this.e = new ArrayList();
        }
        if (this.g == null) {
            this.g = new SparseArray();
        }
        if (this.h == null) {
            this.h = new HashSet();
        }
        ListType listType = this.a;
        String str = null;
        if (listType == null) {
            b = null;
        } else {
            b = b(listType);
        }
        if (b != null) {
            str = b.pos();
        }
        this.b = str;
        if (this.i && this.a != null && !TextUtils.isEmpty(str) && PhoenixApplication.B().m()) {
            b.d Z = PhoenixApplication.B().x().Z(this.b);
            this.j = PhoenixApplication.B().x().s0(this.b);
            ln3 c = v7.c(this.b, this.c, Z);
            this.e = c.a();
            this.f = c.c();
            for (int i = 0; i < this.e.size(); i++) {
                this.g.put(((Integer) this.e.get(i)).intValue(), (Integer) Z.i.get(i));
            }
            if (!this.d && (indexOf = this.e.indexOf(0)) >= 0) {
                this.e.remove(indexOf);
            }
        }
    }
}
