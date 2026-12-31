package com.taobao.idlefish.y.ui.filechooser;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.taobao.idlefish.y.core.ui.widget.JsCheckBox;
import com.taobao.idlefish.y.model.explorer.ExplorerItem;
import com.taobao.idlefish.y.pio.PFile;
import com.taobao.idlefish.y.pio.PFiles;
import com.taobao.idlefish.y.theme.ThemeColorHelper;
import com.taobao.idlefish.y.ui.explorer.ExplorerViewHelper;
import com.taobao.idlefish.y.ui.widget.BindableViewHolder;
import com.taobao.idlefish.y.util.ColorUtils;
import com.taobao.idlefish.y.R;
import com.taobao.idlefish.y.databinding.ExplorerFirstCharIconBinding;
import com.taobao.idlefish.y.databinding.FileChooseListFileBinding;

class ExplorerItemViewHolder extends BindableViewHolder<Object> {

    private final FileChooseListView fileChooseListView;
    @NonNull
    private final ExplorerFirstCharIconBinding firstCharIconBinding;

    @NonNull
    private final FileChooseListFileBinding listFileBinding;

    private ExplorerItem mExplorerItem;

    ExplorerItemViewHolder(FileChooseListView fileChooseListView, View itemView) {
        super(itemView);
        this.fileChooseListView = fileChooseListView;
        firstCharIconBinding = ExplorerFirstCharIconBinding.bind(itemView);
        listFileBinding = FileChooseListFileBinding.bind(itemView);
    }

    @Override
    public void bind(Object item, int position) {
        if (!(item instanceof ExplorerItem explorerItem)) return;
        mExplorerItem = explorerItem;

        Context context = fileChooseListView.getContext();
        JsCheckBox checkbox = listFileBinding.checkbox;

        int itemBackgroundDarkColor = context.getColor(R.color.item_background_dark);
        int itemIconThemeColorForContrast = ColorUtils.adjustThemeColorForContrast(itemBackgroundDarkColor, 1.15);

        ThemeColorHelper.setThemeColorPrimary(checkbox, itemBackgroundDarkColor);

        listFileBinding.name.setText(ExplorerViewHelper.getDisplayName(context, explorerItem));
        listFileBinding.item.setOnClickListener(view -> checkbox.toggle());
        checkbox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (checkbox.isChecked()) {
                fileChooseListView.check(mExplorerItem.toScriptFile(), getAdapterPosition());
            } else {
                fileChooseListView.getSelectedFiles().remove(mExplorerItem.toScriptFile());
            }
        });
        listFileBinding.scriptFileSize.setText(PFiles.formatSizeWithUnit(explorerItem.getSize()));
        listFileBinding.scriptFileDate.setText(PFile.getFullDateString(explorerItem.lastModified()));

        switch (explorerItem.getType()) {
            case JAVASCRIPT, AUTO -> firstCharIconBinding.firstChar
                    .setIconTextColorByThemeColorLuminance()
                    .setStrokeColor(itemIconThemeColorForContrast)
                    .setFillColor(itemIconThemeColorForContrast);
            default -> firstCharIconBinding.firstChar
                    .setIconTextColorDayNight()
                    .setStrokeColorDayNight()
                    .setFillTransparent();
        }

        firstCharIconBinding.firstChar.setIcon(ExplorerViewHelper.getIcon(explorerItem));

        checkbox.setChecked(fileChooseListView.getSelectedFiles().containsKey(mExplorerItem.toScriptFile()), false);
    }

}
