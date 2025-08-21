package o;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.BaseViewHolder;
import com.chad.library.adapter.base.entity.node.BaseNode;
import com.chad.library.adapter.base.provider.BaseNodeProvider;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.util.AppUtil;
import com.dywx.design.R$attr;
import com.snaptube.ui.library.R$color;
import com.snaptube.ui.library.R$drawable;
import com.snaptube.util.ProductionEnv;
import java.util.HashMap;
import java.util.Map;
import o.j55;
import snap.clean.boost.fast.security.master.data.GarbageType;
import snap.clean.boost.fast.security.master.work.AppCacheScanWorker;
import snap.clean.boost.fast.security.master.work.OverallScanWorker;
/* loaded from: classes2.dex */
public class km2 extends BaseNodeProvider {
    public final j55.b c;
    public Map a = new HashMap();
    public Map b = new HashMap();
    public boolean d = false;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ BaseViewHolder a;

        public a(BaseViewHolder baseViewHolder) {
            this.a = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            jm2 jm2Var;
            if (km2.this.c()) {
                return;
            }
            int adapterPosition = this.a.getAdapterPosition();
            if (adapterPosition == -1 && (this.a.getBindNode() instanceof jm2)) {
                jm2Var = (jm2) this.a.getBindNode();
            } else {
                try {
                    jm2Var = (jm2) km2.this.getAdapter2().getData().get(this.a.getAdapterPosition());
                } catch (Exception e) {
                    ProductionEnv.errorLog("FirstProvider", e.toString());
                    jm2Var = null;
                }
            }
            if (jm2Var == null) {
                return;
            }
            if (km2.this.a.remove(jm2Var.e()) == null) {
                km2.this.a.put(jm2Var.e(), String.valueOf(jm2Var.isCheck()));
            }
            jm2Var.setCheck(!jm2Var.isCheck());
            int indexOf = km2.this.getAdapter2().getData().indexOf(jm2Var);
            if (adapterPosition == -1 && (this.a.getBindNode() instanceof jm2)) {
                km2.this.getAdapter2().bindViewHolder(this.a, indexOf);
            }
            int i = indexOf + 1;
            if (km2.this.getAdapter2().getData().size() > i && (km2.this.getAdapter2().getData().get(i) instanceof w07)) {
                int i2 = indexOf + 2;
                while (km2.this.getAdapter2().getData().size() > i2 && !(km2.this.getAdapter2().getData().get(i2) instanceof jm2)) {
                    i2++;
                }
                km2.this.getAdapter2().notifyItemRangeChanged(this.a.getAdapterPosition(), ((i2 - 1) - this.a.getAdapterPosition()) + 1);
            } else {
                km2.this.getAdapter2().notifyItemChanged(this.a.getAdapterPosition());
            }
            ((j55) km2.this.getAdapter2()).J(jm2Var);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends wa7 {
        public final /* synthetic */ BaseViewHolder a;

        public b(BaseViewHolder baseViewHolder) {
            this.a = baseViewHolder;
        }

        @Override // o.wa7, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            BaseViewHolder baseViewHolder = this.a;
            int i = R$id.iv_item_node_check;
            baseViewHolder.getView(i).setScaleX(1.0f);
            this.a.getView(i).setScaleY(1.0f);
        }
    }

    public km2(j55.b bVar) {
        this.c = bVar;
    }

