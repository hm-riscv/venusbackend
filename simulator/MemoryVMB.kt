package venusbackend.simulator

// import com.soywiz.korio.async.launch
// import kotlinx.coroutines.Dispatchers
import venusbackend.and
import venusbackend.riscv.MemSize
// import venusbackend.simulator.comm.Message
// import venusbackend.simulator.comm.MessageFactory
// import venusbackend.simulator.comm.MotherboardConnection
import venusbackend.toHex

// class MemoryVMB(private val connection: MotherboardConnection) : Memory {
class MemoryVMB() : Memory {


    /**
     * It "removes" a byte by zero-ing it.
     * @param address The address of the Byte to be removed
     */
    override fun removeByte(address: Number) {
        storeByte(address, 0.toByte())
    }

    override fun loadByte(address: Number): Int {
        return read(address, MemSize.BYTE).toInt().and(0xff)
    }

    override fun loadHalfWord(addr: Number): Int {
        return read(addr, MemSize.HALF).toInt().and(0xffff)
    }

    override fun loadWord(addr: Number): Int {
        return read(addr, MemSize.WORD).toInt()
    }

    override fun loadLong(addr: Number): Long {
        return read(addr, MemSize.LONG).toLong()
    }

    /**
     * Checks if the given number fits in a byte and writes the byte in the memory.
     * If the number doesn't fit in a byte, it throws a NumberNotValidError.
     */
    override fun storeByte(addr: Number, value: Number) {
        val translatedAddress = translate(addr)
        val tmp = value and 0xFF
        // val message = MessageFactory.createWriteByteMessage(translatedAddress, tmp.toByte())
        // launch(Dispatchers.Default) {
        //     connection.send(message)
        // }
    }

    override fun storeHalfWord(addr: Number, value: Number) {
        if (translate(addr) % MemSize.HALF.size != 0L) {
            throw AlignmentError()
        }
        val translatedAddress = translate(addr)
        val tmp = value and 0xFFFF
        // val message = MessageFactory.createWriteHalfMessage(translatedAddress, tmp.toInt())
        // launch(Dispatchers.Default) {
        //     connection.send(message)
        // }
    }

    override fun storeWord(addr: Number, value: Number) {
        val translatedAddress = translate(addr)
        var tmp = value
        if (value is Long) {
            tmp = value and 0xFFFFFFFFL
        }
        // val message = MessageFactory.createWriteWordMessage(translatedAddress, tmp.toInt())
        // launch(Dispatchers.Default) {
        //     connection.send(message)
        // }
    }

    override fun storeLong(addr: Number, value: Number) {
        val translatedAddress = translate(addr)
        // val message = MessageFactory.createWriteLongMessage(translatedAddress, value.toLong())
        // launch(Dispatchers.Default) {
        //     connection.send(message)
        // }
    }

    /**
     * Dummy translate function for the future
     * TODO: Implement so that it really translates the address
     */
    private fun translate(addr: Number): Long {
        return addr.toLong()
    }

    /**
     * It loads a byte from the memory and returns it as a number.
     * The function waits for the response from the motherboard for 1 second, if no response is given it throws an SimulatorError
     * @param address the address of the byte
     * @return the data at the given address
     */     
    // private suspend fun read(address: Number, size: MemSize): Number {
    //     val translatedAddress = translate(address)
    //     var message: Message? = null
    //     when (size) {
    //         MemSize.BYTE -> message = MessageFactory.createReadByteMessage(translatedAddress)
    //         MemSize.HALF -> message = MessageFactory.createReadHalfMessage(translatedAddress)
    //         MemSize.WORD -> message = MessageFactory.createReadWordMessage(translatedAddress)
    //         MemSize.LONG -> message = MessageFactory.createReadLongMessage(translatedAddress)
    //     }
    //     if (message == null) {
    //         throw SimulatorError()
    //     }
    //     if (size != MemSize.LONG) {
    //         message.finalizePayloadAndSize()
    //     }
    //     val listener = connection.getReadListener()
    //     connection.send(message)
    //     try {
    //         listener.waitForReadResponse()
    //     } catch (e: Exception) {
    //         println("Timeout when reading at address: ${toHex(address)}")
    //     }
    //     var tmp: Number? = null
    //     when (size) {
    //         MemSize.BYTE -> {
    //             tmp = listener.getByte()
    //         }
    //         MemSize.HALF -> {
    //             tmp = listener.getHalf()
    //         }
    //         MemSize.WORD -> {
    //             tmp = listener.getWord()
    //         }
    //         MemSize.LONG -> {
    //             tmp = listener.getLong()
    //         }
    //     }
    //     if (tmp == null) {
    //         throw SimulatorError("The motherboard didn't answer in time! Please check the connection to the motherboard!")
    //     }
    //     return tmp
    // }
    private fun read(address: Number, size: MemSize): Number {
        // TODO !!!
        console.log("TODO in MemoryVMB.kt !!!")
        return 0
    }
}