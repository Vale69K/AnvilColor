package de.vale.anvilcolor;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.view.AnvilView;

/**
 * Makes anvil renames colored.
 *
 * <p>The rename text supports paragraph sign codes with &amp; (for example &amp;cRed, &amp;#FF5555, &amp;l,
 * &amp;x&amp;F&amp;F&amp;5&amp;5&amp;5&amp;5), paragraph sign codes with the section sign character, and
 * MiniMessage tags (for example &lt;red&gt;, &lt;gradient:red:blue&gt;).
 */
public final class AnvilRenameListener implements Listener {

    /** Paragraph sign codes: &amp;a, &amp;l, &amp;#RRGGBB and &amp;x&amp;R&amp;R&amp;G&amp;G&amp;B&amp;B. */
    private static final LegacyComponentSerializer AMPERSAND = LegacyComponentSerializer.builder()
            .character('&')
            .hexColors()
            .useUnusualXRepeatedCharacterHexFormat()
            .build();

    /** Paragraph sign codes with the section sign character, as sent by clients. */
    private static final LegacyComponentSerializer SECTION = LegacyComponentSerializer.builder()
            .character(LegacyComponentSerializer.SECTION_CHAR)
            .hexColors()
            .build();

    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPrepareAnvil(PrepareAnvilEvent event) {
        ItemStack result = event.getResult();
        if (result == null || result.isEmpty()) {
            return;
        }
        AnvilView view = event.getView();
        String text = view.getRenameText();

        // Turn the rename text into a component. Section sign codes are supported as well, because
        // clients send text that is already colored back as literal text with section sign codes.
        if (text != null && !text.isBlank()) {
            Component newName = parse(text);
            if (!newName.equals(result.displayName())) {
                ItemMeta meta = result.getItemMeta();
                // displayName(Component) exists on 1.21 to 26.x; on 1.21.4+ it calls customName(Component).
                meta.displayName(newName);
                result.setItemMeta(meta);
                event.setResult(result);
            }
        }
    }

    private static Component parse(String text) {
        if (text.indexOf(LegacyComponentSerializer.SECTION_CHAR) >= 0) {
            return SECTION.deserialize(text);
        }
        if (text.indexOf('&') >= 0) {
            return AMPERSAND.deserialize(text);
        }
        if (text.indexOf('<') >= 0) {
            // deserialize(String, TagResolver) exists in Adventure 4.17 (1.21) and 5.x (26.x).
            return MINI_MESSAGE.deserialize(text, TagResolver.empty());
        }
        return Component.text(text);
    }
}
