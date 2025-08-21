package com.snaptube.plugin.extension.chooseformat.subtitles;

import android.widget.ImageView;
import androidx.recyclerview.widget.BaseViewHolder;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.extractor.pluginlib.youtube.subtitle.Subtitle;
import com.snaptube.plugin.extension.chooseformat.subtitles.pojo.SubtitleChoiceEntity;
import com.snaptube.premium.R;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.os7;
import o.q48;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/snaptube/plugin/extension/chooseformat/subtitles/a;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/snaptube/plugin/extension/chooseformat/subtitles/pojo/SubtitleChoiceEntity;", "Landroidx/recyclerview/widget/BaseViewHolder;", "<init>", "()V", "holder", "item", "Lo/dd8;", "m", "(Landroidx/recyclerview/widget/BaseViewHolder;Lcom/snaptube/plugin/extension/chooseformat/subtitles/pojo/SubtitleChoiceEntity;)V", "", "position", "q", "(I)V", "", "", "n", "()Ljava/util/Set;", o.a, "()I", "entity", "", TtmlNode.TAG_P, "(Lcom/snaptube/plugin/extension/chooseformat/subtitles/pojo/SubtitleChoiceEntity;)Z", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSubtitleListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubtitleListAdapter.kt\ncom/snaptube/plugin/extension/chooseformat/subtitles/SubtitleListAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n766#2:76\n857#2,2:77\n1855#2,2:79\n*S KotlinDebug\n*F\n+ 1 SubtitleListAdapter.kt\ncom/snaptube/plugin/extension/chooseformat/subtitles/SubtitleListAdapter\n*L\n38#1:76\n38#1:77,2\n67#1:79,2\n*E\n"})
/* loaded from: classes3.dex */
public final class a extends BaseMultiItemQuickAdapter<SubtitleChoiceEntity, BaseViewHolder> {
    public a() {
        super(null, 1, null);
        addItemType(1, R.layout.choose_format_sample_list_title);
        addItemType(2, R.layout.layout_subtitles_choice_item);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: m */
    public void convert(BaseViewHolder baseViewHolder, SubtitleChoiceEntity subtitleChoiceEntity) {
        String str;
        cr3.f(baseViewHolder, "holder");
        cr3.f(subtitleChoiceEntity, "item");
        int itemViewType = baseViewHolder.getItemViewType();
        if (itemViewType != 1) {
            if (itemViewType == 2) {
                Subtitle data = subtitleChoiceEntity.getData();
                if (data != null) {
                    str = data.d();
                } else {
                    str = null;
                }
                baseViewHolder.setText(R.id.tv_content, str);
                ((ImageView) baseViewHolder.getView(R.id.iv_check)).setSelected(subtitleChoiceEntity.getSelected());
                return;
            }
            return;
        }
        baseViewHolder.setText(R.id.type_name, subtitleChoiceEntity.getTitle());
    }

    public final Set n() {
        String str;
        HashSet hashSet = new HashSet();
        for (SubtitleChoiceEntity subtitleChoiceEntity : getData()) {
            if (subtitleChoiceEntity.getSelected()) {
                Subtitle data = subtitleChoiceEntity.getData();
                if (data != null) {
                    str = data.d();
                } else {
                    str = null;
                }
                if (str != null) {
                    hashSet.add(b.a.b(subtitleChoiceEntity.getData()));
                }
            }
        }
        return hashSet;
    }

    public final int o() {
        Collection data = getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            SubtitleChoiceEntity subtitleChoiceEntity = (SubtitleChoiceEntity) obj;
            if (subtitleChoiceEntity.getSelected() && subtitleChoiceEntity.getItemType() == 2) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public final boolean p(SubtitleChoiceEntity subtitleChoiceEntity) {
        if (!subtitleChoiceEntity.getSelected() && o() >= GlobalConfig.getSubtitleSelectLimitCount()) {
            return true;
        }
        return false;
    }

    public final void q(int i) {
        if (i >= 0 && i < getData().size()) {
            SubtitleChoiceEntity subtitleChoiceEntity = (SubtitleChoiceEntity) getData().get(i);
            if (subtitleChoiceEntity.getItemType() == 2) {
                if (p(subtitleChoiceEntity)) {
                    q48.l(getContext(), R.string.reached_the_limit);
                    return;
                }
                subtitleChoiceEntity.setSelected(!subtitleChoiceEntity.getSelected());
                notifyItemChanged(i);
                os7.a.a(subtitleChoiceEntity.getSelected());
            }
        }
    }
}
