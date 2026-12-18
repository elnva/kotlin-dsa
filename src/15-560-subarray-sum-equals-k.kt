/*
Count Subarrays having Sum K
Last Updated :
28 Jul, 2025
Given an array arr[] of postive and negative integers, the objective is to find the number of subarrays having a sum exactly equal to a given number k.

Examples: 

Input : arr[] = [10, 2, -2, -20, 10], k = -10
[10, 12, 10, -10, 0]

Output : 3
Explanation: Subarrays: arr[0...3], arr[1...4], arr[3...4] have sum equal to -10.

Input : arr[] = [9, 4, 20, 3, 10, 5], k = 33
Output : 2
Explanation: Subarrays: arr[0...2], arr[2...4] have sum equal to 33.

Input : arr[] = [1, 3, 5], k = 2
Output : 0
Explanation: No subarrays with 0 sum.
*/
class Solution {
    fun subarraysWithSumK(nums: IntArray, k: Int): Int {

        // Toplamı k olan parçaları sayacağız.
        var count = 0

        // Daha önce hangi toplamı kaç kez gördüğümüzü tutar.
        // Örneğin 3 -> 2, toplam 3'ü iki kez gördük demek.
        var sumMap = HashMap<Int, Int>()

        // Henüz hiçbir sayı okumadan toplamımız 0.
        // Bu başlangıç toplamını bir kez kaydediyoruz.
        sumMap[0] = 1

        // Şimdiye kadar okuduğumuz sayıların toplamı.
        var sum = 0

        // Dizideki her sayıyı sırayla al.
        for (num in nums) {

            // Yeni sayıyı toplamımıza ekle.
            sum += num

            // Örneğin sum = 5, k = 3 ise:
            // Geçmişte 2 toplamını arıyoruz.
            // Çünkü 5 - 2 = 3.
            //
            // Geçmişte 2'yi kaç kez gördüysek,
            // burada biten o kadar uygun parça vardır.
            count += sumMap.getOrDefault(sum - k, 0)

            // Şimdiki toplamı da geçmişe kaydet.
            // Daha önce 2 kez gördüysek artık 3 kez gördük.
            // Hiç görmediysek 0 + 1 = 1 olur.
            sumMap[sum] = sumMap.getOrDefault(sum, 0) + 1
        }

        // Bulduğumuz bütün uygun parçaların sayısını döndür.
        return count
    }
}

fun main() {
    var nums = intArrayOf(10, 2, -2, -20, 10)
    println(Solution().subarraysWithSumK(nums, -10))
}
