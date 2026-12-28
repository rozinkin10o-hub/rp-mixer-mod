package ru.pokestancik04.rpmixer;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.List;

public class RpMixerScreen extends Screen {
    private final Screen parent;
    private int scrollOffset = 0;

    public RpMixerScreen(Screen parent) {
        super(Text.literal("RP Mixer — выбор текстур (pokestancik_04)"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        this.clearChildren();
        List<String> packs = PackResourceResolver.getAvailablePacks();
        RpCategory[] categories = RpCategory.values();

        int startY = 36;
        int rowHeight = 24;
        int visibleRows = (this.height - 84) / rowHeight;

        for (int i = 0; i < visibleRows && (i + scrollOffset) < categories.length; i++) {
            RpCategory cat = categories[i + scrollOffset];
            int y = startY + i * rowHeight;
            String currentPack = MixerConfig.getSelectedPack(cat);

            this.addDrawableChild(ButtonWidget.builder(
                Text.literal(cat.getDisplayName() + ": §e" + currentPack),
                btn -> {
                    int idx = packs.indexOf(MixerConfig.getSelectedPack(cat));
                    String next = packs.get((idx + 1) % packs.size());
                    MixerConfig.setSelectedPack(cat, next);
                    this.init();
                }
            ).dimensions(this.width / 2 - 160, y, 320, 20).build());
        }

        // Кнопка Применить (перезагрузка ресурсов)
        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("§aПрименить и обновить текстуры"),
            btn -> MinecraftClient.getInstance().reloadResources()
        ).dimensions(this.width / 2 - 160, this.height - 32, 210, 20).build());

        // Кнопка Закрыть
        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Готово"),
            btn -> this.close()
        ).dimensions(this.width / 2 + 56, this.height - 32, 104, 20).build());
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        int maxOffset = Math.max(0, RpCategory.values().length - ((this.height - 84) / 24));
        if (verticalAmount < 0 && scrollOffset < maxOffset) {
            scrollOffset++;
            this.init();
            return true;
        } else if (verticalAmount > 0 && scrollOffset > 0) {
            scrollOffset--;
            this.init();
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 14, 0xFFFFFF);
    }

    @Override
    public void close() {
        if (this.client != null) {
            this.client.setScreen(parent);
        }
    }
}
