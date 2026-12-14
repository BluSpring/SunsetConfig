package xyz.bluspring.sunset.codec

import com.mojang.serialization.Codec
import com.mojang.serialization.Decoder
import com.mojang.serialization.Encoder

object UnitCodecHelper {
    fun <T : Any> unitCodec(value: T): Codec<T> {
        return Codec.of(Encoder.empty<T>().encoder(), Decoder.unit(value).decoder())
    }
}
