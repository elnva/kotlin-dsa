class Solution {
    fun majorityElement(nums: IntArray): Int {
    return nums.asIterable().groupingBy { it }
        .eachCount()
        .maxBy { it.value }
        .key
    }
}

class Solution2 {
    fun majorityElement(nums: IntArray): Int {
        // reduce ilk elemanı aday alır; bu yüzden sayaç 1'den başlar.
        var count = 1

        // candidate: Şu anki aday
        // num: Sıradaki dizi elemanı
        return nums.reduce { candidate, num ->

            // Sayaç sıfırsa yeni sayı aday olur.
            // Değilse mevcut aday korunur.
            val current = if (count == 0) num else candidate

            // Sayı adaya eşitse sayacı artır, değilse azalt.
            count += if (num == current) 1 else -1

            // Bu değer, sonraki adımın candidate değeri olur.
            current
        }
    }
}