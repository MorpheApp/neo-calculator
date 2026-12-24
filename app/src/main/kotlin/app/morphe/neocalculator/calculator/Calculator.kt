package app.morphe.neocalculator.calculator

class Calculator(private val evaluator: Evaluator) {
    private val tokens = mutableListOf<String>()
    private var finishedExpression: String? = null

    val expression: String
        get() = finishedExpression ?: format(tokens)

    val display: String
        get() = (tokens.lastOrNull { !isOperator(it) } ?: "0").removeSuffix("%")

    /** The calculation so far, without an operator that still waits for a number. */
    val question: String
        get() = finishedExpression ?: format(tokens.dropLastWhile(::isOperator)).ifEmpty { "0" }

    val answer: String
        get() = if (finishedExpression != null) tokens.last() else evaluator.evaluate(question)

    val summary: String
        get() {
            val result = NumberFormatter.group(answer)
            return if (result == question) result else "$question = $result"
        }

    val canFinish: Boolean
        get() {
            val last = tokens.lastOrNull() ?: return false
            if (finishedExpression != null || isOperator(last)) return false
            return tokens.size >= 3 || last.endsWith('%')
        }

    /** Returns true when the key finished a calculation. */
    fun press(key: Char): Boolean {
        when (key) {
            CLEAR -> clear()
            DELETE -> delete()
            EQUALS -> return finish()
            '%' -> percent()
            in OPERATORS -> operator(key)
            else -> digit(key)
        }
        return false
    }

    fun save(): Array<String> = (listOf(finishedExpression.orEmpty()) + tokens).toTypedArray()

    fun restore(state: Array<String>) {
        clear()
        finishedExpression = state.first().ifEmpty { null }
        tokens += state.drop(1)
    }

    fun load(expression: String, result: String) {
        clear()
        finishedExpression = expression
        tokens += result
    }

    private fun clear() {
        tokens.clear()
        finishedExpression = null
    }

    private fun delete() {
        if (finishedExpression != null) return clear()
        val last = tokens.removeLastOrNull() ?: return
        val shorter = last.dropLast(1)
        if (!isOperator(last) && 'e' !in last && shorter.isNotEmpty() && shorter != "-") tokens += shorter
    }

    private fun finish(): Boolean {
        if (!canFinish) return false
        val expression = format(tokens)
        val result = evaluator.evaluate(expression)
        tokens.clear()
        tokens += result
        finishedExpression = expression
        return true
    }

    private fun percent() {
        val last = tokens.lastOrNull() ?: return
        if (isOperator(last) || last == Evaluator.ERROR || last.endsWith('%')) return
        finishedExpression = null
        tokens[tokens.lastIndex] = "$last%"
    }

    private fun operator(key: Char) {
        val last = tokens.lastOrNull()
        if (last == Evaluator.ERROR) return
        finishedExpression = null
        when {
            last == null -> tokens += listOf("0", key.toString())
            isOperator(last) -> tokens[tokens.lastIndex] = key.toString()
            else -> tokens += key.toString()
        }
    }

    private fun digit(key: Char) {
        if (finishedExpression != null) clear()
        val last = tokens.lastOrNull()
        when {
            last == null || isOperator(last) -> tokens += if (key == '.') "0." else key.toString()
            last.endsWith('%') || 'e' in last -> return
            key == '.' -> if ('.' !in last) tokens[tokens.lastIndex] = "$last."
            last == "0" -> tokens[tokens.lastIndex] = key.toString()
            last.count { it.isDigit() } < MAX_DIGITS -> tokens[tokens.lastIndex] = last + key
        }
    }

    private fun format(tokens: List<String>) = tokens.joinToString(" ") { NumberFormatter.group(it) }

    private fun isOperator(token: String) = token.length == 1 && token[0] in OPERATORS

    companion object {
        const val CLEAR = 'C'
        const val DELETE = '⌫'
        const val EQUALS = '='
        private const val OPERATORS = "+−×÷"
        private const val MAX_DIGITS = 9
    }
}
