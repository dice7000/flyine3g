package net.dice7000.flyine3g.common.entity;

import net.dice7000.flyine3g.common.registry.F3GRegistry;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class FlyingValine3gBossEntity extends FlyingValine3gEntity {
    public FlyingValine3gBossEntity(EntityType<? extends Monster> p_33002_, Level p_33003_) {
        super(p_33002_, p_33003_);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.FOLLOW_RANGE, 100D)
                .add(Attributes.MAX_HEALTH, 200D)
                .add(Attributes.MOVEMENT_SPEED, 1D)
                .add(Attributes.ATTACK_DAMAGE, 10D)
                ;
    }

    @Override public void tick() {
        super.tick();
        if (getAttackCount() >= 10) {
            FlyingValine3gEntity slave = new FlyingValine3gEntity(F3GRegistry.FV3G.get(), level());
            slave.setPos(this.position());
            int spawnCount = level().getRandom().nextInt(3);
            for (int i = 1; i <= spawnCount; i++) {
                level().addFreshEntity(slave);
            }
        }
    }

    @Override public void setHealth(float p_21154_) {
        float damage = getHealth() - p_21154_;
        if (damage <= 0) super.setHealth(p_21154_);
        super.setHealth(Mth.clamp(getHealth() - damage, 0.0F, getMaxHealth() / 10));
    }
}
