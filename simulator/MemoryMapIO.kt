package venusbackend.simulator

import venusbackend.plus
import venusbackend.shr

/*
    Quick and dirty test if a Memory Maped Console could work
    Adopt Memory Map of FE310-G003 UART
        Uart0: 0x10013000

        Offset  Name    Description
        0x00    txdata  Transmit data register
        0x04    rxdata  Receive data register
        0x08    txctrl  Transmit control register
        0x0C    rxctrl  Receive control register
        0x10    ie      UART interrupt enable
        0x14    ip      UART interrupt pending
        0x18    div     Baud rate divisor
    
    Just output every byte written to:
    0x10013000 + 0x00 => TX
 */

/**
 * A class representing a computer's Memory Mapped IO (memory but also peripherals).
 */
class MemoryMapIO : Memory {
    
    private var mem = MemoryHash()

    /* UART0 Buffer */
    private val Uart0TxRegAdd = 0x1001_3000 + 0x00
    private var txBuffer = ArrayList<Char>()

    /**
     * It "removes" a byte by zero-ing it.
     * @param address The address of the Byte to be removed
     */
    

    override fun removeByte(addr: Number) {
        val tAddr = translate(addr)
        if (tAddr == Uart0TxRegAdd) {
            // dont do anything
        }
        else {
            mem.removeByte(tAddr)
        }
    }

    /**
     * Loads an unsigned byte from memory
     *
     * @param addr the address to load from
     * @return the byte at that location, or 0 if that location has not been written to
     */
    override fun loadByte(addr: Number): Int {
        val tAddr = translate(addr)
        if (tAddr == Uart0TxRegAdd) {
            // dont do anything
            return 0x00
        }
        else {
            return mem.loadByte(tAddr)
        }        
    }

    /**
     * Loads an unsigned halfword from memory
     *
     * @param addr the address to load from
     * @return the halfword at that location, or 0 if that location has not been written to
     */
    override fun loadHalfWord(addr: Number): Int {
        val tAddr = translate(addr)
        if (tAddr == Uart0TxRegAdd) {
            // dont do anything
            return 0x0000
        }
        else {
            return mem.loadHalfWord(tAddr)
        }     
    }

    /**
     * Loads a word from memory
     *
     * @param addr the address to load from
     * @return the word at that location, or 0 if that location has not been written to
     */
    override fun loadWord(addr: Number): Int {
        val tAddr = translate(addr)
        if (tAddr == Uart0TxRegAdd) {
            // dont do anything
            return 0x00000000
        }
        else {
            return mem.loadWord(tAddr)
        }     
    }

    /**
     * Loads a long from memory
     *
     * @param addr the address to load from
     * @return the long at that location, or 0 if that location has not been written to
     */
    override fun loadLong(addr: Number): Long {
        val tAddr = translate(addr)
        if (tAddr == Uart0TxRegAdd) {
            // dont do anything
            return 0x0000000000000000
        }
        else {
            return mem.loadLong(tAddr)
        }     
    }

    /**
     * Stores a byte in memory, truncating the given Int if necessary
     *
     * @param addr the address to write to
     * @param value the value to write
     */
    override fun storeByte(addr: Number, value: Number) {
        val tAddr = translate(addr)
        if (tAddr == Uart0TxRegAdd) {
            addToTxBuffer(value.toChar())
        }
        else {
            mem.storeByte(tAddr,value)
        }     
    }

    /**
     * Stores a halfword in memory, truncating the given Int if necessary
     *
     * @param addr the address to write to
     * @param value the value to write
     */
    override fun storeHalfWord(addr: Number, value: Number) {
        val tAddr = translate(addr)
        if (tAddr == Uart0TxRegAdd) {
            addToTxBuffer(value.toChar())
        }
        else {
            mem.storeHalfWord(tAddr,value)
        }     
    }

    /**
     * Stores a word in memory
     *
     * @param addr the address to write to
     * @param value the value to write
     */
    override fun storeWord(addr: Number, value: Number) {
        // console.error("MemoryMapIO.storeWord()\n");
        val tAddr = translate(addr)
        if (tAddr == Uart0TxRegAdd) {
            addToTxBuffer(value.toChar())
        }
        else {
            mem.storeWord(tAddr,value)
        }     
    }

    /**
     * Stores a word in memory
     *
     * @param addr the address to write to
     * @param value the value to write
     */
    override fun storeLong(addr: Number, value: Number) {
        val tAddr = translate(addr)
        if (tAddr == Uart0TxRegAdd) {
            addToTxBuffer(value.toChar())
        }
        else {
            mem.storeLong(tAddr,value)
        }     
    }

    override fun isCachable(addr: Number): Boolean { 
        return !isMappedIO(addr) 
        //return false
    }

    /**
     * Dummy translate function for the future
     * TODO: Implement so that it really translates the address
     */
    private fun translate(addr: Number): Number {
        // return addr.toLong()
        return addr
    }

    /**
     * returns True if address hits Mapped IO 
     */
    private fun isMappedIO(addr: Number): Boolean {
        val tAddr = translate(addr)
        return (tAddr == Uart0TxRegAdd)
    }

    /**
     * add data to buffer till NEWLINE, than dump to console and clear buffer
     */
    private fun addToTxBuffer(ch: Char) {
        txBuffer.add(ch)
        if(ch == '\n') {            
            console.error(txBuffer.toString());
            txBuffer.clear()
        }
    }
}