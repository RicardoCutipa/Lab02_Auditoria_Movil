package o;

import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.card.models.CardViewModel;
import com.snaptube.premium.R;
import com.snaptube.premium.files.view.DownloadThumbView;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.List;
import net.pubnative.library.request.PubnativeRequest;
import o.ek8;
import o.sq5;
import o.u3;
/* loaded from: classes4.dex */
public final class ek8 {
    public static final ek8 a = new ek8();

    /* loaded from: classes4.dex */
    public static final class a implements sq5.b {
        public final /* synthetic */ tu2 a;
        public final /* synthetic */ List b;
        public final /* synthetic */ Context c;
        public final /* synthetic */ tu2 d;

        public a(tu2 tu2Var, List list, Context context, tu2 tu2Var2) {
            this.a = tu2Var;
            this.b = list;
            this.c = context;
            this.d = tu2Var2;
        }

        public static final void e(Context context, tu2 tu2Var, Integer num) {
            cr3.f(context, "$context");
            if (num != null && num.intValue() == 0) {
                String string = context.getString(R.string.tip_delete_file_fail);
                cr3.e(string, "context.getString(com.wa…ing.tip_delete_file_fail)");
                q48.m(context, string);
            } else {
                RxBus.d().i(new RxBus.d(1061));
            }
            if (tu2Var != null) {
                tu2Var.invoke();
            }
        }

        @Override // o.sq5.b
        public void a(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            tu2 tu2Var = this.a;
            if (tu2Var != null) {
                tu2Var.invoke();
            }
            List list = this.b;
            final Context context = this.c;
            final tu2 tu2Var2 = this.d;
            pm4.f(list, false, new w3() { // from class: o.dk8
                @Override // o.w3
                public final void call(Object obj) {
                    ek8.a.e(context, tu2Var2, (Integer) obj);
                }
            });
        }

        @Override // o.sq5.b
        public void b(View view, sq5 sq5Var) {
            sq5.b.a.b(this, view, sq5Var);
        }

        @Override // o.sq5.b
        public void c(sq5 sq5Var) {
            sq5.b.a.a(this, sq5Var);
        }
    }

    public static /* synthetic */ void e(ek8 ek8Var, Context context, boolean z, List list, tu2 tu2Var, tu2 tu2Var2, tu2 tu2Var3, tu2 tu2Var4, int i, Object obj) {
        tu2 tu2Var5;
        tu2 tu2Var6;
        tu2 tu2Var7;
        tu2 tu2Var8;
        if ((i & 8) != 0) {
            tu2Var5 = null;
        } else {
            tu2Var5 = tu2Var;
        }
        if ((i & 16) != 0) {
            tu2Var6 = null;
        } else {
            tu2Var6 = tu2Var2;
        }
        if ((i & 32) != 0) {
            tu2Var7 = null;
        } else {
            tu2Var7 = tu2Var3;
        }
        if ((i & 64) != 0) {
            tu2Var8 = null;
        } else {
            tu2Var8 = tu2Var4;
        }
        ek8Var.d(context, z, list, tu2Var5, tu2Var6, tu2Var7, tu2Var8);
    }

    public final u3 a(DownloadThumbView downloadThumbView, MediaFile mediaFile) {
        u3 y74Var;
        cr3.f(downloadThumbView, "target");
        cr3.f(mediaFile, "mediaFile");
        int q = mediaFile.q();
        if (q != 1) {
            if (q != 2) {
                return new u3.a();
            }
            y74Var = new p54(downloadThumbView, mediaFile.a(), mediaFile.n(), mediaFile.h());
        } else {
            y74Var = new y74(downloadThumbView, mediaFile.n(), mediaFile.h());
        }
        return y74Var;
    }

    public final CardViewModel.MediaType b(int i) {
        if (i != 1) {
            if (i != 2) {
                return CardViewModel.MediaType.UNKNOWN;
            }
            return CardViewModel.MediaType.AUDIO;
        }
        return CardViewModel.MediaType.VIDEO;
    }

    public final List c(Context context, MediaFile mediaFile) {
        String str;
        cr3.f(context, "context");
        cr3.f(mediaFile, PubnativeRequest.Parameters.META_FIELDS);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (mediaFile.q() == 1) {
            str = "vault_video";
        } else {
            str = "vault_music";
        }
        String str2 = str;
        dr7.r(context, arrayList2, mediaFile.h());
        dr7.b(context, arrayList2, 0L, mediaFile.h(), str2, 3);
        arrayList.add(arrayList2);
        return arrayList;
    }

    public final void d(Context context, boolean z, List list, tu2 tu2Var, tu2 tu2Var2, tu2 tu2Var3, tu2 tu2Var4) {
        cr3.f(context, "context");
        cr3.f(list, "pathList");
        sq5.a.f654o.a(context).u(ContextCompat.getDrawable(context, R.drawable.pic_failed)).F(context.getString(R.string.delete_dialog_title)).D(context.getString(R.string.delete_dialog_subtitle)).B(context.getString(R.string.delete)).x(context.getString(R.string.cancel)).e(new a(tu2Var4, list, context, tu2Var2)).b().show();
    }
}
