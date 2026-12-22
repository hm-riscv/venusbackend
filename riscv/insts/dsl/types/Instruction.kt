package venusbackend.riscv.insts.dsl.types

import venusbackend.assembler.AssemblerError
import venusbackend.assembler.DebugInfo
import venusbackend.riscv.InstructionField
import venusbackend.riscv.MachineCode
import venusbackend.riscv.insts.InstructionNotFoundError
import venusbackend.riscv.insts.dsl.disasms.InstructionDisassembler
import venusbackend.riscv.insts.dsl.formats.InstructionFormat
import venusbackend.riscv.insts.dsl.impls.InstructionImplementation
import venusbackend.riscv.insts.dsl.parsers.InstructionParser
import venusbackend.simulator.SimulatorError

open class Instruction(
    val name: String,
    val format: InstructionFormat,
    val parser: InstructionParser,
    val impl16: InstructionImplementation,
    val impl32: InstructionImplementation,
    val impl64: InstructionImplementation,
    val impl128: InstructionImplementation,
    val disasm: InstructionDisassembler
) {
    companion object {
        private val allInstructions = arrayListOf<Instruction>()

        // Decoding is a pure function of (length, bits); failures are not cached.
        private val decodeCache = HashMap<Long, Instruction>()

        operator fun get(mcode: MachineCode): Instruction {
            val key = (mcode.length.toLong() shl 32) or (mcode[InstructionField.ENTIRE].toLong() and 0xFFFFFFFFL)
            return decodeCache[key] ?: (allInstructions.filter { it.format.length == mcode.length }
                    .firstOrNull { it.format.matches(mcode) }
                    ?: throw SimulatorError("instruction not found for 0x" + mcode.toString(16), InstructionNotFoundError()))
                    .also { decodeCache[key] = it }
        }

        operator fun get(name: String, dbg: DebugInfo?) =
                allInstructions.firstOrNull { it.name == name }
                        ?: throw AssemblerError("instruction with name $name not found", InstructionNotFoundError(), dbg)
    }

    init {
        allInstructions.add(this)
    }

    override fun toString() = name
}
