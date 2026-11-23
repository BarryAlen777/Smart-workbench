package cn.blockforge.generated.mod2e8abd21.client;

import cn.blockforge.generated.mod2e8abd21.SmartWorkbenchMod;
import cn.blockforge.generated.mod2e8abd21.gui.GuiLayout;
import net.minecraft.resources.ResourceLocation;

/** 可合成列表的贴图和对应的格子坐标。 */
enum CraftListLayout {
    LARGE("smart_workbench", GuiLayout.LIST_ITEM_X, GuiLayout.LIST_ITEM_Y,
            GuiLayout.LIST_FRAME_SIZE, GuiLayout.LIST_PITCH_X, GuiLayout.LIST_PITCH_Y,
            GuiLayout.LIST_COLS, GuiLayout.LIST_ROWS),
    COMPACT("smart_workbench_compact", GuiLayout.LIST_COMPACT_ITEM_X, GuiLayout.LIST_COMPACT_ITEM_Y,
            GuiLayout.LIST_COMPACT_FRAME_SIZE, GuiLayout.LIST_COMPACT_PITCH_X, GuiLayout.LIST_COMPACT_PITCH_Y,
            GuiLayout.LIST_COMPACT_COLS, GuiLayout.LIST_COMPACT_ROWS);

    final ResourceLocation background;
    final int itemX, itemY, cell, pitchX, pitchY, columns, rows;
    final int left, top, width, height;
    final float iconScale;

    CraftListLayout(String texture, int itemX, int itemY, int cell, int pitchX, int pitchY, int columns, int rows) {
        this.background = new ResourceLocation(SmartWorkbenchMod.MOD_ID, "textures/gui/" + texture + ".png");
        this.itemX = itemX;
        this.itemY = itemY;
        this.cell = cell;
        this.pitchX = pitchX;
        this.pitchY = pitchY;
        this.columns = columns;
        this.rows = rows;
        this.left = itemX - 1;
        this.top = itemY - 1;
        this.width = (columns - 1) * pitchX + cell;
        this.height = (rows - 1) * pitchY + cell;
        this.iconScale = (cell - 2) / 16.0F;
    }

    int iconX(int visibleIndex) {
        return itemX + (visibleIndex % columns) * pitchX;
    }

    int iconY(int visibleIndex) {
        return itemY + (visibleIndex / columns) * pitchY;
    }
}
