package de.ivcx.deathcount;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.Criteria;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;

public class DeathCounter extends JavaPlugin implements Listener {
    
    private Scoreboard scoreboard;
    private Objective objective;
    
    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        
        // Scoreboard erstellen oder abrufen
        scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();
        
        // Objective für Tode erstellen
        objective = scoreboard.getObjective("deaths");
        if (objective == null) {
            objective = scoreboard.registerNewObjective("deaths", Criteria.DEATH_COUNT, Component.text("Tode", NamedTextColor.GOLD));
        }
        objective.setDisplaySlot(DisplaySlot.PLAYER_LIST);
        
        // Für alle Online-Spieler setzen
        for (Player player : Bukkit.getOnlinePlayers()) {
            show(player);
        }
    }

    // Criteria DEATH_COUNT erzeugt erst beim ersten Tod einen Score; ohne Score zeigt die Tablist nichts an.
    private void show(Player player) {
        player.setScoreboard(scoreboard);
        Score score = objective.getScore(player.getName());
        if (!score.isScoreSet()) {
            score.setScore(player.getStatistic(Statistic.DEATHS));
        }
    }
    
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        show(event.getPlayer());
    }
    
//    @EventHandler
//    public void onPlayerDeath(PlayerDeathEvent event) {
//        Player player = event.getEntity();
//        int deaths = objective.getScore(player.getName()).getScore();
//        objective.getScore(player.getName()).setScore(deaths + 1);
//    }
}
