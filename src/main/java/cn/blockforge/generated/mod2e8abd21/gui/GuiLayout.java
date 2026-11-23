package cn.blockforge.generated.mod2e8abd21.gui;

/**
 * GUI 坐标常量。<b>由 tools/gen_gui_texture.py 从 tools/gui_layout.json 自动生成，不要手改。</b>
 * 贴图上的每一个格子框都是按这里的坐标画的，两边同源，所以不会再出现「贴图和槽位错位」。
 * 想调布局：改 gui_layout.json -&gt; 跑一遍脚本 -&gt; 重新编译。
 */
public final class GuiLayout {

    private GuiLayout() {}

    /** 贴图像素尺寸。blit 必须把这两个数传进去：7 参数的 blit 会按 256x256 解释贴图，
     * 那样会按错误的比例采样，造成画面被裁切、格子错位。 */
    public static final int TEXTURE_WIDTH = 310;
    public static final int TEXTURE_HEIGHT = 205;

    /* 左侧主面板 */
    public static final int MAIN_X = 0;
    public static final int MAIN_Y = 0;
    public static final int MAIN_WIDTH = 176;
    public static final int MAIN_HEIGHT = 205;

    /* 3x3 合成格（GRID_ITEM_X/Y 就是 Slot 坐标） */
    public static final int GRID_ITEM_X = 28;
    public static final int GRID_ITEM_Y = 17;
    public static final int GRID_PITCH = 18;
    public static final int GRID_COLS = 3;
    public static final int GRID_ROWS = 3;

    /* 产物格 */
    public static final int OUTPUT_ITEM_X = 122;
    public static final int OUTPUT_ITEM_Y = 17;
    public static final int OUTPUT_BOX = 26;

    /* 合成箭头 */
    public static final int ARROW_X = 88;
    public static final int ARROW_Y = 18;
    public static final int ARROW_WIDTH = 22;
    public static final int ARROW_HEIGHT = 14;

    /* 玩家背包 3x9 */
    public static final int INV_ITEM_X = 6;
    public static final int INV_ITEM_Y = 121;
    public static final int INV_PITCH = 18;
    public static final int INV_COLS = 9;
    public static final int INV_ROWS = 3;

    /* 快捷栏 */
    public static final int HOTBAR_ITEM_X = 6;
    public static final int HOTBAR_ITEM_Y = 180;
    public static final int HOTBAR_PITCH = 18;
    public static final int HOTBAR_COLS = 9;

    /* 文字标签 */
    public static final int LABEL_TITLE_X = 30;
    public static final int LABEL_TITLE_Y = 5;
    public static final int LABEL_INVENTORY_X = 6;
    public static final int LABEL_INVENTORY_Y = 111;

    /* 右侧面板 */
    public static final int PANEL_X = 178;
    public static final int PANEL_Y = 0;
    public static final int PANEL_WIDTH = 130;
    public static final int PANEL_HEIGHT = 205;

    /* 可合成列表（格子外框尺寸与相邻格的步进分别定义） */
    public static final int LIST_ITEM_X = 182;
    public static final int LIST_ITEM_Y = 41;
    public static final int LIST_FRAME_SIZE = 20;
    public static final int LIST_PITCH_X = 24;
    public static final int LIST_PITCH_Y = 23;
    public static final int LIST_COLS = 5;
    public static final int LIST_ROWS = 6;

    /* 小图标可合成列表 */
    public static final int LIST_COMPACT_ITEM_X = 182;
    public static final int LIST_COMPACT_ITEM_Y = 39;
    public static final int LIST_COMPACT_FRAME_SIZE = 18;
    public static final int LIST_COMPACT_PITCH_X = 20;
    public static final int LIST_COMPACT_PITCH_Y = 20;
    public static final int LIST_COMPACT_COLS = 6;
    public static final int LIST_COMPACT_ROWS = 7;

    /* 搜索框左边的「可合成」标题 */
    public static final int LIST_TITLE_X = 197;
    public static final int LIST_TITLE_Y = 5;

    /* 上排分类键（与合成格顶边对齐） */
    public static final int TABS_TOP_FRAME_X = 183;
    public static final int TABS_TOP_FRAME_Y = 16;
    public static final int TABS_TOP_PITCH = 34;
    public static final int TABS_TOP_COUNT = 4;

    /* 下排分类键 */
    public static final int TABS_BOTTOM_FRAME_X = 183;
    public static final int TABS_BOTTOM_FRAME_Y = 180;
    public static final int TABS_BOTTOM_PITCH = 34;
    public static final int TABS_BOTTOM_COUNT = 4;

    /* 搜索框 */
    public static final int SEARCH_X = 213;
    public static final int SEARCH_Y = 3;
    public static final int SEARCH_WIDTH = 90;
    public static final int SEARCH_HEIGHT = 11;

    /* 滚动条 */
    public static final int SCROLL_X = 300;
    public static final int SCROLL_WIDTH = 4;

    /* 队列状态条 */
    public static final int QUEUE_STRIP_X = 5;
    public static final int QUEUE_STRIP_Y = 85;
    public static final int QUEUE_STRIP_WIDTH = 162;
    public static final int QUEUE_STRIP_HEIGHT = 13;

    /* 刷新按钮 */
    public static final int BTN_X = 5;
    public static final int BTN_Y = 99;
    public static final int BTN_WIDTH = 39;
    public static final int BTN_HEIGHT = 12;

    /* 自动合成按钮 */
    public static final int BTN_AUTO_X = 46;
    public static final int BTN_AUTO_Y = 99;
    public static final int BTN_AUTO_WIDTH = 39;
    public static final int BTN_AUTO_HEIGHT = 12;

    /* 同类折叠开关 */
    public static final int BTN_FOLD_X = 87;
    public static final int BTN_FOLD_Y = 99;
    public static final int BTN_FOLD_WIDTH = 39;
    public static final int BTN_FOLD_HEIGHT = 12;

    /* 排序切换按钮 */
    public static final int BTN_SORT_X = 128;
    public static final int BTN_SORT_Y = 99;
    public static final int BTN_SORT_WIDTH = 39;
    public static final int BTN_SORT_HEIGHT = 12;

    /* 自动补齐开关 */
    public static final int BTN_REFILL_X = 92;
    public static final int BTN_REFILL_Y = 70;
    public static final int BTN_REFILL_WIDTH = 78;
    public static final int BTN_REFILL_HEIGHT = 13;

    /* 清空合成格按钮 */
    public static final int BTN_CLEAR_X = 27;
    public static final int BTN_CLEAR_Y = 70;
    public static final int BTN_CLEAR_WIDTH = 54;
    public static final int BTN_CLEAR_HEIGHT = 13;

    /* 接入存储计数 */
    public static final int STORAGE_X = 53;
    public static final int STORAGE_WIDTH = 114;

    /* 批量合成数量输入框 */
    public static final int BATCH_INPUT_X = 122;
    public static final int BATCH_INPUT_Y = 44;
    public static final int BATCH_INPUT_WIDTH = 48;
    public static final int BATCH_INPUT_HEIGHT = 12;

    /* 批量数量标签 */
    public static final int BATCH_LABEL_X = 86;
    public static final int BATCH_LABEL_Y = 46;

    /** 配色 0xAARRGGBB，和贴图同一套。 */
    public static final int TEXT_COLOR = 0xFF4C4B63;
    public static final int TEXT_DIM_COLOR = 0xFF7C7A92;
    public static final int LINE_COLOR = 0xFF63637A;
    public static final int LINE_SOFT_COLOR = 0xFF9291A8;
    public static final int ACCENT_COLOR = 0xFF6F9CBE;
}
