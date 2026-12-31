package com.taobao.idlefish.y.ui.explorer

import android.content.Context
import android.view.MenuItem
import io.reactivex.android.schedulers.AndroidSchedulers
import com.taobao.idlefish.y.core.debug.ui.DebugRun
import com.taobao.idlefish.y.model.explorer.ExplorerFileItem
import com.taobao.idlefish.y.model.explorer.ExplorerItem
import com.taobao.idlefish.y.model.explorer.ExplorerPage
import com.taobao.idlefish.y.model.explorer.Explorers
import com.taobao.idlefish.y.model.script.ScriptFile
import com.taobao.idlefish.y.model.script.Scripts
import com.taobao.idlefish.y.storage.history.VersionHistoryController
import com.taobao.idlefish.y.ui.common.ScriptLoopDialog
import com.taobao.idlefish.y.ui.common.ScriptOperations
import com.taobao.idlefish.y.ui.floating.controller.FloatingControllerManager
import com.taobao.idlefish.y.ui.project.BuildActivity
import com.taobao.idlefish.y.core.plugin.idlefish4.Idlefish4Comparison
import com.taobao.idlefish.y.ui.idlefish4.Idlefish4RuntimePluginUi
import com.taobao.idlefish.y.util.Observers
import com.taobao.idlefish.y.R
import java.io.File

internal interface ExplorerBuiltInActionHost {
    val context: Context
    val explorerView: ExplorerView
    val currentPage: ExplorerPage
    val selectedItem: ExplorerItem?

    fun showError(error: Throwable, titleRes: Int)
    fun notifyItemOperated()
    fun hideHostDialog()
    fun resetSucceeded()
    fun resetFailed()
}

/** Dispatches the built-in overflow actions for one selected Explorer row. */
internal class ExplorerBuiltInActionHandler(
    private val host: ExplorerBuiltInActionHost,
) {

    fun handle(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.action_favorite -> {
                val selected = host.selectedItem ?: return false
                host.explorerView.toggleFavorite(selected)
            }
            R.id.action_move_to -> {
                ScriptOperations(host.context, host.explorerView, host.currentPage)
                    .move(host.selectedItem!!.toScriptFile())
                    .ignoreElements()
                    .subscribe({}, { host.showError(it, R.string.error_failed_to_move) })
            }
            R.id.action_copy_to -> {
                ScriptOperations(host.context, host.explorerView, host.currentPage)
                    .copy(host.selectedItem!!.toScriptFile())
                    .ignoreElements()
                    .subscribe({}, { host.showError(it, R.string.error_failed_to_copy) })
            }
            R.id.action_copy_to_other_pane, R.id.action_move_to_other_pane -> {
                val selected = host.selectedItem ?: return false
                host.explorerView.crossPaneTransfer.start(listOf(selected), move = item.itemId == R.id.action_move_to_other_pane, single = true)
            }
            R.id.action_copy_path -> {
                val selected = host.selectedItem ?: return false
                ExplorerViewHelper.copyPaths(host.context, listOf(selected))
            }
            R.id.action_rename -> {
                val renamed = host.selectedItem as ExplorerFileItem?
                ScriptOperations(host.context, host.explorerView, host.currentPage)
                    .rename(renamed, host.explorerView.renameDialogOptions(renamed))
                    .ignoreElements()
                    .subscribe({}, { host.showError(it, R.string.error_failed_to_rename) })
            }
            R.id.action_delete -> {
                ScriptOperations(host.context, host.explorerView, host.currentPage)
                    .delete(host.selectedItem!!.toScriptFile())
            }
            R.id.action_version_history -> {
                val selected = host.selectedItem ?: return false
                VersionHistoryController(host.context).showForFilePath(selected.path, selected.path)
                host.notifyItemOperated()
                host.hideHostDialog()
            }
            R.id.action_run_repeatedly -> {
                ScriptLoopDialog(host.context, host.selectedItem!!.toScriptFile()).show()
                host.notifyItemOperated()
            }
            R.id.action_floating_run -> {
                FloatingControllerManager.start(host.context, host.selectedItem!!.toScriptFile())
                host.notifyItemOperated()
                host.hideHostDialog()
            }
            R.id.action_debug_run -> {
                DebugRun.start(host.context, host.selectedItem!!.path)
                host.notifyItemOperated()
                host.hideHostDialog()
            }
            R.id.action_create_shortcut -> {
                ScriptOperations(host.context, host.explorerView, host.currentPage)
                    .createShortcut(host.selectedItem!!.toScriptFile())
                host.hideHostDialog()
            }
            R.id.action_edit_by_other_apps -> {
                host.selectedItem?.edit(host.explorerView)
                host.notifyItemOperated()
                host.hideHostDialog()
            }
            R.id.action_open_by_other_apps -> {
                Scripts.openByOtherApps(host.selectedItem!!.toScriptFile())
                host.notifyItemOperated()
            }
            R.id.action_send -> {
                Scripts.send(host.context, host.selectedItem!!.toScriptFile())
                host.notifyItemOperated()
                host.hideHostDialog()
            }
            R.id.action_timed_task -> {
                ScriptOperations(host.context, host.explorerView, host.currentPage)
                    .timedTask(host.selectedItem!!.toScriptFile())
                host.notifyItemOperated()
                host.hideHostDialog()
            }
            R.id.action_build_apk -> {
                BuildActivity.launch(host.context, host.selectedItem!!.path)
                host.notifyItemOperated()
                host.hideHostDialog()
            }
            R.id.action_run_with_idlefish4 -> {
                val selected = host.selectedItem ?: return false
                host.hideHostDialog()
                Idlefish4RuntimePluginUi.runWithIdlefish4(host.context, File(selected.path))
                host.notifyItemOperated()
            }
            R.id.action_compare_with_idlefish4 -> {
                val selected = host.selectedItem ?: return false
                host.hideHostDialog()
                Idlefish4Comparison.start(host.context, File(selected.path))
                host.notifyItemOperated()
            }
            R.id.action_reset -> {
                val reset = Explorers.Providers.workspace().resetSample(host.selectedItem!!.toScriptFile())
                if (reset == null) {
                    host.resetFailed()
                } else {
                    reset.observeOn(AndroidSchedulers.mainThread())
                        .subscribe({ file: ScriptFile ->
                            if (file.exists()) host.resetSucceeded() else host.resetFailed()
                        }, Observers.toastMessage())
                }
            }
            else -> return false
        }
        return true
    }
}
