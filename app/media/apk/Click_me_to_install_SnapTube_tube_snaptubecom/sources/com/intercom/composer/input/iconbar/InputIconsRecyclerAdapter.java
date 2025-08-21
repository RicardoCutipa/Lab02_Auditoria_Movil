package com.intercom.composer.input.iconbar;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.intercom.composer.R;
import com.intercom.composer.input.Input;
import com.intercom.composer.input.InputFragment;
import com.intercom.composer.input.empty.EmptyInput;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
/* loaded from: classes2.dex */
public class InputIconsRecyclerAdapter extends RecyclerView.Adapter {
    @VisibleForTesting
    static final int VIEW_TYPE_EMPTY_SPACE = 2;
    @VisibleForTesting
    static final int VIEW_TYPE_INPUT = 1;
    private final FragmentManager fragmentManager;
    private final HashSet<String> hiddenInputIdentifiers = new HashSet<>();
    private final InputClickedListener inputClickedListener;
    private List<Input> inputs;
    private final LayoutInflater layoutInflater;
    private final InputSelectedListener onInputIconSelectedListener;
    @Nullable
    private Input selectedInput;

    public InputIconsRecyclerAdapter(LayoutInflater layoutInflater, List<Input> list, InputSelectedListener inputSelectedListener, InputClickedListener inputClickedListener, FragmentManager fragmentManager) {
        this.inputs = new ArrayList();
        this.inputs = list;
        this.onInputIconSelectedListener = inputSelectedListener;
        this.layoutInflater = layoutInflater;
        this.inputClickedListener = inputClickedListener;
        this.fragmentManager = fragmentManager;
    }

    private void fireInputSelectionCallbacks(Input input) {
        InputFragment findFragment;
        Input input2 = this.selectedInput;
        if (input == input2) {
            InputFragment findFragment2 = input.findFragment(this.fragmentManager);
            if (findFragment2 != null) {
                findFragment2.onInputReselected();
                return;
            }
            return;
        }
        if (input2 != null && (findFragment = input2.findFragment(this.fragmentManager)) != null) {
            findFragment.onInputDeselected();
        }
        InputFragment findFragment3 = input.findFragment(this.fragmentManager);
        if (findFragment3 != null) {
            findFragment3.onInputSelected();
        }
    }

    public void deselectAllInputs() {
        this.selectedInput = null;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.inputs.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        Input input = this.inputs.get(i);
        if (!(input instanceof EmptyInput) && !this.hiddenInputIdentifiers.contains(input.getUniqueIdentifier())) {
            return 1;
        }
        return 2;
    }

    @Nullable
    public Input getSelectedInput() {
        return this.selectedInput;
    }

    public void hideAllInputsExcept(List<String> list) {
        this.hiddenInputIdentifiers.clear();
        for (Input input : this.inputs) {
            String uniqueIdentifier = input.getUniqueIdentifier();
            if (!list.contains(uniqueIdentifier)) {
                this.hiddenInputIdentifiers.add(uniqueIdentifier);
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        boolean z;
        Input input = this.inputs.get(i);
        if (a0Var instanceof InputIconViewHolder) {
            InputIconViewHolder inputIconViewHolder = (InputIconViewHolder) a0Var;
            if (this.selectedInput != null && input.getUniqueIdentifier().equals(this.selectedInput.getUniqueIdentifier())) {
                z = true;
            } else {
                z = false;
            }
            inputIconViewHolder.bind(input, z);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 2) {
            return new EmptyIconViewHolder(this.layoutInflater.inflate(R.layout.intercom_composer_empty_view_layout, viewGroup, false));
        }
        return new InputIconViewHolder(this.layoutInflater.inflate(R.layout.intercom_composer_input_icon_view_layout, viewGroup, false), this.inputClickedListener);
    }

    public boolean selectInput(Input input, boolean z, boolean z2) {
        if (this.inputs.indexOf(input) == -1) {
            return false;
        }
        fireInputSelectionCallbacks(input);
        if (input == this.selectedInput) {
            return false;
        }
        this.selectedInput = input;
        notifyDataSetChanged();
        this.onInputIconSelectedListener.onInputSelected(input, this.inputs.indexOf(input), z, z2);
        return true;
    }

    public void showAllInputs() {
        this.hiddenInputIdentifiers.clear();
        notifyDataSetChanged();
    }
}
