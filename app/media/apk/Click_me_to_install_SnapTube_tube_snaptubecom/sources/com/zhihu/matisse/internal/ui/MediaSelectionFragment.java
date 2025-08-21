package com.zhihu.matisse.internal.ui;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.zhihu.matisse.R$dimen;
import com.zhihu.matisse.R$id;
import com.zhihu.matisse.R$layout;
import com.zhihu.matisse.internal.entity.Album;
import com.zhihu.matisse.internal.entity.Item;
import o.a27;
import o.c27;
import o.jb8;
import o.mm4;
import o.sf;
import o.tf;
/* loaded from: classes5.dex */
public class MediaSelectionFragment extends Fragment implements tf.a, sf.c, sf.e {
    public final tf b = new tf();
    public RecyclerView c;
    public sf d;
    public a e;
    public sf.c f;
    public sf.e g;

    /* loaded from: classes5.dex */
    public interface a {
        a27 j();
    }

    public static MediaSelectionFragment B2(Album album) {
        MediaSelectionFragment mediaSelectionFragment = new MediaSelectionFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("extra_album", album);
        mediaSelectionFragment.setArguments(bundle);
        return mediaSelectionFragment;
    }

    public boolean A2() {
        sf sfVar = this.d;
        if (sfVar != null && sfVar.p()) {
            return true;
        }
        return false;
    }

    public void C2() {
        this.d.notifyDataSetChanged();
    }

    public void D2(boolean z) {
        sf sfVar = this.d;
        if (sfVar != null) {
            sfVar.v(z);
        }
    }

    @Override // o.tf.a
    public void X1() {
        this.d.m(null);
    }

    @Override // o.tf.a
    public void Y0(Cursor cursor) {
        this.d.m(cursor);
    }

    @Override // o.sf.e
    public void h2(Album album, Item item, int i) {
        sf.e eVar = this.g;
        if (eVar != null) {
            eVar.h2((Album) getArguments().getParcelable("extra_album"), item, i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int i;
        super.onActivityCreated(bundle);
        Album album = (Album) getArguments().getParcelable("extra_album");
        sf sfVar = new sf(getContext(), this.e.j(), this.c);
        this.d = sfVar;
        sfVar.r(this);
        this.d.s(this);
        this.d.u(null);
        this.c.setHasFixedSize(true);
        c27 b = c27.b();
        if (b.m > 0) {
            i = jb8.a(getContext(), b.m);
        } else {
            i = b.l;
        }
        this.c.setLayoutManager(new GridLayoutManager(getContext(), i));
        this.c.addItemDecoration(new mm4(i, getResources().getDimensionPixelSize(R$dimen.media_grid_spacing), false));
        this.c.setAdapter(this.d);
        this.b.d(getActivity(), this);
        this.b.a(hashCode(), album, b.k);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof a) {
            this.e = (a) context;
        }
        if (context instanceof sf.c) {
            this.f = (sf.c) context;
        }
        if (context instanceof sf.e) {
            this.g = (sf.e) context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R$layout.fragment_media_selection, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.b.e();
    }

    @Override // o.sf.c
    public void onUpdate() {
        sf.c cVar = this.f;
        if (cVar != null) {
            cVar.onUpdate();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.c = (RecyclerView) view.findViewById(R$id.recyclerview);
    }
}
