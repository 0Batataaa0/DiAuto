package com.andrerinas.openheadunit.aap.protocol.messages

import com.andrerinas.openheadunit.aap.protocol.proto.Sensors
import com.google.protobuf.Message

class ParkingBrakeEvent(engaged: Boolean)
    : SensorEvent(Sensors.SensorType.PARKING_BRAKE_VALUE, makeProto(engaged)) {

    companion object {
        private fun makeProto(engaged: Boolean): Message {
            return Sensors.SensorBatch.newBuilder()
                    .addParkingbrakeData(Sensors.SensorBatch.ParkingBrakeData.newBuilder()
                            .setIsEngaged(engaged))
                    .build()
        }
    }
}
