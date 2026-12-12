class MinStack() {
    val stack = ArrayDeque<Int>()
    val minStack = ArrayDeque<Int>()
    fun push(value: Int) {
        if(minStack.lastOrNull()==null || (minStack.lastOrNull() ?: Int.MAX_VALUE) >=value) minStack.addLast(value)
        stack.addLast(value)
    }

    fun pop() {
        if(top()==getMin()) minStack.removeLast()
        stack.removeLast()
    }

    fun top(): Int {
        return stack.last()
    }

    fun getMin(): Int {
        return minStack.last()
    }

}

/**
 * Your MinStack object will be instantiated and called as such:
 * var obj = MinStack()
 * obj.push(value)
 * obj.pop()
 * var param_3 = obj.top()
 * var param_4 = obj.getMin()
 */