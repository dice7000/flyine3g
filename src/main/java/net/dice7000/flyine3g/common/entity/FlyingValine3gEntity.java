package net.dice7000.flyine3g.common.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class FlyingValine3gEntity extends Monster {
    private float flySpeed = 0.5F;
    private int attackCount = 0;

    public FlyingValine3gEntity(EntityType<? extends Monster> p_33002_, Level p_33003_) {
        super(p_33002_, p_33003_);
        this.moveControl = new FV3GMoveControl(this);
        this.setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.FOLLOW_RANGE, 100D)
                .add(Attributes.MAX_HEALTH, 20D)
                .add(Attributes.MOVEMENT_SPEED, 1D)
                .add(Attributes.ATTACK_DAMAGE, 2D)
                ;
    }

    @Override protected void registerGoals() {
        this.goalSelector.addGoal(2, new FlyingMeleeAttackGoal(this, 1.0F, 1.0F));
        this.goalSelector.addGoal(4, new RandomFlyGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override public void tick() {
        super.tick();
    }

    private final double TARGET_ALTITUDE_DOWN = 5.0F;
    private final double TARGET_ALTITUDE_UP = 10.0F;

    private void maintainAltitude() {
        double dist = getDistanceToGround();

        if (dist < TARGET_ALTITUDE_DOWN - 1) {
            this.setDeltaMovement(this.getDeltaMovement().add(0, 0.05 * (TARGET_ALTITUDE_DOWN - dist), 0));
        } else if (dist > TARGET_ALTITUDE_UP + 1) {
            this.setDeltaMovement(this.getDeltaMovement().add(0, -0.05, 0));
        }
    }

    public double getDistanceToGround() {
        Vec3 start = this.position();
        Vec3 end = start.subtract(0, 50, 0);

        HitResult hit = level().clip(new ClipContext(
                start, end,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                this
        ));

        if (hit.getType() == HitResult.Type.BLOCK) {
            return start.y - hit.getLocation().y;
        }

        return 999;
    }

    @Override public boolean doHurtTarget(Entity p_21372_) {
        if (super.doHurtTarget(p_21372_)) {
            setAttackCount(getAttackCount() + 1);
            return true;
        } else return false;
    }

    @Override public boolean hurt(DamageSource p_21016_, float p_21017_) {
        if (p_21016_ == this.damageSources().fall()) return false;
        return super.hurt(p_21016_, p_21017_);
    }

    public float getFlySpeed() {
        return flySpeed;
    }
    public void setFlySpeed(float flySpeed) {
        this.flySpeed = flySpeed;
    }
    public int getAttackCount() {
        return attackCount;
    }
    public void setAttackCount(int attackCount) {
        this.attackCount = attackCount;
    }
    public static boolean checkSpawnRules(EntityType<FlyingValine3gEntity> type, LevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random) {
        return level.getBlockState(pos.below()).isSolid() && level.getRawBrightness(pos, 0) > 8;
    }

    public static class FV3GMoveControl extends MoveControl {
        private final FlyingValine3gEntity fv3g;
        public FV3GMoveControl(FlyingValine3gEntity fv3g) {
            super(fv3g);
            this.fv3g = fv3g;
        }

        @Override public void tick() {
            if (this.operation == Operation.MOVE_TO) {
                Vec3 dir = new Vec3(this.wantedX - fv3g.getX(), this.wantedY - fv3g.getY(), this.wantedZ - fv3g.getZ());
                double dist = dir.length();
                if (dist < fv3g.getBbWidth()) {
                    this.operation = Operation.WAIT;
                    fv3g.setDeltaMovement(fv3g.getDeltaMovement().scale(0.5));
                } else {
                    Vec3 motion = dir.normalize().scale(0.1);
                    fv3g.setDeltaMovement(fv3g.getDeltaMovement().add(motion));
                }
            }
        }
    }

    public static class RandomFlyGoal extends Goal {
        private final FlyingValine3gEntity fv3g;
        public RandomFlyGoal(FlyingValine3gEntity fv3g) {
            this.fv3g = fv3g; this.setFlags(EnumSet.of(Flag.MOVE));
        }
        @Override public boolean canUse() {
            return true;
        }

        @Override public void tick() {
            if (fv3g.getRandom().nextInt(20) == 0) {
                double x = fv3g.getX() + (fv3g.getRandom().nextDouble() - 0.5) * 16 * fv3g.getFlySpeed();
                double y = fv3g.getY() + (fv3g.getRandom().nextDouble() - 0.5) * 8 * fv3g.getFlySpeed();
                double z = fv3g.getZ() + (fv3g.getRandom().nextDouble() - 0.5) * 16 * fv3g.getFlySpeed();
                fv3g.getMoveControl().setWantedPosition(x, fv3g.getDistanceToGround() < fv3g.TARGET_ALTITUDE_DOWN ? Math.abs(y) : y, z, 1.0);
            }
            fv3g.maintainAltitude();
        }
    }

    public static class FlyingMeleeAttackGoal extends Goal {
        private final FlyingValine3gEntity fv3g;
        private LivingEntity target;
        private final double speed;
        private final double attackRange;
        private int attackCooldown = 0;

        public FlyingMeleeAttackGoal(FlyingValine3gEntity fv3g, double speed, double attackRange) {
            this.fv3g = fv3g;
            this.speed = speed;
            this.attackRange = attackRange;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override public boolean canUse() {
            LivingEntity t = fv3g.getTarget();
            if (t == null || !t.isAlive()) return false;
            this.target = t;
            return true;
        }

        @Override public boolean canContinueToUse() {
            return target != null && target.isAlive();
        }

        @Override public void stop() {
            target = null;
        }

        @Override public void tick() {
            if (target == null) return;

            // ターゲットの位置へ向かう（空中移動）
            fv3g.getMoveControl().setWantedPosition(
                    target.getX(),
                    target.getY() + 0.5, // 少し上を狙うと自然
                    target.getZ(),
                    speed
            );

            fv3g.getLookControl().setLookAt(target, 30.0F, 30.0F);

            double dist = fv3g.distanceTo(target);

            // 攻撃可能距離
            if (dist < attackRange) {
                if (attackCooldown <= 0) {
                    fv3g.doHurtTarget(target);
                    attackCooldown = 20; // 1秒に1回攻撃
                }
            }

            if (attackCooldown > 0) attackCooldown--;
        }
    }
}
