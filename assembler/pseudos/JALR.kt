package venusbackend.assembler.pseudos

import venusbackend.assembler.AssemblerPassOne
import venusbackend.assembler.DebugInfo
import venusbackend.assembler.LineTokens
import venusbackend.assembler.PseudoWriter

/** Writes pseudoinstruction `jalr reg` */
object JALR : PseudoWriter() {
    override operator fun invoke(args: LineTokens, state: AssemblerPassOne, dbg: DebugInfo): List<LineTokens> {
        if ((args.size == 4) && (args[3].startsWith('('))) {
                return listOf(
                        listOf(
                                args[0], args[1],
                                args[3].substring(1, args[3].length - 1),
                                args[2]
                                ))
        }
        checkArgsLength(args, 2, dbg)
        return listOf(listOf("jalr", "x1", args[1], "0"))
    }
}