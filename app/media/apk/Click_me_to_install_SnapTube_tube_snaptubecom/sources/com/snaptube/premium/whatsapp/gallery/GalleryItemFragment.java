package com.snaptube.premium.whatsapp.gallery;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.wandoujia.em.common.protomodel.Card;
import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 /2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001e\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/snaptube/premium/whatsapp/gallery/GalleryItemFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "onPause", "onDestroyView", "", "b", "I", "getType", "()I", "setType", "(I)V", "type", c.a, "getPosition", "setPosition", "position", "Lcom/wandoujia/em/common/protomodel/Card;", "d", "Lcom/wandoujia/em/common/protomodel/Card;", "getCard", "()Lcom/wandoujia/em/common/protomodel/Card;", "setCard", "(Lcom/wandoujia/em/common/protomodel/Card;)V", "card", "Lcom/snaptube/premium/whatsapp/gallery/BaseGalleryView;", "e", "Lcom/snaptube/premium/whatsapp/gallery/BaseGalleryView;", "A2", "()Lcom/snaptube/premium/whatsapp/gallery/BaseGalleryView;", "B2", "(Lcom/snaptube/premium/whatsapp/gallery/BaseGalleryView;)V", "rootView", f.c, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class GalleryItemFragment extends Fragment {
    public static final a f = new a(null);
    public int b = 1;
    public int c;
    public Card d;
    public BaseGalleryView e;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Fragment a(int i, Card card, int i2) {
            cr3.f(card, "card");
            GalleryItemFragment galleryItemFragment = new GalleryItemFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            bundle.putSerializable("card", card);
            bundle.putInt("position", i2);
            galleryItemFragment.setArguments(bundle);
            return galleryItemFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final BaseGalleryView A2() {
        BaseGalleryView baseGalleryView = this.e;
        if (baseGalleryView != null) {
            return baseGalleryView;
        }
        cr3.w("rootView");
        return null;
    }

    public final void B2(BaseGalleryView baseGalleryView) {
        cr3.f(baseGalleryView, "<set-?>");
        this.e = baseGalleryView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        Serializable serializable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        int i2 = 0;
        if (arguments != null) {
            i = arguments.getInt("type");
        } else {
            i = 0;
        }
        this.b = i;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i2 = arguments2.getInt("position");
        }
        this.c = i2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            arguments3.getInt("position");
        }
        Bundle arguments4 = getArguments();
        Card card = null;
        if (arguments4 != null) {
            serializable = arguments4.getSerializable("card");
        } else {
            serializable = null;
        }
        if (serializable instanceof Card) {
            card = (Card) serializable;
        }
        this.d = card;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        BaseGalleryView imageGalleryView;
        cr3.f(layoutInflater, "inflater");
        if (this.b == 2) {
            Context context = getContext();
            cr3.c(context);
            imageGalleryView = new VideoGalleryView(context);
        } else {
            Context context2 = getContext();
            cr3.c(context2);
            imageGalleryView = new ImageGalleryView(context2);
        }
        B2(imageGalleryView);
        A2().a(this.d, this.c);
        return A2();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.b == 2) {
            BaseGalleryView A2 = A2();
            cr3.d(A2, "null cannot be cast to non-null type com.snaptube.premium.whatsapp.gallery.VideoGalleryView");
            ((VideoGalleryView) A2).q();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        A2().e(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        A2().e(true);
    }
}
