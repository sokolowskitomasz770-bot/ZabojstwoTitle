package pl.zabojstwo;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.title.Title;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.time.Duration;

public final class KillTitlePlugin extends JavaPlugin implements Listener {

    // Ustawienia napisu - zmień, jeśli chcesz inny wygląd
    private static final String NAPIS = "ZABÓJSTWO";
    private static final Duration POJAWIANIE = Duration.ofMillis(200);
    private static final Duration CZAS_WYSWIETLANIA = Duration.ofSeconds(2);
    private static final Duration ZNIKANIE = Duration.ofMillis(500);

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player ofiara = event.getEntity();
        Player zabojca = ofiara.getKiller();

        // Tylko gdy gracz został zabity przez innego gracza
        if (zabojca == null || zabojca.equals(ofiara)) {
            return;
        }

        Component tytul = Component.text(NAPIS, NamedTextColor.RED, TextDecoration.BOLD);
        Component podtytul = Component.text(ofiara.getName(), NamedTextColor.WHITE);

        Title title = Title.title(
                tytul,
                podtytul,
                Title.Times.times(POJAWIANIE, CZAS_WYSWIETLANIA, ZNIKANIE)
        );

        zabojca.showTitle(title);
    }
}
