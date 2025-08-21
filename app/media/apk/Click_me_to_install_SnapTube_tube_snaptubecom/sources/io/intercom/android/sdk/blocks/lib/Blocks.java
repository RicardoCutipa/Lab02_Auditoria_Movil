package io.intercom.android.sdk.blocks.lib;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.intercom.twig.Twig;
import io.intercom.android.sdk.blocks.lib.models.Block;
import io.intercom.android.sdk.blocks.lib.models.BlockMetadata;
import java.util.List;
/* loaded from: classes5.dex */
public class Blocks {
    private final LayoutInflater inflater;
    private final Twig twig;

    public Blocks(Context context, Twig twig) {
        this.inflater = LayoutInflater.from(context);
        this.twig = twig;
    }

    public LinearLayout createBlocks(List<Block> list, BlocksViewHolder blocksViewHolder) {
        boolean z;
        boolean z2;
        LinearLayout linearLayout = (LinearLayout) this.inflater.inflate(blocksViewHolder.getLayout(), (ViewGroup) null);
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                Block block = list.get(i);
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i == list.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                try {
                    linearLayout.addView(block.getType().getView(blocksViewHolder, block, linearLayout, new BlockMetadata.Builder().isFirstObject(Boolean.valueOf(z)).isLastObject(Boolean.valueOf(z2)).build()));
                } catch (BlockTypeNotImplementedException e) {
                    this.twig.e(e, "Error creating view for block with type %s ", block.getType());
                }
            }
        }
        return linearLayout;
    }
}
