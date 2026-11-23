package cn.blockforge.generated.mod2e8abd21.client;

import net.minecraftforge.fml.loading.FMLPaths;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * 客户端小偏好：记住「可合成」列表的分类、排序和排版。
 * {@code config/smart_workbench-client.txt} 每项一行，按上述顺序存放。
 * 旧文件少了哪一行就用那一项的默认值。
 */
public final class ClientPrefs {

    private static CraftCategory cached;
    private static CraftSortMode cachedSort;
    private static CraftListLayout cachedLayout;

    private ClientPrefs() {
    }

    public static CraftCategory lastCategory() {
        if (cached == null) {
            load();
        }
        return cached;
    }

    public static CraftSortMode lastSortMode() {
        if (cachedSort == null) {
            load();
        }
        return cachedSort;
    }

    static CraftListLayout lastListLayout() {
        if (cachedLayout == null) {
            load();
        }
        return cachedLayout;
    }

    static void saveListLayout(CraftListLayout layout) {
        if (lastListLayout() != layout) {
            cachedLayout = layout;
            flush();
        }
    }

    /** 点分类键时调：立刻落盘，退出游戏也不丢。 */
    public static void saveCategory(CraftCategory category) {
        if (cached == category) {
            return;
        }
        cached = category;
        flush();
    }

    /** 点排序键时调：同样立刻落盘。 */
    public static void saveSortMode(CraftSortMode mode) {
        if (cachedSort == mode) {
            return;
        }
        cachedSort = mode;
        flush();
    }

    private static void load() {
        cached = CraftCategory.ALL;
        cachedSort = CraftSortMode.DEFAULT;
        cachedLayout = CraftListLayout.LARGE;
        try {
            List<String> lines = Files.readAllLines(file(), StandardCharsets.UTF_8);
            if (!lines.isEmpty()) {
                String first = lines.get(0).trim();
                for (CraftCategory category : CraftCategory.values()) {
                    if (category.name().equalsIgnoreCase(first)) {
                        cached = category;
                        break;
                    }
                }
            }
            if (lines.size() > 1) {
                cachedSort = CraftSortMode.parse(lines.get(1).trim());
            }
            if (lines.size() > 2 && CraftListLayout.COMPACT.name().equalsIgnoreCase(lines.get(2).trim())) {
                cachedLayout = CraftListLayout.COMPACT;
            }
        } catch (IOException | RuntimeException ignored) {
            cached = CraftCategory.ALL;
            cachedSort = CraftSortMode.DEFAULT;
            cachedLayout = CraftListLayout.LARGE;
        }
    }

    private static void flush() {
        if (cached == null) {
            load();
        }
        try {
            List<String> lines = new ArrayList<>(3);
            lines.add(cached.name());
            lines.add(cachedSort == null ? CraftSortMode.DEFAULT.name() : cachedSort.name());
            lines.add(lastListLayout().name());
            ConfigFiles.writeAtomic(file(), lines);
        } catch (IOException | RuntimeException ignored) {
            // 写不进去就算了，最多下次打开回到记忆前的值，不影响玩
        }
    }

    private static Path file() {
        return FMLPaths.CONFIGDIR.get().resolve("smart_workbench-client.txt");
    }
}
