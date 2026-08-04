//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package me.cutzuu.ZuusSurvival.listeners;

import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityExhaustionEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.plugin.java.JavaPlugin;

//A port of HungerHealth 1.0.3 that enables hard-mode when its nighttime.

//feature - b1
//feature - b2

public final class HungerHealth implements Listener
{


    // Food level can change from exhaustion, hunger, potions, etc.
    @EventHandler(priority = EventPriority.HIGHEST)
    public void foodEvent(FoodLevelChangeEvent e)
    {
        Entity entity = e.getEntity();
        if (entity instanceof Player)
        {
            Bukkit.getScheduler().runTaskLater(JavaPlugin.getProvidingPlugin(this.getClass()), () -> ConvertHealthToHunger(e.getEntity()), 1L);
        }
    }


    // Got Hurt? Set hunger to health.
    @EventHandler(priority = EventPriority.HIGHEST)
    public void healthEvent1(EntityDamageEvent e)
    {
        Entity entity = e.getEntity();
        if (entity instanceof Player)
        {
            Bukkit.getScheduler().runTaskLater(JavaPlugin.getProvidingPlugin(getClass()), () -> ConvertHungerToHealth(e.getEntity()), 1L);
        }
    }

    //Healing? Set hunger to health.
    @EventHandler(priority = EventPriority.HIGHEST)
    public void healthEvent2(EntityRegainHealthEvent e)
    {
        // This prevents natural health gen because you end up stuck at 9.5 hearts for infinity.
        if (e.getRegainReason() == EntityRegainHealthEvent.RegainReason.SATIATED) return;

        Entity entity = e.getEntity();
        if (entity instanceof Player)
        {
            Bukkit.getScheduler().runTaskLater(JavaPlugin.getProvidingPlugin(getClass()), () -> ConvertHungerToHealth(e.getEntity()), 1L);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void playerExhaustion(EntityExhaustionEvent e)
    {
        Entity entity = e.getEntity();
        if (entity instanceof Player)
        {
            Player player = (Player)e.getEntity();
            player.setSaturation(0);
        }

    }

    // Force updates the player to have zero sat if hardmode is enabled.
    @EventHandler(priority = EventPriority.HIGHEST)
    public void playerRespawn(PlayerRespawnEvent e)
    {
        Player player = e.getPlayer();
        player.setSaturation(0);
    }

    // Force updates new players to have zero sat if hardmode is enabled.
    @EventHandler(priority = EventPriority.HIGHEST)
    public void playerJoin(PlayerJoinEvent e)
    {
        Player player = e.getPlayer();
        player.setSaturation(0);
    }

    // There has to be two methods. One for health related changes and the other for hunger.
    // If you try to force all events to run off the same method, the player is basically in godmode.

    private static void ConvertHealthToHunger(Entity e)
    {
        Player player = (Player) e;
        if (player.getHealth() <= 0)
        {
            player.setFoodLevel(0);
            return;
        }

        // Gives the player a sliver of saturation so when they eat to completion,
        // they stay at 20 hearts/food for a short time...
        player.setSaturation(1);
        // Fixes a random exception error. Idk if hunger or health is the culprit.
        if (player.getHealth() > 20)
        {
            player.setHealth(20);
            player.setFoodLevel(20);
            return;
        }

        double hunger = player.getFoodLevel();
        player.setHealth(hunger);

        double health = player.getHealth();
        player.setFoodLevel((int) health);
    }

    private static void ConvertHungerToHealth(Entity e)
    {
        Player player = (Player) e;
        if (player.getHealth() <= 0)
        {
            player.setFoodLevel(0);
            return;
        }

        // Gives the player a sliver of saturation so when they eat to completion,
        // they stay at 20 hearts/food for a short time...
        player.setSaturation(1);
        // Fixes a random exception error. Idk if hunger or health is the culprit.
        if (player.getFoodLevel() > 20)
        {
            player.setHealth(20);
            player.setFoodLevel(20);
            return;
        }

        double health = player.getHealth();
        player.setFoodLevel((int) health);

        double hunger = player.getFoodLevel();
        player.setHealth(hunger);
    }
}
