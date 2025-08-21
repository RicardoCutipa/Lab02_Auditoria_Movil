package o;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.BaseViewHolder;
import com.chad.library.adapter.base.entity.node.BaseNode;
import com.chad.library.adapter.base.provider.BaseNodeProvider;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.util.AppUtil;
import com.dywx.design.R$attr;
import com.snaptube.premium.base.ui.R$color;
import com.snaptube.premium.base.ui.R$drawable;
import com.wandoujia.base.R$string;
import java.io.File;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import o.j55;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public class x07 extends BaseNodeProvider {
    public Map a = new HashMap();
    public Map b = new HashMap();
    public HashSet c = new HashSet();
    public final j55.b d;

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GarbageType.values().length];
            a = iArr;
            try {
                iArr[GarbageType.TYPE_APP_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[GarbageType.TYPE_APP_FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[GarbageType.TYPE_APK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[GarbageType.TYPE_LARGE_FILE_APK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[GarbageType.TYPE_TEMP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[GarbageType.TYPE_AD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[GarbageType.TYPE_APP_CACHE_IN_SYSTEM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[GarbageType.TYPE_LARGE_FILE_AUDIO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[GarbageType.TYPE_LARGE_FILE_IMAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[GarbageType.TYPE_LARGE_FILE_VIDEO.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[GarbageType.TYPE_LARGE_FILE_DOCUMENT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[GarbageType.TYPE_COMPRESSED_FILE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[GarbageType.TYPE_EMPTY_DIR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[GarbageType.TYPE_THUMB.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[GarbageType.TYPE_TRASH.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[GarbageType.TYPE_UNINSTALL.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[GarbageType.TYPE_UNKNOWN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public x07(j55.b bVar) {
        this.d = bVar;
    }

    public final void a(BaseViewHolder baseViewHolder, boolean z) {
        baseViewHolder.setGone(R$id.layout_more, !z);
        baseViewHolder.setGone(R$id.layout_content, true);
        baseViewHolder.setGone(R$id.ll_item_node_second_check_container, true);
        baseViewHolder.setGone(R$id.layout_thumb, true);
    }

    public final void b(BaseViewHolder baseViewHolder) {
        baseViewHolder.setGone(R$id.layout_more, true);
        baseViewHolder.setVisible(R$id.layout_content, true);
        baseViewHolder.setVisible(R$id.ll_item_node_second_check_container, true);
        baseViewHolder.setVisible(R$id.layout_thumb, true);
    }

    /* JADX WARN: Type inference failed for: r3v12, types: [com.chad.library.adapter.base.BaseNodeAdapter] */
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    /* renamed from: c */
    public void convert(BaseViewHolder baseViewHolder, BaseNode baseNode) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int findParentNode;
        w07 w07Var;
        int i3 = 0;
        w07 w07Var2 = (w07) baseNode;
        if (baseNode instanceof w07) {
            GarbageType type = ((w07) baseNode).getType();
            String str = w07Var.c() + " " + baseViewHolder.getAdapterPosition();
            if (this.b.containsKey(type)) {
                if (!this.c.contains(str)) {
                    this.b.put(type, ((String) this.b.get(type)) + "\n" + str);
                    this.c.add(str);
                }
            } else {
                this.b.put(type, str);
                this.c.add(str);
            }
        }
        if (w07Var2.e()) {
            if (getAdapter2() != null && (findParentNode = getAdapter2().findParentNode(baseNode)) >= 0 && findParentNode < getAdapter2().getData().size()) {
                BaseNode baseNode2 = getAdapter2().getData().get(findParentNode);
                if ((baseNode2 instanceof jm2) && ((jm2) baseNode2).f()) {
                    a(baseViewHolder, true);
                    return;
                }
            }
            a(baseViewHolder, false);
        } else {
            b(baseViewHolder);
        }
        BaseViewHolder text = baseViewHolder.setText(R$id.title, w07Var2.c());
        int i4 = R$id.size;
        text.setText(i4, AppUtil.m(w07Var2.a()));
        int d = d(w07Var2);
        if (d != -1) {
            int i5 = R$id.desc;
            baseViewHolder.setVisible(i5, true);
            baseViewHolder.setText(i5, d);
        } else {
            baseViewHolder.setGone(R$id.desc, true);
        }
        int i6 = R$id.iv_item_node_second_small_junk;
        if (w07Var2.getType() != GarbageType.TYPE_APP_CACHE) {
            z = true;
        } else {
            z = false;
        }
        BaseViewHolder gone = baseViewHolder.setGone(i6, z);
        int i7 = R$id.iv_item_node_check;
        if (w07Var2.b() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        BaseViewHolder gone2 = gone.setGone(i7, z2);
        int i8 = R$id.pb_loading;
        if (w07Var2.b() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        gone2.setGone(i8, z3);
        if (w07Var2.b() == 1) {
            if (w07Var2.isCheck()) {
                i2 = R$drawable.ic_check;
            } else {
                i2 = com.dayuwuxian.clean.R$drawable.ic_clean_uncheck;
            }
            baseViewHolder.setImageResource(i7, i2);
        }
        if (w07Var2.a().compareTo(BigDecimal.valueOf(536870912L)) > 0) {
            i = R$color.text_accent_red_color;
        } else {
            i = 17170432;
        }
        baseViewHolder.setTextColorRes(i4, i);
        switch (a.a[w07Var2.getType().ordinal()]) {
            case 1:
            case 2:
            case 3:
                if (w07Var2.getAppIconBean() == null && !TextUtils.isEmpty(w07Var2.getPackageName())) {
                    w07Var2.f(new ko(w07Var2.getPackageName(), null));
                }
                if (w07Var2.getAppIconBean() != null) {
                    com.bumptech.glide.a.v(getContext()).x(w07Var2.getAppIconBean()).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                    break;
                }
                break;
            case 4:
                com.bumptech.glide.a.v(getContext()).w(Integer.valueOf(com.snaptube.ui.library.R$drawable.ic_apk_filled)).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                i3 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.positiveMainColor, com.snaptube.ui.library.R$color.positive_main);
                break;
            case 5:
                com.bumptech.glide.a.v(getContext()).w(Integer.valueOf(com.snaptube.ui.library.R$drawable.ic_temporary_files_filled)).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                i3 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.brandMainColor, com.snaptube.ui.library.R$color.brand_main);
                break;
            case 6:
                com.bumptech.glide.a.v(getContext()).w(Integer.valueOf(com.snaptube.ui.library.R$drawable.ic_ads_filled)).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                i3 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.attentionMainColor, com.snaptube.ui.library.R$color.attention_main);
                break;
            case 7:
                break;
            case 8:
                com.bumptech.glide.a.v(getContext()).w(Integer.valueOf(com.snaptube.ui.library.R$drawable.ic_audio_filled)).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                i3 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.attentionMainColor, com.snaptube.ui.library.R$color.attention_main);
                break;
            case 9:
                ((hi6) com.bumptech.glide.a.v(getContext()).y(w07Var2.z()).t0(new rj0(), new xl6(jk1.b(getContext(), 6)))).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                break;
            case 10:
                ((hi6) com.bumptech.glide.a.v(getContext()).y(w07Var2.z()).c()).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                break;
            case 11:
                com.bumptech.glide.a.v(getContext()).w(Integer.valueOf(com.snaptube.ui.library.R$drawable.ic_document_filled)).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                i3 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.brandMainColor, com.snaptube.ui.library.R$color.brand_main);
                break;
            case 12:
                com.bumptech.glide.a.v(getContext()).w(Integer.valueOf(com.snaptube.ui.library.R$drawable.ic_zip_filled)).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                i3 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.brandMainColor, com.snaptube.ui.library.R$color.brand_main);
                break;
            case 13:
            case 14:
                com.bumptech.glide.a.v(getContext()).w(Integer.valueOf(com.snaptube.ui.library.R$drawable.ic_files_filled)).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                i3 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.attentionMainColor, com.snaptube.ui.library.R$color.attention_main);
                break;
            case 15:
                if (w07Var2.z() == null) {
                    com.bumptech.glide.a.v(getContext()).w(Integer.valueOf(com.snaptube.ui.library.R$drawable.ic_files_filled)).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                    i3 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.attentionMainColor, com.snaptube.ui.library.R$color.attention_main);
                    break;
                } else {
                    File file = new File(w07Var2.z());
                    if (file.isDirectory()) {
                        com.bumptech.glide.a.v(getContext()).w(Integer.valueOf(com.snaptube.ui.library.R$drawable.ic_files_filled)).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                        i3 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.attentionMainColor, com.snaptube.ui.library.R$color.attention_main);
                        break;
                    } else {
                        GarbageType e = e(file.getName());
                        if (e != GarbageType.TYPE_LARGE_FILE_VIDEO && e != GarbageType.TYPE_LARGE_FILE_IMAGE) {
                            if (e == GarbageType.TYPE_LARGE_FILE_AUDIO) {
                                com.bumptech.glide.a.v(getContext()).w(Integer.valueOf(com.snaptube.ui.library.R$drawable.ic_audio_filled)).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                                i3 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.attentionMainColor, com.snaptube.ui.library.R$color.attention_main);
                                break;
                            } else {
                                com.bumptech.glide.a.v(getContext()).w(Integer.valueOf(com.snaptube.ui.library.R$drawable.ic_others_filled)).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                                i3 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.attentionMainColor, com.snaptube.ui.library.R$color.attention_main);
                                break;
                            }
                        } else {
                            ((hi6) com.bumptech.glide.a.v(getContext()).y(w07Var2.z()).c()).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                            break;
                        }
                    }
                }
                break;
            default:
                com.bumptech.glide.a.v(getContext()).w(Integer.valueOf(com.snaptube.ui.library.R$drawable.ic_files_filled)).H0((ImageView) baseViewHolder.getView(R$id.iv_head));
                i3 = ry1.b(baseViewHolder.itemView.getContext(), R$attr.attentionMainColor, com.snaptube.ui.library.R$color.attention_main);
                break;
        }
        int i9 = R$id.iv_head;
        ((ImageView) baseViewHolder.getView(i9)).clearColorFilter();
        if (i3 != 0) {
            ((ImageView) baseViewHolder.getView(i9)).setColorFilter(i3);
        }
    }

    public final int d(w07 w07Var) {
        switch (a.a[w07Var.getType().ordinal()]) {
            case 1:
            case 5:
            case 6:
            case 7:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                return R$string.advice_clean;
            case 2:
            case 12:
                return R$string.careful_clean;
            case 3:
                if (w07Var.d()) {
                    return R$string.installed;
                }
                return R$string.not_installed;
            case 4:
                if (!w07Var.d()) {
                    return -1;
                }
                return R$string.advice_clean2;
            case 8:
            case 9:
            case 10:
            case 11:
            default:
                return -1;
        }
    }

    public final GarbageType e(String str) {
        return bi2.a.c(str.replace(".trash", ""));
    }

    public Map f() {
        return this.b;
    }

    public Map g() {
        return this.a;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int getItemViewType() {
        return 2;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int getLayoutId() {
        return R$layout.item_node_second;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    /* renamed from: h */
    public void onClick(BaseViewHolder baseViewHolder, View view, BaseNode baseNode, int i) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        if (adapterPosition >= 0 && getAdapter2() != null && getAdapter2().getData().size() > adapterPosition) {
            w07 w07Var = (w07) getAdapter2().getData().get(adapterPosition);
            if (this.a.remove(w07Var.c()) == null) {
                this.a.put(w07Var.c(), w07Var.isCheck() + "#" + w07Var.getType().getStringValue());
            }
            if (!w07Var.e()) {
                w07Var.setCheck(!w07Var.isCheck());
                int adapterPosition2 = baseViewHolder.getAdapterPosition();
                while (true) {
                    adapterPosition2--;
                    if (adapterPosition2 <= -1 || (getAdapter2().getData().get(adapterPosition2) instanceof jm2)) {
                        break;
                    }
                }
                if (adapterPosition2 > -1) {
                    getAdapter2().notifyItemChanged(adapterPosition2);
                    ((j55) getAdapter2()).J(w07Var);
                }
            }
            getAdapter2().notifyItemChanged(baseViewHolder.getAdapterPosition());
            j55.b bVar = this.d;
            if (bVar != null) {
                bVar.a(baseViewHolder, view, baseNode, i);
            }
        }
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public void onViewHolderCreated(BaseViewHolder baseViewHolder, int i) {
    }
}
