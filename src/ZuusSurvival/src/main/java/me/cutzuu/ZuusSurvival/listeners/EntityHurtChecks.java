package me.cutzuu.ZuusSurvival.listeners;

import org.bukkit.entity.Entity;
import org.bukkit.entity.IronGolem;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public class EntityHurtChecks implements Listener
{
    @EventHandler
    public void test(EntityDamageEvent e)
    {
        Entity entity = e.getEntity();
        //DamageSource damageSource = e.getDamageSource();

        if (entity instanceof IronGolem)
        {

        }
    }
}
