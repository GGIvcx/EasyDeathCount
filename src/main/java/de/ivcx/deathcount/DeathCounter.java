package de.ivcx.deathcount;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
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
        
        // Create or get the scoreboard
        scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();

        // Create the objective for deaths
        objective = scoreboard.getObjective("deaths");
        if (objective == null) {
            objective = scoreboard.registerNewObjective("deaths", Criteria.DEATH_COUNT, Component.text("Deaths", NamedTextColor.GOLD));
        }
        objective.setDisplaySlot(DisplaySlot.PLAYER_LIST);

        // Set for all online players
        for (Player player : Bukkit.getOnlinePlayers()) {
            show(player);
        }
    }

    // Criteria DEATH_COUNT only creates a score at the first death; without a score the tab list shows nothing.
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
}
