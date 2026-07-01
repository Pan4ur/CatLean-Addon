package su.catlean.example

import net.minecraft.util.Mth
import net.minecraft.world.entity.Entity
import su.catlean.api.addon.feature.AddonAuraRotation
import su.catlean.api.addon.feature.Rotation
import kotlin.math.*

object ExampleCustomRotation : AddonAuraRotation() {
    private var prevAdditionYaw = 0f

    override fun getRotation(
        target: Entity,
        currentRotation: Rotation,
        attackTick: Boolean,
    ): Rotation {

        val point = getPoint(target)
        val eye = player.eyePosition

        val div = 1.0001f

        val x = point.x - eye.x
        val y = point.y - eye.y
        val z = point.z - eye.z

        val dst = sqrt(x.pow(2.0) + z.pow(2.0))
        val yawToTarget = Mth.wrapDegrees(Math.toDegrees(atan2(z, x)) - 90).toFloat()
        val pitchToTarget = (-Math.toDegrees(atan2(y, dst))).toFloat()

        var yawDelta = Mth.wrapDegrees(yawToTarget - currentRotation.yaw) / div
        val pitchDelta = (pitchToTarget - currentRotation.pitch) / div

        if (yawDelta > 180) yawDelta -= 180

        val yawDeltaAbs = abs(yawDelta).toInt()
        val pitchDeltaAbs = abs(pitchDelta)

        var additionYaw = yawDeltaAbs.coerceIn(1..80).toFloat()
        val additionPitch = max(if (attackTick) pitchDeltaAbs else 1f, 2f)

        if (abs(additionYaw - prevAdditionYaw) <= 3.0f)
            additionYaw = prevAdditionYaw + 3.1f

        val newYaw = currentRotation.yaw + (if (yawDelta > 0) additionYaw else -additionYaw) * div
        val newPitch = (currentRotation.pitch + (if (pitchDelta > 0) additionPitch else -additionPitch) * div).coerceIn(-90f..90f)

        prevAdditionYaw = additionYaw

        return Rotation(newYaw, newPitch)
    }

    override fun getPoint(target: Entity) = target.eyePosition

    override fun needRayCast() = true

    override fun needExtend() = true
}