    public final boolean c() {
        if (g() && !vj1.h().k() && !this.d && !vj1.h().i()) {
            return false;
        }
        return true;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    /* renamed from: d */
    public void convert(BaseViewHolder baseViewHolder, BaseNode baseNode) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        jm2 jm2Var = (jm2) baseNode;
        baseViewHolder.setBindNode(baseNode);
        int i3 = R$drawable.ic_junk_filled;
        Context context = baseViewHolder.itemView.getContext();
        int i4 = R$attr.warningMainColor;
        int i5 = R$color.warning_main;
        int b2 = ry1.b(context, i4, i5);
        if (jm2Var.getType() == GarbageType.TYPE_APP_CACHE) {
            b2 = ry1.b(baseViewHolder.itemView.getContext(), i4, i5);
        } else if (jm2Var.getType() == GarbageType.TYPE_AD) {
            i3 = R$drawable.ic_ads_filled;
            b2 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.attentionMainColor, R$color.attention_main);
        } else if (jm2Var.getType() == GarbageType.TYPE_TEMP) {
            i3 = R$drawable.ic_temporary_files_filled;
            b2 = baseViewHolder.itemView.getContext().getResources().getColor(R$color.lib_blue60);
        } else if (jm2Var.getType() != GarbageType.TYPE_APK && jm2Var.getType() != GarbageType.TYPE_LARGE_FILE_APK) {
            if (jm2Var.getType() == GarbageType.TYPE_UNINSTALL) {
                i3 = R$drawable.ic_residual_files_filled;
                b2 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.attentionMainColor, R$color.attention_main);
            } else if (jm2Var.getType() == GarbageType.TYPE_APP_FILE) {
                i3 = R$drawable.ic_filejunk_filled;
                b2 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.attentionMainColor, R$color.attention_main);
            } else if (jm2Var.getType() == GarbageType.TYPE_LARGE_FILE_AUDIO) {
                i3 = R$drawable.ic_audio_filled;
                b2 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.attentionMainColor, R$color.attention_main);
            } else if (jm2Var.getType() == GarbageType.TYPE_LARGE_FILE_VIDEO) {
                i3 = R$drawable.ic_video_filled;
                b2 = baseViewHolder.itemView.getContext().getResources().getColor(R$color.lib_blue60);
            } else if (jm2Var.getType() == GarbageType.TYPE_LARGE_FILE_IMAGE) {
                i3 = R$drawable.ic_image_filled;
                b2 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.positiveMainColor, R$color.positive_main);
            } else if (jm2Var.getType() == GarbageType.TYPE_LARGE_FILE_DOCUMENT) {
                i3 = R$drawable.ic_document_filled;
                b2 = baseViewHolder.itemView.getContext().getResources().getColor(R$color.lib_blue60);
            } else if (jm2Var.getType() == GarbageType.TYPE_LARGE_FILE_UNKNOWN) {
                i3 = R$drawable.ic_filejunk_filled;
                b2 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.attentionMainColor, R$color.attention_main);
            } else if (jm2Var.getType() == GarbageType.TYPE_COMPRESSED_FILE) {
                i3 = R$drawable.ic_zip_filled;
                b2 = baseViewHolder.itemView.getContext().getResources().getColor(R$color.lib_blue60);
            } else if (jm2Var.getType() == GarbageType.TYPE_EMPTY_DIR) {
                i3 = R$drawable.ic_files_filled;
                b2 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.attentionMainColor, R$color.attention_main);
            } else if (jm2Var.getType() == GarbageType.TYPE_THUMB) {
                i3 = R$drawable.ic_thumbnail_filled;
                b2 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.positiveMainColor, R$color.positive_main);
            } else if (jm2Var.getType() == GarbageType.TYPE_TRASH) {
                i3 = R$drawable.ic_trash_filled;
                b2 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.positiveMainColor, R$color.positive_main);
            }
        } else {
            i3 = R$drawable.ic_apk_filled;
            b2 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.positiveMainColor, R$color.positive_main);
        }
        hi6 w = com.bumptech.glide.a.v(baseViewHolder.itemView.getContext()).w(Integer.valueOf(i3));
        int i6 = R$id.iv_item_node_first_icon;
        w.H0((ImageView) baseViewHolder.getView(i6));
        ((ImageView) baseViewHolder.getView(i6)).setColorFilter(b2);
        if (jm2Var.d() == 0) {
            baseViewHolder.setGone(R$id.pb_item_node_first_loading, false).setGone(R$id.iv_item_node_check, true).setGone(R$id.size, true).setGone(R$id.iv, true);
        } else {
            BaseViewHolder gone = baseViewHolder.setGone(R$id.pb_item_node_first_loading, true);
            int i7 = R$id.iv_item_node_check;
            gone.setGone(i7, false).setGone(R$id.iv, false).setGone(R$id.size, false);
            if (baseViewHolder.getAdapterPosition() != -1) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(300L);
                animatorSet.playTogether(ObjectAnimator.ofFloat(baseViewHolder.getView(i7), "scaleX", 0.5f, 1.0f), ObjectAnimator.ofFloat(baseViewHolder.getView(i7), "scaleY", 0.5f, 1.0f));
                animatorSet.addListener(new b(baseViewHolder));
                animatorSet.start();
                baseViewHolder.getView(i7).addOnAttachStateChangeListener(new c(animatorSet, baseViewHolder));
            }
        }
        if (jm2Var.d() == 1) {
            if (jm2Var.b() != null) {
                z = true;
                z2 = true;
                for (BaseNode baseNode2 : jm2Var.b()) {
                    w07 w07Var = (w07) baseNode2;
                    if (!w07Var.e()) {
                        if (!w07Var.isCheck()) {
                            z = false;
                        } else {
                            z2 = false;
                        }
                    }
                }
            } else {
                z = true;
                z2 = true;
            }
            if (z2) {
                jm2Var.setCheck(false);
            }
            if (z) {
                jm2Var.setCheck(true);
            }
            int i8 = R$id.iv;
            if (jm2Var.isExpanded()) {
                i = com.dayuwuxian.clean.R$drawable.ic_arrow_up_old;
            } else {
                i = com.dayuwuxian.clean.R$drawable.ic_arrow_d;
            }
            baseViewHolder.setImageResource(i8, i);
            int i9 = R$id.iv_item_node_check;
            if (z) {
                i2 = com.snaptube.premium.base.ui.R$drawable.ic_check;
            } else if (z2) {
                i2 = com.dayuwuxian.clean.R$drawable.ic_clean_uncheck;
            } else {
                i2 = com.dayuwuxian.clean.R$drawable.ic_part_selected;
            }
            baseViewHolder.setImageResource(i9, i2);
        }
        baseViewHolder.setText(R$id.title, jm2Var.e()).setText(R$id.size, AppUtil.m(jm2Var.a()));
    }

    public Map e() {
        return this.b;
    }

    public Map f() {
        return this.a;
    }

    public final boolean g() {
        if (AppCacheScanWorker.Companion.c() && OverallScanWorker.Companion.c() && !vt6.r().t()) {
            return false;
        }
        return true;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int getItemViewType() {
        return 1;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int getLayoutId() {
        return R$layout.item_node_first;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.chad.library.adapter.base.BaseNodeAdapter] */
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    /* renamed from: h */
    public void onClick(BaseViewHolder baseViewHolder, View view, BaseNode baseNode, int i) {
        int i2;
        boolean z;
        if (c()) {
            return;
        }
        jm2 jm2Var = (jm2) baseNode;
        if (jm2Var.d() == 1) {
            int i3 = R$id.iv;
            if (jm2Var.isExpanded()) {
                i2 = com.dayuwuxian.clean.R$drawable.ic_arrow_d;
            } else {
                i2 = com.dayuwuxian.clean.R$drawable.ic_arrow_up_old;
            }
            baseViewHolder.setImageResource(i3, i2);
            if (i == getAdapter2().getData().size() - 1 && !jm2Var.isExpanded()) {
                z = true;
            } else {
                z = false;
            }
            if (!jm2Var.isExpanded()) {
                jm2Var.h(true);
            }
            getAdapter2().expandOrCollapse(i, true, true, 110);
            j55.b bVar = this.c;
            if (bVar != null) {
                bVar.b(baseViewHolder, view, baseNode, i, z);
            }
        }
    }

    public void i(boolean z) {
        this.d = z;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public void onViewHolderCreated(BaseViewHolder baseViewHolder, int i) {
        baseViewHolder.findView(R$id.ll_item_node_first_check_container).setOnClickListener(new a(baseViewHolder));
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.chad.library.adapter.base.BaseNodeAdapter] */
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public void onClick(BaseViewHolder baseViewHolder, View view) {
        if (c()) {
            return;
        }
        BaseNode bindNode = baseViewHolder.getBindNode();
        if (bindNode instanceof jm2) {
            jm2 jm2Var = (jm2) bindNode;
            if (jm2Var.d() == 1) {
                baseViewHolder.setImageResource(R$id.iv, jm2Var.isExpanded() ? com.dayuwuxian.clean.R$drawable.ic_arrow_d : com.dayuwuxian.clean.R$drawable.ic_arrow_up_old);
                int indexOf = getAdapter2().getData().indexOf(bindNode);
                if (indexOf < 0) {
                    return;
                }
                boolean z = indexOf == getAdapter2().getData().size() - 1 && !jm2Var.isExpanded();
                getAdapter2().expandOrCollapse(indexOf, true, true, 110);
                j55.b bVar = this.c;
                if (bVar != null) {
                    bVar.b(baseViewHolder, view, jm2Var, indexOf, z);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements View.OnAttachStateChangeListener {
        public final /* synthetic */ AnimatorSet a;
        public final /* synthetic */ BaseViewHolder b;

        public c(AnimatorSet animatorSet, BaseViewHolder baseViewHolder) {
            this.a = animatorSet;
            this.b = baseViewHolder;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.a.cancel();
            this.b.getView(R$id.iv_item_node_check).removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
