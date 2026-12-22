
package me.cutzuu.ZuusSurvival;
import me.cutzuu.ZuusSurvival.listeners.*;

import net.kyori.adventure.text.Component;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.block.BlockType;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.*;
import org.bukkit.event.player.PlayerBedEnterEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.player.PlayerLevelChangeEvent;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.event.weather.LightningStrikeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;


/*
    Cutzuu
    Version: 1.0.0
    Date: August 4, 2026

    Follow copyright provided at: https://github.com/cutzuu/.github/tree/main/documentation

    @cutzuuu - Discord
    @cutzuuYT - X
*/

public final class main extends JavaPlugin implements Listener
{
    public void onEnable()
    {
        this.getServer().getPluginManager().registerEvents(this, this);
        this.getServer().getPluginManager().registerEvents(new HungerHealth(), this);
        this.getServer().getPluginManager().registerEvents(new EntityHurtChecks(), this);

        (new BukkitRunnable()
        {
            public void run()
            {
                for(World world : Bukkit.getWorlds())
                {
                    World.Environment environment = world.getEnvironment();
                    if (environment == World.Environment.NORMAL)
                    {
                        // STORM CHECK
                        //feature - c2
                        if (world.hasStorm() || world.isThundering())
                        {
                            for(Player p : world.getPlayers())
                            {
                                if (p.getGameMode() == GameMode.SURVIVAL && !p.isDead())
                                {
                                    List<PotionEffect> effects = List.of(new PotionEffect(PotionEffectType.WEAKNESS, 100, 1));
                                    p.addPotionEffects(effects);
                                }

                                while(!Global.isStorming)
                                {
                                    Global.isStorming = true;
                                    Component message = Component.text("§eA storm has approached; seek shelter.");
                                    getServer().broadcast(message);
                                }
                            }
                        }
                        else
                        {
                            while(Global.isStorming)
                            {
                                Component message = Component.text("§eThe storm has passed...");
                                getServer().broadcast(message);
                                Global.isStorming = false;
                            }
                        }

                        // NIGHT CHECK
                        if (!world.isDayTime())
                        {
                            while(!Global.isNight)
                            {
                                for(Player p : Bukkit.getOnlinePlayers())
                                {
                                    p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 2.0F);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 1.7F);
                                    }, 1L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 1.3F);
                                    }, 2L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 1.0F);
                                    }, 4L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 0.9F);
                                    }, 6L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 0.8F);
                                    }, 9L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 0.7F);
                                    }, 13L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 0.6F);
                                    }, 17L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 0.5F);
                                    }, 22L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 0.4F);
                                    }, 30L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 0.3F);
                                    }, 40L);

                                }
                                Global.isNight = true;
                                Component message = Component.text("§eIts getting a little dark, good luck...");
                                getServer().broadcast(message);
                            }
                        }
                        else
                        {
                            if (Global.isNight)
                            {
                                for(Player p : Bukkit.getOnlinePlayers())
                                {
                                    p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 0.3F);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 0.4F);
                                    }, 1L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 0.5F);
                                    }, 2L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 0.6F);
                                    }, 3L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 0.7F);
                                    }, 4L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 0.8F);
                                    }, 5L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 0.9F);
                                    }, 6L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 1.0F);
                                    }, 7L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 1.3F);
                                    }, 8L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 1.7F);
                                    }, 9L);

                                    Bukkit.getScheduler().runTaskLater(main.this, () -> {
                                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5F, 2.0F);
                                    }, 10L);
                                }

                                Component message = Component.text("§eThe sun is beginning to creep out...");
                                getServer().broadcast(message);
                                Global.isNight = false;
                            }
                        }

                        // Y Level Check, if under 20, get Blindness if you don't have a light source in your hand.
                        //feature - c3
                        for (Player p : world.getPlayers())
                        {
                            double y = p.getLocation().getY();
                            Material mHand = p.getInventory().getItemInMainHand().getType();
                            Material oHand = p.getInventory().getItemInOffHand().getType();
                            if (y < 20)
                            {
                                if (p.getGameMode() == GameMode.SURVIVAL && !p.isDead())
                                {
                                    if (!lightBlocks.contains(mHand) || !lightBlocks.contains(oHand))
                                    {
                                        List<PotionEffect> effects = List.of(new PotionEffect(PotionEffectType.BLINDNESS, 100, 0));
                                        p.addPotionEffects(effects);
                                    }
                                }
                            }
                        }
                    }
                    // Player Health Check
                    for (Player p : Bukkit.getOnlinePlayers())
                    {
                        if (p.getGameMode() == GameMode.SURVIVAL && !p.isDead())
                        {
                            //feature - b3
                            if (p.getHealth() <= 10)
                            {
                                List<PotionEffect> effects = List.of(new PotionEffect(PotionEffectType.SLOWNESS, 100, 0));
                                p.addPotionEffects(effects);
                                //feature - b4
                                if (p.getHealth() <= 6)
                                {
                                    List<PotionEffect> effects1 = List.of(new PotionEffect(PotionEffectType.BLINDNESS, 100, 0));
                                    p.addPotionEffects(effects1);
                                    //feature - b5
                                    if (p.getHealth() <= 3)
                                    {
                                        List<PotionEffect> effects2 = List.of(new PotionEffect(PotionEffectType.MINING_FATIGUE, 100, 0));
                                        p.addPotionEffects(effects2);
                                    }
                                }

                            }
                        }
                    }
                }

            }
        }).runTaskTimer(this, 0L, 60L);
    }

    @EventHandler
    public void entityDeath(EntityDeathEvent e)
    {
        if (e.getEntity().getKiller() != null)
        {
            Player player = e.getEntity().getKiller();
            Entity entity = e.getEntity();

            //feature - e4
            if (player.getHealth() <= 6)
            {
                if (entity instanceof Monster && !entity.fromMobSpawner())
                {
                    Component message = Component.text("§CClose Call Kill§7: §e+20XP");
                    player.sendMessage(message);
                    player.playSound(e.getEntity().getLocation(), Sound.ENTITY_ZOMBIE_INFECT, 0.5F, 0.5F);
                    player.giveExp(20);
                }
            }
        }

        //feature - e3
        if (e.getEntity().getKiller() != null && Global.isNight)
        {
            Player player = e.getEntity().getKiller();
            Entity entity = e.getEntity();
            if (entity instanceof Monster && !entity.fromMobSpawner())
            {
                Component message = Component.text("§6Afterhour Kill§7: §e+10XP");
                player.sendMessage(message);
                player.playSound(e.getEntity().getLocation(), Sound.ENTITY_ZOMBIE_INFECT, 0.5F, 0.5F);
                player.giveExp(10);
            }

        }
        else
        {
            //feature - f1
            World world = e.getEntity().getWorld();
            if (!world.isDayTime())
            {
                World.Environment environment = e.getEntity().getWorld().getEnvironment();
                Location loc = e.getEntity().getLocation();
                int roll = ThreadLocalRandom.current().nextInt(1, 4);
                if (roll == 3)
                {
                    if (environment == World.Environment.NORMAL || environment == World.Environment.THE_END) world.createExplosion(loc, 10.0F, true);

                    if (environment == World.Environment.NETHER) world.createExplosion(loc, 3.0F, false);
                }
            }
        }
    }

    @EventHandler
    public void mobTarget(EntityTargetEvent e)
    {
        if (e.getTarget() == null) return;
        Entity entity = e.getEntity();
        //feature - d1
        if (entity instanceof Skeleton skeleton) skeleton.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 600, 0));

        //feature - d3
        if (entity.getType() == EntityType.ENDERMAN)
        {
            assert e.getTarget() != null;
            if (e.getTarget().getType() == EntityType.PLAYER)
            {
                Entity x = e.getTarget();
                Player player = (Player) x;

                List<PotionEffect> effects = List.of(new PotionEffect(PotionEffectType.BLINDNESS, 400, 0));
                player.addPotionEffects(effects);
            }
        }
    }

    @EventHandler
    public void effectClearer(EntityDeathEvent e)
    {
        e.getEntity().clearActivePotionEffects();
    }

    @EventHandler
    public void playerRankUp(PlayerLevelChangeEvent e)
    {
        Player player = e.getPlayer();
        int new_lvl = e.getNewLevel();
        int old_lvl = e.getOldLevel();

        if (new_lvl < old_lvl) return;

        //feature - e5
        if (new_lvl %5==0) player.setHealth(20); player.setFoodLevel(20);
    }

    @EventHandler
    public void blockBreak (BlockBreakEvent e)
    {
        Player player = e.getPlayer();
        if (player.getGameMode() == GameMode.SURVIVAL && !player.isDead())
        {
            ItemStack itemStack = player.getEquipment().getItemInMainHand();
            if (itemStack.getType() == Material.AIR && !newbieItems.contains(e.getBlock().getType()))
            {
                //feature - a2
                int roll = ThreadLocalRandom.current().nextInt(1, 3);
                if (roll == 2 && player.getLevel() > 1)
                {
                    player.damage(1);
                }
            }

            //feature - e1
            //Deprecated. dec.22.2026
//            if (player.getLevel() < 1 && !newbieItems.contains(e.getBlock().getType()))
//            {
//                Component message = Component.text("§cYou must be §6Level 1 §cto break any block.");
//                player.sendMessage(message);
//                e.setCancelled(true);
//            }
        }
    }

    @EventHandler
    //feature - a1
    public void bedCheck(PlayerBedEnterEvent e)
    {
        e.setCancelled(true);
    }

    @EventHandler
    //feature - e2
    public void worldChange(PlayerPortalEvent e)
    {
        World.Environment environment = e.getPlayer().getWorld().getEnvironment();
        Player player = e.getPlayer();
        if (player.getGameMode() == GameMode.SURVIVAL && !player.isDead())
        {
            if (environment == World.Environment.NORMAL && player.getLevel() < 30)
            {
                Component message = Component.text("§cYou must be §6Level 30 §cto use portals in the Overworld.");
                player.sendMessage(message);
                e.setCancelled(true);
            }
        }
    }

    @EventHandler
    //feature - g1
    public void mobSpawn(EntitySpawnEvent e)
    {
        Entity entity = e.getEntity();
        if (entity.getType() == EntityType.PHANTOM) entity.remove();
    }

    @EventHandler
    //feature - g2
    public void placementFixer(BlockPlaceEvent e)
    {
        Block block = e.getBlockAgainst();
        if (placementFix.contains(block.getType())) e.setCancelled(true);
    }

    @EventHandler
    public void entityHurt(EntityDamageEvent e)
    {
        if (e.getEntity().getType() == EntityType.PLAYER)
        {
            // Mining Fatigue is the basis for which to prevent consuming items.
            //feature - b7
            Player player = (Player) e.getEntity();
            List<PotionEffect> effects = List.of(new PotionEffect(PotionEffectType.MINING_FATIGUE, 80, 0));
            player.addPotionEffects(effects);

            // If more than 3 hearts, slow the player for 5 seconds.
            //feature - b9
            if (e.getDamage() >= 6)
            {
                List<PotionEffect> effects1 = List.of(new PotionEffect(PotionEffectType.SLOWNESS, 100, 1));
                player.addPotionEffects(effects1);
            }

            // If more than 1 heart, give them a quick blindness and nausea
            //feature - b8
            if (e.getDamage() > 2)
            {
                List<PotionEffect> effects1 = List.of(
                        new PotionEffect(PotionEffectType.BLINDNESS, 40, 1),
                        new PotionEffect(PotionEffectType.NAUSEA, 40, 1)
                );
                player.addPotionEffects(effects1);
            }

        }
    }


    @EventHandler
    public void llamaSpit(ProjectileHitEvent e)
    {
        Entity victim = e.getHitEntity();
        Entity entity = e.getEntity();

        //feature - d2
        if (entity.getType() == EntityType.LLAMA_SPIT && victim instanceof Player)
        {
            Player player = ((Player) victim).getPlayer();
            List<PotionEffect> effects = List.of(
                    new PotionEffect(PotionEffectType.NAUSEA, 400, 0),
                    new PotionEffect(PotionEffectType.BLINDNESS, 20, 0)
            );
            player.addPotionEffects(effects);
        }
    }

    @EventHandler
    public void playerConsume(PlayerItemConsumeEvent e)
    {
        Player player = e.getPlayer();
        ItemStack item = e.getItem();


        //feature - b7
        if (player.hasPotionEffect(PotionEffectType.MINING_FATIGUE))
        {
            e.setCancelled(true);
            return;
        }


        if (player.getGameMode() == GameMode.CREATIVE || player.getGameMode() == GameMode.SPECTATOR) return;
        if (player.isDead()) return;

        //feature - b6
        if (badFoods.contains(item.getType()))
        {
            List<PotionEffect> effects = List.of(
                    new PotionEffect(PotionEffectType.SLOWNESS, 2400, 0),
                    new PotionEffect(PotionEffectType.NAUSEA, 400, 1)
            );
            player.addPotionEffects(effects);
        }
    }

    //feature - c1
    @EventHandler
    public void lightningBoom (LightningStrikeEvent e)
    {
        // Knocking the height down 1, gets you the block struck.
        // If not lightning rod then keep it normal explosion isn't snuffed.
        Location location = e.getLightning().getLocation();
        double y1 = location.getY()-1;
        location.setY(y1);

        Material material = location.getBlock().getType();
        if (!lightningRods.contains(material))
        {
            double y2 = location.getY()+1;
            location.setY(y2);
            World world = e.getWorld();
            world.createExplosion(location, 2, true);
        }
    }

    public static class Global
    {
        public static boolean isNight;
        public static boolean isStorming = false;
    }

    private final Set<Material> lightningRods = Set.of
            (
                    Material.LIGHTNING_ROD,
                    Material.EXPOSED_LIGHTNING_ROD,
                    Material.OXIDIZED_LIGHTNING_ROD,
                    Material.WAXED_LIGHTNING_ROD,
                    Material.WEATHERED_LIGHTNING_ROD,
                    Material.WAXED_EXPOSED_LIGHTNING_ROD,
                    Material.WAXED_OXIDIZED_LIGHTNING_ROD,
                    Material.WAXED_WEATHERED_LIGHTNING_ROD
            );

    private final Set<Material> lightBlocks = Set.of
            (
                    Material.TORCH,
                    Material.GLOWSTONE,
                    Material.SOUL_TORCH,
                    Material.LANTERN,
                    Material.SOUL_LANTERN,
                    Material.SEA_LANTERN,
                    Material.JACK_O_LANTERN
            );

    private final Set<Material> placementFix = Set.of
            (
                    Material.LADDER,
                    Material.TORCH,
                    Material.REDSTONE_TORCH,
                    Material.SOUL_TORCH,
                    Material.REDSTONE_WALL_TORCH,
                    Material.WALL_TORCH,
                    Material.LANTERN,
                    Material.SOUL_LANTERN,
                    Material.WHEAT,
                    Material.CARROTS,
                    Material.POTATOES,
                    Material.BEETROOTS
            );



    private final Set<Material> badFoods = Set.of
            (
                    Material.BEEF,
                    Material.PORKCHOP,
                    Material.SALMON,
                    Material.COD,
                    Material.MUTTON,
                    Material.TROPICAL_FISH,
                    Material.PUFFERFISH,
                    Material.ROTTEN_FLESH,
                    Material.SPIDER_EYE
            );

    private final Set<Material> newbieItems = Set.of
            (
                    // Plants
                    //Material.GRASS, //Not in 26.x API
                    Material.SHORT_GRASS, //Not in 1.16 API
                    Material.SHORT_DRY_GRASS, //Not in 1.16 API
                    Material.TALL_DRY_GRASS,
                    Material.TALL_GRASS,
                    Material.FERN,
                    Material.LARGE_FERN,
                    Material.DEAD_BUSH,
                    Material.SEAGRASS,
                    Material.TALL_SEAGRASS,
                    Material.SUGAR_CANE,
                    Material.BAMBOO,
                    Material.BAMBOO_SAPLING,
                    Material.OAK_SAPLING,
                    Material.BIRCH_SAPLING,
                    Material.SPRUCE_SAPLING,
                    Material.DARK_OAK_SAPLING,
                    Material.ACACIA_SAPLING,
                    Material.JUNGLE_SAPLING,
                    Material.MOSS_CARPET, //Not in 1.16 API
                    Material.HANGING_ROOTS, //Not in 1.16 API
                    Material.POWDER_SNOW, //Not in 1.16 API
                    Material.BROWN_MUSHROOM,
                    Material.RED_MUSHROOM,
                    Material.FIREFLY_BUSH,
                    Material.SHELF_MUSHROOM,
                    Material.CACTUS_FLOWER,
                    Material.VINE,
                    Material.CAVE_VINES,
                    Material.CAVE_VINES_PLANT,
                    Material.MANGROVE_PROPAGULE,
                    Material.LILY_PAD,
                    Material.LEAF_LITTER, //Not in 1.16 API
                    Material.BUSH, //Not in 1.16 API
                    Material.AZALEA,
                    Material.FLOWERING_AZALEA,
                    Material.SPORE_BLOSSOM,
                    Material.MOSS_BLOCK,
                    Material.GLOW_LICHEN,


                    // Flowers
                    Material.DANDELION,
                    Material.POPPY,
                    Material.BLUE_ORCHID,
                    Material.ALLIUM,
                    Material.AZURE_BLUET,
                    Material.RED_TULIP,
                    Material.ORANGE_TULIP,
                    Material.WHITE_TULIP,
                    Material.PINK_TULIP,
                    Material.OXEYE_DAISY,
                    Material.CORNFLOWER,
                    Material.LILY_OF_THE_VALLEY,
                    Material.TORCHFLOWER, //Not in 1.16 API
                    Material.SUNFLOWER,
                    Material.LILAC,
                    Material.ROSE_BUSH,
                    Material.PEONY,
                    Material.PITCHER_PLANT, //Not in 1.16 API
                    Material.PINK_PETALS, //Not in 1.16 API

                    // Foods
                    Material.WHEAT,
                    Material.SWEET_BERRY_BUSH,
                    Material.CARROTS,
                    Material.POTATOES,
                    Material.BEETROOTS,
                    Material.HAY_BLOCK,

                    // Misc Stuff
                    Material.COBWEB,
                    Material.STRING,
                    Material.SNOW,
                    Material.TRIPWIRE,
                    Material.TRIPWIRE_HOOK,
                    Material.REDSTONE_TORCH,
                    Material.REDSTONE,
                    Material.REDSTONE_WIRE,
                    Material.TORCH,
                    Material.SOUL_TORCH,
                    //Material.LANTERN, //Not instantly breakable. Player would never break lantern w/ hand.
                    //Material.SOUL_LANTERN //Not instantly breakable. Player would never break lantern w/ hand.

                    //Nether Items
                    Material.NETHER_WART,
                    Material.FIRE,
                    Material.SOUL_FIRE,
                    Material.WEEPING_VINES,
                    Material.WEEPING_VINES_PLANT,
                    Material.CRIMSON_ROOTS,
                    Material.CRIMSON_FUNGUS,
                    Material.WARPED_FUNGUS,
                    Material.WARPED_ROOTS,
                    Material.NETHER_SPROUTS,
                    Material.TWISTING_VINES,
                    Material.TWISTING_VINES_PLANT


            );
}
